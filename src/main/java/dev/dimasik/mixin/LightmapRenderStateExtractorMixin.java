package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.FullBright;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {
   @Inject(method = "extract", at = @At("TAIL"))
   private void applyFullBright(LightmapRenderState var1, float var2, CallbackInfo var3) {
      if (var1.needsUpdate && DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         FullBright var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFullBright();
         if (var4 != null) {
            var1.ambientColor = new Vector3f(var4.adjustGamma(var1.ambientColor.x()), var4.adjustGamma(var1.ambientColor.y()), var4.adjustGamma(var1.ambientColor.z()));
         }
      }
   }
}
