package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.ClickGui;
import dev.dimasik.client.module.render.Hud;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.joml.Matrix4f;
import org.joml.Vector4i;

public final class GuiShapeBatcher {
   private static final List<GuiShapeBatcher.RoundedRectCommand> roundedRectCommandList = new ArrayList<>();
   private static final float TEXT_1 = 8.0F;
   private static final float TEXT_2 = 8.0F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_4 = 18.0F;
   private static final float TEXT_5 = 22.0F;
   private static final double TEXT_6 = 255.0;
   private static final float TEXT_7 = 8.0F;
   private static final float TEXT_8 = 8.0F;
   private static final float TEXT_9 = 0.5F;
   private static final float TEXT_10 = 14.0F;
   private static final float TEXT_11 = 1.6F;
   private static final float TEXT_12 = 22.0F;
   private static final double TEXT_13 = 255.0;
   private static final float TEXT_14 = 8.0F;
   private static final float TEXT_15 = 8.0F;
   private static final float TEXT_16 = 16.0F;
   private static final float TEXT_17 = 1.2F;
   private static final float TEXT_18 = 0.55F;
   private static final float TEXT_19 = 22.0F;
   private static final double TEXT_20 = 255.0;
   private static final float TEXT_21 = 8.0F;
   private static final float TEXT_22 = 8.0F;
   private static final float TEXT_23 = 8.0F;
   private static final float TEXT_24 = 8.0F;
   private static final float TEXT_25 = 4.0F;
   private static final float TEXT_26 = 4.0F;
   private static final float TEXT_27 = 0.01F;
   private static final float TEXT_28 = 255.0F;
   private static final float TEXT_29 = 165.0F;
   private static final float TEXT_30 = 130.0F;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void clear() {
      roundedRectCommandList.clear();
   }

