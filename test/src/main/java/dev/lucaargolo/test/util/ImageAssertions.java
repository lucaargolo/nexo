package dev.lucaargolo.test.util;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.NexoException;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.test.NexoTestMod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class ImageAssertions {

    private static final Path CAPTURE_DIR = resolveCaptureDir();

    private ImageAssertions() {}

    public static void assertMatchesGolden(@NotNull Nexo nexo, @NotNull String relativePath, @NotNull Image actual) {
        byte[] expectedBytes = nexo.resources().read(NexoTestMod.id("tests/" + relativePath + ".png"));
        if (expectedBytes == null) {
            try {
                Path missingDir = CAPTURE_DIR.resolve("missing");
                Files.createDirectories(missingDir);
                Files.write(missingDir.resolve(relativePath.replace('/', '_') + "_actual.png"), actual.data());
            } catch (IOException ignored) {}
            throw new AssertionError("Missing golden screenshot tests/" + relativePath + ".png");
        }
        Image expected = new Image(expectedBytes);
        assertMatches(actual, expected, 0.02, 12, CAPTURE_DIR.resolve("diffs"), relativePath.replace('/', '_'));
    }

    public static @NotNull Decoded decode(@NotNull Image image) {
        Objects.requireNonNull(image, "image");
        try (ByteArrayInputStream input = new ByteArrayInputStream(image.data())) {
            BufferedImage buffered = ImageIO.read(input);
            if (buffered == null) {
                throw new AssertionError("Could not decode image data (" + image.data().length + " bytes)");
            }
            int width = buffered.getWidth();
            int height = buffered.getHeight();
            int[] argb = buffered.getRGB(0, 0, width, height, null, 0, width);
            return new Decoded(width, height, argb);
        } catch (IOException exception) {
            throw new NexoException("Failed to decode image", exception);
        }
    }

    public static void assertNotBlank(@NotNull Image image, @NotNull String message) {
        Decoded decoded = decode(image);
        if (decoded.width() <= 0 || decoded.height() <= 0) {
            throw new AssertionError(message + " (empty dimensions " + decoded.width() + "x" + decoded.height() + ")");
        }
        int first = decoded.argb(0, 0);
        for (int y = 0; y < decoded.height(); y++) {
            for (int x = 0; x < decoded.width(); x++) {
                if (decoded.argb(x, y) != first) {
                    return;
                }
            }
        }
        throw new AssertionError(message + " (entire " + decoded.width() + "x" + decoded.height() + " image is uniform color 0x" + Integer.toHexString(first) + ")");
    }

    public static @NotNull Diff compare(@NotNull Image actual, @NotNull Image expected, int channelTolerance) {
        return compare(actual, expected, channelTolerance, false);
    }

    public static void assertMatches(
            @NotNull Image actual,
            @NotNull Image expected,
            double maxDiffRatio,
            int channelTolerance,
            @Nullable Path dumpDirectory,
            @NotNull String name
    ) {
        Diff diff = compare(actual, expected, channelTolerance, false);
        if (diff.width() != diff.expectedWidth() || diff.height() != diff.expectedHeight() || diff.ratio() > maxDiffRatio) {
            if (dumpDirectory != null && diff.width() == diff.expectedWidth() && diff.height() == diff.expectedHeight()) {
                diff = compare(actual, expected, channelTolerance, true);
            }
            String message = (diff.width() != diff.expectedWidth() || diff.height() != diff.expectedHeight())
                    ? String.format("Screenshot '%s' dimension mismatch: actual %dx%d vs expected %dx%d", name, diff.width(), diff.height(), diff.expectedWidth(), diff.expectedHeight())
                    : String.format("Screenshot '%s' differed by %.4f%% (%d/%d pixels, max allowed %.4f%%, tolerance %d)", name, diff.ratio() * 100.0, diff.differentPixels(), diff.totalPixels(), maxDiffRatio * 100.0, channelTolerance);
            AssertionError error = new AssertionError(message);
            if (dumpDirectory != null) {
                try {
                    Files.createDirectories(dumpDirectory);
                    Files.write(dumpDirectory.resolve(name + "_actual.png"), actual.data());
                    Files.write(dumpDirectory.resolve(name + "_expected.png"), expected.data());
                    if (diff.diffImage() != null) {
                        Files.write(dumpDirectory.resolve(name + "_diff.png"), diff.diffImage().data());
                    }
                } catch (IOException exception) {
                    error.addSuppressed(exception);
                }
            }
            throw error;
        }
    }

    private static @NotNull Diff compare(@NotNull Image actual, @NotNull Image expected, int channelTolerance, boolean buildDiffImage) {
        Decoded a = decode(actual);
        Decoded e = decode(expected);
        if (a.width() != e.width() || a.height() != e.height()) {
            return new Diff(a.width(), a.height(), e.width(), e.height(), a.width() * a.height(), a.width() * a.height(), 1.0, null);
        }
        int width = a.width();
        int height = a.height();
        int total = width * height;
        int different = 0;
        BufferedImage diffImage = buildDiffImage ? new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB) : null;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pa = a.argb(x, y);
                int pe = e.argb(x, y);
                int dr = Math.abs(((pa >> 16) & 0xFF) - ((pe >> 16) & 0xFF));
                int dg = Math.abs(((pa >> 8) & 0xFF) - ((pe >> 8) & 0xFF));
                int db = Math.abs((pa & 0xFF) - (pe & 0xFF));
                int da = Math.abs(((pa >>> 24) & 0xFF) - ((pe >>> 24) & 0xFF));
                if (dr > channelTolerance || dg > channelTolerance || db > channelTolerance || da > channelTolerance) {
                    different++;
                    if (diffImage != null) {
                        diffImage.setRGB(x, y, 0xFFFF00FF);
                    }
                } else if (diffImage != null) {
                    int gray = (((pa >> 16) & 0xFF) + ((pa >> 8) & 0xFF) + (pa & 0xFF)) / 3;
                    int muted = gray / 3;
                    diffImage.setRGB(x, y, (0xFF << 24) | (muted << 16) | (muted << 8) | muted);
                }
            }
        }
        double ratio = total == 0 ? 0.0 : (double) different / (double) total;
        return new Diff(width, height, width, height, total, different, ratio, diffImage != null ? encodePng(diffImage) : null);
    }

    private static @NotNull Path resolveCaptureDir() {
        String env = System.getenv("NEXO_CAPTURE_DIR");
        return (env != null && !env.isBlank()) ? Path.of(env) : Path.of("nexo-screenshots");
    }

    private static @NotNull Image encodePng(@NotNull BufferedImage image) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", out);
            return new Image(out.toByteArray());
        } catch (IOException exception) {
            throw new NexoException("Failed to encode diff PNG", exception);
        }
    }

    public record Diff(
            int width, int height,
            int expectedWidth, int expectedHeight,
            int totalPixels, int differentPixels,
            double ratio,
            @Nullable Image diffImage
    ) {}

    public static final class Decoded {

        private final int width;
        private final int height;
        private final int @NotNull [] argb;

        private Decoded(int width, int height, int @NotNull [] argb) {
            this.width = width;
            this.height = height;
            this.argb = argb;
        }

        public int width() {
            return width;
        }

        public int height() {
            return height;
        }

        public int argb(int x, int y) {
            return argb[y * width + x];
        }

    }

}
