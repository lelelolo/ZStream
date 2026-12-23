package me.aap.fermata.auto;

/**
 * Full screen mirror of the whole phone screen.
 */
public class MirrorServicePhone extends MirrorServiceFS {

	@Override
	boolean isWholePhone() {
		return true;
	}
}
