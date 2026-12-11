package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.phys.Vec3;

public class AimTargetEvent extends CancellableEvent implements EventMarker {
   private Vec3 position;
   private float value;
   private float value2;
   private boolean enabled2;

   @Generated
   public void setEnabled2(boolean var1) {
      this.enabled2 = var1;
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   @Generated
   public AimTargetEvent(Vec3 var1, float var2, float var3, boolean var4) {
      this.position = var1;
      this.value = var2;
      this.value2 = var3;
      this.enabled2 = var4;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public void setPosition(Vec3 var1) {
      this.position = var1;
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   public static class AimTargetUpdateEvent extends AimTargetEvent {
      public AimTargetUpdateEvent(Vec3 var1, float var2, float var3, boolean var4) {
         super(var1, var2, var3, var4);
      }
   }
}
