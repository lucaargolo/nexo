package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.resource.image.Image;
import org.jetbrains.annotations.NotNull;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public final class ImageIoDecoder {

    private ImageIoDecoder() {}

    public static @NotNull BufferedImage read(byte @NotNull [] data) throws IOException {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(data));
        if (image == null) {
            throw new IOException("No ImageIO reader accepted the image");
        }
        return image;
    }

    public static @NotNull Image convertToPng(byte @NotNull [] data) throws IOException {
        BufferedImage source = read(data);
        ByteArrayOutputStream output = new ByteArrayOutputStream(data.length);
        if (!ImageIO.write(source, "PNG", output)) {
            throw new IOException("No PNG ImageIO writer is available");
        }
        return new Image(output.toByteArray());
    }

}
