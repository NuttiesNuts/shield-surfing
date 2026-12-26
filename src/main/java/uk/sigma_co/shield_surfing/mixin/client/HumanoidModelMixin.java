package uk.sigma_co.shield_surfing.mixin.client;

import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uk.sigma_co.shield_surfing.client.rendering.SurfingPose;
import uk.sigma_co.shield_surfing.client.rendering.SurfableRenderData;

@Mixin(HumanoidModel.class)
public class HumanoidModelMixin {
    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
    private void shield_surfing$pose(HumanoidRenderState state, CallbackInfo ci) {
        SurfableRenderData data = ((FabricRenderState) state).getData(SurfableRenderData.KEY);

		if (data != null) {
			SurfingPose.ride((HumanoidModel<?>) (Object) this, data.ride());
		}
		//TODO, fly pose for Reliable Gliders gliding
    }
}
