package uk.sigma_co.shield_surfing.damage_types;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public class ShieldSurfingDamageTypes {
	public static final ResourceKey<DamageType> SURF_CRASH = ResourceKey.create(Registries.DAMAGE_TYPE, ShieldSurfing.id("surf_crash"));

	private ShieldSurfingDamageTypes() {}
}
