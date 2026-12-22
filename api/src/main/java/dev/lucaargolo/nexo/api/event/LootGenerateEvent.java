package dev.lucaargolo.nexo.api.event;

import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.random.RandomGenerator;

public record LootGenerateEvent(
        @NotNull LootUnit loot,
        @Nullable WorldUnit world,
        @NotNull RandomGenerator random
) implements Event<LootUnit> {

    public LootGenerateEvent {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(random, "random");
    }

    @Override
    public @NotNull LootUnit value() {
        return this.loot;
    }

    @Override
    public boolean cancelable() {
        return true;
    }

}
