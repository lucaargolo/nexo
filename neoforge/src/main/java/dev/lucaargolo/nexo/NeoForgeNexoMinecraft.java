package dev.lucaargolo.nexo;

import com.mojang.authlib.GameProfile;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.PlayerBlockInteractEvent;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.audio.ClientMinecraftAudioHandler;
import dev.lucaargolo.nexo.builtin.network.ChunkWorldGenSyncPayload;
import dev.lucaargolo.nexo.event.FontEvent;
import dev.lucaargolo.nexo.event.LanguageLookupEvent;
import dev.lucaargolo.nexo.event.LanguageReloadEvent;
import dev.lucaargolo.nexo.event.LootGeneratedEvent;
import dev.lucaargolo.nexo.event.ParticleEngineEvent;
import dev.lucaargolo.nexo.event.RecipeInjectEvent;
import dev.lucaargolo.nexo.event.SoundEngineEvent;
import dev.lucaargolo.nexo.event.TagBuildEvent;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.packet.MinecraftPacketPayload;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.particle.ClientMinecraftParticleHandler;
import dev.lucaargolo.nexo.render.font.MinecraftFont;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftUniverse;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.ChunkWatchEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@Mod(Nexo.MOD_ID)
public class NeoForgeNexoMinecraft extends NexoMinecraft {

    private final IEventBus modBus;

