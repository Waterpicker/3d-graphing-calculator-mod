package graphingcalculator3d.proxy;

import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerProxy implements IProxy
{
	//////////////////////////////Initialization
	@Override
	public void preInit()
	{
		
	}

	@Override
	public void init()
	{
		
	}
	
	////////////////////////////Client-only methods
	
	@Override
	public void sayToClient(String text, Level world) {}

    @Override
	public void openGuiGC(Level worldIn, TileGCBase tile) {}

	@Override
	public void deleteVertexData(TileGCBase te) {}

}
