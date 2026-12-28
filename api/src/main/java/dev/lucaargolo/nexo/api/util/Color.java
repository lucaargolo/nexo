package dev.lucaargolo.nexo.api.util;

import org.jetbrains.annotations.NotNull;

public record Color(float r, float g, float b, float a) {

    public static final @NotNull Color WHITE = new Color(1.0F, 1.0F, 1.0F, 1.0F);
    public static final @NotNull Color BLACK = new Color(0.0F, 0.0F, 0.0F, 1.0F);
    public static final @NotNull Color TRANSPARENT = new Color(0.0F, 0.0F, 0.0F, 0.0F);

    public static final @NotNull Color RED = new Color(1.0F, 0.0F, 0.0F, 1.0F);
    public static final @NotNull Color GREEN = new Color(0.0F, 1.0F, 0.0F, 1.0F);
    public static final @NotNull Color BLUE = new Color(0.0F, 0.0F, 1.0F, 1.0F);
    public static final @NotNull Color CYAN = new Color(0.0F, 1.0F, 1.0F, 1.0F);
    public static final @NotNull Color MAGENTA = new Color(1.0F, 0.0F, 1.0F, 1.0F);
    public static final @NotNull Color YELLOW = new Color(1.0F, 1.0F, 0.0F, 1.0F);

    public Color {
        if (!Float.isFinite(r) || !Float.isFinite(g) || !Float.isFinite(b) || !Float.isFinite(a)) {
            throw new IllegalArgumentException("Color channels must be finite: (" + r + ", " + g + ", " + b + ", " + a + ")");
        }
        r = r == 0.0F ? 0.0F : r;
        g = g == 0.0F ? 0.0F : g;
        b = b == 0.0F ? 0.0F : b;
        float clampedA = Math.clamp(a, 0.0F, 1.0F);
        a = clampedA == 0.0F ? 0.0F : clampedA;
    }

    public int red() {
        return Math.round(Math.clamp(this.r, 0.0F, 1.0F) * 255.0F);
    }

    public int green() {
        return Math.round(Math.clamp(this.g, 0.0F, 1.0F) * 255.0F);
    }

    public int blue() {
        return Math.round(Math.clamp(this.b, 0.0F, 1.0F) * 255.0F);
    }

    public int alpha() {
        return Math.round(this.a * 255.0F);
    }

    public int rgb() {
        return (this.red() << 16) | (this.green() << 8) | this.blue();
    }

    public int argb() {
        return (this.alpha() << 24) | (this.red() << 16) | (this.green() << 8) | this.blue();
    }

    public int rgba() {
        return (this.red() << 24) | (this.green() << 16) | (this.blue() << 8) | this.alpha();
    }

    public int bgr() {
        return (this.blue() << 16) | (this.green() << 8) | this.red();
    }

    public int abgr() {
        return (this.alpha() << 24) | (this.blue() << 16) | (this.green() << 8) | this.red();
    }

    public @NotNull String hex() {
        return String.format("#%06X", this.rgb());
    }

    public @NotNull String hexArgb() {
        return String.format("#%08X", this.argb());
    }

    public float @NotNull [] toArray() {
        return new float[] {this.r, this.g, this.b, this.a};
    }

    public @NotNull Hsv toHsv() {
        float max = Math.max(this.r, Math.max(this.g, this.b));
        float min = Math.min(this.r, Math.min(this.g, this.b));
        float delta = max - min;
        float h;
        if (delta == 0.0F) {
            h = 0.0F;
        } else if (max == this.r) {
            h = 60.0F * (((this.g - this.b) / delta) % 6.0F);
        } else if (max == this.g) {
            h = 60.0F * (((this.b - this.r) / delta) + 2.0F);
        } else {
            h = 60.0F * (((this.r - this.g) / delta) + 4.0F);
        }
        if (h < 0.0F) {
            h += 360.0F;
        }
        float s = max == 0.0F ? 0.0F : delta / max;
        return new Hsv(h, s, max, this.a);
    }

