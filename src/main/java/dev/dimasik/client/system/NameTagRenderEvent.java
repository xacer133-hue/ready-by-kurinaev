package dev.dimasik.client.system;

import lombok.Generated;

public class NameTagRenderEvent extends CancellableEvent implements EventMarker {
   private final float value;
   private final float value2;
   private final int count;
   private final boolean enabled2;

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public NameTagRenderEvent(float var1, float var2, int var3, boolean var4) {
      this.value = var1;
      this.value2 = var2;
      this.count = var3;
      this.enabled2 = var4;
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }
}
