package dev.dimasik.client.system;

public final class SpiralParticles {
   private static final float TEXT_1 = 1.65F;
   private static final float TEXT_2 = 0.15F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_4 = 0.7F;
   private static final float TEXT_5 = 0.2F;
   private static final float TEXT_6 = 1.7F;
   private static final double TEXT_7 = 1.5;
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 0.08F;
   private static final float TEXT_10 = 255.0F;
   private static final float TEXT_11 = 0.22F;
   private static final float TEXT_12 = 1.75F;
   private static final double TEXT_13 = 1.5;
   private static final double TEXT_14 = 30.0;
   private static final float TEXT_15 = 1.08F;

   public static void renderSpiral(float var0, float var1, double var2, float var4, float var5, int var6, SpiralParticles.SpiralParticleDrawer var7) {
      float var8 = var0 * TEXT_1;
      float var9 = var1 - TEXT_2;
      float var10 = Math.max(TEXT_3, TEXT_4 - TEXT_5 * var4);

      for (int var11 = 0; var11 < 360; var11 += 2) {
         double var12 = Math.toRadians(var11 + var2);
         float var14 = (float)(Math.cos(var12) * var8 * var10);
         float var15 = (float)(Math.sin(var12) * var8 * var10);

         for (int var16 = 0; var16 < var6; var16++) {
            float var17 = var9 / TEXT_6 + var9 / 2.0F * (float)Math.cos(Math.toRadians(var2 / TEXT_7 + var16 * 2));
            int var18 = Math.clamp((int)(TEXT_8 * var4 * ((float)var16 / var6) * TEXT_9), 0, 255);
            var7.addParticle(var14, var17, var15, var5, var18);
         }
      }

      int var19 = Math.clamp((int)(TEXT_10 * var4 * TEXT_11), 0, 255);

      for (int var20 = 0; var20 < 360; var20 += 2) {
         double var13 = Math.toRadians(var20 + var2);
         float var21 = (float)(Math.cos(var13) * var8 * var10);
         float var22 = (float)(Math.sin(var13) * var8 * var10);
         float var23 = var9 / TEXT_12 + var9 / 2.0F * (float)Math.cos(Math.toRadians(var2 / TEXT_13 + TEXT_14));
         var7.addParticle(var21, var23, var22, var5 * TEXT_15, var19);
      }
   }

   private SpiralParticles() {
   }

   @FunctionalInterface
   public interface SpiralParticleDrawer {
      void addParticle(float var1, float var2, float var3, float var4, int var5);
   }
}
