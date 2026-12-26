package uk.sigma_co.shield_surfing.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

	@Shadow
	public abstract @Nullable LivingEntity asLivingEntity();

	@Inject(method = "jumpFromGround", at = @At("TAIL"))
	private void playerJump(CallbackInfo ci) {
		if(this.asLivingEntity() instanceof Player player) SurfPhysics.onJump(player);
	}

	@Inject(method = "causeFallDamage", at = @At("TAIL"))
	private void playerFall(double fallDistance, float damageModifier, DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
		if(this.asLivingEntity() instanceof Player player)  ((Entity) (Object) this).fallDistance = (SurfPhysics.fallDistance(player, (float) fallDistance));
	}
}
