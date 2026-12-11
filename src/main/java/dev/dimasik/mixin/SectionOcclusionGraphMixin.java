package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.SectionUpdateEvent;
import net.minecraft.client.renderer.SectionOcclusionGraph;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.ChunkLoadingRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SectionOcclusionGraph.class)
public class SectionOcclusionGraphMixin {
   @Inject(method = "update", at = @At("HEAD"))
   private void updateSectionOcclusionGraph(CameraRenderState var1, int var2, ChunkLoadingRenderState var3, CallbackInfo var4) {
      SectionUpdateEvent var5 = new SectionUpdateEvent();
      DimasikClient.getDimasikClient().getEventBus().post(var5);
      var1.smartCull = !var5.getEnabled() && var1.smartCull;
   }
}
