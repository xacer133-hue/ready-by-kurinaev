package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector4i;

public class ThemePresetList {
   private static final float TEXT_1 = 420.0F;
   private static final float TEXT_2 = 360.0F;
   private static final float TEXT_3 = 122.0F;
   private static final float TEXT_4 = 56.0F;
   private static final float TEXT_5 = 10.0F;
   private static final float TEXT_6 = 10.0F;
   private static final int TEXT_7 = 3;
   private final ThemeManager manager;
   private final CategoryAnimation animation;
   private final Map<String, CategoryAnimation> map;
   private float value;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 210.0F;
   private static final float TEXT_10 = 180.0F;
   private static final float TEXT_11 = 15.0F;
   private static final float TEXT_12 = 20.0F;
   private static final double TEXT_13 = 255.0;
   private static final float TEXT_14 = 420.0F;
   private static final float TEXT_15 = 360.0F;
   private static final float TEXT_16 = 12.0F;
   private static final float TEXT_17 = 420.0F;
   private static final float TEXT_18 = 360.0F;
   private static final float TEXT_19 = 12.0F;
   private static final String GOTOVYE_TEMY = "Готовые темы";
   private static final float TEXT_20 = 14.0F;
   private static final float TEXT_21 = 14.0F;
   private static final double TEXT_22 = 255.0;
   private static final String VYBERI_STYLE_I = "Выбери стиль и примени";
   private static final float TEXT_23 = 14.0F;
   private static final float TEXT_24 = 34.0F;
   private static final float TEXT_25 = 420.0F;
   private static final float TEXT_26 = 34.0F;
   private static final float TEXT_27 = 10.0F;
   private static final float TEXT_28 = 24.0F;
   private static final float TEXT_29 = 10.0F;
   private static final String S = "s";
   private static final float TEXT_30 = 12.0F;
   private static final float TEXT_31 = 10.0F;
   private static final float TEXT_32 = 24.0F;
   private static final float TEXT_33 = 24.0F;
   private static final float TEXT_34 = 8.0F;
   private static final String S2 = "s";
   private static final float TEXT_35 = 14.0F;
   private static final float TEXT_36 = 58.0F;
   private static final float TEXT_37 = 288.0F;
   private static final float TEXT_38 = 396.0F;
   private static final float TEXT_39 = 12.0F;
   private static final float TEXT_40 = 20.0F;
   private static final float TEXT_41 = 132.0F;
   private static final float TEXT_42 = 66.0F;
   private static final double TEXT_43 = 122.0;
   private static final double TEXT_44 = 56.0;
   private static final float TEXT_45 = 10.0F;
   private static final float TEXT_46 = 16.0F;
   private static final float TEXT_47 = 122.0F;
   private static final float TEXT_48 = 56.0F;
   private static final float TEXT_49 = 10.0F;
   private static final float TEXT_50 = 0.01F;
   private static final float TEXT_51 = 0.08F;
   private static final float TEXT_52 = 0.65F;
   private static final float TEXT_53 = 0.25F;
   private static final float TEXT_54 = 122.0F;
   private static final float TEXT_55 = 56.0F;
   private static final float TEXT_56 = 10.0F;
   private static final float TEXT_57 = 10.0F;
   private static final float TEXT_58 = 34.0F;
   private static final double TEXT_59 = 255.0;
   private static final float TEXT_60 = 66.0F;
   private static final float TEXT_61 = 10.0F;
   private static final float TEXT_62 = 10.0F;
   private static final float TEXT_63 = 36.0F;
   private static final float TEXT_64 = 16.0F;
   private static final float TEXT_65 = 4.0F;
   private static final float TEXT_66 = 0.22F;
   private static final float TEXT_67 = 0.66F;
   private static final float TEXT_68 = 0.44F;
   private static final float TEXT_69 = 16.0F;
   private static final float TEXT_70 = 16.0F;
   private static final float TEXT_71 = 4.0F;
   private static final float TEXT_72 = 12.0F;
   private static final float TEXT_73 = 6.0F;
   private static final float TEXT_74 = 16.0F;
   private static final float TEXT_75 = 16.0F;
   private static final float TEXT_76 = 4.0F;
   private static final float TEXT_77 = 20.0F;
   private static final float TEXT_78 = 66.0F;
   private static final float TEXT_79 = 12.0F;
   private static final float TEXT_80 = 12.0F;
   private static final float TEXT_81 = 210.0F;
   private static final float TEXT_82 = 180.0F;
   private static final float TEXT_83 = 420.0F;
   private static final float TEXT_84 = 34.0F;
   private static final float TEXT_85 = 10.0F;
   private static final double TEXT_86 = 24.0;
   private static final double TEXT_87 = 24.0;
   private static final float TEXT_88 = 14.0F;
   private static final float TEXT_89 = 58.0F;
   private static final float TEXT_90 = 288.0F;
   private static final double TEXT_91 = 396.0;
   private static final double TEXT_92 = 420.0;
   private static final double TEXT_93 = 360.0;
   private static final float TEXT_94 = 20.0F;
   private static final float TEXT_95 = 66.0F;
   private static final float TEXT_96 = 12.0F;
   private static final float TEXT_97 = 20.0F;
   private static final float TEXT_98 = 132.0F;
   private static final float TEXT_99 = 66.0F;
   private static final double TEXT_100 = 122.0;
   private static final double TEXT_101 = 56.0;
   private static final float TEXT_102 = 210.0F;
   private static final float TEXT_103 = 180.0F;
   private static final double TEXT_104 = 420.0;
   private static final double TEXT_105 = 360.0;
   private static final float TEXT_106 = 288.0F;
   private static final float TEXT_107 = 42.0F;
   private static final float TEXT_108 = 14.0F;

