package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Supplier;

public interface MinecraftUnit<T> extends Supplier<T> {

    static @NotNull <S extends StateHolder<?, S>, T extends Comparable<T>> T getStateData(
            @NotNull S state,
            @NotNull DataBase.Constrained<T> data
    ) {
        Property<T> property = find(state, data);
        return state.getValue(property);
    }

    static <S extends StateHolder<?, S>, T extends Comparable<T>> S setStateData(
            @NotNull S state,
            @NotNull DataBase.Constrained<T> data,
            @NotNull Object value
    ) {
        if (value == null) {
            throw new IllegalArgumentException("Constrained state data cannot be null: " + data);
        }
        Property<T> property = find(state, data);
        return state.setValue(property, data.cast(value));
    }

    static @NotNull <S extends StateHolder<?, S>, T extends Comparable<T>> Property<T> find(
            @NotNull S state,
            @NotNull DataBase.Constrained<T> data
    ) {
        for (Property<?> property : state.getProperties()) {
            if (!property.getName().equals(data.name())) {
                continue;
            }
            if (!property.getValueClass().equals(data.valueClass())) {
                continue;
            }
            if (different(property.getPossibleValues(), data.values())) {
                continue;
            }
            if (different(serializedValues(property), serializedValues(data))) {
                continue;
            }
            Class<Property<T>> clazz = Nexo.type(Property.class);
            return clazz.cast(property);
        }
        throw new IllegalArgumentException("Couldn't find constrained data " + data + " in MinecraftBlockUnit");
    }

    private static <T extends Comparable<T>> Collection<String> serializedValues(Property<T> property) {
        return property.getPossibleValues().stream().map(property::getName).toList();
    }

    private static <T extends Comparable<T>> Collection<String> serializedValues(DataBase.Constrained<T> property) {
        return property.values().stream().map(property::toString).toList();
    }

    private static boolean different(Collection<?> c1, Collection<?> c2) {
        if (c1.size() != c2.size()) {
            return true;
        }

        Iterator<?> it1 = c1.iterator();
        Iterator<?> it2 = c2.iterator();
        while (it1.hasNext()) {
            if (!Objects.equals(it1.next(), it2.next())) {
                return true;
            }
        }

        return false;
    }

}
