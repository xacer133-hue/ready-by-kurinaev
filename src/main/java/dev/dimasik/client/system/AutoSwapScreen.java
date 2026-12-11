package dev.dimasik.client.system;

import dev.dimasik.client.module.combat.AutoSwap;
import dev.dimasik.client.ui.screen.Screen_5;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;

public final class AutoSwapScreen extends InventoryScreen {
   private final AutoSwap autoSwap;
   private final int count;
   private final Screen_5 screen_5;
   private final int count2;

   public boolean keyReleased(KeyEvent var1) {
      if (var1.key() == this.count2) {
         this.minecraft.gui.setScreen(null);
         return true;
      } else {
         return super.keyReleased(var1);
      }
   }

   protected void slotClicked(Slot var1, int var2, int var3, ContainerInput var4) {
      if (var1 != null
         && var1.container == this.minecraft.player.getInventory()
         && var1.getContainerSlot() >= 0
         && var1.getContainerSlot() < 36
         && var1.hasItem()
         && this.autoSwap.setSlotItem(this.count, var1.getItem())) {
         this.minecraft.gui.setScreen(this.screen_5);
      }
   }

   public AutoSwapScreen(AutoSwap var1, int var2, Screen_5 var3, int var4) {
      super(Minecraft.getInstance().player);
      this.autoSwap = var1;
      this.count = var2;
      this.screen_5 = var3;
      this.count2 = var4;
   }

   public void onClose() {
      this.minecraft.gui.setScreen(this.screen_5);
   }
}
