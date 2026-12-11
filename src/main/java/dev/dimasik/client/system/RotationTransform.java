package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

public class RotationTransform extends PoseKeyframe implements PoseTransformer {
   private float value;
   private float value2;
   private float value3;
   private float value4;

   public RotationTransform(float var1, float var2, float var3, float var4) {
      this.value4 = var1;
      this.value = var2;
      this.value2 = var3;
      this.value3 = var4;
   }

   @Override
   public void applyTransform(PoseStack var1) {
      var1.rotateAround(Axis.XP.rotationDegrees(this.value4), this.value, this.value2, this.value3);
   }
}
