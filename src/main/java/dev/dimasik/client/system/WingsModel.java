package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class WingsModel extends WingModel {
   private static final int TEXT_1 = 18;
   private static final float[][] values = new float[][]{
      {WingsModel.TEXT_19, WingsModel.TEXT_20, WingsModel.TEXT_21},
      {WingsModel.TEXT_22, WingsModel.TEXT_23, WingsModel.TEXT_24},
      {WingsModel.TEXT_25, WingsModel.TEXT_26, WingsModel.TEXT_27},
      {WingsModel.TEXT_28, WingsModel.TEXT_29, WingsModel.TEXT_30},
      {WingsModel.TEXT_31, WingsModel.TEXT_32, WingsModel.TEXT_33},
      {WingsModel.TEXT_34, WingsModel.TEXT_35, WingsModel.TEXT_36},
      {WingsModel.TEXT_37, WingsModel.TEXT_38, WingsModel.TEXT_39},
      {WingsModel.TEXT_40, WingsModel.TEXT_41, WingsModel.TEXT_42},
      {WingsModel.TEXT_43, WingsModel.TEXT_44, WingsModel.TEXT_45},
      {WingsModel.TEXT_46, WingsModel.TEXT_47, WingsModel.TEXT_48},
      {WingsModel.TEXT_49, WingsModel.TEXT_50, WingsModel.TEXT_51},
      {WingsModel.TEXT_52, WingsModel.TEXT_53, WingsModel.TEXT_54}
   };
   private static final float[][] values2 = mirrorPoints(values);
   private static final float[][] values3 = new float[][]{
      {WingsModel.TEXT_55, WingsModel.TEXT_56, WingsModel.TEXT_57},
      {WingsModel.TEXT_58, WingsModel.TEXT_59, WingsModel.TEXT_60},
      {WingsModel.TEXT_61, WingsModel.TEXT_62, WingsModel.TEXT_63},
      {WingsModel.TEXT_64, WingsModel.TEXT_65, WingsModel.TEXT_66},
      {WingsModel.TEXT_67, WingsModel.TEXT_68, WingsModel.TEXT_69},
      {WingsModel.TEXT_70, WingsModel.TEXT_71, WingsModel.TEXT_72},
      {WingsModel.TEXT_73, WingsModel.TEXT_74, WingsModel.TEXT_75},
      {WingsModel.TEXT_76, WingsModel.TEXT_77, WingsModel.TEXT_78},
      {WingsModel.TEXT_79, WingsModel.TEXT_80, WingsModel.TEXT_81},
      {WingsModel.TEXT_82, WingsModel.TEXT_83, WingsModel.TEXT_84},
      {WingsModel.TEXT_85, WingsModel.TEXT_86, WingsModel.TEXT_87},
      {WingsModel.TEXT_88, WingsModel.TEXT_89, WingsModel.TEXT_90}
   };
   private static final float[][] values4 = mirrorPoints(values3);
   private static final float value = 1.0E9F;
   private static final float TEXT_2 = 1.6F;
   private static final float TEXT_3 = 3.2F;
   private static final float TEXT_4 = 4.8F;
   private static final float TEXT_5 = 0.215F;
   private static final float TEXT_6 = -0.025F;
   private static final float TEXT_7 = 0.38F;
   private static final float TEXT_8 = 0.018F;
   private static final float TEXT_9 = 0.035F;
   private static final float TEXT_10 = 0.34906587F;
   private static final float TEXT_11 = 0.34906587F;
   private static final float TEXT_12 = 18.0F;
   private static final float TEXT_13 = 18.0F;
   private static final float TEXT_14 = 18.0F;
   private static final float TEXT_15 = 18.0F;
   private static final float TEXT_16 = 0.92F;
   private static final float TEXT_17 = 0.018F;
   private static final float TEXT_18 = 0.092F;
   private static final float TEXT_19 = 0.08438F;
   private static final float TEXT_20 = 0.1F;
   private static final float TEXT_21 = 0.0125F;
   private static final float TEXT_22 = 0.14911F;
   private static final float TEXT_23 = 0.07842F;
   private static final float TEXT_24 = 0.06928F;
   private static final float TEXT_25 = 0.22179F;
   private static final float TEXT_26 = 0.04038F;
   private static final float TEXT_27 = 0.11723F;
   private static final float TEXT_28 = 0.30059F;
   private static final float TEXT_29 = -0.01158F;
   private static final float TEXT_30 = 0.15561F;
   private static final float TEXT_31 = 0.38368F;
   private static final float TEXT_32 = -0.07488F;
   private static final float TEXT_33 = 0.18368F;
   private static final float TEXT_34 = 0.46925F;
   private static final float TEXT_35 = -0.14701F;
   private static final float TEXT_36 = 0.20068F;
   private static final float TEXT_37 = 0.55547F;
   private static final float TEXT_38 = -0.22539F;
   private static final float TEXT_39 = 0.20586F;
   private static final float TEXT_40 = 0.64052F;
   private static final float TEXT_41 = -0.30749F;
   private static final float TEXT_42 = 0.19848F;
   private static final float TEXT_43 = 0.72257F;
   private static final float TEXT_44 = -0.39074F;
   private static final float TEXT_45 = 0.17778F;
   private static final float TEXT_46 = 0.79981F;
   private static final float TEXT_47 = -0.47261F;
   private static final float TEXT_48 = 0.14302F;
   private static final float TEXT_49 = 0.8704F;
   private static final float TEXT_50 = -0.55054F;
   private static final float TEXT_51 = 0.09344F;
   private static final float TEXT_52 = 0.93253F;
   private static final float TEXT_53 = -0.62198F;
   private static final float TEXT_54 = 0.02831F;
   private static final float TEXT_55 = 0.07813F;
   private static final float TEXT_56 = 0.31563F;
   private static final float TEXT_57 = 0.0125F;
   private static final float TEXT_58 = 0.14968F;
   private static final float TEXT_59 = 0.32694F;
   private static final float TEXT_60 = 0.07296F;
   private static final float TEXT_61 = 0.22736F;
   private static final float TEXT_62 = 0.35176F;
   private static final float TEXT_63 = 0.12276F;
   private static final float TEXT_64 = 0.30962F;
   private static final float TEXT_65 = 0.38809F;
   private static final float TEXT_66 = 0.16138F;
   private static final float TEXT_67 = 0.39491F;
   private static final float TEXT_68 = 0.43391F;
   private static final float TEXT_69 = 0.18831F;
   private static final float TEXT_70 = 0.48167F;
   private static final float TEXT_71 = 0.48724F;
   private static final float TEXT_72 = 0.20305F;
   private static final float TEXT_73 = 0.56836F;
   private static final float TEXT_74 = 0.54609F;
   private static final float TEXT_75 = 0.20508F;
   private static final float TEXT_76 = 0.65342F;
   private static final float TEXT_77 = 0.60846F;
   private static final float TEXT_78 = 0.19389F;
   private static final float TEXT_79 = 0.7353F;
   private static final float TEXT_80 = 0.67234F;
   private static final float TEXT_81 = 0.16898F;
   private static final float TEXT_82 = 0.81245F;
   private static final float TEXT_83 = 0.73574F;
   private static final float TEXT_84 = 0.12983F;
   private static final float TEXT_85 = 0.88332F;
   private static final float TEXT_86 = 0.79668F;
   private static final float TEXT_87 = 0.07594F;
   private static final float TEXT_88 = 0.94635F;
   private static final float TEXT_89 = 0.85313F;
   private static final float TEXT_90 = 0.00679F;

   private static float[][] mirrorPoints(float[][] var0) {
      float[][] var1 = new float[var0.length][3];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2][0] = -var0[var2][0];
         var1[var2][1] = var0[var2][1];
         var1[var2][2] = var0[var2][2];
      }

      return var1;
   }

   private WingsModel.WingBasis computeBasis(WingsModel.WingsOffset[] var1, int var2) {
      WingsModel.WingsOffset var3 = var1[Math.max(0, var2 - 1)];
      WingsModel.WingsOffset var4 = var1[Math.min(var1.length - 1, var2 + 1)];
      Vector3f var5 = new Vector3f(var4.x - var3.x, var4.y - var3.y, var4.z - var3.z).normalize();
      Vector3f var6 = Math.abs(var5.y) > TEXT_16 ? new Vector3f(1.0F, 0.0F, 0.0F) : new Vector3f(0.0F, 1.0F, 0.0F);
      Vector3f var7 = new Vector3f(var5).cross(var6).normalize();
      Vector3f var8 = new Vector3f(var7).cross(var5).normalize();
      return new WingsModel.WingBasis(var7, var8);
   }

   private void renderWing(
      Pose var1,
      VertexConsumer var2,
      WingsModel.WingsOffset var3,
      WingsModel.WingBasis var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      float var15 = (float)Math.cos(var6);
      float var16 = (float)Math.sin(var6);
      Vector3f var17 = new Vector3f(var4.side).mul(var15).add(new Vector3f(var4.up).mul(var16)).normalize();
      Vector3f var18 = new Vector3f(var17).mul(var5).add(var3.x, var3.y, var3.z);
      Matrix4f var19 = var1.pose();
      Matrix3f var20 = var1.normal();
      Vector3f var21 = var19.transformPosition(var18);
      Vector3f var22 = var20.transform(var17).normalize();
      var2.addVertex(var21.x, var21.y, var21.z)
         .setColor(var11, var12, var13, var14)
         .setUv(var7 * 2.0F, var8)
         .setOverlay(var10)
         .setLight(var9)
         .setNormal(var22.x, var22.y, var22.z);
   }

   @Override
   public void renderWings(
      WingAnimator var1, float var2, PoseStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      float var11 = (float)System.nanoTime() / value;
      this.buildSegments(var3.last(), var4, values, var11, 0.0F, var5, var6, var7, var8, var9, var10);
      this.buildSegments(var3.last(), var4, values2, var11, TEXT_2, var5, var6, var7, var8, var9, var10);
      this.buildSegments(var3.last(), var4, values3, var11, TEXT_3, var5, var6, var7, var8, var9, var10);
      this.buildSegments(var3.last(), var4, values4, var11, TEXT_4, var5, var6, var7, var8, var9, var10);
   }

   private void buildSegments(
      Pose var1, VertexConsumer var2, float[][] var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10, float var11
   ) {
      WingsModel.WingsOffset[] var12 = new WingsModel.WingsOffset[var3.length + 1];
      var12[0] = new WingsModel.WingsOffset(0.0F, TEXT_5, TEXT_6);

      for (int var13 = 0; var13 < var3.length; var13++) {
         float var14 = (var13 + 1.0F) / var3.length;
         float var15 = (float)Math.sin(var4 * 2.0F + var5 + var13 * TEXT_7) * var14;
         var12[var13 + 1] = new WingsModel.WingsOffset(var3[var13][0], var3[var13][1] + var15 * TEXT_8, var3[var13][2] + var15 * TEXT_9);
      }

      for (int var25 = 0; var25 < var12.length - 1; var25++) {
         WingsModel.WingsOffset var26 = var12[var25];
         WingsModel.WingsOffset var27 = var12[var25 + 1];
         WingsModel.WingBasis var16 = this.computeBasis(var12, var25);
         WingsModel.WingBasis var17 = this.computeBasis(var12, var25 + 1);
         float var18 = (float)var25 / (var12.length - 1);
         float var19 = (var25 + 1.0F) / (var12.length - 1);
         float var20 = this.getWingCurve(var18);
         float var21 = this.getWingCurve(var19);

         for (int var22 = 0; var22 < 18; var22++) {
            float var23 = var22 * TEXT_10;
            float var24 = (var22 + 1) * TEXT_11;
            this.renderWing(var1, var2, var26, var16, var20, var23, var18, var22 / TEXT_12, var6, var7, var8, var9, var10, var11);
            this.renderWing(var1, var2, var26, var16, var20, var24, var18, (var22 + 1.0F) / TEXT_13, var6, var7, var8, var9, var10, var11);
            this.renderWing(var1, var2, var27, var17, var21, var24, var19, (var22 + 1.0F) / TEXT_14, var6, var7, var8, var9, var10, var11);
            this.renderWing(var1, var2, var27, var17, var21, var23, var19, var22 / TEXT_15, var6, var7, var8, var9, var10, var11);
         }
      }
   }

   private float getWingCurve(float var1) {
      float var2 = 1.0F - var1 * var1;
      return TEXT_17 + TEXT_18 * var2;
   }

   private record WingBasis(Vector3f side, Vector3f up) {
      public Vector3f getUp() {
         return this.up;
      }
   }

   private record WingsOffset(float x, float y, float z) {
   }
}
