package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class CameraSmoother extends Rotation {
   private static final double TEXT_1 = 360.0;
   private static final double TEXT_2 = 360.0;
   private static final float TEXT_3 = 5.0F;
   private static final float TEXT_4 = 4.0F;
   private static final float TEXT_5 = 20.0F;
   private static final double TEXT_6 = 20.0;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 900.0;
   private static final double TEXT_9 = 100.0;
   private static final float TEXT_10 = -90.0F;
   private static final float TEXT_11 = 90.0F;

   public CameraSmoother(Vec3 var1) {
      super(var1, Rotation.RotationSpeed.SLOW);
   }

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      float var3 = var2.x;
      float var4 = var2.y;
      float var5 = var1.x;
      float var6 = var1.y;
      double var7 = Mth.wrapDegrees(var3 - var5);
      double var9 = var4 - var6;
      double var11 = Math.sqrt(var7 * var7 + var9 * var9);
      if (var11 == 0.0) {
         return new Vector2f(var1.x, var1.y);
      }

      double var13 = Math.abs(var7 / var11);
      double var15 = Math.abs(var9 / var11);
      double var17 = TEXT_1 * var13;
      double var19 = TEXT_2 * var15;
      float var21 = (float)Math.max(Math.min(var7, var17), -var17);
      float var22 = (float)Math.max(Math.min(var9, var19), -var19);
      float var23 = !this.enabled3 ? this.randomSigned(TEXT_3) : 0.0F;
      float var24 = !this.enabled3 ? this.randomSigned(TEXT_4) : 0.0F;
      var3 = var5 + var21 + var23;
      var4 = var6 + var22 + var24;

      for (int var25 = 1; var25 <= (int)(Minecraft.getInstance().getFps() / TEXT_5 + Math.random() * TEXT_6); var25++) {
         if (Math.abs(var21) + Math.abs(var22) > 1.0F) {
            var3 += (float)((Math.random() - TEXT_7) / TEXT_8);
            var4 -= (float)(Math.random() / TEXT_9);
         }

         Vector2f var26 = new Vector2f(var3, var4);
         var3 = var26.x;
         var4 = Math.max(TEXT_10, Math.min(TEXT_11, var26.y));
      }

      return new Vector2f(MouseSensitivityModel.computeSensitivity(var3), MouseSensitivityModel.computeSensitivity(var4));
   }
}
