package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;

public class ScaleTransform extends PoseKeyframe implements PoseTransformer {
   public float value;
   public float value2;
   public float value3;

   @Override
   public void applyTransform(PoseStack var1) {
      var1.scale(this.value, this.value2, this.value3);
   }

   public ScaleTransform(float var1, float var2, float var3) {
      this.value = var1;
      this.value2 = var2;
      this.value3 = var3;
   }
}
