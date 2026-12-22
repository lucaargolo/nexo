package dev.lucaargolo.nexo.feature.loot;

import com.mojang.serialization.JsonOps;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.event.LootGenerateEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.role.loot.EntityLootRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.loot.MinecraftLootUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.random.RandomGenerator;

public final class MinecraftLoot extends LootBase {

    private static volatile @Nullable NexoMinecraft activeNexo;

    private static final Map<ResourceKey<LootTable>, MinecraftLoot> WRAPPED_CACHE = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> SUPPRESS_VANILLA_EVENT = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull ResourceKey<LootTable> key;
    private volatile @Nullable LootContextParamSet paramSet;

    private MinecraftLoot(@NotNull NexoMinecraft nexo, @NotNull ResourceKey<LootTable> key, @Nullable LootContextParamSet paramSet) {
        super(() -> null);
        this.nexo = nexo;
        this.key = key;
        this.paramSet = paramSet;
        MinecraftFeature.LOOT.identify(nexo, this, NexoMinecraft.id(key.location()), true);
    }

    public static void init(@NotNull NexoMinecraft nexo) {
        activeNexo = nexo;
    }

    public static @NotNull LootBase register(@NotNull NexoMinecraft nexo, @NotNull LootBase loot) {
        return loot;
    }

    public static @NotNull LootBase wrap(@NotNull NexoMinecraft nexo, @NotNull ResourceKey<LootTable> key, @Nullable LootTable table) {
        Location location = NexoMinecraft.id(key.location());
        LootBase registered = MinecraftFeature.LOOT.lookup(location);
        if (registered != null) {
            return registered;
        }
        LootContextParamSet set = table != null ? table.getParamSet() : null;
        MinecraftLoot wrapped = WRAPPED_CACHE.computeIfAbsent(key, k -> new MinecraftLoot(nexo, k, set));
        if (set != null) {
            wrapped.paramSet = set;
        }
        return wrapped;
    }

    public @NotNull ResourceKey<LootTable> key() {
        return this.key;
    }

    @Override
    public @Nullable Role role() {
        LootContextParamSet set = this.resolveParamSet();
        if (set != null) {
            return uncraftRole(set);
        }
        String path = this.key.location().getPath();
        if (path.startsWith("blocks/")) {
            return new BlockLootRole();
        }
        if (path.startsWith("entities/")) {
            return new EntityLootRole();
        }
        if (path.startsWith("chests/")) {
            return new ContainerLootRole();
        }
        return null;
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        LootContextParamSet set = this.resolveParamSet();
        if (set != null) {
            ResourceLocation id = LootContextParamSets.CODEC.encodeStart(JsonOps.INSTANCE, set)
                    .result()
                    .filter(el -> el.isJsonPrimitive() && el.getAsJsonPrimitive().isString())
                    .map(el -> ResourceLocation.tryParse(el.getAsString()))
                    .orElse(null);
            if (id != null) {
                return List.of(new Tag(NexoMinecraft.id(id)));
            }
        }
        return List.of();
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

    @Override
    public boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(random, "random");

        ServerLevel serverLevel = resolveServerLevel(this.nexo, loot, world);
        if (serverLevel == null) {
            return false;
        }

        LootTable table = serverLevel.getServer().reloadableRegistries().getLootTable(this.key);
        if (table == LootTable.EMPTY) {
            return false;
        }
        this.paramSet = table.getParamSet();

        LootParams params = buildLootParams(serverLevel, table.getParamSet(), loot);
        if (params == null) {
            return false;
        }

        ObjectArrayList<ItemStack> items;
        boolean previousSuppress = SUPPRESS_VANILLA_EVENT.get();
        SUPPRESS_VANILLA_EVENT.set(Boolean.TRUE);
        try {
            items = table.getRandomItems(params, random.nextLong());
        } finally {
            SUPPRESS_VANILLA_EVENT.set(previousSuppress);
        }

        if (items.isEmpty()) {
            return false;
        }

        return insertIntoVaults(this.nexo, loot, items, simulate);
    }

