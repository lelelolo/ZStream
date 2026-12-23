package me.aap.fermata.auto;

import static android.os.SystemClock.uptimeMillis;
import static android.view.MotionEvent.ACTION_DOWN;
import static android.view.MotionEvent.ACTION_MOVE;
import static android.view.MotionEvent.ACTION_UP;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE;
import static android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE;
import static androidx.core.graphics.drawable.IconCompat.createWithResource;

import android.app.Presentation;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.widget.FrameLayout;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.car.app.AppManager;
import androidx.car.app.CarAppService;
import androidx.car.app.CarContext;
import androidx.car.app.Screen;
import androidx.car.app.Session;
import androidx.car.app.SessionInfo;
import androidx.car.app.SurfaceCallback;
import androidx.car.app.SurfaceContainer;
import androidx.car.app.model.Action;
import androidx.car.app.model.ActionStrip;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.OnClickListener;
import androidx.car.app.model.Template;
import androidx.car.app.navigation.model.NavigationTemplate;
import androidx.car.app.validation.HostValidator;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

import me.aap.fermata.FermataApplication;
import me.aap.fermata.R;
import me.aap.fermata.auto.MirrorView.Zoom;
import me.aap.utils.concurrent.HandlerExecutor;
import me.aap.utils.concurrent.ReschedulableTask;
import me.aap.utils.function.Cancellable;
import me.aap.utils.log.Log;

public class MirrorServiceFS extends CarAppService {
	// The full screen mirror that has been used last
	@Nullable
	private static MirrorScreen active;
	private MirrorDisplay md;

	/** Move the mirror back to the full screen icon if it is open. */
	static void mirrorActive() {
		if (active != null) active.md();
	}

	@Override
	public void onCreate() {
		super.onCreate();
		md = MirrorDisplay.get();
	}

	@Override
	public void onDestroy() {
		md.release();
		md = null;
		super.onDestroy();
	}

	/** Share the whole phone screen instead of a single app. */
	boolean isWholePhone() {
		return false;
	}

	@NonNull
	@Override
	public Session onCreateSession(@NonNull SessionInfo sessionInfo) {
		return new Session() {
			@NonNull
			@Override
			public Screen onCreateScreen(@NonNull Intent intent) {
				return new MirrorScreen(getCarContext());
			}

			@Override
			public void onNewIntent(@NonNull Intent intent) {
				super.onNewIntent(intent);
			}
		};
	}

	@NonNull
	@Override
	public HostValidator createHostValidator() {
		return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR;
	}

