package dev.lucaargolo.nexo.feature.data;

import dev.lucaargolo.nexo.api.feature.Feature;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.util.Location;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Optional;
import java.util.function.Function;

public class MinecraftPropertyData<T extends Comparable<T>> extends DataBase.Constrained<T> {

    private final @NotNull Property<T> property;
    private final @NotNull T initial;

    public MinecraftPropertyData(@NotNull Feature.Identity<?> identity, @NotNull Property<T> property, @NotNull T initial) {
        super(identity);
        this.property = property;
        this.initial = initial;
    }

    @Override
    public @NotNull T initial() {
        return this.initial;
    }

    @Override
    public @NotNull Class<T> valueClass() {
        return this.property.getValueClass();
    }

    @Override
    public @NotNull Collection<T> values() {
        return this.property.getPossibleValues();
    }

    @Override
    public @NotNull String toString(@NotNull T value) {
        return this.property.getName(value);
    }

    @Override
    public @NotNull Optional<T> fromString(@NotNull String string) {
        return this.property.getValue(string);
    }

    @Override
    public @NotNull String name() {
        return this.property.getName();
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull T data) {
        return StandardCharsets.UTF_8.encode(this.property.getName(data));
    }

    @Override
    public @NotNull T read(@NotNull ByteBuffer buffer) {
        String string = StandardCharsets.UTF_8.decode(buffer).toString();
        return this.property.getValue(string).orElseThrow(() -> new IllegalArgumentException("Unknown value '" + string + "' for property " + this.property));
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull T data) {
        return new JsonPrimitive(this.property.getName(data));
    }

    @Override
    public @NotNull T deserialize(@NotNull JsonElement element) {
        String string = element.getAsString();
        return this.property.getValue(string).orElseThrow(() -> new IllegalArgumentException("Unknown value '" + string + "' for property " + this.property));
    }

    public static <T extends Comparable<T>> MinecraftPropertyData<T> of(
            @NotNull Feature.Identity<?> identity,
            @NotNull Property<T> property,
            @NotNull Function<Property<T>, T> provider
    ) {
        return new MinecraftPropertyData<>(identity, property, provider.apply(property));
    }

    public static @NotNull Location resolveLegacyFluidLocation(@NotNull Location location) {
        String path = location.path();
        int slash = path.lastIndexOf('/');
        if (slash <= 0 || path.startsWith("fluid/")) {
            return location;
        }
        ResourceLocation owner = ResourceLocation.tryBuild(location.namespace(), path.substring(0, slash));
        if (owner == null) {
            return location;
        }
        String property = path.substring(slash + 1);
        boolean fluidHasProperty = BuiltInRegistries.FLUID.getOptional(owner)
                .filter(fluid -> fluid.getStateDefinition().getProperty(property) != null)
                .isPresent();
        if (!fluidHasProperty) {
            return location;
        }
        boolean blockHasProperty = BuiltInRegistries.BLOCK.getOptional(owner)
                .filter(block -> block.getStateDefinition().getProperty(property) != null)
                .isPresent();
        return blockHasProperty ? location : location.withPathPrefix("fluid/");
    }

}
