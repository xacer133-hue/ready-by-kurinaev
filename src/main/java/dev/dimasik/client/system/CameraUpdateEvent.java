package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.client.Camera;

public class CameraUpdateEvent extends CancellableEvent implements EventMarker {
   private final Camera camera;
   private final float value;
   private float value2;
   private float value3;
   private int count;
   private boolean enabled3;
   private boolean enabled2;

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   @Generated
   public float getValue3() {
      return this.value3;
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   public void set(float var1, float var2) {
      this.value2 = var1;
      this.value3 = var2;
      this.enabled3 = true;
      this.setEnabled(true);
   }

   public CameraUpdateEvent(Camera var1, float var2) {
      this.camera = var1;
      this.value = var2;
      this.value3 = var2;
   }

   public void setTicks(int var1) {
      this.count = var1;
      this.enabled2 = true;
      this.setEnabled(true);
   }

   @Generated
   public Camera getCamera() {
      return this.camera;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }
}
