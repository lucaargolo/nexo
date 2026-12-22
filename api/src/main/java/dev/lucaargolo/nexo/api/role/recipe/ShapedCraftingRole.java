package dev.lucaargolo.nexo.api.role.recipe;

import dev.lucaargolo.nexo.api.role.Role;

public record ShapedCraftingRole(int width, int height, boolean mirrored) implements Role {

    public ShapedCraftingRole {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Shaped crafting grid dimensions must be positive: " + width + "x" + height);
        }
    }

    public ShapedCraftingRole(int width, int height) {
        this(width, height, true);
    }

}
