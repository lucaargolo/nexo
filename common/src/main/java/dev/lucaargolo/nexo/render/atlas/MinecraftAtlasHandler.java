package dev.lucaargolo.nexo.render.atlas;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.platform.NativeImage;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.render.MinecraftRenderLayer;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceMetadata;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import net.minecraft.util.Unit;
import java.io.InputStream;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

@SideExclusive(Side.CLIENT)
public final class MinecraftAtlasHandler implements PreparableReloadListener {

    public static final Location BLOCK_ATLAS = Location.of("minecraft", "textures/atlas/blocks.png");
    public static final Location ENTITY_ATLAS = Location.of("nexo", "textures/atlas/entity.png");
    public static final Location SCREEN_ATLAS = Location.of("minecraft", "textures/atlas/gui.png");

    private final Map<Location, List<Material<?>>> atlasRegistry = new ConcurrentHashMap<>();
    private final Map<Location, List<Material<?>>> atlasEmbeddedRegistry = new ConcurrentHashMap<>();
    private final Map<Integer, Location> colorSprites = new ConcurrentHashMap<>();
    private final Map<Location, Location> atlasLookup = new LinkedHashMap<>();

    /* Encoded data is retained for future reloads; NativeImages belong to their DynamicTexture. */
    private final Map<Location, byte[]> imagesToRegister = new LinkedHashMap<>();

    private final NexoMinecraft nexo;

    public MinecraftAtlasHandler(NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull CompletableFuture<Void> reload(
            @NotNull PreparationBarrier barrier,
            @NotNull ResourceManager resourceManager,
            @NotNull ProfilerFiller preparationsProfiler,
            @NotNull ProfilerFiller reloadProfiler,
            @NotNull Executor backgroundExecutor,
            @NotNull Executor gameExecutor
    ) {
        this.nexo.clearResourceCache();
        TextureManager manager = Minecraft.getInstance().getTextureManager();
        imagesToRegister.forEach((location, data) -> {
            Image reloaded = Image.load(this.nexo, location);
            registerTexture(manager, location, reloaded != null ? reloaded.data() : data);
        });

        Set<Location> atlasesLocations = Sets.union(atlasRegistry.keySet(), atlasEmbeddedRegistry.keySet());
        List<CompletableFuture<Void>> reloads = new ArrayList<>();

        for (Location atlasLocation : atlasesLocations) {
            AbstractTexture texture = manager.getTexture(NexoMinecraft.rl(atlasLocation), MissingTextureAtlasSprite.getTexture());

            if (texture == MissingTextureAtlasSprite.getTexture()) {
                ResourceLocation rl = NexoMinecraft.rl(atlasLocation);
                TextureAtlas atlas = new TextureAtlas(rl);
                manager.register(rl, atlas);

                CompletableFuture<Void> loader = SpriteLoader.create(atlas)
                        .loadAndStitch(resourceManager, atlas.location(), 0, backgroundExecutor)
                        .thenCompose(SpriteLoader.Preparations::waitForUpload)
                        .thenCompose(barrier::wait)
                        .thenAcceptAsync(atlas::upload, gameExecutor);

                reloads.add(loader);
            }
        }
        if (reloads.isEmpty()) {
            return barrier.wait(Unit.INSTANCE).thenRun(() -> {});
        }
        return CompletableFuture.allOf(reloads.toArray(CompletableFuture[]::new));
    }

    public void register(Location atlas, Material<?> material) {
        Pair<Location, ?> textureData = material.texture();
        if (textureData == null) {
            if (BLOCK_ATLAS.equals(atlas)) {
                int abgr = material.color().abgr();
                this.colorSprites.putIfAbsent(abgr, colorSpriteLocation(abgr));
            }
            return;
        }
        Object data = textureData.right();
        if (data instanceof Location || isImageResource(data)) {
            atlasRegistry.computeIfAbsent(atlas, k -> new CopyOnWriteArrayList<>()).add(material);
        } else if (data instanceof byte[]) {
            atlasEmbeddedRegistry.computeIfAbsent(atlas, k -> new CopyOnWriteArrayList<>()).add(material);
        }
    }

    public void register(Resource<Image> resource) {
        imagesToRegister.put(resource.location(), resource.value().data());
    }

    public @Nullable Location findAtlas(@NotNull Location texture) {
        return atlasLookup.get(texture.withoutExtension());
    }

    public @NotNull List<SpriteContents> getSpriteContents(@NotNull Location atlas) {
        List<SpriteContents> list = new ArrayList<>();

        if (BLOCK_ATLAS.equals(atlas)) {
            NativeImage white = new NativeImage(16, 16, false);
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    white.setPixelRGBA(x, y, 0xFFFFFFFF);
                }
            }
            list.add(new SpriteContents(NexoMinecraft.rl(Location.of("nexo", "white")), new FrameSize(16, 16), white, ResourceMetadata.EMPTY));
            for (Map.Entry<Integer, Location> entry : this.colorSprites.entrySet()) {
                int abgr = entry.getKey();
                NativeImage swatch = new NativeImage(16, 16, false);
                for (int y = 0; y < 16; y++) {
                    for (int x = 0; x < 16; x++) {
                        swatch.setPixelRGBA(x, y, abgr);
                    }
                }
                list.add(new SpriteContents(NexoMinecraft.rl(entry.getValue()), new FrameSize(16, 16), swatch, ResourceMetadata.EMPTY));
            }
        }

