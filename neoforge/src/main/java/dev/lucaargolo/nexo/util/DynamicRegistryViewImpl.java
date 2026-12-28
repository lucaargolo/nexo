/*
 * Copyright (c) 2016, 2017, 2018, 2019 FabricMC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.lucaargolo.nexo.util;

import dev.lucaargolo.nexo.api.Nexo;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.callback.AddCallback;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public final class DynamicRegistryViewImpl implements DynamicRegistryView {
    private final @NotNull Map<@NotNull ResourceKey<? extends Registry<?>>, @NotNull Registry<?>> registries;

    public DynamicRegistryViewImpl(@NotNull Map<@NotNull ResourceKey<? extends Registry<?>>, @NotNull Registry<?>> registries) {
        this.registries = registries;
    }

    @Override
    public @NotNull RegistryAccess asDynamicRegistryManager() {
        return new RegistryAccess.Frozen() {
            public <T> @NotNull Optional<@NotNull Registry<T>> registry(@NotNull ResourceKey<? extends Registry<? extends T>> key) {
                Registry<?> registry = DynamicRegistryViewImpl.this.registries.get(key);
                Class<Registry<T>> clazz = Nexo.type(Registry.class);
                return Optional.ofNullable(clazz.cast(registry));
            }

            public @NotNull Stream<@NotNull RegistryEntry<?>> registries() {
                return DynamicRegistryViewImpl.this.stream().map(this::entry);
            }

            private <T> @NotNull RegistryEntry<T> entry(@NotNull Registry<T> registry) {
                return new RegistryEntry<>(registry.key(), registry);
            }

            public @NotNull Frozen freeze() {
                return this;
            }
        };
    }

    @Override
    public @NotNull Stream<@NotNull Registry<?>> stream() {
        return this.registries.values().stream();
    }

    @Override
    public <T> @NotNull Optional<@NotNull Registry<T>> getOptional(@NotNull ResourceKey<? extends Registry<? extends T>> registryRef) {
        Registry<?> registry = this.registries.get(registryRef);
        Class<Registry<T>> clazz = Nexo.type(Registry.class);
        return Optional.ofNullable(clazz.cast(registry));
    }

    @Override
    public <T> void registerEntryAdded(@NotNull ResourceKey<? extends Registry<? extends T>> registryRef, @NotNull AddCallback<T> callback) {
        Registry<?> registry = this.registries.get(registryRef);
        Class<Registry<T>> clazz = Nexo.type(Registry.class);
        if (registry != null) {
            clazz.cast(registry).addCallback(callback);
        }
    }
}
