package dev.dimasik.client.system;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.Generated;

public final class ColorPalette {
   private static final List<ColorPalette.PaletteDefinition> paletteDefinitionList = new ArrayList<>();
   private static final double TEXT_1 = 255.0;
   private static final double TEXT_2 = 255.0;
   private static final double TEXT_3 = 255.0;
   private static final double TEXT_4 = 255.0;
   private static final double TEXT_5 = 255.0;
   private static final String RADUZHNAYA = "Радужная";
   private static final float TEXT_6 = 0.85F;
   private static final float TEXT_7 = 0.16F;
   private static final float TEXT_8 = 0.08F;
   private static final float TEXT_9 = 0.1F;
   private static final long TEXT_10 = 5000L;
   private static final float TEXT_11 = 5000.0F;
   private static final double TEXT_12 = 200.0;
   private static final double TEXT_13 = 175.0;
   private static final double TEXT_14 = 150.0;
   private static final double TEXT_15 = 170.0;
   private static final double TEXT_16 = 255.0;
   private static final double TEXT_17 = 200.0;
   private static final double TEXT_18 = 255.0;
   private static final double TEXT_19 = 13.0;
   private static final double TEXT_20 = 13.0;
   private static final double TEXT_21 = 130.0;
   private static final double TEXT_22 = 255.0;
   private static final double TEXT_23 = 255.0;
   private static final double TEXT_24 = 255.0;
   private static final double TEXT_25 = 255.0;
   private static final double TEXT_26 = 255.0;
   private static final double TEXT_27 = 255.0;
   private static final double TEXT_28 = 255.0;
   private static final double TEXT_29 = 255.0;
   private static final double TEXT_30 = 255.0;
   private static final double TEXT_31 = 255.0;
   private static final double TEXT_32 = 255.0;
   private static final String ALYY = "Алый";
   private static final String KORALL = "Коралл";
   private static final String YANTAR = "Янтарь";
   private static final String LAYM = "Лайм";
   private static final String IZUMRUD = "Изумруд";
   private static final String MYATA = "Мята";
   private static final String BIRYUZA = "Бирюза";
   private static final String SKY = "Небо";
   private static final String LAZUR = "Лазурь";
   private static final String INDIGO = "Индиго";
   private static final String FIALKA = "Фиалка";
   private static final String ORKHIDEYA = "Орхидея";
   private static final String ROZA = "Роза";
   private static final String STAL = "Сталь";
   private static final String SNOW = "Снег";
   private static final String RUBIN = "Рубин";
   private static final String PERSIK = "Персик";
   private static final String ZOLOTO = "Золото";
   private static final String OLIVA = "Олива";
   private static final String AKVAMARIN = "Аквамарин";
   private static final String KOBALT = "Кобальт";
   private static final String SLIVA = "Слива";
   private static final String FUKSIYA = "Фуксия";
   private static final String SHOKOLAD = "Шоколад";
   private static final String GRAFIT = "Графит";
   private static final String RADUZHNAYA2 = "Радужная";
   private static final String SINIY_KRASNYY = "Синий + Красный";
   private static final String OKEAN_ZAKAT = "Океан + Закат";
   private static final String LED_PLAMYA = "Лед + Пламя";
   private static final String MYATA_MALINA = "Мята + Малина";
   private static final String LAVANDA_PERSIK = "Лаванда + Персик";
   private static final String IZUMRUD_ZOLOTO = "Изумруд + Золото";
   private static final String NIGHT_NEON = "Ночь + Неон";
   private static final String SAKURA_INDIGO = "Сакура + Индиго";
   private static final String TSIAN_PURPUR = "Циан + Пурпур";
   private static final String LAYM_ULTRA = "Лайм + Ультра";
   private static final String KOBALT_YANTAR = "Кобальт + Янтарь";
   private static final String VINO_LED = "Вино + Лёд";
   private static final String LES_ZARYA = "Лес + Заря";
   private static final String GLUBINA_KORALL = "Глубина + Коралл";
   private static final String FIOLET_BIRYUZA = "Фиолет + Бирюза";
   private static final String RUBIN_LED = "Рубин + Лёд";
   private static final String MANGO_INDIGO = "Манго + Индиго";
   private static final String OLIVA_KORALL = "Олива + Коралл";
   private static final String CHERNIKA_LIMON = "Черника + Лимон";
   private static final String GRAFIT_NEON = "Графит + Неон";
   private static final String SHOKOLAD_MYATA = "Шоколад + Мята";
   private static final String FUKSIYA_TSIAN = "Фуксия + Циан";
   private static final String ZOLOTO_FIOLET = "Золото + Фиолет";
   private static final String AKVA_ROZA = "Аква + Роза";
   private static final String SLIVA_YANTAR = "Слива + Янтарь";

   public static List<ColorPalette.PaletteDefinition> getAllPalettes() {
      return Collections.unmodifiableList(paletteDefinitionList);
   }

