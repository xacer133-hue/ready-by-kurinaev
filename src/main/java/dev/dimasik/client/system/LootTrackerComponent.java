package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.LootTracker;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.gui.screens.ChatScreen;

public class LootTrackerComponent extends HudElementBase implements HudElement {
   private final SliderSetting sliderSetting;
   private final SettingsPopup loottracker;
   private boolean enabled;
   private final EventListener<Render2DEvent> eventListener = this::onRender2D;
   private static final String LOOTTRACKER = "LootTracker";
   private static final String LOOTTRACKER2 = "LootTracker";
   private static final String SIZE = "Размер";
   private static final String TEXT_1 = "%.2fx";

   @Override
   public void render() {
      this.loottracker.resetToggles();
   }

   @Override
   public float getScaledWidth() {
      return this.getValue3();
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!this.isLootTrackerEnabled()) {
         return false;
      } else if (var3 == 1
         && this.getScaledWidth() > 0.0F
         && this.getScaledValue() > 0.0F
         && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
         this.loottracker.updatePosition(var1, var2, this.getScaledWidth());
         return true;
      } else {
         return this.loottracker.onMouseClicked(var1, var2, var3);
      }
   }

   public LootTrackerComponent(SliderSetting var1) {
      super(LOOTTRACKER, 0.0F, 0.0F, 0.0F, 0.0F);
      this.sliderSetting = var1;
      this.loottracker = new SettingsPopup(LOOTTRACKER2, SIZE, var1, var0 -> String.format(Locale.US, TEXT_1, var0));
   }

   public boolean isVisible3() {
      return this.enabled && (this.value != 0.0F || this.value2 != 0.0F);
   }

   @Generated
   public SliderSetting getSliderSetting() {
      return this.sliderSetting;
   }

   @Generated
   public SettingsPopup getLoottracker() {
      return this.loottracker;
   }

   private boolean isLootTrackerEnabled() {
      try {
         LootTracker var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getLootTracker();
         return var1 != null && var1.isEnabled();
      } catch (Throwable var2) {
         return false;
      }
   }

   private void onRender2D(Render2DEvent var1) {
      if (!(mc.gui.screen() instanceof ChatScreen) || !this.isLootTrackerEnabled()) {
         this.loottracker.resetToggles();
      }
   }

   @Override
   public void render20() {
      this.loottracker.reset();
   }

   public void updateBounds(float var1, float var2, float var3, float var4) {
      if (!this.enabled && this.value == 0.0F && this.value2 == 0.0F) {
         this.value = var1;
         this.value2 = var2;
         this.enabled = true;
      }

      if (var3 > 0.0F && var4 > 0.0F) {
         this.setValue3(var3);
         this.setValue4(var4);
      } else if (!(mc.gui.screen() instanceof ChatScreen)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      }
   }

   @Override
   public float getScaledValue() {
      return this.getValue4();
   }
}
