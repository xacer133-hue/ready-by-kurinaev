package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;

public class ItemFeatureQueue {
   private static final List<HandRenderData> handRenderDataList = new ArrayList<>();

   public static HandRenderData poll() {
      if (!handRenderDataList.isEmpty()) {
         HandRenderData var0 = handRenderDataList.getFirst();
         handRenderDataList.remove(var0);
         return var0;
      } else {
         return new HandRenderData(
            false,
            0.0F,
            Minecraft.getInstance().player,
            InteractionHand.MAIN_HAND,
            false,
            EmbeddedPackInitializer.value3,
            0.0F,
            0.0F,
            0.0F,
            false,
            false,
            false,
            false,
            false,
            false,
            Items.AIR.getDefaultInstance()
         );
      }
   }

   public static void queueHandRender(HandRenderData var0, ItemStack var1) {
      if (!var1.isEmpty() && var1.getUseAnimation() != ItemUseAnimation.BLOCK && var1.getUseAnimation() != ItemUseAnimation.TRIDENT) {
         handRenderDataList.add(var0);
      }
   }

   public static void clear() {
      handRenderDataList.clear();
   }
}
