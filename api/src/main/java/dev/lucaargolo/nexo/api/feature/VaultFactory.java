package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.unit.Unit;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.function.Function;

public interface VaultFactory<V extends Unit<?> & VaultProvider> {

    default @NotNull <U extends Unit<?>> Map<String, Function<V, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
        return Map.of();
    }

    static <V extends Unit<?> & VaultProvider, U extends Unit<?>, T extends Unit<?>> @NotNull Map<String, Function<V, Vault.Slotted<U>>> of(
            @NotNull Class<U> requested,
            @NotNull Class<T> provided,
            @NotNull String key,
            @NotNull Function<V, Vault.Slotted<T>> factory
    ) {
        return of(requested, provided, Map.of(key, factory));
    }

    static <V extends Unit<?> & VaultProvider, U extends Unit<?>, T extends Unit<?>> @NotNull Map<String, Function<V, Vault.Slotted<U>>> of(
            @NotNull Class<U> requested,
            @NotNull Class<T> provided,
            @NotNull Map<String, Function<V, Vault.Slotted<T>>> factories
    ) {
        if (!requested.equals(provided) || factories.isEmpty()) {
            return Map.of();
        }
        return Nexo.<Map<String, Function<V, Vault.Slotted<U>>>>type(Map.class).cast(factories);
    }

}