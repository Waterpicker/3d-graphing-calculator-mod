package graphingcalculator3d.common.util.nbthandler;

import com.mojang.serialization.Codec;
import graphingcalculator3d.common.GraphingCalculator3D;
import graphingcalculator3d.common.gameplay.tile.GraphSettings;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.joml.Vector3d;

public class GCData {

    //////////////////////////////////////// Related Values
	
	public static final Domain GC_DOM_CIAN = new Domain(-8, 8);
	public static final Domain GC_DOM_1_PI_POS = new Domain(0, Math.PI + 0.05);
	public static final Domain GC_DOM_2_PI_POS = new Domain(0, 2 * Math.PI + 0.05);
	public static final Domain GC_DOM_R = new Domain(0, 8);
	public static final Domain GC_DOM_1_PI_POS_EXCL = new Domain(0.03, Math.PI - 0.03);
	public static final Domain GC_DOM_2_PI_POS_EXCL = new Domain(0.03, 2 * Math.PI - 0.03);

	//////////////////////////////////////// Graphing Calculators

	public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, GraphingCalculator3D.MODID);

	public static final DeferredHolder<DataComponentType<?>, DataComponentType<GraphSettings>> GRAPH_SETTINGS = DATA_COMPONENT_TYPES.register("graph_settings", () -> DataComponentType.<GraphSettings>builder().persistent(GraphSettings.CODEC).networkSynchronized(GraphSettings.STREAM_CODEC).cacheEncoding().build());
	public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> MEMORY_TIP = DATA_COMPONENT_TYPES.register("memory_tip", () -> DataComponentType.<String>builder().persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8).cacheEncoding().build());

	public static void register(IEventBus bus) {
		DATA_COMPONENT_TYPES.register(bus);
	}
}
