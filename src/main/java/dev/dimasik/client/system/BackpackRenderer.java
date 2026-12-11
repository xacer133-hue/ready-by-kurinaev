package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.resources.Identifier;
import org.joml.Vector3f;

public final class BackpackRenderer {
   public static final Identifier identifier = Identifier.fromNamespaceAndPath(BackpackRenderer.DIMASIK, BackpackRenderer.TEXTURES_COSMETICS_BACKPACKS);
   public static final Identifier identifier2 = Identifier.fromNamespaceAndPath(BackpackRenderer.DIMASIK2, BackpackRenderer.TEXTURES_COSMETICS_BACKPACKS2);
   private static final float TEXT_1 = 3.0F;
   private static final float TEXT_2 = 6.0F;
   private static final float TEXT_3 = 13.0F;
   private static final float TEXT_4 = 9.0F;
   private static final float TEXT_5 = 11.0F;
   private static final float TEXT_6 = 2.5F;
   private static final float TEXT_7 = 4.0F;
   private static final float TEXT_8 = 7.5F;
   private static final float TEXT_9 = 6.5F;
   private static final float TEXT_10 = 7.5F;
   private static final float TEXT_11 = 4.0F;
   private static final float TEXT_12 = 12.5F;
   private static final float TEXT_13 = 6.5F;
   private static final float TEXT_14 = 2.5F;
   private static final float TEXT_15 = 6.5F;
   private static final float TEXT_16 = 7.5F;
   private static final float TEXT_17 = 11.0F;
   private static final float TEXT_18 = 10.0F;
   private static final float TEXT_19 = 6.5F;
   private static final float TEXT_20 = 15.0F;
   private static final float TEXT_21 = 11.0F;
   private static final float TEXT_22 = 7.5F;
   private static final float TEXT_23 = 6.5F;
   private static final float TEXT_24 = 10.0F;
   private static final float TEXT_25 = 11.0F;
   private static final float TEXT_26 = 6.5F;
   private static final float TEXT_27 = 2.5F;
   private static final float TEXT_28 = 11.0F;
   private static final float TEXT_29 = 4.0F;
   private static final float TEXT_30 = 4.0F;
   private static final float TEXT_31 = 12.0F;
   private static final float TEXT_32 = 7.0F;
   private static final float TEXT_33 = 6.0F;
   private static final float TEXT_34 = 5.0F;
   private static final float TEXT_35 = 11.0F;
   private static final float TEXT_36 = 9.0F;
   private static final float TEXT_37 = 12.0F;
   private static final float TEXT_38 = 11.0F;
   private static final float TEXT_39 = 5.0F;
   private static final float TEXT_40 = 12.0F;
   private static final float TEXT_41 = 12.0F;
   private static final float TEXT_42 = 5.0F;
   private static final float TEXT_43 = 15.0F;
   private static final float TEXT_44 = 5.0F;
   private static final float TEXT_45 = 12.0F;
   private static final float TEXT_46 = 6.0F;
   private static final float TEXT_47 = 15.0F;
   private static final float TEXT_48 = 12.0F;
   private static final float TEXT_49 = 15.0F;
   private static final float TEXT_50 = 11.0F;
   private static final float TEXT_51 = 11.0F;
   private static final float TEXT_52 = 11.5F;
   private static final float TEXT_53 = 11.5F;
   private static final float TEXT_54 = 10.5F;
   private static final float TEXT_55 = 11.0F;
   private static final float TEXT_56 = 11.0F;
   private static final float TEXT_57 = 11.5F;
   private static final float TEXT_58 = 10.5F;
   private static final float TEXT_59 = 11.5F;
   private static final float TEXT_60 = 11.0F;
   private static final float TEXT_61 = 15.5F;
   private static final float TEXT_62 = 10.0F;
   private static final float TEXT_63 = 11.5F;
   private static final float TEXT_64 = 10.5F;
   private static final float TEXT_65 = 15.5F;
   private static final float TEXT_66 = 11.0F;
   private static final float TEXT_67 = 11.5F;
   private static final float TEXT_68 = 11.5F;
   private static final float TEXT_69 = 15.5F;
   private static final float TEXT_70 = 4.0F;
   private static final float TEXT_71 = 3.0F;
   private static final float TEXT_72 = 11.0F;
   private static final float TEXT_73 = 5.0F;
   private static final float TEXT_74 = 11.0F;
   private static final float TEXT_75 = 12.0F;
   private static final float TEXT_76 = 11.0F;
   private static final float TEXT_77 = 3.0F;
   private static final float TEXT_78 = 11.0F;
   private static final float TEXT_79 = 12.0F;
   private static final float TEXT_80 = 11.0F;
   private static final float TEXT_81 = 12.0F;
   private static final float TEXT_82 = 3.0F;
   private static final float TEXT_83 = 9.0F;
   private static final float TEXT_84 = 6.0F;
   private static final float TEXT_85 = 13.0F;
   private static final float TEXT_86 = 12.0F;
   private static final float TEXT_87 = 11.0F;
   private static final float TEXT_88 = 7.5F;
   private static final float TEXT_89 = 12.5F;
   private static final float TEXT_90 = 2.5F;
   private static final float TEXT_91 = 2.5F;
   private static final float TEXT_92 = 7.5F;
   private static final float TEXT_93 = 2.5F;
   private static final float TEXT_94 = 2.5F;
   private static final float TEXT_95 = 2.5F;
   private static final float TEXT_96 = 7.5F;
   private static final float TEXT_97 = 4.0F;
   private static final float TEXT_98 = 10.0F;
   private static final float TEXT_99 = 2.5F;
   private static final float TEXT_100 = 15.0F;
   private static final float TEXT_101 = 4.0F;
   private static final float TEXT_102 = 7.5F;
   private static final float TEXT_103 = 2.5F;
   private static final float TEXT_104 = 10.0F;
   private static final float TEXT_105 = 4.0F;
   private static final float TEXT_106 = 2.5F;
   private static final float TEXT_107 = 2.5F;
   private static final float TEXT_108 = 4.0F;
   private static final float TEXT_109 = 4.0F;
   private static final float TEXT_110 = 3.995F;
   private static final float TEXT_111 = 12.0F;
   private static final float TEXT_112 = 7.0F;
   private static final float TEXT_113 = 12.0F;
   private static final float TEXT_114 = 5.0F;
   private static final float TEXT_115 = 15.0F;
   private static final float TEXT_116 = 3.0F;
   private static final float TEXT_117 = 9.0F;
   private static final float TEXT_118 = 5.995F;
   private static final float TEXT_119 = 13.0F;
   private static final float TEXT_120 = 12.0F;
   private static final float TEXT_121 = 2.5F;
   private static final float TEXT_122 = 2.5F;
   private static final float TEXT_123 = 7.5F;
   private static final float TEXT_124 = 4.0F;
   private static final float TEXT_125 = 16.0F;
   private static final float TEXT_126 = 16.0F;
   private static final float TEXT_127 = 16.0F;
   private static final float TEXT_128 = 16.0F;
   private static final float TEXT_129 = 16.0F;
   private static final float TEXT_130 = 16.0F;
   private static final float TEXT_131 = 16.0F;
   private static final float TEXT_132 = 16.0F;
   private static final float TEXT_133 = 8.0F;
   private static final float TEXT_134 = 16.0F;
   private static final float TEXT_135 = 8.0F;
   private static final float TEXT_136 = 16.0F;
   private static final float TEXT_137 = 12.0F;
   private static final float TEXT_138 = 16.0F;
   private static final float TEXT_139 = 12.0F;
   private static final float TEXT_140 = 16.0F;
   private static final float TEXT_141 = 8.0F;
   private static final float TEXT_142 = 16.0F;
   private static final float TEXT_143 = 8.0F;
   private static final float TEXT_144 = 16.0F;
   private static final float TEXT_145 = -1.0F;
   private static final float TEXT_146 = -1.0F;
   private static final float TEXT_147 = -1.0F;
   private static final float TEXT_148 = 8.0F;
   private static final float TEXT_149 = 16.0F;
   private static final float TEXT_150 = 8.0F;
   private static final float TEXT_151 = 16.0F;
   private static final float TEXT_152 = 12.0F;
   private static final float TEXT_153 = 16.0F;
   private static final float TEXT_154 = 12.0F;
   private static final float TEXT_155 = 16.0F;
   private static final float TEXT_156 = 8.0F;
   private static final float TEXT_157 = 16.0F;
   private static final float TEXT_158 = -1.0F;
   private static final String DIMASIK = "dimasik";
   private static final String TEXTURES_COSMETICS_BACKPACKS = "textures/cosmetics/backpacks/backpack.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String TEXTURES_COSMETICS_BACKPACKS2 = "textures/cosmetics/backpacks/backpack_overlay.png";

