package dev.dimasik.client.system;

import lombok.Generated;

public class MouseClickEvent extends CancellableEvent implements EventMarker {
   private final float value;
   private final float value2;
   private final int count;

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public MouseClickEvent(float var1, float var2, int var3) {
      this.value = var1;
      this.value2 = var2;
      this.count = var3;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public int getCount() {
      return this.count;
   }
}
