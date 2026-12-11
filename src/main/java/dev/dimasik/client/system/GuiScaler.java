package dev.dimasik.client.system;

import lombok.Generated;

public final class GuiScaler {
   private static final double TEXT_1 = 255.0;
   private static final float TEXT_2 = 0.74F;
   private static final float TEXT_3 = 6.5F;
   private static final float TEXT_4 = 1.35F;
   private static final float TEXT_5 = 1.05F;
   private static final float TEXT_6 = 0.75F;
   private static final float TEXT_7 = 0.2F;
   private static final float TEXT_8 = 14.0F;
   private static final float TEXT_9 = 185.0F;
   private static final float TEXT_10 = 1.05F;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private GuiScaler() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   private static int applyAlpha(int var0, int var1, int var2, int var3, float var4) {
      return ColorHelper.packArgb(var0, var1, var2, var3 * Math.clamp(var4, 0.0F, 1.0F));
   }

   public static void drawBackground(float var0, float var1) {
      RenderContext.drawRoundedRect(0.0F, 0.0F, var0, var1, 0.0F, applyAlpha(ThemeColor.WINDOW_BACKGROUND, 1.0F, 38));
   }

   private static int getThemedColor(ThemeColor var0, float var1) {
      int var2 = ThemeManager.getThemeColor2(var0);
      return ColorHelper.packArgb(
         ColorHelper.getRed(var2),
         ColorHelper.getGreen(var2),
         ColorHelper.getBlue(var2),
         ColorHelper.getAlpha(var2) * Math.clamp(var1, 0.0F, 1.0F)
      );
   }

   public static void renderWheel(
      PotionWheelRenderer var0, float var1, float var2, float var3, float var4, float var5, float var6, boolean var7, float var8, float var9, float var10
   ) {
      int var11 = ColorHelper.packArgb(232, 116, 134, TEXT_1);
      int var12 = ColorHelper.lerpColor(
         var7 ? applyAlpha(220, 227, 239, 185, var8) : applyAlpha(225, 216, 220, 188, var8), applyAlpha(244, 220, 225, 210, var8), var9
      );
      int var13 = ColorHelper.lerpColor(
         var7 ? getThemedColor(ThemeColor.OUTLINE, var8) : applyAlpha(199, 119, 133, 52, var8), ColorHelper.withAlpha(var11, TEXT_2 * var8), var9
      );
      int var14 = ColorHelper.lerpColor(
         var7 ? getThemedColor(ThemeColor.WINDOW_BACKGROUND, var8) : applyAlpha(18, 14, 18, 178, var8), applyAlpha(126, 48, 64, 174, var8), var9
      );
      float var15 = TEXT_3 * var10;
      float var16 = TEXT_4 * var10;
      float var17 = TEXT_5 * var10;
      var0.renderCircle(var1, var2, var3, var4, var5, var6, var15, var16, var12);
      var0.renderWheel(var1, var2, Math.max(0.0F, var3 - var17), var4 + var17, var5, var6, var15 - TEXT_6 * var10, var16 + TEXT_7 * var10, var13);
      var0.renderWheel(var1, var2, var3, var4, var5, var6, var15, var16, var14);
   }

   public static void drawHandle(float var0, float var1, float var2, float var3, float var4) {
      RenderContext.drawRoundedRectColored(
         var0 - var2, var1 - var2, var2 * 2.0F, var2 * 2.0F, TEXT_8, var2, ColorHelper.packArgb(220, 227, 239, TEXT_9 * var4)
      );
      RenderContext.drawRoundedRect(var0 - var2, var1 - var2, var2 * 2.0F, var2 * 2.0F, var2, getThemedColor(ThemeColor.WINDOW_BACKGROUND, var4));
      RenderContext.drawRoundedRect(var0 - var2, var1 - var2, var2 * 2.0F, var2 * 2.0F, TEXT_10 * var3, var2, getThemedColor(ThemeColor.OUTLINE, var4));
   }

   private static int applyAlpha(ThemeColor var0, float var1, int var2) {
      int var3 = ThemeManager.getThemeColor2(var0);
      return ColorHelper.packArgb(
         ColorHelper.getRed(var3), ColorHelper.getGreen(var3), ColorHelper.getBlue(var3), var2 * Math.clamp(var1, 0.0F, 1.0F)
      );
   }
}