   public static void renderDyed(PoseStack var0, VertexConsumer var1, int var2, int var3, DyeColor var4, float var5) {
      float var6 = var4.getRed();
      float var7 = var4.getBlue2();
      float var8 = var4.getBlue();
      renderCubeFaces(
         var0,
         var1,
         TEXT_1,
         0.0F,
         TEXT_2,
         TEXT_3,
         TEXT_4,
         TEXT_5,
         createUvRect(TEXT_6, TEXT_7, TEXT_8, TEXT_9, true),
         createUvRect(TEXT_10, TEXT_11, TEXT_12, TEXT_13, true),
         createUvRect(TEXT_14, TEXT_15, TEXT_16, TEXT_17),
         createUvRect(TEXT_18, TEXT_19, TEXT_20, TEXT_21),
         createUvRect(TEXT_22, TEXT_23, TEXT_24, TEXT_25),
         createUvRect(0.0F, TEXT_26, TEXT_27, TEXT_28),
         var2,
         var3,
         var6,
         var7,
         var8,
         var5
      );
      renderCubeFaces(
         var0,
         var1,
         TEXT_29,
         1.0F,
         TEXT_30,
         TEXT_31,
         TEXT_32,
         TEXT_33,
         createUvRect(TEXT_34, TEXT_35, TEXT_36, TEXT_37, true),
         createUvRect(1.0F, TEXT_38, TEXT_39, TEXT_40, true),
         createUvRect(1.0F, TEXT_41, TEXT_42, TEXT_43),
         null,
         createUvRect(TEXT_44, TEXT_45, TEXT_46, TEXT_47),
         createUvRect(0.0F, TEXT_48, 1.0F, TEXT_49),
         var2,
         var3,
         var6,
         var7,
         var8,
         var5
      );
      BackpackRenderer.BackpackUvRect var9 = createUvRect(TEXT_50, TEXT_51, TEXT_52, TEXT_53, true);
      BackpackRenderer.BackpackUvRect var10 = createUvRect(TEXT_54, TEXT_55, TEXT_56, TEXT_57, true);
      BackpackRenderer.BackpackUvRect var11 = createUvRect(TEXT_58, TEXT_59, TEXT_60, TEXT_61);
      BackpackRenderer.BackpackUvRect var12 = createUvRect(TEXT_62, TEXT_63, TEXT_64, TEXT_65);
      BackpackRenderer.BackpackUvRect var13 = createUvRect(TEXT_66, TEXT_67, TEXT_68, TEXT_69);
      renderCubeFaces(var0, var1, TEXT_70, TEXT_71, TEXT_72, TEXT_73, TEXT_74, TEXT_75, var9, var10, null, var11, var12, var13, var2, var3, var6, var7, var8, var5);
      renderCubeFaces(var0, var1, TEXT_76, TEXT_77, TEXT_78, TEXT_79, TEXT_80, TEXT_81, var9, var10, null, var11, var12, var13, var2, var3, var6, var7, var8, var5);
      renderCubeFaces(
         var0,
         var1,
         TEXT_82,
         TEXT_83,
         TEXT_84,
         TEXT_85,
         TEXT_86,
         TEXT_87,
         createUvRect(TEXT_88, 0.0F, TEXT_89, TEXT_90, true),
         createUvRect(TEXT_91, 0.0F, TEXT_92, TEXT_93, true),
         createUvRect(TEXT_94, TEXT_95, TEXT_96, TEXT_97),
         createUvRect(TEXT_98, TEXT_99, TEXT_100, TEXT_101),
         createUvRect(TEXT_102, TEXT_103, TEXT_104, TEXT_105),
         createUvRect(0.0F, TEXT_106, TEXT_107, TEXT_108),
         var2,
         var3,
         var6,
         var7,
         var8,
         var5
      );
   }

