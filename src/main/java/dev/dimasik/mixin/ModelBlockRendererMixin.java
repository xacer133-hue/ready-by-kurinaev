package dev.dimasik.mixin;

import dev.dimasik.client.module.misc.Optimization;
import dev.dimasik.client.system.OptimizationFlags;
import dev.dimasik.client.system.RemovalFeatureEvent;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelBlockRenderer.class)
public abstract class ModelBlockRendererMixin {
   @Inject(method = "tesselateBlock", at = @At("HEAD"), cancellable = true)
   private void dimasik$cullVegetation(
      BlockQuadOutput var1,
      float var2,
      float var3,
      float var4,
      BlockAndTintGetter var5,
      BlockPos var6,
      BlockState var7,
      BlockStateModel var8,
      long var9,
      CallbackInfo var11
   ) {
      if (var7.getBlock() instanceof VegetationBlock && (Optimization.isFeatureOff() || OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.GRASS))
         )
       {
         var11.cancel();
      }
   }
}