    public @NotNull Oklab toOklab() {
        double lr = srgbToLinear(this.r);
        double lg = srgbToLinear(this.g);
        double lb = srgbToLinear(this.b);
        double l = Math.cbrt(0.4122214708 * lr + 0.5363325363 * lg + 0.0514459929 * lb);
        double m = Math.cbrt(0.2119034982 * lr + 0.6806995451 * lg + 0.1073969566 * lb);
        double s = Math.cbrt(0.0883024619 * lr + 0.2817188376 * lg + 0.6299787005 * lb);
        float okL = (float) (0.2104542553 * l + 0.7936177850 * m - 0.0040720468 * s);
        float okA = (float) (1.9779984951 * l - 2.4285922050 * m + 0.4505937099 * s);
        float okB = (float) (0.0259040371 * l + 0.7827717662 * m - 0.8086757660 * s);
        return new Oklab(okL, okA, okB, this.a);
    }

    public @NotNull Oklch toOklch() {
        return this.toOklab().toOklch();
    }

    public @NotNull Color toLinear() {
        return new Color(srgbToLinear(this.r), srgbToLinear(this.g), srgbToLinear(this.b), this.a);
    }

    public boolean isHdr() {
        return this.r > 1.0F || this.g > 1.0F || this.b > 1.0F;
    }

    public @NotNull Color clamp() {
        return new Color(
                Math.clamp(this.r, 0.0F, 1.0F),
                Math.clamp(this.g, 0.0F, 1.0F),
                Math.clamp(this.b, 0.0F, 1.0F),
                this.a
        );
    }

    public @NotNull Color scale(float factor) {
        return new Color(this.r * factor, this.g * factor, this.b * factor, this.a);
    }

    public @NotNull Color withAlpha(float alpha) {
        return new Color(this.r, this.g, this.b, alpha);
    }

    public @NotNull Color withAlpha(int alpha) {
        return new Color(this.r, this.g, this.b, Math.clamp(alpha, 0, 255) / 255.0F);
    }

    public @NotNull Color opaque() {
        return this.a == 1.0F ? this : new Color(this.r, this.g, this.b, 1.0F);
    }

    public @NotNull Color lerp(@NotNull Color other, float t) {
        float f = Math.clamp(t, 0.0F, 1.0F);
        return new Color(
                this.r + (other.r - this.r) * f,
                this.g + (other.g - this.g) * f,
                this.b + (other.b - this.b) * f,
                this.a + (other.a - this.a) * f
        );
    }

    public @NotNull Color lerpOklab(@NotNull Color other, float t) {
        float f = Math.clamp(t, 0.0F, 1.0F);
        Oklab aLab = this.toOklab();
        Oklab bLab = other.toOklab();
        return ofOklab(
                aLab.l() + (bLab.l() - aLab.l()) * f,
                aLab.a() + (bLab.a() - aLab.a()) * f,
                aLab.b() + (bLab.b() - aLab.b()) * f,
                this.a + (other.a - this.a) * f
        );
    }

    public @NotNull Color multiply(@NotNull Color other) {
        return new Color(this.r * other.r, this.g * other.g, this.b * other.b, this.a * other.a);
    }

    public float distanceOklab(@NotNull Color other) {
        Oklab aLab = this.toOklab();
        Oklab bLab = other.toOklab();
        float dl = aLab.l() - bLab.l();
        float da = aLab.a() - bLab.a();
        float db = aLab.b() - bLab.b();
        return (float) Math.sqrt(dl * dl + da * da + db * db);
    }

    public static @NotNull Color of(float r, float g, float b) {
        return new Color(r, g, b, 1.0F);
    }

    public static @NotNull Color of(float r, float g, float b, float a) {
        return new Color(r, g, b, a);
    }

    public static @NotNull Color of(int r, int g, int b) {
        return of(r, g, b, 255);
    }

