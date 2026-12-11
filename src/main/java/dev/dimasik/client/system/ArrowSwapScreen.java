package dev.dimasik.client.system;

import dev.dimasik.client.module.combat.ArrowSwap;
import dev.dimasik.client.ui.screen.ArrowPickerScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;

public final class ArrowSwapScreen extends InventoryScreen {
   private final ArrowSwap arrowSwap;
   private final int count;
   private final ArrowPickerScreen arrowPickerScreen;
   private final int count2;

   public ArrowSwapScreen(ArrowSwap var1, int var2, ArrowPickerScreen var3, int var4) {
      super(Minecraft.getInstance().player);
      this.arrowSwap = var1;
      this.count = var2;
      this.arrowPickerScreen = var3;
      this.count2 = var4;
   }

   public void onClose() {
      this.minecraft.gui.setScreen(this.arrowPickerScreen);
   }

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
         && ArrowSwap.isArrow(var1.getItem())) {
         this.arrowSwap.setArrow(this.count, var1.getItem());
         this.minecraft.gui.setScreen(this.arrowPickerScreen);
      }
   }
}
