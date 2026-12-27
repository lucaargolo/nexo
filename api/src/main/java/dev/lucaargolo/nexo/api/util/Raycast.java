package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.biome.BiomeUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.Objects;

public final class Raycast {

    private Raycast() {

    }

    public sealed interface Hit permits WorldHit {

        @NotNull WorldUnit world();

        @NotNull Vector3d location();

        @NotNull Unit<?> target();

    }

    public static sealed class WorldHit implements Hit permits BlockHit, BiomeHit, EntityHit, ParticleHit, EmitterHit, StructureHit, DecorationHit {

        private final @NotNull WorldUnit world;
        private final @NotNull Vector3d location;

        public WorldHit(@NotNull WorldUnit world, @NotNull Vector3d location) {
            this.world = Objects.requireNonNull(world, "world");
            this.location = new Vector3d(Objects.requireNonNull(location, "location"));
        }

        @Override
        public @NotNull WorldUnit world() {
            return this.world;
        }

        @Override
        public @NotNull Vector3d location() {
            return new Vector3d(this.location);
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.world;
        }

    }

    public static sealed class BlockHit extends WorldHit permits FluidHit {

        private final @NotNull BlockUnit block;
        private final @NotNull Orientation face;
        private final boolean inside;

        public BlockHit(
                @NotNull WorldUnit world,
                @NotNull BlockUnit block,
                @NotNull Vector3d location,
                @NotNull Orientation face,
                boolean inside
        ) {
            super(world, location);
            this.block = Objects.requireNonNull(block, "block");
            this.face = Objects.requireNonNull(face, "face");
            this.inside = inside;
        }

        public @NotNull BlockUnit block() {
            return this.block;
        }

        public @NotNull Orientation face() {
            return this.face;
        }

        public boolean inside() {
            return this.inside;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.block;
        }

        public @NotNull Vector3i position() {
            Vector3i pos = this.block.position();
            if (pos == null) {
                throw new IllegalStateException("Hit BlockUnit has no world position");
            }
            return pos;
        }

        public @NotNull Vector3i adjacentPosition() {
            return this.face.offset(this.position());
        }

    }

    public static final class FluidHit extends BlockHit {

        private final @NotNull FluidUnit fluid;

        public FluidHit(
                @NotNull WorldUnit world,
                @NotNull BlockUnit block,
                @NotNull FluidUnit fluid,
                @NotNull Vector3d location,
                @NotNull Orientation face,
                boolean inside
        ) {
            super(world, block, location, face, inside);
            this.fluid = Objects.requireNonNull(fluid, "fluid");
        }

        public @NotNull FluidUnit fluid() {
            return this.fluid;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.fluid;
        }

    }

    public static final class BiomeHit extends WorldHit {

        private final @NotNull BiomeUnit biome;
        private final @NotNull Orientation face;

        public BiomeHit(@NotNull WorldUnit world, @NotNull BiomeUnit biome, @NotNull Vector3d location, @NotNull Orientation face) {
            super(world, location);
            this.biome = Objects.requireNonNull(biome, "biome");
            this.face = Objects.requireNonNull(face, "face");
        }

        public @NotNull BiomeUnit biome() {
            return this.biome;
        }

        public @NotNull Orientation face() {
            return this.face;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.biome;
        }

        public @NotNull Vector3i position() {
            Vector3i pos = this.biome.position();
            if (pos == null) {
                throw new IllegalStateException("Hit BiomeUnit has no world position");
            }
            return pos;
        }

    }

    public static final class EntityHit extends WorldHit {

        private final @NotNull EntityUnit entity;

        public EntityHit(@NotNull WorldUnit world, @NotNull EntityUnit entity, @NotNull Vector3d location) {
            super(world, location);
            this.entity = Objects.requireNonNull(entity, "entity");
        }

        public @NotNull EntityUnit entity() {
            return this.entity;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.entity;
        }

    }

    public static final class ParticleHit extends WorldHit {

        private final @NotNull ParticleUnit particle;

        public ParticleHit(@NotNull WorldUnit world, @NotNull ParticleUnit particle, @NotNull Vector3d location) {
            super(world, location);
            this.particle = Objects.requireNonNull(particle, "particle");
        }

        public @NotNull ParticleUnit particle() {
            return this.particle;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.particle;
        }

    }

    public static final class EmitterHit extends WorldHit {

        private final @NotNull EmitterUnit emitter;

        public EmitterHit(@NotNull WorldUnit world, @NotNull EmitterUnit emitter, @NotNull Vector3d location) {
            super(world, location);
            this.emitter = Objects.requireNonNull(emitter, "emitter");
        }

        public @NotNull EmitterUnit emitter() {
            return this.emitter;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.emitter;
        }

    }

    public static final class StructureHit extends WorldHit {

        private final @NotNull StructureUnit structure;
        private final @NotNull Orientation face;

        public StructureHit(
                @NotNull WorldUnit world,
                @NotNull StructureUnit structure,
                @NotNull Vector3d location,
                @NotNull Orientation face
        ) {
            super(world, location);
            this.structure = Objects.requireNonNull(structure, "structure");
            this.face = Objects.requireNonNull(face, "face");
        }

        public @NotNull StructureUnit structure() {
            return this.structure;
        }

        public @NotNull Orientation face() {
            return this.face;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.structure;
        }

    }

    public static final class DecorationHit extends WorldHit {

        private final @NotNull DecorationUnit decoration;
        private final @NotNull Orientation face;

        public DecorationHit(
                @NotNull WorldUnit world,
                @NotNull DecorationUnit decoration,
                @NotNull Vector3d location,
                @NotNull Orientation face
        ) {
            super(world, location);
            this.decoration = Objects.requireNonNull(decoration, "decoration");
            this.face = Objects.requireNonNull(face, "face");
        }

        public @NotNull DecorationUnit decoration() {
            return this.decoration;
        }

        public @NotNull Orientation face() {
            return this.face;
        }

        @Override
        public @NotNull Unit<?> target() {
            return this.decoration;
        }

        public @NotNull Vector3i position() {
            Vector3i pos = this.decoration.position();
            if (pos == null) {
                throw new IllegalStateException("Hit DecorationUnit has no world position");
            }
            return pos;
        }

    }

}
