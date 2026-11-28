package com.urntt.nomovementcheck.client;

import com.urntt.nomovementcheck.NoMovementCheck;
import net.minecraft.client.Minecraft;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Button;

/**
 * The entry in OneConfig's mod list: a button that requests the server's settings, like the key binding does.
 *
 * <p>This is the only class that refers to OneConfig. {@link NoMovementCheckClient} loads it only when OneConfig is
 * installed, so the mod runs without OneConfig. The settings belong to the server, so the entry holds no options of
 * its own; OneConfig still keeps an empty file for it in its profile directory.
 */
public final class OneConfigIntegration extends Config {
	/** The ID OneConfig uses for this entry and its file. */
	public static final String ID = NoMovementCheck.MOD_ID;
	/** Name of the button's method, which is also the button's key in OneConfig's config tree. */
	public static final String OPEN_SETTINGS_BUTTON = "openSettings";

	private OneConfigIntegration() {
		super(ID, "/assets/" + NoMovementCheck.MOD_ID + "/icon.png", NoMovementCheck.MOD_ID, Category.UTILITY);
	}

	/**
	 * Adds the entry to OneConfig. OneConfig translates the title, description, and text below because they are
	 * translation keys.
	 */
	static void register() {
		new OneConfigIntegration().preload();
	}

	@Button(
			title = "options.nomovementcheck.oneconfig.open_settings",
			description = "options.nomovementcheck.oneconfig.open_settings.description",
			text = "options.nomovementcheck.oneconfig.open")
	private void openSettings() {
		NoMovementCheckClient.requestSettings(Minecraft.getInstance());
	}
}
