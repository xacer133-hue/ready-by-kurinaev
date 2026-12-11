package dev.dimasik.client.system;

public final class MouseSensitivityModel implements MinecraftAccess {
   private static final String SENSITIVITY_MUST_BE = "Sensitivity must be within 0..1";
   private static final double TEXT_1 = 0.6F;
   private static final double TEXT_2 = 0.2F;
   private static final double TEXT_3 = 8.0;
   private static final float TEXT_4 = 0.15F;
   private static final String INVALID_MOUSE_DELTA = "Invalid mouse delta or gain";
   private static final double TEXT_5 = 0.15F;
   private static final double TEXT_6 = 0.15F;

   public static float toSensitivity(float var0) {
      return computeSensitivity(var0);
   }

   public static float computeDelta(long var0, double var2) {
      return (float)(var0 * var2) * TEXT_4;
   }

   public static float apply(float var0) {
      return toSliderValue(var0);
   }

   public static double convertSensitivity(double var0, boolean var2) {
      if (Double.isFinite(var0) && !(var0 < 0.0) && !(var0 > 1.0)) {
         double var3 = var0 * TEXT_1 + TEXT_2;
         return var3 * var3 * var3 * (var2 ? 1.0 : TEXT_3);
      } else {
         throw new IllegalArgumentException(SENSITIVITY_MUST_BE);
      }
   }

   public static float quantizeDelta(float var0, double var1) {
      if (Float.isFinite(var0) && Double.isFinite(var1) && !(var1 <= 0.0)) {
         double var3 = var1 * TEXT_5;
         return computeDelta(Math.round(var0 / var3), var1);
      } else {
         throw new IllegalArgumentException(INVALID_MOUSE_DELTA);
      }
   }

   public static float computeSensitivity(float var0) {
      return quantizeDelta(var0, getEffectiveSensitivity());
   }

   public static float toSliderValue(float var0) {
      return (float)Math.round(var0 / (getEffectiveSensitivity() * TEXT_6));
   }

   public static double getEffectiveSensitivity() {
      boolean var0 = mc.player != null && !mc.options.smoothCamera && mc.options.getCameraType().isFirstPerson() && mc.player.isScoping();
      return convertSensitivity((Double)mc.options.sensitivity().get(), var0);
   }

   public static float getSensitivity() {
      return getSensitivity4();
   }

   public static float getSensitivity4() {
      return (float)getEffectiveSensitivity();
   }

   private MouseSensitivityModel() {
   }

   public static float getSensitivity2() {
      return getSensitivity3();
   }

   public static float getSensitivity3() {
      return computeDelta(1L, getEffectiveSensitivity());
   }
}
