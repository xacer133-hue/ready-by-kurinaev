package dev.dimasik.mixin;

import dev.dimasik.client.system.GlobalStateCache;
import dev.dimasik.client.system.EmbeddedPackState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.IsUsingItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(IsUsingItem.class)
public class IsUsingItemMixin {
   @Inject(method = "get", at = @At("RETURN"), cancellable = true)
   private void hmiSwapProperty(ItemStack var1, ClientLevel var2, LivingEntity var3, int var4, ItemDisplayContext var5, CallbackInfoReturnable<Boolean> var6) {
      if (EmbeddedPackState.isSwingAnimationEnabled()) {
         if (var3 != null && var3.getUseItem() == var1) {
            String var7 = var1.getItem().toString();
            if (GlobalStateCache.map6.containsKey(var7)) {
               var6.setReturnValue(GlobalStateCache.map6.get(var7));
            }
         }
      }
   }
}
