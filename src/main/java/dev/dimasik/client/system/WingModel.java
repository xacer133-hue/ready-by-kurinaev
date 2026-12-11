package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.phys.Vec3;

public abstract class WingModel {
   public abstract void renderWings(
      WingAnimator var1, float var2, PoseStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   );

   public static ModelBone createBone(int var0, int var1) {
      return new ModelBone(64, 64, var0, var1);
   }

   public static void setWingRotation(ModelBone var0, ModelBone var1, Vec3 var2) {
      var1.value4 = var0.value4 = MathUtil.scale2((float)var2.x);
      var0.value5 = MathUtil.scale2((float)var2.y);
      var1.value5 = -var0.value5;
      var0.value6 = MathUtil.scale2((float)var2.z);
      var1.value6 = -var0.value6;
   }
}
