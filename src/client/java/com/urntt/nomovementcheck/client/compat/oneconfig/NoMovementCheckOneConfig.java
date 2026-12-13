package com.urntt.nomovementcheck.client.compat.oneconfig;

import com.urntt.nomovementcheck.NoMovementCheck;
import com.urntt.nomovementcheck.client.NoMovementCheckClient;
import com.urntt.nomovementcheck.client.OneConfigBridge;
import net.minecraft.client.Minecraft;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Button;

/**
 * The mod's page in OneConfig: a button that requests the server's settings, like the key binding does. The settings
 * belong to the server, so the page holds no options of its own.
 */
final class NoMovementCheckOneConfig extends Config {
	NoMovementCheckOneConfig() {
		super(OneConfigBridge.CONFIG_FILE_NAME, "/assets/" + NoMovementCheck.MOD_ID + "/icon.png", NoMovementCheck.MOD_ID,
				Category.UTILITY);
	}

	// OneConfig translates the title, description, and text because they are translation keys.
	// The method's name is OneConfigBridge.OPEN_SETTINGS_PROPERTY.
	@Button(
			title = "options.nomovementcheck.oneconfig.open_settings",
			description = "options.nomovementcheck.oneconfig.open_settings.description",
			text = "options.nomovementcheck.oneconfig.open")
	private void openSettings() {
		NoMovementCheckClient.requestSettings(Minecraft.getInstance());
	}
}
