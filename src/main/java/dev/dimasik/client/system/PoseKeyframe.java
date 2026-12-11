package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;

public class PoseKeyframe implements PoseTransformer {
   public static int count = 0;
   public int count2 = 0;
   public int count3 = count;

   public void applyTransform(PoseStack var1) {
   }

   public int getCount3() {
      return this.count3;
   }

   public void setCount3(int var1) {
      this.count3 = var1;
   }

   protected PoseKeyframe() {
   }
}
