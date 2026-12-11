package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class Rotation implements MinecraftAccess {
   private Rotation.RotationSpeed rotationSpeed = Rotation.RotationSpeed.SLOW;
   private boolean enabled = false;
   private boolean enabled2 = false;
   protected boolean enabled3 = false;
   protected Vec3 position;

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   public Vector2f getRotationOffset() {
      Vec3 var1 = mc.player.getEyePosition();
      Vec3 var2 = this.position.subtract(var1).normalize();
      float var3 = (float)Math.toDegrees(Math.atan2(-var2.x, var2.z));
      float var4 = (float)Math.toDegrees(Math.asin(var2.y));
      return new Vector2f(var3, -var4);
   }

   @Generated
   public void setEnabled3(boolean var1) {
      this.enabled3 = var1;
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   public void setPosition(Vec3 var1) {
      this.position = var1;
      this.enabled3 = false;
   }

   public void reset11() {
   }

   @Generated
   public Rotation.RotationSpeed getRotationSpeed() {
      return this.rotationSpeed;
   }

   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      return new Vector2f();
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   public Rotation(Vec3 var1) {
      this.position = var1;
   }

   @Generated
   public void setRotationSpeed(Rotation.RotationSpeed var1) {
      this.rotationSpeed = var1;
   }

   public void reset4() {
   }

   @Generated
   public void setEnabled2(boolean var1) {
      this.enabled2 = var1;
   }

   public Vector2f computeAimStep(Vector2f var1, Vector2f var2) {
      return new Vector2f();
   }

   @Generated
   public boolean shouldApply() {
      return this.enabled;
   }

   public Rotation(Vec3 var1, Rotation.RotationSpeed var2) {
      this.position = var1;
      this.rotationSpeed = var2;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public enum RotationSpeed {
      SLOW,
      MEDIUM,
      FAST;
   }
}