    public static @NotNull Color of(int r, int g, int b, int a) {
        return new Color(
                Math.clamp(r, 0, 255) / 255.0F,
                Math.clamp(g, 0, 255) / 255.0F,
                Math.clamp(b, 0, 255) / 255.0F,
                Math.clamp(a, 0, 255) / 255.0F
        );
    }

    public static @NotNull Color ofRgb(int rgb) {
        return new Color(
                ((rgb >>> 16) & 0xFF) / 255.0F,
                ((rgb >>> 8) & 0xFF) / 255.0F,
                (rgb & 0xFF) / 255.0F,
                1.0F
        );
    }

    public static @NotNull Color ofArgb(int argb) {
        return new Color(
                ((argb >>> 16) & 0xFF) / 255.0F,
                ((argb >>> 8) & 0xFF) / 255.0F,
                (argb & 0xFF) / 255.0F,
                ((argb >>> 24) & 0xFF) / 255.0F
        );
    }

    public static @NotNull Color ofRgba(int rgba) {
        return new Color(
                ((rgba >>> 24) & 0xFF) / 255.0F,
                ((rgba >>> 16) & 0xFF) / 255.0F,
                ((rgba >>> 8) & 0xFF) / 255.0F,
                (rgba & 0xFF) / 255.0F
        );
    }

    public static @NotNull Color ofBgr(int bgr) {
        return new Color(
                (bgr & 0xFF) / 255.0F,
                ((bgr >>> 8) & 0xFF) / 255.0F,
                ((bgr >>> 16) & 0xFF) / 255.0F,
                1.0F
        );
    }

    public static @NotNull Color ofAbgr(int abgr) {
        return new Color(
                (abgr & 0xFF) / 255.0F,
                ((abgr >>> 8) & 0xFF) / 255.0F,
                ((abgr >>> 16) & 0xFF) / 255.0F,
                ((abgr >>> 24) & 0xFF) / 255.0F
        );
    }

    public static @NotNull Color ofHsv(float h, float s, float v) {
        return ofHsv(h, s, v, 1.0F);
    }

    public static @NotNull Color ofHsv(float h, float s, float v, float a) {
        float hue = ((h % 360.0F) + 360.0F) % 360.0F;
        float sat = Math.clamp(s, 0.0F, 1.0F);
        float c = v * sat;
        float x = c * (1.0F - Math.abs((hue / 60.0F) % 2.0F - 1.0F));
        float m = v - c;
        float r;
        float g;
        float b;
        if (hue < 60.0F) {
            r = c;
            g = x;
            b = 0.0F;
        } else if (hue < 120.0F) {
            r = x;
            g = c;
            b = 0.0F;
        } else if (hue < 180.0F) {
            r = 0.0F;
            g = c;
            b = x;
        } else if (hue < 240.0F) {
            r = 0.0F;
            g = x;
            b = c;
        } else if (hue < 300.0F) {
            r = x;
            g = 0.0F;
            b = c;
        } else {
            r = c;
            g = 0.0F;
            b = x;
        }
        return new Color(r + m, g + m, b + m, a);
    }

    public static @NotNull Color ofOklab(float l, float a, float b) {
        return ofOklab(l, a, b, 1.0F);
    }

    public static @NotNull Color ofOklab(float l, float a, float b, float alpha) {
        double lPrime = l + 0.3963377774 * a + 0.2158037573 * b;
        double mPrime = l - 0.1055613458 * a - 0.0638541728 * b;
        double sPrime = l - 0.0894841775 * a - 1.2914855480 * b;
        double lCubed = lPrime * lPrime * lPrime;
        double mCubed = mPrime * mPrime * mPrime;
        double sCubed = sPrime * sPrime * sPrime;
        float lr = (float) (4.0767416621 * lCubed - 3.3077115913 * mCubed + 0.2309699292 * sCubed);
        float lg = (float) (-1.2684380046 * lCubed + 2.6097574011 * mCubed - 0.3413193965 * sCubed);
        float lb = (float) (-0.0041960863 * lCubed - 0.7034186147 * mCubed + 1.7076147010 * sCubed);
        return new Color(linearToSrgb(lr), linearToSrgb(lg), linearToSrgb(lb), alpha);
    }

