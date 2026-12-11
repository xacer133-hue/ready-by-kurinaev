package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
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
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class EspGlowBlurPipeline implements AutoCloseable, MinecraftAccess {
   private static final int TEXT_1 = 32;
   private static final int TEXT_2 = 80;
   private static final RenderPipeline pipeline = PipelineBuilder.create()
      .withLocation(EspGlowBlurPipeline.DIMASIK_ENTITY_ESP)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EspGlowBlurPipeline.HANDS_FULLSCREEN))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EspGlowBlurPipeline.ENTITY_ESP_MASK))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withSampler(EspGlowBlurPipeline.INSAMPLER3)
      .build2();
   private static final RenderPipeline pipeline2 = PipelineBuilder.create()
      .withLocation(EspGlowBlurPipeline.DIMASIK_ENTITY_ESP2)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EspGlowBlurPipeline.HANDS_FULLSCREEN2))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EspGlowBlurPipeline.ENTITY_ESP_GAUSSIAN))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EspGlowBlurPipeline.ESPBLUR2, UniformType.UNIFORM_BUFFER)
      .withSampler(EspGlowBlurPipeline.INSAMPLER4)
      .build2();
   private static final RenderPipeline pipeline3 = PipelineBuilder.create()
      .withLocation(EspGlowBlurPipeline.DIMASIK_ENTITY_ESP3)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EspGlowBlurPipeline.HANDS_FULLSCREEN3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EspGlowBlurPipeline.ENTITY_ESP_OUTER))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EspGlowBlurPipeline.ESPOUTERGLOW2, UniformType.UNIFORM_BUFFER)
      .withSampler(EspGlowBlurPipeline.BLOOMSAMPLER2)
      .withSampler(EspGlowBlurPipeline.MASKSAMPLER2)
      .build2();
   private static TextureTarget textureTarget;
   private static TextureTarget textureTarget2;
   private static GpuBuffer buffer;
   private static GpuBuffer buffer2;
   private static GpuBuffer buffer3;
   private static final float TEXT_3 = 12.0F;
   private static final String INSAMPLER = "InSampler";
   private static final String BLOOMSAMPLER = "BloomSampler";
   private static final String MASKSAMPLER = "MaskSampler";
   private static final String ESPOUTERGLOW = "EspOuterGlow";
   private static final String INSAMPLER2 = "InSampler";
   private static final String ESPBLUR = "EspBlur";
   private static final String TEXT_4 = "entityEspOtherBlurHorizontalUniforms";
   private static final String ENTITYESPOTHERBLURVERTICALUNIFORMS = "entityEspOtherBlurVerticalUniforms";
   private static final String ENTITYESPOTHERGLOWUNIFORMS = "entityEspOtherGlowUniforms";
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 0.5F;
   private static final String ENTITY_ESP_OTHER = "entity-esp-other-blur-horizontal";
   private static final String ENTITY_ESP_OTHER2 = "entity-esp-other-blur-vertical";
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 255.0F;
   private static final float TEXT_10 = 255.0F;
   private static final float TEXT_11 = 255.0F;
   private static final String ENTITYESPOTHERBLUR = "entityEspOtherBlur";
   private static final String ENTITYESPOTHERGLOW = "entityEspOtherGlow";
   private static final String ENTITYESPOTHERMASK = "entityEspOtherMask";
   private static final String DIMASIK_ENTITY_ESP = "dimasik/entity_esp_other_mask";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String ENTITY_ESP_MASK = "entity_esp_mask";
   private static final String INSAMPLER3 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP2 = "dimasik/entity_esp_other_blur";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String ENTITY_ESP_GAUSSIAN = "entity_esp_gaussian_blur";
   private static final String ESPBLUR2 = "EspBlur";
   private static final String INSAMPLER4 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP3 = "dimasik/entity_esp_other_glow";
   private static final String HANDS_FULLSCREEN3 = "hands_fullscreen";
   private static final String ENTITY_ESP_OUTER = "entity_esp_outer_glow";
   private static final String ESPOUTERGLOW2 = "EspOuterGlow";
   private static final String BLOOMSAMPLER2 = "BloomSampler";
   private static final String MASKSAMPLER2 = "MaskSampler";

   private static void renderBlur(CommandEncoder var0, RenderTarget var1, int var2, float var3, float var4, boolean var5, float var6, int var7, float var8) {
      buffer3 = ensureBuffer(buffer3, 80, ENTITYESPOTHERGLOWUNIFORMS);
      float var9 = extractRed(var2);
      float var10 = greenFromArgb(var2);
      float var11 = getAlpha(var2);
      MemoryStack var12 = MemoryStack.stackPush();

      try {
         ByteBuffer var13 = Std140Builder.onStack(var12, 80)
            .putVec4(var3, var5 ? 1.0F : 0.0F, var4, var6)
            .putVec4(var9, var10, var11, 1.0F)
            .putVec4(var9 * TEXT_5, var10 * TEXT_6, var11 * TEXT_7, var8)
            .putVec4(extractRed(var7), greenFromArgb(var7), getAlpha(var7), alphaFromArgb(var7))
            .putVec4(var1.width, var1.height, var8, 0.0F)
            .get();
         var0.writeToBuffer(buffer3.slice(), var13);
      } catch (Throwable var16) {
         if (var12 != null) {
            try {
               var12.close();
            } catch (Throwable var15) {
               var16.addSuppressed(var15);
            }
         }

         throw var16;
      }

      if (var12 != null) {
         var12.close();
      }
   }

   private static GpuBuffer ensureBuffer(GpuBuffer var0, int var1, String var2) {
      return var0 != null && !var0.isClosed() ? var0 : RenderSystem.getDevice().createBuffer(() -> var2, 136, var1);
   }

   private static float getAlpha(int var0) {
      return (var0 & 0xFF) / TEXT_10;
   }

   private static boolean isValidTarget(RenderTarget var0) {
      return var0 != null && var0.getColorTextureView() != null;
   }

   private static void resizeTargets(int var0, int var1) {
      if (textureTarget == null || textureTarget2 == null) {
         textureTarget = new TextureTarget(ENTITY_ESP_OTHER, var0, var1, false, GpuFormat.RGBA8_UNORM);
         textureTarget2 = new TextureTarget(ENTITY_ESP_OTHER2, var0, var1, false, GpuFormat.RGBA8_UNORM);
      } else if (textureTarget.width != var0 || textureTarget.height != var1) {
         textureTarget.resize(var0, var1);
         textureTarget2.resize(var0, var1);
      }
   }

   public static void blur(RenderTarget var0, RenderTarget var1, int var2, float var3, float var4, float var5, boolean var6, float var7, int var8, float var9) {
      if (isValidTarget(var0) && isValidTarget(var1)) {
         int var10 = Math.max(1, var0.width / 2);
         int var11 = Math.max(1, var0.height / 2);
         float var12 = Math.clamp(var3, 1.0F, TEXT_3);
         resizeTargets(var10, var11);
         CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
         runBlur(var13, var10, var11, var12);
         renderBlur(var13, var0, var2, var4, var5, var6, var7, var8, var9);
         RenderPass var14 = var13.createRenderPass(() -> ENTITYESPOTHERMASK, textureTarget.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

         try {
            var14.setPipeline(pipeline);
            var14.bindTexture(INSAMPLER, var0.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.draw(3, 1, 0, 0);
         } catch (Throwable var20) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var18) {
                  var20.addSuppressed(var18);
               }
            }

            throw var20;
         }

         if (var14 != null) {
            var14.close();
         }

         renderBlur(var13, textureTarget, textureTarget2, buffer);
         renderBlur(var13, textureTarget2, textureTarget, buffer2);
         var14 = var13.createRenderPass(() -> ENTITYESPOTHERGLOW, var1.getColorTextureView(), Optional.empty());

         try {
            var14.setPipeline(pipeline3);
            var14.bindTexture(BLOOMSAMPLER, textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.bindTexture(MASKSAMPLER, var0.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var14.setUniform(ESPOUTERGLOW, buffer3);
            var14.draw(3, 1, 0, 0);
         } catch (Throwable var19) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var17) {
                  var19.addSuppressed(var17);
               }
            }

            throw var19;
         }

         if (var14 != null) {
            var14.close();
         }
      }
   }

   private static void renderBlur(CommandEncoder var0, RenderTarget var1, RenderTarget var2, GpuBuffer var3) {
      RenderPass var4 = var0.createRenderPass(() -> ENTITYESPOTHERBLUR, var2.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

      try {
         var4.setPipeline(pipeline2);
         var4.bindTexture(INSAMPLER2, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var4.setUniform(ESPBLUR, var3);
         var4.draw(3, 1, 0, 0);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   private static float greenFromArgb(int var0) {
      return (var0 >>> 8 & 0xFF) / TEXT_9;
   }

   private static float alphaFromArgb(int var0) {
      return (var0 >>> 24 & 0xFF) / TEXT_11;
   }

   @Override
   public void close() {
      if (textureTarget != null) {
         textureTarget.destroyBuffers();
         textureTarget = null;
      }

      if (textureTarget2 != null) {
         textureTarget2.destroyBuffers();
         textureTarget2 = null;
      }

      if (buffer != null) {
         buffer.close();
         buffer = null;
      }

      if (buffer2 != null) {
         buffer2.close();
         buffer2 = null;
      }

      if (buffer3 != null) {
         buffer3.close();
         buffer3 = null;
      }
   }

   public static void blur(RenderTarget var0, RenderTarget var1, int var2, float var3, float var4, float var5) {
      blur(var0, var1, var2, var3, var4, var5, false, 0.0F, 0, 0.0F);
   }

   private static void runBlur(CommandEncoder var0, int var1, int var2, float var3) {
      buffer = ensureBuffer(buffer, 32, TEXT_4);
      buffer2 = ensureBuffer(buffer2, 32, ENTITYESPOTHERBLURVERTICALUNIFORMS);
      MemoryStack var4 = MemoryStack.stackPush();

      try {
         ByteBuffer var5 = Std140Builder.onStack(var4, 32).putVec2(1.0F / var1, 1.0F / var2).putVec2(1.0F, 0.0F).putFloat(var3).align(16).get();
         var0.writeToBuffer(buffer.slice(), var5);
         ByteBuffer var6 = Std140Builder.onStack(var4, 32).putVec2(1.0F / var1, 1.0F / var2).putVec2(0.0F, 1.0F).putFloat(var3).align(16).get();
         var0.writeToBuffer(buffer2.slice(), var6);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   private static float extractRed(int var0) {
      return (var0 >>> 16 & 0xFF) / TEXT_8;
   }
}
