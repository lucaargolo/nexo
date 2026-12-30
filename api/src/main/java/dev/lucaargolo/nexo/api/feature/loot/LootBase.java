package dev.lucaargolo.nexo.api.feature.loot;

import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultFactory;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;
import java.util.random.RandomGenerator;

public abstract class LootBase extends Feature<LootBase, LootUnit> implements VaultFactory<LootUnit>, DataInitializer {

    public LootBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public LootBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<LootBase, LootUnit> type() {
        return Type.LOOT;
    }

    public abstract boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate);

    public boolean canGenerate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random) {
        return this.generate(loot, world, random, true);
    }

}
