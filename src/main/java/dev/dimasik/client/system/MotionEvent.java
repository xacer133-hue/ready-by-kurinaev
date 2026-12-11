package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.phys.Vec3;

public class MotionEvent extends CancellableEvent implements EventMarker {
   private Vec3 position;

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   @Generated
   public void setPosition3(Vec3 var1) {
      this.position = var1;
   }

   @Generated
   public MotionEvent(Vec3 var1) {
      this.position = var1;
   }
}
