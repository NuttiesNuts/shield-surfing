package uk.sigma_co.shield_surfing.mixin;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.stats.ShieldSurfingStats;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {

	@Inject(method = "checkMovementStatistics(DDD)V", at = @At("HEAD"), cancellable = true)
	private void surfStats(double dx, double dy, double dz, CallbackInfo ci) {
		ServerPlayer player = (ServerPlayer) (Object) this;
		if (!player.onGround() || !SurfPhysics.isSurfing(player)) return;

		int distance = Math.round((float) Math.sqrt(dx * dx + dz * dz) * 100.0F);
		if (distance > 0) player.awardStat(ShieldSurfingStats.DISTANCE_TRAVELED, distance);
		ci.cancel();
	}
}
