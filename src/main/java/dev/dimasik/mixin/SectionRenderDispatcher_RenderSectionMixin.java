package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.BetterMinecraft;
import dev.dimasik.mixin.annotation.IfModLoaded;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModLoaded("!sodium")
@Mixin(RenderSection.class)
public class SectionRenderDispatcher_RenderSectionMixin {
   @Inject(method = "setSectionNode", at = @At("TAIL"))
   private void movedSection(long var1, CallbackInfo var3) {
      DimasikClient var4 = DimasikClient.getDimasikClient();
      if (var4 != null && var4.getClientManagerRegistry() != null && var4.getClientManagerRegistry().getManager() != null) {
         BetterMinecraft var5 = var4.getClientManagerRegistry().getManager().getBetterMinecraft();
         if (var5.isEnabled() && var5.animationChankov.getValue()) {
            var5.blockAnimOrigin.registerSection((RenderSection)(Object)this);
         }
      }
   }
}
