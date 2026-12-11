package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.Optimization;
import java.util.Locale;
import net.minecraft.client.gui.screens.ChatScreen;

public class ProfilerHud extends HudElementBase {
   private final EventListener<Render2DEvent> eventListener = this::render;
   private static final String PROFILER = "Profiler";
   private static final float TEXT_1 = 40.0F;
   private static final float TEXT_2 = 190.0F;
   private static final float TEXT_3 = 210.0F;
   private static final float TEXT_4 = 78.0F;
   private static final String PROFAYLER = "Профайлер";
   private static final String HUD_1F_MS = "HUD %.1f ms";
   private static final float TEXT_5 = 218.0F;
   private static final float TEXT_6 = 96.0F;
   private static final float TEXT_7 = 78.0F;
   private static final float TEXT_8 = 12.0F;
   private static final String U = "U";
   private static final float TEXT_9 = 10.0F;
   private static final float TEXT_10 = 8.0F;
   private static final float TEXT_11 = 32.0F;
   private static final float TEXT_12 = 7.0F;
   private static final float TEXT_13 = 118.0F;
   private static final float TEXT_14 = 8.0F;
   private static final float TEXT_15 = 14.0F;
   private static final float TEXT_16 = 12.0F;
   private static final float TEXT_17 = 8.0F;
   private static final float TEXT_18 = 12.0F;
   private static final float TEXT_19 = 30.0F;
   private static final float TEXT_20 = 24.0F;
   private static final float TEXT_21 = 22.0F;
   private static final float TEXT_22 = 12.0F;
   private static final float TEXT_23 = 56.0F;
   private static final float TEXT_24 = 108.0F;
   private static final float TEXT_25 = 56.0F;
   private static final float TEXT_26 = 14.0F;
   private static final float TEXT_27 = 11.0F;
   private static final float TEXT_28 = 56.0F;
   private static final float TEXT_29 = 12.0F;
   private static final float TEXT_30 = 74.0F;
   private static final float TEXT_31 = 14.0F;
   private static final float TEXT_32 = 11.0F;
   private static final float TEXT_33 = 74.0F;
   private static final float TEXT_34 = 6.0F;
   private static final float TEXT_35 = 0.55F;
   private static final float TEXT_36 = 8.0F;
   private static final float TEXT_37 = 3.0F;
   private static final float TEXT_38 = 6.0F;
   private static final float TEXT_39 = 3.0F;
   private static final float TEXT_40 = 6.0F;
   private static final float TEXT_41 = 1.4F;
   private static final float TEXT_42 = 1.6F;
   private static final float TEXT_43 = 1.2F;
   private static final float TEXT_44 = 0.6F;
   private static final String OPT_OFF = "OPT off";
   private static final String OPT = "OPT on";

   private String getOptimizationLabel() {
      try {
         Optimization var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getOptimization();
         return var1 != null && var1.isEnabled() ? OPT : OPT_OFF;
      } catch (Throwable var2) {
         return "";
      }
   }

   public ProfilerHud() {
      super(PROFILER, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
   }

   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(PROFAYLER)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         TickTimeTracker var2 = TickTimeTracker.getTickTimeTracker();
         boolean var3 = mc.gui.screen() instanceof ChatScreen;
         float[] var4 = var2.getSamples();
         String var5 = var2.getFps() + "";
         String var6 = Math.round(var2.getTps()) + "";
         String var7 = var2.getPing() + "";
         String var8 = String.format(Locale.ROOT, HUD_1F_MS, var2.getValue());
         String var9 = var2.countEntities() + "";
         String var10 = "" + var2.getUsedMemory() + var2.getMaxHeap();
         String var11 = var3 ? "" + var2.getCount5() + var2.getCount6() : "";
         float var12 = TEXT_5;
         float var13 = var3 ? TEXT_6 : TEXT_7;
         float var14 = this.getValue();
         float var15 = this.getLayoutY();
         this.drawBackground();
         Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

         try {
            Render2D.drawRect(var14, var15 - 1.0F, var12, var13, TEXT_8);
            Render2D.drawText(Fonts.getIconFontPacket(), U, var14 + TEXT_9, var15 + TEXT_10, 16, GuiShapeBatcher.getMainColor(11));
            Render2D.drawText(
               Fonts.getMediumFontPacket(), var5, var14 + TEXT_11, var15 + TEXT_12, 14, ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var6,
               var14 + TEXT_13,
               var15 + TEXT_14,
               12,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var7,
               var14 + var12 - TEXT_15 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var7, TEXT_16, 0.0F),
               var15 + TEXT_17,
               12,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
            this.render(var14 + TEXT_18, var15 + TEXT_19, var12 - TEXT_20, TEXT_21, var4);
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var8,
               var14 + TEXT_22,
               var15 + TEXT_23,
               11,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var9,
               var14 + TEXT_24,
               var15 + TEXT_25,
               11,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var10,
               var14 + var12 - TEXT_26 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10, TEXT_27, 0.0F),
               var15 + TEXT_28,
               11,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
            if (var3) {
               String var16 = this.getOptimizationLabel();
               Render2D.drawText(
                  Fonts.getMediumFontPacket(),
                  var11,
                  var14 + TEXT_29,
                  var15 + TEXT_30,
                  11,
                  ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
               );
               Render2D.drawText(
                  Fonts.getMediumFontPacket(),
                  var16,
                  var14 + var12 - TEXT_31 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var16, TEXT_32, 0.0F),
                  var15 + TEXT_33,
                  11,
                  ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
               );
            }
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            this.endBatch();
         }

         this.setValue3(var12);
         this.setValue4(var13);
      }
   }

   private void render(float var1, float var2, float var3, float var4, float[] var5) {
      Render2D.drawRoundedRect4(
         var1, var2, var3, var4, TEXT_34, ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND_TWO), TEXT_35)
      );
      if (var5.length >= 2) {
         float var6 = TEXT_36;

         for (float var10 : var5) {
            var6 = Math.max(var6, var10);
         }

         float var14 = var3 / Math.max(1, var5.length - 1);
         int var15 = GuiShapeBatcher.getMainColor(11);

         for (int var16 = 1; var16 < var5.length; var16++) {
            float var17 = var1 + (var16 - 1) * var14;
            float var11 = var1 + var16 * var14;
            float var12 = var2 + var4 - TEXT_37 - var5[var16 - 1] / var6 * (var4 - TEXT_38);
            float var13 = var2 + var4 - TEXT_39 - var5[var16] / var6 * (var4 - TEXT_40);
            Render2D.drawRoundedRect4(
               var17, Math.min(var12, var13), Math.max(TEXT_41, var11 - var17), Math.max(TEXT_42, Math.abs(var13 - var12) + TEXT_43), TEXT_44, var15
            );
         }
      }
   }
}
