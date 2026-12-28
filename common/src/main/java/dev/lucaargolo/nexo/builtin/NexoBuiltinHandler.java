package dev.lucaargolo.nexo.builtin;

import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.ArrayData;
import dev.lucaargolo.nexo.api.feature.data.BooleanData;
import dev.lucaargolo.nexo.api.feature.data.ByteData;
import dev.lucaargolo.nexo.api.feature.data.CharacterData;
import dev.lucaargolo.nexo.api.feature.data.ColorData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DoubleData;
import dev.lucaargolo.nexo.api.feature.data.FloatData;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.LongData;
import dev.lucaargolo.nexo.api.feature.data.ShortData;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.SimplePacket;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.builtin.network.ChunkWorldGenSyncPayload;
import dev.lucaargolo.nexo.builtin.network.PlaySoundPayload;
import dev.lucaargolo.nexo.builtin.network.SpawnEmitterPayload;
import dev.lucaargolo.nexo.builtin.network.SpawnParticlePayload;
import dev.lucaargolo.nexo.builtin.network.StopSoundPayload;
import dev.lucaargolo.nexo.builtin.network.UniverseSyncPayload;
import dev.lucaargolo.nexo.feature.block.NexoLightBlock;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.feature.world.NexoChunkGenerator;
import dev.lucaargolo.nexo.feature.world.biome.NexoBiomeSource;
import dev.lucaargolo.nexo.feature.world.decoration.NexoDecorationFeature;
import dev.lucaargolo.nexo.feature.world.decoration.NexoWorldFilter;
import dev.lucaargolo.nexo.feature.world.structure.NexoStructure;
import dev.lucaargolo.nexo.feature.world.structure.NexoStructurePiece;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.UUID;

public final class NexoBuiltinHandler {

    private final @NotNull NexoMinecraft nexo;
    private @Nullable PacketBase<UniverseSyncPayload, EntityUnit> universeSync;
    private @Nullable PacketBase<PlaySoundPayload, EntityUnit> playSound;
    private @Nullable PacketBase<StopSoundPayload, EntityUnit> stopSound;
    private @Nullable PacketBase<SpawnParticlePayload, EntityUnit> spawnParticle;
    private @Nullable PacketBase<SpawnEmitterPayload, EntityUnit> spawnEmitter;
    private @Nullable PacketBase<UUID, EntityUnit> stopEmitter;
    private @Nullable PacketBase<ChunkWorldGenSyncPayload, EntityUnit> chunkWorldGenSync;
    private @Nullable Holder<RecipeType<?>> recipeType;
    private @Nullable Holder<RecipeSerializer<?>> recipeSerializer;
    private @Nullable MapCodec<NexoBiomeSource> biomeSourceCodec;
    private @Nullable MapCodec<NexoChunkGenerator> chunkGeneratorCodec;
    private @Nullable NexoDecorationFeature decorationFeature;
    private @Nullable StructureType<NexoStructure> structureType;
    private @Nullable StructurePieceType structurePieceType;
    private @Nullable Holder<Block> lightBlock;

    public NexoBuiltinHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public @Nullable PacketBase<UniverseSyncPayload, EntityUnit> universeSync() {
        return this.universeSync;
    }

    public @Nullable PacketBase<PlaySoundPayload, EntityUnit> playSound() {
        return this.playSound;
    }

    public @Nullable PacketBase<StopSoundPayload, EntityUnit> stopSound() {
        return this.stopSound;
    }

    public @Nullable PacketBase<SpawnParticlePayload, EntityUnit> spawnParticle() {
        return this.spawnParticle;
    }

    public @Nullable PacketBase<SpawnEmitterPayload, EntityUnit> spawnEmitter() {
        return this.spawnEmitter;
    }

    public @Nullable PacketBase<UUID, EntityUnit> stopEmitter() {
        return this.stopEmitter;
    }

    public @Nullable PacketBase<ChunkWorldGenSyncPayload, EntityUnit> chunkWorldGenSync() {
        return this.chunkWorldGenSync;
    }

