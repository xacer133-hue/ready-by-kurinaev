package dev.dimasik.client.system;

import net.minecraft.world.phys.Vec3;

public final class MovementSnapshot {
   private Vec3 position = Vec3.ZERO;
   private Vec3 position2 = Vec3.ZERO;
   private boolean enabled;
   private boolean enabled2;

   public void update(Vec3 var1, boolean var2) {
      this.position2 = var1.subtract(this.position);
      this.position = var1;
      this.enabled = var2;
      this.enabled2 = true;
   }

   public void reset() {
      if (!this.enabled2) {
         this.position2 = Vec3.ZERO;
      }

      this.enabled2 = false;
   }

   public MovementSnapshot.MovementFrame createFrame() {
      return new MovementSnapshot.MovementFrame(this.position, this.position2, this.enabled);
   }

   public void set(Vec3 var1, boolean var2) {
      this.position = var1;
      this.enabled = var2;
      this.position2 = Vec3.ZERO;
      this.enabled2 = false;
   }

   public record MovementFrame(Vec3 position, Vec3 movement, boolean onGround) {
      public Vec3 inherited() {
         return new Vec3(this.movement.x, this.onGround ? 0.0 : this.movement.y, this.movement.z);
      }
   }
}
