package dev.lucaargolo.nexo.builtin;

import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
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
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Color;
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
import org.joml.Matrix2d;
import org.joml.Matrix2f;
import org.joml.Matrix3d;
import org.joml.Matrix3f;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Quaterniond;
import org.joml.Quaternionf;
import org.joml.Vector2d;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4d;
import org.joml.Vector4f;
import org.joml.Vector4i;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;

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
        Feature.Identity<BooleanData> boolData = registerData(BooleanData.LOCATION, id -> new BooleanData(id, false));
        registerData(ByteData.LOCATION, id -> new ByteData(id, (byte) 0));
        Feature.Identity<ShortData> shortData = registerData(ShortData.LOCATION, id -> new ShortData(id, (short) 0));
        Feature.Identity<IntegerData> intData = registerData(IntegerData.LOCATION, id -> new IntegerData(id, 0));
        Feature.Identity<LongData> longData = registerData(LongData.LOCATION, id -> new LongData(id, 0L));
        Feature.Identity<FloatData> floatData = registerData(FloatData.LOCATION, id -> new FloatData(id, 0.0F));
        Feature.Identity<DoubleData> doubleData = registerData(DoubleData.LOCATION, id -> new DoubleData(id, 0.0));
        Feature.Identity<CharacterData> charData = registerData(CharacterData.LOCATION, id -> new CharacterData(id, '\0'));
        Feature.Identity<StringData> stringData = registerData(StringData.LOCATION, id -> new StringData(id, ""));
        Feature.Identity<TextData> textData = registerData(TextData.LOCATION, id -> new TextData(id, Text.literal("")));
        registerData(ColorData.LOCATION, id -> new ColorData(id, Color.WHITE));
        registerData(ArrayData.BOOLEAN_LOCATION, id -> new ArrayData<>(id, boolData, Boolean[]::new));
        registerData(ArrayData.BYTES_LOCATION, ArrayData::createBytes);
        registerData(ArrayData.SHORT_LOCATION, id -> new ArrayData<>(id, shortData, Short[]::new));
        ArrayData<Integer> intArray = registerData(ArrayData.INT_LOCATION, id -> new ArrayData<>(id, intData, Integer[]::new)).get();
        ArrayData<Long> longArray = registerData(ArrayData.LONG_LOCATION, id -> new ArrayData<>(id, longData, Long[]::new)).get();
        ArrayData<Float> floatArray = registerData(ArrayData.FLOAT_LOCATION, id -> new ArrayData<>(id, floatData, Float[]::new)).get();
        ArrayData<Double> doubleArray = registerData(ArrayData.DOUBLE_LOCATION, id -> new ArrayData<>(id, doubleData, Double[]::new)).get();
        registerData(ArrayData.CHAR_LOCATION, id -> new ArrayData<>(id, charData, Character[]::new));
        ArrayData<String> stringArray = registerData(ArrayData.STRING_LOCATION, id -> new ArrayData<>(id, stringData, String[]::new)).get();
        registerData(ArrayData.TEXT_LOCATION, id -> new ArrayData<>(id, textData, Text[]::new));
        Feature.Identity<DataBase<UUID>> uuidData = registerData(SimpleData.UUID_LOCATION, id -> longArray.map(
                id,
                () -> new UUID(0L, 0L),
                a -> new UUID(a[0], a[1]),
                u -> new Long[]{u.getMostSignificantBits(), u.getLeastSignificantBits()}
        ));
        registerData(SimpleData.LOCATION_LOCATION, id -> stringArray.map(
                id,
                () -> Location.of(Nexo.MOD_ID, "empty"),
                a -> Location.of(a[0], a[1]),
                l -> new String[]{l.namespace(), l.path()}
        ));
        registerData(SimpleData.VECTOR2I_LOCATION, id -> intArray.map(id, Vector2i::new, a -> new Vector2i(a[0], a[1]), v -> new Integer[]{v.x, v.y}));
        registerData(SimpleData.VECTOR3I_LOCATION, id -> intArray.map(id, Vector3i::new, a -> new Vector3i(a[0], a[1], a[2]), v -> new Integer[]{v.x, v.y, v.z}));
        registerData(SimpleData.VECTOR4I_LOCATION, id -> intArray.map(
                id,
                Vector4i::new,
                a -> new Vector4i(a[0], a[1], a[2], a[3]),
                v -> new Integer[]{v.x, v.y, v.z, v.w}
        ));
        registerData(SimpleData.VECTOR2F_LOCATION, id -> floatArray.map(id, Vector2f::new, a -> new Vector2f(a[0], a[1]), v -> new Float[]{v.x, v.y}));
        registerData(SimpleData.VECTOR3F_LOCATION, id -> floatArray.map(id, Vector3f::new, a -> new Vector3f(a[0], a[1], a[2]), v -> new Float[]{v.x, v.y, v.z}));
        registerData(SimpleData.VECTOR4F_LOCATION, id -> floatArray.map(
                id,
                Vector4f::new,
                a -> new Vector4f(a[0], a[1], a[2], a[3]),
                v -> new Float[]{v.x, v.y, v.z, v.w}
        ));
        registerData(SimpleData.VECTOR2D_LOCATION, id -> doubleArray.map(id, Vector2d::new, a -> new Vector2d(a[0], a[1]), v -> new Double[]{v.x, v.y}));
        registerData(SimpleData.VECTOR3D_LOCATION, id -> doubleArray.map(id, Vector3d::new, a -> new Vector3d(a[0], a[1], a[2]), v -> new Double[]{v.x, v.y, v.z}));
        registerData(SimpleData.VECTOR4D_LOCATION, id -> doubleArray.map(
                id,
                Vector4d::new,
                a -> new Vector4d(a[0], a[1], a[2], a[3]),
                v -> new Double[]{v.x, v.y, v.z, v.w}
        ));
        registerData(SimpleData.QUATERNIONF_LOCATION, id -> floatArray.map(
                id,
                Quaternionf::new,
                a -> new Quaternionf(a[0], a[1], a[2], a[3]),
                q -> new Float[]{q.x, q.y, q.z, q.w}
        ));
        registerData(SimpleData.QUATERNIOND_LOCATION, id -> doubleArray.map(
                id,
                Quaterniond::new,
                a -> new Quaterniond(a[0], a[1], a[2], a[3]),
                q -> new Double[]{q.x, q.y, q.z, q.w}
        ));
        registerData(SimpleData.MATRIX2F_LOCATION, id -> floatArray.map(
                id,
                Matrix2f::new,
                a -> new Matrix2f(a[0], a[1], a[2], a[3]),
                m -> new Float[]{m.m00(), m.m01(), m.m10(), m.m11()}
        ));
        registerData(SimpleData.MATRIX3F_LOCATION, id -> floatArray.map(
                id,
                Matrix3f::new,
                a -> new Matrix3f(a[0], a[1], a[2], a[3], a[4], a[5], a[6], a[7], a[8]),
                m -> new Float[]{
                        m.m00(), m.m01(), m.m02(),
                        m.m10(), m.m11(), m.m12(),
                        m.m20(), m.m21(), m.m22()
                }
        ));
        registerData(SimpleData.MATRIX4F_LOCATION, id -> floatArray.map(
                id,
                Matrix4f::new,
                a -> new Matrix4f(
                        a[0], a[1], a[2], a[3],
                        a[4], a[5], a[6], a[7],
                        a[8], a[9], a[10], a[11],
                        a[12], a[13], a[14], a[15]
                ),
                m -> new Float[]{
                        m.m00(), m.m01(), m.m02(), m.m03(),
                        m.m10(), m.m11(), m.m12(), m.m13(),
                        m.m20(), m.m21(), m.m22(), m.m23(),
                        m.m30(), m.m31(), m.m32(), m.m33()
                }
        ));
        registerData(SimpleData.MATRIX2D_LOCATION, id -> doubleArray.map(
                id,
                Matrix2d::new,
                a -> new Matrix2d(a[0], a[1], a[2], a[3]),
                m -> new Double[]{m.m00(), m.m01(), m.m10(), m.m11()}
        ));
        registerData(SimpleData.MATRIX3D_LOCATION, id -> doubleArray.map(
                id,
                Matrix3d::new,
                a -> new Matrix3d(a[0], a[1], a[2], a[3], a[4], a[5], a[6], a[7], a[8]),
                m -> new Double[]{
                        m.m00(), m.m01(), m.m02(),
                        m.m10(), m.m11(), m.m12(),
                        m.m20(), m.m21(), m.m22()
                }
        ));
        registerData(SimpleData.MATRIX4D_LOCATION, id -> doubleArray.map(
                id,
                Matrix4d::new,
                a -> new Matrix4d(
                        a[0], a[1], a[2], a[3],
                        a[4], a[5], a[6], a[7],
                        a[8], a[9], a[10], a[11],
                        a[12], a[13], a[14], a[15]
                ),
                m -> new Double[]{
                        m.m00(), m.m01(), m.m02(), m.m03(),
                        m.m10(), m.m11(), m.m12(), m.m13(),
                        m.m20(), m.m21(), m.m22(), m.m23(),
                        m.m30(), m.m31(), m.m32(), m.m33()
                }
        ));

        Feature.Identity<DataBase<UniverseSyncPayload>> universeSyncData = registerData(
                Location.of(NexoMinecraft.MOD_ID, "universe_sync_data"),
                UniverseSyncPayload::data
        );
        this.universeSync = this.nexo.features().register(
                Feature.Type.<UniverseSyncPayload, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "universe_sync"),
                id -> SimplePacket.builder(universeSyncData, EntityUnit.class)
                        .handler(UniverseSyncPayload::handle)
                        .build(id)
        ).get();

        Feature.Identity<DataBase<PlaySoundPayload>> playSoundData = registerData(Location.of(NexoMinecraft.MOD_ID, "sound_play_data"), PlaySoundPayload::data);
        this.playSound = this.nexo.features().register(
                Feature.Type.<PlaySoundPayload, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "sound_play"),
                id -> SimplePacket.builder(playSoundData, EntityUnit.class)
                        .handler(PlaySoundPayload::handle)
                        .build(id)
        ).get();

        Feature.Identity<DataBase<StopSoundPayload>> stopSoundData = registerData(Location.of(NexoMinecraft.MOD_ID, "sound_stop_data"), StopSoundPayload::data);
        this.stopSound = this.nexo.features().register(
                Feature.Type.<StopSoundPayload, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "sound_stop"),
                id -> SimplePacket.builder(stopSoundData, EntityUnit.class)
                        .handler(StopSoundPayload::handle)
                        .build(id)
        ).get();

        Feature.Identity<DataBase<SpawnParticlePayload>> spawnParticleData = registerData(
                Location.of(NexoMinecraft.MOD_ID, "particle_spawn_data"),
                SpawnParticlePayload::data
        );
        this.spawnParticle = this.nexo.features().register(
                Feature.Type.<SpawnParticlePayload, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "particle_spawn"),
                id -> SimplePacket.builder(spawnParticleData, EntityUnit.class)
                        .handler(SpawnParticlePayload::handle)
                        .build(id)
        ).get();

        Feature.Identity<DataBase<SpawnEmitterPayload>> spawnEmitterData = registerData(
                Location.of(NexoMinecraft.MOD_ID, "particle_emitter_data"),
                SpawnEmitterPayload::data
        );
        this.spawnEmitter = this.nexo.features().register(
                Feature.Type.<SpawnEmitterPayload, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "particle_emitter"),
                id -> SimplePacket.builder(spawnEmitterData, EntityUnit.class)
                        .handler(SpawnEmitterPayload::handle)
                        .build(id)
        ).get();

        this.stopEmitter = this.nexo.features().register(
                Feature.Type.<UUID, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "particle_stop_emitter"),
                id -> SimplePacket.builder(uuidData, EntityUnit.class)
                        .handler((unit, receiver) -> this.nexo.getParticleHandler().handleClientStopEmitter(unit.value()))
                        .build(id)
        ).get();

        Feature.Identity<DataBase<ChunkWorldGenSyncPayload>> chunkWorldGenSyncData = registerData(
                Location.of(NexoMinecraft.MOD_ID, "chunk_worldgen_sync_data"),
                ChunkWorldGenSyncPayload::data
        );
        this.chunkWorldGenSync = this.nexo.features().register(
                Feature.Type.<ChunkWorldGenSyncPayload, EntityUnit>packet(),
                Location.of(NexoMinecraft.MOD_ID, "chunk_worldgen_sync"),
                id -> SimplePacket.builder(chunkWorldGenSyncData, EntityUnit.class)
                        .handler(ChunkWorldGenSyncPayload::handle)
                        .build(id)
        ).get();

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

    private <D extends DataBase<?>> @NotNull Feature.Identity<D> registerData(
            @NotNull Location location,
            @NotNull Function<Feature.@NotNull Identity<?>, @NotNull D> factory
    ) {
        return this.nexo.features().register(Feature.Type.data(), location, factory);
    }

}
