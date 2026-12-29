package dev.lucaargolo.nexo.feature.world.decoration;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class NexoWorldFilter extends PlacementFilter {

    private static final MapCodec<NexoWorldFilter> CODEC = ResourceLocation.CODEC.listOf().fieldOf("worlds").xmap(NexoWorldFilter::new, filter -> filter.worlds);

    public static final PlacementModifierType<NexoWorldFilter> TYPE = () -> CODEC;

    private final List<ResourceLocation> worlds;

    NexoWorldFilter(List<ResourceLocation> worlds) {
        this.worlds = worlds;
    }

    @Override
    public @NotNull PlacementModifierType<?> type() {
        return TYPE;
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, @NotNull RandomSource random, @NotNull BlockPos pos) {
        return worlds.contains(context.getLevel().getLevel().dimension().location());
    }
}
