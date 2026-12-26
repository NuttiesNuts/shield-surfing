package uk.sigma_co.shield_surfing.mixin.client;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uk.sigma_co.shield_surfing.client.model.SurfableBodyTransform;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfState;

@Mixin(Camera.class)
public abstract class CameraMixin {
	@Shadow @Final private Vector3f forwards;
	@Shadow @Final
	private Vector3f up;
	@Shadow @Final private Vector3f left;

	@Shadow public abstract boolean isDetached();

	@Shadow
	public abstract @Nullable Entity entity();

	@Shadow
	protected abstract void setPosition(double x, double y, double z);

	@Shadow
	public abstract Vec3 position();

	@Shadow
	public abstract float getCameraEntityPartialTicks(DeltaTracker deltaTracker);

	@Shadow
	public abstract Quaternionf rotation();

	@Shadow
	protected abstract void setRotation(float yRot, float xRot);

	@Inject(method = "update", at = @At("TAIL"))
	private void surfSmoothing(DeltaTracker deltaTracker, CallbackInfo ci) {
		if (!(this.entity() instanceof Player player)) return;
		var state = SurfPhysics.state(player);
		if (!state.isActive()) return;

		float partialTick = this.getCameraEntityPartialTicks(deltaTracker);
		Vec3 pos = this.position();
		setPosition(pos.x, pos.y + state.getVisualOffset(partialTick), pos.z);

		if (!isDetached() && ShieldSurfingClientConfig.TRICK_CAMERA.get()) {
			shield_surfing$followTrick(player, state, partialTick);
		}
	}

	@Unique
	private void shield_surfing$followTrick(Player player, SurfState state, float partialTick) {
		float flip = state.getCameraFlip(partialTick);
		float spin = state.getCameraSpin(partialTick);
		if (flip == 0 && spin == 0) return;
		Quaternionf trick = SurfableBodyTransform.trickRotation(flip, spin, state.getHeading(partialTick) * Mth.DEG_TO_RAD);

		Vec3 pivot = player.getPosition(partialTick).add(0, state.getVisualOffset(partialTick) + SurfableBodyTransform.TRICK_PIVOT, 0);
		Vector3f eye = trick.transform(position().subtract(pivot).toVector3f());
		setPosition(pivot.x + eye.x, pivot.y + eye.y, pivot.z + eye.z);

		Quaternionf combined = trick.mul(rotation(), new Quaternionf());
		Vector3f angles = combined.getEulerAnglesYXZ(new Vector3f());
		setRotation(180 - angles.y * Mth.RAD_TO_DEG, -angles.x * Mth.RAD_TO_DEG);

		rotation().set(combined);
		combined.transform(forwards.set(0, 0, -1));
		combined.transform(up.set(0, 1, 0));
		combined.transform(left.set(-1, 0, 0));
	}
}