    public static void onVanillaLootGenerated(@NotNull LootTable table, @NotNull LootContext context, @NotNull ObjectArrayList<ItemStack> items) {
        if (SUPPRESS_VANILLA_EVENT.get()) {
            return;
        }
        NexoMinecraft nexo = activeNexo;
        if (nexo == null) {
            return;
        }
        ServerLevel level = context.getLevel();
        Registry<LootTable> registry = level.getServer().reloadableRegistries().get().registryOrThrow(Registries.LOOT_TABLE);
        ResourceKey<LootTable> key = registry.getResourceKey(table).orElse(null);
        if (key == null) {
            return;
        }

        LootBase lootFeature = wrap(nexo, key, table);
        WorldUnit world = nexo.levelToUnit(level);
        Role runtimeRole = extractRole(nexo, level, table.getParamSet(), context);
        ItemListVault dropVault = new ItemListVault(nexo, items);
        VaultProvider provider = singleVaultProvider(ItemUnit.class, "drops", dropVault);
        LootUnit unit = new MinecraftLootUnit(nexo, lootFeature, runtimeRole, world, provider);
        LootUnit result = nexo.emit(new LootGenerateEvent(unit, world, RandomGenerator.getDefault()));
        if (result == null) {
            items.clear();
        }
    }

    public static @NotNull List<ItemStack> generateBlockDrops(
            @NotNull NexoMinecraft nexo,
            @NotNull LootBase loot,
            @NotNull BlockState state,
            @NotNull LootParams.Builder builder
    ) {
        ServerLevel level = builder.getLevel();
        Vec3 origin = builder.getOptionalParameter(LootContextParams.ORIGIN);
        BlockPos blockPos = origin != null ? BlockPos.containing(origin) : BlockPos.ZERO;
        BlockEntity blockEntity = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        Entity entity = builder.getOptionalParameter(LootContextParams.THIS_ENTITY);
        ItemStack tool = builder.getOptionalParameter(LootContextParams.TOOL);

        BlockUnit blockUnit = nexo.blockToUnit(level, blockPos, state, blockEntity);
        EntityUnit entityUnit = entity != null ? nexo.entityToUnit(entity) : null;
        ItemUnit toolUnit = tool != null && !tool.isEmpty() ? nexo.stackToUnit(tool) : null;
        Vector3i pos = new Vector3i(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        BlockLootRole role = new BlockLootRole(blockUnit, pos, entityUnit, toolUnit);

        List<ItemStack> drops = new ArrayList<>();
        ItemListVault vault = new ItemListVault(nexo, drops);
        VaultProvider provider = singleVaultProvider(ItemUnit.class, "drops", vault);
        WorldUnit world = nexo.levelToUnit(level);
        LootUnit lootUnit = world.loot(loot, provider, role);
        if (!lootUnit.generate(RandomGenerator.getDefault())) {
            return List.of();
        }
        drops.removeIf(ItemStack::isEmpty);
        return drops;
    }

    private @Nullable LootContextParamSet resolveParamSet() {
        LootContextParamSet cached = this.paramSet;
        if (cached != null) {
            return cached;
        }
        MinecraftServer server = this.nexo.getServer();
        if (server != null) {
            LootTable table = server.reloadableRegistries().getLootTable(this.key);
            if (table != LootTable.EMPTY) {
                this.paramSet = table.getParamSet();
                return this.paramSet;
            }
        }
        return null;
    }

    private static @Nullable Role uncraftRole(@NotNull LootContextParamSet set) {
        if (set == LootContextParamSets.BLOCK) {
            return new BlockLootRole();
        }
        if (set == LootContextParamSets.ENTITY) {
            return new EntityLootRole();
        }
        if (set == LootContextParamSets.CHEST) {
            return new ContainerLootRole();
        }
        return null;
    }

    private static @Nullable Role extractRole(
            @NotNull NexoMinecraft nexo,
            @NotNull ServerLevel level,
            @NotNull LootContextParamSet set,
            @NotNull LootContext context
    ) {
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        Vector3i pos = origin != null ? new Vector3i((int) Math.floor(origin.x), (int) Math.floor(origin.y), (int) Math.floor(origin.z)) : null;
        Entity thisEntity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);

        if (set == LootContextParamSets.BLOCK) {
            BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
            BlockEntity be = context.getParamOrNull(LootContextParams.BLOCK_ENTITY);
            BlockPos blockPos = pos != null ? new BlockPos(pos.x, pos.y, pos.z) : BlockPos.ZERO;
            BlockUnit blockUnit = state != null ? nexo.blockToUnit(level, blockPos, state, be) : null;
            EntityUnit entityUnit = thisEntity != null ? nexo.entityToUnit(thisEntity) : null;
            ItemUnit toolUnit = tool != null && !tool.isEmpty() ? nexo.stackToUnit(tool) : null;
            return new BlockLootRole(blockUnit, pos, entityUnit, toolUnit);
        }
        if (set == LootContextParamSets.ENTITY) {
            Entity attacker = context.getParamOrNull(LootContextParams.ATTACKING_ENTITY);
            EntityUnit targetUnit = thisEntity != null ? nexo.entityToUnit(thisEntity) : null;
            EntityUnit attackerUnit = attacker != null ? nexo.entityToUnit(attacker) : null;
            ItemUnit weaponUnit = tool != null && !tool.isEmpty() ? nexo.stackToUnit(tool) : null;
            return new EntityLootRole(targetUnit, attackerUnit, weaponUnit);
        }
        if (set == LootContextParamSets.CHEST) {
            EntityUnit openerUnit = thisEntity != null ? nexo.entityToUnit(thisEntity) : null;
            return new ContainerLootRole(pos, openerUnit);
        }
        return null;
    }