	/**
	 * Android Auto draws other apps over a part of the car surface and doesn't resize it. So the
	 * mirror is placed in a window on this surface, in the area that is not covered.
	 */
	private final class MirrorScreen extends Screen implements SurfaceCallback, MirrorView.Listener,
			DefaultLifecycleObserver {
		private final HandlerExecutor handler = FermataApplication.get().getHandler();
		private final Zoom zoom = isWholePhone() ? Zoom.WHOLE_PHONE : Zoom.FULL_SCREEN;
		private final Rect visible = new Rect();
		// The visible area changes several times while Android Auto switches the layout
		private final ReschedulableTask updateArea = new ReschedulableTask() {
			@Override
			protected void perform() {
				updateArea();
			}
		};
		private float scrollStartX;
		private float scrollStartY;
		private float scrollX;
		private float scrollY;
		private long scrollDownTime;
		private long scrollMoveTime;
		private Cancellable scrollUp;
		// Size of the whole car surface
		private int width;
		private int height;
		private VirtualDisplay display;
		private Presentation window;
		private MirrorView view;

		MirrorScreen(@NonNull CarContext ctx) {
			super(ctx);
			ctx.getCarService(AppManager.class).setSurfaceCallback(this);
			getLifecycle().addObserver(this);
			Log.i("MirrorScreen created. API level: ", ctx.getCarAppApiLevel());
		}

		@Override
		public void onDestroy(@NonNull LifecycleOwner owner) {
			closeWindow();
		}

		@Override
		public void onSurfaceAvailable(@NonNull SurfaceContainer sc) {
			if (sc.getSurface() == null) return;
			Log.i("Surface available: ", sc.getWidth(), 'x', sc.getHeight(), ", dpi: ", sc.getDpi());
			closeWindow();
			try {
				openWindow(sc);
			} catch (Exception err) {
				Log.e(err, "Failed to open the mirror window");
				closeWindow();
			}
		}

		@Override
		public void onSurfaceDestroyed(@NonNull SurfaceContainer sc) {
			closeWindow();
		}

		private void openWindow(SurfaceContainer sc) {
			var ctx = MirrorServiceFS.this;
			width = sc.getWidth();
			height = sc.getHeight();
			var dm = (DisplayManager) ctx.getSystemService(DISPLAY_SERVICE);
			display = dm.createVirtualDisplay("ZStreamCarWindow", width, height, sc.getDpi(),
					sc.getSurface(), DisplayManager.VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY);
			window = new Presentation(ctx, display.getDisplay());
			// Keep the keyboard and the keys of the phone on the phone
			window.getWindow().addFlags(FLAG_NOT_FOCUSABLE | FLAG_NOT_TOUCHABLE);
			window.getWindow().setLayout(MATCH_PARENT, MATCH_PARENT);
			view = new MirrorView(window.getContext(), zoom, this) {
				@Override
				boolean isLandscape(int w, int h) {
					// Don't rotate the phone when another app leaves only a narrow area
					return width > height;
				}
			};
			var root = new FrameLayout(window.getContext());
			root.setBackgroundColor(Color.BLACK);
			root.addView(view, new FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
			window.setContentView(root);
			window.show();
			scrollStartX = width / 2f;
			scrollStartY = height / 2f;
			updateArea.schedule(300);
		}

		private void closeWindow() {
			if (view != null) {
				var sc = view.getSurface();
				if (sc != null) onMirrorSurfaceDestroyed(sc);
				view = null;
			}
			if (window != null) {
				window.dismiss();
				window = null;
			}
			if (display != null) {
				display.release();
				display = null;
			}
		}

		@Override
		public void onMirrorSurfaceChanged(@NonNull SurfaceContainer sc) {
			active = this;
			md();
		}

		@Override
		public void onMirrorSurfaceDestroyed(@NonNull SurfaceContainer sc) {
			if (md != null) md.releaseSurface(sc);
			if (active == this) active = null;
		}

		@Override
		public void onVisibleAreaChanged(@NonNull Rect visibleArea) {
			Log.i("Visible area: ", visibleArea);
			visible.set(visibleArea);
			updateArea.schedule(300);
		}

		@Override
		public void onStableAreaChanged(@NonNull Rect stableArea) {
		}

		private void updateArea() {
			if ((view == null) || visible.isEmpty()) return;
			int left = covered(visible.left, width);
			int top = covered(visible.top, height);
			int right = covered(width - visible.right, width);
			int bottom = covered(height - visible.bottom, height);
			var lp = (FrameLayout.LayoutParams) view.getLayoutParams();
			if ((lp.leftMargin == left) && (lp.topMargin == top) && (lp.rightMargin == right) &&
					(lp.bottomMargin == bottom)) return;
			Log.i("Mirror area: ", left, ", ", top, " - ", width - right, ", ", height - bottom);
			lp.setMargins(left, top, right, bottom);
			view.setLayoutParams(lp);
			scrollStartX = (left + width - right) / 2f;
			scrollStartY = (top + height - bottom) / 2f;
		}

		/**
		 * Another app covers a large part of the surface. Small parts are the button strip, which
		 * comes and goes, and the rounded corners. The picture stays under them, so that it doesn't
		 * change its size each time the buttons appear.
		 */
		private int covered(int size, int total) {
			return (size > total / 4) ? size : 0;
		}

		@Override
		public void onClick(float x, float y) {
			if (scrollUp != null) {
				scrollUp.cancel();
				scrollUp = null;
			}
			if (view != null) md().tap(toMirrorX(x), toMirrorY(y));
		}

		@Override
		public void onScroll(float distanceX, float distanceY) {
			if (view == null) return;
			var time = uptimeMillis();
			scrollMoveTime = time;
			if (scrollUp == null) {
				scrollX = scrollStartX;
				scrollY = scrollStartY;
				if (!motionEvent(time, time, ACTION_DOWN)) return;
				scrollDownTime = time;
				scheduleScrollUp(500);
			}
			scrollX -= distanceX;
			scrollY -= distanceY;
			motionEvent(scrollDownTime, time, ACTION_MOVE);
		}

		private boolean motionEvent(long downTime, long time, int action) {
			return (view != null) && md().motionEvent(downTime, time, action,
					toMirrorX(scrollX), toMirrorY(scrollY));
		}

		// Android Auto reports touches in the coordinates of the whole car surface
		private float toMirrorX(float x) {
			return x - view.getLeft() - view.getSurfaceX();
		}

		private float toMirrorY(float y) {
			return y - view.getTop() - view.getSurfaceY();
		}

		private void scheduleScrollUp(long delay) {
			scrollUp = handler.schedule(() -> {
				if (scrollUp == null) return;
				var time = uptimeMillis();
				var end = scrollMoveTime + delay;
				if (end > time) {
					scheduleScrollUp(end - time);
				} else {
					scrollUp = null;
					motionEvent(scrollDownTime, time, ACTION_UP);
				}
			}, delay);
		}

		@Override
		public void onScale(float focusX, float focusY, float scaleFactor) {
			scrollStartX = focusX;
			scrollStartY = focusY;
			if (view == null) return;
			md().scale(toMirrorX(focusX), toMirrorY(focusY), scaleFactor > 1f);
		}

		@NonNull
		@Override
		public Template onGetTemplate() {
			var buttons = new ActionStrip.Builder()
					.addAction(button(zoom.getIcon(), this::toggleZoom))
					.addAction(button(R.drawable.home, MirrorActivity::onHomeButtonClick))
					.addAction(button(R.drawable.back, MirrorActivity::onBackButtonClick)).build();
			return new NavigationTemplate.Builder().setActionStrip(buttons)
					.setMapActionStrip(new ActionStrip.Builder().addAction(Action.PAN).build()).build();
		}

		private Action button(@DrawableRes int icon, OnClickListener onClick) {
			return new Action.Builder().setIcon(
							new CarIcon.Builder(createWithResource(getCarContext(), icon)).build())
					.setOnClickListener(onClick).build();
		}

		private void toggleZoom() {
			zoom.toggle();
			if (view != null) view.requestLayout();
			invalidate();
		}

		private MirrorDisplay md() {
			var sc = (view == null) ? null : view.getSurface();
			if (sc != null) md.setSurface(sc, isWholePhone(), view.isLandscape());
			return md;
		}
	}
}
