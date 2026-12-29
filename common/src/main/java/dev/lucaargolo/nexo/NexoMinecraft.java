package dev.lucaargolo.nexo;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.event.Event;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;

import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemCategoryUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.audio.MinecraftAudioHandler;
import dev.lucaargolo.nexo.builtin.NexoBuiltinHandler;
import dev.lucaargolo.nexo.particle.MinecraftParticleHandler;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.packet.MinecraftPacketPayload;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;

import dev.lucaargolo.nexo.language.MinecraftLanguageHandler;
import dev.lucaargolo.nexo.mixed.UnitCacheMixed;
import dev.lucaargolo.nexo.render.MinecraftRenderingHandler;
import dev.lucaargolo.nexo.resource.MinecraftResourceType;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.command.MinecraftCommandUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemCategoryUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.loot.MinecraftLootUnit;
import dev.lucaargolo.nexo.unit.packet.MinecraftPacketUnit;
import dev.lucaargolo.nexo.unit.particle.MinecraftEmitterUnit;
import dev.lucaargolo.nexo.unit.particle.MinecraftParticleUnit;
import dev.lucaargolo.nexo.unit.recipe.MinecraftRecipeUnit;
import dev.lucaargolo.nexo.unit.screen.MinecraftScreenUnit;
import dev.lucaargolo.nexo.unit.test.MinecraftTestUnit;
import dev.lucaargolo.nexo.unit.world.ClientMinecraftUniverse;
import dev.lucaargolo.nexo.unit.world.MinecraftUniverse;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.unit.world.biome.MinecraftBiomeUnit;
import dev.lucaargolo.nexo.unit.world.decoration.MinecraftDecorationUnit;
import dev.lucaargolo.nexo.unit.world.structure.MinecraftStructureUnit;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.packs.PackType;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;

public abstract class NexoMinecraft implements Nexo {

    private static final int MAX_DATA_SIZE = 1 << 20;
    private static final Map<Location, ResourceLocation> RL_CACHE = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, Location> ID_CACHE = new ConcurrentHashMap<>();

    public static final String MOD_ID = "nexo_minecraft";
    public static final Logger LOGGER = LoggerFactory.getLogger("Nexo");

    protected final NexoModDiscoveryHandler discoveryHandler;
    protected final MinecraftRegistryHandler registryHandler;
    protected final MinecraftCommandHandler commandHandler;

    @SideExclusive(Side.CLIENT)
    protected @Nullable MinecraftRenderingHandler renderingHandler;

    protected final MinecraftLanguageHandler languageHandler;
    protected final MinecraftAudioHandler audioHandler;
    protected final MinecraftParticleHandler particleHandler;
    protected final NexoBuiltinHandler builtinHandler;
    protected final MinecraftTagHandler tagHandler;
    protected final MinecraftTestHandler testHandler;

    @SideExclusive(Side.CLIENT)
    private @Nullable ClientMinecraftUniverse clientUniverse;

    private final Map<Class<?>, Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>>> listeners = new ConcurrentHashMap<>();

    private final @NotNull Set<@NotNull Location> pendingKeys = ConcurrentHashMap.newKeySet();

    private final Map<Resource.Type<?, ?>, Map<Location, Resource<?>>> resources = new ConcurrentHashMap<>();
    private final Map<Resource.Type<?, ?>, Map<Location, Resource<?>>> resourceCache = new ConcurrentHashMap<>();
    private final Map<Resource.Type<?, ?>, List<ResourceLoader<?>>> resourceLoaders = new ConcurrentHashMap<>();

    private final Map<ResourceKey<LootTable>, MinecraftLoot> wrappedLoots = new ConcurrentHashMap<>();

    private final @NotNull MinecraftPlatform minecraftPlatform;

    public NexoMinecraft() {
        this.minecraftPlatform = new MinecraftPlatformImpl(this);
        this.builtinHandler = new NexoBuiltinHandler(this);
        this.discoveryHandler = Utils.loadPlatformClass(this, NexoModDiscoveryHandler.class, this);
        this.testHandler = Utils.loadPlatformClass(this, MinecraftTestHandler.class, this);
        this.registryHandler = Utils.loadPlatformClass(this, MinecraftRegistryHandler.class, this);
        this.commandHandler = Utils.loadPlatformClass(this, MinecraftCommandHandler.class, this);
        this.audioHandler = Utils.loadSidedClass(this, MinecraftAudioHandler.class, this);
        this.particleHandler = Utils.loadSidedClass(this, MinecraftParticleHandler.class, this);
        this.tagHandler = new MinecraftTagHandler(this);
        this.languageHandler = new MinecraftLanguageHandler(this);
    }

    public NexoModDiscoveryHandler getDiscoveryHandler() {
        return discoveryHandler;
    }

    public MinecraftRegistryHandler getRegistryHandler() {
        return registryHandler;
    }

