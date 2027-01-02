package uk.sigma_co.shield_surfing.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public class ShieldSurfingSounds {
	private ShieldSurfingSounds() {}
	public static final SoundEvent SURF_GLIDE = registerSound("surf.glide");
	public static final SoundEvent SURF_CARVE = registerSound("surf.carve");
	public static final SoundEvent SURF_ICE = registerSound("surf.ice");
	public static final SoundEvent SURF_SAND = registerSound("surf.sand");
	public static final SoundEvent SURF_WOOD = registerSound("surf.wood");
	public static final SoundEvent SURF_METAL = registerSound("surf.metal");
	public static final SoundEvent SURF_GROUND = registerSound("surf.ground");
	public static final SoundEvent SURF_BRAKE = registerSound("surf.brake");
	public static final SoundEvent SURF_WIND = registerSound("surf.wind");
	public static final SoundEvent SURF_PUSH = registerSound("surf.push");
	public static final SoundEvent SURF_LAND = registerSound("surf.land");
	public static final SoundEvent SURF_CRASH = registerSound("surf.crash");

	private static SoundEvent registerSound(String id) {
		Identifier identifier = ShieldSurfing.id(id);
		return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
	}

	public static void initialize() {}
}
