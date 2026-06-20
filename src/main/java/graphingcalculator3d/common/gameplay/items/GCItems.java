package graphingcalculator3d.common.gameplay.items;

import graphingcalculator3d.common.GraphingCalculator3D;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class GCItems {
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(BuiltInRegistries.ITEM, GraphingCalculator3D.MODID);

    private static final Item.Properties NORMAL_ITEM = new Item.Properties().stacksTo(64);
    private static final Item.Properties BLOCK_ITEM = new Item.Properties().stacksTo(1);

	public static final DeferredHolder<Item, ItemMemoryCard> item_memory_card = registerNoStack("item_memory_card", ItemMemoryCard::new);

    public static <T extends Item> DeferredHolder<Item, T> registerNoStack(String name, Function<Item.Properties, T> function) {
        return register(name, function, NORMAL_ITEM);
    }

    public static DeferredHolder<Item, BlockItem> registerBlock(String name, DeferredHolder<Block, Block> block) {
        return register(name, properties -> new BlockItem(block.get(), properties), BLOCK_ITEM);
    }

    public static <T extends Item> DeferredHolder<Item, T> register(String name, Function<Item.Properties, T> function, Item.Properties properties) {
        return REGISTER.register(name, () -> function.apply(properties));
    }

    public static void register(IEventBus bus) {
        REGISTER.register(bus);
    }
}
