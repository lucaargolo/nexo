package dev.lucaargolo.nexo;

import com.mojang.authlib.GameProfile;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.PlayerBlockInteractEvent;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.event.LanguageLookupEvent;
import dev.lucaargolo.nexo.event.LanguageReloadEvent;
import dev.lucaargolo.nexo.feature.packet.MinecraftPacketPayload;
import dev.lucaargolo.nexo.feature.world.MinecraftWorld;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftUniverse;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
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
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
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
        NeoForge.EVENT_BUS.addListener(LanguageReloadEvent.class, event -> this.getLanguageHandler().select(event.locale()));
        this.init();
        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class, event -> this.getCommandHandler().registerServer(event.getDispatcher()));
        NeoForge.EVENT_BUS.addListener(ServerStartedEvent.class, event -> this.getTestHandler().onServerStarted(event.getServer()));
        NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerLoggedInEvent.class, event -> {
            if (event.getEntity() instanceof ServerPlayer player && player.getServer() != null) {
                this.serverToUniverse(player.getServer()).sync(player);
            }
        });
        if (this.getSide().isClient()) {
            NeoForge.EVENT_BUS.addListener(RegisterClientCommandsEvent.class, event -> this.getCommandHandler().registerClient(event.getDispatcher()));
            NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingIn.class, event -> MinecraftWorld.syncClient(this, event.getPlayer().connection.levels()));
            NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingOut.class, event -> MinecraftWorld.clearClient());
            NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> this.getTestHandler().onClientTick());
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

    private void registerPackets(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playBidirectional(MinecraftPacketPayload.TYPE, MinecraftPacketPayload.CODEC, (payload, context) ->
                this.handleMinecraftPacket(payload, this.entityToUnit(context.player()))
        );
    }

    @Override
    public @Nullable Mod getMod(@NotNull String id) {
        return this.discoveryHandler.getMod(id);
    }

    public IEventBus modBus() {
        return modBus;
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
            MinecraftServer server = universe.server();
            if (server != null) {
                for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                    PacketDistributor.sendToPlayer(player, payload);
                }
            } else {
                LOGGER.error("Cannot send packet {} to client universe", payload.packet().location());
            }
        } else {
            LOGGER.error("Cannot send packet {} to unsupported receiver {}", payload.packet().location(), receiver);
        }
    }

}
