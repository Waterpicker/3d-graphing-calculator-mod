package graphingcalculator3d.common.computercraft;

import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public interface CCDep {
    void registerCapabilities(RegisterCapabilitiesEvent event);

    void preInit();
}