    public MinecraftCommandHandler getCommandHandler() {
        return commandHandler;
    }

    @SideExclusive(Side.CLIENT)
    public MinecraftRenderingHandler getRenderingHandler() {
        return Objects.requireNonNull(renderingHandler, "Rendering is unavailable on a dedicated server");
    }

    public MinecraftLanguageHandler getLanguageHandler() {
        return languageHandler;
    }

    public MinecraftAudioHandler getAudioHandler() {
        return audioHandler;
    }

    public MinecraftParticleHandler getParticleHandler() {
        return particleHandler;
    }

    public NexoBuiltinHandler getBuiltinHandler() {
        return builtinHandler;
    }

    public MinecraftTagHandler getTagHandler() {
        return tagHandler;
    }

    public MinecraftTestHandler getTestHandler() {
        return testHandler;
    }

    public @NotNull Map<ResourceKey<LootTable>, MinecraftLoot> getWrappedLoots() {
        return this.wrappedLoots;
    }

    @Override
    public @NotNull Platform getPlatform() {
        return new Platform(SharedConstants.getCurrentVersion().getName(), getLoader(), getLoaderVersion());
    }

    @Override
    public @NotNull Logger getLogger() {
        return LOGGER;
    }

    @Override
    public @NotNull Language language() {
        return this.languageHandler.language();
    }

    @Override
    public @NotNull Collection<@NotNull Mod> mods() {
        return this.discoveryHandler.getMods();
    }

    @Override
    public byte @Nullable [] loadResource(@NotNull Location location) {
        ResourceLocation rl = NexoMinecraft.rl(location);

        // 1. Try active Minecraft client ResourceManager (user resource packs override mod defaults)
        if (this.getSide().isClient()) {
            try {
                Minecraft minecraft = Minecraft.getInstance();
                var optResource = minecraft.getResourceManager().getResource(rl);
                if (optResource.isPresent()) {
                    try (InputStream is = optResource.get().open()) {
                        return is.readAllBytes();
                    }
                }
            } catch (Exception e) {
                LOGGER.debug("Failed to read resource {} from Minecraft client resource manager", location);
            }
        }

        // 2. Try active Minecraft server ResourceManager (datapacks override mod defaults)
        MinecraftServer currentServer = this.getServer();
        if (currentServer != null) {
            try {
                var optResource = currentServer.getResourceManager().getResource(rl);
                if (optResource.isPresent()) {
                    try (InputStream is = optResource.get().open()) {
                        return is.readAllBytes();
                    }
                }
            } catch (Exception e) {
                LOGGER.debug("Failed to read resource {} from Minecraft server resource manager", location);
            }
        }

        // 3. Try resources bundled with the Nexo API
        if (Nexo.MOD_ID.equals(location.namespace())) {
            try (InputStream is = Nexo.class.getResourceAsStream("/" + location.path())) {
                if (is != null) {
                    return is.readAllBytes();
                }
            } catch (IOException e) {
                LOGGER.debug("Failed to read bundled Nexo API resource {}", location);
            }
        }

        // 4. Try Nexo mod (directory or JAR)
        Mod mod = getMod(location.namespace());
        if (mod != null) {
            String resource = location.path();
            Path modPath = mod.path();
            try {
                if (Files.isDirectory(modPath)) {
                    Path file = modPath.resolve(resource);
                    if (Files.isRegularFile(file)) {
                        return Files.readAllBytes(file);
                    }
                    // Fallback: classpath resource (resources dir separate from classes dir in dev)
                    URL resourceUrl = Thread.currentThread().getContextClassLoader().getResource(resource);
                    if (resourceUrl != null) {
                        try (InputStream is = resourceUrl.openStream()) {
                            return is.readAllBytes();
                        }
                    }
                } else {
                    try (FileSystem fs = FileSystems.newFileSystem(modPath, (ClassLoader) null)) {
                        Path file = fs.getPath(resource);
                        if (Files.isRegularFile(file)) {
                            return Files.readAllBytes(file);
                        }
                    }
                }
            } catch (IOException e) {
                LOGGER.debug("Failed to read resource {} from mod {}", location, mod.value());
            }
        }

        // 5. Try vanilla pack or classpath /assets/ and /data/ fallbacks
        if (this.getSide().isClient()) {
            try {
                var vanillaPack = Minecraft.getInstance().getVanillaPackResources();
                var supplier = vanillaPack.getResource(PackType.CLIENT_RESOURCES, rl);
                if (supplier != null) {
                    try (InputStream is = supplier.get()) {
                        return is.readAllBytes();
                    }
                }
            } catch (Exception e) {
                LOGGER.debug("Failed to read resource {} from Minecraft vanilla pack", location);
            }
            try (InputStream is = NexoMinecraft.class.getResourceAsStream("/assets/" + rl.getNamespace() + "/" + rl.getPath())) {
                if (is != null) {
                    return is.readAllBytes();
                }
            } catch (Exception e) {
                LOGGER.debug("Failed to read asset {} from classpath", location);
            }
        }
        try (InputStream is = NexoMinecraft.class.getResourceAsStream("/data/" + rl.getNamespace() + "/" + rl.getPath())) {
            if (is != null) {
                return is.readAllBytes();
            }
        } catch (Exception e) {
            LOGGER.debug("Failed to read data {} from classpath", location);
        }

        return null;
    }

