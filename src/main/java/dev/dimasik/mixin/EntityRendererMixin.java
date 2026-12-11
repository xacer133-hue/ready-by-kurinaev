package dev.dimasik.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.Optimization;
import dev.dimasik.client.module.render.FullBright;
import dev.dimasik.client.system.EntityRenderEvent;
import dev.dimasik.client.system.NameProtectFormatter;
import dev.dimasik.client.system.OptimizationFlags;
import dev.dimasik.client.system.EntityIdAccess;
import dev.dimasik.client.system.RemovalFeatureEvent;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
   @Inject(method = "extractShadow", at = @At("HEAD"), cancellable = true, require = 0)
   private void skipShadow(CallbackInfo var1) {
      if (Optimization.isMediumEnabled()) {
         var1.cancel();
      }
   }

   @Inject(method = "getPackedLightCoords", at = @At("RETURN"), cancellable = true)
   private void applyAdaptiveFullBright(Entity var1, float var2, CallbackInfoReturnable<Integer> var3) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         FullBright var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFullBright();
         if (var4 != null) {
            var3.setReturnValue(var4.getLightLevel((Integer)var3.getReturnValue(), var1.getLightProbePosition(var2)));
         }
      }
   }

   @Inject(method = "extractRenderState", at = @At("RETURN"))
   private void updateEntityEspState(Entity var1, EntityRenderState var2, float var3, CallbackInfo var4) {
      ((EntityIdAccess)var2).dimasik$setEntityId(var1.getId());
      if (var2.nameTag != null) {
         var2.nameTag = NameProtectFormatter.formatComponent4(var2.nameTag);
      }

      if (var2 instanceof AvatarRenderState var5 && var5.scoreText != null) {
         var5.scoreText = NameProtectFormatter.formatComponent4(var5.scoreText);
      }

      EntityRenderEvent var6 = new EntityRenderEvent(var1, var2);
      DimasikClient.getDimasikClient().getEventBus().post(var6);
   }

   @Inject(
      method = "submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void renderLabelIfPresent(EntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.HOLOGRAMS)) {
         var5.cancel();
      }
   }
}
