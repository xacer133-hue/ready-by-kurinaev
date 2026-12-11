package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import dev.dimasik.mixin.RenderPipelinesMixin;
import dev.dimasik.mixin.RenderTypeMixin;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class XrayRenderTypes {
   public static final RenderPipeline pipeline = RenderPipelinesMixin.register(
      PipelineBuilder.create(RenderPipelinesMixin.getPositionColorSnippet())
         .withLocation(Identifier.fromNamespaceAndPath(XrayRenderTypes.DIMASIK, XrayRenderTypes.PIPELINE_XRAY_LINES))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.DEBUG_LINES)
         .build2()
   );
   public static final RenderType renderType = RenderTypeMixin.create(XrayRenderTypes.DIMASIK_XRAY_LINES, RenderSetup.builder(pipeline).createRenderSetup());
   public static final RenderPipeline pipeline2 = RenderPipelinesMixin.register(
      PipelineBuilder.create(RenderPipelinesMixin.getPositionColorSnippet())
         .withLocation(Identifier.fromNamespaceAndPath(XrayRenderTypes.DIMASIK2, XrayRenderTypes.PIPELINE_XRAY_QUADS))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.QUADS)
         .build2()
   );
   public static final RenderType renderType2 = RenderTypeMixin.create(XrayRenderTypes.DIMASIK_XRAY_QUADS, RenderSetup.builder(pipeline2).createRenderSetup());
   private static final String DIMASIK = "dimasik";
   private static final String PIPELINE_XRAY_LINES = "pipeline/xray_lines";
   private static final String DIMASIK_XRAY_LINES = "dimasik_xray_lines";
   private static final String DIMASIK2 = "dimasik";
   private static final String PIPELINE_XRAY_QUADS = "pipeline/xray_quads";
   private static final String DIMASIK_XRAY_QUADS = "dimasik_xray_quads";

   private XrayRenderTypes() {
   }
}
