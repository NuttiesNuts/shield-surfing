package uk.sigma_co.shield_surfing.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.physics.SurfSurface;
import uk.sigma_co.shield_surfing.util.MthUtil;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public final class ShieldSurfingSoundManager {
    private static final double RANGE = 48;
    private static final float AUDIBLE = 0.01f;

    private static final Map<Integer, EnumMap<ShieldSurfingSoundLayer, ShieldSurfingLoopSound>> LOOPS = new HashMap<>();

    private ShieldSurfingSoundManager() {}

    public record Context(float speed, boolean grounded, SurfSurface surface, float carve) {}

    public static Context context(Player player) {
        var state = SurfPhysics.state(player);
        float carve = state.isSideBraking() ? 0 : MthUtil.clamp((Mth.abs(state.getTurnAnim(1)) - 0.15f) / 0.85f, 0, 1);
        return new Context(state.getSpeed(), player.onGround(), SurfSurface.at(player), carve);
    }

    public static float masterVolume() {
        return ShieldSurfingClientConfig.SURF_VOLUME.get().floatValue();
    }

    public static void tick() {
        var mc = Minecraft.getInstance();
        if(mc.level == null) {
            LOOPS.clear();
            return;
        }
        if(mc.isPaused()) return;

        var sounds = mc.getSoundManager();
        LOOPS.values().forEach(layers -> layers.values().removeIf(sound -> sound.isStopped() || !sounds.isActive(sound)));
        LOOPS.values().removeIf(Map::isEmpty);
        if(masterVolume() <= 0) return;

        var camera = mc.gameRenderer.mainCamera().position();
        for(Player player : mc.level.players()) {
            var state = SurfPhysics.state(player);
            if(!state.isActive() || player.distanceToSqr(camera) > RANGE * RANGE) continue;
            Context ctx = context(player);
            for(ShieldSurfingSoundLayer layer : ShieldSurfingSoundLayer.values()) {
                var playing = LOOPS.get(player.getId());
                if(playing != null && playing.containsKey(layer)) continue;
                if(layer.volume(player, state, ctx) < AUDIBLE) continue;
                if(sounds.getSoundEvent(layer.sound().location()) == null) continue;
                ShieldSurfingLoopSound sound = new ShieldSurfingLoopSound(player, layer);
                sounds.play(sound);
                LOOPS.computeIfAbsent(player.getId(), id -> new EnumMap<>(ShieldSurfingSoundLayer.class)).put(layer, sound);
            }
        }
    }
}
