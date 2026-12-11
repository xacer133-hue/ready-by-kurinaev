package dev.dimasik.client.system;

import net.minecraft.util.Mth;

public final class CatPetRenderer {
   private static final int TEXT_1 = 24;
   private static final float TEXT_2 = 24.0F;
   private static final float value = (float) (Math.PI / 2);
   private static final float TEXT_3 = 3.8F;
   private static final float TEXT_4 = 2.1F;
   private static final float TEXT_5 = 0.12F;
   private static final float TEXT_6 = 0.55F;
   private static final float TEXT_7 = 0.35F;
   private static final float TEXT_8 = -1.0F;
   private static final float TEXT_9 = -24.0F;
   private static final float TEXT_10 = 0.35F;
   private static final float TEXT_11 = 0.05F;
   private static final float TEXT_12 = -1.0F;
   private static final float TEXT_13 = 4.2F;
   private static final float TEXT_14 = 6.4F;
   private static final int TEXT_15 = -1509949440;
   private static final float TEXT_16 = 12.0F;
   private static final float TEXT_17 = -10.0F;
   private static final float TEXT_18 = 90.0F;
   private static final float TEXT_19 = 2.5F;
   private static final float TEXT_20 = -2.0F;
   private static final float TEXT_21 = 3.0F;
   private static final float TEXT_22 = -8.0F;
   private static final float TEXT_23 = 4.0F;
   private static final float TEXT_24 = 16.0F;
   private static final float TEXT_25 = 6.0F;
   private static final float TEXT_26 = -1.1F;
   private static final float TEXT_27 = -1.2F;
   private static final float value2 = (float) (Math.PI / 2);
   private static final float TEXT_28 = 1.1F;
   private static final float value3 = (float) Math.PI;
   private static final float TEXT_29 = 1.2F;
   private static final float value4 = (float) (Math.PI * 3.0 / 2.0);
   private static final float TEXT_30 = 13.8F;
   private static final float TEXT_31 = 0.8F;
   private static final float TEXT_32 = -5.0F;
   private static final float TEXT_33 = 38.0F;
   private static final float TEXT_34 = 12.0F;
   private static final float TEXT_35 = -1.0F;
   private static final float TEXT_36 = 10.0F;
   private static final float TEXT_37 = 18.0F;
   private static final float TEXT_38 = 0.6F;
   private static final float TEXT_39 = 5.0F;
   private static final float TEXT_40 = 34.0F;
   private static final float TEXT_41 = 10.0F;
   private static final float TEXT_42 = -1.0F;
   private static final float TEXT_43 = 6.0F;
   private static final float TEXT_44 = 0.7F;
   private static final float TEXT_45 = 14.0F;
   private static final float TEXT_46 = 4.0F;
   private static final float TEXT_47 = 1.15F;
   private static final float TEXT_48 = 3.5F;
   private static final float TEXT_49 = 14.0F;
   private static final float TEXT_50 = 4.0F;
   private static final float TEXT_51 = 0.48F;
   private static final float TEXT_52 = 4.0F;
   private static final float TEXT_53 = 15.0F;
   private static final float TEXT_54 = -9.0F;
   private static final float TEXT_55 = -2.5F;
   private static final float TEXT_56 = -2.0F;
   private static final float TEXT_57 = -3.0F;
   private static final float TEXT_58 = 5.0F;
   private static final float TEXT_59 = 4.0F;
   private static final float TEXT_60 = 5.0F;
   private static final float TEXT_61 = -1.5F;
   private static final float TEXT_62 = -4.0F;
   private static final float TEXT_63 = 3.0F;
   private static final float TEXT_64 = -1.0F;
   private static final float TEXT_65 = 0.15F;
   private static final float TEXT_66 = 0.15F;
   private static final float TEXT_67 = 0.85F;
   private static final float TEXT_68 = -2.4F;
   private static final float TEXT_69 = -1.2F;
   private static final float TEXT_70 = 1.4F;
   private static final float TEXT_71 = -3.05F;
   private static final float TEXT_72 = 0.35F;
   private static final float TEXT_73 = 1.6F;
   private static final float TEXT_74 = 0.2F;
   private static final float TEXT_75 = 0.4F;
   private static final float TEXT_76 = -1.2F;
   private static final float TEXT_77 = 1.4F;
   private static final float TEXT_78 = -3.05F;
   private static final float TEXT_79 = 0.35F;
   private static final float TEXT_80 = 1.6F;
   private static final float TEXT_81 = 0.2F;
   private static final float TEXT_82 = 2.4F;
   private static final float TEXT_83 = -2.2F;
   private static final float TEXT_84 = -0.5F;
   private static final float TEXT_85 = 28.0F;
   private static final float TEXT_86 = 0.8F;
   private static final float TEXT_87 = 6.0F;
   private static final float TEXT_88 = 18.0F;
   private static final float TEXT_89 = 0.25F;
   private static final float TEXT_90 = -1.0F;
   private static final float TEXT_91 = -0.5F;
   private static final float TEXT_92 = 3.0F;
   private static final float TEXT_93 = 3.0F;
   private static final float TEXT_94 = -10.0F;
   private static final float TEXT_95 = 0.6F;
   private static final float TEXT_96 = 8.0F;
   private static final float TEXT_97 = -0.9F;
   private static final float TEXT_98 = -0.5F;
   private static final float TEXT_99 = 1.8F;
   private static final float TEXT_100 = 3.5F;
   private static final float TEXT_101 = 50.0F;
   private static final float TEXT_102 = 18.0F;
   private static final float TEXT_103 = 8.0F;
   private static final float TEXT_104 = 10.0F;
   private static final float TEXT_105 = 16.0F;
   private static final float TEXT_106 = 12.0F;
   private static final float TEXT_107 = 6.0F;
   private static final float TEXT_108 = 8.0F;
   private static final float TEXT_109 = 15.0F;
   private static final float TEXT_110 = 8.0F;
   private static final float TEXT_111 = 0.35F;
   private static final float TEXT_112 = -0.5F;
   private static final float TEXT_113 = 8.0F;
   private static final float TEXT_114 = 8.0F;
   private static final float TEXT_115 = 0.85F;
   private static final float TEXT_116 = 8.0F;
   private static final float TEXT_117 = 0.65F;
   private static final float TEXT_118 = -0.5F;
   private static final float TEXT_119 = 8.0F;

