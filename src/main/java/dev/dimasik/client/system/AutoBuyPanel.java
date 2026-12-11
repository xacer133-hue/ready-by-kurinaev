package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.autobuy.AutoBuy;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

public final class AutoBuyPanel {
   private static final float TEXT_1 = 74.0F;
   private static final float TEXT_2 = 8.0F;
   private static final float TEXT_3 = 11.0F;
   private static final float TEXT_4 = 48.0F;
   private static final float TEXT_5 = 42.0F;
   private static final float TEXT_6 = 6.0F;
   private static final float TEXT_7 = 54.0F;
   private static final float TEXT_8 = 7.0F;
   private static final float TEXT_9 = 92.0F;
   private static final float TEXT_10 = 25.0F;
   private static AutoBuyPanel autoBuyPanel;
   private static boolean enabled;
   private static String text;
   private static String text2;
   private static float value;
   private static float value2;
   private static float value3;
   private static float value4;
   private final ClickGuiScreen clickGuiScreen;
   private final CategoryAnimation animation;
   private final Map<AutoBuy.AutoBuyEntry, CategoryAnimation> map;
   private final Map<AutoBuy.AutoBuyEntry, CategoryAnimation> map2;
   private final Map<AutoBuy.AutoBuyEntry, CategoryAnimation> map3;
   private final Map<AutoBuy.AutoBuyEntry, CategoryAnimation> map4;
   private final List<AutoBuy.AutoBuyEntry> autoBuyEntryList;
   private long time;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private AutoBuy.AutoBuyEntry autoBuyEntry;
   private AutoBuy.AutoBuyEntry autoBuyEntry2;
   private String text3;
   private static final float TEXT_11 = 8.0F;
   private static final float TEXT_12 = 20.0F;
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 270.0F;
   private static final float TEXT_15 = 602.0F;
   private static final float TEXT_16 = 8.0F;
   private static final float TEXT_17 = 24.0F;
   private static final float TEXT_18 = 6.0F;
   private static final float TEXT_19 = 48.0F;
   private static final float TEXT_20 = 10.0F;
   private static final float TEXT_21 = 74.0F;
   private static final float TEXT_22 = 8.0F;
   private static final float TEXT_23 = 48.0F;
   private static final float TEXT_24 = 48.0F;
   private static final float TEXT_25 = 10.0F;
   private static final float TEXT_26 = 92.0F;
   private static final float TEXT_27 = 12.0F;
   private static final float TEXT_28 = 10.0F;
   private static final long TEXT_29 = 150L;
   private static final String KATALOG = "Каталог";
   private static final String ALL_DOSTUPNYE_ITEMS = "Все доступные предметы";
   private static final String K_POKUPKE = "К покупке · ";
   private static final String VYBRANNYE_ITEMS = "Выбранные предметы";
   private static final String OZHIDAET_PARSER_RMB = "Ожидает парсер · ПКМ удалить";
   private static final String RMB_UDALIT = " · ПКМ удалить";
   private static final String UZHE_DOBAVLEN = "Уже добавлен";
   private static final String LMB_DOBAVIT = "ЛКМ — добавить";
   private static final float TEXT_30 = 10.0F;
   private static final float TEXT_31 = 0.015F;
   private static final float TEXT_32 = 0.18F;
   private static final float TEXT_33 = 0.18F;
   private static final float TEXT_34 = 255.0F;
   private static final float TEXT_35 = 16.0F;
   private static final float TEXT_36 = 0.38F;
   private static final float TEXT_37 = 20.0F;
   private static final float TEXT_38 = 11.0F;
   private static final float TEXT_39 = 0.22F;
   private static final float TEXT_40 = 11.0F;
   private static final float TEXT_41 = 0.18F;
   private static final float TEXT_42 = 0.3F;
   private static final float TEXT_43 = 13.0F;
   private static final float TEXT_44 = 11.0F;
   private static final float TEXT_45 = 18.0F;
   private static final float TEXT_46 = 7.0F;
   private static final float TEXT_47 = 0.25F;
   private static final float TEXT_48 = 13.0F;
   private static final float TEXT_49 = 11.0F;
   private static final float TEXT_50 = 18.0F;
   private static final float TEXT_51 = 0.86F;
   private static final float TEXT_52 = 22.0F;
   private static final float TEXT_53 = 9.0F;
   private static final float TEXT_54 = 0.94F;
   private static final float TEXT_55 = 22.0F;
   private static final float TEXT_56 = 27.0F;
   private static final float TEXT_57 = 0.72F;
   private static final float TEXT_58 = 22.0F;
   private static final float TEXT_59 = 12.0F;
   private static final float TEXT_60 = 0.5F;
   private static final float TEXT_61 = 12.0F;
   private static final float TEXT_62 = 14.0F;
   private static final float TEXT_63 = 0.88F;
   private static final float TEXT_64 = 12.0F;
   private static final float TEXT_65 = 40.0F;
   private static final float TEXT_66 = 24.0F;
   private static final float TEXT_67 = 0.12F;
   private static final double TEXT_68 = 92.0;
   private static final double TEXT_69 = 25.0;
   private static final float TEXT_70 = 92.0F;
   private static final float TEXT_71 = 25.0F;
   private static final float TEXT_72 = 7.0F;
   private static final float TEXT_73 = 0.52F;
   private static final float TEXT_74 = 0.12F;
   private static final String AUTOBUY = "AutoBuy: ВКЛ";
   private static final String AUTOBUY_OFF = "AutoBuy: ВЫКЛ";
   private static final float TEXT_75 = 46.0F;
   private static final float TEXT_76 = 8.0F;
   private static final float TEXT_77 = 0.5F;
   private static final float TEXT_78 = 0.94F;
   private static final float TEXT_79 = 42.0F;
   private static final float TEXT_80 = 6.0F;
   private static final float TEXT_81 = 0.5F;
   private static final float TEXT_82 = 5.0F;
   private static final float TEXT_83 = 10.0F;
   private static final float TEXT_84 = 48.0F;
   private static final float TEXT_85 = 48.0F;
   private static final float TEXT_86 = 42.0F;
   private static final double TEXT_87 = 42.0;
   private static final double TEXT_88 = 42.0;
   private static final float TEXT_89 = 42.0F;
   private static final float TEXT_90 = 42.0F;
   private static final float TEXT_91 = 14.0F;
   private static final float TEXT_92 = 11.0F;
   private static final float TEXT_93 = 0.45F;
   private static final float TEXT_94 = 0.32F;
   private static final float TEXT_95 = 0.42F;
   private static final float TEXT_96 = 0.42F;
   private static final float TEXT_97 = 0.3F;
   private static final float TEXT_98 = 0.18F;
   private static final float TEXT_99 = 0.06F;
   private static final float TEXT_100 = 1.2F;
   private static final float TEXT_101 = 0.8F;
   private static final float TEXT_102 = 0.01F;
   private static final float TEXT_103 = 42.0F;
   private static final float TEXT_104 = 42.0F;
   private static final float TEXT_105 = 8.0F;
   private static final float TEXT_106 = 0.26F;
   private static final float TEXT_107 = 42.0F;
   private static final float TEXT_108 = 42.0F;
   private static final float TEXT_109 = 8.0F;
   private static final float TEXT_110 = 25.0F;
   private static final float TEXT_111 = 2.5F;
   private static final float TEXT_112 = 1.5F;
   private static final float TEXT_113 = 42.0F;
   private static final float TEXT_114 = 0.5F;
   private static final float TEXT_115 = 42.0F;
   private static final float TEXT_116 = 0.5F;
   private static final float TEXT_117 = 0.72F;
   private static final float TEXT_118 = 0.28F;
   private static final double TEXT_119 = 260.0;
   private static final float TEXT_120 = 42.0F;
   private static final float TEXT_121 = 9.0F;
   private static final float TEXT_122 = 4.0F;
   private static final float TEXT_123 = 5.0F;
   private static final float TEXT_124 = 5.0F;
   private static final float TEXT_125 = 2.5F;
   private static final float TEXT_126 = 5.0F;
   private static final float TEXT_127 = 10.0F;
   private static final float TEXT_128 = 20.0F;
   private static final float TEXT_129 = 5.0F;
   private static final float TEXT_130 = 10.0F;
   private static final float TEXT_131 = 61.0F;
   private static final float TEXT_132 = 54.0F;
   private static final float TEXT_133 = 0.01F;
   private static final double TEXT_134 = 54.0;
   private static final float TEXT_135 = 54.0F;
   private static final float TEXT_136 = 14.0F;
   private static final float TEXT_137 = 18.0F;
   private static final float TEXT_138 = 1.5F;
   private static final float TEXT_139 = 8.0F;
   private static final float TEXT_140 = 0.78F;
   private static final float TEXT_141 = 0.34F;
   private static final float TEXT_142 = 0.46F;
   private static final float TEXT_143 = 0.46F;
   private static final float TEXT_144 = 0.31F;
   private static final float TEXT_145 = 0.17F;
   private static final float TEXT_146 = 0.01F;
   private static final float TEXT_147 = 0.01F;
   private static final float TEXT_148 = 54.0F;
   private static final float TEXT_149 = 10.0F;
   private static final float TEXT_150 = 0.16F;
   private static final float TEXT_151 = 0.2F;
   private static final float TEXT_152 = 54.0F;
   private static final float TEXT_153 = 9.0F;
   private static final float TEXT_154 = 32.0F;
   private static final float TEXT_155 = 10.0F;
   private static final float TEXT_156 = 54.0F;
   private static final float TEXT_157 = 0.5F;
   private static final float TEXT_158 = 120.0F;
   private static final float TEXT_159 = 52.0F;
   private static final float TEXT_160 = 10.0F;
   private static final float TEXT_161 = 0.94F;
   private static final float TEXT_162 = 52.0F;
   private static final float TEXT_163 = 27.0F;
   private static final float TEXT_164 = 84.0F;
   private static final float TEXT_165 = 20.0F;
   private static final float TEXT_166 = 5.0F;
   private static final float TEXT_167 = 0.62F;
   private static final float TEXT_168 = 0.62F;
   private static final long TEXT_169 = 900L;
   private static final long TEXT_170 = 450L;
   private static final String TEXT_171 = "|";
   private static final String PRICE = "Цена: ";
   private static final float TEXT_172 = 7.0F;
   private static final float TEXT_173 = 5.0F;
   private static final float TEXT_174 = 0.96F;
   private static final String OZHIDAET_PARSER = "Ожидает парсер";
   private static final float TEXT_175 = 52.0F;
   private static final float TEXT_176 = 31.0F;
   private static final String TEXT_177 = "×";
   private static final float TEXT_178 = 20.0F;
   private static final float TEXT_179 = 18.0F;
   private static final float TEXT_180 = 0.55F;
   private static final float TEXT_181 = 0.45F;
   private static final float TEXT_182 = 5.0F;
   private static final float TEXT_183 = 0.5F;
   private static final float TEXT_184 = 0.5F;
   private static final float TEXT_185 = 20.0F;
   private static final float TEXT_186 = 40.0F;
   private static final float TEXT_187 = 40.0F;
   private static final float TEXT_188 = 40.0F;
   private static final float TEXT_189 = 12.0F;
   private static final float TEXT_190 = 0.12F;
   private static final float TEXT_191 = 0.06F;
   private static final String TEXT_192 = "+";
   private static final float TEXT_193 = 31.0F;
   private static final float TEXT_194 = 0.86F;
   private static final String LIST_POKUPOK_PUST = "Список покупок пуст";
   private static final float TEXT_195 = 12.0F;
   private static final float TEXT_196 = 0.9F;
   private static final String NAZHMI_ITEM_KATALOGE = "Нажми на предмет в каталоге";
   private static final float TEXT_197 = 30.0F;
   private static final float TEXT_198 = 0.68F;
   private static final float TEXT_199 = 0.66F;
   private static final float TEXT_200 = 0.34F;
   private static final double TEXT_201 = 420.0;
   private static final float TEXT_202 = 28.0F;
   private static final float TEXT_203 = 0.48F;
   private static final float TEXT_204 = 48.0F;
   private static final float TEXT_205 = 6.0F;
   private static final float TEXT_206 = 61.0F;
   private static final float TEXT_207 = 7.0F;
   private static final float TEXT_208 = 16.0F;
   private static final float TEXT_209 = 0.5F;
   private static final float TEXT_210 = 10.0F;
   private static final float TEXT_211 = 10.0F;
   private static final float TEXT_212 = 24.0F;
   private static final float TEXT_213 = 42.0F;
   private static final float TEXT_214 = 14.0F;
   private static final float TEXT_215 = 14.0F;
   private static final float TEXT_216 = 10.0F;
   private static final float TEXT_217 = 255.0F;
   private static final float TEXT_218 = 0.32F;
   private static final float TEXT_219 = 22.0F;
   private static final float TEXT_220 = 8.0F;
   private static final float TEXT_221 = 0.2F;
   private static final float TEXT_222 = 0.45F;
   private static final float TEXT_223 = 0.55F;
   private static final float TEXT_224 = 0.45F;
   private static final float TEXT_225 = 255.0F;
   private static final float TEXT_226 = 8.0F;
   private static final float TEXT_227 = 0.86F;
   private static final float TEXT_228 = 12.0F;
   private static final float TEXT_229 = 8.0F;
   private static final float TEXT_230 = 255.0F;
   private static final float TEXT_231 = 0.94F;
   private static final float TEXT_232 = 12.0F;
   private static final float TEXT_233 = 24.0F;
   private static final float TEXT_234 = 255.0F;
   private static final float TEXT_235 = 0.76F;
   private static final double TEXT_236 = 92.0;
   private static final double TEXT_237 = 25.0;
   private static final float TEXT_238 = 42.0F;
   private static final float TEXT_239 = 6.0F;
   private static final float TEXT_240 = 0.5F;
   private static final float TEXT_241 = 48.0F;
   private static final float TEXT_242 = 48.0F;
   private static final double TEXT_243 = 42.0;
   private static final double TEXT_244 = 42.0;
   private static final float TEXT_245 = 42.0F;
   private static final float TEXT_246 = 42.0F;
   private static final float TEXT_247 = 10.0F;
   private static final float TEXT_248 = 20.0F;
   private static final float TEXT_249 = 61.0F;
   private static final double TEXT_250 = 54.0;
   private static final float TEXT_251 = 54.0F;
   private static final long TEXT_252 = 1000000000L;
   private static final float TEXT_253 = 42.0F;
   private static final float TEXT_254 = 42.0F;
   private static final float TEXT_255 = 0.5F;
   private static final float TEXT_256 = 10.0F;

