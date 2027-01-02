package dev.lucaargolo.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItemCategory;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.test.AttributeModifierTest;
import dev.lucaargolo.test.test.BlockLightTest;
import dev.lucaargolo.test.test.BlockPropertyTest;
import dev.lucaargolo.test.test.BlockShapeTest;
import dev.lucaargolo.test.test.BlockSignalTest;
import dev.lucaargolo.test.test.FeatureDeferredTest;
import dev.lucaargolo.test.test.GltfModelTest;
import dev.lucaargolo.test.test.ItemPropertyTest;
import dev.lucaargolo.test.test.LootLoaderTest;
import dev.lucaargolo.test.test.LootTest;
import dev.lucaargolo.test.test.MinecraftModelTest;
import dev.lucaargolo.test.test.ObjModelTest;
import dev.lucaargolo.test.test.ParticleTest;
import dev.lucaargolo.test.test.RaycastTest;
import dev.lucaargolo.test.test.RecipeLoaderTest;
import dev.lucaargolo.test.test.RecipeTest;
import dev.lucaargolo.test.test.ResourcePlatformTest;
import dev.lucaargolo.test.test.ScreenTest;
import dev.lucaargolo.test.test.ShaderLoaderTest;
import dev.lucaargolo.test.test.SoundTest;
import dev.lucaargolo.test.test.TagTest;
import dev.lucaargolo.test.test.VaultTest;
import dev.lucaargolo.test.test.WorldFluidTest;
import dev.lucaargolo.test.test.WorldGenerationTest;
import org.jetbrains.annotations.NotNull;

public class NexoTestMod {

    public static final String MOD_ID = "nexo_test";

    public NexoTestMod(@NotNull Nexo nexo) {
        nexo.resources().register(Resource.Type.IMAGE, id("custom_png"));
        nexo.resources().register(Resource.Type.IMAGE, id("custom_jpeg"));
        nexo.resources().register(Resource.Type.IMAGE, id("custom_webp"));

        Location categoryId = id("test");
        Feature.Identity<ItemCategoryBase> category = nexo.features().register(Feature.Type.ITEM_CATEGORY, categoryId, id -> new SimpleItemCategory(id));
        FeatureDeferredTest.register(nexo, category);
        MinecraftModelTest.register(nexo, category);
        ObjModelTest.register(nexo, category);
        GltfModelTest.register(nexo, category);
        RecipeTest.register(nexo, category);
        RecipeLoaderTest.register(nexo, category);
        ResourcePlatformTest.register(nexo, category);
        LootTest.register(nexo, category);
        LootLoaderTest.register(nexo, category);
        SoundTest.register(nexo, category);
        ParticleTest.register(nexo, category);
        TagTest.register(nexo, category);
        AttributeModifierTest.register(nexo, category);
        WorldGenerationTest.register(nexo, category);
        ScreenTest.register(nexo, category);
        ShaderLoaderTest.register(nexo, category);
        RaycastTest.register(nexo, category);
        VaultTest.register(nexo, category);
        WorldFluidTest.register(nexo, category);
        BlockShapeTest.register(nexo, category);
        BlockLightTest.register(nexo, category);
        BlockSignalTest.register(nexo, category);
        BlockPropertyTest.register(nexo, category);
        ItemPropertyTest.register(nexo, category);
    }

    public static @NotNull Location id(@NotNull String path) {
        return Location.of(MOD_ID, path);
    }

}
