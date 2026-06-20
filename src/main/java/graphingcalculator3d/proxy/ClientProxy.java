package graphingcalculator3d.proxy;


import graphingcalculator3d.client.FastTESRGC;
import graphingcalculator3d.client.gui.GuiGC;
import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import graphingcalculator3d.common.util.events.register.TileEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ClientProxy implements IProxy {
	Minecraft mc = Minecraft.getInstance();


    @Override
	public void preInit() {
        BlockEntityRenderers.register(TileEntities.GC_CARTESIAN.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_SPHERICAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_SPHERICAL_THETA.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_SPHERICAL_PHI.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_CYLINDRICAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_CYLINDRICAL_H.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_CYLINDRICAL_THETA.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PARABOLIC_CYLINDRICAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PARABOLIC_CYLINDRICAL_SIGMA.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PARABOLIC_CYLINDRICAL_TAU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PARABOLIC.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PARABOLIC_TAU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PARABOLIC_PHI.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_BIPOLAR_CYLINDRICAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_BIPOLAR_CYLINDRICAL_SIGMA.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_BIPOLAR_CYLINDRICAL_TAU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_OBLATE_SPHEROIDAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_OBLATE_SPHEROIDAL_NU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_OBLATE_SPHEROIDAL_PHI.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PROLATE_SPHEROIDAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PROLATE_SPHEROIDAL_NU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_PROLATE_SPHEROIDAL_PHI.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_TOROIDAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_TOROIDAL_PHI.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_TOROIDAL_TAU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_CONICAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_CONICAL_MU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_CONICAL_NU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_6_SPHERE.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_6_SPHERE_V.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_6_SPHERE_W.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_ELLIPTIC_CYLINDRICAL.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_ELLIPTIC_CYLINDRICAL_MU.get(), FastTESRGC::new);
        BlockEntityRenderers.register(TileEntities.GC_ELLIPTIC_CYLINDRICAL_NU.get(), FastTESRGC::new);
    }

	@Override
	public void init()
	{
		
	}

    @Override
	public void sayToClient(String text, Level world) {
		if (world.isClientSide) {
            Minecraft.getInstance().player.sendSystemMessage(Component.literal(text));
        }
	}

	@Override
	public void openGuiGC(Level worldIn, TileGCBase tile)
	{
		if (worldIn.isClientSide)
			mc.setScreen(new GuiGC(tile));
	}

	@Override
	public void deleteVertexData(TileGCBase te) {
		BlockEntityRenderer<TileGCBase> tesr = Minecraft.getInstance().getBlockEntityRenderDispatcher().getRenderer(te);
		if (tesr != null && te.hasLevel() && te.getLevel().isClientSide)
			((FastTESRGC) tesr).deleteVertexData(te);
	}
}
