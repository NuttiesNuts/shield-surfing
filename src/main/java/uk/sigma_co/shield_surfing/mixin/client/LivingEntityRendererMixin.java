package uk.sigma_co.shield_surfing.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uk.sigma_co.shield_surfing.client.model.SurfableBodyTransform;
import uk.sigma_co.shield_surfing.client.rendering.SurfableRenderData;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
	private static final String SUBMIT = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;"
		+ "Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;"
		+ "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V";

	private static SurfableRenderData.Ride shield_surfing$ride(LivingEntityRenderState state) {
		SurfableRenderData data = state.getData(SurfableRenderData.KEY);
		return data == null ? null : data.ride();
	}

	@Inject(method = SUBMIT, at = @At("HEAD"))
	private void shield_surfing$lean(LivingEntityRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
		SurfableRenderData.Ride r = shield_surfing$ride(state);
		if (r == null) return;
		pose.pushPose();
		pose.translate(0, r.offsetY(), 0);
		pose.rotate(r.tilt());
		float yaw = r.yaw();
		pose.rotate(new Quaternionf().rotationAxis(r.lean() * Mth.DEG_TO_RAD, -Mth.sin(yaw), 0, Mth.cos(yaw)));
		if (r.flip() == 0 && r.spin() == 0) return;
		pose.translate(0, SurfableBodyTransform.TRICK_PIVOT, 0);
		pose.rotate(SurfableBodyTransform.trickRotation(r.flip(), r.spin(), yaw));
		pose.translate(0, -SurfableBodyTransform.TRICK_PIVOT, 0);
	}


	@Inject(method = SUBMIT, at = @At("RETURN"))
	private void shield_surfing$endLean(LivingEntityRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
		if (shield_surfing$ride(state) != null) pose.popPose();
	}
}
