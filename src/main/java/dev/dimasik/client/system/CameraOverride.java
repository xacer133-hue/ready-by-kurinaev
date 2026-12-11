package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;

public class CameraOverride {
   @FieldName
   public void setRotation(double var1, double var3, double var5) {
      if (Minecraft.getInstance().gameRenderer.mainCamera() instanceof CameraAccessor var8) {
         var8.hMI5_0$setRotationValues((float)var1, (float)var3, (float)var5);
      }
   }

   @FieldName
   public void setCameraPos(double var1, double var3, double var5) {
      if (Minecraft.getInstance().gameRenderer.mainCamera() instanceof CameraAccessor var8) {
         var8.hMI5_0$setPosValues((float)var1, (float)var3, (float)var5);
      }
   }
}
