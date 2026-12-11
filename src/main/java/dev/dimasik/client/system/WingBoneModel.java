package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class WingBoneModel extends WingModel {
   private final ModelBone modelBone = createBone(0, 0);
   private final ModelBone[] modelBones;
   private final ModelBone[] modelBones2;
   private final ModelBone[] modelBones3;
   private final ModelBone[] modelBones4;
   private static final float TEXT_1 = -1.5F;
   private static final float TEXT_2 = -1.5F;
   private static final float TEXT_3 = 1.5F;
   private static final float TEXT_4 = 5.5F;
   private static final float TEXT_5 = 2.5F;
   private static final float TEXT_6 = -5.0F;
   private static final float TEXT_7 = -1.5F;
   private static final float TEXT_8 = -1.5F;
   private static final float TEXT_9 = -1.5F;
   private static final float TEXT_10 = 5.5F;
   private static final float TEXT_11 = 2.5F;
   private static final float TEXT_12 = -0.1F;
   private static final float TEXT_13 = -1.1F;
   private static final float TEXT_14 = -2.0F;
   private static final float TEXT_15 = 4.7F;
   private static final float TEXT_16 = -0.6F;
   private static final float TEXT_17 = 0.1F;
   private static final float TEXT_18 = -6.9F;
   private static final float TEXT_19 = -1.1F;
   private static final float TEXT_20 = -2.0F;
   private static final float TEXT_21 = -4.7F;
   private static final float TEXT_22 = -0.6F;
   private static final float TEXT_23 = 0.1F;
   private static final float TEXT_24 = -1.5F;
   private static final float TEXT_25 = -1.5F;
   private static final float TEXT_26 = 6.5F;
   private static final float TEXT_27 = 0.2F;
   private static final float TEXT_28 = 0.1F;
   private static final float TEXT_29 = -9.0F;
   private static final float TEXT_30 = -1.5F;
   private static final float TEXT_31 = -1.5F;
   private static final float TEXT_32 = -6.5F;
   private static final float TEXT_33 = 0.2F;
   private static final float TEXT_34 = 0.1F;
   private static final float TEXT_35 = -1.0F;
   private static final float TEXT_36 = -1.0F;
   private static final float TEXT_37 = 8.5F;
   private static final float TEXT_38 = -5.0F;
   private static final float TEXT_39 = -1.0F;
   private static final float TEXT_40 = -1.0F;
   private static final float TEXT_41 = -8.5F;
   private static final float TEXT_42 = -1.0F;
   private static final float TEXT_43 = 0.4F;
   private static final float TEXT_44 = -6.0F;
   private static final float TEXT_45 = -1.0F;
   private static final float TEXT_46 = -0.4F;
   private static final float TEXT_47 = -0.5F;
   private static final float TEXT_48 = 1.5F;
   private static final float TEXT_49 = -10.0F;
   private static final float TEXT_50 = -0.5F;
   private static final float TEXT_51 = 1.5F;
   private static final float TEXT_52 = -2.0F;
   private static final float TEXT_53 = -0.5F;
   private static final float TEXT_54 = -9.0F;
   private static final float TEXT_55 = -0.5F;
   private static final float TEXT_56 = -2.1F;
   private static final float TEXT_57 = -0.5F;
   private static final float TEXT_58 = -11.0F;
   private static final float TEXT_59 = -2.1F;
   private static final float TEXT_60 = -0.5F;

   private static ModelBone createQuad(float var0, float var1, float var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9) {
      TexturedQuadPart var10 = TexturedQuadPart.createQuad(var0, var1, var2, var3, var4, var5, var6, 64, 64);
      var10.setPosition(var7, var8, var9);
      return var10;
   }

   @Override
   public void renderWings(
      WingAnimator var1, float var2, PoseStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      WingMotion var11 = (WingMotion)var1;

      for (int var12 = 0; var12 < this.modelBones.length; var12++) {
         setWingRotation(this.modelBones[var12], this.modelBones2[var12], var11.getWingPosition2(var12, var2));
      }

      for (int var13 = 0; var13 < this.modelBones3.length; var13++) {
         setWingRotation(this.modelBones3[var13], this.modelBones4[var13], var11.getOffset(var13, var2));
      }

      this.modelBone.render(var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private static ModelBone createBone2(
      int var0, int var1, float var2, float var3, float var4, int var5, int var6, int var7, float var8, float var9, float var10
   ) {
      ModelBone var11 = createBone(var0, var1);
      var11.addCube(var2, var3, var4, var5, var6, var7);
      var11.setPosition(var8, var9, var10);
      return var11;
   }

   public WingBoneModel() {
      ModelBone var1 = createBone2(0, 28, 0.0F, TEXT_1, TEXT_2, 5, 3, 3, TEXT_3, TEXT_4, TEXT_5);
      ModelBone var2 = createBone2(0, 34, TEXT_6, TEXT_7, TEXT_8, 5, 3, 3, TEXT_9, TEXT_10, TEXT_11);
      ModelBone var3 = createBone2(0, 0, TEXT_12, TEXT_13, TEXT_14, 7, 3, 4, TEXT_15, TEXT_16, TEXT_17);
      ModelBone var4 = createBone2(0, 7, TEXT_18, TEXT_19, TEXT_20, 7, 3, 4, TEXT_21, TEXT_22, TEXT_23);
      ModelBone var5 = createBone2(22, 0, 0.0F, TEXT_24, TEXT_25, 9, 3, 3, TEXT_26, TEXT_27, TEXT_28);
      ModelBone var6 = createBone2(22, 6, TEXT_29, TEXT_30, TEXT_31, 9, 3, 3, TEXT_32, TEXT_33, TEXT_34);
      ModelBone var7 = createBone2(46, 0, 0.0F, TEXT_35, TEXT_36, 5, 2, 2, TEXT_37, 0.0F, 0.0F);
      ModelBone var8 = createBone2(46, 4, TEXT_38, TEXT_39, TEXT_40, 5, 2, 2, TEXT_41, 0.0F, 0.0F);
      var1.addChild(var3);
      var2.addChild(var4);
      var3.addChild(var5);
      var4.addChild(var6);
      var5.addChild(var7);
      var6.addChild(var8);
      ModelBone var9 = createQuad(0.0F, 0.0F, TEXT_42, 6, 8, 6, 40, TEXT_43, 0.0F, 1.0F);
      ModelBone var10 = createQuad(TEXT_44, 0.0F, TEXT_45, 6, 8, 0, 40, TEXT_46, 0.0F, 1.0F);
      ModelBone var11 = createQuad(0.0F, 0.0F, TEXT_47, 10, 14, 10, 14, 0.0F, TEXT_48, 1.0F);
      ModelBone var12 = createQuad(TEXT_49, 0.0F, TEXT_50, 10, 14, 0, 14, 0.0F, TEXT_51, 1.0F);
      ModelBone var13 = createQuad(TEXT_52, 0.0F, TEXT_53, 11, 12, 31, 14, 0.0F, 1.0F, 0.0F);
      ModelBone var14 = createQuad(TEXT_54, 0.0F, TEXT_55, 11, 12, 20, 14, 0.0F, 1.0F, 0.0F);
      ModelBone var15 = createQuad(0.0F, TEXT_56, TEXT_57, 11, 11, 53, 14, 0.0F, 0.0F, 0.0F);
      ModelBone var16 = createQuad(TEXT_58, TEXT_59, TEXT_60, 11, 11, 42, 14, 0.0F, 0.0F, 0.0F);
      var1.addChild(var9);
      var2.addChild(var10);
      var3.addChild(var11);
      var4.addChild(var12);
      var5.addChild(var13);
      var6.addChild(var14);
      var7.addChild(var15);
      var8.addChild(var16);
      this.modelBone.addChild(var1);
      this.modelBone.addChild(var2);
      this.modelBones = new ModelBone[]{var1, var3, var5, var7};
      this.modelBones2 = new ModelBone[]{var2, var4, var6, var8};
      this.modelBones3 = new ModelBone[]{var9, var11, var13, var15};
      this.modelBones4 = new ModelBone[]{var10, var12, var14, var16};
   }
}
