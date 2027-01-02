package uk.sigma_co.shield_surfing.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import uk.sigma_co.shield_surfing.config.ShieldSurfingClientConfig;
import uk.sigma_co.shield_surfing.physics.SurfState;
import uk.sigma_co.shield_surfing.physics.SurfSurface;
import uk.sigma_co.shield_surfing.sound.ShieldSurfingSounds;
import uk.sigma_co.shield_surfing.util.MthUtil;

public enum ShieldSurfingSoundLayer {
    GLIDE(ShieldSurfingSounds.SURF_GLIDE) {
        @Override
        float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            if(!ctx.grounded() || (ctx.surface() != SurfSurface.SNOW && ctx.surface() != SurfSurface.GRASS)) return 0;
            float v = speedFactor(ctx.speed(), 0.8f) * (1 - 0.4f * ctx.carve());
            //return ctx.surface() == SurfSurface.GROUND ? v * 0.5f : v;
			return v;
        }

        @Override
        float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            return 0.85f + 0.35f * speedFactor(ctx.speed(), 1.2f);
        }
    },
    CARVE(ShieldSurfingSounds.SURF_CARVE) {
        @Override
        float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            if(!ctx.grounded() || ctx.surface() != SurfSurface.SNOW) return 0;
            return ctx.carve() * speedFactor(ctx.speed(), 0.6f);
        }

        @Override
        float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            return 0.9f + 0.2f * speedFactor(ctx.speed(), 1.2f);
        }
    },
    ICE(ShieldSurfingSounds.SURF_ICE) {
        @Override
        float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            if(!ctx.grounded() || ctx.surface() != SurfSurface.ICE) return 0;
            return speedFactor(ctx.speed(), 0.8f);
        }

        @Override
        float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            return 0.9f + 0.3f * speedFactor(ctx.speed(), 1.2f);
        }
    },
	SAND(ShieldSurfingSounds.SURF_SAND) {
		@Override
		float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			if(!ctx.grounded() || ctx.surface() != SurfSurface.SAND) return 0;
			return speedFactor(ctx.speed(), 0.8f);
		}

		@Override
		float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			return 0.9f + 0.3f * speedFactor(ctx.speed(), 1.2f);
		}
	},
	WOOD(ShieldSurfingSounds.SURF_WOOD) {
		@Override
		float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			if(!ctx.grounded() || ctx.surface() != SurfSurface.WOOD) return 0;
			return speedFactor(ctx.speed(), 0.8f);
		}

		@Override
		float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			return 0.9f + 0.3f * speedFactor(ctx.speed(), 1.2f);
		}
	},
	METAL(ShieldSurfingSounds.SURF_METAL) {
		@Override
		float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			if(!ctx.grounded() || ctx.surface() != SurfSurface.METAL) return 0;
			return speedFactor(ctx.speed(), 0.8f);
		}

		@Override
		float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			return 0.9f + 0.3f * speedFactor(ctx.speed(), 1.2f);
		}
	},
	GROUND(ShieldSurfingSounds.SURF_GROUND) {
		@Override
		float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			if(!ctx.grounded() || ctx.surface() != SurfSurface.GROUND) return 0;
			return speedFactor(ctx.speed(), 0.8f);
		}

		@Override
		float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
			return 0.9f + 0.3f * speedFactor(ctx.speed(), 1.2f);
		}
	},
    BRAKE(ShieldSurfingSounds.SURF_BRAKE) {
        @Override
        float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            if(!ctx.grounded() || ctx.surface() == SurfSurface.GROUND) return 0;
            float amount = Math.max(Mth.abs(state.getSideAnim(1)), 0.6f * state.getPlowAnim(1));
            return amount * speedFactor(ctx.speed(), 0.3f);
        }

        @Override
        float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            return 0.9f + 0.2f * speedFactor(ctx.speed(), 0.8f);
        }
    },
    WIND(ShieldSurfingSounds.SURF_WIND) {
        @Override
        float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            if(player != Minecraft.getInstance().player || !ShieldSurfingClientConfig.WIND_SOUND.get()) return 0;
            return 0.6f * MthUtil.clamp((ctx.speed() - 0.6f) / 1.0f, 0, 1);
        }

        @Override
        float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx) {
            return 0.8f + 0.4f * MthUtil.clamp((ctx.speed() - 0.6f) / 1.0f, 0, 1);
        }
    };

    private final SoundEvent sound;

    ShieldSurfingSoundLayer(SoundEvent sound) {
        this.sound = sound;
    }

    public SoundEvent sound() {
        return sound;
    }

    abstract float volume(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx);

    abstract float pitch(Player player, SurfState state, ShieldSurfingSoundManager.Context ctx);

    static float speedFactor(float speed, float full) {
        return MthUtil.clamp(speed / full, 0, 1);
    }
}
