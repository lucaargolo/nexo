package dev.lucaargolo.nexo.feature.entity;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftAttributeData;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class MinecraftEntity extends EntityBase {

    private final @NotNull NexoMinecraft nexo;

    private MinecraftEntity(@NotNull NexoMinecraft nexo, @NotNull Holder<EntityType<?>> holder) {
        super(MinecraftFeature.ENTITY.createMinecraftIdentity(nexo, holder), MinecraftRoleType.uncraft(nexo, Type.ENTITY, holder));
        this.nexo = nexo;
    }

    @Override
    public @Nullable LootBase loot() {
        ResourceKey<LootTable> key = identity(this).value().getDefaultLootTable();
        if (key.equals(BuiltInLootTables.EMPTY)) {
            return null;
        }
        return MinecraftLoot.wrap(this.nexo, key, null);
    }

    @Override
    public @NotNull List<Identity<? extends DataBase<?>>> initialData() {
        EntityType<?> entityType = identity(this).value();
        if (!DefaultAttributes.hasSupplier(entityType)) {
            return List.of();
        }
        AttributeSupplier supplier = DefaultAttributes.getSupplier(Nexo.<EntityType<? extends LivingEntity>>type(EntityType.class).cast(entityType));
        List<Identity<? extends DataBase<?>>> attributes = new ArrayList<>();
        BuiltInRegistries.ATTRIBUTE.holders().forEach(holder -> {
            if (supplier.hasAttribute(holder)) {
                attributes.add(MinecraftAttributeData.index(this.nexo, holder).identity());
            }
        });
        return List.copyOf(attributes);
    }

    @Override
    public @Nullable Renderer<Graphics3D, EntityUnit> renderer() {
        // Minecraft-backed features are created from vanilla holders and carry no user-supplied renderer.
        return null;
    }

    public static EntityBase register(NexoMinecraft nexo, EntityBase entity) {
        ResourceLocation id = NexoMinecraft.rl(entity.location());
        Holder<EntityType<?>> entityHolder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.ENTITY_TYPE, id, MinecraftFeature.ENTITY.craft(nexo, entity));
        identity(entity).bind(entityHolder);
        nexo.getRegistryHandler().registerVaults(MinecraftFeature.ENTITY, entity, entityHolder::value);
        return entity;
    }

    public static EntityBase index(NexoMinecraft nexo, Holder<EntityType<?>> holder) {
        return new MinecraftEntity(nexo, holder);
    }

    public static <M extends Entity> EntityType<?> craft(
            NexoMinecraft nexo,
            @NotNull Utils.Extender<M> extender,
            @Nullable Function<Parameters, M> factory,
            EntityBase entity
    ) {
        extender.override("tick", void.class, (feature, superCall) -> {
            superCall.apply(feature);
            Ticker<EntityUnit> ticker = entity.ticker();
            if (ticker != null) {
                ticker.tick(nexo.entityToUnit(feature));
            }
            return null;
        });
        Function<Parameters, M> entityFactory = factory != null ? factory : parameters -> extender.instantiate(parameters.type(), parameters.level());
        return EntityType.Builder
                .of((type, level) -> entityFactory.apply(new Parameters(type, level)), MobCategory.MISC)
                .noSave()
                .sized(0.6F, 1.8F)
                .build(entity.location().toString());
    }

    private static @NotNull MinecraftFeature.Identity<EntityBase, EntityType<?>> identity(@NotNull EntityBase entity) {
        if (!(entity.identity() instanceof MinecraftFeature.Identity<?, ?> identity)) {
            throw new IllegalStateException("Entity " + entity.location() + " does not have a valid entity identity");
        }
        Class<MinecraftFeature.Identity<EntityBase, EntityType<?>>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

    public record Parameters(@NotNull EntityType<?> type, @NotNull Level level) {}

}
