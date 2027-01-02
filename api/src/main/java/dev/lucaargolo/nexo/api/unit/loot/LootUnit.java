package dev.lucaargolo.nexo.api.unit.loot;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.LootGenerateEvent;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.random.RandomGenerator;

@ApiStatus.NonExtendable
public abstract class LootUnit extends Unit<LootBase> implements DataProvider<LootUnit>, VaultProvider {

    @ApiStatus.Internal
    protected LootUnit(@NotNull Nexo.Platform platform, @NotNull LootBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public boolean canGenerate(@NotNull RandomGenerator random) {
        Objects.requireNonNull(random, "random");
        return this.feature.canGenerate(this, this.world(), random);
    }

    public boolean generate(@NotNull RandomGenerator random, boolean simulate) {
        Objects.requireNonNull(random, "random");
        boolean generated = this.feature.generate(this, this.world(), random, simulate);
        if (simulate) {
            return generated;
        }
        return this.nexo.events().emit(new LootGenerateEvent(this, this.world(), random)) != null && generated;
    }

    public boolean generate(@NotNull RandomGenerator random) {
        return this.generate(random, false);
    }

    public boolean generate() {
        return this.generate(RandomGenerator.getDefault(), false);
    }

}
