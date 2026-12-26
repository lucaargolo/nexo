package dev.lucaargolo.nexo.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class MinecraftAttributeData extends DataBase<Double> {

    private final @NotNull Holder<Attribute> holder;

    private MinecraftAttributeData(@NotNull NexoMinecraft nexo, @NotNull Holder<Attribute> holder) {
        this.holder = holder;
        MinecraftFeature.DATA.identify(nexo, this, location(holder), true);
    }

    @Override
    public @NotNull Double initial() {
        return this.holder.value().getDefaultValue();
    }

    @Override
    public boolean synced() {
        return this.holder.value().isClientSyncable();
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Double value) {
        ByteBuffer buffer = ByteBuffer.allocate(Double.BYTES);
        buffer.putDouble(value);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Double read(@NotNull ByteBuffer buffer) {
        return buffer.getDouble();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Double value) {
        return new JsonPrimitive(value);
    }

    @Override
    public @NotNull Double deserialize(@NotNull JsonElement element) {
        return element.getAsDouble();
    }

    public @NotNull Holder<Attribute> attribute() {
        return this.holder;
    }

    public double sanitize(double value) {
        return this.holder.value().sanitizeValue(value);
    }

    public static @NotNull Location location(@NotNull Holder<Attribute> holder) {
        return NexoMinecraft.id(holder).withPath(l -> l.path().replace('.', '/'));
    }

    public static @NotNull MinecraftAttributeData index(@NotNull NexoMinecraft nexo, @NotNull Holder<Attribute> holder) {
        Location location = location(holder);
        DataBase<?> existing = MinecraftFeature.DATA.lookup(location);
        if (existing instanceof MinecraftAttributeData attributeData) {
            return attributeData;
        }
        MinecraftAttributeData created = new MinecraftAttributeData(nexo, holder);
        DataBase<?> indexed = MinecraftFeature.DATA.index(created);
        if (indexed instanceof MinecraftAttributeData attributeData) {
            return attributeData;
        }
        throw new IllegalStateException("Location " + location + " is already indexed by non-attribute data " + indexed);
    }

    public static @NotNull AttributeModifier toMinecraft(@NotNull DataModifier.Numeric<?> modifier) {
        return new AttributeModifier(
                NexoMinecraft.rl(modifier.id()),
                modifier.amount(),
                toMinecraftOperation(modifier.operation())
        );
    }

    public static @NotNull DataModifier.Numeric<Double> fromMinecraft(@NotNull AttributeModifier modifier, boolean persistent) {
        return new DataModifier.Numeric<>(
                NexoMinecraft.id(modifier.id()),
                modifier.amount(),
                fromMinecraftOperation(modifier.operation()),
                persistent
        );
    }

    public static @NotNull AttributeModifier.Operation toMinecraftOperation(@NotNull DataModifier.Operation operation) {
        return switch (operation) {
            case ADD -> AttributeModifier.Operation.ADD_VALUE;
            case MULTIPLY_BASE -> AttributeModifier.Operation.ADD_MULTIPLIED_BASE;
            case MULTIPLY_TOTAL -> AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL;
        };
    }

    public static @NotNull DataModifier.Operation fromMinecraftOperation(@NotNull AttributeModifier.Operation operation) {
        return switch (operation) {
            case ADD_VALUE -> DataModifier.Operation.ADD;
            case ADD_MULTIPLIED_BASE -> DataModifier.Operation.MULTIPLY_BASE;
            case ADD_MULTIPLIED_TOTAL -> DataModifier.Operation.MULTIPLY_TOTAL;
        };
    }

}
