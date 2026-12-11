package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.HpHelper;
import dev.dimasik.client.module.render.Ambience;
import dev.dimasik.client.module.render.ShaderMist;
import net.minecraft.client.renderer.CloudRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CloudRenderer.class)
public abstract class CloudRendererMixin {
   @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private int ghoulCloudColor(int var1) {
      return HpHelper.isHpHelperActive() ? HpHelper.getHealthColor() : var1;
   }

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void removeClouds(CallbackInfo var1) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         Ambience var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAmbience();
         if (var2 != null && var2.shouldRenderSky()) {
            var1.cancel();
         } else {
            ShaderMist var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getShaderMist();
            if (var3 != null && var3.isEnabled2()) {
               var1.cancel();
            }
         }
      }
   }
}