   private static BackpackRenderer.BackpackUvRect createUvRect(float var0, float var1, float var2, float var3, boolean var4) {
      return new BackpackRenderer.BackpackUvRect(var0 / TEXT_129, var1 / TEXT_130, var2 / TEXT_131, var3 / TEXT_132, var4);
   }

   private static void renderQuad(
      PoseStack var0,
      VertexConsumer var1,
      BackpackRenderer.BackpackUvRect var2,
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
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      int var18,
      int var19,
      float var20,
      float var21,
      float var22,
      float var23
   ) {
      if (var2 != null) {
         Pose var24 = var0.last();
         Vector3f var25 = var24.normal().transform(new Vector3f(var15, var16, var17)).normalize();
         if (var2.rotate) {
            addVertex(var24, var1, var3, var4, var5, var2.u1, var2.v1, var25, var18, var19, var20, var21, var22, var23);
            addVertex(var24, var1, var6, var7, var8, var2.u1, var2.v0, var25, var18, var19, var20, var21, var22, var23);
            addVertex(var24, var1, var9, var10, var11, var2.u0, var2.v0, var25, var18, var19, var20, var21, var22, var23);
            addVertex(var24, var1, var12, var13, var14, var2.u0, var2.v1, var25, var18, var19, var20, var21, var22, var23);
         } else {
            addVertex(var24, var1, var3, var4, var5, var2.u0, var2.v0, var25, var18, var19, var20, var21, var22, var23);
            addVertex(var24, var1, var6, var7, var8, var2.u0, var2.v1, var25, var18, var19, var20, var21, var22, var23);
            addVertex(var24, var1, var9, var10, var11, var2.u1, var2.v1, var25, var18, var19, var20, var21, var22, var23);
            addVertex(var24, var1, var12, var13, var14, var2.u1, var2.v0, var25, var18, var19, var20, var21, var22, var23);
         }
      }
   }

