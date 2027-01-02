package dev.lucaargolo.nexo.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Interaction;
import dev.lucaargolo.nexo.api.util.Key;

import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.block.MinecraftBlock;
import dev.lucaargolo.nexo.feature.data.MinecraftData;
import dev.lucaargolo.nexo.render.font.MinecraftText;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MinecraftItem extends ItemBase {

    private final @NotNull NexoMinecraft nexo;
    private boolean computedCategory;
    private @Nullable ItemCategoryBase category;
    private final @NotNull List<Identity<? extends DataBase<?>>> initialData;

    private MinecraftItem(@NotNull NexoMinecraft nexo, @NotNull Holder<Item> holder) {
        super(MinecraftFeature.ITEM.createMinecraftIdentity(nexo, holder), MinecraftRoleType.uncraft(nexo, Type.ITEM, holder));
        this.nexo = nexo;
        Item item = holder.value();
        List<Identity<? extends DataBase<?>>> initialData = new ArrayList<>();
        for (TypedDataComponent<?> component : item.components()) {
            DataBase<?> data = componentData(component);
            if (data != null) {
                initialData.add(data.identity());
            }
        }
        this.initialData = List.copyOf(initialData);
    }

    @Override
    public @Nullable ItemCategoryBase category() {
        if (!this.computedCategory) {
            this.computedCategory = true;
            Item item = identity(this).value();
            for (CreativeModeTab tab : BuiltInRegistries.CREATIVE_MODE_TAB) {
                for (ItemStack stack : tab.getDisplayItems()) {
                    if (stack.getItem() == item) {
                        this.category = MinecraftFeature.ITEM_CATEGORY.convert(this.nexo, tab);
                        return this.category;
                    }
                }
            }
        }
        return this.category;
    }

    @Override
    public @NotNull List<Identity<? extends DataBase<?>>> initialData() {
        return this.initialData;
    }

    @Override
    public @Nullable StaticRenderer<Graphics3D, ItemUnit> renderer() {
        // Minecraft-backed features are created from vanilla holders and carry no user-supplied renderer.
        return null;
    }

    @Override
    public int maxAmount() {
        return identity(this).value().getDefaultMaxStackSize();
    }

    @Override
    public int durability() {
        return identity(this).value().components().getOrDefault(DataComponents.MAX_DAMAGE, 0);
    }

    @Override
    public @Nullable Key<Key.ItemRarity> rarity() {
        Rarity rarity = identity(this).value().components().getOrDefault(DataComponents.RARITY, Rarity.COMMON);
        var rarities = this.nexo.minecraft().v1211().keys().itemRarity();
        return switch (rarity) {
            case COMMON -> rarities.common();
            case UNCOMMON -> rarities.uncommon();
            case RARE -> rarities.rare();
            case EPIC -> rarities.epic();
        };
    }

    @Override
    public boolean fireproof() {
        return identity(this).value().components().has(DataComponents.FIRE_RESISTANT);
    }

    @Override
    public @Nullable ItemBase remainder() {
        Item remainder = identity(this).value().getCraftingRemainingItem();
        return remainder != null ? MinecraftFeature.ITEM.convert(this.nexo, remainder) : null;
    }

    @Override
    public float extractability(@NotNull ItemUnit item, @Nullable EntityUnit entity, @NotNull BlockUnit block) {
        ItemStack stack = item.feature() == this ? ((MinecraftItemUnit) item).get() : identity(this).value().getDefaultInstance();
        BlockState state = ((MinecraftBlockUnit) block).get();
        return MinecraftBlock.evaluateVanillaExtractability(this.nexo, state, stack);
    }

    private <D> @Nullable DataBase<?> componentData(@NotNull TypedDataComponent<D> component) {
        ResourceLocation id = BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(component.type());
        if (id == null) {
            return null;
        }
        Holder<DataComponentType<?>> holder = BuiltInRegistries.DATA_COMPONENT_TYPE.getHolderOrThrow(ResourceKey.create(Registries.DATA_COMPONENT_TYPE, id));
        return new MinecraftData.Initial<>(this.nexo, holder, component.value());
    }

    public static ItemBase register(NexoMinecraft nexo, ItemBase item) {
        ResourceLocation id = NexoMinecraft.rl(item.location());
        ItemCategoryBase category = item.category();
        if (category != null) {
            MinecraftItemCategory.add(category, item);
        }
        Holder<Item> itemHolder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.ITEM, id, MinecraftFeature.ITEM.craft(nexo, item));
        identity(item).bind(itemHolder);
        nexo.getRegistryHandler().registerVaults(MinecraftFeature.ITEM, item, itemHolder::value);
        return item;
    }

    public static ItemBase index(NexoMinecraft nexo, Holder<Item> holder) {
        return new MinecraftItem(nexo, holder);
    }

    public static <M extends Item> Item craft(
            NexoMinecraft nexo,
            @NotNull Utils.Extender<M> extender,
            @Nullable Function<Item.Properties, M> factory,
            ItemBase item
    ) {
        extender.override("inventoryTick", void.class, ItemStack.class, Level.class, Entity.class, int.class, boolean.class, (@NotNull var feature, @NotNull var superCall, @NotNull var stack, @NotNull var level, @NotNull var entity, @NotNull var slotId, @NotNull var selected) -> {
            superCall.apply(feature, stack, level, entity, slotId, selected);
            Ticker<ItemUnit> ticker = item.ticker();
            if (ticker != null) {
                ticker.tick(nexo.stackToUnit(stack));
            }
            return null;
        });
        extender.override("use", Nexo.<InteractionResultHolder<ItemStack>>type(InteractionResultHolder.class), Level.class, Player.class, InteractionHand.class, (@NotNull var feature, @NotNull var superCall, @NotNull var level, @NotNull var player, @NotNull var hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            Interaction interaction = item.onUse(nexo.stackToUnit(stack), nexo.levelToUnit(level), nexo.entityToUnit(player));
            return switch (interaction) {
                case PASS -> superCall.apply(feature, level, player, hand);
                case FAIL -> InteractionResultHolder.fail(stack);
                case SUCCESS -> InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
            };
        });
        extender.override("useOn", InteractionResult.class, UseOnContext.class, (@NotNull var feature, @NotNull var superCall, @NotNull var context) -> {
            Player player = context.getPlayer();
            if (player != null) {
                Level level = context.getLevel();
                BlockPos pos = context.getClickedPos();
                Vec3 hit = context.getClickLocation();
                BlockUnit block = nexo.blockToUnit(level, pos);
                Interaction interaction = item.onUseOnBlock(
                        nexo.stackToUnit(context.getItemInHand()),
                        block,
                        nexo.entityToUnit(player),
                        new Vector3d(hit.x, hit.y, hit.z)
                );
                if (interaction == Interaction.SUCCESS) {
                    return InteractionResult.sidedSuccess(level.isClientSide);
                }
                if (interaction == Interaction.FAIL) {
                    return InteractionResult.FAIL;
                }
            }
            return superCall.apply(feature, context);
        });
        extender.override("appendHoverText", void.class, ItemStack.class, Item.TooltipContext.class, Nexo.<List<Component>>type(List.class), TooltipFlag.class, (@NotNull var feature, @NotNull var superCall, @NotNull var stack, @NotNull var context, @NotNull var tooltip, @NotNull var flag) -> {
            superCall.apply(feature, stack, context, tooltip, flag);
            List<@NotNull Text> lines = new ArrayList<>();
            item.appendTooltip(nexo.stackToUnit(stack), lines);
            for (Text line : lines) {
                tooltip.add(MinecraftText.component(nexo, line));
            }
            return null;
        });

        if (hasTemplateOverride(item, "extractability", ItemUnit.class, EntityUnit.class, BlockUnit.class)) {
            extender.override("isCorrectToolForDrops", boolean.class, ItemStack.class, BlockState.class, (@NotNull var feature, @NotNull var superCall, @NotNull var stack, @NotNull var state) ->
                    item.extractability(nexo.stackToUnit(stack), null, nexo.stateToUnit(state)) > 0.0F
            );
            extender.override("getDestroySpeed", float.class, ItemStack.class, BlockState.class, (@NotNull var feature, @NotNull var superCall, @NotNull var stack, @NotNull var state) -> {
                float extractability = item.extractability(nexo.stackToUnit(stack), null, nexo.stateToUnit(state));
                return extractability > 0.0F ? extractability : 1.0F;
            });
        }

        Item.Properties properties = new Item.Properties();
        int durability = item.durability();
        if (durability > 0) {
            properties.durability(durability);
        } else {
            int maxAmount = item.maxAmount();
            if (maxAmount != 64) {
                properties.stacksTo(Math.clamp(maxAmount, 1, 99));
            }
        }
        Key<Key.ItemRarity> rarity = item.rarity();
        if (rarity != null) {
            properties.rarity(toRarity(nexo, rarity));
        }
        if (item.fireproof()) {
            properties.fireResistant();
        }
        ItemBase remainder = item.remainder();
        if (remainder != null) {
            properties.craftRemainder(MinecraftFeature.ITEM.convert(remainder));
        }
        for (Identity<? extends DataBase<?>> dataIdentity : item.initialData()) {
            DataBase<?> data = dataIdentity.orElse(null);
            if (data != null) {
                properties = setInitialComponent(properties, data);
            }
        }
        if (factory != null) {
            return factory.apply(properties);
        }
        return extender.instantiate(properties);
    }

    private static @NotNull Rarity toRarity(@NotNull NexoMinecraft nexo, @NotNull Key<Key.ItemRarity> rarity) {
        var rarities = nexo.minecraft().v1211().keys().itemRarity();
        if (rarity.equals(rarities.uncommon())) {
            return Rarity.UNCOMMON;
        }
        if (rarity.equals(rarities.rare())) {
            return Rarity.RARE;
        }
        if (rarity.equals(rarities.epic())) {
            return Rarity.EPIC;
        }
        return Rarity.COMMON;
    }

    private static boolean hasTemplateOverride(@NotNull ItemBase item, @NotNull String methodName, @NotNull Class<?>... paramTypes) {
        for (ItemBase current = item; current != null; current = current.template()) {
            try {
                if (current.getClass().getMethod(methodName, paramTypes).getDeclaringClass() != ItemBase.class) {
                    return true;
                }
            } catch (NoSuchMethodException ignored) {}
        }
        return false;
    }

    private static @NotNull <D> Item.Properties setInitialComponent(Item.Properties properties, DataBase<D> data) {
        if (data instanceof MinecraftData<?>) {
            return properties;
        }
        Class<DataComponentType<D>> type = Nexo.type(DataComponentType.class);
        return properties.component(type.cast(MinecraftFeature.DATA.convert(data)), data.initial());
    }

    private static @NotNull MinecraftFeature.Identity<ItemBase, Item> identity(@NotNull ItemBase item) {
        if (!(item.identity() instanceof MinecraftFeature.Identity<?, ?> identity)) {
            throw new IllegalStateException("Item " + item.location() + " does not have a valid item identity");
        }
        Class<MinecraftFeature.Identity<ItemBase, Item>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
