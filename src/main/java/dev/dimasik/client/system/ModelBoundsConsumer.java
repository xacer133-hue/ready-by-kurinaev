package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

public final class ModelBoundsConsumer implements VertexConsumer {
   private float value = Float.POSITIVE_INFINITY;
   private float value2 = Float.POSITIVE_INFINITY;
   private float value3 = Float.POSITIVE_INFINITY;
   private float value4 = Float.NEGATIVE_INFINITY;
   private float value5 = Float.NEGATIVE_INFINITY;
   private float value6 = Float.NEGATIVE_INFINITY;
   private static final float TEXT_1 = -1.0F;
   private static final float TEXT_2 = 180.0F;
   private static final float value7 = 1.0E-4F;
   private static final float value8 = 1.0E-4F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_4 = 0.5F;
   private static final float TEXT_5 = 0.5F;

   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      return this;
   }

   public static void orient(PoseStack var0, float var1, float var2, boolean var3) {
      var0.scale(1.0F, 1.0F, TEXT_1);
      var0.mulPose(Axis.XP.rotationDegrees(var1));
      var0.mulPose(Axis.YP.rotationDegrees(var2));
      if (var3) {
         var0.mulPose(Axis.ZP.rotationDegrees(TEXT_2));
      }
   }

   public VertexConsumer setLineWidth(float var1) {
      return this;
   }

   public VertexConsumer setUv2(int var1, int var2) {
      return this;
   }

   public void fit(PoseStack var1, float var2, float var3, float var4, float var5) {
      if (!Float.isFinite(this.value)) {
         var1.translate(var2, var3, 0.0F);
      } else {
         float var6 = Math.min(var4 / Math.max(value7, this.value4 - this.value), var5 / Math.max(value8, this.value5 - this.value2));
         var1.translate(
            var2 - (this.value + this.value4) * TEXT_3 * var6,
            var3 - (this.value2 + this.value5) * TEXT_4 * var6,
            -(this.value3 + this.value6) * TEXT_5 * var6
         );
         var1.scale(var6, var6, var6);
      }
   }

   public VertexConsumer setUv1(int var1, int var2) {
      return this;
   }

   public VertexConsumer setNormal(float var1, float var2, float var3) {
      return this;
   }

   public VertexConsumer setUv(float var1, float var2) {
      return this;
   }

   public VertexConsumer addVertex(float var1, float var2, float var3) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(var3)) {
         this.value = Math.min(this.value, var1);
         this.value2 = Math.min(this.value2, var2);
         this.value3 = Math.min(this.value3, var3);
         this.value4 = Math.max(this.value4, var1);
         this.value5 = Math.max(this.value5, var2);
         this.value6 = Math.max(this.value6, var3);
      }

      return this;
   }

   public VertexConsumer setColor(int var1) {
      return this;
   }
}