    @Override
    public boolean validate(@NotNull Nexo.Identity identity) {
        return MinecraftFeature.validate(this, identity);
    }

    @Override
    public boolean validate(@NotNull Unit<?> unit) {
        return unit instanceof MinecraftUnit<?>
                || unit instanceof MinecraftBiomeUnit
                || unit instanceof MinecraftDecorationUnit
                || unit instanceof MinecraftStructureUnit
                || unit instanceof MinecraftLootUnit
                || unit instanceof MinecraftEmitterUnit
                || unit instanceof MinecraftPacketUnit<?, ?>
                || unit instanceof MinecraftParticleUnit
                || unit instanceof MinecraftRecipeUnit
                || unit instanceof MinecraftTestUnit;
    }

    @Override
    public boolean validate(@NotNull Key<?> key) {
        return this.pendingKeys.remove(Location.of(key.namespace(), key.path()));
    }

    @Override
    public @Nullable <T extends Feature<T, U>, U extends Unit<T>> T getFeature(@NotNull Feature.Type<T, U> type, @NotNull Location location) {
        return MinecraftFeature.of(type).lookup(location);
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type) {
        return MinecraftFeature.of(type).values();
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag tag) {
        return this.tagHandler.getFeatures(type, tag);
    }

    @Override
    public @NotNull Set<Feature.@NotNull Tag> getTags(@NotNull Feature<?, ?> feature) {
        return this.tagHandler.getTags(feature);
    }

