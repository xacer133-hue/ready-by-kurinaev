package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.ModeSetting;

public class ModeComponent extends SettingComponent<ModeSetting> {
   private final Animation animation2 = new Animation();
   private boolean enabled = false;
   private float value5;
   private long time;
   private static final float TEXT_110 = 22.0F;
   private static final float TEXT_27 = 0.2F;
   private static final double TEXT_32 = 255.0;
   private static final double TEXT_42 = 255.0;
   private static final double TEXT_52 = 255.0;
   private static final double TEXT_6 = 255.0;
   private static final float TEXT_7 = 96.0F;
   private static final float TEXT_8 = 96.0F;
   private static final float TEXT_9 = 6.0F;
   private static final double TEXT_10 = 12.0;
   private static final float TEXT_11 = 88.0F;
   private static final float TEXT_12 = 80.0F;
   private static final float TEXT_13 = 96.0F;
   private static final double TEXT_14 = 96.0;
   private static final float TEXT_15 = 0.016666668F;
   private static final float value22 = 1.0E9F;
   private static final float TEXT_16 = 0.05F;
   private static final float TEXT_17 = 38.0F;
   private static final float TEXT_18 = 80.0F;
   private static final float TEXT_19 = 32.0F;
   private static final float TEXT_20 = 4.0F;
   private static final float TEXT_21 = 4.0F;
   private static final float TEXT_22 = 4.0F;
   private static final float TEXT_23 = 22.0F;
   private static final float TEXT_24 = 96.0F;
   private static final double TEXT_25 = 96.0;
   private static final double TEXT_26 = 20.0;

   @Override
   public void handleKeyInput(int var1) {
      if (var1 == 257) {
         this.enabled = false;
      } else if (var1 == 259 && this.enabled && !this.t3.getValue().isEmpty()) {
         this.t3.setValue(this.t3.getValue().substring(0, this.t3.getValue().length() - 1));
      }
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.animation2.setup(0.0F, 1.0F, TEXT_27, EasingFunctions.easingFunction2, var3);
      int var4 = ColorHelper.lerpColor(
         ColorHelper.packArgb(55, 58, 65, TEXT_32), ColorHelper.packArgb(75, 78, 85, TEXT_42), this.animation2.getValue6()
      );
      int var5 = ColorHelper.lerpColor(
         ColorHelper.packArgb(133, 136, 142, TEXT_52), ColorHelper.packArgb(236, 236, 237, TEXT_6), this.animation2.getValue6()
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.t3.getName()),
         this.value,
         this.value2 + 1.0F,
         13,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      RenderContext.drawRoundedRect(
         this.value + this.value3 - TEXT_7, this.value2, TEXT_8, this.value4, 1.0F, TEXT_9, ColorHelper.packArgb(255, 255, 255, TEXT_10)
      );
      float var6 = this.value + this.value3 - TEXT_11;
      float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.t3.getValue(), 11);
      boolean var8 = var7 > TEXT_12;
      boolean var9 = WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_13, this.value2, TEXT_14, this.value4);
      long var10 = System.nanoTime();
      float var12 = this.time == 0L ? TEXT_15 : Math.clamp((float)(var10 - this.time) / value22, 0.0F, TEXT_16);
      this.time = var10;
      if (!var8 || !var9 && !this.enabled) {
         this.value5 = 0.0F;
      } else {
         this.value5 = this.value5 + var12 * TEXT_17;
      }

      RenderContext.pushClipRect(var6, this.value2, TEXT_18, this.value4);
      if (!var8 || !var9 && !this.enabled) {
         RenderContext.drawText(Fonts.getMediumFontPacket(), this.t3.getValue(), var6, this.value2 + TEXT_22, 11, var5);
      } else {
         float var13 = var7 + TEXT_19;
         float var14 = var6 - this.value5 % var13;
         RenderContext.drawText(Fonts.getMediumFontPacket(), this.t3.getValue(), var14, this.value2 + TEXT_20, 11, var5);
         RenderContext.drawText(Fonts.getMediumFontPacket(), this.t3.getValue(), var14 + var13, this.value2 + TEXT_21, 11, var5);
      }

      RenderContext.popState();
      this.value4 = TEXT_23;
   }

   @Override
   public void incrementValue(String var1, int var2, int var3) {
      if (this.enabled) {
         this.t3.setValue(this.t3.getValue() + var1);
      }
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_24, this.value2, TEXT_25, TEXT_26) && var3 == 0) {
         this.enabled = !this.enabled;
      } else {
         this.enabled = false;
      }
   }

   @Override
   public void onValueChanged2() {
      this.animation2.update(this.enabled);
   }

   public ModeComponent(ModeSetting var1) {
      super(var1, TEXT_110);
   }
}
