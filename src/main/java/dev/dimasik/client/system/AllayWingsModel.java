package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class AllayWingsModel extends WingModel {
   private final ModelBone modelBone = createBone(0, 0);
   private final ModelBone modelBone2;
   private final ModelBone modelBone3;
   private static final float TEXT_1 = -8.0F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = -16.0F;
   private static final float TEXT_4 = -8.0F;
   private static final float TEXT_5 = -0.5F;

   public AllayWingsModel() {
      this.modelBone2 = TexturedQuadPart.createQuad(0.0F, TEXT_1, 0.0F, 16, 16, 0, 0, 64, 64);
      this.modelBone2.setPosition(TEXT_2, 1.0F, 2.0F);
      this.modelBone3 = TexturedQuadPart.createQuad(TEXT_3, TEXT_4, 0.0F, 16, 16, 16, 0, 64, 64);
      this.modelBone3.setPosition(TEXT_5, 1.0F, 2.0F);
      this.modelBone.addChild(this.modelBone2);
      this.modelBone.addChild(this.modelBone3);
   }

   @Override
   public void renderWings(
      WingAnimator var1, float var2, PoseStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      WingMotion var11 = (WingMotion)var1;
      setWingRotation(this.modelBone2, this.modelBone3, var11.getWingPosition2(0, var2));
      this.modelBone.render(var3, var4, var5, var6, var7, var8, var9, var10);
   }
}
