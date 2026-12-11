package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;

public class TranslateAction extends PoseKeyframe implements PoseTransformer {
   public float value;

   public TranslateAction(float var1) {
      this.value = var1;
   }

   @Override
   public void applyTransform(PoseStack var1) {
      var1.translate(this.value, 0.0F, 0.0F);
   }
}
