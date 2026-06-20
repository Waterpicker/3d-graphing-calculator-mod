package graphingcalculator3d.common;

//import graphingcalculator3d.common.computercraft.CCDep;
//import graphingcalculator3d.common.computercraft.CCDepDummy;

import graphingcalculator3d.common.computercraft.CCDep;
import graphingcalculator3d.common.computercraft.CCDepDummy;
import graphingcalculator3d.common.util.events.GCEvents;
import graphingcalculator3d.common.util.events.register.RegisterEventHandlers;
import graphingcalculator3d.common.util.math.expression.Evaluations;
import graphingcalculator3d.common.util.networking.GCPacketHandler;
import graphingcalculator3d.proxy.ClientProxy;
import graphingcalculator3d.proxy.IProxy;
import graphingcalculator3d.proxy.ServerProxy;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(GraphingCalculator3D.MODID)
public class GraphingCalculator3D {
    /// /////////////////////////////Mod Variables

    public static final String MODID = "graphingcalculator3d";
    public static final String NAME = "3D Graphing Calculators";
    public static final String VERSION = "1.9.1";

    /// //////////////////////////////////////////////

    public static IProxy proxy = FMLEnvironment.dist == Dist.CLIENT ? new ClientProxy() : new ServerProxy();

    public static GraphingCalculator3D instance;
    public static CCDep ccDep;

    public GraphingCalculator3D(IEventBus bus) {
        instance = this;
        ccDep = createCcDep();
        bus.addListener(this::preInit);
        bus.addListener(GCPacketHandler::registerPayloads);
        bus.addListener(ccDep::registerCapabilities);
        RegisterEventHandlers.register(bus);
        proxy.onConstruct(bus);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(GraphingCalculator3D.MODID, name);
    }

    private static CCDep createCcDep() {
        if (ModList.get().isLoaded("computercraft")) {
            try {
                return Class.forName("graphingcalculator3d.common.computercraft.CCDepImpl")
                        .asSubclass(CCDep.class)
                        .getDeclaredConstructor()
                        .newInstance();
            } catch (ReflectiveOperationException e) {
                e.printStackTrace();
            }
        }

        return new CCDepDummy();
    }

    public void preInit(FMLCommonSetupEvent event) {
        GCEvents.setupDomain();
        try {
            Evaluations.loadMappings();
        } catch (IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
        proxy.preInit();

        ccDep.preInit();
    }
}
