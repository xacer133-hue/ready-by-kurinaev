package dev.dimasik.client.system;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;

public class ThemePresetPanel {
   private final ThemeManager manager;
   private String text = "";
   private final boolean enabled = true;
   private static final float TEXT_1 = 15.0F;
   private static final float TEXT_2 = 20.0F;
   private static final double TEXT_3 = 255.0;
   private static final float TEXT_4 = 300.0F;
   private static final float TEXT_5 = 100.0F;
   private static final float TEXT_6 = 10.0F;
   private static final float TEXT_7 = 300.0F;
   private static final float TEXT_8 = 100.0F;
   private static final float TEXT_9 = 10.0F;
   private static final String S = "s";
   private static final float TEXT_10 = 300.0F;
   private static final float TEXT_11 = 30.0F;
   private static final float TEXT_12 = 10.0F;
   private static final float TEXT_13 = 10.0F;
   private static final String SOZDAYTE_SVOY_PRESET = "Создайте свой пресет";
   private static final float TEXT_14 = 12.0F;
   private static final float TEXT_15 = 12.0F;
   private static final double TEXT_16 = 255.0;
   private static final float TEXT_17 = 10.0F;
   private static final float TEXT_18 = 50.0F;
   private static final float TEXT_19 = 230.0F;
   private static final float TEXT_20 = 40.0F;
   private static final float TEXT_21 = 10.0F;
   private static final float TEXT_22 = 10.0F;
   private static final float TEXT_23 = 50.0F;
   private static final float TEXT_24 = 230.0F;
   private static final float TEXT_25 = 40.0F;
   private static final float TEXT_26 = 10.0F;
   private static final float TEXT_27 = 300.0F;
   private static final float TEXT_28 = 50.0F;
   private static final float TEXT_29 = 50.0F;
   private static final float TEXT_30 = 40.0F;
   private static final float TEXT_31 = 40.0F;
   private static final float TEXT_32 = 10.0F;
   private static final float TEXT_33 = 300.0F;
   private static final float TEXT_34 = 50.0F;
   private static final float TEXT_35 = 50.0F;
   private static final float TEXT_36 = 40.0F;
   private static final float TEXT_37 = 40.0F;
   private static final float TEXT_38 = 10.0F;
   private static final String TEXT_39 = "{";
   private static final float TEXT_40 = 22.0F;
   private static final float TEXT_41 = 65.0F;
   private static final long TEXT_42 = 500L;
   private static final long TEXT_43 = 2L;
   private static final String TEXT_44 = "|";
   private static final float TEXT_45 = 40.0F;
   private static final float TEXT_46 = 63.0F;
   private static final String R = "r";
   private static final float TEXT_47 = 300.0F;
   private static final float TEXT_48 = 50.0F;
   private static final float TEXT_49 = 13.0F;
   private static final float TEXT_50 = 65.0F;
   private static final float TEXT_51 = 400.0F;
   private static final float TEXT_52 = 150.0F;
   private static final float TEXT_53 = 252.0F;
   private static final float TEXT_54 = 75.0F;
   private static final float TEXT_55 = 300.0F;
   private static final float TEXT_56 = 30.0F;
   private static final double TEXT_57 = 30.0;
   private static final double TEXT_58 = 30.0;
   private static final float TEXT_59 = 300.0F;
   private static final float TEXT_60 = 50.0F;
   private static final float TEXT_61 = 50.0F;
   private static final double TEXT_62 = 40.0;
   private static final double TEXT_63 = 40.0;

