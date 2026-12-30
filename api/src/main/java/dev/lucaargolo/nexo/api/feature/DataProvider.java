package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public interface DataProvider<P> {

    @NotNull List<@NotNull DataBase<?>> data();

    <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data);

    default <D> @Nullable D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        return this.getData(data);
    }

    <D> @NotNull P setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D d);

    default @NotNull <D> P withData(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Function<D, D> function) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return setData(data, null);
        }
        D d = this.getBaseData(data);
        if (d == null) {
            d = resolved.initial();
        }
        return this.setData(data, function.apply(d));
    }

    default <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        return List.of();
    }

    default <D> @Nullable DataModifier<D> getModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        Objects.requireNonNull(id, "id");
        for (DataModifier<D> modifier : this.getModifiers(data)) {
            if (modifier.id().equals(id)) {
                return modifier;
            }
        }
        return null;
    }

    default <D> boolean hasModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        return this.getModifier(data, id) != null;
    }

    <D> @NotNull P addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier);

    <D> @NotNull P removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id);

    <D> @NotNull P clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data);

}
