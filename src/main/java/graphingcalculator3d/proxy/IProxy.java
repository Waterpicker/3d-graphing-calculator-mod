package graphingcalculator3d.proxy;

import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;

public interface IProxy
{
	public void preInit();
	public void init();
	
	public void sayToClient(String text, Level world);

    public void openGuiGC(Level worldIn, TileGCBase tile);
	public void deleteVertexData(TileGCBase te);

    default void onConstruct(IEventBus bus) {}
}
