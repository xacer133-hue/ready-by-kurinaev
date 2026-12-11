package dev.dimasik.client.system;

import net.minecraft.util.Mth;

public final class MathUtil {
   private static final float value = (float) (Math.PI / 180.0);
   private static final double TEXT_1 = 360.0;
   private static final double TEXT_2 = 2.0;
   private static final double TEXT_3 = 2.0;
   private static final float value2 = (float) Math.PI;
   private static final float value3 = (float) (180.0 / Math.PI);

   public static float easeInOutSine(float var0) {
      return -(Mth.cos(value2 * var0) - 1.0F) / 2.0F;
   }

   public static double mod(double var0, double var2) {
      return (var0 % var2 + var2) % var2;
   }

   private static double wrap(double var0, double var2, double var4) {
      return mod(var2 - var0 + var4 / TEXT_2, var4) - var4 / TEXT_3;
   }

   public static float scale2(float var0) {
      return var0 * value;
   }

   private MathUtil() {
   }

   public static float lerp(float var0, float var1, float var2) {
      return var2 <= 0.0F ? var0 : (var2 >= 1.0F ? var1 : var0 + (var1 - var0) * var2);
   }

   public static double lerp(double var0, double var2, double var4) {
      return var0 + var4 * wrap(var0, var2, TEXT_1);
   }

   public static float scale(float var0) {
      return var0 * value3;
   }
}
