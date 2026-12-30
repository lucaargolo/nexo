package dev.lucaargolo.nexo.feature.particle;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.math.Gradient;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.DustColorTransitionOptions;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SculkChargeParticleOptions;
import net.minecraft.core.particles.ShriekParticleOption;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public final class MinecraftParticle extends ParticleBase {

    private MinecraftParticle(@NotNull NexoMinecraft nexo, @NotNull Holder<ParticleType<?>> holder) {
        super(MinecraftFeature.PARTICLE.createMinecraftIdentity(nexo, holder), MinecraftRoleType.uncraft(nexo, Type.PARTICLE, holder));
    }

    public static ParticleBase register(NexoMinecraft nexo, ParticleBase particle) {
        ResourceLocation id = NexoMinecraft.rl(particle.location());
        Holder<ParticleType<?>> holder = nexo.getRegistryHandler().registerBuiltinFeature(
                BuiltInRegistries.PARTICLE_TYPE,
                id,
                MinecraftFeature.PARTICLE.craft(nexo, particle)
        );
        identity(particle).bind(holder);
        nexo.getParticleHandler().registerParticle(particle);
        return particle;
    }

    public static ParticleBase index(NexoMinecraft nexo, Holder<ParticleType<?>> holder) {
        return new MinecraftParticle(nexo, holder);
    }

    public static ParticleType<?> craft(NexoMinecraft nexo, ParticleBase particle) {
        return new NexoSimpleParticleType(particle, false);
    }

    public static @NotNull ParticleType<?> particleType(@NotNull ParticleBase particle) {
        return identity(particle).value();
    }

    public static @Nullable ParticleOptions toMinecraftOptions(@NotNull ParticleBase particle, @Nullable ParticleUnit unit) {
        ParticleType<?> type = particleType(particle);
        if (type instanceof SimpleParticleType simple) {
            return simple;
        }
        Color color = unit != null ? unit.color() : particle.startColor().sample(0.0F);
        float scale = unit != null ? Math.clamp(unit.size(), 0.01F, 4.0F) : 1.0F;
        if (type == ParticleTypes.DUST) {
            return new DustParticleOptions(colorToVec3f(color), scale);
        }
        if (type == ParticleTypes.DUST_COLOR_TRANSITION) {
            Gradient grad = particle.colorOverLifetime();
            Color endColor = grad != null ? grad.sample(1.0F) : color;
            return new DustColorTransitionOptions(colorToVec3f(color), colorToVec3f(endColor), scale);
        }
        if (type == ParticleTypes.ENTITY_EFFECT) {
            return ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, color.argb());
        }
        if (type == ParticleTypes.SCULK_CHARGE) {
            float roll = unit != null ? unit.rotation().z : 0.0F;
            return new SculkChargeParticleOptions(roll);
        }
        if (type == ParticleTypes.SHRIEK) {
            int delay = unit != null ? Math.max(0, unit.age()) : 0;
            return new ShriekParticleOption(delay);
        }
        if (type == ParticleTypes.ITEM) {
            return new ItemParticleOption(ParticleTypes.ITEM, resolveItemStack(unit));
        }
        if (type == ParticleTypes.BLOCK) {
            return new BlockParticleOption(ParticleTypes.BLOCK, resolveBlockState(unit));
        }
        if (type == ParticleTypes.BLOCK_MARKER) {
            return new BlockParticleOption(ParticleTypes.BLOCK_MARKER, resolveBlockState(unit));
        }
        if (type == ParticleTypes.FALLING_DUST) {
            return new BlockParticleOption(ParticleTypes.FALLING_DUST, resolveBlockState(unit));
        }
        if (type == ParticleTypes.DUST_PILLAR) {
            return new BlockParticleOption(ParticleTypes.DUST_PILLAR, resolveBlockState(unit));
        }
        return null;
    }

    private static @NotNull Vector3f colorToVec3f(@NotNull Color color) {
        return new Vector3f(color.r(), color.g(), color.b());
    }

    private static @NotNull ItemStack resolveItemStack(@Nullable ParticleUnit unit) {
        if (unit != null) {
            for (DataBase<?> data : unit.data()) {
                Object value = unit.getData(Nexo.<Identity<DataBase<Object>>>type(Identity.class).cast(data.identity()));
                if (value instanceof MinecraftItemUnit itemUnit && !itemUnit.get().isEmpty()) {
                    return itemUnit.get();
                }
            }
        }
        return Items.STONE.getDefaultInstance();
    }

    private static @NotNull BlockState resolveBlockState(@Nullable ParticleUnit unit) {
        if (unit != null) {
            for (DataBase<?> data : unit.data()) {
                Object value = unit.getData(Nexo.<Identity<DataBase<Object>>>type(Identity.class).cast(data.identity()));
                if (value instanceof MinecraftBlockUnit blockUnit) {
                    return blockUnit.get();
                }
                if (value instanceof MinecraftItemUnit itemUnit && itemUnit.get().getItem() instanceof BlockItem blockItem) {
                    return blockItem.getBlock().defaultBlockState();
                }
            }
        }
        return Blocks.STONE.defaultBlockState();
    }

    private static @NotNull MinecraftFeature.Identity<ParticleBase, ParticleType<?>> identity(@NotNull ParticleBase particle) {
        if (!(particle.identity() instanceof MinecraftFeature.Identity<?, ?> identity)) {
            throw new IllegalStateException("Particle " + particle.location() + " does not have a valid particle identity");
        }
        Class<MinecraftFeature.Identity<ParticleBase, ParticleType<?>>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

    public static final class NexoSimpleParticleType extends SimpleParticleType {

        private final @NotNull ParticleBase particle;

        private NexoSimpleParticleType(@NotNull ParticleBase particle, boolean overrideLimiter) {
            super(overrideLimiter);
            this.particle = particle;
        }

        public @NotNull ParticleBase particle() {
            return particle;
        }

    }

}
