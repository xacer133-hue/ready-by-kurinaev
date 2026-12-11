package dev.dimasik.client.system;

import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.ItemStack;

public class ArmorHud extends TotemHandler {
   private static final String ARMOR = "Броня";

   @Override
   public boolean shouldPlaceAnchor() {
      if (!this.autoTotem.getProverki().isOptionEnabled(ARMOR)) {
         return false;
      }

      for (ItemStack var2 : InventoryUtil.getArmor(mc.player)) {
         if (var2.getItem() instanceof AirItem) {
            return true;
         }
      }

      return false;
   }
}