    public static @NotNull Color ofOklch(float l, float c, float h) {
        return ofOklch(l, c, h, 1.0F);
    }

    public static @NotNull Color ofOklch(float l, float c, float h, float alpha) {
        double radians = Math.toRadians(h);
        return ofOklab(l, (float) (c * Math.cos(radians)), (float) (c * Math.sin(radians)), alpha);
    }

    public static @NotNull Color ofLinear(float r, float g, float b) {
        return ofLinear(r, g, b, 1.0F);
    }

    public static @NotNull Color ofLinear(float r, float g, float b, float a) {
        return new Color(linearToSrgb(r), linearToSrgb(g), linearToSrgb(b), a);
    }

    public static @NotNull Color parse(@NotNull String hex) {
        String raw = hex.trim();
        if (raw.startsWith("#")) {
            raw = raw.substring(1);
        } else if (raw.startsWith("0x") || raw.startsWith("0X")) {
            raw = raw.substring(2);
        }
        return switch (raw.length()) {
            case 3 -> {
                int r = Integer.parseInt(raw.substring(0, 1), 16) * 17;
                int g = Integer.parseInt(raw.substring(1, 2), 16) * 17;
                int b = Integer.parseInt(raw.substring(2, 3), 16) * 17;
                yield of(r, g, b, 255);
            }
            case 4 -> {
                int a = Integer.parseInt(raw.substring(0, 1), 16) * 17;
                int r = Integer.parseInt(raw.substring(1, 2), 16) * 17;
                int g = Integer.parseInt(raw.substring(2, 3), 16) * 17;
                int b = Integer.parseInt(raw.substring(3, 4), 16) * 17;
                yield of(r, g, b, a);
            }
            case 6 -> ofRgb(Integer.parseUnsignedInt(raw, 16));
            case 8 -> ofArgb(Integer.parseUnsignedInt(raw, 16));
            default -> throw new IllegalArgumentException("Invalid hex color: " + hex);
        };
    }

    private static float srgbToLinear(float c) {
        float abs = Math.abs(c);
        float linear = abs <= 0.04045F ? abs / 12.92F : (float) Math.pow((abs + 0.055) / 1.055, 2.4);
        return Math.copySign(linear, c);
    }

    private static float linearToSrgb(float c) {
        float abs = Math.abs(c);
        float srgb = abs <= 0.0031308F ? abs * 12.92F : (float) (1.055 * Math.pow(abs, 1.0 / 2.4) - 0.055);
        return Math.copySign(srgb, c);
    }

    public record Hsv(float h, float s, float v, float a) {

        public @NotNull Color toColor() {
            return Color.ofHsv(this.h, this.s, this.v, this.a);
        }

    }

    public record Oklab(float l, float a, float b, float alpha) {

        public @NotNull Color toColor() {
            return Color.ofOklab(this.l, this.a, this.b, this.alpha);
        }

        public @NotNull Oklch toOklch() {
            float c = (float) Math.hypot(this.a, this.b);
            float h = (float) Math.toDegrees(Math.atan2(this.b, this.a));
            if (h < 0.0F) {
                h += 360.0F;
            }
            return new Oklch(this.l, c, h, this.alpha);
        }

    }

    public record Oklch(float l, float c, float h, float alpha) {

        public @NotNull Color toColor() {
            return Color.ofOklch(this.l, this.c, this.h, this.alpha);
        }

        public @NotNull Oklab toOklab() {
            double radians = Math.toRadians(this.h);
            return new Oklab(this.l, (float) (this.c * Math.cos(radians)), (float) (this.c * Math.sin(radians)), this.alpha);
        }

    }

}
