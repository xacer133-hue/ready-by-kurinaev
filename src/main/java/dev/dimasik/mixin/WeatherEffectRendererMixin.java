package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.Ambience;
import dev.dimasik.client.module.render.Rain;
import dev.dimasik.client.system.OptimizationFlags;
import dev.dimasik.client.system.RemovalFeatureEvent;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherEffectRendererMixin {
   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void cancelVanillaPrecipitation(CallbackInfo var1) {
      if (shouldSuppressVanillaWeather()) {
         var1.cancel();
      }
   }

   private static boolean shouldSuppressVanillaWeather() {
      if (DimasikClient.getDimasikClient() == null) {
         return false;
      }

      Ambience var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAmbience();
      return Rain.getEnabled6() || OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.RAIN) || var0 != null && var0.shouldRenderWeather();
   }
}