   public static List<ColorPalette.PaletteDefinition> getPalettes(ColorPalette.PaletteMode var0) {
      ArrayList var1 = new ArrayList();

      for (ColorPalette.PaletteDefinition var3 : paletteDefinitionList) {
         if (var3.getPaletteMode() == var0) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static void addDualPalette(String var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      paletteDefinitionList.add(
         new ColorPalette.PaletteDefinition(
            var0,
            ColorPalette.PaletteMode.DUAL,
            ColorHelper.packArgb(var1, var2, var3, TEXT_4),
            ColorHelper.packArgb(var4, var5, var6, TEXT_5)
         )
      );
   }

   private static void addSolidPalette(String var0, int var1, int var2, int var3) {
      int var4 = ColorHelper.packArgb(var1, var2, var3, TEXT_1);
      paletteDefinitionList.add(new ColorPalette.PaletteDefinition(var0, ColorPalette.PaletteMode.SOLID, var4, var4));
   }

   private static int clamp(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static void addDefaultPalette(String var0) {
      paletteDefinitionList.add(
         new ColorPalette.PaletteDefinition(
            var0,
            ColorPalette.PaletteMode.SOLID,
            ColorHelper.packArgb(255, 90, 160, TEXT_2),
            ColorHelper.packArgb(80, 210, 255, TEXT_3),
            true
         )
      );
   }

   private static int[] buildPalette(int var0, int var1) {
      int var2 = ColorHelper.getRed(var0);
      int var3 = ColorHelper.getGreen(var0);
      int var4 = ColorHelper.getBlue(var0);
      int var5 = clamp(8 + var2 / 14, 8, 40);
      int var6 = clamp(10 + var3 / 14, 10, 42);
      int var7 = clamp(14 + var4 / 12, 14, 48);
      int var8 = ColorHelper.packArgb(var5, var6, var7, TEXT_12);
      int var9 = ColorHelper.packArgb(var5, var6, var7, TEXT_13);
      int var10 = ColorHelper.packArgb(var5, var6, var7, TEXT_14);
      int var11 = ColorHelper.packArgb(0, 0, 0, TEXT_15);
      int var12 = ColorHelper.packArgb(clamp(var5 - 4, 4, 30), clamp(var6 - 4, 4, 30), clamp(var7 - 4, 4, 32), TEXT_16);
      int var13 = ColorHelper.packArgb(clamp(var5 + 16, 20, 55), clamp(var6 + 14, 20, 55), clamp(var7 + 18, 24, 60), TEXT_17);
      int var14 = ColorHelper.packArgb(clamp(var2 + 35, 0, 255), clamp(var3 + 30, 0, 255), clamp(var4 + 30, 0, 255), TEXT_18);
      return new int[]{
         var0,
         var1,
         ColorHelper.packArgb(255, 255, 255, TEXT_19),
         var8,
         var11,
         ColorHelper.packArgb(255, 255, 255, TEXT_20),
         ColorHelper.packArgb(var2, var3, var4, TEXT_21),
         var0,
         var12,
         var14,
         var13,
         ColorHelper.packArgb(206, 207, 210, TEXT_22),
         ColorHelper.packArgb(133, 136, 142, TEXT_23),
         ColorHelper.packArgb(133, 136, 142, TEXT_24),
         ColorHelper.packArgb(236, 236, 237, TEXT_25),
         ColorHelper.packArgb(206, 207, 210, TEXT_26),
         ColorHelper.packArgb(114, 115, 121, TEXT_27),
         ColorHelper.packArgb(114, 115, 121, TEXT_28),
         ColorHelper.packArgb(255, 255, 255, TEXT_29),
         ColorHelper.packArgb(95, 102, 116, TEXT_30),
         ColorHelper.packArgb(255, 255, 255, TEXT_31),
         ColorHelper.packArgb(195, 195, 195, TEXT_32),
         var9,
         var10,
         var9
      };
   }

   public static int getThemeAccent(ThemeColor var0, int var1) {
      float var2 = switch (var0) {
         case MAIN_TWO -> TEXT_7;
         case CIRCLE -> TEXT_8;
         case SCROLL -> TEXT_9;
         default -> 0.0F;
      };
      return getRainbowColor(var2, var1);
   }

   public static int getRainbowColor(float var0, int var1) {
      float var2 = (getCyclePhase() + var0) % 1.0F;
      if (var2 < 0.0F) {
         var2++;
      }

      int var3 = Color.HSBtoRGB(var2, TEXT_6, 1.0F);
      return ColorHelper.packArgb(ColorHelper.getRed(var3), ColorHelper.getGreen(var3), ColorHelper.getBlue(var3), var1);
   }

   private ColorPalette() {
   }

   public static boolean isRainbow(String var0) {
      return var0 != null && RADUZHNAYA.equalsIgnoreCase(var0.trim());
   }

   static {
      addSolidPalette(ALYY, 220, 60, 60);
      addSolidPalette(KORALL, 255, 112, 96);
      addSolidPalette(YANTAR, 245, 166, 35);
      addSolidPalette(LAYM, 140, 220, 70);
      addSolidPalette(IZUMRUD, 46, 204, 113);
      addSolidPalette(MYATA, 80, 220, 180);
      addSolidPalette(BIRYUZA, 45, 190, 200);
      addSolidPalette(SKY, 100, 180, 255);
      addSolidPalette(LAZUR, 64, 120, 255);
      addSolidPalette(INDIGO, 110, 90, 255);
      addSolidPalette(FIALKA, 170, 100, 255);
      addSolidPalette(ORKHIDEYA, 220, 100, 200);
      addSolidPalette(ROZA, 255, 105, 150);
      addSolidPalette(STAL, 150, 165, 185);
      addSolidPalette(SNOW, 230, 235, 245);
      addSolidPalette(RUBIN, 190, 30, 70);
      addSolidPalette(PERSIK, 255, 160, 110);
      addSolidPalette(ZOLOTO, 230, 190, 50);
      addSolidPalette(OLIVA, 140, 170, 50);
      addSolidPalette(AKVAMARIN, 50, 210, 190);
      addSolidPalette(KOBALT, 40, 80, 210);
      addSolidPalette(SLIVA, 130, 60, 150);
      addSolidPalette(FUKSIYA, 255, 50, 180);
      addSolidPalette(SHOKOLAD, 140, 85, 50);
      addSolidPalette(GRAFIT, 90, 100, 115);
      addDefaultPalette(RADUZHNAYA2);
      addDualPalette(SINIY_KRASNYY, 80, 150, 255, 230, 70, 70);
      addDualPalette(OKEAN_ZAKAT, 64, 170, 220, 255, 120, 70);
      addDualPalette(LED_PLAMYA, 140, 210, 255, 255, 90, 50);
      addDualPalette(MYATA_MALINA, 70, 220, 180, 235, 70, 120);
      addDualPalette(LAVANDA_PERSIK, 170, 130, 255, 255, 170, 120);
      addDualPalette(IZUMRUD_ZOLOTO, 40, 190, 120, 245, 190, 50);
      addDualPalette(NIGHT_NEON, 90, 110, 255, 0, 245, 180);
      addDualPalette(SAKURA_INDIGO, 255, 140, 180, 100, 90, 230);
      addDualPalette(TSIAN_PURPUR, 40, 210, 230, 200, 70, 220);
      addDualPalette(LAYM_ULTRA, 160, 240, 60, 90, 80, 255);
      addDualPalette(KOBALT_YANTAR, 50, 100, 230, 255, 170, 40);
      addDualPalette(VINO_LED, 180, 50, 90, 150, 210, 255);
      addDualPalette(LES_ZARYA, 50, 160, 90, 255, 130, 80);
      addDualPalette(GLUBINA_KORALL, 40, 80, 180, 255, 110, 100);
      addDualPalette(FIOLET_BIRYUZA, 150, 80, 255, 50, 210, 200);
      addDualPalette(RUBIN_LED, 190, 30, 70, 160, 210, 255);
      addDualPalette(MANGO_INDIGO, 255, 160, 40, 90, 80, 230);
      addDualPalette(OLIVA_KORALL, 130, 165, 50, 255, 110, 100);
      addDualPalette(CHERNIKA_LIMON, 80, 70, 180, 235, 220, 60);
      addDualPalette(GRAFIT_NEON, 90, 100, 120, 0, 255, 170);
      addDualPalette(SHOKOLAD_MYATA, 140, 85, 50, 70, 220, 180);
      addDualPalette(FUKSIYA_TSIAN, 255, 50, 180, 40, 220, 230);
      addDualPalette(ZOLOTO_FIOLET, 230, 190, 50, 150, 80, 255);
      addDualPalette(AKVA_ROZA, 40, 200, 200, 255, 105, 150);
      addDualPalette(SLIVA_YANTAR, 130, 60, 150, 245, 166, 35);
   }

   public static float getCyclePhase() {
      return (float)(System.currentTimeMillis() % TEXT_10) / TEXT_11;
   }

   public static final class PaletteDefinition {
      public final String text;
      public final ColorPalette.PaletteMode paletteMode;
      public final int[] counts;
      public final int count;
      public final int count2;
      public final boolean enabled;

      @Generated
      public int[] getCounts() {
         return this.counts;
      }

      public PaletteDefinition(String var1, ColorPalette.PaletteMode var2, int var3, int var4, boolean var5) {
         this.text = var1;
         this.paletteMode = var2;
         this.count = var3;
         this.count2 = var4;
         this.enabled = var5;
         this.counts = ColorPalette.buildPalette(var3, var4);
      }

      public PaletteDefinition(String var1, ColorPalette.PaletteMode var2, int var3, int var4) {
         this(var1, var2, var3, var4, false);
      }

      @Generated
      public String getText() {
         return this.text;
      }

      @Generated
      public ColorPalette.PaletteMode getPaletteMode() {
         return this.paletteMode;
      }

      @Generated
      public int getCount2() {
         return this.count2;
      }

      @Generated
      public int getCount() {
         return this.count;
      }

      @Generated
      public boolean getEnabled() {
         return this.enabled;
      }
   }

   public enum PaletteMode {
      SOLID("Однотонные"),
      DUAL("Двухцветные");

      public final String text2;

      PaletteMode(String var3) {
         this.text2 = var3;
      }

      @Generated
      public String getText2() {
         return this.text2;
      }
   }
}
