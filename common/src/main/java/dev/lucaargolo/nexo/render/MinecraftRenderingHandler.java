package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.Event;
import dev.lucaargolo.nexo.api.event.FeatureRegisteredEvent;
import dev.lucaargolo.nexo.api.event.WorldRenderEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.render.model.ModelRenderer;
import dev.lucaargolo.nexo.api.render.util.DepthMode;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.render.atlas.MinecraftAtlasHandler;
import dev.lucaargolo.nexo.render.font.MinecraftFont;
import dev.lucaargolo.nexo.render.model.NexoUnbakedModel;
import dev.lucaargolo.nexo.render.shader.MinecraftShaderHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;

import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

@SideExclusive(Side.CLIENT)
public abstract class MinecraftRenderingHandler {

    protected final NexoMinecraft nexo;
    protected final MinecraftAtlasHandler atlasHandler;
    protected final MinecraftShaderHandler shaderHandler;
    protected final MinecraftFont fontHandler;

    public MinecraftRenderingHandler(NexoMinecraft nexo) {
        this.nexo = nexo;
        this.atlasHandler = new MinecraftAtlasHandler(nexo);
        this.shaderHandler = new MinecraftShaderHandler();
        this.fontHandler = new MinecraftFont();
    }

    public MinecraftAtlasHandler atlasHandler() {
        return atlasHandler;
    }

    public MinecraftShaderHandler shaderHandler() {
        return shaderHandler;
    }

    public MinecraftFont fontHandler() {
        return fontHandler;
    }

    public void init() {
        nexo.on(FeatureRegisteredEvent.class, Event.Priority.NORMAL, event -> {
            Feature<?, ?> feature = event.value();
            if (MinecraftFeature.isMinecraft(feature)) {
                if (feature instanceof BlockBase block && MinecraftFluid.entry(nexo, feature.location()) != null) {
                    this.registerFluidBlock(block);
                }
                return true;
            }
            switch (feature) {
                case BlockBase block -> {
                    Renderer<Graphics3D, BlockUnit> renderer = block.renderer();
                    ResourceLocation modelId = modelId(feature);
                    if (renderer != null && renderer.resolved()) {
                        this.registerMaterials(nexo, MinecraftAtlasHandler.BLOCK_ATLAS, renderer.materials().values());
                    }
                    if (renderer instanceof StaticRenderer<Graphics3D, BlockUnit> staticRenderer) {
                        this.collectModel(feature, modelId, () -> new NexoUnbakedModel<>(
                                nexo,
                                BlockState.class,
                                MinecraftFeature.BLOCK.convert(block).defaultBlockState(),
                                nexo::stateToUnit,
                                staticRenderer
                        ));
                    } else if (renderer != null) {
                        this.collectModel(feature, modelId, () -> NexoUnbakedModel.builtin(this.nexo, renderer));
                        this.registerBlockRenderer(block);
                    } else if (MinecraftFluid.entry(nexo, feature.location()) != null) {
                        this.registerFluidBlock(block);
                    }
                }
                case ItemBase item -> {
                    Renderer<Graphics3D, ItemUnit> renderer = item.renderer();
                    ResourceLocation modelId = modelId(feature);
                    if (renderer != null && renderer.resolved()) {
                        this.registerMaterials(nexo, MinecraftAtlasHandler.BLOCK_ATLAS, renderer.materials().values());
                    }
                    if (renderer instanceof StaticRenderer<Graphics3D, ItemUnit> staticRenderer) {
                        this.collectModel(feature, modelId, () -> new NexoUnbakedModel<>(
                                nexo,
                                ItemStack.class,
                                MinecraftFeature.ITEM.convert(item).getDefaultInstance(),
                                nexo::stackToUnit,
                                staticRenderer
                        ));
                    } else if (renderer != null) {
                        this.collectModel(feature, modelId, () -> NexoUnbakedModel.builtin(this.nexo, renderer));
                        this.registerItemRenderer(item);
                    } else {
                        this.registerItemRenderer(item);
                    }
                }
                case EntityBase entity -> {
                    Renderer<Graphics3D, EntityUnit> renderer = entity.renderer();
                    if (renderer != null && renderer.resolved()) {
                        this.registerMaterials(nexo, MinecraftAtlasHandler.ENTITY_ATLAS, renderer.materials().values());
                    }
                    this.registerEntityRenderer(entity);
                }
                case ScreenBase<?> screen -> {
                    if (MinecraftScreen.isDynamicScreen(screen)) {
                        this.registerMenuScreen(screen, () -> menuType(screen));
                    }
                    if (screen.resolved()) {
                        this.registerMaterials(nexo, MinecraftAtlasHandler.SCREEN_ATLAS, screen.materials().values());
                    }
                }
                case ParticleBase particle -> {
                    Renderer<Graphics3D, ParticleUnit> renderer = particle.renderer();
                    if (renderer != null && renderer.resolved()) {
                        this.registerMaterials(nexo, MinecraftAtlasHandler.BLOCK_ATLAS, renderer.materials().values());
                    }
                }
                default -> {}
            }
            return true;
        });
    }

