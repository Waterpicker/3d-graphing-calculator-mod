package graphingcalculator3d.common.util.nbthandler;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.joml.Vector3d;

import java.util.stream.IntStream;

public final class GCCodecs {
    public static final Codec<Vector3d> VECTOR3D = RecordCodecBuilder.create(instance -> instance.group(
            Codec.DOUBLE.fieldOf("x").forGetter(Vector3d::x),
            Codec.DOUBLE.fieldOf("y").forGetter(Vector3d::y),
            Codec.DOUBLE.fieldOf("z").forGetter(Vector3d::z)
    ).apply(instance, Vector3d::new));

    public static final Codec<int[]> INT_ARRAY = Codec.INT_STREAM.xmap(
            IntStream::toArray,
            IntStream::of
    );

    private GCCodecs() {
    }
}
