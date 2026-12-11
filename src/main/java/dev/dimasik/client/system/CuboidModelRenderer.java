package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.util.Collection;
import org.joml.Vector3f;

public final class CuboidModelRenderer {
   private static final float TEXT_1 = 16.0F;
   private static final float TEXT_2 = 16.0F;
   private static final float TEXT_3 = 16.0F;
   private static final float TEXT_4 = 16.0F;
   private static final float TEXT_5 = 16.0F;
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 16.0F;
   private static final float TEXT_8 = 16.0F;
   private static final float TEXT_9 = 16.0F;
   private static final float TEXT_10 = 16.0F;
   private static final float TEXT_11 = 16.0F;
   private static final float TEXT_12 = 16.0F;
   private static final float TEXT_13 = 16.0F;
   private static final float TEXT_14 = 16.0F;
   private static final float TEXT_15 = 16.0F;
   private static final float TEXT_16 = 16.0F;
   private static final float TEXT_17 = 16.0F;
   private static final float TEXT_18 = 16.0F;
   private static final float TEXT_19 = 255.0F;
   private static final float TEXT_20 = 255.0F;
   private static final float TEXT_21 = 255.0F;
   private static final float TEXT_22 = 16.0F;
   private static final float TEXT_23 = 16.0F;
   private static final float TEXT_24 = 16.0F;
   private static final float TEXT_25 = 16.0F;
   private static final float TEXT_26 = 16.0F;
   private static final float TEXT_27 = 16.0F;
   private static final float TEXT_28 = 16.0F;
   private static final float TEXT_29 = 16.0F;
   private static final float TEXT_30 = 16.0F;
   private static final float TEXT_31 = 16.0F;
   private static final float TEXT_32 = 16.0F;
   private static final float value = 5.0E-5F;
   private static final float value2 = 1.0E-4F;
   private static final float value3 = 5.0E-5F;
   private static final float value4 = 1.0E-4F;
   private static final float value5 = 5.0E-5F;
   private static final float value6 = 1.0E-4F;
   private static final String NORTH = "north";
   private static final float TEXT_33 = -1.0F;
   private static final String SOUTH = "south";
   private static final String WEST = "west";
   private static final float TEXT_34 = -1.0F;
   private static final String EAST = "east";
   private static final String UP = "up";
   private static final String DOWN = "down";
   private static final float TEXT_35 = -1.0F;
   private static final float TEXT_36 = -1.0F;
   private static final float TEXT_37 = -1.0F;
   private static final float TEXT_38 = -1.0F;
   private static final float TEXT_39 = -1.0F;

   private static void renderCube(
      BedrockModel.BedrockCube var0,
      PoseStack var1,
      VertexConsumer var2,
      int var3,
      int var4,
      boolean var5,
      int var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12
   ) {
      float var13 = var0.value7 / TEXT_22;
      float var14 = var12 ? -var0.value8 / TEXT_23 - var0.value11 / TEXT_24 : var0.value8 / TEXT_25;
      float var15 = var0.value9 / TEXT_26;
      float var16 = var0.value10 / TEXT_27;
      float var17 = var0.value11 / TEXT_28;
      float var18 = var0.value12 / TEXT_29;
      float var19 = var0.value21 / TEXT_30;
      float var20 = var0.value22 / TEXT_31;
      float var21 = var0.value23 / TEXT_32;
      boolean var22 = var16 == 0.0F;
      boolean var23 = var17 == 0.0F;
      boolean var24 = var18 == 0.0F;
      if (var22) {
         var13 -= value;
         var16 = value2;
      }

      if (var23) {
         var14 -= value3;
         var17 = value4;
      }

      if (var24) {
         var15 -= value5;
         var18 = value6;
      }

      if (!var0.map.isEmpty()) {
         renderCube(var1, var2, var0, var13, var14, var15, var16, var17, var18, var19, var20, var21, var6, var7, var3, var4, var8, var9, var10, var11, var5);
      } else {
         renderCuboid(
            var1,
            var2,
            var13,
            var14,
            var15,
            var16,
            var17,
            var18,
            var19,
            var20,
            var21,
            var0.value13,
            var0.value14,
            var0.value10,
            var0.value11,
            var0.value12,
            var6,
            var7,
            var3,
            var4,
            var8,
            var9,
            var10,
            var11,
            var5,
            var22,
            var23,
            var24
         );
      }
   }