   public static void drawShadow3(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && !(RenderContext.getValue() <= 0.0F)) {
         ClickGui var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui();
         if (var5 != null && var5.isBlurEnabled()) {
            roundedRectCommandList.add(
               new GuiShapeBatcher.RoundedRectCommand(
                  var0, var1, var2, var3, var4, new Matrix4f(RenderContext.getMatrix()), RenderContext.getValue()
               )
            );
         }
      }
   }

   public static void flushRoundedRects() {
      if (!roundedRectCommandList.isEmpty()) {
         Matrix4f var0 = new Matrix4f(RenderContext.getMatrix());
         float var1 = RenderContext.getValue();

         try {
            if (!roundedRectCommandList.isEmpty()) {
               for (GuiShapeBatcher.RoundedRectCommand var3 : roundedRectCommandList) {
                  RenderContext.setMatrix(var3.matrix);
                  RenderContext.setValue(var3.alpha);
                  drawClickGuiRect(var3.x, var3.y, var3.w, var3.h, var3.round);
               }

               roundedRectCommandList.clear();
            }
         } finally {
            RenderContext.setMatrix(var0);
            RenderContext.setValue(var1);
         }
      }
   }

   public static int getMainColor(int var0) {
      return ThemeManager.getThemeColor2(ThemeColor.MAIN);
   }

   public static void drawClickGuiRect(float var0, float var1, float var2, float var3, float var4) {
      try {
         ClickGui var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui();
         if (var5 == null) {
            return;
         }

         var5.renderScrollbar(var0, var1, var2, var3, var4);
      } catch (Throwable var6) {
      }
   }

   public static void drawPanel(float var0, float var1, float var2, float var3, float var4, boolean var5) {
      int var6 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND);
      if (var5) {
         Render2D.drawRoundedRect4(var0, var1, var2, var3, var4, var6);
         draw(var0, var1, var2, var3, var4);
      } else {
         RenderContext.drawRoundedRect(var0, var1, var2, var3, var4, var6);
         drawClickGuiRect(var0, var1, var2, var3, var4);
      }
   }

   public static boolean isGlassEnabled() {
      try {
         Hud var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud();
         return var0 != null && var0.getSteklo().getValue();
      } catch (Throwable var1) {
         return false;
      }
   }

   public static void drawShadow2(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 < TEXT_14) && !(var3 < TEXT_15)) {
         RenderContext.drawRoundedRect5(
            var0,
            var1,
            var2,
            var3,
            Math.max(TEXT_16, var4 * TEXT_17),
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.SHADOW), TEXT_18)
         );
         RenderContext.drawRoundedRectColored(var0, var1, var2, var3, TEXT_19, var4, ColorHelper.packArgb(255, 255, 255, TEXT_20));
         RenderContext.drawRect(var0, var1, var2, var3, var4, getItemColors(ThemeColor.BACKGROUND));
         RenderContext.drawRoundedRect(var0, var1, var2, var3, 1.0F, var4, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      }
   }

   public static Vector4i getItemColors(ThemeColor var0) {
      return getThemeColors(var0, 185, 165);
   }

   @Generated
   private GuiShapeBatcher() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void drawWindow(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 < TEXT_21) && !(var3 < TEXT_22)) {
         RenderContext.drawRect(var0, var1, var2, var3, var4, getThemeColors(ThemeColor.BACKGROUND, 160, 135));
         RenderContext.drawRoundedRect(var0, var1, var2, var3, 1.0F, var4, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      }
   }

   public static void drawWindowShadow(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 < TEXT_7) && !(var3 < TEXT_8)) {
         int var5 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW), TEXT_9);
         RenderContext.drawRoundedRect5(var0, var1, var2, var3, Math.max(TEXT_10, var4 * TEXT_11), var5);
         RenderContext.drawRoundedRectColored(var0, var1, var2, var3, TEXT_12, var4, ColorHelper.packArgb(255, 255, 255, TEXT_13));
         RenderContext.drawRect(var0, var1, var2, var3, var4, getItemColors(ThemeColor.WINDOW_BACKGROUND));
         drawClickGuiRect(var0, var1, var2, var3, var4);
      }
   }

   public static void drawShadow(float var0, float var1, float var2, float var3, float var4, float var5) {
      if (!(var2 < TEXT_25) && !(var3 < TEXT_26) && !(var5 <= TEXT_27)) {
         float var6 = RenderContext.getValue() / TEXT_28 * Math.clamp(var5, 0.0F, 1.0F);
         int var7 = ThemeManager.getThemeColor2(ThemeColor.SELECTED);
         int var8 = ColorHelper.getRed(var7);
         int var9 = ColorHelper.getGreen(var7);
         int var10 = ColorHelper.getBlue(var7);
         int var11 = ColorHelper.packArgb(Math.min(255, var8 + 14), Math.min(255, var9 + 14), Math.min(255, var10 + 14), (int)(TEXT_29 * var6));
         int var12 = ColorHelper.packArgb(var8, var9, var10, (int)(TEXT_30 * var6));
         RenderContext.drawRect(var0, var1, var2, var3, var4, new Vector4i(var11, var11, var12, var12));
      }
   }

   public static void drawWindow2(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 < TEXT_23) && !(var3 < TEXT_24)) {
         if (isGlassEnabled()) {
            RenderContext.drawRect(var0, var1, var2, var3, var4, getItemColors(ThemeColor.WINDOW_BACKGROUND));
            RenderContext.drawRoundedRect(var0, var1, var2, var3, 1.0F, var4, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
         } else {
            RenderContext.drawRoundedRect(var0, var1, var2, var3, var4, ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND));
         }
      }
   }

   private static Vector4i getThemeColors(ThemeColor var0, int var1, int var2) {
      int var3 = ThemeManager.getThemeColor2(var0);
      int var4 = ColorHelper.getRed(var3);
      int var5 = ColorHelper.getGreen(var3);
      int var6 = ColorHelper.getBlue(var3);
      int var7 = ColorHelper.packArgb(Math.min(255, var4 + 12), Math.min(255, var5 + 12), Math.min(255, var6 + 12), var1);
      int var8 = ColorHelper.packArgb(var4, var5, var6, var2);
      return new Vector4i(var7, var7, var8, var8);
   }

   private static void draw(float var0, float var1, float var2, float var3, float var4) {
      drawShadow3(var0, var1, var2, var3, var4);
   }

   public static void drawShadow(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 < TEXT_1) && !(var3 < TEXT_2)) {
         int var5 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW), TEXT_3);
         Render2D.drawRoundedRect(var0, var1, var2, var3, TEXT_4, var5);
         Render2D.drawRoundedRect(var0, var1, var2, var3, TEXT_5, var4, ColorHelper.packArgb(255, 255, 255, TEXT_6));
         Render2D.drawRect(var0, var1, var2, var3, var4, getItemColors(ThemeColor.WINDOW_BACKGROUND));
         draw(var0, var1, var2, var3, var4);
      }
   }

   private record RoundedRectCommand(float x, float y, float w, float h, float round, Matrix4f matrix, float alpha) {
      public float getH() {
         return this.h;
      }

      public float getW() {
         return this.w;
      }
   }
}
