package uk.sigma_co.shield_surfing.enchantment.effect;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.item.enchantment.effects.ReplaceDisk;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

import java.util.Optional;

public record FrostSurferEnchantmentEffect(LevelBasedValue amount) implements EnchantmentEntityEffect {
	public static final MapCodec<FrostSurferEnchantmentEffect> CODEC = RecordCodecBuilder.mapCodec(instance ->
		instance.group(
			LevelBasedValue.CODEC.fieldOf("amount").forGetter(FrostSurferEnchantmentEffect::amount)
		).apply(instance, FrostSurferEnchantmentEffect::new)
	);

	@Override
	public void apply(ServerLevel serverLevel, int enchantmentLevel, EnchantedItemInUse item, Entity entity, Vec3 position) {
		if (entity instanceof Player player && SurfPhysics.state(player).isActive()) {
			new ReplaceDisk(
				new LevelBasedValue.Clamped(this.amount(), 0.0F, 16.0F),
				LevelBasedValue.constant(1.0F),
				new Vec3i(0, -1, 0),
				Optional.of(
					BlockPredicate.allOf(
						BlockPredicate.matchesTag(Direction.UP, BlockTags.AIR),
						BlockPredicate.matchesBlocks(Blocks.WATER),
						BlockPredicate.matchesSourceFluids(Fluids.WATER),
						BlockPredicate.unobstructed()
					)
				),
				BlockStateProvider.holderOf(Blocks.FROSTED_ICE),
				Optional.of(GameEvent.BLOCK_PLACE)).apply(serverLevel, enchantmentLevel, item, entity, position);
		}
	}

	@Override
	public MapCodec<? extends EnchantmentEntityEffect> codec() {
		return CODEC;
	}
}
