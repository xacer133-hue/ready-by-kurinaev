package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderPass;
import dev.dimasik.client.system.ChunkAnimation;
import dev.dimasik.mixin.annotation.IfModLoaded;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModLoaded("sodium")
@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.DefaultChunkRenderer", remap = false)
public class DefaultChunkRendererMixin implements ChunkAnimation.ChunkAnimationCloser {
   @Unique
   private ChunkAnimation dimasik$chunkAnimation;

   @Inject(method = "render", at = @At("HEAD"))
   private void dimasik$prepareChunkOffsets(CallbackInfo var1) {
      if (this.dimasik$chunkAnimation == null) {
         this.dimasik$chunkAnimation = new ChunkAnimation();
      }

      this.dimasik$chunkAnimation.ensureBuffer();
   }

   @WrapOperation(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/lists/ChunkRenderList;getRegion()Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;",
         ordinal = 0
      )
   )
   @Coerce
   private Object dimasik$prepareRegionOffsets(@Coerce Object var1, Operation<Object> var2) {
      Object var3 = var2.call(new Object[]{var1});
      this.dimasik$chunkAnimation.getBuffer((ChunkAnimation.ChunkMeshProvider)var3);
      return var3;
   }

   @WrapOperation(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/gpu/device/context/DrawContext;updateData(Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;Lnet/caffeinemc/mods/sodium/client/render/viewport/CameraTransform;)V"
      )
   )
   private void dimasik$bindChunkOffsets(@Coerce Object var1, @Coerce Object var2, @Coerce Object var3, Operation<Void> var4, @Local RenderPass var5) {
      var5.setUniform(ChunkAnimation.getDimasikchunkoffsets2(), this.dimasik$chunkAnimation.getBuffer((ChunkAnimation.ChunkMeshProvider)var2));
      var4.call(new Object[]{var1, var2, var3});
   }

   @Inject(method = "rotate", at = @At("HEAD"))
   private void dimasik$nextAnimationFrame(CallbackInfo var1) {
      if (this.dimasik$chunkAnimation != null) {
         this.dimasik$chunkAnimation.clear();
      }
   }

   @Override
   public void dimasik$closeChunkAnimation() {
      if (this.dimasik$chunkAnimation != null) {
         this.dimasik$chunkAnimation.close();
         this.dimasik$chunkAnimation = null;
      }
   }
}
