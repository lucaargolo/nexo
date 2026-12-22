package dev.lucaargolo.nexo.mixin.loot;

import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LootTable.class)
public abstract class LootTableMixin {

    @Inject(method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootContext;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;", at = @At("RETURN"))
    private void nexo$onLootGenerated(LootContext context, CallbackInfoReturnable<ObjectArrayList<ItemStack>> cir) {
        MinecraftLoot.onVanillaLootGenerated((LootTable) (Object) this, context, cir.getReturnValue());
    }

}
