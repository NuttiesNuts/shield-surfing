package uk.sigma_co.shield_surfing.enchantment.effect;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public class ShieldSurfingEnchantmentEffects {

	public static MapCodec<FrostSurferEnchantmentEffect> FROST_SURFER_EFFECT = register("frost_surfer_effect", FrostSurferEnchantmentEffect.CODEC);

	private static <T extends EnchantmentEntityEffect> MapCodec<T> register(String id, MapCodec<T> codec) {
		return Registry.register(BuiltInRegistries.ENCHANTMENT_LOCATION_BASED_EFFECT_TYPE, ShieldSurfing.id(id), codec);
	}

	public static void initialize() {}
}
