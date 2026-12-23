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
import android.view.MotionEvent;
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
import me.aap.fermata.auto.MirrorView.Zoom;
import me.aap.fermata.ui.activity.MainActivityDelegate;
import me.aap.utils.concurrent.ReschedulableTask;

/**
 * @author Andrey Pavlenko
 */
public class MirrorActivity extends CarActivity implements MirrorView.Listener {
	private MirrorDisplay md;
	private MirrorView view;

	/** Share the whole phone screen instead of a single app. */
	boolean isWholePhone() {
		return false;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		md = MirrorDisplay.get();
		MainActivityDelegate.setTheme(this, true);
		var zoom = isWholePhone() ? Zoom.WHOLE_PHONE_SPLIT : Zoom.SPLIT;
		var tb = new ToolBar(this, zoom, () -> {
			zoom.toggle();
			view.requestLayout();
		});
		view = new MirrorView(this, zoom, this) {
			@SuppressLint("ClickableViewAccessibility")
			@Override
			public boolean onTouchEvent(MotionEvent e) {
				mirror();
				tb.show();
				// The mirror maps touches from surface coordinates
				float dx = -getSurfaceX();
				float dy = -getSurfaceY();
				e.offsetLocation(dx, dy);
				try {
					return md.motionEvent(e);
				} finally {
					e.offsetLocation(-dx, -dy);
				}
			}
		};
		view.addView(tb);
		view.setLayoutParams(new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
		setContentView(view);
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
		mirror();
	}

	@Override
	public void onPause() {
		super.onPause();
		MirrorServiceFS.mirrorActive();
	}

	private void mirror() {
		var sc = view.getSurface();
		if (sc != null) md.setSurface(sc, isWholePhone(), view.isLandscape());
	}

	@Override
	public void onMirrorSurfaceChanged(@NonNull SurfaceContainer sc) {
		if (md != null) mirror();
	}

	@Override
	public void onMirrorSurfaceDestroyed(@NonNull SurfaceContainer sc) {
		if (md != null) md.releaseSurface(sc);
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
		private final Zoom zoom;
		private final Runnable onToggleZoom;
		private final ImageView zoomButton;
		private View downButton;
		private boolean moving;


		ToolBar(Context ctx, Zoom zoom, Runnable onToggleZoom) {
			super(ctx);
			this.zoom = zoom;
			var pad = toPx(ctx, 5);
			var dm = ctx.getResources().getDisplayMetrics();
			minX = pad;
			maxX = dm.widthPixels - pad;
			minY = pad;
			maxY = dm.heightPixels - pad;
			iconSize = (int) Math.max(Math.min(dm.widthPixels, dm.heightPixels) / 8f, toPx(ctx, 20));
			setLayoutParams(new FrameLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
			this.onToggleZoom = onToggleZoom;
			var icons = new int[]{zoom.getIcon(), R.drawable.home, R.drawable.back};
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
			zoomButton.setImageResource(zoom.getIcon());
		}
	}
}
