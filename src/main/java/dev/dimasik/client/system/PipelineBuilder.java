package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.platform.PolygonMode;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;

public final class PipelineBuilder {
   public static final VertexFormat vertexFormat = VertexFormat.builder(0).build();
   public static final Snippet snippet = RenderPipeline.builder(new Snippet[0]).withBindGroupLayout(BindGroupLayouts.MATRICES_PROJECTION).buildSnippet();
   private final Builder builder;
   private final com.mojang.blaze3d.pipeline.BindGroupLayout.Builder builder2 = BindGroupLayout.builder();
   private final Set<String> textSet = new HashSet<>();
   private boolean enabled;
   private CompareOp compareOp = CompareOp.GREATER_THAN_OR_EQUAL;
   private boolean enabled2 = true;
   private boolean enabled3;
   private float value;
   private float value2;
   private Optional<BlendFunction> optional = Optional.empty();
   private int count = 15;
   private boolean enabled4;
   private GpuFormat gpuFormat = GpuFormat.RGBA8_UNORM;

   public PipelineBuilder withVertexFormat(GpuFormat var1) {
      this.gpuFormat = var1;
      this.enabled4 = true;
      return this;
   }

   public PipelineBuilder withPolygonMode(PolygonMode var1) {
      this.builder.withPolygonMode(var1);
      return this;
   }

   private PipelineBuilder(Snippet... var1) {
      this.builder = RenderPipeline.builder(var1);

      for (Snippet var5 : var1) {
         var5.bindGroupLayouts().ifPresent(var1x -> var1x.forEach(var1xx -> {
            this.textSet.addAll(var1xx.getSamplers());
            var1xx.getUniforms().forEach(var1xxx -> this.textSet.add(var1xxx.name()));
         }));
         var5.depthStencilState().ifPresent(var1x -> {
            this.compareOp = var1x.depthTest();
            this.enabled2 = var1x.writeDepth();
            this.value = var1x.depthBiasScaleFactor();
            this.value2 = var1x.depthBiasConstant();
         });
         if (var5.colorTargetStates() != null && var5.activeColorTargetStateCount() > 0 && var5.colorTargetStates()[0] != null) {
            this.gpuFormat = var5.colorTargetStates()[0].format();
            this.optional = var5.colorTargetStates()[0].blendFunction();
            this.count = var5.colorTargetStates()[0].writeMask();
         }
      }
   }

   public static PipelineBuilder create(Snippet... var0) {
      return new PipelineBuilder(var0);
   }

   public PipelineBuilder setCompareOp(CompareOp var1) {
      this.compareOp = var1;
      this.enabled3 = true;
      return this;
   }

   public PipelineBuilder withWriteFlags(boolean var1, boolean var2) {
      this.count = (var1 ? 7 : 0) | (var2 ? 8 : 0);
      this.enabled4 = true;
      return this;
   }

   public PipelineBuilder withBlend(float var1, float var2) {
      this.value = var1;
      this.value2 = var2;
      this.enabled3 = true;
      return this;
   }

   public RenderPipeline build2() {
      this.build();
      return this.builder.build();
   }

   public PipelineBuilder withShaderDefine(String var1, float var2) {
      this.builder.withShaderDefine(var1, var2);
      return this;
   }

   private void build() {
      if (this.enabled) {
         this.builder.withBindGroupLayout(this.builder2.build());
         this.enabled = false;
      }

      if (this.enabled3) {
         this.builder
            .withDepthStencilState(
               this.compareOp == CompareOp.ALWAYS_PASS ? Optional.empty() : Optional.of(new DepthStencilState(this.compareOp, this.enabled2, this.value, this.value2))
            );
      }

      if (this.enabled4) {
         this.builder.withColorTargetState(new ColorTargetState(this.optional, this.gpuFormat, this.count));
      }
   }

   public PipelineBuilder withCull(boolean var1) {
      this.builder.withCull(var1);
      return this;
   }

   public PipelineBuilder withLocation(String var1) {
      this.builder.withLocation(var1);
      return this;
   }

   public PipelineBuilder reset() {
      this.optional = Optional.empty();
      this.enabled4 = true;
      return this;
   }

   public Snippet buildSnippet() {
      this.build();
      return this.builder.buildSnippet();
   }

   public PipelineBuilder withUniform(String var1, UniformType var2) {
      if (this.textSet.add(var1)) {
         this.builder2.withUniform(var1, var2);
         this.enabled = true;
      }

      return this;
   }

   public PipelineBuilder withFragmentShader(String var1) {
      this.builder.withFragmentShader(var1);
      return this;
   }

   public PipelineBuilder withBlend(BlendFunction var1) {
      this.optional = Optional.of(var1);
      this.enabled4 = true;
      return this;
   }

   public PipelineBuilder withDefine(String var1, int var2) {
      this.builder.withShaderDefine(var1, var2);
      return this;
   }

   public PipelineBuilder withVertexShader(Identifier var1) {
      this.builder.withVertexShader(var1);
      return this;
   }

   public PipelineBuilder addShaderDefine(String var1) {
      this.builder.withShaderDefine(var1);
      return this;
   }

   public PipelineBuilder setEnabled(boolean var1) {
      this.enabled2 = var1;
      this.enabled3 = true;
      return this;
   }

   public PipelineBuilder setVertexShader(String var1) {
      this.builder.withVertexShader(var1);
      return this;
   }

   public PipelineBuilder withVertexFormat(VertexFormat var1, PrimitiveTopology var2) {
      if (var1.getVertexSize() != 0) {
         this.builder.withVertexBinding(0, var1);
      }

      this.builder.withPrimitiveTopology(var2);
      return this;
   }

   public PipelineBuilder withFragmentShader(Identifier var1) {
      this.builder.withFragmentShader(var1);
      return this;
   }

   public PipelineBuilder withSampler(String var1) {
      if (this.textSet.add(var1)) {
         this.builder2.withSampler(var1);
         this.enabled = true;
      }

      return this;
   }

   public PipelineBuilder withLocation(Identifier var1) {
      this.builder.withLocation(var1);
      return this;
   }
}