   private BackpackRenderer() {
   }

   private static void addVertex(
      Pose var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Vector3f var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      Vector3f var14 = var0.pose().transformPosition(new Vector3f(var2, var3, var4));
      var1.addVertex(var14.x, var14.y, var14.z)
         .setColor(var10, var11, var12, var13)
         .setUv(var5, var6)
         .setOverlay(var9)
         .setLight(var8)
         .setNormal(var7.x, var7.y, var7.z);
   }

   public static void renderBackpack(PoseStack var0, VertexConsumer var1, int var2, int var3, float var4) {
      drawUvQuad(var0, var1, TEXT_109, 1.0F, TEXT_110, TEXT_111, TEXT_112, createUvRect(1.0F, TEXT_113, TEXT_114, TEXT_115), var2, var3, 1.0F, 1.0F, 1.0F, var4);
      drawUvQuad(var0, var1, TEXT_116, TEXT_117, TEXT_118, TEXT_119, TEXT_120, createUvRect(TEXT_121, TEXT_122, TEXT_123, TEXT_124), var2, var3, 1.0F, 1.0F, 1.0F, var4);
   }

   private static BackpackRenderer.BackpackUvRect createUvRect(float var0, float var1, float var2, float var3) {
      return new BackpackRenderer.BackpackUvRect(var0 / TEXT_125, var1 / TEXT_126, var2 / TEXT_127, var3 / TEXT_128, false);
   }

