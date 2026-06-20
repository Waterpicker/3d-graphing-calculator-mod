package graphingcalculator3d.common.gameplay.tile;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import graphingcalculator3d.common.GraphingCalculator3D;
import graphingcalculator3d.common.util.math.expression.Expression;
import graphingcalculator3d.common.util.nbthandler.Domain;
import graphingcalculator3d.common.util.nbthandler.GCCodecs;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import org.joml.Vector3d;

public record GraphSettings(
        Expression function,
        String texture,
        boolean cropToRange,
        boolean colorSlope,
        boolean collision,
        int[] rgba,
        int tileCount,
        double resolution,
        double discThresh,
        double aggDiscThresh,
        Vector3d scale,
        Vector3d translation,
        Vector3d rotation,
        Domain domainA,
        Domain domainB,
        Domain range
) {
    private static final String DEFAULT_TEXTURE = GraphingCalculator3D.MODID + ":block/block_mesh_grid";
    private static final int[] DEFAULT_RGBA = new int[]{ 0, 200, 255, 255, 0 };
    private static final Vector3d DEFAULT_SCALE = new Vector3d(1, 1, 1);
    private static final Vector3d DEFAULT_TRANSLATION = new Vector3d();
    private static final Vector3d DEFAULT_ROTATION = new Vector3d();
    private static final Domain DEFAULT_DOMAIN = new Domain(-2 * Math.PI, 2 * Math.PI);
    private static final Domain DEFAULT_RANGE = new Domain(-100, 100);

    public static final GraphSettings DEFAULT = new GraphSettings(
            Expression.DEFAULT,
            DEFAULT_TEXTURE,
            true,
            false,
            false,
            DEFAULT_RGBA,
            3,
            10,
            50,
            0,
            DEFAULT_SCALE,
            DEFAULT_TRANSLATION,
            DEFAULT_ROTATION,
            DEFAULT_DOMAIN,
            DEFAULT_DOMAIN,
            DEFAULT_RANGE
    );

    public static final Codec<GraphSettings> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Expression.CODEC.optionalFieldOf("stored_function", DEFAULT.function()).forGetter(GraphSettings::function),
            Codec.STRING.optionalFieldOf("graph_texture", DEFAULT.texture()).forGetter(GraphSettings::texture),
            Codec.BOOL.optionalFieldOf("graph_crop_to_range", DEFAULT.cropToRange()).forGetter(GraphSettings::cropToRange),
            Codec.BOOL.optionalFieldOf("graph_color_by_slope", DEFAULT.colorSlope()).forGetter(GraphSettings::colorSlope),
            Codec.BOOL.optionalFieldOf("graph_collision_enabled", DEFAULT.collision()).forGetter(GraphSettings::collision),
            GCCodecs.INT_ARRAY.optionalFieldOf("graph_rgba", DEFAULT.rgba()).forGetter(GraphSettings::rgba),
            Codec.INT.optionalFieldOf("graph_tile_count", DEFAULT.tileCount()).forGetter(GraphSettings::tileCount),
            Codec.DOUBLE.optionalFieldOf("graph_resolution", DEFAULT.resolution()).forGetter(GraphSettings::resolution),
            Codec.DOUBLE.optionalFieldOf("graph_discontinuity_threshold", DEFAULT.discThresh()).forGetter(GraphSettings::discThresh),
            Codec.DOUBLE.optionalFieldOf("aggressive_discontinuity_threshold", DEFAULT.aggDiscThresh()).forGetter(GraphSettings::aggDiscThresh),
            GCCodecs.VECTOR3D.optionalFieldOf("graph_scale", DEFAULT.scale()).forGetter(GraphSettings::scale),
            GCCodecs.VECTOR3D.optionalFieldOf("graph_translation", DEFAULT.translation()).forGetter(GraphSettings::translation),
            GCCodecs.VECTOR3D.optionalFieldOf("graph_rotation", DEFAULT.rotation()).forGetter(GraphSettings::rotation),
            Domain.CODEC.optionalFieldOf("graph_domain_x", DEFAULT.domainA()).forGetter(GraphSettings::domainA),
            Domain.CODEC.optionalFieldOf("graph_domain_z", DEFAULT.domainB()).forGetter(GraphSettings::domainB),
            Domain.CODEC.optionalFieldOf("graph_range", DEFAULT.range()).forGetter(GraphSettings::range)
    ).apply(instance, GraphSettings::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, GraphSettings> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public GraphSettings {
        texture = texture != null ? texture : DEFAULT_TEXTURE;
        rgba = normalizeRgba(rgba);
        scale = copyOrDefault(scale, DEFAULT_SCALE);
        translation = copyOrDefault(translation, DEFAULT_TRANSLATION);
        rotation = copyOrDefault(rotation, DEFAULT_ROTATION);
        domainA = domainA != null ? domainA : DEFAULT_DOMAIN;
        domainB = domainB != null ? domainB : DEFAULT_DOMAIN;
        range = range != null ? range : DEFAULT_RANGE;
    }

    public static GraphSettings from(TileGCBase<?> tile) {
        return new GraphSettings(
                tile.getFunction(),
                tile.tex,
                tile.cropToRange(),
                tile.colorSlope,
                tile.collision,
                tile.rgba,
                tile.tileCount,
                tile.getResolution(),
                tile.getDiscThresh(),
                tile.getAggDiscThresh(),
                tile.scale,
                tile.translation,
                tile.rotation,
                tile.domainA,
                tile.domainB,
                tile.range
        );
    }

    public static DataResult<GraphSettings> parse(CompoundTag tag) {
        return CODEC.parse(NbtOps.INSTANCE, tag);
    }

    public static GraphSettings parseOrDefault(CompoundTag tag) {
        return parse(tag).result().orElse(DEFAULT);
    }

    public CompoundTag writeTo(CompoundTag tag) {
        Tag encoded = CODEC.encodeStart(NbtOps.INSTANCE, this).getOrThrow();
        if (encoded instanceof CompoundTag encodedCompound) {
            tag.merge(encodedCompound);
        }
        return tag;
    }

    public GraphSettings withFunction(Expression function) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withTexture(String texture) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withCropToRange(boolean cropToRange) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withColorSlope(boolean colorSlope) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withCollision(boolean collision) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withRgba(int[] rgba) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withTileCount(int tileCount) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withResolution(double resolution) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withDiscThresh(double discThresh) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withAggDiscThresh(double aggDiscThresh) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withScale(Vector3d scale) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withTranslation(Vector3d translation) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withRotation(Vector3d rotation) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withDomainA(Domain domainA) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withDomainB(Domain domainB) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public GraphSettings withRange(Domain range) {
        return new GraphSettings(function, texture, cropToRange, colorSlope, collision, rgba, tileCount, resolution, discThresh,
                aggDiscThresh, scale, translation, rotation, domainA, domainB, range);
    }

    public void applyTo(TileGCBase<?> tile) {
        tile.setErrored(false);
        tile.renderReady = false;

        String functionText = function == null ? "" : function.writeToString();
        try {
            tile.setFunction(function);
            tile.setFunctionText(functionText);
        } catch (NumberFormatException e) {
            tile.setErrored(true, "Invalid number formatting.");
            tile.setErroredFunction(functionText);
            e.printStackTrace();
        }

        tile.tex = texture;
        tile.cropToRange(cropToRange);
        tile.colorSlope = colorSlope;
        tile.collision = collision;
        tile.rgba = rgba();
        tile.tileCount = tileCount;
        tile.setResolution(resolution);
        tile.setDiscThresh(discThresh);
        tile.setAggDiscThresh(aggDiscThresh);
        tile.scale = scale();
        tile.translation = translation();
        tile.rotation = rotation();
        tile.domainA = domainA;
        tile.domainB = domainB;
        tile.range = range;

        if (tile.hasLevel() && tile.getLevel().isClientSide) {
            tile.genMesh();
        }
    }

    @Override
    public int[] rgba() {
        return rgba.clone();
    }

    @Override
    public Vector3d scale() {
        return new Vector3d(scale);
    }

    @Override
    public Vector3d translation() {
        return new Vector3d(translation);
    }

    @Override
    public Vector3d rotation() {
        return new Vector3d(rotation);
    }

    private static int[] normalizeRgba(int[] rgba) {
        if (rgba == null || rgba.length == 0) {
            return DEFAULT_RGBA.clone();
        }
        if (rgba.length == 4) {
            int[] expanded = new int[5];
            System.arraycopy(rgba, 0, expanded, 0, rgba.length);
            return expanded;
        }
        return rgba.clone();
    }

    private static Vector3d copyOrDefault(Vector3d value, Vector3d defaultValue) {
        return new Vector3d(value != null ? value : defaultValue);
    }
}
