package uk.sigma_co.shield_surfing.client.trail;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import uk.sigma_co.shield_surfing.client.model.SurfableBodyTransform;
import uk.sigma_co.shield_surfing.client.rendering.SurfableLayer;
import uk.sigma_co.shield_surfing.client.rendering.SurfableRenderData;
import uk.sigma_co.shield_surfing.client.rendering.SurfingPose;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfState;

public final class SurfFeet {

	@Nullable
	private static PlayerModel model;

	private SurfFeet() {}

	public static Vec3[] positions(Player player) {
		PlayerModel m = model();
		float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
		SurfableRenderData data = SurfableRenderData.extract(player, partialTick);
		SurfState state = SurfPhysics.state(player);

		if (data == null) return null;

		SurfingPose.ride(m, data.ride());

		PoseStack ps = new PoseStack();
		SurfableBodyTransform.apply(ps, data.ride());
		SurfableBodyTransform.applyModel(ps, SurfPhysics.bodyRot(player, state.getHeading()));

		if (!SurfPhysics.isSurfing(player)) {
			return null;
		}

		SurfableLayer.applyBoard(ps, m);
		Vector3f c = ps.last().pose().transformPosition(0, 0, 0, new Vector3f());
		Vec3 center = new Vec3(player.getX() + c.x, player.getY() + c.y, player.getZ() + c.z);
		return new Vec3[]{center, center};

	}

	private static PlayerModel model() {
		if (model == null)
			model = new PlayerModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.PLAYER), false);
		return model;
	}
}
