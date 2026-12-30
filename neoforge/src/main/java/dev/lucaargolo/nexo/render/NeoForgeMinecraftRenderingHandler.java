package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.lucaargolo.nexo.NeoForgeMinecraftRegistryHandler;
import dev.lucaargolo.nexo.NeoForgeNexoMinecraft;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.event.AtlasStitchedEvent;
import dev.lucaargolo.nexo.event.InjectOnAtlasStitchEvent;
import dev.lucaargolo.nexo.event.ModelLoadingQueryEvent;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.block.MinecraftBlock;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.particle.ClientMinecraftParticleHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.GameShuttingDownEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;

@SideExclusive(Side.CLIENT)
public class NeoForgeMinecraftRenderingHandler extends MinecraftRenderingHandler {

    private static final @NotNull Color DEFAULT_WATER_TINT = Color.ofRgb(0x3F76E4);

    private final Map<ResourceLocation, Supplier<UnbakedModel>> customModels = new ConcurrentHashMap<>();
    private final Map<ResourceLocation, Supplier<UnbakedModel>> blockModels = new ConcurrentHashMap<>();
    private final List<ResourceLocation> itemModels = new ArrayList<>();
    private final List<ItemBase> itemsToRegister = new ArrayList<>();
    private final List<BlockBase> blocksToRegister = new ArrayList<>();
    private final List<EntityBase> entitiesToRegister = new ArrayList<>();
    private final List<Consumer<RegisterMenuScreensEvent>> menuScreensToRegister = new ArrayList<>();
    private final List<Consumer<RegisterClientExtensionsEvent>> fluidTypesToRegister = new ArrayList<>();