        for (Material<?> material : atlasRegistry.getOrDefault(atlas, List.of())) {
            Pair<Location, ?> texture = material.texture();
            if (texture == null || !(texture.right() instanceof Location || isImageResource(texture.right()))) {
                continue;
            }
            Location location = texture.left();
            ResourceLocation id = NexoMinecraft.rl(location.withoutExtension());
            NativeImage image = null;
            try {
                Resource<Image> resource = nexo.getResource(Resource.Type.IMAGE, location);
                byte[] data = resource != null ? resource.data() : null;
                if (data == null && isImageResource(texture.right())) {
                    data = ((Resource<?>) texture.right()).data();
                }
                if (data != null) {
                    byte[] pngData = toPngBytes(data);
                    try (InputStream in = new ByteArrayInputStream(pngData)) {
                        image = NativeImage.read(in);
                    }
                    classify(nexo, material, image);
                    FrameSize dimensions = new FrameSize(image.getWidth(), image.getHeight());
                    SpriteContents spriteContents = new SpriteContents(id, dimensions, image, ResourceMetadata.EMPTY);
                    list.add(spriteContents);
                    image = null;
                    NexoMinecraft.LOGGER.debug("Injected {} at {}", spriteContents, id);
                }
            } catch (Exception e) {
                NexoMinecraft.LOGGER.error("Failed to load Nexo atlas sprite '{}'", location, e);
            } finally {
                if (image != null) {
                    image.close();
                }
            }
        }

        for (Material<?> material : atlasEmbeddedRegistry.getOrDefault(atlas, List.of())) {
            Pair<Location, ?> texture = material.texture();
            if (texture == null || !(texture.right() instanceof byte[] data)) {
                continue;
            }
            ResourceLocation id = NexoMinecraft.rl(texture.left().withoutExtension());
            NativeImage image = null;
            try {
                byte[] pngData = toPngBytes(data);
                try (InputStream in = new ByteArrayInputStream(pngData)) {
                    image = NativeImage.read(in);
                }
                classify(nexo, material, image);
                FrameSize dimensions = new FrameSize(image.getWidth(), image.getHeight());
                list.add(new SpriteContents(id, dimensions, image, ResourceMetadata.EMPTY));
                image = null;
            } catch (IOException e) {
                NexoMinecraft.LOGGER.error("Failed to load embedded Nexo atlas sprite '{}'", id, e);
            } finally {
                if (image != null) {
                    image.close();
                }
            }
        }

        return list;
    }

    public void onAtlasStitched(@NotNull TextureAtlas atlas, @NotNull SpriteLoader.Preparations preparations) {
        Location atlasLocation = Location.of(atlas.location().getNamespace(), atlas.location().getPath());
        for (ResourceLocation texture : preparations.regions().keySet()) {
            atlasLookup.putIfAbsent(Location.of(texture.getNamespace(), texture.getPath()), atlasLocation);
        }
    }

    public static @NotNull Location colorSpriteLocation(@NotNull Color color) {
        return colorSpriteLocation(color.abgr());
    }

    public static @NotNull Location colorSpriteLocation(int abgr) {
        return Location.of("nexo", String.format("particle_color/%08x", abgr));
    }

    private static void registerTexture(@NotNull TextureManager manager, @NotNull Location location, byte @NotNull [] data) {
        NativeImage image = null;
        DynamicTexture texture = null;
        boolean textureOwnsImage = false;
        try {
            image = NativeImage.read(new ByteArrayInputStream(data));
            texture = new DynamicTexture(image);
            textureOwnsImage = true;
            ResourceLocation id = NexoMinecraft.rl(location);
            manager.release(id);
            manager.register(id, texture);
            texture = null;
        } catch (IOException e) {
            NexoMinecraft.LOGGER.error("Failed to load Nexo image '{}'", location, e);
        } catch (RuntimeException e) {
            NexoMinecraft.LOGGER.error("Failed to register Nexo image '{}'", location, e);
        } finally {
            if (texture != null) {
                texture.close();
            } else if (image != null && !textureOwnsImage) {
                image.close();
            }
        }
    }

    private static void classify(@NotNull NexoMinecraft nexo, Material<?> material, NativeImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        var layers = nexo.minecraft().renderLayers();
        Key<Key.RenderLayer> inferred = Objects.requireNonNull(layers.solid());
        scan:
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int alpha = image.getLuminanceOrAlpha(x, y) & 0xFF;

                if (alpha > 0 && alpha < 255) {
                    inferred = Objects.requireNonNull(layers.translucent());
                    break scan;
                } else if (alpha == 0) {
                    inferred = Objects.requireNonNull(layers.cutout());
                }
            }
        }

        Key<Key.RenderLayer> current = material.layer();
        if (current != null && !MinecraftRenderLayer.isKnown(nexo, current)) {
            return;
        }
        if (MinecraftRenderLayer.rank(nexo, inferred) > MinecraftRenderLayer.rank(nexo, MinecraftRenderLayer.resolve(nexo, material))) {
            material.withLayer(inferred);
        }
    }

    private static byte @NotNull [] toPngBytes(byte @NotNull [] data) throws IOException {
        if (data.length >= 8 && data[0] == (byte) 0x89 && data[1] == 0x50 && data[2] == 0x4E && data[3] == 0x47) {
            return data;
        }
        BufferedImage decoded = ImageIO.read(new ByteArrayInputStream(data));
        if (decoded == null) {
            throw new IOException("Unsupported embedded image format (" + data.length + " bytes)");
        }
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            ImageIO.write(decoded, "png", out);
            return out.toByteArray();
        }
    }

    private static boolean isImageResource(@Nullable Object data) {
        return data instanceof Resource<?> resource && Resource.Type.IMAGE.isInstance(resource);
    }

}
