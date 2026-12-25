package dev.lucaargolo.nexo.feature.world.decoration;

import com.mojang.serialization.Codec;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.world.MinecraftWorldGen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import org.joml.Vector3i;

public final class NexoDecorationFeature extends Feature<NexoDecorationFeature.Config> {

    public static final NexoDecorationFeature INSTANCE = new NexoDecorationFeature();

    private NexoDecorationFeature() {
        super(Config.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<Config> context) {
        ResourceLocation id = context.config().id();
        DecorationBase decoration = MinecraftFeature.DECORATION.lookup(NexoMinecraft.id(id));
        if (decoration == null) {
            throw new IllegalStateException("Missing Nexo decoration " + id);
        }
        BlockPos pos = context.origin();
        return decoration.generate(
                MinecraftWorldGen.nexo().generationToUnit(context.level(), null),
                new Vector3i(pos.getX(), pos.getY(), pos.getZ()),
                context.random()::nextLong
        );
    }

    public record Config(ResourceLocation id) implements FeatureConfiguration {

        static final Codec<Config> CODEC = ResourceLocation.CODEC.fieldOf("definition").xmap(Config::new, Config::id).codec();

    }

}
