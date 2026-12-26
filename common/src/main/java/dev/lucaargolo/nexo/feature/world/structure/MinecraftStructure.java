package dev.lucaargolo.nexo.feature.world.structure;

import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public final class MinecraftStructure {

    private MinecraftStructure() {

    }

    public static @NotNull StructureBase register(@NotNull NexoMinecraft nexo, @NotNull StructureBase structure) {
        MinecraftRegistryHandler handler = nexo.getRegistryHandler();
        ResourceLocation id = NexoMinecraft.rl(structure.location());
        ResourceLocation selector = id.withPrefix("has_structure/");
        nexo.tag(Feature.Type.BIOME, Feature.Tag.of(NexoMinecraft.id(selector)), builder -> {
            if (structure.biomes().isEmpty() && structure.biomeTags().isEmpty()) {
                MinecraftFeature.BIOME.values().forEach(biome -> builder.addOptional(biome.location()));
            } else {
                structure.biomes().forEach(builder::add);
                structure.biomeTags().forEach(builder::addOptionalTag);
            }
        });
        int spacing = Math.ceilDiv(structure.spacing(), 16);
        int separation = Math.ceilDiv(structure.separation(), 16);
        if (separation < 0 || spacing <= separation || spacing > 4096) {
            throw new IllegalArgumentException("Invalid grid spacing for " + id);
        }
        handler.registerDynamicFeature(Registries.STRUCTURE, id, () -> {
            var biomes = handler.lookup(Registries.BIOME).getOrThrow(TagKey.create(Registries.BIOME, selector));
            TerrainAdjustment adjustment = switch (structure.adaptation()) {
                case NONE -> TerrainAdjustment.NONE;
                case BURY -> TerrainAdjustment.BURY;
                case BASE -> TerrainAdjustment.BEARD_THIN;
                case FULL -> TerrainAdjustment.BEARD_BOX;
            };
            return new NexoStructure(nexo, new Structure.StructureSettings(biomes, Map.of(), GenerationStep.Decoration.SURFACE_STRUCTURES, adjustment), id);
        });
        handler.registerDynamicFeature(Registries.STRUCTURE_SET, id, () -> new StructureSet(
                handler.getDynamicFeature(ResourceKey.create(Registries.STRUCTURE, id)),
                new RandomSpreadStructurePlacement(spacing, separation, RandomSpreadType.LINEAR, id.hashCode() & Integer.MAX_VALUE)
        ));
        return structure;
    }

    static StructureBase resolve(ResourceLocation id) {
        StructureBase definition = MinecraftFeature.STRUCTURE.lookup(NexoMinecraft.id(id));
        if (definition == null) {
            throw new IllegalStateException("Missing Nexo structure " + id);
        }
        return definition;
    }

}
