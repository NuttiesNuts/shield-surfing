package uk.sigma_co.shield_surfing.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;

public class ShieldSurfingLoopSound extends AbstractTickableSoundInstance {
    private static final float VOLUME_SMOOTHING = 0.25f;
    private static final float PITCH_SMOOTHING = 0.15f;
    private static final int SILENT_TICKS_BEFORE_STOP = 20;

    private final Player player;
    private final ShieldSurfingSoundLayer layer;
    private int silentTicks;

    public ShieldSurfingLoopSound(Player player, ShieldSurfingSoundLayer layer) {
        super(layer.sound(), SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
        this.player = player;
        this.layer = layer;
        this.looping = true;
        this.delay = 0;
        this.volume = 0;
        this.pitch = layer.pitch(player, SurfPhysics.state(player), ShieldSurfingSoundManager.context(player));
        this.x = player.getX();
        this.y = player.getY();
        this.z = player.getZ();
    }

    @Override
    public boolean canStartSilent() {
        return true;
    }

    @Override
    public boolean canPlaySound() {
        return !player.isSilent();
    }

    @Override
    public void tick() {
        boolean alive = !player.isRemoved() && SurfPhysics.state(player).isActive();
        float target = 0;
        float targetPitch = pitch;
        if(alive) {
            var state = SurfPhysics.state(player);
            var ctx = ShieldSurfingSoundManager.context(player);
            target = layer.volume(player, state, ctx) * ShieldSurfingSoundManager.masterVolume();
            targetPitch = layer.pitch(player, state, ctx);
        }

        volume += (target - volume) * VOLUME_SMOOTHING;
        pitch += (targetPitch - pitch) * PITCH_SMOOTHING;
        x = player.getX();
        y = player.getY();
        z = player.getZ();

        if(target < 0.005f && volume < 0.01f) {
            volume = 0;
            if(!alive || ++silentTicks > SILENT_TICKS_BEFORE_STOP) stop();
        } else silentTicks = 0;
    }
}
