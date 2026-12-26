package uk.sigma_co.shield_surfing.mixin.client;

import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uk.sigma_co.shield_surfing.client.rendering.SurfableRenderData;
import uk.sigma_co.shield_surfing.data_attachment.SurfingDataAttachmentTypes;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfStateAccess;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    private void shield_surfing$extract(Avatar avatar, AvatarRenderState state, float partialTick, CallbackInfo ci) {
		SurfableRenderData data = avatar instanceof Player p ? SurfableRenderData.extract(p, partialTick) : null;
		((FabricRenderState) state).setData(SurfableRenderData.KEY, data);

		if (data != null) {
			if (avatar.getMainArm() == HumanoidArm.RIGHT) state.leftHandItemState.clear();
			else state.rightHandItemState.clear();
		}
    }

    @Inject(method = "getRenderOffset(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)Lnet/minecraft/world/phys/Vec3;", at = @At("HEAD"), cancellable = true)
    private void shield_surfing$noCrouchOffset(AvatarRenderState state, CallbackInfoReturnable<Vec3> cir) {
        SurfableRenderData data = ((FabricRenderState) state).getData(SurfableRenderData.KEY);
        if (data != null && data.ride() != null) cir.setReturnValue(Vec3.ZERO);
    }

	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void shieldSurfing$extract(Avatar player, AvatarRenderState state, float partialTick, CallbackInfo ci) {
		((SurfStateAccess) state).shield_surfing$setSurfing(player.getAttachedOrCreate(SurfingDataAttachmentTypes.SURF_STATE).isActive());
	}
}
