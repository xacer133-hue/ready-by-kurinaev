package dev.dimasik.client.system;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ThemeColors {
   private static final LinkedHashMap<String, int[]> map = new LinkedHashMap<>();
   private static final String OCEAN = "Ocean";
   private static final double TEXT_1 = 255.0;
   private static final double TEXT_2 = 255.0;
   private static final double TEXT_3 = 13.0;
   private static final double TEXT_4 = 200.0;
   private static final double TEXT_5 = 170.0;
   private static final double TEXT_6 = 13.0;
   private static final double TEXT_7 = 130.0;
   private static final double TEXT_8 = 255.0;
   private static final double TEXT_9 = 255.0;
   private static final double TEXT_10 = 255.0;
   private static final double TEXT_11 = 200.0;
   private static final double TEXT_12 = 255.0;
   private static final double TEXT_13 = 255.0;
   private static final double TEXT_14 = 255.0;
   private static final double TEXT_15 = 255.0;
   private static final double TEXT_16 = 255.0;
   private static final double TEXT_17 = 255.0;
   private static final double TEXT_18 = 255.0;
   private static final double TEXT_19 = 255.0;
   private static final double TEXT_20 = 255.0;
   private static final double TEXT_21 = 255.0;
   private static final double TEXT_22 = 255.0;
   private static final double TEXT_23 = 175.0;
   private static final double TEXT_24 = 150.0;
   private static final double TEXT_25 = 175.0;

   static {
      putColors(
         OCEAN,
         new int[]{
            ColorHelper.packArgb(128, 179, 255, TEXT_1),
            ColorHelper.packArgb(128, 179, 255, TEXT_2),
            ColorHelper.packArgb(255, 255, 255, TEXT_3),
            ColorHelper.packArgb(15, 19, 28, TEXT_4),
            ColorHelper.packArgb(0, 0, 0, TEXT_5),
            ColorHelper.packArgb(255, 255, 255, TEXT_6),
            ColorHelper.packArgb(128, 179, 255, TEXT_7),
            ColorHelper.packArgb(128, 179, 255, TEXT_8),
            ColorHelper.packArgb(5, 8, 15, TEXT_9),
            ColorHelper.packArgb(167, 207, 255, TEXT_10),
            ColorHelper.packArgb(31, 32, 40, TEXT_11),
            ColorHelper.packArgb(206, 207, 210, TEXT_12),
            ColorHelper.packArgb(133, 136, 142, TEXT_13),
            ColorHelper.packArgb(133, 136, 142, TEXT_14),
            ColorHelper.packArgb(236, 236, 237, TEXT_15),
            ColorHelper.packArgb(206, 207, 210, TEXT_16),
            ColorHelper.packArgb(114, 115, 121, TEXT_17),
            ColorHelper.packArgb(114, 115, 121, TEXT_18),
            ColorHelper.packArgb(255, 255, 255, TEXT_19),
            ColorHelper.packArgb(95, 102, 116, TEXT_20),
            ColorHelper.packArgb(255, 255, 255, TEXT_21),
            ColorHelper.packArgb(195, 195, 195, TEXT_22),
            ColorHelper.packArgb(15, 19, 28, TEXT_23),
            ColorHelper.packArgb(15, 19, 28, TEXT_24),
            ColorHelper.packArgb(15, 19, 28, TEXT_25)
         }
      );
   }

   public static Map<String, int[]> getColors() {
      return Collections.unmodifiableMap(map);
   }

   private ThemeColors() {
   }

   private static void putColors(String var0, int[] var1) {
      map.put(var0, var1);
   }
}
