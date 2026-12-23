package me.aap.fermata.auto;

import com.google.android.apps.auto.sdk.CarActivity;

/**
 * Mirror of the whole phone screen that can be opened beside a navigation app. Android Auto shows
 * only one navigation app at a time and {@link MirrorServicePhone} is one, but only navigation apps
 * can use the full screen.
 */
public class MirrorServicePhoneSplit extends MirrorService {

	@Override
	public Class<? extends CarActivity> getCarActivity() {
		return PhoneActivity.class;
	}

	public static class PhoneActivity extends MirrorActivity {
		@Override
		boolean isWholePhone() {
			return true;
		}
	}
}