    public @NotNull RecipeType<?> recipeType() {
        return Objects.requireNonNull(this.recipeType, "Nexo recipe type is not initialized").value();
    }

    public @NotNull RecipeSerializer<?> recipeSerializer() {
        return Objects.requireNonNull(this.recipeSerializer, "Nexo recipe serializer is not initialized").value();
    }

    public @NotNull MapCodec<NexoBiomeSource> biomeSourceCodec() {
        return Objects.requireNonNull(this.biomeSourceCodec, "Nexo biome source codec is not initialized");
    }

    public @NotNull MapCodec<NexoChunkGenerator> chunkGeneratorCodec() {
        return Objects.requireNonNull(this.chunkGeneratorCodec, "Nexo chunk generator codec is not initialized");
    }

    public @NotNull NexoDecorationFeature decorationFeature() {
        return Objects.requireNonNull(this.decorationFeature, "Nexo decoration feature is not initialized");
    }

    public @NotNull StructureType<NexoStructure> structureType() {
        return Objects.requireNonNull(this.structureType, "Nexo structure type is not initialized");
    }

    public @NotNull StructurePieceType structurePieceType() {
        return Objects.requireNonNull(this.structurePieceType, "Nexo structure piece type is not initialized");
    }

    public @NotNull NexoLightBlock lightBlock() {
        return (NexoLightBlock) Objects.requireNonNull(this.lightBlock, "Nexo light block is not initialized").value();
    }

