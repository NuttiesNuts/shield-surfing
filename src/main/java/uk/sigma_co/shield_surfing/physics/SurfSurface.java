package uk.sigma_co.shield_surfing.physics;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ModConfigSpec;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.config.ShieldSurfingConfig;

public enum SurfSurface {
	SNOW(ShieldSurfingConfig.SNOW_FRICTION, ShieldSurfingConfig.SNOW_GRIP, ShieldSurfingConfig.SNOW_EDGE_HOLD, ShieldSurfingConfig.SNOW_WEAR),
	SAND(ShieldSurfingConfig.SAND_FRICTION, ShieldSurfingConfig.SAND_GRIP, ShieldSurfingConfig.SAND_EDGE_HOLD, ShieldSurfingConfig.SAND_WEAR),
	GRASS(ShieldSurfingConfig.GRASS_FRICTION, ShieldSurfingConfig.GRASS_GRIP, ShieldSurfingConfig.GRASS_EDGE_HOLD, ShieldSurfingConfig.GRASS_WEAR),
	ICE(ShieldSurfingConfig.ICE_FRICTION, ShieldSurfingConfig.ICE_GRIP, ShieldSurfingConfig.ICE_EDGE_HOLD, ShieldSurfingConfig.ICE_WEAR),
	GROUND(ShieldSurfingConfig.GROUND_FRICTION, ShieldSurfingConfig.GROUND_GRIP, ShieldSurfingConfig.GROUND_EDGE_HOLD, ShieldSurfingConfig.GROUND_WEAR),
	METAL(ShieldSurfingConfig.GROUND_FRICTION, ShieldSurfingConfig.GROUND_GRIP, ShieldSurfingConfig.GROUND_EDGE_HOLD, ShieldSurfingConfig.GROUND_WEAR),
	WOOD(ShieldSurfingConfig.GROUND_FRICTION, ShieldSurfingConfig.GROUND_GRIP, ShieldSurfingConfig.GROUND_EDGE_HOLD, ShieldSurfingConfig.GROUND_WEAR);

	public static final TagKey<Block> SURF_SNOW = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_snow"));
	public static final TagKey<Block> SURF_GRASS = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_grass"));
	public static final TagKey<Block> SURF_SAND = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_sand"));
	public static final TagKey<Block> SURF_ICE = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_ice"));
	public static final TagKey<Block> SURF_WOOD = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_wood"));
	public static final TagKey<Block> SURF_METAL = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_metal"));
	public static final TagKey<Block> SURF_ABRASIVE = TagKey.create(Registries.BLOCK, ShieldSurfing.id("surf_abrasive"));
	public static final TagKey<Block> SOFT_CRASH = TagKey.create(Registries.BLOCK, ShieldSurfing.id("soft_crash"));

	private final ModConfigSpec.DoubleValue friction;
	private final ModConfigSpec.DoubleValue grip;
	private final ModConfigSpec.DoubleValue edgeHold;
	private final ModConfigSpec.DoubleValue wear;

	SurfSurface(ModConfigSpec.DoubleValue friction, ModConfigSpec.DoubleValue grip, ModConfigSpec.DoubleValue edgeHold, ModConfigSpec.DoubleValue wear) {
		this.friction = friction;
		this.grip = grip;
		this.edgeHold = edgeHold;
		this.wear = wear;
	}

	public double wear() {
		return wear.get();
	}

	public double friction() {
		return friction.get();
	}

	public double grip() {
		return grip.get();
	}

	public double edgeHold() {
		return edgeHold.get();
	}

	public static SurfSurface at(Entity entity) {
		var level = entity.level();
		SurfSurface feet = of(level.getBlockState(BlockPos.containing(entity.getX(), entity.getY() + 0.01, entity.getZ())));
		if (feet != GROUND) return feet;
		return of(level.getBlockState(entity.getOnPos()));
	}

	public static SurfSurface of(BlockState state) {
		if (state.is(SURF_ICE)) return ICE;
		if (state.is(SURF_SNOW)) return SNOW;
		if (state.is(SURF_SAND)) return SAND;
		if (state.is(SURF_GRASS)) return GRASS;
		if (state.is(SURF_WOOD)) return WOOD;
		if (state.is(SURF_METAL)) return METAL;
		return GROUND;
	}
}
