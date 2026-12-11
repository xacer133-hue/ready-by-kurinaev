package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;

public class ItemTransformAnimation {
   private final ArrayList<PoseKeyframe> poseKeyframeList = new ArrayList<>();

   @FieldName("rotateZ")
   public void setRotationRange(int var1, int var2, float var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         this.addKeyframe(var4, new PoseRotation(var3, 0.0F, 0.0F, 0.0F));
      }
   }

   @FieldName("moveY")
   public void addKeyframes(int var1, int var2, float var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         this.addKeyframe(var4, new MoveKeyframe(var3));
      }
   }

   @FieldName("rotateX")
   public void setRange(int var1, int var2, float var3, float var4, float var5, float var6) {
      for (int var7 = var1; var7 <= var2; var7++) {
         this.addKeyframe(var7, new RotationTransform(var3, var4, var5, var6));
      }
   }

   public void clearKeyframes() {
      this.poseKeyframeList.clear();
   }

   @FieldName("moveZ")
   public void addOffsetRange(int var1, int var2, float var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         this.addKeyframe(var4, new OffsetTransform(var3));
      }
   }

   @FieldName("rotateY")
   public void addRotation(int var1, int var2, float var3, float var4, float var5, float var6) {
      for (int var7 = var1; var7 <= var2; var7++) {
         this.addKeyframe(var7, new RotateTransform(var3, var4, var5, var6));
      }
   }

   @FieldName("rotateX")
   public void addRotationRange(int var1, int var2, float var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         this.addKeyframe(var4, new RotationTransform(var3, 0.0F, 0.0F, 0.0F));
      }
   }

   @FieldName("scale")
   public void setScaleRange(int var1, int var2, float var3, float var4, float var5) {
      for (int var6 = var1; var6 <= var2; var6++) {
         this.addKeyframe(var6, new ScaleTransform(var3, var4, var5));
      }
   }

   public void applyKeyframes(int var1, PoseStack var2) {
      this.poseKeyframeList.reversed().forEach(var2x -> {
         if (var2x.count2 == var1) {
            var2x.applyTransform(var2);
         }
      });
   }

   private void addKeyframe(int var1, PoseKeyframe var2) {
      var2.count2 = var1;
      this.poseKeyframeList.add(var2);
   }

   @FieldName("rotateZ")
   public void setRotation(int var1, int var2, float var3, float var4, float var5, float var6) {
      for (int var7 = var1; var7 <= var2; var7++) {
         this.addKeyframe(var7, new PoseRotation(var3, var4, var5, var6));
      }
   }

   @FieldName("rotateY")
   public void applyRotation(int var1, int var2, float var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         this.addKeyframe(var4, new RotateTransform(var3, 0.0F, 0.0F, 0.0F));
      }
   }

   @FieldName("moveX")
   public void addRange(int var1, int var2, float var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         this.addKeyframe(var4, new TranslateAction(var3));
      }
   }
}
