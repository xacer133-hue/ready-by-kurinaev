package dev.dimasik.client.system;

import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.SliderSetting;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class SliderComponent extends SettingComponent<SliderSetting> {
   private final TextInputField textInputField = new TextInputField(TextInputField.TextFieldType.NUMBER);
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private boolean enabled;
   private double amount;
   private static final float TEXT_110 = 34.0F;
   private static final float TEXT_210 = 14.0F;
   private static final float TEXT_32 = 12.0F;
   private static final float TEXT_42 = 16.0F;
   private static final float TEXT_52 = 6.0F;
   private static final float TEXT_6 = 18.0F;
   private static final double TEXT_7 = 18.0;
   private static final long TEXT_8 = 800L;
   private static final long TEXT_9 = 400L;
   private static final float TEXT_10 = 12.0F;
   private static final float TEXT_11 = 23.0F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 23.0F;
   private static final float TEXT_14 = 5.0F;
   private static final float TEXT_15 = 12.0F;
   private static final float TEXT_16 = 1.2F;
   private static final float TEXT_17 = 1.8F;
   private static final float TEXT_18 = 4.5F;
   private static final float TEXT_19 = 0.8F;
   private static final float TEXT_20 = 255.0F;
   private static final float TEXT_21 = 0.9F;
   private static final float TEXT_22 = 255.0F;
   private static final float TEXT_23 = 25.5F;
   private static final float TEXT_24 = 34.0F;
   private static final float TEXT_25 = 22.0F;
   private static final double TEXT_26 = 8.0;
   private static final float TEXT_27 = 12.0F;
   private static final float TEXT_28 = 18.0F;
   private static final double TEXT_29 = 18.0;
   private static final float TEXT_30 = 100.0F;

   @Override
   public void incrementValue(String var1, int var2, int var3) {
      this.textInputField.typeText(var1);
   }

   @Override
   public boolean mouseClicked2(float var1, float var2, double var3) {
      if (this.isShiftDown() && WorldToScreen.isPointInRect(var1, var2, this.value, this.value2 + TEXT_28, this.value3, TEXT_29)) {
         this.amount += var3;
         int var5 = (int)this.amount;
         if (var5 == 0) {
            return true;
         }

         this.amount -= var5;
         this.setSliderValue(this.t3.getValue() + this.getRatio2() * var5, false);
         return true;
      } else {
         this.amount = 0.0;
         return false;
      }
   }

   private float getRatio2() {
      if (this.t3.getValue4() > 0.0F) {
         return this.t3.getValue4();
      }

      float var1 = this.t3.getSliderValue() - this.t3.getOffsetX();
      return var1 > 0.0F ? var1 / TEXT_30 : 1.0F;
   }

   @Override
   public void onValueChanged2() {
   }

   private float sliderToValue(float var1, float var2) {
      float var3 = (var2 - var1) / this.value3 * (this.t3.getSliderValue() - this.t3.getOffsetX()) + this.t3.getOffsetX();
      var3 = (float)RotationMath.roundToStep(var3, this.t3.getValue4());
      return Math.clamp(var3, this.t3.getOffsetX(), this.t3.getSliderValue());
   }

   private boolean isShiftDown() {
      long var1 = Minecraft.getInstance().getWindow().handle();
      return GLFW.glfwGetKey(var1, 341) == 1 || GLFW.glfwGetKey(var1, 345) == 1;
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value2 + TEXT_25, this.value3, TEXT_26)) {
         this.enabled = true;
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SLIDER_GRAB);
      }

      String var4 = this.textInputField.getEnabled() ? this.textInputField.getText() : this.t3.getValue() + "";
      this.textInputField.setRunnable(() -> this.setSliderValue(this.textInputField.parseFloatOr(this.t3.getValue()), true));
      this.textInputField
         .handleClick(
            var1,
            var2,
            this.value + this.value3 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 12),
            this.value2,
            RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 12),
            TEXT_27,
            this.t3.getValue() + "",
            var3
         );
   }

   private void setSliderValue(float var1, boolean var2) {
      float var3 = this.t3.getValue();
      if (var2) {
         this.t3.setValue2(var1);
      } else {
         this.t3.setValue(var1);
      }

      if (!var2 && Float.compare(var3, this.t3.getValue()) != 0) {
         ClientSounds.playEntry(ClientSounds.ClientSoundEntry.SLIDER, this.getRatio());
      }
   }

   public SliderComponent(SliderSetting var1) {
      super(var1, TEXT_110);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_210, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_32, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_42, EasingCurves.doubleTransform27);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_52, EasingCurves.doubleTransform6);
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      if (this.enabled) {
         this.setSliderValue(this.sliderToValue(this.value, var1), false);
      }

      boolean var4 = WorldToScreen.isPointInRect(var1, var2, this.value, this.value2 + TEXT_6, this.value3, TEXT_7);
      this.animation5.setTargetValue(this.getRatio());
      this.animation2.setTargetValue(!var4 && !this.textInputField.getEnabled() ? 0.0F : 1.0F);
      this.animation3.setTargetValue(this.enabled ? 1.0F : 0.0F);
      this.animation4.setTargetValue(this.textInputField.getEnabled() && System.currentTimeMillis() % TEXT_8 <= TEXT_9 ? 1.0F : 0.0F);
      float var5 = Math.clamp(this.animation5.getValue(), 0.0F, 1.0F);
      float var6 = this.animation2.getValue();
      float var7 = this.animation3.getValue();
      float var8 = Math.clamp(Math.max(var6, var7), 0.0F, 1.0F);
      String var9 = this.textInputField.getEnabled() ? this.textInputField.getText() : this.t3.getValue() + "";
      int var10 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var6
      );
      int var11 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var8
      );
      int var12 = ThemeManager.getThemeColor2(ThemeColor.BACKGROUND);
      RenderContext.drawText(Fonts.getMediumFontPacket(), Translator.translate(this.t3.getName()), this.value, this.value2, 13, var10);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var9,
         this.value + this.value3 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, 12),
         this.value2,
         12,
         var11
      );
      RenderContext.drawRoundedRect(
         this.value
            + this.value3
            - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, 12)
            + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, 12),
         this.value2,
         1.0F,
         TEXT_10,
         0.0F,
         ColorHelper.withAlpha(var11, this.animation4.getValue())
      );
      RenderContext.drawRoundedRect(this.value, this.value2 + TEXT_11, this.value3, TEXT_12, 2.0F, var12);
      RenderContext.drawRoundedRect(
         this.value, this.value2 + TEXT_13, this.value3 * var5, TEXT_14, 2.0F, ThemeManager.getThemeColor2(ThemeColor.MAIN)
      );
      float var13 = TEXT_15 + var6 * TEXT_16 + var7 * TEXT_17;
      float var14 = TEXT_18 + var6 * TEXT_19;
      float var15 = this.value + this.value3 * var5 - var13 / 2.0F;
      int var16 = ColorHelper.lerpColor(
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.CIRCLE), ThemeManager.getAlpha(ThemeColor.CIRCLE) / TEXT_20 * TEXT_21
         ),
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.CIRCLE), ThemeManager.getAlpha(ThemeColor.CIRCLE) / TEXT_22
         ),
         var8
      );
      RenderContext.drawRoundedRect(var15, this.value2 + TEXT_23 - var13 / 2.0F, var13, var13, var14, var16);
      this.value4 = TEXT_24;
   }

   @Override
   public void handleKeyInput(int var1) {
      this.textInputField.onKeyInput(var1);
   }

   @Override
   public void onKeyReleased(int var1) {
      this.textInputField.handleKey(var1);
   }

   private float getRatio() {
      float var1 = this.t3.getSliderValue() - this.t3.getOffsetX();
      return var1 == 0.0F ? 0.0F : (this.t3.getValue() - this.t3.getOffsetX()) / var1;
   }

   @Override
   public void onMouseReleased(float var1, float var2, int var3) {
      if (this.enabled) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SLIDER_RELEASE);
      }

      this.enabled = false;
   }
}