    public NeoForgeNexoMinecraft(IEventBus modBus) {
        this.modBus = modBus;
        this.modBus.addListener(this::registerPackets);
        NeoForge.EVENT_BUS.addListener(LanguageLookupEvent.class, event -> event.translation(this.getLanguageHandler().translateNexo(event.key())));
        NeoForge.EVENT_BUS.addListener(LanguageReloadEvent.class, event -> {
            this.clearResourceCache();
            this.getLanguageHandler().select(event.locale());
        });
        NeoForge.EVENT_BUS.addListener(TagBuildEvent.Before.class, event -> event.pendingRemovals(this.getTagHandler().beforeTagLoaderBuild(event.directory(), event.builders())));
        NeoForge.EVENT_BUS.addListener(TagBuildEvent.After.class, event -> event.built(this.getTagHandler().afterTagLoaderBuild(event.directory(), event.built(), event.pendingRemovals())));
        NeoForge.EVENT_BUS.addListener(RecipeInjectEvent.class, event -> event.apply(MinecraftRecipe.inject(this, event.byType(), event.byName())));
        NeoForge.EVENT_BUS.addListener(LootGeneratedEvent.class, event -> MinecraftLoot.onVanillaLootGenerated(this, event.table(), event.context(), event.items()));
        this.init();
        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class, event -> this.getCommandHandler().registerServer(event.getDispatcher()));
        NeoForge.EVENT_BUS.addListener(ServerStartedEvent.class, event -> this.getTestHandler().onServerStarted(event.getServer()));
        NeoForge.EVENT_BUS.addListener(AddReloadListenerEvent.class, event -> event.addListener((ResourceManagerReloadListener) manager -> this.clearResourceCache()));
        NeoForge.EVENT_BUS.addListener(ServerStoppedEvent.class, event -> this.clearResourceCache());
        NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerLoggedInEvent.class, event -> {
            if (event.getEntity() instanceof ServerPlayer player && player.getServer() != null) {
                this.serverToUniverse(player.getServer()).sync(player);
            }
        });
        NeoForge.EVENT_BUS.addListener(ChunkWatchEvent.Sent.class, event -> ChunkWorldGenSyncPayload.send(this, event.getPlayer(), event.getChunk()));
        if (this.getSide().isClient()) {
            this.initClient();
        }
        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.RightClickBlock event) -> {
            if (event.getHand() != InteractionHand.MAIN_HAND) {
                return;
            }
            Level level = event.getLevel();
            BlockUnit block = this.blockToUnit(level, event.getPos(), level.getBlockState(event.getPos()));
            if (this.emit(new PlayerBlockInteractEvent(block, this.entityToUnit(event.getEntity()))) == null) {
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS);
            }
        });
        NeoForge.EVENT_BUS.addListener(LevelTickEvent.Post.class, event -> this.tickWorld(event.getLevel()));
    }

    public IEventBus modBus() {
        return modBus;
    }

    @Override
    public @Nullable Mod getMod(@NotNull String id) {
        return this.discoveryHandler.getMod(id);
    }

    @Override
    public @NotNull Side getSide() {
        return FMLEnvironment.dist.isClient() ? Side.CLIENT : Side.SERVER;
    }

    @Override
    public @NotNull String getLoader() {
        return "NeoForge";
    }

    @Override
    public @NotNull String getLoaderVersion() {
        return ModList.get().getModContainerById("neoforge")
                .map(container -> container.getModInfo().getVersion().toString())
                .orElse("unknown");
    }

    @Override
    public String getMapping(@NotNull Class<?> ownerType, @NotNull String memberName, @NotNull Class<?> returnType, Class<?>... parameterTypes) {
        return memberName;
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public @Nullable MinecraftServer getServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }

    @Override
    public @NotNull Player createFakePlayer(@NotNull Level level, @NotNull UUID uuid, @NotNull String name) {
        return FakePlayerFactory.get((ServerLevel) level, new GameProfile(uuid, name));
    }

    @Override
    public void sendMinecraftPacket(@NotNull PacketReceiver receiver, @NotNull MinecraftPacketPayload payload) {
        if (receiver == PacketReceiver.server()) {
            PacketDistributor.sendToServer(payload);
        } else if (receiver instanceof MinecraftEntityUnit<?> unit) {
            if (unit.get() instanceof ServerPlayer player) {
                PacketDistributor.sendToPlayer(player, payload);
            } else {
                LOGGER.error("Cannot send packet {} to non-player entity {}", payload.packet().location(), unit.feature().location());
            }
        } else if (receiver instanceof MinecraftWorldUnit world) {
            if (world.get() instanceof ServerLevel serverLevel) {
                for (ServerPlayer player : serverLevel.players()) {
                    PacketDistributor.sendToPlayer(player, payload);
                }
            } else {
                LOGGER.error("Cannot send packet {} to client world {}", payload.packet().location(), world.feature().location());
            }
        } else if (receiver instanceof MinecraftUniverse universe) {
            for (ServerPlayer player : universe.server().getPlayerList().getPlayers()) {
                PacketDistributor.sendToPlayer(player, payload);
            }
        } else {
            LOGGER.error("Cannot send packet {} to unsupported receiver {}", payload.packet().location(), receiver);
        }
    }

    @SideExclusive(Side.CLIENT)
    private void initClient() {
        NeoForge.EVENT_BUS.addListener(FontEvent.Reload.class, event -> this.getRenderingHandler().fontHandler().reloadRegisteredFonts(event.fontManager()));
        NeoForge.EVENT_BUS.addListener(FontEvent.GlyphTypes.class, event -> {
            if (this.getRenderingHandler().fontHandler().useLinearFiltering(event.fontId())) {
                event.renderTypes(MinecraftFont.linearFilteringRenderTypes(event.renderTypes()));
            }
        });
        if (this.getAudioHandler() instanceof ClientMinecraftAudioHandler clientAudioHandler) {
            NeoForge.EVENT_BUS.addListener(SoundEngineEvent.CompleteBuffer.class, event -> event.resolved(clientAudioHandler.resolveCompleteBuffer(event.soundId())));
            NeoForge.EVENT_BUS.addListener(SoundEngineEvent.Stream.class, event -> event.resolved(clientAudioHandler.resolveAudioStream(event.location(), event.loop())));
            NeoForge.EVENT_BUS.addListener(SoundEngineEvent.Inject.class, event -> clientAudioHandler.injectSounds(event.registry(), event.soundEngine()));
        }
        if (this.getParticleHandler() instanceof ClientMinecraftParticleHandler clientParticleHandler) {
            NeoForge.EVENT_BUS.addListener(ParticleEngineEvent.Create.class, event -> clientParticleHandler.spawnFromMinecraft(event.particle(), event.x(), event.y(), event.z(), event.xSpeed(), event.ySpeed(), event.zSpeed()));
            NeoForge.EVENT_BUS.addListener(ParticleEngineEvent.Tick.class, event -> clientParticleHandler.tick());
            NeoForge.EVENT_BUS.addListener(ParticleEngineEvent.Clear.class, event -> clientParticleHandler.clear());
        }
        NeoForge.EVENT_BUS.addListener(RegisterClientCommandsEvent.class, event -> this.getCommandHandler().registerClient(event.getDispatcher()));
        NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingIn.class, event -> this.onClientJoin(event.getPlayer().connection));
        NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingOut.class, event -> this.onClientDisconnect());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> this.getTestHandler().onClientTick());
    }

    private void registerPackets(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playBidirectional(MinecraftPacketPayload.TYPE, MinecraftPacketPayload.CODEC, (payload, context) ->
                this.handleMinecraftPacket(payload, this.entityToUnit(context.player()))
        );
    }

}
