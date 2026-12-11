package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;

public class ItemRenderQueue {
   private static final List<ItemStack> itemStackList = new ArrayList<>();

   public static void clear() {
      itemStackList.clear();
   }

   public static ItemStack poll() {
      if (!itemStackList.isEmpty()) {
         ItemStack var0 = itemStackList.getFirst();
         itemStackList.remove(var0);
         return var0;
      } else {
         return Items.AIR.getDefaultInstance();
      }
   }

   public static void add(ItemStack var0) {
      if (!var0.isEmpty() && var0.getUseAnimation() != ItemUseAnimation.BLOCK && var0.getUseAnimation() != ItemUseAnimation.TRIDENT) {
         itemStackList.add(var0);
      }
   }
}