    public NeoForgeMinecraftRenderingHandler(NeoForgeNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public void init() {
        if (!this.nexo.getSide().isClient()) {
            return;
        }
        super.init();
        NeoForgeNexoMinecraft nexo = (NeoForgeNexoMinecraft) this.nexo;
        NeoForge.EVENT_BUS.addListener(RenderLevelStageEvent.class, event -> {
            if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_SKY) {
                shaderHandler.beginFrame();
            } else if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_PARTICLES) {
                float partialTick = event.getPartialTick().getGameTimeDeltaPartialTick(false);
                if (this.nexo.getParticleHandler() instanceof ClientMinecraftParticleHandler particleHandler) {
                    particleHandler.render(event.getCamera(), partialTick);
                }
                this.renderWorld(event.getCamera(), partialTick);
            } else if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_LEVEL) {
                shaderHandler.endFrame();
            }
        });
        NeoForge.EVENT_BUS.addListener(GameShuttingDownEvent.class, event -> shaderHandler.close());
        nexo.modBus().addListener(ModelEvent.RegisterAdditional.class, event -> {
            for (ResourceLocation modelId : itemModels) {
                event.register(new ModelResourceLocation(modelId, ModelResourceLocation.STANDALONE_VARIANT));
            }
        });
        nexo.modBus().addListener(RegisterClientExtensionsEvent.class, event -> {
            for (ItemBase base : itemsToRegister) {
                Item item = MinecraftFeature.ITEM.convert(base);
                IClientItemExtensions extensions = createItemExtensions(this.nexo, base);
                event.registerItem(extensions, item);
            }
            for (Consumer<RegisterClientExtensionsEvent> registration : fluidTypesToRegister) {
                registration.accept(event);
            }
        });
        nexo.modBus().addListener(EntityRenderersEvent.RegisterRenderers.class, event -> {
            for (BlockBase base : blocksToRegister) {
                BlockEntityType<?> type = MinecraftBlock.blockEntityType(base);
                this.registerBlockRenderer(type, base, event::registerBlockEntityRenderer);
            }
            for (EntityBase base : entitiesToRegister) {
                EntityType<? extends Entity> type = MinecraftFeature.ENTITY.convert(base);
                this.registerEntityRenderer(type, base, event::registerEntityRenderer);
            }
        });
        nexo.modBus().addListener(RegisterMenuScreensEvent.class, event -> {
            for (Consumer<RegisterMenuScreensEvent> registration : menuScreensToRegister) {
                registration.accept(event);
            }
        });
        nexo.modBus().addListener(ModelLoadingQueryEvent.class, event -> {
            UnbakedModel model;
            Supplier<UnbakedModel> supplier = customModels.get(event.id());
            if (supplier != null) {
                model = supplier.get();
                if (model != null) {
                    event.setResult(model);
                    return;
                }
            }
            supplier = blockModels.get(event.id());
            if (supplier != null) {
                model = supplier.get();
                if (model != null) {
                    event.setResult(model);
                }
            }
        });
        nexo.modBus().addListener(InjectOnAtlasStitchEvent.class, event -> event.injected().addAll(this.atlasHandler.getSpriteContents(event.atlas())));
        nexo.modBus().addListener(AtlasStitchedEvent.class, event -> this.atlasHandler.onAtlasStitched(event.atlas(), event.preparations()));
        nexo.modBus().addListener(RegisterClientReloadListenersEvent.class, event -> event.registerReloadListener(atlasHandler));
    }

    @Override
    public void registerModel(@NotNull ResourceLocation modelId, @NotNull Supplier<UnbakedModel> model) {
        customModels.put(modelId, model);
    }

    @Override
    public void registerBlockRenderer(BlockBase block) {
        blocksToRegister.add(block);
    }

    @Override
    protected void collectModel(@NotNull Feature<?, ?> feature, @NotNull ResourceLocation modelId, @NotNull Supplier<UnbakedModel> model) {
        registerModel(modelId, model);
        if (feature instanceof BlockBase) {
            ResourceLocation blockKey = NexoMinecraft.rl(feature.location());
            blockModels.put(blockKey, model);
        } else if (feature instanceof ItemBase) {
            itemModels.add(modelId);
        }
    }

    @Override
    protected void registerFluidBlock(@NotNull BlockBase block) {
        if (!this.nexo.getSide().isClient()) {
            return;
        }
        MinecraftFluid.Entry entry = MinecraftFluid.entry(this.nexo, block.location());
        if (entry == null) {
            return;
        }
        FluidBase fluid = this.nexo.getFeature(Feature.Type.FLUID, block.location()).orElse(null);
        NeoForgeMinecraftRegistryHandler registryHandler = (NeoForgeMinecraftRegistryHandler) this.nexo.getRegistryHandler();
        this.fluidTypesToRegister.add(event -> event.registerFluidType(createFluidExtensions(fluid), registryHandler.getFluidType(entry)));
        this.blockModels.put(NexoMinecraft.rl(block.location()), () -> BlockModel.fromString("{\"textures\":{\"particle\":\"minecraft:block/water_still\"}}"));
        ItemBlockRenderTypes.setRenderLayer(entry.source(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(entry.flowing(), RenderType.translucent());
    }

    @Override
    protected void registerItemRenderer(ItemBase item) {
        itemsToRegister.add(item);
    }

    @Override
    protected void registerEntityRenderer(EntityBase entity) {
        entitiesToRegister.add(entity);
    }

    @Override
    protected <D, T extends MenuType<MinecraftScreen.ExtendedMenu<D>> & MinecraftScreen.ExtendedMenuType<D>> void registerMenuScreen(
            @NotNull ScreenBase<D> screen,
            @NotNull Supplier<T> supplier
    ) {
        menuScreensToRegister.add(event -> {
            T menuType = supplier.get();
            MinecraftScreen.ScreenCrafter<D> crafter = MinecraftScreen.crafter(screen);
            event.<MinecraftScreen.ExtendedMenu<D>, AbstractContainerScreen<MinecraftScreen.ExtendedMenu<D>>>register(menuType, (menu, inventory, title) -> {
                Class<AbstractContainerScreen<MinecraftScreen.ExtendedMenu<D>>> screenType = Nexo.type(AbstractContainerScreen.class);
                return screenType.cast(crafter.craft(new MinecraftScreen.ScreenParameters<>(menu, inventory, title, menu.data(), menu.owner())));
            });
        });
    }

    private IClientItemExtensions createItemExtensions(NexoMinecraft nexo, ItemBase base) {
        ItemRenderer renderer = createItemRenderer(nexo, base);
        Minecraft minecraft = Minecraft.getInstance();
        BlockEntityRenderDispatcher dispatcher = minecraft.getBlockEntityRenderDispatcher();
        EntityModelSet models = minecraft.getEntityModels();
        BlockEntityWithoutLevelRenderer customRenderer = new BlockEntityWithoutLevelRenderer(dispatcher, models) {
            @Override
            public void renderByItem(
                    @NotNull ItemStack pStack,
                    @NotNull ItemDisplayContext pDisplayContext,
                    @NotNull PoseStack pPoseStack,
                    @NotNull MultiBufferSource pBuffer,
                    int pPackedLight,
                    int pPackedOverlay
            ) {
                renderer.render(pStack, pDisplayContext, pPoseStack, pBuffer, pPackedLight, pPackedOverlay);
            }
        };
        return new IClientItemExtensions() {
            @Override
            public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return customRenderer;
            }
        };
    }

    private @NotNull IClientFluidTypeExtensions createFluidExtensions(@Nullable FluidBase fluid) {
        return new IClientFluidTypeExtensions() {
            @Override
            public @NotNull ResourceLocation getStillTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_still");
            }

            @Override
            public @NotNull ResourceLocation getFlowingTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_flow");
            }

            @Override
            public @NotNull ResourceLocation getOverlayTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_overlay");
            }

            @Override
            public int getTintColor() {
                FluidUnit unit = fluid != null ? NeoForgeMinecraftRenderingHandler.this.nexo.unit(fluid.identity()) : null;
                return (fluid != null && unit != null ? fluid.color(unit) : DEFAULT_WATER_TINT).argb();
            }

            @Override
            public int getTintColor(@NotNull FluidState state, @NotNull BlockAndTintGetter getter, @NotNull BlockPos pos) {
                if (fluid != null) {
                    FluidUnit unit = NeoForgeMinecraftRenderingHandler.this.nexo.unit(fluid.identity());
                    if (unit != null) {
                        return fluid.color(unit).argb();
                    }
                }
                return BiomeColors.getAverageWaterColor(getter, pos);
            }
        };
    }

}
