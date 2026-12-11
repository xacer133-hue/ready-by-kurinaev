package dev.dimasik.client.system;

import net.minecraft.util.Mth;

public class CategoryAnimation {
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private DoubleTransform doubleTransform;
   private long time;
   private double amount;
   private boolean enabled;
   private static final double TEXT_1 = 2.0;
   private static final double amount2 = 1.0E9;

   public boolean isFinished() {
      return this.getProgress() >= 1.0;
   }

   public CategoryAnimation(float var1, float var2) {
      this(var1, var2, EasingCurves.doubleTransform);
   }

   public void snapTo(float var1) {
      this.value = var1;
      this.value2 = var1;
      this.value3 = var1;
      this.enabled = false;
   }

   public boolean isClosing() {
      return !this.isFinished();
   }

   public void setTargetValue(float var1) {
      if (this.value2 != var1 || !this.enabled) {
         this.value2 = var1;
         this.value3 = this.value;
         this.time = System.nanoTime();
         this.amount = 1.0 / this.value4 * TEXT_1;
         this.enabled = true;
      }

      if (this.isFinished()) {
         this.value = this.value2;
         this.enabled = false;
      } else {
         double var2 = this.getProgress();
         float var4 = (float)this.doubleTransform.apply(var2);
         this.value = Mth.lerp(var4, this.value3, this.value2);
      }
   }

   public float getValue2() {
      return this.value2;
   }

   public void setTransform(DoubleTransform var1) {
      this.doubleTransform = var1 != null ? var1 : EasingCurves.doubleTransform;
   }

   public void setDuration(float var1) {
      this.value4 = var1;
      this.amount = 1.0 / var1;
   }

   private double getProgress() {
      if (!this.enabled) {
         return 1.0;
      }

      long var1 = System.nanoTime();
      double var3 = (var1 - this.time) / amount2;
      return Mth.clamp(var3 / this.amount, 0.0, 1.0);
   }

   public CategoryAnimation(float var1, float var2, DoubleTransform var3) {
      this.value = var1;
      this.value2 = var1;
      this.value3 = var1;
      this.value4 = var2;
      this.doubleTransform = var3 != null ? var3 : EasingCurves.doubleTransform;
      this.time = 0L;
      this.amount = 0.0;
      this.enabled = false;
   }

   public float getValue() {
      return this.value;
   }
}
