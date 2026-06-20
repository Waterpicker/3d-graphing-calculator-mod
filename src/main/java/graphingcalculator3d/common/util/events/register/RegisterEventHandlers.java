package graphingcalculator3d.common.util.events.register;

import graphingcalculator3d.common.gameplay.blocks.GCBlocks;
import graphingcalculator3d.common.gameplay.items.GCCreativeTab;
import graphingcalculator3d.common.gameplay.items.GCItems;
import graphingcalculator3d.common.util.nbthandler.GCData;
import net.neoforged.bus.api.IEventBus;

public class RegisterEventHandlers {
    public static void register(IEventBus bus) {
        GCData.DATA_COMPONENT_TYPES.register(bus);
        TileEntities.register(bus);
        GCBlocks.register(bus);
        GCItems.register(bus);
        GCCreativeTab.register(bus);
        GCData.register(bus);
    }
}
