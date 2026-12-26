package uk.sigma_co.shield_surfing.client.rendering;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderPassRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelSubmitContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import uk.sigma_co.shield_surfing.client.model.SurfableBodyTransform;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfState;

public class FirstPersonRenderer {
	private static PlayerModel rider;

	private static PlayerModel rider() {
		if(rider == null) rider = new PlayerModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.PLAYER), false);
		return rider;
	}
	public static void submit(LevelSubmitContext context) {
		if (ShieldSurfingClientConfig.SHOW_WORN_GEAR.isTrue()) {
			var mc = Minecraft.getInstance();
			LocalPlayer player = mc.player;
			if (player != null && !context.gameRenderer().mainCamera().isDetached() && context.gameRenderer().mainCamera().entity() == player) {
				SurfState state = SurfPhysics.state(player);
				ItemStack worn = player.getItemBySlot(EquipmentSlot.OFFHAND);
				boolean isGear = SurfableRenderData.isSurfableItem(worn);
				if(!isGear || !state.isActive()) return;

				float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
				SurfableRenderData data = SurfableRenderData.extract(player, partialTick);
				if (data == null) return;

				PlayerModel rider = rider();
				SurfingPose.ride(rider, data.ride());

				Vec3 offset = player.getPosition(partialTick).subtract(context.gameRenderer().mainCamera().position());
				PoseStack ps = context.poseStack();
				ps.pushPose();
				ps.translate(offset.x, offset.y, offset.z);
				SurfableBodyTransform.apply(ps, data.ride());
				SurfableBodyTransform.applyModel(ps, SurfPhysics.bodyRot(player, state.getHeading(partialTick)));
				SurfableLayer.applyBoard(ps, rider);
				ItemStackRenderState item = SurfableRenderData.extract(player, partialTick).boardItem();
				int light = mc.getEntityRenderDispatcher().getPackedLightCoords(player, partialTick);
				item.submit(ps, context.submitNodeCollector(), light, OverlayTexture.NO_OVERLAY, 0);				ps.popPose();
			}
		}
	}
}
