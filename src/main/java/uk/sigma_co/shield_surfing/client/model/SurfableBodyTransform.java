package uk.sigma_co.shield_surfing.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

public class SurfableBodyTransform {
	public static final float TRICK_PIVOT = 0.9f;

	public static Quaternionf trickRotation(float flip, float spin, float yaw) {
		return Axis.YP.rotationDegrees(-spin).mul(new Quaternionf().rotationAxis(-flip * Mth.DEG_TO_RAD, -Mth.cos(yaw), 0, -Mth.sin(yaw)));
	}

	public static void followBody(PoseStack poseStack, EntityModel<?> model, boolean surfing) {
		if(!(model instanceof PlayerModel pm) || !surfing) return;
		pm.body.translateAndRotate(poseStack);
	}
}