   public boolean isHovering(float var1, float var2, int var3) {
      float var4 = this.manager.getClickGuiScreen().getGuiX();
      float var5 = this.manager.getClickGuiScreen().getGuiY();
      float var6 = var4 + TEXT_51 - TEXT_52;
      float var7 = var5 + TEXT_53 - TEXT_54;
      if (WorldToScreen.isPointInRect(var1, var2, var6 + TEXT_55 - TEXT_56, var7, TEXT_57, TEXT_58)) {
         this.manager.setEnabled(false);
         this.text = "";
         return true;
      }

      if (WorldToScreen.isPointInRect(var1, var2, var6 + TEXT_59 - TEXT_60, var7 + TEXT_61, TEXT_62, TEXT_63)) {
         if (!this.text.trim().isEmpty()) {
            this.manager.getFriend(this.text.trim());
            this.text = "";
            this.manager.setEnabled(false);
         }

         return true;
      } else {
         return true;
      }
   }

   public ThemePresetPanel(ThemeManager var1) {
      this.manager = var1;
   }

   public void renderBackground(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6) {
      RenderContext.drawRoundedRectColored(
         this.manager.getClickGuiScreen().getGuiX(),
         this.manager.getClickGuiScreen().getGuiY(),
         this.manager.getClickGuiScreen().getGuiWidth(),
         this.manager.getClickGuiScreen().getGuiHeight(),
         TEXT_1,
         TEXT_2,
         ColorHelper.packArgb(255, 255, 255, TEXT_3)
      );
      RenderContext.drawRoundedRect(var5, var6, TEXT_4, TEXT_5, TEXT_6, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND));
      RenderContext.drawRoundedRect(var5, var6, TEXT_7, TEXT_8, 1.0F, TEXT_9, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      RenderContext.drawText(
         Fonts.getIconFontPacket(),
         S,
         var5 + TEXT_10 - TEXT_11 + TEXT_12,
         var6 + TEXT_13,
         10,
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(SOZDAYTE_SVOY_PRESET),
         var5 + TEXT_14,
         var6 + TEXT_15,
         14,
         ColorHelper.packArgb(255, 255, 255, TEXT_16)
      );
      RenderContext.drawRoundedRect(var5 + TEXT_17, var6 + TEXT_18, TEXT_19, TEXT_20, TEXT_21, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND));
      RenderContext.drawRoundedRect(
         var5 + TEXT_22, var6 + TEXT_23, TEXT_24, TEXT_25, 1.0F, TEXT_26, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      RenderContext.drawRoundedRect(
         var5 + TEXT_27 - TEXT_28, var6 + TEXT_29, TEXT_30, TEXT_31, TEXT_32, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND)
      );
      RenderContext.drawRoundedRect(
         var5 + TEXT_33 - TEXT_34, var6 + TEXT_35, TEXT_36, TEXT_37, 1.0F, TEXT_38, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      RenderContext.drawText(
         Fonts.getIconFontPacket(), TEXT_39, var5 + TEXT_40, var6 + TEXT_41, 10, ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
      );
      String var7 = this.text + (System.currentTimeMillis() / TEXT_42 % TEXT_43 == 0L ? TEXT_44 : "");
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var7,
         var5 + TEXT_45,
         var6 + TEXT_46,
         12,
         this.text.isEmpty()
            ? ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
            : ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      RenderContext.drawText(
         Fonts.getIconFontPacket(),
         R,
         var5 + TEXT_47 - TEXT_48 + TEXT_49,
         var6 + TEXT_50,
         12,
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
      );
   }

   public boolean appendChar(String var1) {
      if (this.text.codePointCount(0, this.text.length()) >= 32) {
         return true;
      }

      char var2 = var1.charAt(0);
      if (Character.isISOControl(var2)) {
         return false;
      }

      this.text = this.text + var1;
      return true;
   }

   public boolean onKey(KeyEvent var1) {
      switch (var1.key()) {
         case 257:
         case 335:
            if (!this.text.trim().isEmpty()) {
               this.manager.getFriend(this.text.trim());
               this.text = "";
               this.manager.setEnabled(false);
            }

            return true;
         case 259:
            if (!this.text.isEmpty()) {
               this.text = this.text.substring(0, this.text.offsetByCodePoints(this.text.length(), -1));
            }

            return true;
         default:
            return false;
      }
   }
}
