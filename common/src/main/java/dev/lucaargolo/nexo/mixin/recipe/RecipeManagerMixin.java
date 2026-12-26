package dev.lucaargolo.nexo.mixin.recipe;

import com.google.common.collect.Multimap;
import com.google.gson.JsonElement;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.mixed.RecipeManagerMixed;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

@Mixin(RecipeManager.class)
public abstract class RecipeManagerMixin implements RecipeManagerMixed {

    @Shadow
    private Multimap<RecipeType<?>, RecipeHolder<?>> byType;

    @Shadow
    private Map<ResourceLocation, RecipeHolder<?>> byName;

    @Unique
    private final Map<RecipeHolder<?>, MinecraftRecipe> nexo$wrapped = new HashMap<>();

    @Override
    public @NotNull Map<RecipeHolder<?>, MinecraftRecipe> nexo$wrappedRecipes() {
        return this.nexo$wrapped;
    }

    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V", at = @At("TAIL"))
    private void nexo$injectRecipes(Map<ResourceLocation, JsonElement> object, ResourceManager resourceManager, ProfilerFiller profiler, CallbackInfo ci) {
        this.nexo$wrapped.clear();
        MinecraftRecipe.InjectionResult injected = MinecraftRecipe.inject(this.byType, this.byName);
        this.byType = injected.byType();
        this.byName = injected.byName();
    }

    @Inject(method = "replaceRecipes", at = @At("TAIL"))
    private void nexo$clearWrappedOnSync(Iterable<RecipeHolder<?>> recipes, CallbackInfo ci) {
        this.nexo$wrapped.clear();
    }

}
