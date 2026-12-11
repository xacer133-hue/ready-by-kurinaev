package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.phys.Vec3;

public class CameraPosEvent extends CancellableEvent implements EventMarker {
   public Vec3 position;
   public final float value;

   @Generated
   public CameraPosEvent(Vec3 var1, float var2) {
      this.position = var1;
      this.value = var2;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   @Generated
   public void setPosition(Vec3 var1) {
      this.position = var1;
   }
}
