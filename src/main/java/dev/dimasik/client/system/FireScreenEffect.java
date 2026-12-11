package dev.dimasik.client.system;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public class FireScreenEffect {
   private static final Function<Identifier, RenderType> function = Util.memoize(
      var0 -> RenderType.create(
         FireScreenEffect.FIRE_SCREEN_EFFECT,
         RenderSetup.builder(FireScreenEffect.pipeline).withTexture(FireScreenEffect.SAMPLER0, var0).createRenderSetup()
      )
   );
   public static BlendFunction blendFunction = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE);
   public static RenderPipeline pipeline = RenderPipelines.register(
      PipelineBuilder.create(RenderPipelines.GUI_TEXTURED_SNIPPET)
         .withLocation(FireScreenEffect.PIPELINE_ADDITIVE_PARTICLE)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withBlend(blendFunction)
         .build2()
   );
   private static final String FIRE_SCREEN_EFFECT = "fire_screen_effect";
   private static final String SAMPLER0 = "Sampler0";
   private static final String PIPELINE_ADDITIVE_PARTICLE = "pipeline/additive_particle_effect";

   public static RenderType getRenderType(Identifier var0) {
      return function.apply(var0);
   }
}
