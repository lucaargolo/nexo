package dev.lucaargolo.nexo.api.unit.recipe;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public abstract class RecipeUnit extends Unit<RecipeBase> implements DataProvider<RecipeUnit>, VaultProvider {

    @ApiStatus.Internal
    protected RecipeUnit(@NotNull Nexo.Platform platform, @NotNull RecipeBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public boolean matches() {
        return this.feature.matches(this, this.world());
    }

    public boolean canCraft() {
        return this.feature.canCraft(this, this.world());
    }

    public boolean craft(boolean simulate) {
        return this.feature.craft(this, this.world(), simulate);
    }

    public boolean craft() {
        return this.craft(false);
    }

}
