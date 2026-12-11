package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;

public class OffsetTransform extends PoseKeyframe implements PoseTransformer {
   public float value;

   public OffsetTransform(float var1) {
      this.value = var1;
   }

   @Override
   public void applyTransform(PoseStack var1) {
      var1.translate(0.0F, 0.0F, this.value);
   }
}
