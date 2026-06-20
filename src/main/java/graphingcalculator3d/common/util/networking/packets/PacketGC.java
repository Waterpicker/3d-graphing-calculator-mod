package graphingcalculator3d.common.util.networking.packets;

import graphingcalculator3d.common.GraphingCalculator3D;
import graphingcalculator3d.common.gameplay.tile.GraphSettings;
import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record PacketGC(BlockPos pos, GraphSettings settings) implements CustomPacketPayload {
    public static final Type<PacketGC> TYPE = new Type<>(GraphingCalculator3D.id("gc_3d_graph_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PacketGC> STREAM_CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, PacketGC::pos, GraphSettings.STREAM_CODEC, PacketGC::settings, PacketGC::new);
	
    public PacketGC(TileGCBase<?> tile) {
        this(tile.getBlockPos(), GraphSettings.from(tile));
	}

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