   private void renderLegs(CatModelBuffer var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = 1.0F - var4;
      float var10 = Mth.sin(var2 * TEXT_44) * TEXT_45 * var9 + Mth.sin(var3) * var4 * TEXT_46;
      float var11 = Mth.sin(var2 * TEXT_47) * TEXT_48 * var9 - var5 * TEXT_49 + var4 * TEXT_50;
      float var12 = Mth.sin(var2 * TEXT_51) * TEXT_52 * var9;
      var1.pushMatrix();
      var1.translate(0.0F, TEXT_53, TEXT_54);
      var1.rotateY(var10);
      var1.rotateX(var11);
      var1.rotateZ(var12);
      var1.renderCube(TEXT_55, TEXT_56, TEXT_57, TEXT_58, TEXT_59, TEXT_60, 0, 0);
      var1.renderCube(TEXT_61, 0.0F, TEXT_62, TEXT_63, 2.0F, 2.0F, 0, 24);
      this.renderCat(var1, TEXT_64, var7, var8);
      this.renderCat(var1, 1.0F, var7, var8);
      if (var6 > TEXT_65) {
         float var13 = Mth.clamp((var6 - TEXT_66) / TEXT_67, 0.0F, 1.0F);
         var1.renderCube(TEXT_68, TEXT_69 + var13 * TEXT_70, TEXT_71, 2.0F, TEXT_72 + var13 * TEXT_73, TEXT_74, 0, 0);
         var1.renderCube(TEXT_75, TEXT_76 + var13 * TEXT_77, TEXT_78, 2.0F, TEXT_79 + var13 * TEXT_80, TEXT_81, 0, 0);
      }

      var1.popMatrix();
   }

   private void renderCat(CatModelBuffer var1, float var2, float var3, float var4) {
      var1.pushMatrix();
      var1.translate(var2 * TEXT_82, TEXT_83, TEXT_84);
      var1.rotateZ(var2 * (TEXT_85 + var4 * TEXT_86) + var3 * var2 * TEXT_87);
      var1.rotateX(TEXT_88 + var4 * TEXT_89);
      var1.renderCube(TEXT_90, 0.0F, TEXT_91, 2.0F, TEXT_92, 1.0F, var2 < 0.0F ? 0 : 6, 10);
      var1.translate(0.0F, TEXT_93, 0.0F);
      var1.rotateZ(var2 * (TEXT_94 + var4 * TEXT_95));
      var1.rotateX(TEXT_96);
      var1.renderCube(TEXT_97, 0.0F, TEXT_98, TEXT_99, TEXT_100, 1.0F, var2 < 0.0F ? 0 : 6, 10);
      var1.popMatrix();
   }

