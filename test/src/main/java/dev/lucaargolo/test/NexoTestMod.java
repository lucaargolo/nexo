package dev.lucaargolo.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.FeatureRegisteredEvent;
import dev.lucaargolo.nexo.api.event.PlayerBlockInteractEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.ItemData;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.fluid.SimpleFluid;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItemCategory;
import dev.lucaargolo.nexo.api.feature.world.BiomeBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.LanguageResource;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.feature.TestCauldronScreen;
import dev.lucaargolo.test.feature.TestInventoryScreen;
import dev.lucaargolo.test.feature.TestScreen;
import dev.lucaargolo.test.util.TestTankFluidVault;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;

import static java.util.Objects.requireNonNull;

public class NexoTestMod {

    public static final String MOD_ID = "nexo_test";

    public NexoTestMod(@NotNull Nexo nexo) {
        nexo.registerResource(Resource.Type.FONT, id("fonts/fira_mono"));
        nexo.registerResource(Resource.Type.FONT, id("fonts/source_sans_3_regular"));
        nexo.registerResource(Resource.Type.FONT, id("fonts/source_serif_4_regular"));
        LanguageResource runtimeLanguage = nexo.registerResource(
                Resource.Type.LANGUAGE,
                id("languages/en_us.json"),
                "{\"text.nexo_test.programmatic\":\"Programmatic language\"}".getBytes(StandardCharsets.UTF_8)
        );
        runtimeLanguage.entry("text.nexo_test.programmatic", "[i]Direct language entry[/i]");
        if (!"[i]Direct language entry[/i]".equals(nexo.language().translate("text.nexo_test.programmatic"))) {
            throw new IllegalStateException("LanguageResource direct entry failed");
        }
        for (String path : List.of("en_us.json", "lang/es_es.json", "language/fr.json", "languages/de_de.json")) {
            requireNonNull(
                    nexo.getResource(Resource.Type.LANGUAGE, id(path)),
                    "Missing language resource " + path
            );
        }
        nexo.registerResource(Resource.Type.IMAGE, id("test_block_jpeg"));
        nexo.registerResource(Resource.Type.IMAGE, id("test_block_webp"));
        nexo.registerResource(Resource.Type.IMAGE, id("test_block_translucent"));
        ItemCategoryBase category = nexo.registerFeature(new SimpleItemCategory(), NexoTestMod.id("test"));
        ItemCategoryBase invalidCategory = new SimpleItemCategory();
        Feature.Identity registeredIdentity = category.identity();
        Feature.Identity copiedIdentity = new Feature.Identity() {
            @Override
            public @NotNull Nexo nexo() {
                return registeredIdentity.nexo();
            }

            @Override
            public @NotNull Location location() {
                return registeredIdentity.location();
            }
        };
        boolean copiedIdentityRejected = false;
        try {
            invalidCategory.identify(nexo, copiedIdentity);
        } catch (IllegalStateException ignored) {
            copiedIdentityRejected = true;
        }
        if (!copiedIdentityRejected) {
            throw new IllegalStateException("Copied feature identity was accepted");
        }
        boolean reusedIdentityRejected = false;
        try {
            invalidCategory.identify(nexo, registeredIdentity);
        } catch (IllegalStateException ignored) {
            reusedIdentityRejected = true;
        }
        if (!reusedIdentityRejected) {
            throw new IllegalStateException("Registered feature identity was reused");
        }
        nexo.registerFeature(invalidCategory, NexoTestMod.id("identity_validation"));

        TestScreen testScreen = nexo.registerFeature(new TestScreen(), NexoTestMod.id("test_screen"));
        ScreenUnit<Text> testScreenUnit = requireNonNull(nexo.unit(testScreen), "Missing test screen unit");
        if (testScreenUnit.feature() != testScreen) {
            throw new IllegalStateException("Screen unit did not retain its registered feature");
        }

        TestInventoryScreen testInventoryScreen = nexo.registerFeature(new TestInventoryScreen(), NexoTestMod.id("test_inventory_screen"));
        ScreenUnit<Text> testInventoryScreenUnit = requireNonNull(nexo.unit(testInventoryScreen), "Missing test inventory screen unit");
        if (testInventoryScreenUnit.feature() != testInventoryScreen) {
            throw new IllegalStateException("Screen unit did not retain its registered feature");
        }

        TestCauldronScreen testCauldronScreen = nexo.registerFeature(new TestCauldronScreen(), NexoTestMod.id("test_cauldron_screen"));
        ScreenUnit<Text> testCauldronScreenUnit = requireNonNull(nexo.unit(testCauldronScreen), "Missing test cauldron screen unit");
        if (testCauldronScreenUnit.feature() != testCauldronScreen) {
            throw new IllegalStateException("Screen unit did not retain its registered feature");
        }

        nexo.on(PlayerBlockInteractEvent.class, event -> {
            BlockUnit block = event.block();
            if (block.feature().location().path().endsWith("cauldron")) {
                if (event.player().side().isServer()) {
                    testCauldronScreenUnit.open(event.player(), block);
                }
                return false;
            }
            return true;
        });

        Location fluidLocation = id("test_fluid");
        FluidBase fluid = nexo.registerFeature(new SimpleFluid(fluidLocation, 0xFF00FF), fluidLocation);
        BlockTest.register(nexo, category, testScreen, testInventoryScreen);
        PacketTest.register(nexo, category);
        WorldTest.register(nexo);
        EntityTest.register(nexo);
        CommandTest.register(nexo);

        // API round trips: events, mod lookup, resource loading, data-backed resource registration, biomes, fluids.
        AtomicBoolean eventReceived = new AtomicBoolean();
        Predicate<FeatureRegisteredEvent> listener = event -> {
            eventReceived.set(true);
            return true;
        };
        nexo.on(FeatureRegisteredEvent.class, listener);
        nexo.emit(new FeatureRegisteredEvent(category));
        nexo.off(FeatureRegisteredEvent.class, listener);
        if (!eventReceived.get()) {
            throw new IllegalStateException("FeatureRegisteredEvent was not delivered to listeners");
        }
        if (nexo.getMod(MOD_ID) == null) {
            throw new IllegalStateException("getMod failed for the test mod");
        }
        byte[] png = requireNonNull(nexo.loadResource(id("test_block.png")), "Missing test_block.png resource");
        nexo.registerResource(Resource.Type.IMAGE, id("test_block_registered.png"), png);
        if (nexo.getResource(Resource.Type.IMAGE, id("test_block_registered.png")) == null) {
            throw new IllegalStateException("registerResource/getResource round trip failed");
        }
        BiomeBase biome = nexo.registerFeature(new BiomeBase() {}, id("test_biome"));
        if (nexo.getFeature(Feature.Type.BIOME, id("test_biome")) != biome) {
            throw new IllegalStateException("Biome feature round trip failed");
        }
        nexo.on(FeatureRegisteredEvent.class, event -> {
            if (event.value().location().equals(fluidLocation) && event.value() instanceof BlockBase block) {
                if (nexo.getFeature(Feature.Type.BLOCK, event.value().location()) != block) {
                    throw new IllegalStateException("Fluid block feature round trip failed");
                }
                BlockUnit unit = requireNonNull(nexo.unit(block), "Missing fluid block unit");
                DataBase.Constrained<Integer> level = findConstrained(block.initialData(), "level");
                requireNonNull(level, "Fluid block level was not exposed as initial data");
                if (!Integer.valueOf(0).equals(unit.getData(level))) {
                    throw new IllegalStateException("Fluid block did not start as a source");
                }
            }
            return true;
        });
        if (nexo.getFeature(Feature.Type.FLUID, fluidLocation) != fluid) {
            throw new IllegalStateException("Fluid feature round trip failed");
        }
        FluidUnit full = nexo.unit(fluid);
        int fluidDivisor = full.divisor();
        if ((fluidDivisor != 1000 && fluidDivisor != 81000) || full.amount() != fluidDivisor || full.maxAmount() != Integer.MAX_VALUE) {
            throw new IllegalStateException("Fluid unit did not use the platform fluid divisor");
        }
        FluidUnit bottle = full.decrement(full.amount() - 250, full.divisor());
        if (full.amount() != fluidDivisor || bottle.divisor() != fluidDivisor || bottle.amount() != 250) {
            throw new IllegalStateException("Fluid unit mutation did not retain native quantities");
        }
        FluidUnit restored = bottle.increment(full.amount() - bottle.amount(), bottle.divisor());
        if (restored.amount() != fluidDivisor) {
            throw new IllegalStateException("Fluid unit increment did not restore the full fluid amount");
        }
        FluidUnit empty = bottle.decrement(bottle.amount(), bottle.divisor());
        if (empty.amount() != 0 || empty.divisor() != fluidDivisor) {
            throw new IllegalStateException("Fluid unit did not produce an empty native fluid");
        }
        int tankCapacity = bottle.amount() * 3;
        TestTankFluidVault tank = new TestTankFluidVault(bottle, tankCapacity);
        if (tank.maxStackAmount() != tankCapacity || tank.maxStackAmount(0) != tankCapacity || tank.maxStackAmount(0, bottle) != tankCapacity) {
            throw new IllegalStateException("Test tank capacity was not configured");
        }
        if (tank.insert(bottle, bottle.amount(), false) != bottle.amount()) {
            throw new IllegalStateException("Test tank fluid insertion failed");
        }
        FluidUnit storedFluid = tank.get(0);
        if (storedFluid.divisor() != fluidDivisor || storedFluid.amount() != bottle.amount()) {
            throw new IllegalStateException("Test tank did not retain its native fluid amount");
        }
        if (tank.insert(bottle, bottle.amount(), false) != bottle.amount() || tank.get(0).amount() != bottle.amount() * 2) {
            throw new IllegalStateException("Test tank did not combine native fluid amounts");
        }
        if (tank.extract(bottle, bottle.amount(), false) != bottle.amount() || tank.get(0).amount() != bottle.amount()) {
            throw new IllegalStateException("Test tank fluid extraction failed");
        }
        if (tank.remove(0).amount() != bottle.amount() || !tank.isEmpty()) {
            throw new IllegalStateException("Test tank fluid removal failed");
        }
        requireNonNull(
                nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")),
                "Vanilla water fluid was not indexed"
        );

        // Vanilla-backed features must expose their native blockstate properties and data components as initial data.
        BlockBase campfire = requireNonNull(
                nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "campfire")),
                "Vanilla campfire block was not indexed"
        );
        DataBase.Constrained<Boolean> lit = findConstrained(campfire.initialData(), "lit");
        requireNonNull(lit, "Campfire lit state was not exposed as initial data");
        DataBase.Constrained<Boolean> signalFire = findConstrained(campfire.initialData(), "signal_fire");
        requireNonNull(signalFire, "Campfire signal_fire state was not exposed as initial data");
        BlockUnit campfireUnit = requireNonNull(nexo.unit(campfire), "Missing campfire unit");
        if (!Boolean.TRUE.equals(campfireUnit.getData(lit)) || !Boolean.FALSE.equals(campfireUnit.getData(signalFire))) {
            throw new IllegalStateException("Campfire blockstate initial data mismatch");
        }
        campfireUnit = campfireUnit.setData(lit, Boolean.FALSE);
        if (!Boolean.FALSE.equals(campfireUnit.getData(lit))) {
            throw new IllegalStateException("Campfire blockstate initial data write failed");
        }
        ItemBase apple = requireNonNull(
                nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "apple")),
                "Vanilla apple item was not indexed"
        );
        DataBase<Integer> maxStackSize = findData(apple.initialData(), "max_stack_size");
        requireNonNull(maxStackSize, "Apple max_stack_size component was not exposed as initial data");
        ItemUnit appleUnit = requireNonNull(nexo.unit(apple), "Missing apple unit");
        if (!Integer.valueOf(64).equals(appleUnit.getData(maxStackSize))) {
            throw new IllegalStateException("Apple max_stack_size initial data mismatch");
        }
        ItemUnit appleStack = nexo.unit(apple, 3);
        if (appleStack.amount() != 3) {
            throw new IllegalStateException("Item unit amount mismatch");
        }
        try {
            appleStack.increment(1, 3);
            throw new IllegalStateException("Item unit accepted a fractional increment");
        } catch (IllegalArgumentException ignored) {
        }
        try {
            appleStack.decrement(1, 3);
            throw new IllegalStateException("Item unit accepted a fractional decrement");
        } catch (IllegalArgumentException ignored) {
        }
        ItemData itemData = nexo.registerFeature(new ItemData(nexo), id("test_item_data"));
        if (itemData.deserialize(itemData.serialize(appleStack)).amount() != 3) {
            throw new IllegalStateException("Item unit amount round trip failed");
        }

        // Right clicking a redstone lamp cycles its lit blockstate instead of the vanilla interaction.
        nexo.on(PlayerBlockInteractEvent.class, event -> {
            BlockUnit block = event.value();
            if (!block.feature().location().equals(Location.of("minecraft", "redstone_lamp"))) {
                return true;
            }
            DataBase.Constrained<Boolean> lampLit = findConstrained(block.feature().initialData(), "lit");
            requireNonNull(lampLit, "Redstone lamp lit state was not exposed as initial data");
            block.withData(lampLit, lampLit::cycle);
            return false;
        });
    }

    private static <T extends Comparable<T>> @Nullable DataBase.Constrained<T> findConstrained(@NotNull List<@NotNull DataBase<?>> data, @NotNull String name) {
        for (DataBase<?> entry : data) {
            if (entry instanceof DataBase.Constrained<?> constrained && constrained.name().equals(name)) {
                Class<DataBase.Constrained<T>> clazz = Nexo.type(DataBase.Constrained.class);
                return clazz.cast(constrained);
            }
        }
        return null;
    }

    private static <D> @Nullable DataBase<D> findData(@NotNull List<@NotNull DataBase<?>> data, @NotNull String pathSuffix) {
        for (DataBase<?> entry : data) {
            if (entry.location().path().endsWith(pathSuffix)) {
                Class<DataBase<D>> clazz = Nexo.type(DataBase.class);
                return clazz.cast(entry);
            }
        }
        return null;
    }

    public static Location id(String path) {
        return Location.of(MOD_ID, path);
    }
}
