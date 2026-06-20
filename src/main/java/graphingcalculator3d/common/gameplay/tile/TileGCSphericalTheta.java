package graphingcalculator3d.common.gameplay.tile;

import graphingcalculator3d.common.util.events.register.TileEntities;
import graphingcalculator3d.common.util.math.positionlib.Alt3d;
import graphingcalculator3d.common.util.nbthandler.GCData;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3d;

public class TileGCSphericalTheta extends TileGCBase<TileGCSphericalTheta> {
	public TileGCSphericalTheta(BlockPos pos, BlockState state) {
        super(TileEntities.GC_SPHERICAL_THETA, pos, state);
		domainA = GCData.GC_DOM_R;
		domainB = GCData.GC_DOM_2_PI_POS;
	}
	
	@Override
	public void genMesh()
	{
		varA = "r";
		varB = "phi";
		super.genMesh();

		if (isErrored())
			return;
		
		Alt3d temp = new Alt3d();
		
		for (int j = 0; j < vertexArray.length; j++)
		{
			for (int k = 0; k < vertexArray[j].length; k++)
			{
				temp.setTo(vertexArray[j][k].x, vertexArray[j][k].z, (Math.PI / 2) - vertexArray[j][k].y, Alt3d.SPHERICAL);
				scaleTrans(temp);
				vertexArray[j][k] = new Vector3d(temp.getX(), temp.getY(), temp.getZ());
			
				if (j == 0 && k == 0)
				{
					highestF = vertexArray[j][k].y;
					lowestF = vertexArray[j][k].y;
				}
				
				if (vertexArray[j][k].y > highestF)
					highestF = vertexArray[j][k].y;
				if (vertexArray[j][k].y < lowestF)
					lowestF = vertexArray[j][k].y;
			}
		}
		
		postMesh();
	}
}
