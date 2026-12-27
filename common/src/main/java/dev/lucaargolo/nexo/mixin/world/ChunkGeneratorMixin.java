package dev.lucaargolo.nexo.mixin.world;

import com.google.common.base.Suppliers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.mixed.WorldGenCaptureMixed;
import dev.lucaargolo.nexo.unit.world.WorldGenCapture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

@Mixin(ChunkGenerator.class)
public abstract class ChunkGeneratorMixin {

    @Shadow
    private Supplier<List<FeatureSorter.StepFeatureData>> featuresPerStep;
    @Unique
    private @Nullable Supplier<IdentityHashMap<PlacedFeature, DecorationBase.Stage>> nexo$featureStages;

    @Inject(method = "<init>(Lnet/minecraft/world/level/biome/BiomeSource;Ljava/util/function/Function;)V", at = @At("TAIL"))
    private void nexo$initStageLookup(
            BiomeSource biomeSource,
            Function<Holder<Biome>, BiomeGenerationSettings> generationSettingsGetter,
            CallbackInfo ci
    ) {
        this.nexo$featureStages = Suppliers.memoize(() -> {
            IdentityHashMap<PlacedFeature, DecorationBase.Stage> map = new IdentityHashMap<>();
            List<FeatureSorter.StepFeatureData> steps = this.featuresPerStep.get();
            for (int i = 0; i < steps.size(); i++) {
                DecorationBase.Stage stage = WorldGenCapture.toStage(i);
                for (PlacedFeature placed : steps.get(i).features()) {
                    map.putIfAbsent(placed, stage);
                }
            }
            return map;
        });
    }

    @WrapOperation(
            method = "applyBiomeDecoration",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/placement/PlacedFeature;placeWithBiomeCheck(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkGenerator;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;)Z"
            )
    )
    private boolean nexo$captureDecoration(
            PlacedFeature feature,
            WorldGenLevel level,
            ChunkGenerator generator,
            RandomSource random,
            BlockPos origin,
            Operation<Boolean> original
    ) {
        if (!(level instanceof WorldGenCaptureMixed mixed)) {
            return original.call(feature, level, generator, random, origin);
        }
        ResourceLocation id = level.registryAccess().registryOrThrow(Registries.PLACED_FEATURE).getKey(feature);
        if (id == null) {
            return original.call(feature, level, generator, random, origin);
        }
        DecorationBase.Stage stage = this.nexo$featureStages != null
                ? this.nexo$featureStages.get().getOrDefault(feature, DecorationBase.Stage.SURFACE)
                : DecorationBase.Stage.SURFACE;
        WorldGenCapture capture = mixed.nexo$capture();
        capture.beginDecoration(id, stage);
        try {
            return original.call(feature, level, generator, random, origin);
        } finally {
            capture.end();
        }
    }

}
