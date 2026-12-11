package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class ItemModelPart extends WingModel {
   private final ModelBone modelBone = createBone(0, 0);
   private final ModelBone modelBone2 = createBone(0, 0);
   private final ModelBone modelBone3;
   private static final float TEXT_1 = -8.0F;
   private static final float TEXT_2 = 2.5F;
   private static final float TEXT_3 = -19.0F;
   private static final float TEXT_4 = -8.0F;
   private static final float TEXT_5 = 2.5F;

   public ItemModelPart() {
      this.modelBone2.addCube(0.0F, TEXT_1, 0.0F, 19, 24, 0);
      this.modelBone2.setPosition(0.0F, 2.0F, TEXT_2);
      this.modelBone3 = createBone(0, 24);
      this.modelBone3.addCube(TEXT_3, TEXT_4, 0.0F, 19, 24, 0);
      this.modelBone3.setPosition(0.0F, 2.0F, TEXT_5);
      this.modelBone.addChild(this.modelBone2);
      this.modelBone.addChild(this.modelBone3);
   }

   @Override
   public void renderWings(
      WingAnimator var1, float var2, PoseStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      CosmeticBobbing var11 = (CosmeticBobbing)var1;
      setWingRotation(this.modelBone2, this.modelBone3, var11.getBobOffset(var2));
      this.modelBone.render(var3, var4, var5, var6, var7, var8, var9, var10);
   }
}
