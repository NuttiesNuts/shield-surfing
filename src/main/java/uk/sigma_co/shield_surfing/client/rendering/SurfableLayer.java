package uk.sigma_co.shield_surfing.client.rendering;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import uk.sigma_co.shield_surfing.client.model.SurfableBodyTransform;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

public class SurfableLayer extends RenderLayer<AvatarRenderState, PlayerModel> {

	public SurfableLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
		super(parent);
	}

	@Override
	public void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, float yRot, float xRot) {
		SurfableRenderData data = ((FabricRenderState) state).getData(SurfableRenderData.KEY);
		if (data == null || state.isInvisible) return;

		pose.pushPose();
		applyBoard(pose, getParentModel());
		SurfableBodyTransform.applyModel(pose);
		data.boardItem().submit(pose, collector, light, OverlayTexture.NO_OVERLAY, state.outlineColor);
		pose.popPose();
	}

	public static void applyBoard(PoseStack poseStack, PlayerModel rider) {
		Vector3f right = foot(rider.rightLeg);
		Vector3f left = foot(rider.leftLeg);
		poseStack.translate((right.x + left.x) / 32f, (right.y + left.y) / 32f, (right.z + left.z) / 32f);
		float roll = (float) Mth.atan2(left.y - right.y, left.x - right.x);
		if (roll != 0) poseStack.rotate(Axis.ZP.rotation(roll));
	}

	private static Vector3f foot(ModelPart leg) {
		return new Quaternionf().rotationZYX(leg.zRot, leg.yRot, leg.xRot).transform(new Vector3f(0, 12, 0)).add(leg.x, leg.y, leg.z);
	}
}