    private static @Nullable ServerLevel resolveServerLevel(@NotNull NexoMinecraft nexo, @NotNull LootUnit loot, @Nullable WorldUnit world) {
        if (world instanceof MinecraftWorldUnit mcWorld && mcWorld.get() instanceof ServerLevel sl) {
            return sl;
        }
        Role role = loot.role();
        if (role instanceof BlockLootRole blockRole && blockRole.block() != null && blockRole.block().world() instanceof MinecraftWorldUnit mcWorld && mcWorld.get() instanceof ServerLevel sl) {
            return sl;
        }
        if (role instanceof EntityLootRole entityRole && entityRole.target() != null && entityRole.target().world() instanceof MinecraftWorldUnit mcWorld && mcWorld.get() instanceof ServerLevel sl) {
            return sl;
        }
        if (role instanceof ContainerLootRole containerRole && containerRole.opener() != null && containerRole.opener().world() instanceof MinecraftWorldUnit mcWorld && mcWorld.get() instanceof ServerLevel sl) {
            return sl;
        }
        MinecraftServer server = nexo.getServer();
        return server != null ? server.overworld() : null;
    }

    private static @Nullable LootParams buildLootParams(@NotNull ServerLevel level, @NotNull LootContextParamSet paramSet, @NotNull LootUnit loot) {
        LootParams.Builder builder = new LootParams.Builder(level);
        Role role = loot.role();

        Vec3 origin = null;
        BlockState blockState = null;
        BlockEntity blockEntity = null;
        Entity thisEntity = null;
        Entity attackingEntity = null;
        ItemStack tool = null;

        if (role instanceof BlockLootRole blockRole) {
            if (blockRole.position() != null) {
                origin = new Vec3(blockRole.position().x + 0.5, blockRole.position().y + 0.5, blockRole.position().z + 0.5);
            } else if (blockRole.block() != null && blockRole.block().position() != null) {
                Vector3i p = blockRole.block().position();
                origin = new Vec3(p.x + 0.5, p.y + 0.5, p.z + 0.5);
            }
            if (blockRole.block() instanceof MinecraftBlockUnit mcBlock) {
                blockState = mcBlock.get();
                blockEntity = mcBlock.blockEntity();
            }
            if (blockRole.entity() instanceof MinecraftEntityUnit<?> mcEntity) {
                thisEntity = mcEntity.get();
            }
            if (blockRole.tool() instanceof MinecraftItemUnit mcItem) {
                tool = mcItem.get().copy();
            }
        } else if (role instanceof EntityLootRole entityRole) {
            if (entityRole.target() instanceof MinecraftEntityUnit<?> mcTarget) {
                thisEntity = mcTarget.get();
                origin = thisEntity.position();
            }
            if (entityRole.attacker() instanceof MinecraftEntityUnit<?> mcAttacker) {
                attackingEntity = mcAttacker.get();
            }
            if (entityRole.weapon() instanceof MinecraftItemUnit mcWeapon) {
                tool = mcWeapon.get().copy();
            }
        } else if (role instanceof ContainerLootRole containerRole) {
            if (containerRole.position() != null) {
                origin = new Vec3(containerRole.position().x + 0.5, containerRole.position().y + 0.5, containerRole.position().z + 0.5);
            }
            if (containerRole.opener() instanceof MinecraftEntityUnit<?> mcOpener) {
                thisEntity = mcOpener.get();
            }
        }

        if (origin != null) {
            putIfAllowed(builder, paramSet, LootContextParams.ORIGIN, origin);
        }
        if (blockState != null) {
            putIfAllowed(builder, paramSet, LootContextParams.BLOCK_STATE, blockState);
        }
        if (blockEntity != null) {
            putIfAllowed(builder, paramSet, LootContextParams.BLOCK_ENTITY, blockEntity);
        }
        if (thisEntity != null) {
            putIfAllowed(builder, paramSet, LootContextParams.THIS_ENTITY, thisEntity);
        }
        if (attackingEntity != null) {
            putIfAllowed(builder, paramSet, LootContextParams.ATTACKING_ENTITY, attackingEntity);
            putIfAllowed(builder, paramSet, LootContextParams.DIRECT_ATTACKING_ENTITY, attackingEntity);
            if (attackingEntity instanceof Player player) {
                putIfAllowed(builder, paramSet, LootContextParams.LAST_DAMAGE_PLAYER, player);
            }
        }
        if (tool != null) {
            putIfAllowed(builder, paramSet, LootContextParams.TOOL, tool);
        }

        // Fill sensible defaults for required parameters not explicitly provided.
        for (LootContextParam<?> required : paramSet.getRequired()) {
            if (required == LootContextParams.ORIGIN && origin == null) {
                builder.withParameter(LootContextParams.ORIGIN, Vec3.ZERO);
            } else if (required == LootContextParams.BLOCK_STATE && blockState == null) {
                builder.withParameter(LootContextParams.BLOCK_STATE, Blocks.AIR.defaultBlockState());
            } else if (required == LootContextParams.TOOL && tool == null) {
                builder.withParameter(LootContextParams.TOOL, ItemStack.EMPTY);
            } else if (required == LootContextParams.DAMAGE_SOURCE) {
                builder.withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().generic());
            } else if (required == LootContextParams.THIS_ENTITY && thisEntity == null) {
                return null;
            }
        }

