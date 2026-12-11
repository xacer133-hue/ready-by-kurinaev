package dev.dimasik.client.system;

import lombok.Generated;

public class FireworkRotation implements EventMarker {
   private float value;
   private float value2;

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public FireworkRotation(float var1, float var2) {
      this.value = var1;
      this.value2 = var2;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }
}
