package dev.lucaargolo.nexo.feature.world.decoration;

import com.mojang.serialization.Codec;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

public final class NexoDecorationFeature extends Feature<NexoDecorationFeature.Config> {

    private final @NotNull NexoMinecraft nexo;

    public NexoDecorationFeature(@NotNull NexoMinecraft nexo) {
        super(Config.CODEC);
        this.nexo = nexo;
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
                this.nexo.generationToUnit(context.level(), null),
                new Vector3i(pos.getX(), pos.getY(), pos.getZ()),
                context.random()::nextLong
        );
    }

    public record Config(ResourceLocation id) implements FeatureConfiguration {

        static final Codec<Config> CODEC = ResourceLocation.CODEC.fieldOf("definition").xmap(Config::new, Config::id).codec();

    }

}
