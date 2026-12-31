package uk.sigma_co.shield_surfing.networking.protocol;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public record ServerboundWantsToSurfPacket(boolean wantsToSurf) implements CustomPacketPayload {
	public static final Type<ServerboundWantsToSurfPacket> TYPE = new Type<>(ShieldSurfing.id("wants_to_surf_serverbound"));
	public static final StreamCodec<ByteBuf, ServerboundWantsToSurfPacket> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.BOOL, ServerboundWantsToSurfPacket::wantsToSurf,
		ServerboundWantsToSurfPacket::new
	);

	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