   private CategoryAnimation getAnimation(String var1) {
      return this.map.computeIfAbsent(var1, var0 -> new CategoryAnimation(0.0F, TEXT_108, EasingCurves.doubleTransform6));
   }

   public void render(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.manager.getClickGuiScreen().getGuiX();
      float var6 = this.manager.getClickGuiScreen().getGuiY();
      float var7 = var5 + this.manager.getClickGuiScreen().getGuiWidth() / 2.0F - TEXT_9;
      float var8 = var6 + this.manager.getClickGuiScreen().getGuiHeight() / 2.0F - TEXT_10;
      RenderContext.drawRoundedRectColored(
         this.manager.getClickGuiScreen().getGuiX(),
         this.manager.getClickGuiScreen().getGuiY(),
         this.manager.getClickGuiScreen().getGuiWidth(),
         this.manager.getClickGuiScreen().getGuiHeight(),
         TEXT_11,
         TEXT_12,
         ColorHelper.packArgb(255, 255, 255, TEXT_13)
      );
      RenderContext.drawRoundedRect(
         var7, var8, TEXT_14, TEXT_15, TEXT_16, ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.BACKGROUND), 1.0F)
      );
      RenderContext.drawRoundedRect(var7, var8, TEXT_17, TEXT_18, 1.0F, TEXT_19, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(GOTOVYE_TEMY),
         var7 + TEXT_20,
         var8 + TEXT_21,
         16,
         ColorHelper.packArgb(255, 255, 255, TEXT_22)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(VYBERI_STYLE_I),
         var7 + TEXT_23,
         var8 + TEXT_24,
         12,
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
      );
      float var9 = var7 + TEXT_25 - TEXT_26;
      float var10 = var8 + TEXT_27;
      OutgoingPacket var11 = Fonts.getIconFontPacket();
      float var12 = var9 + (TEXT_28 - var11.getBitmapFont().getGlyphWidth(115, TEXT_29)) / 2.0F;
      float var13 = RenderContext.getRightAlignedX(var11, S, var10 + TEXT_30, TEXT_31);
      RenderContext.drawRoundedRect(var9, var10, TEXT_32, TEXT_33, 1.0F, TEXT_34, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      RenderContext.drawText(var11, S2, var12, var13, 10, ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT));
      float var14 = var7 + TEXT_35;
      float var15 = var8 + TEXT_36;
      float var16 = TEXT_37;
      float var17 = this.getTotalHeight();
      float var18 = Math.max(0.0F, var17 - var16);
      this.value = Math.clamp(this.value, -var18, 0.0F);
      this.animation.setTargetValue(this.value);
      float var19 = this.animation.getValue();
      RenderContext.setColor(var14 - 2.0F, var15, TEXT_38, var16);
      float var20 = var19;
      var20 = this.renderPreset(ColorPalette.PaletteMode.SOLID, var14, var15 + var20, var2, var3);
      var20 = this.renderPreset(ColorPalette.PaletteMode.DUAL, var14, var20 + TEXT_39, var2, var3);
      RenderContext.disable();
   }

   public void resetAnimations() {
      this.value = 0.0F;
      this.animation.snapTo(0.0F);

      for (CategoryAnimation var2 : this.map.values()) {
         var2.snapTo(0.0F);
      }
   }

   private void render(ColorPalette.PaletteDefinition var1, float var2, float var3) {
      float var4 = var2 + TEXT_61;
      float var5 = var3 + TEXT_62;
      if (var1.getEnabled()) {
         RenderContext.drawRect(
            var4,
            var5,
            TEXT_63,
            TEXT_64,
            TEXT_65,
            new Vector4i(
               ColorPalette.getRainbowColor(0.0F, 255),
               ColorPalette.getRainbowColor(TEXT_66, 255),
               ColorPalette.getRainbowColor(TEXT_67, 255),
               ColorPalette.getRainbowColor(TEXT_68, 255)
            )
         );
      } else {
         RenderContext.drawRoundedRect(var4, var5, TEXT_69, TEXT_70, TEXT_71, var1.getCount());
         if (var1.getPaletteMode() == ColorPalette.PaletteMode.DUAL) {
            RenderContext.drawRoundedRect(var4 + TEXT_72, var5 + TEXT_73, TEXT_74, TEXT_75, TEXT_76, var1.getCount2());
         }
      }
   }

   private boolean handleClick(ColorPalette.PaletteMode var1, float var2, float var3, float var4, float var5) {
      List var6 = ColorPalette.getPalettes(var1);
      float var7 = var3 + TEXT_97;
      int var8 = 0;

      for (ColorPalette.PaletteDefinition var10 : (Iterable<ColorPalette.PaletteDefinition>) (Iterable) var6) {
         int var11 = var8 % 3;
         int var12 = var8 / 3;
         float var13 = var2 + var11 * TEXT_98;
         float var14 = var7 + var12 * TEXT_99;
         if (WorldToScreen.isPointInRect(var4, var5, var13, var14, TEXT_100, TEXT_101)) {
            this.manager.createPaletteEntry(var10, var4, var5);
            this.manager.setEnabled2(false);
            return true;
         }

         var8++;
      }

      return false;
   }

   private String getCurrentName() {
      FriendEntry var1 = this.manager.getManager().getActiveFriend();
      return var1 == null ? "" : var1.getText();
   }

   public ThemePresetList(ThemeManager var1) {
      this.animation = new CategoryAnimation(0.0F, TEXT_8);
      this.map = new HashMap<>();
      this.manager = var1;
   }

   public boolean onClick(float var1, float var2, int var3) {
      float var4 = this.manager.getClickGuiScreen().getGuiX();
      float var5 = this.manager.getClickGuiScreen().getGuiY();
      float var6 = var4 + this.manager.getClickGuiScreen().getGuiWidth() / 2.0F - TEXT_81;
      float var7 = var5 + this.manager.getClickGuiScreen().getGuiHeight() / 2.0F - TEXT_82;
      if (WorldToScreen.isPointInRect(var1, var2, var6 + TEXT_83 - TEXT_84, var7 + TEXT_85, TEXT_86, TEXT_87)) {
         this.manager.setEnabled2(false);
         return true;
      }

      float var8 = var6 + TEXT_88;
      float var9 = var7 + TEXT_89;
      float var10 = TEXT_90;
      float var11 = this.animation.getValue();
      if (!WorldToScreen.isPointInRect(var1, var2, var8 - 2.0F, var9, TEXT_91, var10)) {
         if (!WorldToScreen.isPointInRect(var1, var2, var6, var7, TEXT_92, TEXT_93)) {
            this.manager.setEnabled2(false);
         }

         return true;
      } else {
         float var12 = var9 + var11;
         if (this.handleClick(ColorPalette.PaletteMode.SOLID, var8, var12, var1, var2)) {
            return true;
         }

         List var13 = ColorPalette.getPalettes(ColorPalette.PaletteMode.SOLID);
         int var14 = (var13.size() + 3 - 1) / 3;
         var12 += TEXT_94 + var14 * TEXT_95 + TEXT_96;
         this.handleClick(ColorPalette.PaletteMode.DUAL, var8, var12, var1, var2);
         return true;
      }
   }

   private float getTotalHeight() {
      float var1 = 0.0F;

      for (ColorPalette.PaletteMode var5 : ColorPalette.PaletteMode.values()) {
         List var6 = ColorPalette.getPalettes(var5);
         int var7 = (var6.size() + 3 - 1) / 3;
         var1 += TEXT_77 + var7 * TEXT_78 + TEXT_79;
      }

      return Math.max(0.0F, var1 - TEXT_80);
   }

   public boolean isHovered(float var1, float var2, double var3) {
      float var5 = this.manager.getClickGuiScreen().getGuiX();
      float var6 = this.manager.getClickGuiScreen().getGuiY();
      float var7 = var5 + this.manager.getClickGuiScreen().getGuiWidth() / 2.0F - TEXT_102;
      float var8 = var6 + this.manager.getClickGuiScreen().getGuiHeight() / 2.0F - TEXT_103;
      if (!WorldToScreen.isPointInRect(var1, var2, var7, var8, TEXT_104, TEXT_105)) {
         return true;
      } else {
         float var9 = TEXT_106;
         float var10 = Math.max(0.0F, this.getTotalHeight() - var9);
         if (var10 <= 0.0F) {
            this.value = 0.0F;
            return true;
         } else {
            this.value = this.value + (float)var3 * TEXT_107;
            this.value = Math.clamp(this.value, -var10, 0.0F);
            return true;
         }
      }
   }

   private float renderPreset(ColorPalette.PaletteMode var1, float var2, float var3, float var4, float var5) {
      List var6 = ColorPalette.getPalettes(var1);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(var1.getText2()),
         var2,
         var3,
         13,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      float var7 = var3 + TEXT_40;
      int var8 = 0;
      String var9 = this.getCurrentName();

      for (ColorPalette.PaletteDefinition var11 : (Iterable<ColorPalette.PaletteDefinition>) (Iterable) var6) {
         int var12 = var8 % 3;
         int var13 = var8 / 3;
         float var14 = var2 + var12 * TEXT_41;
         float var15 = var7 + var13 * TEXT_42;
         boolean var16 = WorldToScreen.isPointInRect(var4, var5, var14, var15, TEXT_43, TEXT_44);
         boolean var17 = var9.equalsIgnoreCase(var11.getText());
         CategoryAnimation var18 = this.getAnimation(var11.getText());
         var18.setTargetValue(var16 ? 1.0F : 0.0F);
         float var19 = var18.getValue();
         int var20 = (int)(TEXT_45 + TEXT_46 * var19 + (var17 ? 10 : 0));
         RenderContext.drawRoundedRect(var14, var15, TEXT_47, TEXT_48, TEXT_49, ColorHelper.packArgb(255, 255, 255, var20));
         if (var17 || var19 > TEXT_50) {
            int var21 = var11.getEnabled() ? ColorPalette.getRainbowColor(TEXT_51, 255) : var11.getCount();
            float var22 = var17 ? TEXT_52 : TEXT_53 * var19;
            RenderContext.drawRoundedRect(var14, var15, TEXT_54, TEXT_55, 1.0F, TEXT_56, ColorHelper.withAlpha(var21, var22));
         }

         this.render(var11, var14, var15);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            Translator.translate(var11.getText()),
            var14 + TEXT_57,
            var15 + TEXT_58,
            11,
            !var16 && !var17 ? ThemeManager.getThemeColor2(ThemeColor.TEXT) : ColorHelper.packArgb(255, 255, 255, TEXT_59)
         );
         var8++;
      }

      int var23 = (var6.size() + 3 - 1) / 3;
      return var7 + var23 * TEXT_60;
   }
}
