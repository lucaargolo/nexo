package dev.lucaargolo.nexo;

import com.mojang.authlib.GameProfile;
import dev.lucaargolo.nexo.api.event.PlayerBlockInteractEvent;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.audio.ClientMinecraftAudioHandler;
import dev.lucaargolo.nexo.builtin.network.ChunkWorldGenSyncPayload;
import dev.lucaargolo.nexo.event.ChunkSentCallback;
import dev.lucaargolo.nexo.event.FontCallback;
import dev.lucaargolo.nexo.event.LanguageLookupCallback;
import dev.lucaargolo.nexo.event.LanguageReloadCallback;
import dev.lucaargolo.nexo.event.LootGeneratedCallback;
import dev.lucaargolo.nexo.event.ParticleEngineCallback;
import dev.lucaargolo.nexo.event.RecipeInjectCallback;
import dev.lucaargolo.nexo.event.SoundEngineCallback;
import dev.lucaargolo.nexo.event.TagBuildCallback;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.packet.MinecraftPacketPayload;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.particle.ClientMinecraftParticleHandler;
import dev.lucaargolo.nexo.render.font.MinecraftFont;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftUniverse;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.MappingResolver;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class FabricNexoMinecraft extends NexoMinecraft implements ModInitializer {

    private @Nullable MinecraftServer currentServer;

    @Override
    public void onInitialize() {
        LanguageLookupCallback.EVENT.register(this.getLanguageHandler()::translateNexo);
        LanguageReloadCallback.EVENT.register(locale -> {
            this.clearResourceCache();
            this.getLanguageHandler().select(locale);
        });
        TagBuildCallback.BEFORE.register(this.getTagHandler()::beforeTagLoaderBuild);
        TagBuildCallback.AFTER.register(this.getTagHandler()::afterTagLoaderBuild);
        RecipeInjectCallback.EVENT.register((byType, byName) -> MinecraftRecipe.inject(this, byType, byName));
        LootGeneratedCallback.EVENT.register((table, context, items) -> MinecraftLoot.onVanillaLootGenerated(this, table, context, items));
        this.init();
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> this.getCommandHandler().registerServer(dispatcher));
        PayloadTypeRegistry.playC2S().register(MinecraftPacketPayload.TYPE, MinecraftPacketPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(MinecraftPacketPayload.TYPE, MinecraftPacketPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(MinecraftPacketPayload.TYPE, (payload, context) -> this.handleMinecraftPacket(payload, this.entityToUnit(context.player())));
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> this.serverToUniverse(server).sync(handler.player));
        ChunkSentCallback.EVENT.register((player, chunk) -> ChunkWorldGenSyncPayload.send(this, player, chunk));
        ServerLifecycleEvents.SERVER_STARTING.register(server -> currentServer = server);
        ServerLifecycleEvents.SERVER_STARTED.register(server -> this.getTestHandler().onServerStarted(server));
        ServerLifecycleEvents.START_DATA_PACK_RELOAD.register((server, resourceManager) -> this.clearResourceCache());
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            currentServer = null;
            this.clearResourceCache();
        });
        ServerTickEvents.END_WORLD_TICK.register(this::tickWorld);
        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            if (hand != InteractionHand.MAIN_HAND) {
                return InteractionResult.PASS;
            }
            BlockUnit block = this.blockToUnit(level, hitResult.getBlockPos(), level.getBlockState(hitResult.getBlockPos()));
            return this.emit(new PlayerBlockInteractEvent(block, this.entityToUnit(player))) == null ? InteractionResult.SUCCESS : InteractionResult.PASS;
        });
        if (this.getSide() == Side.CLIENT) {
            this.initClient();
        }
    }

    @Override
    public @Nullable Mod getMod(@NotNull String id) {
        return this.discoveryHandler.getMod(id);
    }

    @Override
    public @NotNull Side getSide() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT ? Side.CLIENT : Side.SERVER;
    }

    @Override
    public @NotNull String getLoader() {
        return "Fabric";
    }

    @Override
    public @NotNull String getLoaderVersion() {
        return FabricLoader.getInstance().getModContainer("fabricloader")
                .map(container -> container.getMetadata().getVersion().getFriendlyString())
                .orElse("unknown");
    }

    @Override
    public String getMapping(@NotNull Class<?> ownerType, @NotNull String memberName, @NotNull Class<?> returnType, Class<?>... parameterTypes) {
        MappingResolver resolver = FabricLoader.getInstance().getMappingResolver();
        String namedOwner = resolver.unmapClassName("named", ownerType.getName());
        StringBuilder descriptorBuilder = new StringBuilder("(");
        for (Class<?> parameterType : parameterTypes) {
            String parameterDescriptor = this.getDescriptor(resolver, parameterType);
            descriptorBuilder.append(parameterDescriptor);
        }
        String returnDescriptor = this.getDescriptor(resolver, returnType);
        String fullDescriptor = descriptorBuilder.append(')').append(returnDescriptor).toString();
        return resolver.mapMethodName("named", namedOwner, memberName, fullDescriptor);
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public @Nullable MinecraftServer getServer() {
        return this.currentServer;
    }

    @Override
    public @NotNull Player createFakePlayer(@NotNull Level level, @NotNull UUID uuid, @NotNull String name) {
        return FakePlayer.get((ServerLevel) level, new GameProfile(uuid, name));
    }

    @Override
    public void sendMinecraftPacket(@NotNull PacketReceiver receiver, @NotNull MinecraftPacketPayload payload) {
        if (receiver == PacketReceiver.server()) {
            ClientPlayNetworking.send(payload);
        } else if (receiver instanceof MinecraftEntityUnit<?> unit) {
            if (unit.get() instanceof ServerPlayer player) {
                ServerPlayNetworking.send(player, payload);
            } else {
                LOGGER.error("Cannot send packet {} to non-player entity {}", payload.packet().location(), unit.feature().location());
            }
        } else if (receiver instanceof MinecraftWorldUnit world) {
            if (world.get() instanceof ServerLevel serverLevel) {
                for (ServerPlayer player : serverLevel.players()) {
                    ServerPlayNetworking.send(player, payload);
                }
            } else {
                LOGGER.error("Cannot send packet {} to client world {}", payload.packet().location(), world.feature().location());
            }
        } else if (receiver instanceof MinecraftUniverse universe) {
            for (ServerPlayer player : universe.server().getPlayerList().getPlayers()) {
                ServerPlayNetworking.send(player, payload);
            }
        } else {
            LOGGER.error("Cannot send packet {} to unsupported receiver {}", payload.packet().location(), receiver);
        }
    }

    @SideExclusive(Side.CLIENT)
    private void initClient() {
        FontCallback.RELOAD.register(fontManager -> this.getRenderingHandler().fontHandler().reloadRegisteredFonts(fontManager));
        FontCallback.GLYPH_TYPES.register((fontId, renderTypes) -> this.getRenderingHandler().fontHandler().useLinearFiltering(fontId) ? MinecraftFont.linearFilteringRenderTypes(renderTypes) : renderTypes);
        if (this.getAudioHandler() instanceof ClientMinecraftAudioHandler clientAudioHandler) {
            SoundEngineCallback.COMPLETE_BUFFER.register(clientAudioHandler::resolveCompleteBuffer);
            SoundEngineCallback.STREAM.register(clientAudioHandler::resolveAudioStream);
            SoundEngineCallback.INJECT.register(clientAudioHandler::injectSounds);
        }
        if (this.getParticleHandler() instanceof ClientMinecraftParticleHandler clientParticleHandler) {
            ParticleEngineCallback.CREATE.register(clientParticleHandler::spawnFromMinecraft);
            ParticleEngineCallback.TICK.register(clientParticleHandler::tick);
            ParticleEngineCallback.CLEAR.register(clientParticleHandler::clear);
            ParticleEngineCallback.RENDER.register((camera, partialTick) -> {
                clientParticleHandler.render(camera, partialTick);
                this.getRenderingHandler().renderWorld(camera, partialTick);
            });
        }
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> this.getCommandHandler().registerClient(dispatcher));
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> this.onClientJoin(handler));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> this.onClientDisconnect());
        ClientPlayNetworking.registerGlobalReceiver(MinecraftPacketPayload.TYPE, (payload, context) -> this.handleMinecraftPacket(payload, this.entityToUnit(context.player())));
        ClientTickEvents.END_WORLD_TICK.register(this::tickWorld);
        ClientTickEvents.END_CLIENT_TICK.register(client -> this.getTestHandler().onClientTick());
    }

    private String getDescriptor(MappingResolver resolver, Class<?> type) {
        if (type.isArray()) {
            return '[' + getDescriptor(resolver, type.getComponentType());
        }
        if (!type.isPrimitive()) {
            return 'L' + resolver.unmapClassName("named", type.getName()).replace('.', '/') + ';';
        }
        if (type == void.class) {
            return "V";
        }
        if (type == boolean.class) {
            return "Z";
        }
        if (type == byte.class) {
            return "B";
        }
        if (type == char.class) {
            return "C";
        }
        if (type == short.class) {
            return "S";
        }
        if (type == int.class) {
            return "I";
        }
        if (type == long.class) {
            return "J";
        }
        if (type == float.class) {
            return "F";
        }
        if (type == double.class) {
            return "D";
        }
        throw new IllegalArgumentException("Unsupported method type: " + type.getName());
    }

}
