package dev.dimasik.client.system;

public class SensitivityHelper implements MinecraftAccess {
   private static final double TEXT_1 = 0.502112676056338;
   private static final double TEXT_2 = 1.2;

   public static float convertSensitivity(float var0) {
      return snapSensitivity(var0);
   }

   public static float snapSensitivity(float var0) {
      double var1 = computeSensitivity();
      return var1 <= 0.0 ? var0 : (float)(Math.round(var0 / var1) * var1);
   }

   public static double computeSensitivity() {
      double var0 = (Double)mc.options.sensitivity().get();
      double var2 = TEXT_1;
      return var2 * var2 * var2 * TEXT_2;
   }
}
