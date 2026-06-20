package graphingcalculator3d.common.util.nbthandler;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class Domain {
    public static final Codec<Domain> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.DOUBLE.fieldOf("min").forGetter(Domain::min),
            Codec.DOUBLE.fieldOf("max").forGetter(Domain::max)
    ).apply(instance, Domain::new));

    private final double min;
    private final double max;
    private final double length;

    public Domain(double min, double max) {
        this.min = min;
        this.max = max;
        this.length = max - min;
    }

    public double min() {
        return min;
    }

    public double max() {
        return max;
    }

    public double length() {
        return length;
    }
}
