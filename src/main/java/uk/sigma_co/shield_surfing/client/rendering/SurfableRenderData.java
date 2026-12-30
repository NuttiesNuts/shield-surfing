package uk.sigma_co.shield_surfing.client.rendering;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.ShieldSurfingTags;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfState;
import uk.sigma_co.shield_surfing.util.MthUtil;

public record SurfableRenderData(ItemStackRenderState boardItem, Ride ride) {
	public static final RenderStateDataKey<SurfableRenderData> KEY = RenderStateDataKey.create(() -> "shield_surfing:surfable");

	public static boolean isSurfableItem(ItemStack stack) {
		return !stack.isEmpty() && stack.is(ShieldSurfingTags.SURFABLE_ITEMS);
	}

	public static SurfableRenderData extract(Player player, float partialTick) {
		SurfState state = SurfPhysics.state(player);
		ItemStack offHandStack = player.getOffhandItem();
		ItemStack offHandCopyStack = offHandStack.copy();
		if (!state.isActive() || !isSurfableItem(offHandStack)) return null;

		Identifier model = offHandCopyStack.get(DataComponents.ITEM_MODEL);

		if (model != null){
			String path = model.getPath();
			String prefix = "_surfing";
			String surfingModelPath = path + prefix;

			boolean surfingModelExists = Minecraft.getInstance().getResourceManager().getResource(Identifier.fromNamespaceAndPath(model.getNamespace(), "items/" + surfingModelPath + ".json")).isPresent();
			if (surfingModelExists) {
				offHandCopyStack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath(model.getNamespace(), surfingModelPath));
			}
		}

		ItemStackRenderState boardItem = new ItemStackRenderState();
		Minecraft.getInstance().getItemModelResolver().updateForLiving(boardItem, offHandCopyStack, ItemDisplayContext.FIXED, player);

		return new SurfableRenderData(boardItem, ride(state, partialTick));
	}

	private static Ride ride(SurfState state, float partialTick) {
		float air = state.getAirAnim(partialTick);
		float ground = 1 - air;
		float yaw = state.getHeading(partialTick) * Mth.DEG_TO_RAD;
		Vec3 normal = state.getNormal(partialTick);

		double slopeSide = -normal.x * Mth.cos(yaw) - normal.z * Mth.sin(yaw);
		float slope = -(float) Math.asin(MthUtil.clamp(slopeSide, -1, 1)) / (Mth.PI / 4) * ShieldSurfingClientConfig.SLOPE_LEAN.get().floatValue();
		float curve = ground * MthUtil.clamp(state.getTurnAnim(partialTick) + slope, -1, 1);

		Vector3f up = new Vector3f(0, 1, 0);
		Vector3f aligned = up.lerp(normal.toVector3f(), ShieldSurfingClientConfig.SLOPE_ALIGNMENT.get().floatValue(), new Vector3f()).normalize();
		float max = ShieldSurfingClientConfig.MAX_LEAN_ANGLE.get().floatValue();
		float lean = MthUtil.clamp(state.getLean(partialTick) * ShieldSurfingClientConfig.LEAN_MULTIPLIER.get().floatValue(), -max, max);

		return new Ride(
			air,
			Mth.abs(state.getFlipAnim(partialTick)),
			state.getSpinAnim(partialTick),
			state.getTuckAnim(partialTick) * ground,
			Math.max(state.getPlowAnim(partialTick), Mth.abs(state.getSideAnim(partialTick))) * ground,
			curve,
			state.getVisualOffset(partialTick) + state.getRenderLift(partialTick),
			new Quaternionf().rotationTo(up, aligned),
			lean,
			yaw,
			state.getFlip(partialTick),
			state.getSpin(partialTick));
	}

	public record Ride(float air, float flipAnim, float spinAnim, float tuck, float brake, float curve, float offsetY, Quaternionf tilt, float lean, float yaw, float flip, float spin) {
	}
}
