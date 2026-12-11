package dev.dimasik.client.system;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class LinearRotationSmoother extends Rotation {
   private final Vector2f offset = new Vector2f();
   private static final float TEXT_1 = -90.0F;
   private static final float TEXT_2 = 90.0F;
   private static final float TEXT_3 = 75.0F;
   private static final float TEXT_4 = 45.0F;
   private static final float TEXT_5 = -90.0F;
   private static final float TEXT_6 = 90.0F;

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      float var3 = Mth.wrapDegrees(var2.x - var1.x);
      float var4 = var2.y - var1.y;
      float var5 = TEXT_3;
      float var6 = TEXT_4;
      float var7 = var1.x + Mth.clamp(var3, -var5, var5);
      float var8 = var1.y + Mth.clamp(var4, -var6, var6);
      var8 = Mth.clamp(var8, TEXT_5, TEXT_6);
      return new Vector2f(MouseSensitivityModel.toSensitivity(var7), MouseSensitivityModel.toSensitivity(var8));
   }

   @Override
   public Vector2f getRotationOffset() {
      return new Vector2f(this.offset);
   }

   public LinearRotationSmoother() {
      super(Vec3.ZERO);
   }

   public void setTarget(float var1, float var2) {
      this.offset.set(Mth.wrapDegrees(var1), Mth.clamp(var2, TEXT_1, TEXT_2));
      this.enabled3 = false;
   }
}
