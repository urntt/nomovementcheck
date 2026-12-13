package com.urntt.nomovementcheck.client;

import com.urntt.nomovementcheck.NoMovementCheck;

/**
 * What the mod knows about its optional OneConfig entry, without referring to OneConfig.
 *
 * <p>Only {@code com.urntt.nomovementcheck.client.compat.oneconfig} refers to OneConfig. OneConfig calls that
 * package's entrypoint only when it is installed, so the mod runs without OneConfig.
 */
public final class OneConfigBridge {
	/** OneConfig's mod ID. */
	public static final String MOD_ID = "oneconfig";
	/**
	 * The ID of the mod's entry in OneConfig, which is also the name of OneConfig's file for it. OneConfig keeps its
	 * files in the same config directory as the mod's own {@code nomovementcheck.json}, so the name says whose file
	 * it is. The settings belong to the server, so OneConfig's file holds no options.
	 */
	public static final String CONFIG_FILE_NAME = NoMovementCheck.MOD_ID + "-oneconfig.json";
	/** Name of the button's method, which is also the button's key in OneConfig's config tree. */
	public static final String OPEN_SETTINGS_PROPERTY = "openSettings";

	/** Set once OneConfig has called the entrypoint. Only used on the client thread. */
	private static boolean available;

	private OneConfigBridge() {
	}

	/** Called by the OneConfig entrypoint once the entry is registered. */
	public static void markAvailable() {
		available = true;
	}

	/** Whether OneConfig is installed and lists the mod. */
	public static boolean isAvailable() {
		return available;
	}
}