   private void applyInput() {
      if (this.autoBuyEntry2 != null) {
         try {
            long var1 = this.text3.isBlank() ? 1L : Long.parseLong(this.text3);
            this.autoBuyEntry2.setting().setValue2((float)Math.clamp(var1, 1L, TEXT_252));
         } catch (NumberFormatException var3) {
         }

         this.autoBuyEntry2 = null;
         this.text3 = "";
      }
   }

   private float getCategoryAnimation(Map<AutoBuy.AutoBuyEntry, CategoryAnimation> var1, AutoBuy.AutoBuyEntry var2, boolean var3, float var4) {
      CategoryAnimation var5 = var1.computeIfAbsent(var2, var2x -> new CategoryAnimation(var3 ? 1.0F : 0.0F, var4, EasingCurves.doubleTransform6));
      var5.setTargetValue(var3 ? 1.0F : 0.0F);
      return Mth.clamp(var5.getValue(), 0.0F, 1.0F);
   }

   private void drawCenteredText(String var1, float var2, float var3, int var4, int var5) {
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), var1, var2 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var4) * TEXT_209, var3, var4, var5
      );
   }

   private void syncEntries(List<AutoBuy.AutoBuyEntry> var1) {
      for (AutoBuy.AutoBuyEntry var3 : var1) {
         if (var3.enabled() && !this.autoBuyEntryList.contains(var3)) {
            this.autoBuyEntryList.add(var3);
            this.map4.put(var3, new CategoryAnimation(0.0F, TEXT_30, EasingCurves.doubleTransform6));
         }
      }

      Iterator var5 = this.autoBuyEntryList.iterator();

      while (var5.hasNext()) {
         AutoBuy.AutoBuyEntry var6 = (AutoBuy.AutoBuyEntry)var5.next();
         CategoryAnimation var4 = this.map4
            .computeIfAbsent(var6, var1x -> new CategoryAnimation(var6.enabled() ? 1.0F : 0.0F, TEXT_256, EasingCurves.doubleTransform6));
         var4.setTargetValue(var6.enabled() ? 1.0F : 0.0F);
         if (!var6.enabled() && var4.getValue() < TEXT_31) {
            var5.remove();
            this.map4.remove(var6);
            this.map3.remove(var6);
         }
      }

      if (this.autoBuyEntry != null && !this.autoBuyEntry.enabled()) {
         this.autoBuyEntry = null;
      }

      if (this.autoBuyEntry2 != null && !this.autoBuyEntry2.enabled()) {
         this.reset();
      }
   }

   private float getTotalHeight() {
      return this.getContentHeight3() + this.getContentHeight5() - TEXT_26 - TEXT_27;
   }

   public static void updateLayout() {
      if (enabled && text != null) {
         float var0 = Math.max(
               RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), text, 12),
               RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), text2, 10)
            )
            + TEXT_212;
         float var1 = TEXT_213;
         float var2 = Math.min(value + TEXT_214, value3 - var0);
         float var3 = Math.min(value2 + TEXT_215, value4 - var1);
         RenderContext.drawRoundedRect5(
            var2,
            var3,
            var0,
            var1,
            TEXT_216,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.SHADOW), ThemeManager.getAlpha(ThemeColor.SHADOW) / TEXT_217 * TEXT_218
            )
         );
         RenderContext.drawRoundedRectColored(
            var2,
            var3,
            var0,
            var1,
            TEXT_219,
            TEXT_220,
            ColorHelper.packArgb(255, 255, 255, Math.min(60, (int)(ThemeManager.getAlpha(ThemeColor.BACKGROUND) * TEXT_221)))
         );
         int var4 = ColorHelper.lerpColor(
            ThemeManager.getThemeColor2(ThemeColor.BACKGROUND), ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_STATE), TEXT_222
         );
         float var5 = (
               ThemeManager.getAlpha(ThemeColor.BACKGROUND) * TEXT_223
                  + ThemeManager.getAlpha(ThemeColor.DEACTIVE_STATE) * TEXT_224
            )
            / TEXT_225;
         RenderContext.drawRoundedRect(var2, var3, var0, var1, TEXT_226, ColorHelper.withAlpha(var4, var5 * TEXT_227));
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            text,
            var2 + TEXT_228,
            var3 + TEXT_229,
            12,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.TEXT), ThemeManager.getAlpha(ThemeColor.TEXT) / TEXT_230 * TEXT_231
            )
         );
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            text2,
            var2 + TEXT_232,
            var3 + TEXT_233,
            10,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT),
               ThemeManager.getAlpha(ThemeColor.SUR_TEXT) / TEXT_234 * TEXT_235
            )
         );
         enabled = false;
         autoBuyPanel = null;
      }
   }

   private AutoBuy.AutoBuyEntry getEntryAt(float var1, float var2) {
      if (!isHovered(var1, var2, this.getContentHeight3(), this.getRowHeight2(), this.getContentHeight5(), this.getContentWidth())) {
         return null;
      }

      float var3 = this.getContentHeight3() + TEXT_247;
      float var4 = this.getContentHeight5() - TEXT_248;
      float var5 = this.getRowHeight2() + this.value7;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < this.autoBuyEntryList.size(); var7++) {
         AutoBuy.AutoBuyEntry var8 = this.autoBuyEntryList.get(var7);
         float var9 = this.map4.get(var8) == null ? 1.0F : this.map4.get(var8).getValue();
         float var10 = var5 + var6;
         var6 += TEXT_249 * var9;
         if (var8.enabled() && isHovered(var1, var2, var3, var10, var4, TEXT_250) && !this.isUnderSearch(var3, var10, var4, TEXT_251)) {
            return var8;
         }
      }

      return null;
   }

   public boolean handleClick(float var1, float var2, int var3) {
      AutoBuy var4 = this.getAutoBuy();
      if (var4 == null) {
         return false;
      }

      if (var3 == 0 && isHovered(var1, var2, this.getTotalHeight(), this.getRowHeight(), TEXT_236, TEXT_237)) {
         if (var4.getEnabled22()) {
            var4.setEnabled2(false);
         } else {
            if (!var4.isEnabled()) {
               var4.enable();
            }

            var4.setEnabled2(true);
         }

         return true;
      } else {
         List var5 = var4.getEntries();
         AutoBuy.AutoBuyEntry var6 = this.getHoveredEntry(var5, var1, var2);
         if (var6 != null && var3 == 0) {
            this.applyInput();
            this.autoBuyEntry = var6;
            if (!var6.enabled()) {
               var6.setting().setValue2(1.0F);
            }

            return true;
         } else {
            AutoBuy.AutoBuyEntry var7 = this.getEntryAt(var1, var2);
            if (var7 != null) {
               if (var3 == 1) {
                  if (this.autoBuyEntry2 == var7) {
                     this.reset();
                  }

                  var7.setting().setValue2(0.0F);
                  if (this.autoBuyEntry == var7) {
                     this.autoBuyEntry = null;
                  }
               } else if (var3 == 0) {
                  this.autoBuyEntry = var7;
                  this.selectEntry(var7);
               }

               return true;
            } else {
               if (var3 == 0) {
                  this.applyInput();
               }

               return false;
            }
         }
      }
   }

   private void renderEntry(float var1, float var2, String var3, String var4, String var5) {
      float var6 = this.getHeaderY();
      RenderContext.drawRoundedRect5(var1 + TEXT_43, var6 + TEXT_44, 2.0F, TEXT_45, TEXT_46, this.getThemeColor(ThemeColor.MAIN, TEXT_47));
      RenderContext.drawRoundedRect(var1 + TEXT_48, var6 + TEXT_49, 2.0F, TEXT_50, 1.0F, this.getThemeColor(ThemeColor.MAIN, TEXT_51));
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), var3, var1 + TEXT_52, var6 + TEXT_53, 13, this.getThemeColor(ThemeColor.TEXT, TEXT_54)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), var5, var1 + TEXT_55, var6 + TEXT_56, 8, this.getThemeColor(ThemeColor.SUR_TEXT, TEXT_57)
      );
      if (!var4.isEmpty()) {
         float var7 = Math.max(TEXT_58, RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 9) + TEXT_59);
         this.drawCenteredText(var4, var1 + var2 - var7 * TEXT_60 - TEXT_61, var6 + TEXT_62, 9, this.getThemeColor(ThemeColor.MAIN, TEXT_63));
      }

      RenderContext.drawRoundedRect(var1 + TEXT_64, var6 + TEXT_65, var2 - TEXT_66, 1.0F, 0.0F, this.getThemeColor(ThemeColor.LINE, TEXT_67));
   }

   private int getVisibleRows() {
      return Math.max(1, (int)((this.getScrollHeight() - TEXT_17 + TEXT_18) / TEXT_19));
   }

   private static boolean isHovered(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var0 <= var4 + var8 && var2 >= var6 && var2 <= var6 + var10;
   }

   private float getPulse() {
      return TEXT_199 + TEXT_200 * (float)Math.sin(System.currentTimeMillis() / TEXT_201);
   }

   private void show(String var1, String var2, float var3, float var4) {
      autoBuyPanel = this;
      enabled = true;
      text = var1;
      text2 = var2;
      value = var3;
      value2 = var4;
      value3 = this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() - TEXT_210;
      value4 = this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() - TEXT_211;
   }

   private AutoBuy.AutoBuyEntry getHoveredEntry(List<AutoBuy.AutoBuyEntry> var1, float var2, float var3) {
      if (!isHovered(var2, var3, this.getHeight(), this.getRowHeight2(), this.getScrollHeight(), this.getContentWidth())) {
         return null;
      }

      float var4 = this.getVisibleRows() * TEXT_238 + (this.getVisibleRows() - 1) * TEXT_239;
      float var5 = this.getHeight() + (this.getScrollHeight() - var4) * TEXT_240;
      float var6 = this.getRowHeight2() + this.value5;

      for (int var7 = 0; var7 < var1.size(); var7++) {
         float var8 = var5 + var7 % this.getVisibleRows() * TEXT_241;
         float var9 = var6 + var7 / this.getVisibleRows() * TEXT_242;
         if (isHovered(var2, var3, var8, var9, TEXT_243, TEXT_244) && !this.isUnderSearch(var8, var9, TEXT_245, TEXT_246)) {
            return (AutoBuy.AutoBuyEntry)var1.get(var7);
         }
      }

      return null;
   }

   private float getRowHeight2() {
      return this.getHeaderY() + TEXT_23;
   }

   private void renderBackground(float var1, float var2, float var3, float var4) {
      RenderContext.drawRoundedRect5(var1, var2, var3, var4, TEXT_35, this.getThemeColor(ThemeColor.SHADOW, TEXT_36));
      RenderContext.drawRoundedRectColored(
         var1,
         var2,
         var3,
         var4,
         TEXT_37,
         TEXT_38,
         ColorHelper.packArgb(255, 255, 255, Math.min(64, (int)(ThemeManager.getAlpha(ThemeColor.BACKGROUND) * TEXT_39)))
      );
      RenderContext.drawRoundedRect(var1, var2, var3, var4, TEXT_40, this.getInterpolatedColor(TEXT_41, TEXT_42));
   }

   private AutoBuy getAutoBuy() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoBuy();
   }

   private void render() {
      float var1 = this.getContentHeight3() + this.getContentHeight5() * TEXT_183;
      float var2 = this.getRowHeight2() + this.getContentWidth() * TEXT_184;
      float var3 = this.getPulse();
      RenderContext.drawRoundedRect(
         var1 - TEXT_185, var2 - TEXT_186, TEXT_187, TEXT_188, TEXT_189, this.getThemeColor(ThemeColor.SELECTED, TEXT_190 + var3 * TEXT_191)
      );
      this.drawCenteredText(TEXT_192, var1, var2 - TEXT_193, 18, this.getThemeColor(ThemeColor.MAIN, TEXT_194));
      this.drawCenteredText(Translator.translate(LIST_POKUPOK_PUST), var1, var2 + TEXT_195, 12, this.getThemeColor(ThemeColor.TEXT, TEXT_196));
      this.drawCenteredText(Translator.translate(NAZHMI_ITEM_KATALOGE), var1, var2 + TEXT_197, 9, this.getThemeColor(ThemeColor.SUR_TEXT, TEXT_198));
   }

   private boolean isUnderSearch(float var1, float var2, float var3, float var4) {
      return this.clickGuiScreen.getSearchOverlayAlpha() > TEXT_255 && this.clickGuiScreen.isUnderSearch(var1, var2, var3, var4);
   }

   private float getThemeBrightness(ThemeColor var1) {
      return Mth.clamp(ThemeManager.getAlpha(var1) / TEXT_34, 0.0F, 1.0F);
   }

   private float getRowHeight(int var1) {
      return Math.max(0.0F, var1 * TEXT_206 - (var1 > 0 ? TEXT_207 : 0.0F));
   }

   public static void openPanel(String var0, String var1, float var2, float var3, float var4, float var5) {
      autoBuyPanel = null;
      enabled = true;
      text = var0;
      text2 = var1;
      value = var2;
      value2 = var3;
      value3 = var4;
      value4 = var5;
   }

   private void selectEntry(AutoBuy.AutoBuyEntry var1) {
      if (this.autoBuyEntry2 != null && this.autoBuyEntry2 != var1) {
         this.applyInput();
      }

      this.autoBuyEntry2 = var1;
      this.text3 = var1.price() <= 1L ? "" : Long.toString(var1.price());
   }

   private int getThemeColor(ThemeColor var1) {
      return ThemeManager.getThemeColor2(var1);
   }

   private void renderScrollbar(float var1, float var2, float var3, float var4) {
      if (!(var3 <= var4)) {
         float var5 = Math.max(TEXT_202, var4 * var4 / var3);
         float var6 = Mth.clamp(-var2 / (var3 - var4), 0.0F, 1.0F);
         RenderContext.drawRoundedRect(var1, this.getRowHeight2() + (var4 - var5) * var6, 2.0F, var5, 1.0F, this.getThemeColor(ThemeColor.SCROLL, TEXT_203));
      }
   }

   private float getHeaderY() {
      return this.clickGuiScreen.getGuiY() + TEXT_21;
   }

   private float getHeight() {
      return this.getPanelX();
   }

   private float getRowHeight() {
      return this.getHeaderY() + TEXT_28;
   }

   private void renderItem(ItemStack var1, float var2, float var3, float var4) {
      RenderContext.drawItem(var1, var2, var3, var4 / TEXT_208, false);
   }

   public boolean handleScroll(float var1, float var2, float var3) {
      if (isHovered(var1, var2, this.getHeight(), this.getRowHeight2(), this.getScrollHeight(), this.getContentWidth())) {
         this.value6 = this.value6 + var3 * TEXT_253;
         return true;
      } else if (isHovered(var1, var2, this.getContentHeight3(), this.getRowHeight2(), this.getContentHeight5(), this.getContentWidth())) {
         this.value8 = this.value8 + var3 * TEXT_254;
         return true;
      } else {
         return false;
      }
   }

   private void renderEntry(AutoBuy var1, float var2, float var3) {
      float var4 = this.getTotalHeight();
      float var5 = this.getRowHeight();
      boolean var6 = isHovered(var2, var3, var4, var5, TEXT_68, TEXT_69);
      float var7 = var1.getEnabled22() ? 1.0F : 0.0F;
      int var8 = ColorHelper.lerpColor(this.getThemeColor(ThemeColor.DEACTIVE_STATE), this.getThemeColor(ThemeColor.SELECTED), var7);
      RenderContext.drawRoundedRect(var4, var5, TEXT_70, TEXT_71, TEXT_72, ColorHelper.withAlpha(var8, TEXT_73 + (var6 ? TEXT_74 : 0.0F)));
      this.drawCenteredText(
         var1.getEnabled22() ? Translator.translate(AUTOBUY) : Translator.translate(AUTOBUY_OFF),
         var4 + TEXT_75,
         var5 + TEXT_76,
         9,
         this.getThemeColor(var7 > TEXT_77 ? ThemeColor.TEXT : ThemeColor.SUR_TEXT, TEXT_78)
      );
   }

   private void reset() {
      this.autoBuyEntry2 = null;
      this.text3 = "";
   }

   public void renderPanel(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      AutoBuy var5 = this.getAutoBuy();
      if (var5 != null) {
         long var6 = System.currentTimeMillis();
         if (var6 - this.time > TEXT_29) {
            this.animation.snapTo(0.0F);
         }

         this.time = var6;
         this.animation.setTargetValue(1.0F);
         float var8 = RenderContext.getValue();
         RenderContext.setValue(var8 * this.animation.getValue() * this.clickGuiScreen.getLayoutContentAlpha(0));
         List var9 = var5.getEntries();
         this.syncEntries(var9);
         this.handleScroll(var9.size(), this.autoBuyEntryList.size());
         this.renderBackground(this.getHeight(), this.getHeaderY(), this.getScrollHeight(), this.getViewportHeight());
         this.renderBackground(this.getContentHeight3(), this.getHeaderY(), this.getContentHeight5(), this.getViewportHeight());
         this.renderEntry(this.getHeight(), this.getScrollHeight(), Translator.translate(KATALOG), Integer.toString(var9.size()), Translator.translate(ALL_DOSTUPNYE_ITEMS));
         this.renderEntry(this.getContentHeight3(), this.getContentHeight5(), Translator.translate(K_POKUPKE) + var5.countEnabled(), "", Translator.translate(VYBRANNYE_ITEMS));
         this.renderEntry(var5, var2, var3);
         AutoBuy.AutoBuyEntry var10 = this.findEntryAt(var9, var2, var3);
         AutoBuy.AutoBuyEntry var11 = this.findEntryAt(this.autoBuyEntryList, var2, var3, var5);
         if (var11 != null) {
            String var12 = var11.price() <= 1L ? Translator.translate(OZHIDAET_PARSER_RMB) : var5.formatPrice(var11.price()) + Translator.translate(RMB_UDALIT);
            this.show(Translator.translate(var11.name()), var12, var2, var3);
         } else if (var10 != null) {
            String var13 = var10.enabled() ? Translator.translate(UZHE_DOBAVLEN) : Translator.translate(LMB_DOBAVIT);
            this.show(Translator.translate(var10.name()), var13, var2, var3);
         } else if (autoBuyPanel == this) {
            autoBuyPanel = null;
            enabled = false;
         }

         RenderContext.setValue(var8);
      }
   }

   private float lerpThemeColor(ThemeColor var1, ThemeColor var2, float var3) {
      float var4 = Mth.clamp(var3, 0.0F, 1.0F);
      return this.getThemeBrightness(var1) + (this.getThemeBrightness(var2) - this.getThemeBrightness(var1)) * var4;
   }

   private float getListWidth() {
      return this.clickGuiScreen.getGuiWidth() - this.clickGuiScreen.getSidebarWidth() - TEXT_12;
   }

   private String trimToWidth(String var1, float var2, int var3) {
      if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var3) <= var2) {
         return var1;
      }

      String var4 = var1;

      while (var4.length() > 1 && RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4 + "", var3) > var2) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4 + "";
   }

   private AutoBuy.AutoBuyEntry findEntryAt(List<AutoBuy.AutoBuyEntry> var1, float var2, float var3, AutoBuy var4) {
      float var5 = this.getContentHeight3() + TEXT_127;
      float var6 = this.getContentHeight5() - TEXT_128;
      float var7 = this.getRowHeight2() + this.value7;
      float var8 = this.getRowHeight2() + this.getContentWidth();
      AutoBuy.AutoBuyEntry var9 = null;
      RenderContext.pushClipRect(this.getContentHeight3() + TEXT_129, this.getRowHeight2(), this.getContentHeight5() - TEXT_130, this.getContentWidth());
      if (var1.isEmpty()) {
         this.render();
      }

      float var10 = 0.0F;

      for (int var11 = 0; var11 < var1.size(); var11++) {
         AutoBuy.AutoBuyEntry var12 = (AutoBuy.AutoBuyEntry)var1.get(var11);
         float var13 = this.map4.get(var12) == null ? 1.0F : this.map4.get(var12).getValue();
         float var14 = var7 + var10;
         var10 += TEXT_131 * var13;
         if (!(var14 + TEXT_132 < this.getRowHeight2()) && !(var14 > var8) && !(var13 <= TEXT_133)) {
            boolean var15 = var12.enabled();
            boolean var16 = var15
               && isHovered(var2, var3, var5, var14, var6, TEXT_134)
               && isHovered(var2, var3, this.getContentHeight3(), this.getRowHeight2(), this.getContentHeight5(), this.getContentWidth())
               && !this.isUnderSearch(var5, var14, var6, TEXT_135);
            float var17 = this.getCategoryAnimation(this.map3, var12, var16, TEXT_136);
            float var18 = var12 == this.autoBuyEntry ? 1.0F : 0.0F;
            float var19 = var5 + (1.0F - var13) * TEXT_137 - var17 * TEXT_138;
            float var20 = var6 - (1.0F - var13) * TEXT_139;
            float var21 = var13;
            float var22 = Math.max(var18 * TEXT_140, var17 * TEXT_141);
            int var23 = ColorHelper.lerpColor(
               ColorHelper.lerpColor(this.getThemeColor(ThemeColor.BACKGROUND), this.getThemeColor(ThemeColor.DEACTIVE_STATE), TEXT_142),
               this.getThemeColor(ThemeColor.SELECTED),
               var22
            );
            float var24 = this.lerpThemeColor(ThemeColor.BACKGROUND, ThemeColor.DEACTIVE_STATE, TEXT_143);
            var24 += (this.getThemeBrightness(ThemeColor.SELECTED) - var24) * var22;
            int var25 = ColorHelper.withAlpha(var23, var24 * (TEXT_144 + var22 * TEXT_145) * var13);
            float var26 = RenderContext.getValue();
            RenderContext.setValue(var26 * var13);
            if (var17 > TEXT_146 || var18 > TEXT_147) {
               RenderContext.drawRoundedRect5(
                  var19,
                  var14,
                  var20,
                  TEXT_148,
                  TEXT_149,
                  var18 > var17 ? this.getThemeColor(ThemeColor.MAIN, var18 * TEXT_150) : this.getThemeColor(ThemeColor.SHADOW, var17 * TEXT_151)
               );
            }

            RenderContext.drawRoundedRect(var19, var14, var20, TEXT_152, TEXT_153, var25);
            float var27 = TEXT_154 + var17 * 2.0F;
            this.renderItem(var12.stack(), var19 + TEXT_155, var14 + (TEXT_156 - var27) * TEXT_157, var27);
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               this.trimToWidth(Translator.translate(var12.name()), var20 - TEXT_158, 11),
               var19 + TEXT_159,
               var14 + TEXT_160,
               11,
               this.getThemeColor(ThemeColor.TEXT, var21 * TEXT_161)
            );
            if (var12 == this.autoBuyEntry2) {
               float var28 = var19 + TEXT_162;
               float var29 = var14 + TEXT_163;
               float var30 = var20 - TEXT_164;
               RenderContext.drawRoundedRect(var28, var29, var30, TEXT_165, TEXT_166, this.getInterpolatedColor(TEXT_167, TEXT_168));
               String var31 = System.currentTimeMillis() % TEXT_169 < TEXT_170 ? TEXT_171 : "";
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  Translator.translate(PRICE) + this.text3 + var31,
                  var28 + TEXT_172,
                  var29 + TEXT_173,
                  9,
                  this.getThemeColor(ThemeColor.TEXT, TEXT_174)
               );
            } else {
               boolean var33 = var12.price() <= 1L;
               String var34 = var33 ? Translator.translate(OZHIDAET_PARSER) : var4.formatPrice(var12.price());
               int var35 = var33 ? this.getThemeColor(ThemeColor.SUR_TEXT) : this.getThemeColor(ThemeColor.MAIN);
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  var34,
                  var19 + TEXT_175,
                  var14 + TEXT_176,
                  9,
                  ColorHelper.withAlpha(
                     var35, this.getThemeBrightness(var33 ? ThemeColor.SUR_TEXT : ThemeColor.MAIN) * var21 * (var33 ? this.getPulse() : 1.0F)
                  )
               );
            }

            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               TEXT_177,
               var19 + var20 - TEXT_178,
               var14 + TEXT_179,
               13,
               this.getThemeColor(ThemeColor.SUR_TEXT, var21 * (TEXT_180 + var17 * TEXT_181))
            );
            RenderContext.setValue(var26);
            if (var16) {
               var9 = var12;
            }
         }
      }

      RenderContext.popState();
      this.renderScrollbar(this.getContentHeight3() + this.getContentHeight5() - TEXT_182, this.value7, this.getRowHeight(var1.size()), this.getContentWidth());
      return var9;
   }

   public boolean handleInput(String var1) {
      if (this.autoBuyEntry2 != null && var1 != null) {
         int var2 = 0;

         while (var2 < var1.length()) {
            int var3 = var1.codePointAt(var2);
            var2 += Character.charCount(var3);
            if (var3 >= 48 && var3 <= 57 && this.text3.length() < 10) {
               this.text3 = this.text3 + (char)var3;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public float getContentHeight() {
      return this.getViewportHeight();
   }

   private float getContentHeight5() {
      return this.getListWidth() - TEXT_16 - this.getScrollHeight();
   }

   private AutoBuy.AutoBuyEntry findEntryAt(List<AutoBuy.AutoBuyEntry> var1, float var2, float var3) {
      float var4 = this.getVisibleRows() * TEXT_79 + (this.getVisibleRows() - 1) * TEXT_80;
      float var5 = this.getHeight() + (this.getScrollHeight() - var4) * TEXT_81;
      float var6 = this.getRowHeight2() + this.value5;
      float var7 = this.getRowHeight2() + this.getContentWidth();
      AutoBuy.AutoBuyEntry var8 = null;
      RenderContext.pushClipRect(this.getHeight() + TEXT_82, this.getRowHeight2(), this.getScrollHeight() - TEXT_83, this.getContentWidth());

      for (int var9 = 0; var9 < var1.size(); var9++) {
         AutoBuy.AutoBuyEntry var10 = (AutoBuy.AutoBuyEntry)var1.get(var9);
         float var11 = var5 + var9 % this.getVisibleRows() * TEXT_84;
         float var12 = var6 + var9 / this.getVisibleRows() * TEXT_85;
         if (!(var12 + TEXT_86 < this.getRowHeight2()) && !(var12 > var7)) {
            boolean var13 = isHovered(var2, var3, var11, var12, TEXT_87, TEXT_88)
               && isHovered(var2, var3, this.getHeight(), this.getRowHeight2(), this.getScrollHeight(), this.getContentWidth())
               && !this.isUnderSearch(var11, var12, TEXT_89, TEXT_90);
            float var14 = this.getCategoryAnimation(this.map, var10, var13, TEXT_91);
            float var15 = this.getCategoryAnimation(this.map2, var10, var10 == this.autoBuyEntry, TEXT_92);
            float var16 = var10.enabled() ? 1.0F : 0.0F;
            float var17 = Math.max(var15, var16 * TEXT_93);
            float var18 = Math.max(var17, var14 * TEXT_94);
            int var19 = ColorHelper.lerpColor(
               ColorHelper.lerpColor(this.getThemeColor(ThemeColor.BACKGROUND), this.getThemeColor(ThemeColor.DEACTIVE_STATE), TEXT_95),
               this.getThemeColor(ThemeColor.SELECTED),
               var18
            );
            float var20 = this.lerpThemeColor(ThemeColor.BACKGROUND, ThemeColor.DEACTIVE_STATE, TEXT_96);
            var20 += (this.getThemeBrightness(ThemeColor.SELECTED) - var20) * var18;
            int var21 = ColorHelper.withAlpha(var19, var20 * (TEXT_97 + var18 * TEXT_98 + var14 * TEXT_99));
            float var22 = var14 * TEXT_100 + var15 * TEXT_101;
            if (var14 > TEXT_102) {
               RenderContext.drawRoundedRect5(var11, var12 - var22, TEXT_103, TEXT_104, TEXT_105, this.getThemeColor(ThemeColor.SHADOW, var14 * TEXT_106));
            }

            RenderContext.drawRoundedRect(var11, var12 - var22, TEXT_107, TEXT_108, TEXT_109, var21);
            float var23 = TEXT_110 + var14 * TEXT_111 + var15 * TEXT_112;
            this.renderItem(var10.stack(), var11 + (TEXT_113 - var23) * TEXT_114, var12 - var22 + (TEXT_115 - var23) * TEXT_116, var23);
            if (var10.enabled()) {
               float var24 = TEXT_117 + TEXT_118 * (float)Math.sin(System.currentTimeMillis() / TEXT_119 + var9);
               RenderContext.drawRoundedRect(
                  var11 + TEXT_120 - TEXT_121, var12 - var22 + TEXT_122, TEXT_123, TEXT_124, TEXT_125, this.getThemeColor(ThemeColor.MAIN, var24)
               );
            }

            if (var13) {
               var8 = var10;
            }
         }
      }

      RenderContext.popState();
      this.renderScrollbar(this.getHeight() + this.getScrollHeight() - TEXT_126, this.value5, this.getRowsHeight(var1.size()), this.getContentWidth());
      return var8;
   }

   private float getPanelX() {
      return this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getSidebarWidth() + TEXT_20;
   }

   private float getContentWidth() {
      return this.getViewportHeight() - TEXT_24 - TEXT_25;
   }

   public AutoBuyPanel(ClickGuiScreen var1) {
      this.animation = new CategoryAnimation(0.0F, TEXT_11, EasingCurves.doubleTransform6);
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.map3 = new HashMap<>();
      this.map4 = new HashMap<>();
      this.autoBuyEntryList = new ArrayList<>();
      this.text3 = "";
      this.clickGuiScreen = var1;
   }

   public boolean handleKey(int var1) {
      if (this.autoBuyEntry2 == null) {
         return false;
      }

      if (var1 == 257 || var1 == 335) {
         this.applyInput();
      } else if (var1 == 256) {
         this.reset();
      } else if (var1 == 259) {
         if (!this.text3.isEmpty()) {
            this.text3 = this.text3.substring(0, this.text3.length() - 1);
         }
      } else if (var1 == 261) {
         this.text3 = "";
      }

      return true;
   }

   private float getContentHeight3() {
      return this.getHeight() + this.getScrollHeight() + TEXT_22;
   }

   private int getInterpolatedColor(float var1, float var2) {
      int var3 = ColorHelper.lerpColor(this.getThemeColor(ThemeColor.BACKGROUND), this.getThemeColor(ThemeColor.DEACTIVE_STATE), var1);
      return ColorHelper.withAlpha(var3, this.lerpThemeColor(ThemeColor.BACKGROUND, ThemeColor.DEACTIVE_STATE, var1) * var2);
   }

   private float getScrollHeight() {
      return (this.getListWidth() - TEXT_13) * TEXT_14 / TEXT_15;
   }

   private int getThemeColor(ThemeColor var1, float var2) {
      return ColorHelper.withAlpha(this.getThemeColor(var1), this.getThemeBrightness(var1) * var2);
   }

   private float getRowsHeight(int var1) {
      int var2 = (var1 + this.getVisibleRows() - 1) / this.getVisibleRows();
      return Math.max(0.0F, var2 * TEXT_204 - TEXT_205);
   }

   private void handleScroll(int var1, int var2) {
      float var3 = Math.max(0.0F, this.getRowsHeight(var1) - this.getContentWidth());
      this.value6 = Math.clamp(this.value6, -var3, 0.0F);
      this.value5 = Math.clamp(this.value5 + (this.value6 - this.value5) * TEXT_32, -var3, 0.0F);
      float var4 = Math.max(0.0F, this.getRowHeight(var2) - this.getContentWidth());
      this.value8 = Math.clamp(this.value8, -var4, 0.0F);
      this.value7 = Math.clamp(this.value7 + (this.value8 - this.value7) * TEXT_33, -var4, 0.0F);
   }

   private float getViewportHeight() {
      return this.clickGuiScreen.getModuleViewportHeight();
   }
}