    @Override
    public boolean isTagged(@NotNull Feature<?, ?> feature, @NotNull Feature.Tag tag) {
        return this.tagHandler.isTagged(feature, tag);
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Set<Feature.@NotNull Tag> getTags(@NotNull Feature.Type<T, U> type) {
        return this.tagHandler.getTags(type);
    }

    @Override
    public <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            @NotNull Feature.Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> builder
    ) {
        this.tagHandler.tag(type, tag, builder);
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>, F extends T> F registerFeature(@NotNull F feature, @NotNull Location location) {
        for (Feature.Type<?, ?> type : Feature.Type.values()) {
            MinecraftFeature.Type<?, ?> t = MinecraftFeature.of(type);
            if (t.isInstance(feature)) {
                t.identify(this, feature, location, false);
                Feature<?, ?> registered = t.register(this, feature);
                this.tagHandler.recordInitialTags(registered);
                if (t.registryType() == MinecraftFeature.RegistryType.DIRECT) {
                    this.registryHandler.emitFeatureRegistered(registered);
                }
                return feature;
            }
        }
        throw new IllegalStateException(String.format("Cannot register %s", feature.getClass()));
    }

    @Override
    public @Nullable <T extends Resource<V>, V> T getResource(@NotNull Resource.Type<T, V> type, @NotNull Location location) {
        return MinecraftResourceType.of(type).lookup(this, location);
    }

    @Override
    public <T extends Resource<V>, V> void registerLoader(@NotNull Resource.Type<T, V> type, @NotNull ResourceLoader<V> loader) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(loader, "loader");
        this.resourceLoaders.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>(type.defaultLoaders())).add(loader);
    }

    @Override
    public <T extends Resource<V>, V> @NotNull List<@NotNull ResourceLoader<V>> getLoaders(@NotNull Resource.Type<T, V> type) {
        Objects.requireNonNull(type, "type");
        List<ResourceLoader<?>> loaders = this.resourceLoaders.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>(type.defaultLoaders()));
        return Nexo.<List<ResourceLoader<V>>>type(List.class).cast(Collections.unmodifiableList(loaders));
    }

    @Override
    public <E extends Event<T>, T> void on(@NotNull Class<E> eventType, @NotNull Event.Priority priority, @NotNull Predicate<E> listener) {
        listeners.computeIfAbsent(eventType, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(priority, k -> new CopyOnWriteArrayList<>())
                .add(listener);
    }

    @Override
    public <E extends Event<T>, T> void off(@NotNull Class<E> eventType, @NotNull Predicate<E> listener) {
        Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>> priorityMap = listeners.get(eventType);
        if (priorityMap != null) {
            for (CopyOnWriteArrayList<Predicate<?>> predicates : priorityMap.values()) {
                predicates.remove(listener);
            }
        }
    }

    @Override
    public <E extends Event<T>, T> @Nullable T emit(@NotNull E event) {
        Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>> priorityMap = listeners.get(event.getClass());
        boolean cancel = false;
        if (priorityMap != null) {
            for (Event.Priority priority : Event.Priority.values()) {
                List<Predicate<?>> predicates = priorityMap.get(priority);
                if (predicates != null) {
                    for (Predicate<?> predicate : predicates) {
                        Class<Predicate<E>> clazz = Nexo.type(Predicate.class);
                        try {
                            cancel = cancel || !clazz.cast(predicate).test(event);
                        } catch (Exception e) {
                            LOGGER.error("Failed to emit event {} to listener {}", event.getClass().getSimpleName(), predicate, e);
                        }
                    }
                }
            }
        }
        if (event.cancelable() && cancel) {
            return null;
        }
        return event.value();
    }

    @Override
    public @NotNull BlockUnit unit(@NotNull BlockBase block) {
        return stateToUnit(MinecraftFeature.BLOCK.convert(block).defaultBlockState());
    }

    @Override
    public @NotNull FluidUnit unit(@NotNull FluidBase fluid) {
        Fluid minecraft = MinecraftFluid.entry(fluid) == null
                ? MinecraftFeature.FLUID.convert(fluid)
                : MinecraftFluid.craft(this, fluid);
        return stateToUnit(minecraft.defaultFluidState());
    }

    @Override
    public @NotNull ItemUnit unit(@NotNull ItemBase item) {
        return stackToUnit(MinecraftFeature.ITEM.convert(item).getDefaultInstance());
    }

    @Override
    public @NotNull ItemUnit unit(@NotNull ItemBase item, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Item amount must not be negative");
        }
        ItemStack stack = MinecraftFeature.ITEM.convert(item).getDefaultInstance();
        stack.setCount(amount);
        return stackToUnit(stack);
    }

    @Override
    public @NotNull <D, R extends PacketReceiver> PacketUnit<D, R> unit(@NotNull PacketBase<D, R> packet, @NotNull D value) {
        Objects.requireNonNull(packet, "packet");
        Objects.requireNonNull(value, "value");
        return new MinecraftPacketUnit<>(this, packet, packet.role(), value);
    }

    @Override
    public @NotNull <D> ScreenUnit<D> unit(@NotNull ScreenBase<D> screen) {
        if (screen instanceof MinecraftScreen minecraftScreen) {
            return Utils.<MinecraftScreenUnit<D>>loadPlatformClass(this, MinecraftScreenUnit.class, this, screen, screen.role(), minecraftScreen.screen());
        }
        MinecraftScreen.ScreenCrafter<D> crafter = this.getSide().isClient() ? Nexo.<MinecraftScreen.ScreenCrafter<D>>type(MinecraftScreen.ScreenCrafter.class).cast(MinecraftScreen.crafter(screen)) : null;
        return Utils.<MinecraftScreenUnit<D>>loadPlatformClass(this, MinecraftScreenUnit.class, this, screen, screen.role(), crafter);
    }

    @Override
    public @NotNull RecipeUnit unit(@NotNull RecipeBase recipe) {
        return new MinecraftRecipeUnit(this, recipe, recipe.role(), null, null);
    }

    @Override
    public @NotNull RecipeUnit unit(@NotNull RecipeBase recipe, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(vaults, "vaults");
        return new MinecraftRecipeUnit(this, recipe, recipe.role(), null, vaults);
    }

    @Override
    public @NotNull LootUnit unit(@NotNull LootBase loot) {
        Objects.requireNonNull(loot, "loot");
        return new MinecraftLootUnit(this, loot, loot.role(), null, null);
    }

    @Override
    public @NotNull LootUnit unit(@NotNull LootBase loot, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(vaults, "vaults");
        return new MinecraftLootUnit(this, loot, loot.role(), null, vaults);
    }

    @Override
    public @NotNull LootUnit unit(@NotNull LootBase loot, @NotNull VaultProvider vaults, @Nullable Role role) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(vaults, "vaults");
        return new MinecraftLootUnit(this, loot, role, null, vaults);
    }

    @Override
    public @NotNull SoundUnit unit(@NotNull SoundBase sound, float volume, float pitch) {
        Objects.requireNonNull(sound, "sound");
        return this.audioHandler.createUnit(sound, volume, pitch);
    }

    @Override
    public @Nullable SoundUnit playSound(@NotNull SoundBase sound, @Nullable Key<Key.SoundChannel> channel, float volume, float pitch, boolean looping) {
        return this.audioHandler.playLocal(sound, channel, volume, pitch, looping);
    }

    @Override
    public @Nullable SoundUnit playSound(
            @NotNull PacketReceiver receiver,
            @NotNull SoundBase sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        return this.audioHandler.playReceiver(receiver, sound, channel, volume, pitch, looping);
    }

    @Override
    public void stopSound(@Nullable SoundBase sound, @Nullable Key<Key.SoundChannel> channel) {
        this.audioHandler.stopLocal(sound, channel);
    }

    @Override
    public void stopSound(@NotNull PacketReceiver receiver, @Nullable SoundBase sound, @Nullable Key<Key.SoundChannel> channel) {
        this.audioHandler.stopReceiver(receiver, sound, channel);
    }

    @Override
    public @NotNull ParticleUnit unit(@NotNull ParticleBase particle) {
        Objects.requireNonNull(particle, "particle");
        return this.particleHandler.createUnit(particle);
    }

    @Override
    public @Nullable ParticleUnit spawnParticle(
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        return this.particleHandler.spawnLocal(particle, pos, velocity, count, spread, force, configurator);
    }

    @Override
    public @Nullable ParticleUnit spawnParticle(
            @NotNull PacketReceiver receiver,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        return this.particleHandler.spawnReceiver(receiver, particle, pos, velocity, count, spread, force, configurator);
    }

    @Override
    public @Nullable EmitterUnit spawnEmitter(@NotNull EmitterBase emitter, @NotNull Vector3d pos) {
        return this.particleHandler.spawnEmitterLocal(emitter, pos);
    }

    @Override
    public @Nullable EmitterUnit spawnEmitter(@NotNull PacketReceiver receiver, @NotNull EmitterBase emitter, @NotNull Vector3d pos, boolean force) {
        return this.particleHandler.spawnEmitterReceiver(receiver, emitter, pos, force);
    }

    @Override
    public void clearParticles() {
        this.particleHandler.clearLocal();
    }

    @Override
    public @NotNull MinecraftPlatform minecraft() {
        return this.minecraftPlatform;
    }

    @Override
    public @Nullable Universe universe(@NotNull Side side) {
        if (side.isServer()) {
            MinecraftServer server = this.getServer();
            return server != null ? this.serverToUniverse(server) : null;
        }
        if (this.getSide().isClient()) {
            return this.clientUniverse;
        }
        return null;
    }

    @Override
    public @Nullable Universe universe() {
        MinecraftServer server = this.getServer();
        if (server != null && server.isSameThread()) {
            return this.serverToUniverse(server);
        }
        if (this.getSide().isClient() && this.clientUniverse != null) {
            return this.clientUniverse;
        }
        return server != null ? this.serverToUniverse(server) : null;
    }

    public <R extends Resource<V>, V> @NotNull Map<Location, R> getResources(@NotNull Resource.Type<R, V> type) {
        return Nexo.<Map<Location, R>>type(Map.class).cast(this.resources.computeIfAbsent(type, k -> new ConcurrentHashMap<>()));
    }

    public <R extends Resource<V>, V> @NotNull Map<Location, R> getResourceCache(@NotNull Resource.Type<R, V> type) {
        return Nexo.<Map<Location, R>>type(Map.class).cast(this.resourceCache.computeIfAbsent(type, k -> new ConcurrentHashMap<>()));
    }

    public void clearResourceCache() {
        this.resourceCache.values().forEach(Map::clear);
    }

    public @NotNull MinecraftUniverse serverToUniverse(@NotNull MinecraftServer server) {
        return new MinecraftUniverse(this, server);
    }

    @SideExclusive(Side.CLIENT)
    public @NotNull ClientMinecraftUniverse clientToUniverse() {
        ClientPacketListener connection = Objects.requireNonNull(Minecraft.getInstance().getConnection(), "No active client connection");
        if (this.clientUniverse == null || this.clientUniverse.connection() != connection) {
            if (this.clientUniverse != null) {
                this.clientUniverse.clearWorlds();
            }
            this.clientUniverse = new ClientMinecraftUniverse(this, connection);
        }
        return this.clientUniverse;
    }

    @SideExclusive(Side.CLIENT)
    public void onClientJoin(@NotNull ClientPacketListener connection) {
        if (this.clientUniverse == null || this.clientUniverse.connection() != connection) {
            if (this.clientUniverse != null) {
                this.clientUniverse.clearWorlds();
            }
            this.clientUniverse = new ClientMinecraftUniverse(this, connection);
        }
        this.clientUniverse.syncWorlds(connection.levels());
    }

    @SideExclusive(Side.CLIENT)
    public void onClientDisconnect() {
        if (this.clientUniverse != null) {
            this.clientUniverse.clearWorlds();
            this.clientUniverse = null;
        }
    }

    public abstract @NotNull Side getSide();

    public abstract @NotNull String getLoader();

    public abstract @NotNull String getLoaderVersion();

    public abstract String getMapping(@NotNull Class<?> ownerType, @NotNull String memberName, @NotNull Class<?> returnType, Class<?>... parameterTypes);

    public abstract boolean isModLoaded(String modId);

    public abstract @Nullable MinecraftServer getServer();

    public abstract @NotNull Player createFakePlayer(@NotNull Level level, @NotNull UUID uuid, @NotNull String name);

    public abstract void sendMinecraftPacket(@NotNull PacketReceiver receiver, @NotNull MinecraftPacketPayload payload);

    public final void handleMinecraftPacket(@NotNull MinecraftPacketPayload payload, @NotNull PacketReceiver receiver) {
        this.dispatchPacket(payload.packet(), payload.data(), receiver);
    }

    public @NotNull <T extends Resource<V>, V> T registerResource(@NotNull Resource.Type<T, V> type, @NotNull Location location) {
        return MinecraftResourceType.of(type).register(this, location);
    }

    public @NotNull <T extends Resource<V>, V> T registerResource(@NotNull Resource.Type<T, V> type, @NotNull Location location, byte @NotNull [] data) {
        return MinecraftResourceType.of(type).register(this, location, data);
    }

    public @NotNull BlockUnit stateToUnit(@NotNull BlockState state) {
        return createBlockUnit(null, null, state, null, null);
    }

    public @NotNull BlockUnit stateToUnit(@NotNull BlockBase block, @NotNull BlockState state) {
        return Utils.loadPlatformClass(this, MinecraftBlockUnit.class, this, block, block.role(), null, null, state, null, null);
    }

    public @NotNull FluidUnit stateToUnit(@NotNull FluidState state) {
        return fluidToUnit(null, null, state);
    }

    public @NotNull BlockUnit blockToUnit(@NotNull Level level, @NotNull BlockPos pos) {
        return blockToUnit(level, pos, level.getBlockState(pos), level.getBlockEntity(pos));
    }

    public @NotNull BlockUnit blockToUnit(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state) {
        return blockToUnit(level, pos, state, level.getBlockEntity(pos));
    }

    public @NotNull BlockUnit blockToUnit(@Nullable Level level, @Nullable BlockPos pos, @NotNull BlockState state, @Nullable BlockEntity blockEntity) {
        return blockToUnit(level, pos, state, blockEntity, null);
    }

    public @NotNull BlockUnit blockToUnit(
            @Nullable Level level,
            @Nullable BlockPos pos,
            @NotNull BlockState state,
            @Nullable BlockEntity blockEntity,
            @Nullable Direction direction
    ) {
        return createBlockUnit(level != null ? levelToUnit(level) : null, pos, state, blockEntity, direction);
    }

    public @NotNull BlockUnit createBlockUnit(
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos pos,
            @NotNull BlockState state,
            @Nullable BlockEntity blockEntity,
            @Nullable Direction direction
    ) {
        BlockBase block = MinecraftFeature.BLOCK.convert(this, state.getBlock());
        if (world == null && pos == null && blockEntity == null && direction == null) {
            UnitCacheMixed cache = (UnitCacheMixed) state;
            MinecraftBlockUnit cached = (MinecraftBlockUnit) cache.nexo$getUnit();
            if (cached != null) {
                return cached;
            }
            MinecraftBlockUnit unit = Utils.loadPlatformClass(this, MinecraftBlockUnit.class, this, block, block.role(), null, null, state, null, null);
            cache.nexo$setUnit(unit);
            return unit;
        }
        return Utils.loadPlatformClass(this, MinecraftBlockUnit.class, this, block, block.role(), world, pos, state, blockEntity, direction);
    }

    public @NotNull FluidUnit fluidToUnit(@Nullable MinecraftWorldUnit world, @Nullable BlockPos pos, @NotNull FluidState state) {
        Fluid mcFluid = state.getType() instanceof FlowingFluid flowing ? flowing.getSource() : state.getType();
        FluidBase fluid = MinecraftFeature.FLUID.convert(this, mcFluid);
        if (world == null && pos == null) {
            UnitCacheMixed cache = UnitCacheMixed.class.cast(state);
            MinecraftFluidUnit cached = (MinecraftFluidUnit) cache.nexo$getUnit();
            if (cached != null) {
                return cached;
            }
            MinecraftFluidUnit unit = Utils.loadPlatformClass(this, MinecraftFluidUnit.class, this, fluid, fluid.role(), null, null, state);
            cache.nexo$setUnit((MinecraftUnit<?>) unit);
            return unit;
        }
        return Utils.loadPlatformClass(this, MinecraftFluidUnit.class, this, fluid, fluid.role(), world, pos, state);
    }

    public @NotNull ItemUnit stackToUnit(@NotNull ItemStack stack) {
        UnitCacheMixed cache = UnitCacheMixed.class.cast(stack);
        MinecraftItemUnit cached = (MinecraftItemUnit) cache.nexo$getUnit();
        if (cached != null) {
            return cached;
        }
        ItemBase item = MinecraftFeature.ITEM.convert(this, stack.getItem());
        MinecraftItemUnit unit = Utils.loadPlatformClass(this, MinecraftItemUnit.class, this, item, item.role(), stack);
        cache.nexo$setUnit(unit);
        return unit;
    }

    public @NotNull MinecraftWorldUnit levelToUnit(@NotNull Level level) {
        UnitCacheMixed cache = (UnitCacheMixed) level;
        MinecraftWorldUnit cached = (MinecraftWorldUnit) cache.nexo$getUnit();
        if (cached != null) {
            return cached;
        }
        MinecraftWorldUnit unit = createWorldUnit(level, null, null);
        cache.nexo$setUnit(unit);
        return unit;
    }

    public @NotNull MinecraftWorldUnit generationToUnit(@NotNull WorldGenLevel region, @Nullable BoundingBox bounds) {
        return createWorldUnit(region.getLevel(), region, bounds);
    }

    public @NotNull <E extends Entity> MinecraftEntityUnit<E> entityToUnit(@NotNull E entity) {
        UnitCacheMixed cache = (UnitCacheMixed) entity;
        MinecraftEntityUnit<?> cached = (MinecraftEntityUnit<?>) cache.nexo$getUnit();
        if (cached != null) {
            Class<MinecraftEntityUnit<E>> cachedClass = Nexo.type(MinecraftEntityUnit.class);
            return cachedClass.cast(cached);
        }
        EntityBase feature = MinecraftFeature.ENTITY.convert(this, entity.getType());
        MinecraftEntityUnit<?> unit = Utils.loadPlatformClass(this, MinecraftEntityUnit.class, this, feature, feature.role(), entity);
        cache.nexo$setUnit(unit);
        Class<MinecraftEntityUnit<E>> clazz = Nexo.type(MinecraftEntityUnit.class);
        return clazz.cast(unit);
    }

    public @NotNull ItemCategoryUnit tabToUnit(CreativeModeTab tab) {
        UnitCacheMixed cache = (UnitCacheMixed) tab;
        MinecraftItemCategoryUnit cached = (MinecraftItemCategoryUnit) cache.nexo$getUnit();
        if (cached != null) {
            return cached;
        }
        ItemCategoryBase feature = MinecraftFeature.ITEM_CATEGORY.convert(this, tab);
        MinecraftItemCategoryUnit unit = Utils.loadPlatformClass(this, MinecraftItemCategoryUnit.class, this, feature, feature.role(), tab);
        cache.nexo$setUnit(unit);
        return unit;
    }

    @SideExclusive(Side.CLIENT)
    public <D> @NotNull MinecraftScreenUnit<D> screenToUnit(@NotNull Screen screen, @NotNull ScreenBase<D> feature) {
        UnitCacheMixed cache = (UnitCacheMixed) screen;
        MinecraftScreenUnit<?> cached = (MinecraftScreenUnit<?>) cache.nexo$getUnit();
        if (cached != null) {
            Class<MinecraftScreenUnit<D>> cachedClass = Nexo.type(MinecraftScreenUnit.class);
            return cachedClass.cast(cached);
        }
        MinecraftScreenUnit<D> unit = Utils.loadPlatformClass(this, MinecraftScreenUnit.class, this, feature, feature.role(), screen);
        cache.nexo$setUnit(unit);
        return unit;
    }

    public <S> @NotNull MinecraftCommandUnit<S> commandToUnit(
            @NotNull CommandBase command,
            @Nullable CommandBase.Node node,
            @NotNull S source,
            @NotNull String input
    ) {
        return commandToUnit(command, node, source, input, Map.of());
    }

    public <S> @NotNull MinecraftCommandUnit<S> commandToUnit(
            @NotNull CommandBase command,
            @Nullable CommandBase.Node node,
            @NotNull S source,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        return Utils.loadPlatformClass(this, MinecraftCommandUnit.class, this, command, node, source, input, arguments);
    }

    public void tickWorld(@NotNull Level level) {
        WorldUnit unit = this.levelToUnit(level);
        WorldBase world = unit.feature();
        Ticker<WorldUnit> ticker = world.ticker();
        if (ticker != null) {
            ticker.tick(unit);
        }
    }

    public boolean hasListeners(@NotNull Class<? extends Event<?>> eventType) {
        Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>> priorityMap = listeners.get(eventType);
        if (priorityMap == null) {
            return false;
        }
        for (CopyOnWriteArrayList<Predicate<?>> predicates : priorityMap.values()) {
            if (!predicates.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public <T> @NotNull Key<T> createKey(@NotNull String namespace, @NotNull String path) {
        Location location = Location.of(namespace, path);
        this.pendingKeys.add(location);
        try {
            return Key.create(this, namespace, path);
        } finally {
            this.pendingKeys.remove(location);
        }
    }

    protected final void init() {
        if (this.getSide().isClient()) {
            this.renderingHandler = Utils.loadPlatformClass(this, MinecraftRenderingHandler.class, this);
            this.renderingHandler.init();
        }
        this.registerResource(Resource.Type.FONT, Graphics2D.DEFAULT_FONT);

        this.discoveryHandler.init();
        this.registryHandler.init();
        this.registryHandler.run(() -> {
            try {
                this.builtinHandler.init();
                this.audioHandler.init();
                this.particleHandler.init();
                this.discoveryHandler.initializeMods();
            } finally {
                this.registryHandler.finish();
            }

            Feature.validateAll();
            if (MinecraftTestHandler.isEnabled()) {
                this.testHandler.runOrchestratorIfActive();
                this.testHandler.onLoadingComplete();
            }
        });
    }

    private <D, R extends PacketReceiver> void dispatchPacket(@NotNull PacketBase<D, R> packet, byte @NotNull [] data, @NotNull PacketReceiver receiver) {
        D value = packet.decode(ByteBuffer.wrap(data));
        PacketUnit<D, R> unit = this.unit(packet, value);
        packet.dispatch(unit, receiver);
    }

    private @NotNull MinecraftWorldUnit createWorldUnit(@NotNull Level level, @Nullable WorldGenLevel region, @Nullable BoundingBox bounds) {
        ResourceKey<LevelStem> key = Registries.levelToLevelStem(level.dimension());
        Location location = NexoMinecraft.id(key.location());
        WorldBase world = MinecraftFeature.WORLD.lookup(location);
        if (world == null) {
            throw new IllegalStateException("Couldn't find world from level " + location);
        }
        return Utils.loadPlatformClass(this, MinecraftWorldUnit.class, this, world, world.role(), level, region, bounds);
    }

    public static ResourceLocation rl(Location location) {
        return RL_CACHE.computeIfAbsent(location, k -> ResourceLocation.fromNamespaceAndPath(k.namespace(), k.path()));
    }

    public static Location id(ResourceLocation location) {
        return ID_CACHE.computeIfAbsent(location, k -> Location.of(k.getNamespace(), k.getPath()));
    }

    public static Location id(ResourceKey<?> key) {
        return id(key.location());
    }

    public static Location id(Holder<?> holder) {
        return id(holder.unwrapKey().orElseThrow());
    }

    public static <D> Codec<D> codec(DataBase<D> data) {
        return ExtraCodecs.JSON.flatXmap(
                json -> {
                    try {
                        return DataResult.success(data.deserialize(json));
                    } catch (RuntimeException exception) {
                        LOGGER.error("Failed to deserialize data {}", data.location(), exception);
                        return DataResult.error(() -> "Failed to deserialize data " + data.location() + ": " + exception.getMessage());
                    }
                },
                value -> {
                    try {
                        return DataResult.success(data.serialize(value));
                    } catch (RuntimeException exception) {
                        LOGGER.error("Failed to serialize data {}", data.location(), exception);
                        return DataResult.error(() -> "Failed to serialize data " + data.location() + ": " + exception.getMessage());
                    }
                }
        );
    }

    public static <D> StreamCodec<RegistryFriendlyByteBuf, D> packetCodec(DataBase<D> data) {
        return new StreamCodec<>() {
            @Override
            public void encode(@NotNull RegistryFriendlyByteBuf buf, @NotNull D value) {
                ByteBuffer buffer = data.write(value);
                byte[] bytes = new byte[buffer.remaining()];
                buffer.get(bytes);
                buf.writeVarInt(bytes.length);
                buf.writeBytes(bytes);
            }

            @Override
            public @NotNull D decode(@NotNull RegistryFriendlyByteBuf buf) {
                int length = buf.readVarInt();
                if (length < 0 || length > MAX_DATA_SIZE || length > buf.readableBytes()) {
                    throw new IllegalArgumentException("Invalid data length " + length);
                }
                byte[] bytes = new byte[length];
                buf.readBytes(bytes);
                return data.read(ByteBuffer.wrap(bytes));
            }
        };
    }

    public record Platform(@NotNull String version, @NotNull String loader, @NotNull String loaderVersion) implements Nexo.Platform {

        public Platform {
            Objects.requireNonNull(version, "version");
            Objects.requireNonNull(loader, "loader");
            Objects.requireNonNull(loaderVersion, "loaderVersion");
        }

        @Override
        public @NotNull String id() {
            return "minecraft";
        }

        @Override
        public @NotNull String name() {
            return "Minecraft";
        }

        @Override
        public @NotNull String toString() {
            return name() + " " + version + " (" + loader + " " + loaderVersion + ")";
        }

        public boolean isLoader(@NotNull String loader) {
            return this.loader.equalsIgnoreCase(loader);
        }

    }

}
