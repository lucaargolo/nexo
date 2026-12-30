package dev.lucaargolo.nexo.unit.recipe;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

public class MinecraftRecipeUnit extends RecipeUnit {

    private final @Nullable WorldUnit world;
    private final @Nullable VaultProvider backingVaults;
    private final @NotNull Map<@NotNull DataBase<?>, @Nullable Object> dataValues = new LinkedHashMap<>();
    private final @NotNull Map<@NotNull DataBase<?>, @NotNull Map<@NotNull Location, @NotNull DataModifier<?>>> dataModifiers = new LinkedHashMap<>();
    private final @NotNull Map<@NotNull Class<?>, @NotNull Map<@NotNull String, Vault.@NotNull Slotted<?>>> ownedVaults = new LinkedHashMap<>();

    public MinecraftRecipeUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull RecipeBase feature,
            @Nullable Role role,
            @Nullable WorldUnit world,
            @Nullable VaultProvider backingVaults
    ) {
        super(nexo.minecraft(), feature, role);
        this.world = world;
        this.backingVaults = backingVaults;
        for (Feature.Identity<? extends DataBase<?>> dataIdentity : feature.initialData()) {
            DataBase<?> data = dataIdentity.orElse(null);
            if (data != null) {
                this.dataValues.put(data, data.initial());
            }
        }
    }

    @Override
    public @Nullable WorldUnit world() {
        return this.world;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        return List.copyOf(this.dataValues.keySet());
    }

    @Override
    public @Nullable <D> D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        if (this.dataValues.containsKey(resolved)) {
            return Nexo.<D>type(Object.class).cast(this.dataValues.get(resolved));
        }
        if (this.feature.initialData().contains(data)) {
            D initial = resolved.initial();
            this.dataValues.put(resolved, initial);
            return initial;
        }
        return null;
    }

    @Override
    public @Nullable <D> D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        return DataModifier.apply(this.getBaseData(data), this.getModifiers(data));
    }

    @Override
    public @NotNull <D> RecipeUnit setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D value) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (value == null) {
            this.dataValues.remove(resolved);
        } else {
            this.dataValues.put(resolved, value);
        }
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return List.of();
        }
        Map<Location, DataModifier<?>> mods = this.dataModifiers.get(resolved);
        if (mods == null || mods.isEmpty()) {
            return List.of();
        }
        return Nexo.<Collection<DataModifier<D>>>type(Collection.class).cast(List.copyOf(mods.values()));
    }

    @Override
    public <D> @NotNull RecipeUnit addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(modifier, "modifier");
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            this.dataModifiers.computeIfAbsent(resolved, ignored -> new LinkedHashMap<>()).put(modifier.id(), modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull RecipeUnit removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(id, "id");
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            Map<Location, DataModifier<?>> mods = this.dataModifiers.get(resolved);
            if (mods != null) {
                mods.remove(id);
                if (mods.isEmpty()) {
                    this.dataModifiers.remove(resolved);
                }
            }
        }
        return this;
    }

    @Override
    public <D> @NotNull RecipeUnit clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            this.dataModifiers.remove(resolved);
        }
        return this;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        Objects.requireNonNull(type, "type");
        if (this.backingVaults != null) {
            return this.backingVaults.vaults(type);
        }
        return Collections.unmodifiableSet(this.ownedVaultsFor(type).keySet());
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(key, "key");
        if (this.backingVaults != null) {
            return this.backingVaults.vault(type, key);
        }
        Vault.Slotted<?> vault = this.ownedVaultsFor(type).get(key);
        if (vault == null) {
            return null;
        }
        return Nexo.<Vault<U>>type(Vault.class).cast(vault);
    }

    private <U extends Unit<?>> @NotNull Map<@NotNull String, Vault.@NotNull Slotted<?>> ownedVaultsFor(@NotNull Class<U> type) {
        return this.ownedVaults.computeIfAbsent(type, ignored -> {
            Map<String, Function<RecipeUnit, Vault.Slotted<U>>> factories = this.feature.vaults(type);
            if (factories.isEmpty()) {
                return Map.of();
            }
            Map<String, Vault.Slotted<?>> created = new LinkedHashMap<>();
            factories.forEach((key, factory) -> {
                Vault.Slotted<U> vault = Objects.requireNonNull(factory.apply(this), "Vault factory '" + key + "' returned null");
                created.put(key, vault);
            });
            return Collections.unmodifiableMap(created);
        });
    }

}
