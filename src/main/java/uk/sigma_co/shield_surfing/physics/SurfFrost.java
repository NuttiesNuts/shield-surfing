package uk.sigma_co.shield_surfing.physics;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import uk.sigma_co.shield_surfing.enchantment.ShieldSurfingEnchantments;

public class SurfFrost {
	private static final double MARGIN = 1;

	private SurfFrost() {}

	public static boolean hasFrostSurfer(Player player) {
		return player.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(ShieldSurfingEnchantments.FROST_SURFER)
			.map(enchantment -> player.getItemBySlot(EquipmentSlot.OFFHAND).getEnchantments().getLevel(enchantment) > 0)
			.orElse(false);
	}

	public static void freezePath(Player player, Vec3 motion) {
		if(!hasFrostSurfer(player)) return;
		var level = player.level();
		var path = player.getBoundingBox().expandTowards(motion.x, 0, motion.z).inflate(MARGIN, 0, MARGIN);
		int y = player.blockPosition().getY() - 1;
		var ice = Blocks.FROSTED_ICE.defaultBlockState();
		for(BlockPos pos : BlockPos.betweenClosed(Mth.floor(path.minX), y, Mth.floor(path.minZ), Mth.floor(path.maxX), y, Mth.floor(path.maxZ))) {
			if(!level.getBlockState(pos).is(Blocks.WATER) || !level.getFluidState(pos).is(Fluids.WATER)) continue;
			if(!level.getBlockState(pos.above()).isAir() || !level.isUnobstructed(ice, pos, CollisionContext.empty())) continue;
			level.setBlockAndUpdate(pos.immutable(), ice);
		}
	}
}
