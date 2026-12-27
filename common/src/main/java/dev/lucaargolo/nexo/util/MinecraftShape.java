package dev.lucaargolo.nexo.util;

import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.Box;
import dev.lucaargolo.nexo.api.util.math.Shape;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class MinecraftShape {

    public static final @NotNull Location OUTLINE = Location.of("minecraft", "outline");
    public static final @NotNull Location COLLISION = Location.of("minecraft", "collision");
    public static final @NotNull Location OCCLUSION = Location.of("minecraft", "occlusion");
    public static final @NotNull Location SUPPORT = Location.of("minecraft", "support");
    public static final @NotNull Location VISUAL = Location.of("minecraft", "visual");
    public static final @NotNull Location INTERACTION = Location.of("minecraft", "interaction");

    private MinecraftShape() {

    }

    public static @NotNull VoxelShape toVoxelShape(@NotNull Shape shape) {
        if (shape.isEmpty()) {
            return Shapes.empty();
        }
        if (shape.isFull()) {
            return Shapes.block();
        }
        List<@NotNull Box> boxes = shape.boxes();
        if (boxes.size() == 1) {
            Box box = boxes.getFirst();
            return Shapes.box(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ());
        }
        VoxelShape combined = Shapes.empty();
        for (Box box : boxes) {
            VoxelShape boxShape = Shapes.box(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ());
            combined = Shapes.joinUnoptimized(combined, boxShape, BooleanOp.OR);
        }
        return combined.optimize();
    }

    public static @NotNull Shape fromVoxelShape(@NotNull VoxelShape voxelShape) {
        if (voxelShape.isEmpty()) {
            return Shape.EMPTY;
        }
        if (voxelShape == Shapes.block()) {
            return Shape.FULL;
        }
        List<@NotNull Box> boxes = new ArrayList<>();
        voxelShape.forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) ->
                boxes.add(new Box(minX, minY, minZ, maxX, maxY, maxZ))
        );
        return Shape.of(boxes);
    }

}
