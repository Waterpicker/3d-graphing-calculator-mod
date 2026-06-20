package graphingcalculator3d.common.computercraft;

import dan200.computercraft.api.peripheral.IPeripheral;
import dan200.computercraft.api.peripheral.PeripheralCapability;
import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import graphingcalculator3d.common.util.events.register.TileEntities;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.capabilities.ICapabilityProvider;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class CCDepImpl implements CCDep {
    @Override
    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        TileEntities.REGISTER.getEntries().forEach(holder -> registerPeripheral(event, holder.get()));
    }

    @Override
    public void preInit() {
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void registerPeripheral(RegisterCapabilitiesEvent event, BlockEntityType<?> type) {
        event.registerBlockEntity(
                PeripheralCapability.get(),
                (BlockEntityType) type,
                (ICapabilityProvider<TileGCBase<?>, Direction, IPeripheral>) CCDepImpl::createPeripheral
        );
    }

    private static IPeripheral createPeripheral(TileGCBase<?> graph, Direction direction) {
        return graph.isRemoved() ? null : new GraphPeripheral(graph);
    }
}
