package uk.sigma_co.shield_surfing.networking.protocol;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public record ServerboundSurfStatePacket(float heading, float turn, int flags) implements CustomPacketPayload {
	public static final Type<ServerboundSurfStatePacket> TYPE = new Type<>(ShieldSurfing.id("surf_state_serverbound"));
	public static final StreamCodec<ByteBuf, ServerboundSurfStatePacket> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.FLOAT, ServerboundSurfStatePacket::heading,
		ByteBufCodecs.FLOAT, ServerboundSurfStatePacket::turn,
		ByteBufCodecs.VAR_INT, ServerboundSurfStatePacket::flags,
		ServerboundSurfStatePacket::new
	);

	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
