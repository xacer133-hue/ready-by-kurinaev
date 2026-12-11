package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class GlowDistortionRenderer implements MinecraftAccess {
   public static final GlowDistortionRenderer renderer = new GlowDistortionRenderer();
   private static final RenderPipeline pipeline = createPipeline(GlowDistortionRenderer.DIMASIK_GLOW_DISTORTION, PrimitiveTopology.QUADS);
   private static final RenderPipeline pipeline2 = createPipeline(GlowDistortionRenderer.DIMASIK_GLOW_DISTORTION2, PrimitiveTopology.TRIANGLES);
   private static final RenderPipeline pipeline3 = PipelineBuilder.create()
      .withLocation(GlowDistortionRenderer.DIMASIK_GLOW_DISTORTION3)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(GlowDistortionRenderer.HANDS_FULLSCREEN))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(GlowDistortionRenderer.TARGET_ESP_RHOMB2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(GlowDistortionRenderer.GLOWDISTORTION2, UniformType.UNIFORM_BUFFER)
      .withSampler(GlowDistortionRenderer.SCENESAMPLER2)
      .withSampler(GlowDistortionRenderer.GLOWSAMPLER2)
      .build2();
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String TARGET_ESP_RHOMB = "target_esp_rhomb_distortion_mask";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String GLOWSAMPLER = "GlowSampler";
   private static final String GLOWDISTORTION = "GlowDistortion";
   private static final String GLOW_DISTORTION_SCENE = "glow-distortion-scene";
   private static final String GLOW_DISTORTION_MASK = "glow-distortion-mask";
   private static final String GLOWDISTORTIONCOMPOSITE = "glowDistortionComposite";
   private static final String GLOWDISTORTIONMASK = "glowDistortionMask";
   private static final String DIMASIK_GLOW_DISTORTION = "dimasik/glow_distortion_mask";
   private static final String DIMASIK_GLOW_DISTORTION2 = "dimasik/glow_distortion_mask_triangles";
   private static final String DIMASIK_GLOW_DISTORTION3 = "dimasik/glow_distortion";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String TARGET_ESP_RHOMB2 = "target_esp_rhomb_distortion";
   private static final String GLOWDISTORTION2 = "GlowDistortion";
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String GLOWSAMPLER2 = "GlowSampler";

   private static RenderPipeline createPipeline(String var0, PrimitiveTopology var1) {
      return PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(var0)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_RHOMB))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, var1)
         .build2();
   }

   public void drawMesh(BufferBuilder var1, float var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         try {
            if (!(var2 <= 0.0F)) {
               DrawState var4 = var3.drawState();
               int var5 = var4.indexCount();
               AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
               GpuBuffer var7 = var6.getBuffer(var5);
               IndexType var8 = var6.type();
               GpuBufferSlice var9 = GpuBufferSlices.uploadBuffer(var3.vertexBuffer(), var4.format().getVertexSize());
               this.render(var9, var7, var8, var5, var2, var4.primitiveTopology());
               return;
            }
         } finally {
            var3.close();
         }
      }
   }

   public void render(RenderTarget var1, float var2) {
      if (!(var2 <= 0.0F)) {
         RenderTarget var3 = mc.gameRenderer.mainRenderTarget();
         if (var3 != null && var3.getColorTextureView() != null && var1 != null && var1.getColorTextureView() != null) {
            this.resizeTargets(var3.width, var3.height, false);
            this.renderDistortion(var1, var3, var2, RenderSystem.getDevice().createCommandEncoder());
         }
      }
   }

   private GlowDistortionRenderer() {
   }

   private void render(GpuBufferSlice var1, GpuBuffer var2, IndexType var3, int var4, float var5, PrimitiveTopology var6) {
      RenderTarget var7 = mc.gameRenderer.mainRenderTarget();
      if (var7 != null && var7.getColorTextureView() != null && var4 > 0 && !(var5 <= 0.0F)) {
         this.resizeTargets(var7.width, var7.height, true);
         CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var9 = var8.createRenderPass(() -> GLOWDISTORTIONMASK, this.textureTarget.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

         try {
            RenderSystem.bindDefaultUniforms(var9);
            var9.setPipeline(var6 == PrimitiveTopology.TRIANGLES ? pipeline2 : pipeline);
            var9.setVertexBuffer(0, var1);
            var9.setIndexBuffer(var2, var3);
            var9.drawIndexed(var4, 1, 0, 0, 0);
         } catch (Throwable var13) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var9 != null) {
            var9.close();
         }

         this.renderDistortion(this.textureTarget, var7, var5, var8);
      }
   }

   public void renderBuffer(GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, float var5, PrimitiveTopology var6) {
      this.render(var1.slice(), var2, var3, var4, var5, var6);
   }

   private void renderDistortion(RenderTarget var1, RenderTarget var2, float var3, CommandEncoder var4) {
      var4.copyTextureToTexture(var2.getColorTexture(), this.textureTarget2.getColorTexture(), 0, 0, 0, 0, 0, var2.width, var2.height);
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         ByteBuffer var6 = Std140Builder.onStack(var5, 16).putFloat(var3).align(16).get();
         GpuBufferSlice var7 = GpuBufferSlices.uploadUniformBuffer(var6);
         RenderPass var8 = var4.createRenderPass(() -> GLOWDISTORTIONCOMPOSITE, var2.getColorTextureView(), Optional.empty());

         try {
            var8.setPipeline(pipeline3);
            var8.bindTexture(SCENESAMPLER, this.textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var8.bindTexture(GLOWSAMPLER, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var8.setUniform(GLOWDISTORTION, var7);
            var8.draw(3, 1, 0, 0);
         } catch (Throwable var13) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var8 != null) {
            var8.close();
         }
      } catch (Throwable var14) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var11) {
               var14.addSuppressed(var11);
            }
         }

         throw var14;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public void drawQuads(GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, float var5) {
      this.renderBuffer(var1, var2, var3, var4, var5, PrimitiveTopology.QUADS);
   }

   private void resizeTargets(int var1, int var2, boolean var3) {
      if (this.textureTarget2 == null) {
         this.textureTarget2 = new TextureTarget(GLOW_DISTORTION_SCENE, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget2.width != var1 || this.textureTarget2.height != var2) {
         this.textureTarget2.resize(var1, var2);
      }

      if (var3) {
         if (this.textureTarget == null) {
            this.textureTarget = new TextureTarget(GLOW_DISTORTION_MASK, var1, var2, false, GpuFormat.RGBA8_UNORM);
         } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
            this.textureTarget.resize(var1, var2);
         }
      }
   }
}
