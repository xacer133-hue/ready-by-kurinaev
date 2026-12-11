package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.BufferBuilder;
import net.minecraft.util.Mth;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public final class ShapeRenderer {
   private static final int TEXT_1 = 256;
   private static final int TEXT_2 = 18;
   private static final float TEXT_3 = -0.503125F;
   private static final float value = (float)Math.sqrt(ShapeRenderer.TEXT_132) + ShapeRenderer.TEXT_133;
   private static final float TEXT_4 = 0.286F;
   private static final float[] values = new float[257];
   private static final float[] values2 = new float[257];
   private static final float[] values3 = new float[19];
   private static final float[] values4 = new float[19];
   private static final float TEXT_5 = 0.286F;
   private static final int TEXT_6 = 16777215;
   private static final int TEXT_7 = 16777215;
   private static final float TEXT_8 = 0.07F;
   private static final float TEXT_9 = 256.0F;
   private static final float TEXT_10 = 256.0F;
   private static final float TEXT_11 = -0.769105F;
   private static final float TEXT_12 = 0.286F;
   private static final float TEXT_13 = 0.286F;
   private static final float TEXT_14 = 0.035F;
   private static final float TEXT_15 = 0.58F;
   private static final float TEXT_16 = -0.769105F;
   private static final float TEXT_17 = 0.286F;
   private static final float TEXT_18 = 0.286F;
   private static final float TEXT_19 = 0.035F;
   private static final float TEXT_20 = 0.58F;
   private static final float TEXT_21 = -0.503125F;
   private static final float TEXT_22 = 0.286F;
   private static final float TEXT_23 = 0.286F;
   private static final float TEXT_24 = 0.985F;
   private static final float TEXT_25 = -0.503125F;
   private static final float TEXT_26 = 0.286F;
   private static final float TEXT_27 = 0.286F;
   private static final float TEXT_28 = 0.985F;
   private static final float TEXT_29 = 0.055F;
   private static final float TEXT_30 = 0.085F;
   private static final float TEXT_31 = 0.235F;
   private static final float TEXT_32 = 0.155F;
   private static final float TEXT_33 = -0.789125F;
   private static final float TEXT_34 = 0.286F;
   private static final float TEXT_35 = -0.789125F;
   private static final float TEXT_36 = 0.286F;
   private static final float TEXT_37 = 0.42F;
   private static final float TEXT_38 = 0.68F;
   private static final float TEXT_39 = 256.0F;
   private static final float TEXT_40 = 256.0F;
   private static final float TEXT_41 = 0.286F;
   private static final float TEXT_42 = 0.286F;
   private static final float TEXT_43 = 0.055F;
   private static final float TEXT_44 = 0.48F;
   private static final float TEXT_45 = 0.286F;
   private static final float TEXT_46 = 0.286F;
   private static final float TEXT_47 = 0.055F;
   private static final float TEXT_48 = 0.48F;
   private static final float TEXT_49 = 0.286F;
   private static final float TEXT_50 = 0.286F;
   private static final float TEXT_51 = 0.82F;
   private static final float TEXT_52 = 0.286F;
   private static final float TEXT_53 = 0.286F;
   private static final float TEXT_54 = 0.82F;
   private static final float TEXT_55 = 0.972F;
   private static final float TEXT_56 = 1.052F;
   private static final float TEXT_57 = 256.0F;
   private static final float TEXT_58 = 256.0F;
   private static final float TEXT_59 = -0.500625F;
   private static final float TEXT_60 = -1.0F;
   private static final float TEXT_61 = 1.1800001F;
   private static final float TEXT_62 = 0.2F;
   private static final float TEXT_63 = -0.500625F;
   private static final float TEXT_64 = -1.0F;
   private static final float TEXT_65 = 1.1800001F;
   private static final float TEXT_66 = 0.2F;
   private static final float TEXT_67 = -0.500625F;
   private static final float TEXT_68 = -0.045F;
   private static final float TEXT_69 = 1.9200001F;
   private static final float TEXT_70 = -0.500625F;
   private static final float TEXT_71 = -0.045F;
   private static final float TEXT_72 = 1.9200001F;
   private static final float TEXT_73 = 1.072F;
   private static final float TEXT_74 = 0.07F;
   private static final float TEXT_75 = 1.36F;
   private static final float TEXT_76 = 0.38F;
   private static final float TEXT_77 = 256.0F;
   private static final float TEXT_78 = 256.0F;
   private static final float TEXT_79 = -0.77210504F;
   private static final float TEXT_80 = 0.286F;
   private static final float TEXT_81 = 0.286F;
   private static final float TEXT_82 = 2.035F;
   private static final float TEXT_83 = 0.1F;
   private static final float TEXT_84 = -0.77210504F;
   private static final float TEXT_85 = 0.286F;
   private static final float TEXT_86 = 0.286F;
   private static final float TEXT_87 = 2.035F;
   private static final float TEXT_88 = 0.1F;
   private static final float TEXT_89 = -0.504625F;
   private static final float TEXT_90 = 0.286F;
   private static final float TEXT_91 = 0.286F;
   private static final float TEXT_92 = 2.325F;
   private static final float TEXT_93 = -0.504625F;
   private static final float TEXT_94 = 0.286F;
   private static final float TEXT_95 = 0.286F;
   private static final float TEXT_96 = 2.325F;
   private static final float TEXT_97 = 0.97F;
   private static final float TEXT_98 = 1.075F;
   private static final float TEXT_99 = 1.02F;
   private static final float TEXT_100 = 0.44F;
   private static final float TEXT_101 = 0.94F;
   private static final float TEXT_102 = 0.34F;
   private static final float TEXT_103 = 256.0F;
   private static final float TEXT_104 = 256.0F;
   private static final float TEXT_105 = -0.501625F;
   private static final float TEXT_106 = -1.0F;
   private static final float TEXT_107 = 2.02F;
   private static final float TEXT_108 = 0.42F;
   private static final float TEXT_109 = -0.501625F;
   private static final float TEXT_110 = -1.0F;
   private static final float TEXT_111 = 2.02F;
   private static final float TEXT_112 = 0.42F;
   private static final float TEXT_113 = -0.501625F;
   private static final float TEXT_114 = -0.045F;
   private static final float TEXT_115 = 2.72F;
   private static final float TEXT_116 = -0.501625F;
   private static final float TEXT_117 = -0.045F;
   private static final float TEXT_118 = 2.72F;
   private static final float TEXT_119 = -0.500125F;
   private static final float TEXT_120 = 0.122F;
   private static final float TEXT_121 = -0.500125F;
   private static final float TEXT_122 = 2.035F;
   private static final float TEXT_123 = -0.500125F;
   private static final float TEXT_124 = 2.035F;
   private static final float TEXT_125 = 2.995F;
   private static final float TEXT_126 = 0.18F;
   private static final float TEXT_127 = 2.995F;
   private static final float TEXT_128 = 0.18F;
   private static final float value2 = 1.0E-6F;
   private static final float TEXT_129 = 255.0F;
   private static final float TEXT_130 = 255.0F;
   private static final float TEXT_131 = 255.0F;
   private static final double TEXT_132 = 0.17626953F;
   private static final float TEXT_133 = 0.14F;
   private static final float value3 = (float) (Math.PI * 2);
   private static final float TEXT_134 = 256.0F;
   private static final float value4 = (float) (Math.PI * 2);
   private static final float TEXT_135 = 18.0F;

   static {
      for (int var0 = 0; var0 <= 256; var0++) {
         float var1 = value3 * var0 / TEXT_134;
         values2[var0] = (float)Math.sin(var1);
         values[var0] = (float)Math.cos(var1);
      }

      for (int var2 = 0; var2 <= 18; var2++) {
         float var3 = value4 * var2 / TEXT_135;
         values4[var2] = (float)Math.sin(var3);
         values3[var2] = (float)Math.cos(var3);
      }
   }

   private static int drawShape(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = value * TEXT_97;
      float var15 = value * TEXT_98;
      float var16 = value * TEXT_99;
      float var17 = value * TEXT_100;
      float var18 = var5 * TEXT_101;
      float var19 = var5 * TEXT_102;
      int var20 = 0;

      for (int var21 = 0; var21 < 256; var21++) {
         int var22 = var21 + 1;
         float var23 = var21 / TEXT_103;
         float var24 = var22 / TEXT_104;
         var20 += addGradientBox(
            var0,
            var1,
            var2,
            var6,
            var7,
            values[var21] * var14,
            TEXT_105,
            values2[var21] * var14,
            0.0F,
            TEXT_106,
            0.0F,
            var23,
            TEXT_107,
            var8,
            var9,
            var10,
            var18 * TEXT_108,
            values[var22] * var14,
            TEXT_109,
            values2[var22] * var14,
            0.0F,
            TEXT_110,
            0.0F,
            var24,
            TEXT_111,
            var8,
            var9,
            var10,
            var18 * TEXT_112,
            values[var22] * var15,
            TEXT_113,
            values2[var22] * var15,
            values[var22],
            TEXT_114,
            values2[var22],
            var24,
            TEXT_115,
            var11,
            var12,
            var13,
            var18,
            values[var21] * var15,
            TEXT_116,
            values2[var21] * var15,
            values[var21],
            TEXT_117,
            values2[var21],
            var23,
            TEXT_118,
            var11,
            var12,
            var13,
            var18
         );

         for (int var25 = 0; var25 < 18; var25++) {
            float var26 = values4[var25];
            float var27 = values3[var25];
            float var28 = var16 + var27 * var17;
            float var29 = TEXT_119 + var26 * TEXT_120;
            var20 += addGradientBox(
               var0,
               var1,
               var2,
               var6,
               var7,
               values[var21] * var16,
               TEXT_121,
               values2[var21] * var16,
               values[var21],
               0.0F,
               values2[var21],
               var23,
               TEXT_122,
               var8,
               var9,
               var10,
               var19,
               values[var22] * var16,
               TEXT_123,
               values2[var22] * var16,
               values[var22],
               0.0F,
               values2[var22],
               var24,
               TEXT_124,
               var8,
               var9,
               var10,
               var19,
               values[var22] * var28,
               var29,
               values2[var22] * var28,
               values[var22] * var27,
               var26,
               values2[var22] * var27,
               var24,
               TEXT_125,
               var11,
               var12,
               var13,
               var19 * TEXT_126,
               values[var21] * var28,
               var29,
               values2[var21] * var28,
               values[var21] * var27,
               var26,
               values2[var21] * var27,
               var23,
               TEXT_127,
               var11,
               var12,
               var13,
               var19 * TEXT_128
            );
         }
      }

      return var20;
   }

   private static void drawBox(
      BufferBuilder var0,
      Matrix4f var1,
      Matrix3f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      float var16
   ) {
      float var17 = var5 * var3;
      float var18 = -var6 * var4;
      float var19 = var7 * var3;
      float var20 = var8;
      float var21 = -var9;
      float var22 = var10;
      float var23 = var2.m00() * var20 + var2.m10() * var21 + var2.m20() * var22;
      float var24 = var2.m01() * var20 + var2.m11() * var21 + var2.m21() * var22;
      float var25 = var2.m02() * var20 + var2.m12() * var21 + var2.m22() * var22;
      float var26 = var23 * var23 + var24 * var24 + var25 * var25;
      float var27 = var26 <= value2 ? 1.0F : (float)(1.0 / Math.sqrt(var26));
      float var28 = Mth.clamp(var16, 0.0F, 1.0F);
      var0.addVertex(var1, var17, var18, var19)
         .setUv(var11, var12)
         .setColor(var13 / TEXT_129, var14 / TEXT_130, var15 / TEXT_131, var28)
         .setNormal(var23 * var27, var24 * var27, var25 * var27);
   }

   public static int interpolateColor(int[] var0, float var1) {
      float var2 = var1 - (float)Math.floor(var1);
      float var3 = var2 * (var0.length - 1);
      int var4 = Math.min(var0.length - 2, Math.max(0, (int)Math.floor(var3)));
      return lerpColor(var0[var4] & TEXT_6, var0[var4 + 1] & TEXT_7, var3 - var4);
   }

   public static int brighten(int var0, float var1) {
      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      var3 = Math.min(255, Math.round(var3 + (255 - var3) * var2));
      var4 = Math.min(255, Math.round(var4 + (255 - var4) * var2));
      var5 = Math.min(255, Math.round(var5 + (255 - var5) * var2));
      return var3 << 16 | var4 << 8 | var5;
   }

   public static float getValue() {
      return value;
   }

   private static int addGradientBox(
      BufferBuilder var0,
      Matrix4f var1,
      Matrix3f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21,
      float var22,
      float var23,
      float var24,
      int var25,
      int var26,
      int var27,
      float var28,
      float var29,
      float var30,
      float var31,
      float var32,
      float var33,
      float var34,
      float var35,
      float var36,
      int var37,
      int var38,
      int var39,
      float var40,
      float var41,
      float var42,
      float var43,
      float var44,
      float var45,
      float var46,
      float var47,
      float var48,
      int var49,
      int var50,
      int var51,
      float var52
   ) {
      drawBox(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
      drawBox(var0, var1, var2, var3, var4, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27, var28);
      drawBox(var0, var1, var2, var3, var4, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40);
      drawBox(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
      drawBox(var0, var1, var2, var3, var4, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40);
      drawBox(var0, var1, var2, var3, var4, var41, var42, var43, var44, var45, var46, var47, var48, var49, var50, var51, var52);
      return 6;
   }

   public static int lerpColor(int var0, int var1, float var2) {
      var2 = Mth.clamp(var2, 0.0F, 1.0F);
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      int var9 = Math.round(var3 + (var6 - var3) * var2);
      int var10 = Math.round(var4 + (var7 - var4) * var2);
      int var11 = Math.round(var5 + (var8 - var5) * var2);
      return var9 << 16 | var10 << 8 | var11;
   }

   public static int render(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = 0;
      var8 += renderGradientQuad(var0, var1, var2, var3, var4, var5, var6, var7);
      var8 += drawGradientQuad(var0, var1, var2, var3, var4, var5, false, var6, var7);
      return var8 + renderGradient(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private ShapeRenderer() {
   }

   private static int drawGradientQuad(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = value * TEXT_73;
      float var15 = value * TEXT_74 * TEXT_75;
      float var16 = var5 * TEXT_76;
      int var17 = 0;

      for (int var18 = 0; var18 < 256; var18++) {
         int var19 = var18 + 1;
         float var20 = var18 / TEXT_77;
         float var21 = var19 / TEXT_78;
         var17 += addGradientBox(
            var0,
            var1,
            var2,
            var6,
            var7,
            values[var18] * var15,
            TEXT_79,
            values2[var18] * var15,
            values[var18] * TEXT_80,
            -var14,
            values2[var18] * TEXT_81,
            var20,
            TEXT_82,
            var8,
            var9,
            var10,
            var16 * TEXT_83,
            values[var19] * var15,
            TEXT_84,
            values2[var19] * var15,
            values[var19] * TEXT_85,
            -var14,
            values2[var19] * TEXT_86,
            var21,
            TEXT_87,
            var8,
            var9,
            var10,
            var16 * TEXT_88,
            values[var19] * var14,
            TEXT_89,
            values2[var19] * var14,
            values[var19] * TEXT_90,
            -var14,
            values2[var19] * TEXT_91,
            var21,
            TEXT_92,
            var11,
            var12,
            var13,
            var16,
            values[var18] * var14,
            TEXT_93,
            values2[var18] * var14,
            values[var18] * TEXT_94,
            -var14,
            values2[var18] * TEXT_95,
            var20,
            TEXT_96,
            var11,
            var12,
            var13,
            var16
         );
      }

      return var17;
   }

   public static float getText5() {
      return TEXT_5;
   }

   private static int drawGradientQuad(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, boolean var6, float var7, float var8) {
      int var9 = var3 >> 16 & 0xFF;
      int var10 = var3 >> 8 & 0xFF;
      int var11 = var3 & 0xFF;
      int var12 = var4 >> 16 & 0xFF;
      int var13 = var4 >> 8 & 0xFF;
      int var14 = var4 & 0xFF;
      float var15 = var6 ? TEXT_29 : TEXT_30;
      float var16 = var6 ? TEXT_31 : TEXT_32;
      float var17 = value * var15;
      float var18 = value * var16;
      float var19 = TEXT_33 + TEXT_34 * var15;
      float var20 = TEXT_35 + TEXT_36 * var16;
      float var21 = var6 ? 2.0F : 1.0F;
      float var22 = var5 * (var6 ? TEXT_37 : TEXT_38);
      int var23 = 0;

      for (int var24 = 0; var24 < 256; var24++) {
         int var25 = var24 + 1;
         float var26 = var24 / TEXT_39;
         float var27 = var25 / TEXT_40;
         var23 += addGradientBox(
            var0,
            var1,
            var2,
            var7,
            var8,
            values[var24] * var17,
            var19,
            values2[var24] * var17,
            values[var24] * TEXT_41,
            -value,
            values2[var24] * TEXT_42,
            var26,
            var21 + TEXT_43,
            var9,
            var10,
            var11,
            var22 * TEXT_44,
            values[var25] * var17,
            var19,
            values2[var25] * var17,
            values[var25] * TEXT_45,
            -value,
            values2[var25] * TEXT_46,
            var27,
            var21 + TEXT_47,
            var9,
            var10,
            var11,
            var22 * TEXT_48,
            values[var25] * var18,
            var20,
            values2[var25] * var18,
            values[var25] * TEXT_49,
            -value,
            values2[var25] * TEXT_50,
            var27,
            var21 + TEXT_51,
            var12,
            var13,
            var14,
            var22,
            values[var24] * var18,
            var20,
            values2[var24] * var18,
            values[var24] * TEXT_52,
            -value,
            values2[var24] * TEXT_53,
            var26,
            var21 + TEXT_54,
            var12,
            var13,
            var14,
            var22
         );
      }

      return var23;
   }

   private static int renderGradient(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = value * TEXT_55;
      float var15 = value * TEXT_56;
      int var16 = 0;

      for (int var17 = 0; var17 < 256; var17++) {
         int var18 = var17 + 1;
         float var19 = var17 / TEXT_57;
         float var20 = var18 / TEXT_58;
         var16 += addGradientBox(
            var0,
            var1,
            var2,
            var6,
            var7,
            values[var17] * var14,
            TEXT_59,
            values2[var17] * var14,
            0.0F,
            TEXT_60,
            0.0F,
            var19,
            TEXT_61,
            var8,
            var9,
            var10,
            var5 * TEXT_62,
            values[var18] * var14,
            TEXT_63,
            values2[var18] * var14,
            0.0F,
            TEXT_64,
            0.0F,
            var20,
            TEXT_65,
            var8,
            var9,
            var10,
            var5 * TEXT_66,
            values[var18] * var15,
            TEXT_67,
            values2[var18] * var15,
            values[var18],
            TEXT_68,
            values2[var18],
            var20,
            TEXT_69,
            var11,
            var12,
            var13,
            var5,
            values[var17] * var15,
            TEXT_70,
            values2[var17] * var15,
            values[var17],
            TEXT_71,
            values2[var17],
            var19,
            TEXT_72,
            var11,
            var12,
            var13,
            var5
         );
      }

      return var16;
   }

   public static int renderShape(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = 0;
      var8 += drawGradientQuad(var0, var1, var2, var3, var4, var5, var6, var7);
      var8 += drawGradientQuad(var0, var1, var2, var3, var4, var5, true, var6, var7);
      return var8 + drawShape(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private static int renderGradientQuad(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = value * TEXT_8;
      int var15 = 0;

      for (int var16 = 0; var16 < 256; var16++) {
         int var17 = var16 + 1;
         float var18 = var16 / TEXT_9;
         float var19 = var17 / TEXT_10;
         var15 += addGradientBox(
            var0,
            var1,
            var2,
            var6,
            var7,
            values[var16] * var14,
            TEXT_11,
            values2[var16] * var14,
            values[var16] * TEXT_12,
            -value,
            values2[var16] * TEXT_13,
            var18,
            TEXT_14,
            var8,
            var9,
            var10,
            var5 * TEXT_15,
            values[var17] * var14,
            TEXT_16,
            values2[var17] * var14,
            values[var17] * TEXT_17,
            -value,
            values2[var17] * TEXT_18,
            var19,
            TEXT_19,
            var8,
            var9,
            var10,
            var5 * TEXT_20,
            values[var17] * value,
            TEXT_21,
            values2[var17] * value,
            values[var17] * TEXT_22,
            -value,
            values2[var17] * TEXT_23,
            var19,
            TEXT_24,
            var11,
            var12,
            var13,
            var5,
            values[var16] * value,
            TEXT_25,
            values2[var16] * value,
            values[var16] * TEXT_26,
            -value,
            values2[var16] * TEXT_27,
            var18,
            TEXT_28,
            var11,
            var12,
            var13,
            var5
         );
      }

      return var15;
   }
}
