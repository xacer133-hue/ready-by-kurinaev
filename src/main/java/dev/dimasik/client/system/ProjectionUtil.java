package dev.dimasik.client.system;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class ProjectionUtil extends Rotation {
   private static final double TEXT_1 = 999.0;
   private static final double TEXT_2 = 999.0;
   private static final double TEXT_3 = 999.0;
   private static final double TEXT_4 = -999.0;
   private static final double TEXT_5 = 999.0;
   private static final double TEXT_6 = -999.0;
   private static final float TEXT_7 = -90.0F;
   private static final float TEXT_8 = 90.0F;

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      float var3 = var2.x;
      float var4 = var2.y;
      float var5 = var1.x;
      float var6 = var1.y;
      double var7 = Mth.wrapDegrees(var3 - var5);
      double var9 = var4 - var6;
      double var11 = TEXT_1;
      double var13 = TEXT_2;
      float var15 = (float)Math.max(Math.min(var7, TEXT_3), TEXT_4);
      float var16 = (float)Math.max(Math.min(var9, TEXT_5), TEXT_6);
      var3 = var5 + var15;
      var4 = var6 + var16;
      Vector2f var17 = new Vector2f(var3, var4);
      var3 = var17.x;
      var4 = Math.max(TEXT_7, Math.min(TEXT_8, var17.y));
      return new Vector2f(MouseSensitivityModel.computeSensitivity(var3), MouseSensitivityModel.computeSensitivity(var4));
   }

   public ProjectionUtil(Vec3 var1) {
      super(var1, Rotation.RotationSpeed.FAST);
   }
}
