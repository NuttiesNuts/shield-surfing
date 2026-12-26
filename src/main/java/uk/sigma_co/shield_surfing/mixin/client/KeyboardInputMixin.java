package uk.sigma_co.shield_surfing.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {

	@Inject(method = "tick", at = @At("TAIL"))
	private void movementInputUpdate(CallbackInfo ci) {
		LocalPlayer player = Minecraft.getInstance().player;
		var state = SurfPhysics.state(player);
		if(!state.isActive()) return;
		var input = keyPresses;
		state.setInput(input.forward(), input.backward(), input.left(), input.right(), input.shift(), input.jump());
		this.moveVector = Vec2.ZERO;
	}
}
