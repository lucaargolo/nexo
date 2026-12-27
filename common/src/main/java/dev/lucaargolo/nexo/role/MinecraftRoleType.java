package dev.lucaargolo.nexo.role;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.feature.entity.MinecraftEntity;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.role.entity.MinecraftPlayerRole;
import dev.lucaargolo.nexo.role.item.MinecraftBlockItemRole;
import dev.lucaargolo.nexo.role.screen.MinecraftInventoryRole;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class MinecraftRoleType<F extends Feature<?, ?>, M, E, P> {

    private static final Map<Feature.Type<?, ?>, List<MinecraftRoleType<?, ?, ?, ?>>> TYPES = new ConcurrentHashMap<>();

    public static final MinecraftRoleType<ItemBase, Item, Item, Item.Properties> BLOCK_ITEM = new MinecraftRoleType<>(Feature.Type.ITEM, Item.class, Item.class, MinecraftBlockItemRole::craft, MinecraftBlockItemRole::uncraft);
    public static final MinecraftRoleType<EntityBase, EntityType<?>, Entity, MinecraftEntity.Parameters> PLAYER = new MinecraftRoleType<>(Feature.Type.ENTITY, Nexo.type(EntityType.class), Entity.class, MinecraftPlayerRole::craft, null);
    public static final MinecraftRoleType<ScreenBase<?>, MinecraftScreen.ScreenCrafter<?>, Screen, MinecraftScreen.ScreenParameters<?>> INVENTORY_SCREEN = new MinecraftRoleType<>(Feature.Type.SCREEN, Nexo.type(MinecraftScreen.ScreenCrafter.class), () -> Screen.class, () -> MinecraftInventoryRole::craftScreen, null);
    public static final MinecraftRoleType<ScreenBase<?>, MinecraftScreen.MenuCrafter<?>, MinecraftScreen.ExtendedMenu<?>, MinecraftScreen.MenuParameters<?>> INVENTORY_MENU = new MinecraftRoleType<>(Feature.Type.SCREEN, Nexo.type(MinecraftScreen.MenuCrafter.class), Nexo.type(MinecraftScreen.ExtendedMenu.class), MinecraftInventoryRole::craftMenu, null);

    private final @NotNull Feature.Type<F, ?> type;
    private final @NotNull Class<M> clazz;
    private final @NotNull Supplier<Class<E>> extensionTypeSupplier;
    private final @NotNull Supplier<BiFunction<NexoMinecraft, F, @Nullable Info<E, P>>> craftSupplier;
    private final @Nullable BiFunction<NexoMinecraft, M, @Nullable Role> uncraft;

    public MinecraftRoleType(
            @NotNull Feature.Type<F, ?> type,
            @NotNull Class<M> clazz,
            @NotNull Class<E> extensionType,
            @NotNull BiFunction<NexoMinecraft, F, @Nullable Info<E, P>> craft,
            @Nullable BiFunction<NexoMinecraft, M, @Nullable Role> uncraft
    ) {
        this(type, clazz, () -> extensionType, () -> craft, uncraft);
    }

    public MinecraftRoleType(
            @NotNull Feature.Type<F, ?> type,
            @NotNull Class<M> clazz,
            @NotNull Supplier<Class<E>> extensionTypeSupplier,
            @NotNull Supplier<BiFunction<NexoMinecraft, F, @Nullable Info<E, P>>> craftSupplier,
            @Nullable BiFunction<NexoMinecraft, M, @Nullable Role> uncraft
    ) {
        this.type = Objects.requireNonNull(type, "type");
        this.clazz = Objects.requireNonNull(clazz, "clazz");
        this.extensionTypeSupplier = Objects.requireNonNull(extensionTypeSupplier, "extensionTypeSupplier");
        this.craftSupplier = Objects.requireNonNull(craftSupplier, "craftSupplier");
        this.uncraft = uncraft;
        register(this);
    }

    private @Nullable Info<E, P> innerCraft(@NotNull NexoMinecraft nexo, @NotNull Feature<?, ?> feature) {
        if (this.type.isInstance(feature)) {
            return this.craftSupplier.get().apply(nexo, this.type.cast(feature));
        }
        return null;
    }

    private @Nullable Role innerUncraft(@NotNull NexoMinecraft nexo, @NotNull Object object) {
        if (this.uncraft != null && this.clazz.isInstance(object)) {
            return this.uncraft.apply(nexo, this.clazz.cast(object));
        }
        return null;
    }

    public static <F extends Feature<?, ?>, M, E, P> @Nullable Info<E, P> craft(
            @NotNull NexoMinecraft nexo,
            @NotNull F feature,
            @NotNull Class<M> type
    ) {
        List<MinecraftRoleType<?, ?, ?, ?>> list = registered(feature.type());
        for (MinecraftRoleType<?, ?, ?, ?> roleType : list) {
            Class<?> roleExtensionType;
            try {
                roleExtensionType = roleType.extensionTypeSupplier.get();
            } catch (Throwable t) {
                continue;
            }
            if (!type.isAssignableFrom(roleExtensionType)) {
                continue;
            }
            @Nullable Info<?, ?> optional = roleType.innerCraft(nexo, feature);
            if (optional != null) {
                if (type.isAssignableFrom(optional.extender().type())) {
                    Class<Info<E, P>> infoType = Nexo.type(Info.class);
                    return infoType.cast(optional);
                }
            }
        }
        return null;
    }

    public static <F extends Feature<?, ?>, M> @NotNull Supplier<@Nullable Role> uncraft(
            @NotNull NexoMinecraft nexo,
            @NotNull Feature.Type<F, ?> type,
            @NotNull Holder<M> holder
    ) {
        return () -> {
            M crafted = holder.value();
            return innerUncraft(nexo, crafted, registered(type));
        };
    }

    public static <F extends Feature<?, ?>, M> @NotNull Supplier<@Nullable Role> uncraft(
            @NotNull NexoMinecraft nexo,
            @NotNull Feature.Type<F, ?> type,
            @NotNull M crafted
    ) {
        return () -> innerUncraft(nexo, crafted, registered(type));
    }

    private static void register(@NotNull MinecraftRoleType<?, ?, ?, ?> roleType) {
        TYPES.compute(roleType.type, (type, existing) -> {
            List<MinecraftRoleType<?, ?, ?, ?>> roles = existing == null ? new ArrayList<>() : new ArrayList<>(existing);
            if (roles.contains(roleType)) {
                throw new IllegalArgumentException("Role type is already registered for feature type " + type);
            }
            roles.add(roleType);
            return List.copyOf(roles);
        });
    }

    private static @NotNull List<MinecraftRoleType<?, ?, ?, ?>> registered(@NotNull Feature.Type<?, ?> type) {
        return TYPES.getOrDefault(type, List.of());
    }

    private static <M> @Nullable Role innerUncraft(
            @NotNull NexoMinecraft nexo,
            @NotNull M crafted,
            @NotNull List<@NotNull MinecraftRoleType<?, ?, ?, ?>> list
    ) {
        for (MinecraftRoleType<?, ?, ?, ?> roleType : list) {
            Role role = roleType.innerUncraft(nexo, crafted);
            if (role != null) {
                return role;
            }
        }
        return null;
    }

    public record Info<M, P>(@NotNull Utils.Extender<M> extender, @Nullable Function<P, M> factory) {

        public Info {
            Objects.requireNonNull(extender, "extender");
        }
    }

}
