package com.urntt.nomovementcheck.client.compat.oneconfig;

import com.urntt.nomovementcheck.client.NoMovementCheckClient;
import com.urntt.nomovementcheck.client.OneConfigBridge;
import net.minecraft.client.Minecraft;
import org.polyfrost.oneconfig.api.config.v1.ConfigEntrypoint;

/**
 * OneConfig's entrypoint ({@value ConfigEntrypoint#ENTRYPOINT}), which OneConfig calls only when it is installed.
 */
public final class OneConfigIntegration implements ConfigEntrypoint {
	@Override
	public void registerConfigs(final Context context) {
		context.register(new NoMovementCheckOneConfig());
		// OneConfig's "Open original menu" for the mod does what the button on the mod's page does.
		context.originalScreen(() -> NoMovementCheckClient.requestSettings(Minecraft.getInstance()));
		OneConfigBridge.markAvailable();
	}
}
