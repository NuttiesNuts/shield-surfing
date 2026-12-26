package uk.sigma_co.shield_surfing.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import uk.sigma_co.shield_surfing.client.rendering.SurfableRenderData;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfState;
import uk.sigma_co.shield_surfing.util.MthUtil;

public class SurfableBodyTransform {
	private static final float MODEL_SCALE = 1.25f;
	public static final float TRICK_PIVOT = 0.9f;

	public static Quaternionf trickRotation(float flip, float spin, float yaw) {
		return Axis.YP.rotationDegrees(-spin).mul(new Quaternionf().rotationAxis(-flip * Mth.DEG_TO_RAD, -Mth.cos(yaw), 0, -Mth.sin(yaw)));
	}

	public static void followBody(PoseStack poseStack, EntityModel<?> model, boolean surfing) {
		if(!(model instanceof PlayerModel pm) || !surfing) return;
		pm.body.translateAndRotate(poseStack);
	}

	public static void apply(PoseStack poseStack, SurfableRenderData.Ride state) {
		float yaw = state.yaw();
		poseStack.translate(0, state.offsetY(), 0);
		poseStack.rotate(state.tilt());
		poseStack.rotate(new Quaternionf().rotationAxis(state.lean() * Mth.DEG_TO_RAD, -Mth.sin(yaw), 0, Mth.cos(yaw)));
		if (state.flip() == 0 && state.spin() == 0) return;
		poseStack.translate(0, TRICK_PIVOT, 0);
		poseStack.rotate(trickRotation(state.flip(), state.spin(), yaw));
		poseStack.translate(0, -TRICK_PIVOT, 0);
	}

	public static void applyModel(PoseStack poseStack, float bodyRot) { // used in 1st person
//		float scale = player.getScale();
//		poseStack.scale(scale, scale, scale);

		poseStack.rotate(Axis.XP.rotationDegrees(-90));
		poseStack.rotate(Axis.ZP.rotationDegrees(-90 - bodyRot));
		poseStack.rotate(Axis.YP.rotationDegrees(180));
		poseStack.translate(0.625,-1.5,0.5); //offset
		Vector3f modelScale  = new Vector3f(MODEL_SCALE);
		poseStack.scale(modelScale.x, modelScale.y, modelScale.z);
	}
	public static void applyModel(PoseStack poseStack) {
//		float scale = player.getScale();
//		poseStack.scale(scale, scale, scale);

		poseStack.rotate(Axis.XP.rotationDegrees(90));
		poseStack.rotate(Axis.ZP.rotationDegrees(-90));
		poseStack.rotate(Axis.YP.rotationDegrees(180));
		poseStack.translate(0.7,0.5,0.5); //offset
		Vector3f modelScale  = new Vector3f(MODEL_SCALE);
		poseStack.scale(modelScale.x, modelScale.y, modelScale.z);
	}
}
