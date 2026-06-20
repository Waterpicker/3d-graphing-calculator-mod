package graphingcalculator3d.common.gameplay.blocks;

import graphingcalculator3d.common.GraphingCalculator3D;
import graphingcalculator3d.common.gameplay.items.GCItems;
import graphingcalculator3d.common.gameplay.tile.*;
import graphingcalculator3d.common.util.events.register.TileEntities;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class GCBlocks {
    public static final DeferredRegister<Block> REGISTER = DeferredRegister.create(BuiltInRegistries.BLOCK, GraphingCalculator3D.MODID);
    private static final Block.Properties CALCULATOR_PROPERTIES = Block.Properties.ofFullCopy(Blocks.STONE).strength(1.5f, 6000); //TODO: Add tool drops.
	
	public static final DeferredHolder<Block, BlockGC<TileGCCartesian>> block_gc_cartesian = registerCalculator("gc_cartesian", () -> TileEntities.GC_CARTESIAN);
    public static final DeferredHolder<Block, BlockGC<TileGCSpherical>> block_gc_spherical = registerCalculator("gc_spherical", () -> TileEntities.GC_SPHERICAL);
    public static final DeferredHolder<Block, BlockGC<TileGCSphericalTheta>> block_gc_spherical_theta = registerCalculator("gc_spherical_theta", () -> TileEntities.GC_SPHERICAL_THETA);
    public static final DeferredHolder<Block, BlockGC<TileGCSphericalPhi>> block_gc_spherical_phi = registerCalculator("gc_spherical_phi", () -> TileEntities.GC_SPHERICAL_PHI);
    public static final DeferredHolder<Block, BlockGC<TileGCCylindrical>> block_gc_cylindrical = registerCalculator("gc_cylindrical", () -> TileEntities.GC_CYLINDRICAL);
    public static final DeferredHolder<Block, BlockGC<TileGCCylindricalH>> block_gc_cylindrical_h = registerCalculator("gc_cylindrical_h", () -> TileEntities.GC_CYLINDRICAL_H);
    public static final DeferredHolder<Block, BlockGC<TileGCCylindricalTheta>> block_gc_cylindrical_theta = registerCalculator("gc_cylindrical_theta", () -> TileEntities.GC_CYLINDRICAL_THETA);
    public static final DeferredHolder<Block, BlockGC<TileGCParabolicCylindrical>> block_gc_parabolic_cylindrical = registerCalculator("gc_parabolic_cylindrical", () -> TileEntities.GC_PARABOLIC_CYLINDRICAL);
    public static final DeferredHolder<Block, BlockGC<TileGCParabolicCylindricalSigma>> block_gc_parabolic_cylindrical_sigma = registerCalculator("gc_parabolic_cylindrical_sigma", () -> TileEntities.GC_PARABOLIC_CYLINDRICAL_SIGMA);
    public static final DeferredHolder<Block, BlockGC<TileGCParabolicCylindricalTau>> block_gc_parabolic_cylindrical_tau = registerCalculator("gc_parabolic_cylindrical_tau", () -> TileEntities.GC_PARABOLIC_CYLINDRICAL_TAU);
    public static final DeferredHolder<Block, BlockGC<TileGCParabolic>> block_gc_parabolic = registerCalculator("gc_parabolic", () -> TileEntities.GC_PARABOLIC);
    public static final DeferredHolder<Block, BlockGC<TileGCParabolicTau>> block_gc_parabolic_tau = registerCalculator("gc_parabolic_tau", () -> TileEntities.GC_PARABOLIC_TAU);
    public static final DeferredHolder<Block, BlockGC<TileGCParabolicPhi>> block_gc_parabolic_phi = registerCalculator("gc_parabolic_phi", () -> TileEntities.GC_PARABOLIC_PHI);
    public static final DeferredHolder<Block, BlockGC<TileGCBipolarCylindrical>> block_gc_bipolar_cylindrical = registerCalculator("gc_bipolar_cylindrical", () -> TileEntities.GC_BIPOLAR_CYLINDRICAL);
    public static final DeferredHolder<Block, BlockGC<TileGCBipolarCylindricalSigma>> block_gc_bipolar_cylindrical_sigma = registerCalculator("gc_bipolar_cylindrical_sigma", () -> TileEntities.GC_BIPOLAR_CYLINDRICAL_SIGMA);
    public static final DeferredHolder<Block, BlockGC<TileGCBipolarCylindricalTau>> block_gc_bipolar_cylindrical_tau = registerCalculator("gc_bipolar_cylindrical_tau", () -> TileEntities.GC_BIPOLAR_CYLINDRICAL_TAU);
    public static final DeferredHolder<Block, BlockGC<TileGCOblateSpheroidal>> block_gc_oblate_spheroidal = registerCalculator("gc_oblate_spheroidal", () -> TileEntities.GC_OBLATE_SPHEROIDAL);
    public static final DeferredHolder<Block, BlockGC<TileGCOblateSpheroidalNu>> block_gc_oblate_spheroidal_nu = registerCalculator("gc_oblate_spheroidal_nu", () -> TileEntities.GC_OBLATE_SPHEROIDAL_NU);
    public static final DeferredHolder<Block, BlockGC<TileGCOblateSpheroidalPhi>> block_gc_oblate_spheroidal_phi = registerCalculator("gc_oblate_spheroidal_phi", () -> TileEntities.GC_OBLATE_SPHEROIDAL_PHI);
    public static final DeferredHolder<Block, BlockGC<TileGCProlateSpheroidal>> block_gc_prolate_spheroidal = registerCalculator("gc_prolate_spheroidal", () -> TileEntities.GC_PROLATE_SPHEROIDAL);
    public static final DeferredHolder<Block, BlockGC<TileGCProlateSpheroidalNu>> block_gc_prolate_spheroidal_nu = registerCalculator("gc_prolate_spheroidal_nu", () -> TileEntities.GC_PROLATE_SPHEROIDAL_NU);
    public static final DeferredHolder<Block, BlockGC<TileGCProlateSpheroidalPhi>> block_gc_prolate_spheroidal_phi = registerCalculator("gc_prolate_spheroidal_phi", () -> TileEntities.GC_PROLATE_SPHEROIDAL_PHI);
    public static final DeferredHolder<Block, BlockGC<TileGCToroidal>> block_gc_toroidal = registerCalculator("gc_toroidal", () -> TileEntities.GC_TOROIDAL);
    public static final DeferredHolder<Block, BlockGC<TileGCToroidalPhi>> block_gc_toroidal_phi = registerCalculator("gc_toroidal_phi", () -> TileEntities.GC_TOROIDAL_PHI);
    public static final DeferredHolder<Block, BlockGC<TileGCToroidalTau>> block_gc_toroidal_tau = registerCalculator("gc_toroidal_tau", () -> TileEntities.GC_TOROIDAL_TAU);
    public static final DeferredHolder<Block, BlockGC<TileGCConical>> block_gc_conical = registerCalculator("gc_conical", () -> TileEntities.GC_CONICAL);
    public static final DeferredHolder<Block, BlockGC<TileGCConicalMu>> block_gc_conical_mu = registerCalculator("gc_conical_mu", () -> TileEntities.GC_CONICAL_MU);
    public static final DeferredHolder<Block, BlockGC<TileGCConicalNu>> block_gc_conical_nu = registerCalculator("gc_conical_nu", () -> TileEntities.GC_CONICAL_NU);
    public static final DeferredHolder<Block, BlockGC<TileGC6Sphere>> block_gc_6_sphere = registerCalculator("gc_6_sphere", () -> TileEntities.GC_6_SPHERE);
    public static final DeferredHolder<Block, BlockGC<TileGC6SphereV>> block_gc_6_sphere_v = registerCalculator("gc_6_sphere_v", () -> TileEntities.GC_6_SPHERE_V);
    public static final DeferredHolder<Block, BlockGC<TileGC6SphereW>> block_gc_6_sphere_w = registerCalculator("gc_6_sphere_w", () -> TileEntities.GC_6_SPHERE_W);
    public static final DeferredHolder<Block, BlockGC<TileGCEllipticCylindrical>> block_gc_elliptic_cylindrical = registerCalculator("gc_elliptic_cylindrical", () -> TileEntities.GC_ELLIPTIC_CYLINDRICAL);
    public static final DeferredHolder<Block, BlockGC<TileGCEllipticCylindricalMu>> block_gc_elliptic_cylindrical_mu = registerCalculator("gc_elliptic_cylindrical_mu", () -> TileEntities.GC_ELLIPTIC_CYLINDRICAL_MU);
    public static final DeferredHolder<Block, BlockGC<TileGCEllipticCylindricalNu>> block_gc_elliptic_cylindrical_nu = registerCalculator("gc_elliptic_cylindrical_nu", () -> TileEntities.GC_ELLIPTIC_CYLINDRICAL_NU);

    public static final Block block_mesh_flat = null;
    public static final Block block_mesh_grid = null;

    private static <T extends TileGCBase<T>> DeferredHolder<Block, BlockGC<T>> registerCalculator(String name, Supplier<DeferredHolder<BlockEntityType<?>, BlockEntityType<T>>> type) {
        return register(name, properties -> new BlockGC<>(type, properties), CALCULATOR_PROPERTIES);
    }

    public static <T extends Block> DeferredHolder<Block, T> register(String name, Function<Block.Properties, T> function, Block.Properties properties) {
        DeferredHolder<Block, T> block = REGISTER.register(name, () -> function.apply(properties));


        GCItems.registerBlock(name, (DeferredHolder<Block, Block>) block);
        return block;
    }

    public static void register(IEventBus bus) {
        REGISTER.register(bus);
    }
}