   private static void renderCubeFaces(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      BackpackRenderer.BackpackUvRect var8,
      BackpackRenderer.BackpackUvRect var9,
      BackpackRenderer.BackpackUvRect var10,
      BackpackRenderer.BackpackUvRect var11,
      BackpackRenderer.BackpackUvRect var12,
      BackpackRenderer.BackpackUvRect var13,
      int var14,
      int var15,
      float var16,
      float var17,
      float var18,
      float var19
   ) {
      float var20 = (var2 - TEXT_133) / TEXT_134;
      float var21 = (var5 - TEXT_135) / TEXT_136;
      float var22 = (TEXT_137 - var6) / TEXT_138;
      float var23 = (TEXT_139 - var3) / TEXT_140;
      float var24 = (var4 - TEXT_141) / TEXT_142;
      float var25 = (var7 - TEXT_143) / TEXT_144;
      renderQuad(
         var0,
         var1,
         var8,
         var20,
         var22,
         var25,
         var20,
         var22,
         var24,
         var21,
         var22,
         var24,
         var21,
         var22,
         var25,
         0.0F,
         TEXT_145,
         0.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      renderQuad(
         var0,
         var1,
         var9,
         var20,
         var23,
         var24,
         var20,
         var23,
         var25,
         var21,
         var23,
         var25,
         var21,
         var23,
         var24,
         0.0F,
         1.0F,
         0.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      renderQuad(
         var0,
         var1,
         var10,
         var20,
         var22,
         var24,
         var20,
         var23,
         var24,
         var21,
         var23,
         var24,
         var21,
         var22,
         var24,
         0.0F,
         0.0F,
         TEXT_146,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      renderQuad(
         var0,
         var1,
         var11,
         var21,
         var22,
         var25,
         var21,
         var23,
         var25,
         var20,
         var23,
         var25,
         var20,
         var22,
         var25,
         0.0F,
         0.0F,
         1.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      renderQuad(
         var0,
         var1,
         var12,
         var20,
         var22,
         var25,
         var20,
         var23,
         var25,
         var20,
         var23,
         var24,
         var20,
         var22,
         var24,
         TEXT_147,
         0.0F,
         0.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      renderQuad(
         var0,
         var1,
         var13,
         var21,
         var22,
         var24,
         var21,
         var23,
         var24,
         var21,
         var23,
         var25,
         var21,
         var22,
         var25,
         1.0F,
         0.0F,
         0.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
   }

   private static void drawUvQuad(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      BackpackRenderer.BackpackUvRect var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      float var14 = (var2 - TEXT_148) / TEXT_149;
      float var15 = (var5 - TEXT_150) / TEXT_151;
      float var16 = (TEXT_152 - var6) / TEXT_153;
      float var17 = (TEXT_154 - var3) / TEXT_155;
      float var18 = (var4 - TEXT_156) / TEXT_157;
      renderQuad(
         var0,
         var1,
         var7,
         var14,
         var16,
         var18,
         var14,
         var17,
         var18,
         var15,
         var17,
         var18,
         var15,
         var16,
         var18,
         0.0F,
         0.0F,
         TEXT_158,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13
      );
   }

   private record BackpackUvRect(float u0, float v0, float u1, float v1, boolean rotate) {
      public float getU1() {
         return this.u1;
      }

      public float getU0() {
         return this.u0;
      }

      public float getV0() {
         return this.v0;
      }

      public float getV1() {
         return this.v1;
      }
   }
}
