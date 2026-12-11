package dev.dimasik.client.system;

import lombok.Generated;
import org.joml.Vector2f;

public class RotationEvent implements EventMarker {
   private final Vector2f offset;

   @Generated
   public Vector2f getOffset() {
      return this.offset;
   }

   @Generated
   public RotationEvent(Vector2f var1) {
      this.offset = var1;
   }
}
