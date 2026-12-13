package com.urntt.nomovementcheck.gametest;

import com.urntt.nomovementcheck.client.OneConfigBridge;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.polyfrost.oneconfig.api.config.v1.ConfigManager;
import org.polyfrost.oneconfig.api.config.v1.Tree;

/**
 * Reads the mod's entry in OneConfig for {@link SettingsGameTest}.
 *
 * <p>Only call these while OneConfig is installed, on the client thread. The run without OneConfig then never loads
 * this class, which refers to OneConfig.
 */
final class OneConfigEntry {
	/** Metadata key under which OneConfig keeps the action of a button. */
	private static final String BUTTON_ACTION = "runnable";
	/** Metadata key under which OneConfig keeps what its "Open original menu" runs for the mod. */
	private static final String ORIGINAL_SCREEN = "open_original_screen";

	private OneConfigEntry() {
	}

	static boolean isListed() {
		return tree() != null;
	}

	static boolean hasSettingsButton() {
		Tree tree = tree();
		return tree != null && tree.getProp(OneConfigBridge.OPEN_SETTINGS_PROPERTY) != null;
	}

	/** What OneConfig runs when the settings button on the mod's page is clicked. */
	static Runnable settingsButton() {
		Runnable action = Objects.requireNonNull(tree(), "OneConfig should list the mod")
				.getProp(OneConfigBridge.OPEN_SETTINGS_PROPERTY)
				.getMetadata(BUTTON_ACTION);
		return Objects.requireNonNull(action, "the OneConfig button should have an action");
	}

	/** What OneConfig runs for its "Open original menu" for the mod. */
	static Runnable originalScreen() {
		Runnable action = Objects.requireNonNull(tree(), "OneConfig should list the mod").getMetadata(ORIGINAL_SCREEN);
		return Objects.requireNonNull(action, "OneConfig should offer the mod's own screen");
	}

	private static @Nullable Tree tree() {
		return ConfigManager.active().get(OneConfigBridge.CONFIG_FILE_NAME);
	}
}
