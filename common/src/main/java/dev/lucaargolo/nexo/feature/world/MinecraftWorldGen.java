package dev.lucaargolo.nexo.feature.world;

import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.feature.world.biome.NexoBiomeSource;
import dev.lucaargolo.nexo.feature.world.decoration.NexoDecorationFeature;
import dev.lucaargolo.nexo.feature.world.decoration.NexoWorldFilter;
import dev.lucaargolo.nexo.feature.world.structure.NexoStructure;
import dev.lucaargolo.nexo.feature.world.structure.NexoStructurePiece;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class MinecraftWorldGen {

    private static NexoMinecraft instance;

    private MinecraftWorldGen() {

    }

    public static @NotNull NexoMinecraft nexo() {
        return instance;
    }

    public static void init(@NotNull NexoMinecraft nexo) {
        instance = nexo;
        MinecraftRegistryHandler handler = nexo.getRegistryHandler();
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Nexo.MOD_ID, "worldgen");
        handler.registerBuiltinFeature(BuiltInRegistries.BIOME_SOURCE, id, () -> NexoBiomeSource.CODEC);
        handler.registerBuiltinFeature(BuiltInRegistries.CHUNK_GENERATOR, id, () -> NexoChunkGenerator.CODEC);
        handler.registerBuiltinFeature(BuiltInRegistries.FEATURE, id, () -> NexoDecorationFeature.INSTANCE);
        handler.registerBuiltinFeature(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, id, () -> NexoWorldFilter.TYPE);
        handler.registerBuiltinFeature(BuiltInRegistries.STRUCTURE_TYPE, id, () -> NexoStructure.TYPE);
        handler.registerBuiltinFeature(BuiltInRegistries.STRUCTURE_PIECE, id, () -> NexoStructurePiece.TYPE);
    }

}