    public void registerModel(@NotNull ModelResource resource) {
        ModelRenderer<ModelResource> renderer = new ModelRenderer<>(resource);
        registerMaterials(nexo, MinecraftAtlasHandler.BLOCK_ATLAS, renderer.materials().values());
        registerModel(
                NexoMinecraft.rl(resource.location().withoutExtension()),
                () -> new NexoUnbakedModel<>(nexo, ModelResource.class, resource, Function.identity(), renderer)
        );
    }

    public abstract void registerModel(@NotNull ResourceLocation modelId, @NotNull Supplier<UnbakedModel> model);

    public void renderScreen(
            @NotNull Screen screen,
            @NotNull ScreenBase<?> feature,
            @NotNull GuiGraphics graphics,
            int mouseX,
            int mouseY
    ) {
        DynamicMinecraftGraphics2D g = new DynamicMinecraftGraphics2D(nexo, graphics.pose(), graphics.bufferSource(), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        try {
            nexo.screenToUnit(screen, feature).mouse().set(mouseX, mouseY);
            nexo.screenToUnit(screen, feature).render(g);
        } catch (Throwable t) {
            NexoMinecraft.LOGGER.error("Failed to render Nexo screen {}", feature.location(), t);
            throw t;
        } finally {
            g.finish();
        }
    }

    public void renderWorld(@NotNull Camera camera, float tickDelta) {
        if (!this.nexo.hasListeners(WorldRenderEvent.class)) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return;
        }
        WorldUnit world = this.nexo.levelToUnit(minecraft.level);
        Vec3 cam = camera.getPosition();
        Vector3d cameraPos = new Vector3d(cam.x, cam.y, cam.z);
        PoseStack poses = new PoseStack();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        boolean drawn;
        try (DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(this.nexo, poses, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY)) {
            graphics.depthMode(DepthMode.ENABLED);
            this.nexo.emit(new WorldRenderEvent(world, graphics, cameraPos, tickDelta));
            drawn = graphics.hasDrawn();
        }
        if (drawn) {
            buffers.endBatch();
        }
    }

    protected abstract void collectModel(
            @NotNull Feature<?, ?> feature,
            @NotNull ResourceLocation modelId,
            @NotNull Supplier<UnbakedModel> model
    );

    protected abstract void registerFluidBlock(@NotNull BlockBase block);

    protected abstract void registerBlockRenderer(BlockBase block);

    protected <T extends BlockEntity> void registerBlockRenderer(
            BlockEntityType<T> type,
            BlockBase base,
            BiConsumer<BlockEntityType<T>, BlockEntityRendererProvider<T>> registrar
    ) {
        Renderer<Graphics3D, BlockUnit> renderer = base.renderer();
        if (renderer != null) {
            registrar.accept(type, (context) -> (blockEntity, partialTick, poseStack, bufferSource, packedLight, packedOverlay) -> {
                DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(nexo, poseStack, bufferSource, packedLight, packedOverlay);
                try {
                    renderer.render(nexo.blockToUnit(blockEntity.getLevel(), blockEntity.getBlockPos(), blockEntity.getBlockState(), blockEntity), graphics);
                } finally {
                    graphics.finish();
                }
            });
        }
    }

