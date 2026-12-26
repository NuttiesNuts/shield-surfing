package uk.sigma_co.shield_surfing.mixin.client;

import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import uk.sigma_co.shield_surfing.physics.SurfStateAccess;

@Mixin(HumanoidRenderState.class)
public class HumanoidRenderStateMixin implements SurfStateAccess {
	@Unique
	private boolean surfing;
	@Override public boolean shield_surfing$isSurfing() { return surfing; }
	@Override public void shield_surfing$setSurfing(boolean s) { this.surfing = s; }
}