    public void init() {
        this.nexo.registerFeature(BooleanData.BOOLEAN, Location.of(Nexo.MOD_ID, "boolean"));
        this.nexo.registerFeature(ByteData.BYTE, Location.of(Nexo.MOD_ID, "byte"));
        this.nexo.registerFeature(ShortData.SHORT, Location.of(Nexo.MOD_ID, "short"));
        this.nexo.registerFeature(IntegerData.INT, Location.of(Nexo.MOD_ID, "int"));
        this.nexo.registerFeature(LongData.LONG, Location.of(Nexo.MOD_ID, "long"));
        this.nexo.registerFeature(FloatData.FLOAT, Location.of(Nexo.MOD_ID, "float"));
        this.nexo.registerFeature(DoubleData.DOUBLE, Location.of(Nexo.MOD_ID, "double"));
        this.nexo.registerFeature(CharacterData.CHAR, Location.of(Nexo.MOD_ID, "char"));
        this.nexo.registerFeature(StringData.STRING, Location.of(Nexo.MOD_ID, "string"));
        this.nexo.registerFeature(TextData.TEXT, Location.of(Nexo.MOD_ID, "text"));
        this.nexo.registerFeature(ColorData.COLOR, Location.of(Nexo.MOD_ID, "color"));
        this.nexo.registerFeature(ArrayData.BOOLEAN, Location.of(Nexo.MOD_ID, "boolean_array"));
        this.nexo.registerFeature(ArrayData.BYTES, Location.of(Nexo.MOD_ID, "byte_array"));
        this.nexo.registerFeature(ArrayData.SHORT, Location.of(Nexo.MOD_ID, "short_array"));
        this.nexo.registerFeature(ArrayData.INT, Location.of(Nexo.MOD_ID, "int_array"));
        this.nexo.registerFeature(ArrayData.LONG, Location.of(Nexo.MOD_ID, "long_array"));
        this.nexo.registerFeature(ArrayData.FLOAT, Location.of(Nexo.MOD_ID, "float_array"));
        this.nexo.registerFeature(ArrayData.DOUBLE, Location.of(Nexo.MOD_ID, "double_array"));
        this.nexo.registerFeature(ArrayData.CHAR, Location.of(Nexo.MOD_ID, "char_array"));
        this.nexo.registerFeature(ArrayData.STRING, Location.of(Nexo.MOD_ID, "string_array"));
        this.nexo.registerFeature(ArrayData.TEXT, Location.of(Nexo.MOD_ID, "text_array"));
        this.nexo.registerFeature(SimpleData.UUID, Location.of(Nexo.MOD_ID, "uuid"));
        this.nexo.registerFeature(SimpleData.LOCATION, Location.of(Nexo.MOD_ID, "location"));
        this.nexo.registerFeature(SimpleData.VECTOR2I, Location.of(Nexo.MOD_ID, "vector2i"));
        this.nexo.registerFeature(SimpleData.VECTOR3I, Location.of(Nexo.MOD_ID, "vector3i"));
        this.nexo.registerFeature(SimpleData.VECTOR4I, Location.of(Nexo.MOD_ID, "vector4i"));
        this.nexo.registerFeature(SimpleData.VECTOR2F, Location.of(Nexo.MOD_ID, "vector2f"));
        this.nexo.registerFeature(SimpleData.VECTOR3F, Location.of(Nexo.MOD_ID, "vector3f"));
        this.nexo.registerFeature(SimpleData.VECTOR4F, Location.of(Nexo.MOD_ID, "vector4f"));
        this.nexo.registerFeature(SimpleData.VECTOR2D, Location.of(Nexo.MOD_ID, "vector2d"));
        this.nexo.registerFeature(SimpleData.VECTOR3D, Location.of(Nexo.MOD_ID, "vector3d"));
        this.nexo.registerFeature(SimpleData.VECTOR4D, Location.of(Nexo.MOD_ID, "vector4d"));
        this.nexo.registerFeature(SimpleData.QUATERNIONF, Location.of(Nexo.MOD_ID, "quaternionf"));
        this.nexo.registerFeature(SimpleData.QUATERNIOND, Location.of(Nexo.MOD_ID, "quaterniond"));
        this.nexo.registerFeature(SimpleData.MATRIX2F, Location.of(Nexo.MOD_ID, "matrix2f"));
        this.nexo.registerFeature(SimpleData.MATRIX3F, Location.of(Nexo.MOD_ID, "matrix3f"));
        this.nexo.registerFeature(SimpleData.MATRIX4F, Location.of(Nexo.MOD_ID, "matrix4f"));
        this.nexo.registerFeature(SimpleData.MATRIX2D, Location.of(Nexo.MOD_ID, "matrix2d"));
        this.nexo.registerFeature(SimpleData.MATRIX3D, Location.of(Nexo.MOD_ID, "matrix3d"));
        this.nexo.registerFeature(SimpleData.MATRIX4D, Location.of(Nexo.MOD_ID, "matrix4d"));

        DataBase<UniverseSyncPayload> universeSyncData = this.nexo.registerFeature(UniverseSyncPayload.data(), Location.of(NexoMinecraft.MOD_ID, "universe_sync_data"));
        this.universeSync = this.nexo.registerFeature(
                SimplePacket.builder(universeSyncData, EntityUnit.class)
                        .handler(UniverseSyncPayload::handle)
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "universe_sync")
        );

