package dev.lucaargolo.nexo.api.feature.loot;

import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.random.RandomGenerator;

public final class LootPool {

    private final int minRolls;
    private final int maxRolls;
    private final @NotNull BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> condition;
    private final @NotNull List<@NotNull LootEntry> entries;

    private LootPool(
            int minRolls,
            int maxRolls,
            @NotNull BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> condition,
            @NotNull List<@NotNull LootEntry> entries
    ) {
        if (minRolls < 0 || maxRolls < minRolls) {
            throw new IllegalArgumentException("Invalid loot pool roll range: [" + minRolls + ", " + maxRolls + "]");
        }
        this.minRolls = minRolls;
        this.maxRolls = maxRolls;
        this.condition = Objects.requireNonNull(condition, "condition");
        this.entries = List.copyOf(Objects.requireNonNull(entries, "entries"));
    }

    public int minRolls() {
        return this.minRolls;
    }

    public int maxRolls() {
        return this.maxRolls;
    }

    public @NotNull List<@NotNull LootEntry> entries() {
        return this.entries;
    }

    public boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(random, "random");
        if (!this.condition.test(loot, world) || this.entries.isEmpty()) {
            return false;
        }
        List<LootEntry> eligible = new ArrayList<>();
        int totalWeight = 0;
        for (LootEntry entry : this.entries) {
            if (entry.test(loot, world)) {
                eligible.add(entry);
                totalWeight += entry.weight();
            }
        }
        if (eligible.isEmpty() || totalWeight <= 0) {
            return false;
        }
        int rolls = this.minRolls == this.maxRolls ? this.minRolls : random.nextInt(this.minRolls, this.maxRolls + 1);
        boolean generated = false;
        for (int i = 0; i < rolls; i++) {
            int pick = random.nextInt(totalWeight);
            int cumulative = 0;
            for (LootEntry entry : eligible) {
                cumulative += entry.weight();
                if (pick < cumulative) {
                    if (entry.generate(loot, world, random, simulate)) {
                        generated = true;
                    }
                    break;
                }
            }
        }
        return generated;
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private int minRolls = 1;
        private int maxRolls = 1;
        private @NotNull BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> condition = (loot, world) -> true;
        private final @NotNull List<@NotNull LootEntry> entries = new ArrayList<>();

        private Builder() {
        }

        public @NotNull Builder rolls(int rolls) {
            return this.rolls(rolls, rolls);
        }

        public @NotNull Builder rolls(int minRolls, int maxRolls) {
            if (minRolls < 0 || maxRolls < minRolls) {
                throw new IllegalArgumentException("Invalid loot pool roll range: [" + minRolls + ", " + maxRolls + "]");
            }
            this.minRolls = minRolls;
            this.maxRolls = maxRolls;
            return this;
        }

        public @NotNull Builder when(@NotNull BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> condition) {
            Objects.requireNonNull(condition, "condition");
            BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> previous = this.condition;
            this.condition = (loot, world) -> previous.test(loot, world) && condition.test(loot, world);
            return this;
        }

        public @NotNull Builder entry(@NotNull LootEntry entry) {
            this.entries.add(Objects.requireNonNull(entry, "entry"));
            return this;
        }

        public @NotNull LootPool build() {
            if (this.entries.isEmpty()) {
                throw new IllegalStateException("Loot pool must contain at least one entry");
            }
            return new LootPool(this.minRolls, this.maxRolls, this.condition, this.entries);
        }

    }

}
