package dev.dimasik.client.system;

import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ItemModelOverride {
   public static ItemStack applyOverride(ItemStack var0) {
      if (var0 == null || var0.isEmpty()) {
         return var0;
      }

      if (!CosmeticsSettings.getEnabled2()) {
         return var0;
      }

      WeaponSkin var1;
      if (var0.is(Items.MACE)) {
         var1 = CosmeticsSettings.getWeaponSkin2();
      } else {
         if (!var0.is(ItemTags.SWORDS)) {
            return var0;
         }

         var1 = CosmeticsSettings.getWeaponSkin3();
      }

      ItemStack var2 = var0.copy();
      var2.set(DataComponents.ITEM_MODEL, var1.getIdentifier());
      return var2;
   }

   private ItemModelOverride() {
   }
}
