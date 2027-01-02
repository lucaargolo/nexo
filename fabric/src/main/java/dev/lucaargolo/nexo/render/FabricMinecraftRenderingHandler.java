package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.FabricNexoMinecraft;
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
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.event.AtlasStitchedCallback;
import dev.lucaargolo.nexo.event.InjectOnAtlasStitchCallback;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.block.MinecraftBlock;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

@SideExclusive(Side.CLIENT)
public class FabricMinecraftRenderingHandler extends MinecraftRenderingHandler {

    private final Map<Block, ResourceLocation> blockToModel = new HashMap<>();
    private final Map<ResourceLocation, UnbakedModel> unbakedModels = new HashMap<>();
    private final Set<ResourceLocation> itemModelIds = new HashSet<>();

    public FabricMinecraftRenderingHandler(FabricNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public void init() {
        if (this.nexo.getSide() != Side.CLIENT) {
            return;
        }

        super.init();
        WorldRenderEvents.START.register(context -> shaderHandler.beginFrame());
        WorldRenderEvents.LAST.register(context -> shaderHandler.endFrame());
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> shaderHandler.close());
        InjectOnAtlasStitchCallback.EVENT.register(atlasHandler::getSpriteContents);
        AtlasStitchedCallback.EVENT.register(atlasHandler::onAtlasStitched);
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new FabricMinecraftAtlasReloadListener(atlasHandler));

        ModelLoadingPlugin.register(pluginContext -> {
            pluginContext.addModels(itemModelIds);

            for (var entry : blockToModel.entrySet()) {
                Block block = entry.getKey();
                ResourceLocation modelId = entry.getValue();

                pluginContext.registerBlockStateResolver(block, context ->
                        block.getStateDefinition().getPossibleStates().forEach(state -> context.setModel(state, context.getOrLoadModel(modelId)))
                );
            }

            pluginContext.resolveModel().register(context -> unbakedModels.get(context.id()));
        });
    }

    @Override
    public void registerModel(@NotNull ResourceLocation modelId, @NotNull Supplier<UnbakedModel> model) {
        unbakedModels.put(modelId, model.get());
    }

    @Override
    public void registerBlockRenderer(BlockBase block) {
        if (this.nexo.getSide() != Side.CLIENT) {
            return;
        }
        BlockEntityType<?> type = MinecraftBlock.blockEntityType(block);
        this.registerBlockRenderer(type, block, BlockEntityRenderers::register);
    }

    @Override
    protected void collectModel(@NotNull Feature<?, ?> feature, @NotNull ResourceLocation modelId, @NotNull Supplier<UnbakedModel> model) {
        registerModel(modelId, model);
        if (feature instanceof BlockBase block) {
            blockToModel.put(MinecraftFeature.BLOCK.convert(block), modelId);
        } else if (feature instanceof ItemBase) {
            itemModelIds.add(modelId);
        }
    }

    @Override
    protected void registerFluidBlock(@NotNull BlockBase block) {
        if (this.nexo.getSide() != Side.CLIENT) {
            return;
        }
        MinecraftFluid.Entry entry = MinecraftFluid.entry(this.nexo, block.location());
        if (entry == null) {
            return;
        }
        FluidBase fluid = this.nexo.features().get(Feature.Type.FLUID, block.location()).orElse(null);
        FluidUnit initialUnit = fluid != null ? this.nexo.units().create(fluid.identity()) : null;
        Color defaultColor = fluid != null && initialUnit != null ? fluid.color(initialUnit) : Color.ofRgb(0x3F76E4);
        this.collectModel(block, NexoMinecraft.rl(block.location()), () -> BlockModel.fromString("{\"textures\":{\"particle\":\"minecraft:block/water_still\"}}"));
        BlockRenderLayerMap.INSTANCE.putFluids(RenderType.translucent(), entry.source(), entry.flowing());
        FluidRenderHandlerRegistry.INSTANCE.register(entry.source(), entry.flowing(), new SimpleFluidRenderHandler(
                SimpleFluidRenderHandler.WATER_STILL,
                SimpleFluidRenderHandler.WATER_FLOWING,
                SimpleFluidRenderHandler.WATER_OVERLAY,
                defaultColor.rgb()
        ) {
            @Override
            public int getFluidColor(@Nullable BlockAndTintGetter view, @Nullable BlockPos pos, @NotNull FluidState state) {
                if (fluid != null) {
                    FluidUnit unit = FabricMinecraftRenderingHandler.this.nexo.units().create(fluid.identity());
                    if (unit != null) {
                        return fluid.color(unit).rgb();
                    }
                }
                return view != null && pos != null ? BiomeColors.getAverageWaterColor(view, pos) : defaultColor.rgb();
            }
        });
    }

    @Override
    protected void registerItemRenderer(ItemBase item) {
        if (this.nexo.getSide() != Side.CLIENT) {
            return;
        }
        ItemRenderer renderer = createItemRenderer(this.nexo, item);
        BuiltinItemRendererRegistry.INSTANCE.register(MinecraftFeature.ITEM.convert(item), renderer::render);
    }

    @Override
    protected void registerEntityRenderer(EntityBase entity) {
        if (this.nexo.getSide() != Side.CLIENT) {
            return;
        }
        EntityType<? extends Entity> type = MinecraftFeature.ENTITY.convert(entity);
        registerEntityRenderer(type, entity, EntityRendererRegistry::register);
    }

    @Override
    protected <D, T extends MenuType<MinecraftScreen.ExtendedMenu<D>> & MinecraftScreen.ExtendedMenuType<D>> void registerMenuScreen(
            @NotNull ScreenBase<D> screen,
            @NotNull Supplier<T> supplier
    ) {
        if (this.nexo.getSide() != Side.CLIENT) {
            return;
        }
        T menuType = supplier.get();
        MinecraftScreen.ScreenCrafter<D> crafter = MinecraftScreen.crafter(screen);
        MenuScreens.<MinecraftScreen.ExtendedMenu<D>, AbstractContainerScreen<MinecraftScreen.ExtendedMenu<D>>>register(menuType, (menu, inventory, title) -> {
            Class<AbstractContainerScreen<MinecraftScreen.ExtendedMenu<D>>> screenType = Nexo.type(AbstractContainerScreen.class);
            return screenType.cast(crafter.craft(new MinecraftScreen.ScreenParameters<>(menu, inventory, title, menu.data(), menu.owner())));
        });
    }

}