        DataBase<PlaySoundPayload> playSoundData = this.nexo.registerFeature(PlaySoundPayload.data(), Location.of(NexoMinecraft.MOD_ID, "sound_play_data"));
        this.playSound = this.nexo.registerFeature(
                SimplePacket.builder(playSoundData, EntityUnit.class)
                        .handler(PlaySoundPayload::handle)
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "sound_play")
        );

        DataBase<StopSoundPayload> stopSoundData = this.nexo.registerFeature(StopSoundPayload.data(), Location.of(NexoMinecraft.MOD_ID, "sound_stop_data"));
        this.stopSound = this.nexo.registerFeature(
                SimplePacket.builder(stopSoundData, EntityUnit.class)
                        .handler(StopSoundPayload::handle)
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "sound_stop")
        );

        DataBase<SpawnParticlePayload> spawnParticleData = this.nexo.registerFeature(SpawnParticlePayload.data(), Location.of(NexoMinecraft.MOD_ID, "particle_spawn_data"));
        this.spawnParticle = this.nexo.registerFeature(
                SimplePacket.builder(spawnParticleData, EntityUnit.class)
                        .handler(SpawnParticlePayload::handle)
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "particle_spawn")
        );

        DataBase<SpawnEmitterPayload> spawnEmitterData = this.nexo.registerFeature(SpawnEmitterPayload.data(), Location.of(NexoMinecraft.MOD_ID, "particle_emitter_data"));
        this.spawnEmitter = this.nexo.registerFeature(
                SimplePacket.builder(spawnEmitterData, EntityUnit.class)
                        .handler(SpawnEmitterPayload::handle)
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "particle_emitter")
        );

        this.stopEmitter = this.nexo.registerFeature(
                SimplePacket.builder(SimpleData.UUID, EntityUnit.class)
                        .handler((unit, receiver) -> this.nexo.getParticleHandler().handleClientStopEmitter(unit.value()))
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "particle_stop_emitter")
        );

        DataBase<ChunkWorldGenSyncPayload> chunkWorldGenSyncData = this.nexo.registerFeature(ChunkWorldGenSyncPayload.data(), Location.of(NexoMinecraft.MOD_ID, "chunk_worldgen_sync_data"));
        this.chunkWorldGenSync = this.nexo.registerFeature(
                SimplePacket.builder(chunkWorldGenSyncData, EntityUnit.class)
                        .handler(ChunkWorldGenSyncPayload::handle)
                        .build(),
                Location.of(NexoMinecraft.MOD_ID, "chunk_worldgen_sync")
        );

        MinecraftRegistryHandler handler = this.nexo.getRegistryHandler();
        ResourceLocation recipeId = NexoMinecraft.rl(Location.of(NexoMinecraft.MOD_ID, "recipe"));
        this.recipeType = handler.registerBuiltinFeature(BuiltInRegistries.RECIPE_TYPE, recipeId, () -> MinecraftRecipe.createRecipeType(recipeId));
        this.recipeSerializer = handler.registerBuiltinFeature(BuiltInRegistries.RECIPE_SERIALIZER, recipeId, () -> MinecraftRecipe.createSerializer(this.nexo));

        ResourceLocation worldgenId = NexoMinecraft.rl(Location.of(NexoMinecraft.MOD_ID, "worldgen"));
        this.biomeSourceCodec = NexoBiomeSource.codec(this.nexo);
        this.chunkGeneratorCodec = NexoChunkGenerator.codec(this.biomeSourceCodec);
        this.decorationFeature = new NexoDecorationFeature(this.nexo);
        this.structureType = NexoStructure.type(this.nexo);
        this.structurePieceType = NexoStructurePiece.type(this.nexo);
        handler.registerBuiltinFeature(BuiltInRegistries.BIOME_SOURCE, worldgenId, () -> this.biomeSourceCodec);
        handler.registerBuiltinFeature(BuiltInRegistries.CHUNK_GENERATOR, worldgenId, () -> this.chunkGeneratorCodec);
        handler.registerBuiltinFeature(BuiltInRegistries.FEATURE, worldgenId, () -> this.decorationFeature);
        handler.registerBuiltinFeature(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, worldgenId, () -> NexoWorldFilter.TYPE);
        handler.registerBuiltinFeature(BuiltInRegistries.STRUCTURE_TYPE, worldgenId, () -> this.structureType);
        handler.registerBuiltinFeature(BuiltInRegistries.STRUCTURE_PIECE, worldgenId, () -> this.structurePieceType);

        ResourceLocation lightId = NexoMinecraft.rl(Location.of(NexoMinecraft.MOD_ID, "light"));
        this.lightBlock = handler.registerBuiltinFeature(BuiltInRegistries.BLOCK, lightId, NexoLightBlock::new);
    }

    public boolean hasRecipeBuiltins() {
        return this.recipeType != null && this.recipeSerializer != null;
    }

}
