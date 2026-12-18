package me.aap.fermata.auto;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;
import static android.content.Intent.FLAG_ACTIVITY_SINGLE_TOP;
import static android.os.SystemClock.uptimeMillis;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static me.aap.fermata.auto.MirrorDisplay.disableAccelRotation;
import static me.aap.utils.ui.UiUtils.toPx;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.car.app.SurfaceContainer;

import com.google.android.apps.auto.sdk.CarActivity;

import me.aap.fermata.FermataApplication;
import me.aap.fermata.R;
import me.aap.fermata.ui.activity.MainActivityDelegate;
import me.aap.utils.concurrent.ReschedulableTask;

/**
 * @author Andrey Pavlenko
 */
public class MirrorActivity extends CarActivity implements SurfaceHolder.Callback {
	private static final String PREF_ZOOM_FILL = "MIRROR_ZOOM_FILL";
	private MirrorDisplay md;
	private SurfaceContainer sc;
	private FrameLayout container;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		md = MirrorDisplay.get();
		MainActivityDelegate.setTheme(this, true);
		var s = new SurfaceView(this);
		var tb = new ToolBar(this, this::toggleZoomFill);
		var v = new FrameLayout(this) {
			@SuppressLint("ClickableViewAccessibility")
			@Override
			public boolean onTouchEvent(MotionEvent e) {
				if (sc != null) md.setSurface(sc);
				tb.show();
				// The mirror maps touches from surface coordinates. When zoomed to fill,
				// the surface is larger than this view and starts at a negative offset.
				float dx = -s.getLeft();
				float dy = -s.getTop();
				e.offsetLocation(dx, dy);
				try {
					return md.motionEvent(e);
				} finally {
					e.offsetLocation(-dx, -dy);
				}
			}

			@Override
			protected void onMeasure(int widthSpec, int heightSpec) {
				super.onMeasure(widthSpec, heightSpec);
				var size = surfaceSize(getMeasuredWidth(), getMeasuredHeight());
				s.measure(MeasureSpec.makeMeasureSpec(size.x, MeasureSpec.EXACTLY),
						MeasureSpec.makeMeasureSpec(size.y, MeasureSpec.EXACTLY));
			}
		};
		// Centred, so a surface larger than the car area is cropped evenly on both sides.
		s.setLayoutParams(new FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT, Gravity.CENTER));
		s.getHolder().addCallback(this);
		v.addView(s);
		v.addView(tb);
		v.setLayoutParams(new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
		container = v;
		setContentView(v);
	}

	@Override
	public void onDestroy() {
		md.release();
		md = null;
		super.onDestroy();
	}

	@Override
	public void onResume() {
		super.onResume();
		if (sc != null) md.setSurface(sc);
	}

	@Override
	public void onPause() {
		super.onPause();
		if (MirrorServiceFS.sc != null) md.setSurface(MirrorServiceFS.sc);
	}

	private static boolean isZoomFill() {
		return FermataApplication.get().getDefaultSharedPreferences()
				.getBoolean(PREF_ZOOM_FILL, true);
	}

	private void toggleZoomFill() {
		FermataApplication.get().getDefaultSharedPreferences().edit()
				.putBoolean(PREF_ZOOM_FILL, !isZoomFill()).apply();
		if (container != null) container.requestLayout();
	}

	/**
	 * Size of the mirror surface for a car area of w x h.
	 * Fit: the area itself, so the system letterboxes the phone image inside it.
	 * Fill: the smallest rectangle with the phone's aspect ratio that covers the area, so the
	 * image fills it edge to edge and the excess is cropped.
	 */
	private static Point surfaceSize(int w, int h) {
		var size = new Point(w, h);
		if ((w <= 0) || (h <= 0) || !isZoomFill()) return size;
		var wm = (WindowManager) FermataApplication.get().getSystemService(WINDOW_SERVICE);
		var real = new Point();
		wm.getDefaultDisplay().getRealSize(real);
		float lng = Math.max(real.x, real.y);
		float shrt = Math.min(real.x, real.y);
		if (shrt <= 0) return size;
		// The phone is mirrored in landscape when the car area is wider than tall
		// (see MirrorDisplay.started), so cover the area at that orientation's aspect ratio.
		float aspect = (w > h) ? lng / shrt : shrt / lng;
		if (w < h * aspect) size.x = Math.round(h * aspect);
		else size.y = Math.round(w / aspect);
		return size;
	}

	@Override
	public void surfaceCreated(@NonNull SurfaceHolder h) {
		var r = h.getSurfaceFrame();
		sc = new SurfaceContainer(h.getSurface(), r.width(), r.height(),
				getResources().getDisplayMetrics().densityDpi);
		md.setSurface(sc);
	}

	@Override
	public void surfaceChanged(@NonNull SurfaceHolder h, int format, int width, int height) {
		sc = new SurfaceContainer(h.getSurface(), width, height,
				getResources().getDisplayMetrics().densityDpi);
		md.setSurface(sc);
	}

	@Override
	public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
		if (sc != null) {
			if (md != null) md.releaseSurface(sc);
			sc = null;
		}
	}

	static void onHomeButtonClick() {
		if (LauncherActivity.getActiveInstance() == null) startLauncher();
		else homeScreen();
	}

	static void onBackButtonClick() {
		var d = EventDispatcher.get();
		if (!d.back()) {
			var vm = (WindowManager) FermataApplication.get().getSystemService(WINDOW_SERVICE);
			var size = new Point();
			vm.getDefaultDisplay().getRealSize(size);
			var y = size.y / 2f;
			var time = uptimeMillis();
			d.motionEvent(time, time, MotionEvent.ACTION_DOWN, size.x, y);
			d.motionEvent(time, time + 10, MotionEvent.ACTION_MOVE, size.x * 0.9f, y);
			d.motionEvent(time, time + 20, MotionEvent.ACTION_MOVE, size.x * 0.8f, y);
			d.motionEvent(time, time + 30, MotionEvent.ACTION_MOVE, size.x * 0.7f, y);
			d.motionEvent(time, time + 40, MotionEvent.ACTION_MOVE, size.x * 0.6f, y);
			d.motionEvent(time, time + 50, MotionEvent.ACTION_UP, size.x * 0.5f, y);
		}
		disableAccelRotation();
	}

	private static void startLauncher() {
		var ctx = FermataApplication.get();
		Intent intent = new Intent(ctx, LauncherActivity.class);
		intent.setFlags(FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_SINGLE_TOP);
		ctx.startActivity(intent);
	}

	private static void homeScreen() {
		if (!EventDispatcher.get().home()) {
			var ctx = FermataApplication.get();
			Intent intent = new Intent(Intent.ACTION_MAIN);
			intent.addCategory(Intent.CATEGORY_HOME);
			intent.setFlags(FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_SINGLE_TOP);
			ctx.startActivity(intent);
		}
		disableAccelRotation();
	}

	private static final class ToolBar extends LinearLayout {
		private final ReschedulableTask delayedHide = new ReschedulableTask() {
			@Override
			protected void perform() {
				setVisibility(GONE);
			}
		};
		private final float moveTolerance;
		private final Animation animation;
		private final float minX;
		private final float maxX;
		private final float minY;
		private final float maxY;
		private final int iconSize;
		private long downTime;
		private float downX, downY;
		private final Runnable onToggleZoom;
		private final ImageView zoomButton;
		private View downButton;
		private boolean moving;


		ToolBar(Context ctx, Runnable onToggleZoom) {
			super(ctx);
			var pad = toPx(ctx, 5);
			var dm = ctx.getResources().getDisplayMetrics();
			minX = pad;
			maxX = dm.widthPixels - pad;
			minY = pad;
			maxY = dm.heightPixels - pad;
			iconSize = (int) Math.max(Math.min(dm.widthPixels, dm.heightPixels) / 8f, toPx(ctx, 20));
			setLayoutParams(new FrameLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
			this.onToggleZoom = onToggleZoom;
			var icons = new int[]{zoomIcon(), R.drawable.home, R.drawable.back};
			setX(dm.widthPixels - iconSize * icons.length - pad);
			setY(pad);

			var iconPad = iconSize / 4;
			for (var icon : icons) {
				var v = new AppCompatImageView(ctx);
				addView(v);
				v.setId(icon);
				v.setImageResource(icon);
				v.setBackgroundResource(R.drawable.oval_bg);
				v.setPadding(iconPad, iconPad, iconPad, iconPad);
				v.setLayoutParams(new LinearLayout.LayoutParams(iconSize, iconSize));
				v.setAdjustViewBounds(true);
				v.setScaleType(ImageView.ScaleType.FIT_CENTER);
			}
			zoomButton = (ImageView) getChildAt(0);

			moveTolerance = toPx(ctx, 10);
			animation = AnimationUtils.loadAnimation(ctx, me.aap.utils.R.anim.button_press);
			delayedHide.schedule(5000);
		}

		void show() {
			setVisibility(VISIBLE);
			delayedHide.schedule(5000);
		}

		@SuppressLint("ClickableViewAccessibility")
		@Override
		public boolean onTouchEvent(MotionEvent e) {
			show();
			switch (e.getActionMasked()) {
				case MotionEvent.ACTION_DOWN -> {
					downTime = uptimeMillis();
					downX = e.getRawX();
					downY = e.getRawY();
					downButton = getChildAt(getButtonAt(e.getX()));
					downButton.startAnimation(animation);
					return true;
				}
				case MotionEvent.ACTION_MOVE -> {
					if ((downButton != null) && ((Math.abs(e.getRawX() - downX) >= moveTolerance) ||
							(Math.abs(e.getRawY() - downY) >= moveTolerance))) {
						downButton.clearAnimation();
					}
					int w = getWidth();
					int h = getHeight();
					var newX = Math.max(minX, Math.min(maxX - w, e.getRawX() - w / 2f));
					var newY = Math.max(minY, Math.min(maxY - h, e.getRawY() - h / 2f));
					animate().x(newX).y(newY).setDuration(0).start();
					moving = true;
					return true;
				}
				case MotionEvent.ACTION_UP -> {
					if (moving) {
						moving = false;
						if ((Math.abs(e.getRawX() - downX) >= moveTolerance) ||
								(Math.abs(e.getRawY() - downY) >= moveTolerance)) {
							return true;
						}
					}
					if ((uptimeMillis() - downTime) < 400) handleClick(e.getX());
					else handleLongClick(e.getX());
					return true;
				}
				default -> {
					return super.onTouchEvent(e);
				}
			}
		}

		private int getButtonAt(float x) {
			return Math.max(0, Math.min(getChildCount() - 1, (int) (x / iconSize)));
		}

		private void handleClick(float x) {
			switch (getButtonAt(x)) {
				case 0 -> toggleZoom();
				case 1 -> onHomeButtonClick();
				default -> onBackButtonClick();
			}
		}

		private void handleLongClick(float x) {
			switch (getButtonAt(x)) {
				case 0 -> toggleZoom();
				case 1 -> homeScreen();
				default -> onBackButtonClick();
			}
		}

		private void toggleZoom() {
			onToggleZoom.run();
			zoomButton.setImageResource(zoomIcon());
		}

		/** The icon shows what a tap will do. */
		private static int zoomIcon() {
			return isZoomFill() ? R.drawable.mirror_zoom_fit : R.drawable.mirror_zoom_fill;
		}
	}
}
