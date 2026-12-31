package uk.sigma_co.shield_surfing.keymapping;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.data_attachment.SurfingDataAttachmentTypes;
import uk.sigma_co.shield_surfing.networking.protocol.ServerboundWantsToSurfPacket;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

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

			boolean current = client.player.getAttachedOrElse(SurfingDataAttachmentTypes.WANTS_TO_SURF, false);
			boolean wants = current;

			if (ShieldSurfingClientConfig.KEYBIND_TYPE.get() == ShieldSurfingClientConfig.KeybindType.HOLD) {
				wants = this.startSurfingKey.isDown();
			} else {
				while (this.startSurfingKey.consumeClick()) {
					wants = !wants;
				}
			}

			if (!SurfPhysics.canSurf(client.player)) {
				wants = false;
			}

			if (wants != current) {
				client.player.setAttached(SurfingDataAttachmentTypes.WANTS_TO_SURF, wants);
				ClientPlayNetworking.send(new ServerboundWantsToSurfPacket(wants));
			}
		});
	}
}
