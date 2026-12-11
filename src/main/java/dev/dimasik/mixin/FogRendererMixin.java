package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.CameraUpdateEvent;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FogRendererMixin {
   private static final float TEXT_1 = 16.0F;
   private static final float value = 1.0E7F;
   private static final float value2 = 1.0E7F;

   @Inject(method = "setupFog", at = @At("RETURN"))
   private void modifyFog(Camera var1, int var2, DeltaTracker var3, float var4, ClientLevel var5, CallbackInfoReturnable<FogData> var6) {
      if (DimasikClient.getDimasikClient() != null) {
         FogData var7 = (FogData)var6.getReturnValue();
         CameraUpdateEvent var8 = new CameraUpdateEvent(var1, Math.max(TEXT_1, var7.renderDistanceEnd));
         DimasikClient.getDimasikClient().getEventBus().post(var8);
         if (var8.getEnabled()) {
            if (var8.getEnabled2()) {
               var7.color.set(ColorHelper.toVector4f(var8.getCount()));
               if (var7.color.w == 0.0F) {
                  var7.color.w = 1.0F;
               }
            }

            if (var8.getEnabled3()) {
               var7.environmentalStart = value;
               var7.environmentalEnd = value2;
               var7.renderDistanceStart = var8.getValue2();
               var7.renderDistanceEnd = var8.getValue3();
               var7.skyEnd = var8.getValue3();
               var7.cloudEnd = var8.getValue3();
            }
         }
      }
   }
}
