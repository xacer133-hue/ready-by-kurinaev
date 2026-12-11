package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.GpuDevice;
import dev.dimasik.client.system.TextWidthCache;
import dev.dimasik.client.system.EspOutlineRenderType;
import dev.dimasik.client.system.SpriteRegionCache;
import dev.dimasik.client.system.BatchedItemAtlas;
import net.minecraft.client.renderer.ShaderManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ShaderManager.class)
public abstract class ShaderManagerMixin {
   private static final String VULKAN = "Vulkan";

   @WrapOperation(
      method = "apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/GpuDevice;clearPipelineCache()V")
   )
   private void dimasik$submitBeforeShaderReload(GpuDevice var1, Operation<Void> var2) {
      if (VULKAN.equals(var1.getDeviceInfo().backendName())) {
         var1.createCommandEncoder().submit();
      }

      var2.call(new Object[]{var1});
      BatchedItemAtlas.incrementCount();
      SpriteRegionCache.clear();
      EspOutlineRenderType.clear();
      TextWidthCache.increment();
   }
}
