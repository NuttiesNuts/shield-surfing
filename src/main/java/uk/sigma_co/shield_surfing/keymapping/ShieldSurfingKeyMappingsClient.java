package uk.sigma_co.shield_surfing.keymapping;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfState;

public class ShieldSurfingKeyMappingsClient implements ClientModInitializer {

	KeyMapping.Category CATEGORY = KeyMapping.Category.register(
		ShieldSurfing.id("shield_surfing")
	);

	KeyMapping startSurfingKey = KeyMappingHelper.registerKeyMapping(
		new KeyMapping(
			"key." + ShieldSurfing.ID + ".start_surfing",
			InputConstants.Type.KEYBOARD,
			InputConstants.KEY_C,
			this.CATEGORY
		));

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null) return;

			SurfState state = SurfPhysics.state(client.player);
			boolean wants = state.wantsToSurf();

			if (ShieldSurfingClientConfig.KEYBIND_TYPE.get() == ShieldSurfingClientConfig.KeybindType.HOLD) {
				wants = this.startSurfingKey.isDown();
			} else {
				while (this.startSurfingKey.consumeClick()) {
					wants = !wants;
				}
			}

			if (!SurfPhysics.canSurf(client .player)) {
				wants = false;
			}

			if (wants != state.wantsToSurf()) {
				state.setWantsToSurf(wants);
			}
		});
	}
}
