package dev.dimasik.client.system;

import lombok.Generated;

public final class TimerSpeed {
   private static volatile float value = 1.0F;
   private static volatile float value2 = 1.0F;
   private static volatile long time;
   private static final long TEXT_1 = 1000000L;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void reset() {
      time = 0L;
      value2 = 1.0F;
   }

   public static void setValue(float var0) {
      value = var0;
   }

   @Generated
   private TimerSpeed() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void setTimer(float var0, long var1) {
      value2 = var0;
      time = System.nanoTime() + var1 * TEXT_1;
   }

   public static float getSpeed() {
      long var0 = time;
      if (var0 != 0L) {
         if (System.nanoTime() < var0) {
            return value2;
         }

         time = 0L;
         value2 = 1.0F;
      }

      return value;
   }
}