    protected abstract void registerItemRenderer(ItemBase item);

    protected ItemRenderer createItemRenderer(NexoMinecraft nexo, ItemBase base) {
        Renderer<Graphics3D, ItemUnit> renderer = base.renderer();
        if (renderer == null) {
            return ItemRenderer.EMPTY;
        }
        return (stack, mode, matrices, vertexConsumers, light, overlay) -> {
            DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(nexo, matrices, vertexConsumers, light, overlay);
            try {
                renderer.render(nexo.stackToUnit(stack), graphics);
            } finally {
                graphics.finish();
            }
        };
    }

    protected abstract void registerEntityRenderer(EntityBase entity);

    protected <T extends Entity> void registerEntityRenderer(
            EntityType<T> type,
            EntityBase base,
            BiConsumer<EntityType<T>, EntityRendererProvider<T>> registrar
    ) {
        Renderer<Graphics3D, EntityUnit> renderer = base.renderer();
        if (renderer == null) {
            registrar.accept(type, NoopRenderer::new);
        } else {
            registrar.accept(type, pContext -> new EntityRenderer<>(pContext) {
                @Override
                public void render(
                        @NotNull T pEntity,
                        float pEntityYaw,
                        float pPartialTick,
                        @NotNull PoseStack pPoseStack,
                        @NotNull MultiBufferSource pBufferSource,
                        int pPackedLight
                ) {
                    super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBufferSource, pPackedLight);
                    DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(nexo, pPoseStack, pBufferSource, pPackedLight, OverlayTexture.NO_OVERLAY);
                    try {
                        renderer.render(nexo.entityToUnit(pEntity), graphics);
                    } finally {
                        graphics.finish();
                    }
                }

                @Override
                public @NotNull ResourceLocation getTextureLocation(@NotNull T pEntity) {
                    return NexoMinecraft.rl(MinecraftAtlasHandler.ENTITY_ATLAS);
                }
            });
        }
    }

    protected abstract <D, T extends MenuType<MinecraftScreen.ExtendedMenu<D>> & MinecraftScreen.ExtendedMenuType<D>> void registerMenuScreen(
            @NotNull ScreenBase<D> screen,
            @NotNull Supplier<T> type
    );

    private void registerMaterials(Nexo nexo, Location atlas, Collection<Material<?>> materials) {
        for (Material<?> material : materials) {
            this.atlasHandler.register(atlas, material);
        }
    }

    private static <D, T extends MenuType<MinecraftScreen.ExtendedMenu<D>> & MinecraftScreen.ExtendedMenuType<D>> @NotNull T menuType(
            @NotNull ScreenBase<?> screen
    ) {
        MenuType<?> menuType = MinecraftScreen.menuHolder(screen).value();
        if (!(menuType instanceof MinecraftScreen.ExtendedMenuType<?>)) {
            throw new IllegalStateException("Menu holder for dynamic screen " + screen.location() + " contains " + menuType.getClass().getName() + " without the ExtendedMenuType contract");
        }
        Class<T> type = Nexo.<T>type(MenuType.class);
        return type.cast(menuType);
    }

    private static ResourceLocation modelId(Feature<?, ?> feature) {
        String prefix = switch (feature) {
            case BlockBase ignored -> "block/";
            case ItemBase ignored -> "item/";
            default -> "";
        };
        return NexoMinecraft.rl(feature.location()).withPrefix(prefix);
    }

    @FunctionalInterface
    protected interface ItemRenderer {
        ItemRenderer EMPTY = (stack, mode, matrices, vertexConsumers, light, overlay) -> {

        };

        void render(
                ItemStack stack,
                ItemDisplayContext mode,
                PoseStack matrices,
                MultiBufferSource vertexConsumers,
                int light,
                int overlay
        );
    }

}
