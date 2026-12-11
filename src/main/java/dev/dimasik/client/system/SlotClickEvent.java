package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;

public class SlotClickEvent implements EventMarker {
   private final AbstractContainerScreen<?> abstractContainerScreen;
   private final Slot slot;
   private final Runnable runnable;

   @Generated
   public Slot getSlot() {
      return this.slot;
   }

   @Generated
   public AbstractContainerScreen<?> getAbstractContainerScreen() {
      return this.abstractContainerScreen;
   }

   @Generated
   public SlotClickEvent(AbstractContainerScreen<?> var1, Slot var2, Runnable var3) {
      this.abstractContainerScreen = var1;
      this.slot = var2;
      this.runnable = var3;
   }

   public void run() {
      this.runnable.run();
   }
}
