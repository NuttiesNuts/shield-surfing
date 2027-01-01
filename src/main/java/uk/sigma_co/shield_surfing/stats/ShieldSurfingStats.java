package uk.sigma_co.shield_surfing.stats;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public class ShieldSurfingStats {
	public static final Identifier DISTANCE_TRAVELED = register("distance_traveled", StatFormatter.DISTANCE);
	public static final Identifier SUCCESSFUL_TRICKS = register("successful_tricks", StatFormatter.DEFAULT);
	public static final Identifier TIMES_CRASHED = register("times_crashed", StatFormatter.DEFAULT);

	private static Identifier register(String name, StatFormatter formatter) {
		Identifier id = ShieldSurfing.id(name);
		Registry.register(BuiltInRegistries.CUSTOM_STAT, id, id);
		Stats.CUSTOM.get(id, formatter);
		return id;
	}

	public static void initialize() {}
}
