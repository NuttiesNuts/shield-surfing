package uk.sigma_co.shield_surfing.client;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.client.rendering.FirstPersonRenderer;
import uk.sigma_co.shield_surfing.client.rendering.SurfableLayer;
import uk.sigma_co.shield_surfing.client.sound.ShieldSurfingSoundManager;
import uk.sigma_co.shield_surfing.client.trail.SurfTrails;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;

public class ShieldSurfingClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		ConfigRegistry.INSTANCE.register(ShieldSurfing.ID, ModConfig.Type.CLIENT, ShieldSurfingClientConfig.SPEC);
		ConfigScreenFactoryRegistry.INSTANCE.register(ShieldSurfing.ID, ConfigurationScreen::new);

		LivingEntityRenderLayerRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
			if (renderer instanceof AvatarRenderer<?> avatar) {
				helper.register(new SurfableLayer(avatar));
			}
		});

		ClientTickEvents.END_CLIENT_TICK.register((client) -> {
				ShieldSurfingSoundManager.tick();
				SurfTrails.tick();
			});
		LevelRenderEvents.COLLECT_SUBMITS.register((context) -> {
			FirstPersonRenderer.submit(context);
			SurfTrails.submit(context);
		});
	}
}