   private void renderLegs(CatModelBuffer var1, float var2, float var3) {
      this.renderBody(var1, TEXT_26, var2, var3);
      this.renderLeg(var1, TEXT_27, var2 + value2, var3);
      this.renderBody(var1, TEXT_28, var2 + value3, var3);
      this.renderLeg(var1, TEXT_29, var2 + value4, var3);
   }

   private void renderLegs(CatModelBuffer var1, float var2, float var3, float var4) {
      float var5 = TEXT_101 + var4 * TEXT_102 - var3 * TEXT_103;
      float var6 = Mth.sin(var2) * (TEXT_104 + var3 * TEXT_105 + var4 * TEXT_106);
      float var7 = Mth.cos(var2) * (TEXT_107 + var3 * TEXT_108);
      var1.pushMatrix();
      var1.translate(0.0F, TEXT_109, TEXT_110);
      var1.rotateX(var5 + var7);
      var1.rotateZ(var6 * TEXT_111);
      var1.renderCube(TEXT_112, 0.0F, 0.0F, 1.0F, TEXT_113, 1.0F, 0, 15);
      var1.translate(0.0F, TEXT_114, 0.0F);
      var1.rotateX(var7 * TEXT_115 + TEXT_116);
      var1.rotateZ(var6 * TEXT_117);
      var1.renderCube(TEXT_118, 0.0F, 0.0F, 1.0F, TEXT_119, 1.0F, 4, 15);
      var1.popMatrix();
   }

   public void render(CatModelBuffer var1, CatPetAnimator var2, float var3, float var4) {
      float var5 = var2.lerpValue(var3);
      float var6 = var2.lerp3(var3);
      float var7 = var2.lerp2(var3);
      float var8 = var2.lerpPose(var3);
      float var9 = var2.lerp(var3);
      float var10 = var2.getLerpedValue(var3);
      float var11 = var2.getLerp(var3);
      float var12 = var7 * var7 * TEXT_3;
      float var13 = Mth.sin(var4 * TEXT_4) * TEXT_5 * (1.0F - var6 * TEXT_6);
      float var14 = Mth.sin(var5 * 2.0F) * var6 * TEXT_7;
      this.renderTail(var1, var7);
      var1.pushMatrix();
      var1.translate(0.0F, var12 + var13 + var14, 0.0F);
      var1.scale(1.0F, TEXT_8, 1.0F);
      var1.translate(0.0F, TEXT_9, 0.0F);
      this.render(var1, var5, var6);
      this.renderLegs(var1, var5, var6);
      this.renderLegs(var1, var4, var5, var6, var7, var8, var9, var10);
      this.renderLegs(var1, var11, var6, var7);
      var1.popMatrix();
   }

   private void renderTail(CatModelBuffer var1, float var2) {
      float var3 = 1.0F - var2 * TEXT_10;
      var1.pushMatrix();
      var1.translate(0.0F, TEXT_11, TEXT_12);
      var1.render(TEXT_13 * var3, TEXT_14 * var3, 0.0F, TEXT_15, 24);
      var1.popMatrix();
   }

   private void render(CatModelBuffer var1, float var2, float var3) {
      var1.pushMatrix();
      var1.translate(0.0F, TEXT_16, TEXT_17);
      var1.rotateX(TEXT_18 + Mth.sin(var2 * 2.0F) * var3 * TEXT_19);
      var1.rotateZ(Mth.sin(var2) * var3 * 2.0F);
      var1.renderCube(TEXT_20, TEXT_21, TEXT_22, TEXT_23, TEXT_24, TEXT_25, 20, 0);
      var1.popMatrix();
   }

   private void renderBody(CatModelBuffer var1, float var2, float var3, float var4) {
      float var5 = Mth.sin(var3) * var4;
      float var6 = Math.max(0.0F, Mth.cos(var3)) * var4;
      var1.pushMatrix();
      var1.translate(var2, TEXT_37 - var6 * TEXT_38, TEXT_39);
      var1.rotateX(var5 * TEXT_40 - var6 * TEXT_41);
      var1.renderCube(TEXT_42, 0.0F, 1.0F, 2.0F, TEXT_43, 2.0F, 8, 13);
      var1.popMatrix();
   }

   private void renderLeg(CatModelBuffer var1, float var2, float var3, float var4) {
      float var5 = Mth.sin(var3) * var4;
      float var6 = Math.max(0.0F, Mth.cos(var3)) * var4;
      var1.pushMatrix();
      var1.translate(var2, TEXT_30 - var6 * TEXT_31, TEXT_32);
      var1.rotateX(var5 * TEXT_33 - var6 * TEXT_34);
      var1.renderCube(TEXT_35, 0.0F, 0.0F, 2.0F, TEXT_36, 2.0F, 40, 0);
      var1.popMatrix();
   }
}
