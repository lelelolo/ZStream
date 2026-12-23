package me.aap.fermata.auto;

import static android.content.Context.WINDOW_SERVICE;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.view.Gravity;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import android.widget.FrameLayout;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.car.app.SurfaceContainer;

import me.aap.fermata.FermataApplication;
import me.aap.fermata.R;

/**
 * Shows the phone picture in the car. The picture either fits inside this view or is enlarged, with
 * the excess cropped evenly on both sides.
 */
@SuppressLint("ViewConstructor")
class MirrorView extends FrameLayout implements SurfaceHolder.Callback {
	// Most videos have this aspect ratio and leave black bars on the sides of the phone screen
	private static final float VIDEO_ASPECT = 16f / 9f;
	private final SurfaceView surfaceView;
	private final Listener listener;
	private final Zoom zoom;
	@Nullable
	private SurfaceContainer surface;

	interface Listener {
		void onMirrorSurfaceChanged(@NonNull SurfaceContainer sc);

		void onMirrorSurfaceDestroyed(@NonNull SurfaceContainer sc);
	}

	/** Fit or fill, remembered for each car icon. */
	enum Zoom {
		SPLIT("MIRROR_ZOOM_FILL", true),
		FULL_SCREEN("MIRROR_ZOOM_FILL_FS", true),
		// The edges of the phone screen have buttons that must not be cropped
		WHOLE_PHONE("MIRROR_ZOOM_FILL_PHONE", false),
		WHOLE_PHONE_SPLIT("MIRROR_ZOOM_FILL_PHONE_SPLIT", false);

		private final String pref;
		private final boolean fillByDefault;

		Zoom(String pref, boolean fillByDefault) {
			this.pref = pref;
			this.fillByDefault = fillByDefault;
		}

		boolean isFill() {
			return FermataApplication.get().getDefaultSharedPreferences()
					.getBoolean(pref, fillByDefault);
		}

		void toggle() {
			FermataApplication.get().getDefaultSharedPreferences().edit()
					.putBoolean(pref, !isFill()).apply();
		}

		/** The icon of the zoom button shows what a tap will do. */
		@DrawableRes
		int getIcon() {
			return isFill() ? R.drawable.mirror_zoom_fit : R.drawable.mirror_zoom_fill;
		}
	}

	MirrorView(Context ctx, Zoom zoom, Listener listener) {
		super(ctx);
		this.listener = listener;
		this.zoom = zoom;
		surfaceView = new SurfaceView(ctx);
		surfaceView.setLayoutParams(new LayoutParams(MATCH_PARENT, MATCH_PARENT, Gravity.CENTER));
		surfaceView.getHolder().addCallback(this);
		addView(surfaceView);
	}

	/** The surface to mirror to or null if not available. */
	@Nullable
	SurfaceContainer getSurface() {
		return surface;
	}

	/**
	 * Position of the surface in this view. When zoomed to fill, the surface is larger than the
	 * view and starts at a negative offset.
	 */
	float getSurfaceX() {
		return surfaceView.getLeft();
	}

	float getSurfaceY() {
		return surfaceView.getTop();
	}

	/** Whether the phone is to be mirrored in landscape. */
	final boolean isLandscape() {
		return isLandscape(getWidth(), getHeight());
	}

	/** Whether the phone is to be mirrored in landscape when this view is w x h. */
	boolean isLandscape(int w, int h) {
		return w > h;
	}

	@Override
	protected void onMeasure(int widthSpec, int heightSpec) {
		super.onMeasure(widthSpec, heightSpec);
		var size = surfaceSize(getMeasuredWidth(), getMeasuredHeight());
		surfaceView.measure(MeasureSpec.makeMeasureSpec(size.x, MeasureSpec.EXACTLY),
				MeasureSpec.makeMeasureSpec(size.y, MeasureSpec.EXACTLY));
	}

	/**
	 * Size of the mirror surface for a car area of w x h.
	 * Fit: the area itself, so the system letterboxes the phone image inside it.
	 * Fill: a rectangle that is larger than the area, so the image is enlarged and the excess is
	 * cropped. In landscape, only the bars beside a video are cropped and never the video itself, even
	 * if this leaves black bars above and below it. The height stays the same for this reason and for
	 * an app that turns the phone upright.
	 */
	private Point surfaceSize(int w, int h) {
		var size = new Point(w, h);
		if ((w <= 0) || (h <= 0) || !zoom.isFill()) return size;
		var wm = (WindowManager) FermataApplication.get().getSystemService(WINDOW_SERVICE);
		var real = new Point();
		wm.getDefaultDisplay().getRealSize(real);
		float lng = Math.max(real.x, real.y);
		float shrt = Math.min(real.x, real.y);
		if (shrt <= 0) return size;
		boolean landscape = isLandscape(w, h);
		// A landscape picture would lose most of its width in an upright area
		if (landscape != (w > h)) return size;
		// Cover the area at the aspect ratio the phone is mirrored in (see MirrorDisplay.started)
		float aspect = landscape ? lng / shrt : shrt / lng;
		if (w < h * aspect) {
			float height = landscape ? Math.min(h, w / Math.min(aspect, VIDEO_ASPECT)) : h;
			size.x = Math.round(height * aspect);
		} else {
			size.y = Math.round(w / aspect);
		}
		return size;
	}

	@Override
	public void surfaceCreated(@NonNull SurfaceHolder h) {
		var r = h.getSurfaceFrame();
		surfaceChanged(h, 0, r.width(), r.height());
	}

	@Override
	public void surfaceChanged(@NonNull SurfaceHolder h, int format, int width, int height) {
		if ((surface != null) && (surface.getSurface() == h.getSurface()) &&
				(surface.getWidth() == width) && (surface.getHeight() == height)) return;
		surface = new SurfaceContainer(h.getSurface(), width, height,
				getResources().getDisplayMetrics().densityDpi);
		listener.onMirrorSurfaceChanged(surface);
	}

	@Override
	public void surfaceDestroyed(@NonNull SurfaceHolder h) {
		var sc = surface;
		surface = null;
		if (sc != null) listener.onMirrorSurfaceDestroyed(sc);
	}
}
