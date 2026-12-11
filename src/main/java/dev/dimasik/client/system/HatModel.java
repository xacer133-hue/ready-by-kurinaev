package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class HatModel {
   private static final BedrockModel bedrockModel = buildModel();
   private static final float TEXT_1 = -5.0F;
   private static final float TEXT_2 = -1.0F;
   private static final float TEXT_3 = -5.0F;
   private static final float TEXT_4 = 10.0F;
   private static final float TEXT_5 = 10.0F;
   private static final float TEXT_6 = 10.0F;
   private static final float TEXT_7 = -0.4F;
   private static final float TEXT_8 = -0.4F;
   private static final float TEXT_9 = -0.4F;

   private HatModel() {
   }

   public static void renderHat(PoseStack var0, VertexConsumer var1, int var2, int var3, float var4) {
      CuboidModelRenderer.render(var0, var1, bedrockModel, var2, var3, 1.0F, 1.0F, 1.0F, var4);
   }

   private static BedrockModel buildModel() {
      BedrockModel var0 = new BedrockModel();
      BedrockModel.BedrockBone var1 = new BedrockModel.BedrockBone();
      BedrockModel.BedrockCube var2 = new BedrockModel.BedrockCube();
      var2.value7 = TEXT_1;
      var2.value8 = TEXT_2;
      var2.value9 = TEXT_3;
      var2.value10 = TEXT_4;
      var2.value11 = TEXT_5;
      var2.value12 = TEXT_6;
      var2.value21 = TEXT_7;
      var2.value22 = TEXT_8;
      var2.value23 = TEXT_9;
      var1.bedrockCubeList.add(var2);
      var0.bedrockBoneList2.add(var1);
      return var0;
   }
}
