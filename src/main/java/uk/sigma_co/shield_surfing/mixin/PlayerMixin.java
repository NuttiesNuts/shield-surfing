package uk.sigma_co.shield_surfing.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

@Mixin(Player.class)
public class PlayerMixin {

    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void surfTravel(Vec3 travelVector, CallbackInfo ci) {
        if(SurfPhysics.travel((Player) (Object) this)) ci.cancel();
    }

    @Inject(method = "getMovementEmission", at = @At("HEAD"), cancellable = true)
    private void surfMovementEmission(CallbackInfoReturnable<Entity.MovementEmission> cir) {
        if(SurfPhysics.isSurfing((Player) (Object) this)) cir.setReturnValue(Entity.MovementEmission.EVENTS);
    }

    @Inject(method = "isStayingOnGroundSurface", at = @At("HEAD"), cancellable = true)
    private void surfStayOnGround(CallbackInfoReturnable<Boolean> cir) {
        if(SurfPhysics.isSurfing((Player) (Object) this)) cir.setReturnValue(false);
    }

	@Inject(method = "tick", at = @At("TAIL"))
	private void playerTick(CallbackInfo ci) {
		SurfPhysics.tick((Player) (Object) this);
	}
}
