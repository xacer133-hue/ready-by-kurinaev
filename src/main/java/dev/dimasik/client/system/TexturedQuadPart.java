package dev.dimasik.client.system;

import org.joml.Vector3f;

public final class TexturedQuadPart extends ModelBone {
   private static final float TEXT_1 = -1.0F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_42 = -1.0F;
   private static final float TEXT_52 = -1.0F;

   public static TexturedQuadPart createQuad(float var0, float var1, float var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return new TexturedQuadPart(var0, var1, var2, var3, var4, var5, var6, var5 + var3, var6 + var4, var7, var8);
   }

   private TexturedQuadPart(float var1, float var2, float var3, int var4, int var5, float var6, float var7, float var8, float var9, int var10, int var11) {
      super(var10, var11, 0, 0);
      float var12 = var1;
      float var13 = var1 + var4;
      float var14 = var2;
      float var15 = var2 + var5;
      float var16 = var3;
      float var17 = var3 + 1.0F;
      this.addQuad(var12, var14, var16, var13, var15, var16, var6, var7, var8, var9, new Vector3f(0.0F, 0.0F, TEXT_1), false);
      this.addQuad(var12, var15, var17, var13, var14, var17, var6, var9, var8, var7, new Vector3f(0.0F, 0.0F, 1.0F), false);
      float var18 = TEXT_2 * (var6 - var8) / var4;
      float var19 = TEXT_3 * (var7 - var9) / var5;

      for (int var20 = 0; var20 < var4; var20++) {
         float var21 = var12 + var20;
         float var22 = var6 + (var8 - var6) * ((float)var20 / var4) - var18;
         this.addQuad(var21, var14, var16, var21, var15, var17, var22, var7, var22, var9, new Vector3f(TEXT_42, 0.0F, 0.0F), false);
      }

      for (int var23 = 0; var23 < var4; var23++) {
         float var26 = var6 + (var8 - var6) * ((float)var23 / var4) - var18;
         float var29 = var12 + (var23 + 1);
         this.addQuad(var29, var15, var16, var29, var14, var17, var26, var9, var26, var7, new Vector3f(1.0F, 0.0F, 0.0F), false);
      }

      for (int var24 = 0; var24 < var5; var24++) {
         float var27 = var7 + (var9 - var7) * ((float)var24 / var5) - var19;
         float var30 = var14 + (var24 + 1);
         this.addQuad(var12, var30, var16, var13, var30, var17, var6, var27, var8, var27, new Vector3f(0.0F, 1.0F, 0.0F), true);
      }

      for (int var25 = 0; var25 < var5; var25++) {
         float var28 = var14 + var25;
         float var31 = var7 + (var9 - var7) * ((float)var25 / var5) - var19;
         this.addQuad(var13, var28, var16, var12, var28, var17, var8, var31, var6, var31, new Vector3f(0.0F, TEXT_52, 0.0F), true);
      }
   }

   private void addQuad(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, Vector3f var11, boolean var12
   ) {
      float[][] var13 = new float[][]{{var4, var2, var3}, {var1, var2, var12 ? var3 : var6}, {var1, var5, var6}, {var4, var5, var12 ? var6 : var3}};
      this.buildVertices(var13, var7, var8, var9, var10, var11);
   }
}
