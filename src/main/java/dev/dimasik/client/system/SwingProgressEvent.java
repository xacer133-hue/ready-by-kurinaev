package dev.dimasik.client.system;

import lombok.Generated;

public class SwingProgressEvent extends CancellableEvent implements EventMarker {
   public float value;

   @Generated
   public SwingProgressEvent(float var1) {
      this.value = var1;
   }

   @Generated
   public void setValue11(float var1) {
      this.value = var1;
   }

   @Generated
   public float getValue() {
      return this.value;
   }
}