   private static void renderCuboid(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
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
      float var18,
      float var19,
      float var20,
      int var21,
      int var22,
      float var23,
      float var24,
      float var25,
      float var26
   ) {
      Pose var27 = var0.last();
      Vector3f var28 = var27.normal().transform(new Vector3f(var18, var19, var20)).normalize();
      addVertex(var27, var1, var2, var3, var4, var14, var15, var28, var21, var22, var23, var24, var25, var26);
      addVertex(var27, var1, var5, var6, var7, var14, var17, var28, var21, var22, var23, var24, var25, var26);
      addVertex(var27, var1, var8, var9, var10, var16, var17, var28, var21, var22, var23, var24, var25, var26);
      addVertex(var27, var1, var11, var12, var13, var16, var15, var28, var21, var22, var23, var24, var25, var26);
   }

   private CuboidModelRenderer() {
   }

   private static void renderBone(
      BedrockModel.BedrockBone var0,
      PoseStack var1,
      VertexConsumer var2,
      int var3,
      int var4,
      int var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      BedrockAnimation var11,
      float var12,
      Collection<String> var13
   ) {
      if (var13 == null || !var13.contains(var0.text)) {
         var1.pushPose();
         BedrockAnimation.BedrockBoneTransform var14 = var11 == null ? null : var11.getBoneTransform(var0.text, var12);
         float[] var15 = var14 == null ? null : var14.position();
         float[] var16 = var14 == null ? null : var14.rotation();
         float[] var17 = var14 == null ? null : var14.scale();
         float var18 = var15 == null ? 0.0F : -var15[0];
         float var19 = var15 == null ? 0.0F : var15[1];
         float var20 = var15 == null ? 0.0F : var15[2];
         float var21 = var0.value4 + (var16 == null ? 0.0F : -var16[0]);
         float var22 = var0.value5 + (var16 == null ? 0.0F : -var16[1]);
         float var23 = var0.value6 + (var16 == null ? 0.0F : var16[2]);
         var1.translate(var18 / TEXT_4, var19 / TEXT_5, var20 / TEXT_6);
         var1.translate(var0.value / TEXT_7, var0.value2 / TEXT_8, var0.value3 / TEXT_9);
         if (var23 != 0.0F) {
            var1.mulPose(Axis.ZP.rotationDegrees(var23));
         }

         if (var22 != 0.0F) {
            var1.mulPose(Axis.YP.rotationDegrees(var22));
         }

         if (var21 != 0.0F) {
            var1.mulPose(Axis.XP.rotationDegrees(var21));
         }

         if (var17 != null) {
            var1.scale(var17[0], var17[1], var17[2]);
         }

         var1.translate(-var0.value / TEXT_10, -var0.value2 / TEXT_11, -var0.value3 / TEXT_12);

         for (BedrockModel.BedrockCube var25 : var0.bedrockCubeList) {
            var1.pushPose();
            var1.translate(var25.value15 / TEXT_13, var25.value16 / TEXT_14, var25.value17 / TEXT_15);
            if (var25.value20 != 0.0F) {
               var1.mulPose(Axis.ZP.rotationDegrees(var25.value20));
            }

            if (var25.value19 != 0.0F) {
               var1.mulPose(Axis.YP.rotationDegrees(var25.value19));
            }

            if (var25.value18 != 0.0F) {
               var1.mulPose(Axis.XP.rotationDegrees(var25.value18));
            }

            var1.translate(-var25.value15 / TEXT_16, -var25.value16 / TEXT_17, -var25.value17 / TEXT_18);
            renderCube(
               var25,
               var1,
               var2,
               var3,
               var4,
               var0.enabled || var25.enabled2,
               var5,
               var6,
               var7 * ((var0.count >> 16 & 0xFF) / TEXT_19),
               var8 * ((var0.count >> 8 & 0xFF) / TEXT_20),
               var9 * ((var0.count & 0xFF) / TEXT_21),
               var10,
               false
            );
            var1.popPose();
         }

         for (BedrockModel.BedrockBone var27 : var0.bedrockBoneList) {
            renderBone(var27, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
         }

         var1.popPose();
      }
   }

   private static void renderBone(
      BedrockModel.BedrockBone var0,
      PoseStack var1,
      VertexConsumer var2,
      int var3,
      int var4,
      int var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      var1.pushPose();
      var1.translate(var0.value / TEXT_1, -var0.value2 / TEXT_2, var0.value3 / TEXT_3);
      if (var0.value6 != 0.0F) {
         var1.mulPose(Axis.ZP.rotationDegrees(var0.value6));
      }

      if (var0.value5 != 0.0F) {
         var1.mulPose(Axis.YP.rotationDegrees(var0.value5));
      }

      if (var0.value4 != 0.0F) {
         var1.mulPose(Axis.XP.rotationDegrees(var0.value4));
      }

      for (BedrockModel.BedrockCube var12 : var0.bedrockCubeList) {
         renderCube(var12, var1, var2, var3, var4, var0.enabled || var12.enabled2, var5, var6, var7, var8, var9, var10, true);
      }

      for (BedrockModel.BedrockBone var14 : var0.bedrockBoneList) {
         renderBone(var14, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      }

      var1.popPose();
   }

   private static void renderCuboid(
      BedrockModel.BedrockUvRect var0,
      PoseStack var1,
      VertexConsumer var2,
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
      int var20,
      int var21,
      float var22,
      float var23,
      float var24,
      float var25,
      boolean var26
   ) {
      if (var0 != null) {
         float var27 = var0.getU() / var18;
         float var28 = var0.getV() / var19;
         float var29 = (var0.getU() + var0.width()) / var18;
         float var30 = (var0.getV() + var0.height()) / var19;
         if (var26) {
            float var31 = var27;
            var27 = var29;
            var29 = var31;
         }

         renderCuboid(
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7,
            var8,
            var9,
            var10,
            var11,
            var12,
            var13,
            var14,
            var27,
            var28,
            var29,
            var30,
            var15,
            var16,
            var17,
            var20,
            var21,
            var22,
            var23,
            var24,
            var25
         );
      }
   }

   private static void renderCube(
      PoseStack var0,
      VertexConsumer var1,
      BedrockModel.BedrockCube var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12,
      int var13,
      int var14,
      int var15,
      float var16,
      float var17,
      float var18,
      float var19,
      boolean var20
   ) {
      float var21 = var3 - var9;
      float var22 = var4 - var10;
      float var23 = var5 - var11;
      float var24 = var3 + var6 + var9;
      float var25 = var4 + var7 + var10;
      float var26 = var5 + var8 + var11;
      renderCuboid(
         var2.map.get(NORTH),
         var0,
         var1,
         var24,
         var25,
         var23,
         var24,
         var22,
         var23,
         var21,
         var22,
         var23,
         var21,
         var25,
         var23,
         0.0F,
         0.0F,
         TEXT_33,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      renderCuboid(
         var2.map.get(SOUTH),
         var0,
         var1,
         var21,
         var25,
         var26,
         var21,
         var22,
         var26,
         var24,
         var22,
         var26,
         var24,
         var25,
         var26,
         0.0F,
         0.0F,
         1.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      renderCuboid(
         var2.map.get(WEST),
         var0,
         var1,
         var21,
         var25,
         var23,
         var21,
         var22,
         var23,
         var21,
         var22,
         var26,
         var21,
         var25,
         var26,
         TEXT_34,
         0.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      renderCuboid(
         var2.map.get(EAST),
         var0,
         var1,
         var24,
         var25,
         var26,
         var24,
         var22,
         var26,
         var24,
         var22,
         var23,
         var24,
         var25,
         var23,
         1.0F,
         0.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      renderCuboid(
         var2.map.get(UP),
         var0,
         var1,
         var21,
         var25,
         var23,
         var21,
         var25,
         var26,
         var24,
         var25,
         var26,
         var24,
         var25,
         var23,
         0.0F,
         1.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      renderCuboid(
         var2.map.get(DOWN),
         var0,
         var1,
         var24,
         var22,
         var23,
         var24,
         var22,
         var26,
         var21,
         var22,
         var26,
         var21,
         var22,
         var23,
         0.0F,
         TEXT_35,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
   }

   public static void renderModel(
      PoseStack var0,
      VertexConsumer var1,
      BedrockModel var2,
      BedrockAnimation var3,
      float var4,
      int var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      renderModel(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null);
   }

   public static void renderModel(
      PoseStack var0,
      VertexConsumer var1,
      BedrockModel var2,
      BedrockAnimation var3,
      float var4,
      int var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      Collection<String> var11
   ) {
      if (!var2.enabled3) {
         for (BedrockModel.BedrockBone var15 : var2.bedrockBoneList2) {
            renderBone(var15, var0, var1, var5, var6, var2.count2, var2.count3, var7, var8, var9, var10);
         }
      } else {
         for (BedrockModel.BedrockBone var13 : var2.bedrockBoneList2) {
            renderBone(var13, var0, var1, var5, var6, var2.count2, var2.count3, var7, var8, var9, var10, var3, var4, var11);
         }
      }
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

   public static void render(
      PoseStack var0, VertexConsumer var1, BedrockModel var2, int var3, int var4, float var5, float var6, float var7, float var8
   ) {
      renderModel(var0, var1, var2, null, 0.0F, var3, var4, var5, var6, var7, var8);
   }

   private static void renderCuboid(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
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
      int var16,
      int var17,
      int var18,
      int var19,
      float var20,
      float var21,
      float var22,
      float var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27
   ) {
      float var28 = 1.0F / var16;
      float var29 = 1.0F / var17;
      float var30 = var2 - var8;
      float var31 = var3 - var9;
      float var32 = var4 - var10;
      float var33 = var2 + var5 + var8;
      float var34 = var3 + var6 + var9;
      float var35 = var4 + var7 + var10;
      float var36 = (var11 + var15) * var28;
      float var37 = (var11 + var15 + var13) * var28;
      float var38 = var12 * var29;
      float var39 = (var12 + var15) * var29;
      float var40 = (var11 + var15 + var13) * var28;
      float var41 = (var11 + var15 + var13 * 2.0F) * var28;
      float var42 = var12 * var29;
      float var43 = (var12 + var15) * var29;
      float var44 = (var11 + var15) * var28;
      float var45 = (var11 + var15 + var13) * var28;
      float var46 = (var12 + var15) * var29;
      float var47 = (var12 + var15 + var14) * var29;
      float var48 = (var11 + var15 + var13 + var15) * var28;
      float var49 = (var11 + var15 + var13 + var15 + var13) * var28;
      float var50 = (var12 + var15) * var29;
      float var51 = (var12 + var15 + var14) * var29;
      float var52 = (var11 + var15 + var13) * var28;
      float var53 = (var11 + var15 + var13 + var15) * var28;
      float var54 = (var12 + var15) * var29;
      float var55 = (var12 + var15 + var14) * var29;
      float var56 = var11 * var28;
      float var57 = (var11 + var15) * var28;
      float var58 = (var12 + var15) * var29;
      float var59 = (var12 + var15 + var14) * var29;
      if (var24) {
         float var60 = var56;
         var56 = var57;
         var57 = var60;
         var60 = var52;
         var52 = var53;
         var53 = var60;
         var60 = var44;
         var44 = var45;
         var45 = var60;
         var60 = var48;
         var48 = var49;
         var49 = var60;
         var60 = var36;
         var36 = var37;
         var37 = var60;
         var60 = var40;
         var40 = var41;
         var41 = var60;
      }

      if (var26) {
         renderCuboid(
            var0,
            var1,
            var30,
            var34,
            var35,
            var30,
            var34,
            var32,
            var33,
            var34,
            var32,
            var33,
            var34,
            var35,
            var36,
            var38,
            var37,
            var39,
            0.0F,
            1.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
         renderCuboid(
            var0,
            var1,
            var30,
            var31,
            var35,
            var30,
            var31,
            var32,
            var33,
            var31,
            var32,
            var33,
            var31,
            var35,
            var36,
            var38,
            var37,
            var39,
            0.0F,
            TEXT_36,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      } else {
         renderCuboid(
            var0,
            var1,
            var30,
            var34,
            var32,
            var30,
            var34,
            var35,
            var33,
            var34,
            var35,
            var33,
            var34,
            var32,
            var40,
            var42,
            var41,
            var43,
            0.0F,
            1.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
         renderCuboid(
            var0,
            var1,
            var30,
            var31,
            var35,
            var30,
            var31,
            var32,
            var33,
            var31,
            var32,
            var33,
            var31,
            var35,
            var36,
            var38,
            var37,
            var39,
            0.0F,
            TEXT_37,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      }

      renderCuboid(
         var0,
         var1,
         var30,
         var31,
         var32,
         var30,
         var34,
         var32,
         var33,
         var34,
         var32,
         var33,
         var31,
         var32,
         var44,
         var46,
         var45,
         var47,
         0.0F,
         0.0F,
         TEXT_38,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23
      );
      if (var27) {
         renderCuboid(
            var0,
            var1,
            var30,
            var31,
            var35,
            var30,
            var34,
            var35,
            var33,
            var34,
            var35,
            var33,
            var31,
            var35,
            var44,
            var46,
            var45,
            var47,
            0.0F,
            0.0F,
            1.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      } else {
         renderCuboid(
            var0,
            var1,
            var33,
            var31,
            var35,
            var33,
            var34,
            var35,
            var30,
            var34,
            var35,
            var30,
            var31,
            var35,
            var48,
            var50,
            var49,
            var51,
            0.0F,
            0.0F,
            1.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      }

      renderCuboid(
         var0,
         var1,
         var30,
         var31,
         var35,
         var30,
         var34,
         var35,
         var30,
         var34,
         var32,
         var30,
         var31,
         var32,
         var56,
         var58,
         var57,
         var59,
         TEXT_39,
         0.0F,
         0.0F,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23
      );
      if (var25) {
         renderCuboid(
            var0,
            var1,
            var33,
            var31,
            var35,
            var33,
            var34,
            var35,
            var33,
            var34,
            var32,
            var33,
            var31,
            var32,
            var56,
            var58,
            var57,
            var59,
            1.0F,
            0.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      } else {
         renderCuboid(
            var0,
            var1,
            var33,
            var31,
            var32,
            var33,
            var34,
            var32,
            var33,
            var34,
            var35,
            var33,
            var31,
            var35,
            var52,
            var54,
            var53,
            var55,
            1.0F,
            0.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      }
   }
}
