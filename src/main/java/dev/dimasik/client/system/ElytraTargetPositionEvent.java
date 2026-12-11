package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.phys.Vec3;

public class ElytraTargetPositionEvent implements EventMarker {
   private Vec3 position;

   @Generated
   public void setPosition2(Vec3 var1) {
      this.position = var1;
   }

   @Generated
   public ElytraTargetPositionEvent(Vec3 var1) {
      this.position = var1;
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }
}