        try {
            return builder.create(paramSet);
        } catch (IllegalArgumentException ignored) {
            return null;
        }
    }

    private static <T> void putIfAllowed(@NotNull LootParams.Builder builder, @NotNull LootContextParamSet set, @NotNull LootContextParam<T> param, @NotNull T value) {
        if (set.getRequired().contains(param)) {
            builder.withParameter(param, value);
        } else if (set.getAllowed().contains(param)) {
            builder.withOptionalParameter(param, value);
        }
    }

    private static boolean insertIntoVaults(@NotNull NexoMinecraft nexo, @NotNull LootUnit loot, @NotNull List<ItemStack> items, boolean simulate) {
        Set<String> keys = loot.vaults(ItemUnit.class);
        if (keys.isEmpty()) {
            return false;
        }
        List<Vault<ItemUnit>> vaults = new ArrayList<>(keys.size());
        for (String key : keys) {
            Vault<ItemUnit> vault = loot.vault(ItemUnit.class, key);
            if (vault != null && vault.canInsert()) {
                vaults.add(vault);
            }
        }
        if (vaults.isEmpty()) {
            return false;
        }

        boolean insertedAny = false;
        for (ItemStack stack : items) {
            if (stack.isEmpty()) {
                continue;
            }
            ItemUnit unit = nexo.stackToUnit(stack.copy());
            int remaining = stack.getCount();
            for (Vault<ItemUnit> vault : vaults) {
                if (remaining <= 0) {
                    break;
                }
                int inserted = vault.insert(unit, remaining, simulate);
                if (inserted > 0) {
                    insertedAny = true;
                    remaining -= inserted;
                }
            }
        }
        return insertedAny;
    }

    private static <U extends Unit<?>> @NotNull VaultProvider singleVaultProvider(@NotNull Class<U> type, @NotNull String key, @NotNull Vault<U> vault) {
        return new VaultProvider() {
            @Override
            public @NotNull <T extends Unit<?>> Set<String> vaults(@NotNull Class<T> requested) {
                return requested == type ? Set.of(key) : Set.of();
            }

            @Override
            @SuppressWarnings("unchecked")
            public @Nullable <T extends Unit<?>> Vault<T> vault(@NotNull Class<T> requested, @NotNull String requestedKey) {
                if (requested == type && key.equals(requestedKey)) {
                    return (Vault<T>) vault;
                }
                return null;
            }
        };
    }

    private static final class ItemListVault implements Vault.Slotted<ItemUnit> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull List<ItemStack> stacks;
        private final @NotNull ItemUnit empty;

        private ItemListVault(@NotNull NexoMinecraft nexo, @NotNull List<ItemStack> stacks) {
            this.nexo = nexo;
            this.stacks = stacks;
            this.empty = nexo.stackToUnit(ItemStack.EMPTY);
        }

        @Override
        public int slots() {
            return this.stacks.size();
        }

        @Override
        public @NotNull ItemUnit get(int slot) {
            ItemStack stack = this.stacks.get(slot);
            return stack.isEmpty() ? this.empty : this.nexo.stackToUnit(stack);
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            ItemStack previous = this.stacks.get(slot);
            ItemStack replacement = value instanceof MinecraftItemUnit mcItem ? mcItem.get().copy() : ItemStack.EMPTY;
            this.stacks.set(slot, replacement);
            return previous.isEmpty() ? this.empty : this.nexo.stackToUnit(previous);
        }

        @Override
        public int insert(@NotNull ItemUnit value, int max, boolean simulate) {
            if (max < 0) {
                throw new IllegalArgumentException("Insertion amount cannot be negative");
            }
            if (max == 0 || Objects.equals(value, this.empty) || !(value instanceof MinecraftItemUnit mcItem)) {
                return 0;
            }
            int inserted = Vault.Slotted.super.insert(value, max, simulate);
            int remaining = max - inserted;
            if (remaining > 0) {
                int maxStack = Math.min(this.maxStackAmount(), value.maxAmount());
                while (remaining > 0) {
                    int amount = Math.min(remaining, maxStack);
                    if (amount <= 0) {
                        break;
                    }
                    if (!simulate) {
                        ItemStack copy = mcItem.get().copy();
                        copy.setCount(amount);
                        this.stacks.add(copy);
                    }
                    inserted += amount;
                    remaining -= amount;
                }
            }
            return inserted;
        }

        @Override
        public @NotNull ItemUnit empty() {
            return this.empty;
        }

        @Override
        public int maxStackAmount() {
            return 64;
        }

    }

}
