package dev.dimasik.client.module.misc;

import com.google.gson.JsonObject;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.SlotClickEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.lwjgl.glfw.GLFW;

public final class ItemScroller extends Module {
   public final SliderSetting delay;
   private AbstractContainerScreen<?> abstractContainerScreen;
   private long time;
   private final EventListener<SlotClickEvent> eventListener;
   private static final String ITEMSCROLLER = "ItemScroller";
   private static final String UPROSCHAET_PEREMESCHENIE_PREDMETOV = "Упрощает перемещение предметов";
   private static final String DELAY = "Задержка";
   private static final float TEXT_12 = 10.0F;
   private static final long TEXT_22 = 100L;
   private static final float TEXT_32 = 10.0F;
   private static final float TEXT_42 = 8.0F;

   @Override
   public void onEnable() {
      this.abstractContainerScreen = null;
      this.time = 0L;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.abstractContainerScreen = null;
      this.time = 0L;
      super.onDisable();
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      float var2 = this.delay.getValue();
      this.delay.setValue(Float.isFinite(var2) && var2 >= 0.0F && var2 <= TEXT_32 ? var2 : TEXT_42);
   }

   private void handleSlotClick(SlotClickEvent var1) {
      if (mc.player != null && mc.gameMode != null && mc.gui.screen() == var1.getAbstractContainerScreen()) {
         long var2 = System.currentTimeMillis();
         if (this.abstractContainerScreen != var1.getAbstractContainerScreen()) {
            this.abstractContainerScreen = var1.getAbstractContainerScreen();
            this.time = var2;
         }

         Slot var4 = var1.getSlot();
         if (mc.isWindowActive() && var4 != null && var4.isActive() && var4.hasItem()) {
            long var5 = mc.getWindow().handle();
            if (GLFW.glfwGetMouseButton(var5, 0) == 1 && GLFW.glfwGetKey(var5, 340) == 1) {
               long var7 = this.delay.getValue().longValue() * TEXT_22;
               if (var2 - this.time >= var7) {
                  var1.run();
                  this.time = var2;
               }
            }
         }
      }
   }

   public ItemScroller() {
      super(ITEMSCROLLER, UPROSCHAET_PEREMESCHENIE_PREDMETOV, Category.MISC);
      this.delay = new SliderSetting(DELAY, 1.0F, 0.0F, TEXT_12).setValue4(1.0F);
      this.eventListener = this::handleSlotClick;
      this.addSettings(this.delay);
   }
}
