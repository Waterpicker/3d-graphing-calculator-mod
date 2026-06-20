package graphingcalculator3d.common.util.networking;

import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import graphingcalculator3d.common.util.networking.packets.PacketGC;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.DirectionalPayloadHandler;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class GCPacketHandler {
    private static final String PROTOCOL = "1";

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL);
        registrar.playBidirectional(
                PacketGC.TYPE,
                PacketGC.STREAM_CODEC,
                new DirectionalPayloadHandler<>(
                        GCPacketHandler::handleClientbound,
                        GCPacketHandler::handleServerbound
                )
        );
    }

    private static void handleClientbound(PacketGC message, IPayloadContext context) {
        context.enqueueWork(() -> applyToLoadedTile(context.player().level(), message));
    }

    private static void handleServerbound(PacketGC message, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
                return;
            }

            ServerLevel level = player.serverLevel();
            if (applyToLoadedTile(level, message)) {
                PacketDistributor.sendToPlayersInDimension(level, message);
            }
        });
    }

    private static boolean applyToLoadedTile(Level level, PacketGC message) {
        BlockPos pos = message.pos();
        if (!level.isLoaded(pos) || !(level.getBlockEntity(pos) instanceof TileGCBase<?> tile)) {
            return false;
        }

        message.settings().applyTo(tile);
        return true;
    }

}
