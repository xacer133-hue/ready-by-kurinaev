package dev.dimasik.client.system;

public final class DepthConverter {
   private static final float TEXT_1 = 0.001F;
   private static final float TEXT_2 = 0.5F;

   private DepthConverter() {
   }

   public static float convertDepth(float var0, float var1, float var2, boolean var3) {
      float var4 = var2 / Math.max(var0, TEXT_1) - var1;
      return Math.clamp(var3 ? var4 : (var4 + 1.0F) * TEXT_2, 0.0F, 1.0F);
   }
}
