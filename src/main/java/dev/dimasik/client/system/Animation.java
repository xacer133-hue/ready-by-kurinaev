package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.util.Mth;

public class Animation {
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private static final float TEXT_1 = 0.1F;

   public void update(boolean var1) {
      this.value2 = this.value;
      this.value = Mth.clamp(this.value + (var1 ? this.value3 : -this.value3), this.value4, this.value5);
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public float getValue6() {
      return this.value6;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public void setValue6(float var1) {
      this.value6 = var1;
   }

   public void setup(float var1, float var2, float var3, EasingFunctions.EasingFunction var4, float var5) {
      this.value3 = var3;
      this.value4 = var1;
      this.value5 = var2;
      this.value6 = var4.ease(RotationMath.lerp(this.value2, this.value, var5));
   }

   public boolean isMoving() {
      return this.value6 > TEXT_1;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }
}
