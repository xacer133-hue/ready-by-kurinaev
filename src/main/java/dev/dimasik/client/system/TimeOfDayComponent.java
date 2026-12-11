package dev.dimasik.client.system;

import dev.dimasik.client.module.misc.ClientSounds;
import net.minecraft.client.Minecraft;

public class TimeOfDayComponent extends SettingComponent<TimeSetting> {
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private boolean enabled;
   private float value9;
   private float value22;
   private float value32;
   private float value42;
   private float value5;
   private float value6;
   private static final float TEXT_110 = 31.0F;
   private static final float TEXT_28 = 9.0F;
   private static final float TEXT_32 = 11.0F;
   private static final float TEXT_42 = 14.0F;
   private static final float TEXT_52 = 90.0F;
   private static final float TEXT_6 = 0.69F;
   private static final float TEXT_7 = 28.0F;
   private static final float TEXT_8 = 3.0F;
   private static final double TEXT_9 = 26.0;
   private static final long TEXT_10 = 6000L;
   private static final float TEXT_11 = 0.5F;
   private static final float TEXT_12 = -0.5F;
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 16.0F;
   private static final float TEXT_15 = 7.0F;
   private static final float TEXT_16 = 8.0F;
   private static final float TEXT_17 = 8.0F;
   private static final float TEXT_18 = 3.0F;
   private static final float TEXT_19 = 26.0F;
   private static final float TEXT_20 = 31.0F;
   private static final double TEXT_21 = 28.0;
   private static final String OBYCHNOE = "Обычное";
   private static final float TEXT_22 = 22.0F;
   private static final double TEXT_23 = 44.0;
   private static final double TEXT_24 = 28.0;
   private static final float TEXT_25 = 0.5F;
   private static final float TEXT_26 = -0.5F;
   private static final double TEXT_27 = 28.0;
   private static final float value7 = (float) Math.PI;
   private static final float value8 = (float) (Math.PI * 2);

   public TimeOfDayComponent(TimeSetting var1) {
      super(var1, TEXT_110);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_28, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_32, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_42, EasingCurves.doubleTransform27);
   }

   @Override
   public void onMouseReleased(float var1, float var2, int var3) {
      if (var3 == 0) {
         this.enabled = false;
      }
   }

   @Override
   public void onValueChanged2() {
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (WorldToScreen.isPointInRect(var1, var2, this.value5, this.value2 + 2.0F, this.value6, TEXT_21)) {
         if (var3 == 1) {
            for (ModuleOption var5 : this.t3.getValue()) {
               if (var5.getText().equals(OBYCHNOE)) {
                  ModuleOption var6 = this.t3.getModuleOption();
                  this.t3.onOptionChanged(var5);
                  this.onModeChanged(var6);
                  return;
               }
            }
         }

         if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, this.value32 - TEXT_22, this.value2 + 2.0F, TEXT_23, TEXT_24)) {
            float var8 = this.animation4.getValue() - (float)Math.floor(this.animation4.getValue());
            this.value22 = var8 - this.angleTo(var1, var2);
            if (this.value22 > TEXT_25) {
               this.value22--;
            }

            if (this.value22 < TEXT_26) {
               this.value22++;
            }

            this.enabled = true;
            this.updateTime(var1, var2);
         } else if (var3 == 0) {
            ModuleOption var7 = this.t3.getModuleOption();
            this.t3.cycleOption(1);
            this.onModeChanged(var7);
         }
      }
   }

   private void onModeChanged(ModuleOption var1) {
      if (this.t3.getModuleOption() != var1) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.MODE);
      }
   }

   private void updateTime(float var1, float var2) {
      this.value9 = this.angleTo(var1, var2) + this.value22;
      this.value9 = this.value9 - (float)Math.floor(this.value9);
      ModuleOption var3 = this.t3.getModuleOption();
      this.t3.setTime(this.value9);
      this.onModeChanged(var3);
   }

   private float angleTo(float var1, float var2) {
      float var3 = (float)Math.atan2(var2 - this.value42, var1 - this.value32);
      return (var3 + value7) / value8;
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.value6 = TEXT_52;
      this.value5 = this.value + this.value3 - this.value6;
      this.value32 = this.value5 + this.value6 * TEXT_6;
      this.value42 = this.value2 + TEXT_7;
      if (this.enabled) {
         this.updateTime(var1, var2);
      }

      boolean var4 = WorldToScreen.isPointInRect(var1, var2, this.value5, this.value2 + TEXT_8, this.value6, TEXT_9);
      this.animation2.setTargetValue(var4 ? 1.0F : 0.0F);
      this.animation3.setTargetValue(this.enabled ? 1.0F : 0.0F);
      Minecraft var5 = Minecraft.getInstance();
      long var6 = var5.level == null ? TEXT_10 : var5.level.getOverworldClockTime();
      float var8 = this.t3.getProgress(var6);
      if (this.enabled) {
         this.animation4.snapTo(this.value9);
      } else {
         float var9 = this.animation4.getValue();

         while (var8 - var9 > TEXT_11) {
            var8--;
         }

         while (var8 - var9 < TEXT_12) {
            var8++;
         }

         this.animation4.setTargetValue(var8);
      }

      float var17 = this.animation4.getValue() - (float)Math.floor(this.animation4.getValue());
      float var10 = Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
      float var11 = Math.clamp(Math.max(var10, this.animation3.getValue()), 0.0F, 1.0F);
      int var12 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var10
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), Translator.translate(this.t3.getName()), this.value, this.value2 + TEXT_13, 13, var12
      );
      String var13 = Translator.translate(this.t3.getModeText());
      float var14 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var13, 12) + TEXT_14;
      float var15 = this.value5 - var14 - TEXT_15;
      int var16 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.MAIN), var10
      );
      RenderContext.drawText(Fonts.getMediumFontPacket(), var13, var15 + TEXT_16, this.value2 + TEXT_17, 12, var16);
      RenderContext.drawShadow(this.value5, this.value2 + TEXT_18, this.value6, TEXT_19, var17, var11);
      this.value4 = TEXT_20;
   }

   @Override
   public boolean mouseClicked2(float var1, float var2, double var3) {
      if (!WorldToScreen.isPointInRect(var1, var2, this.value5, this.value2 + 2.0F, this.value6, TEXT_27)) {
         return false;
      }

      if (var3 == 0.0) {
         return true;
      }

      ModuleOption var5 = this.t3.getModuleOption();
      this.t3.cycleOption(var3 > 0.0 ? -1 : 1);
      this.onModeChanged(var5);
      return true;
   }
}
