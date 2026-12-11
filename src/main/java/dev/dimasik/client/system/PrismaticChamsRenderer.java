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
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import dev.dimasik.client.module.render.Chams;
import dev.dimasik.mixin.RenderPipelinesMixin;
import dev.dimasik.mixin.RenderTypeMixin;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class PrismaticChamsRenderer {
   private static final int TEXT_1 = 112;
   private static final long time = System.nanoTime();
   private static final Identifier identifier = IdentifierFactory.getCoreIdentifier(PrismaticChamsRenderer.PRISMATIC_CHAMS);
   private static final RenderPipeline pipeline = RenderPipelinesMixin.register(
      PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(Identifier.fromNamespaceAndPath(PrismaticChamsRenderer.DIMASIK, PrismaticChamsRenderer.PIPELINE_PRISMATIC_CHAMS))
         .withVertexShader(identifier)
         .withFragmentShader(identifier)
         .withSampler(PrismaticChamsRenderer.SAMPLER02)
         .withUniform(PrismaticChamsRenderer.PRISMATICCHAMS4, UniformType.UNIFORM_BUFFER)
         .withVertexFormat(DefaultVertexFormat.ENTITY, PrimitiveTopology.QUADS)
         .withCull(false)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withWriteFlags(true, true)
         .setEnabled(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2()
   );
   private static final RenderPipeline pipeline2 = RenderPipelinesMixin.register(
      PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(Identifier.fromNamespaceAndPath(PrismaticChamsRenderer.DIMASIK2, PrismaticChamsRenderer.PIPELINE_PRISMATIC_CHAMS2))
         .withVertexShader(identifier)
         .withFragmentShader(identifier)
         .withSampler(PrismaticChamsRenderer.SAMPLER03)
         .withUniform(PrismaticChamsRenderer.PRISMATICCHAMS5, UniformType.UNIFORM_BUFFER)
         .withVertexFormat(DefaultVertexFormat.ENTITY, PrimitiveTopology.QUADS)
         .withCull(false)
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .withWriteFlags(true, true)
         .setEnabled(true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2()
   );
   private static final RenderType renderType = RenderTypeMixin.create(
      PrismaticChamsRenderer.DIMASIK_PRISMATIC_CHAMS2, RenderSetup.builder(pipeline).useLightmap().useOverlay().sortOnUpload().createRenderSetup()
   );
   private static final int TEXT_2 = 5;
   private static final List<PrismaticChamsRenderer.ChamsDrawCall> chamsDrawCallList = new ArrayList<>();
   private static GpuTexture texture;
   private static GpuTextureView textureView;
   private static GpuFormat gpuFormat;
   private static int count;
   private static int count2;
   private static boolean enabled;
   private static final float TEXT_3 = 0.001F;
   private static final float TEXT_4 = 0.001F;
   private static final float TEXT_5 = 1.5F;
   private static final float TEXT_6 = 0.5F;
   private static final String PRISMATICCHAMS = "PrismaticChams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String PRISMATICCHAMS2 = "PrismaticChams";
   private static final String DIMASIK_PRISMATIC_CHAMS = "dimasik-prismatic-chams-screen";
   private static final float value = 1.0E9F;
   private static final float value2 = 1.0E-5F;
   private static final float value3 = -1.0E-5F;
   private static final float value4 = 1.0E-5F;
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 0.5F;
   private static final float TEXT_10 = 0.5F;
   private static final int count3 = Integer.MIN_VALUE;
   private static final float TEXT_11 = 17.0F;
   private static final float TEXT_12 = 31.0F;
   private static final int TEXT_13 = 65535;
   private static final float TEXT_14 = 65535.0F;
   private static final String PRISMATICCHAMS3 = "prismaticChams";
   private static final String PRISMATIC_CHAMS = "prismatic_chams";
   private static final String DIMASIK = "dimasik";
   private static final String PIPELINE_PRISMATIC_CHAMS = "pipeline/prismatic_chams_visible";
   private static final String SAMPLER02 = "Sampler0";
   private static final String PRISMATICCHAMS4 = "PrismaticChams";
   private static final String DIMASIK2 = "dimasik";
   private static final String PIPELINE_PRISMATIC_CHAMS2 = "pipeline/prismatic_chams_depth";
   private static final String SAMPLER03 = "Sampler0";
   private static final String PRISMATICCHAMS5 = "PrismaticChams";
   private static final String DIMASIK_PRISMATIC_CHAMS2 = "dimasik/prismatic_chams_visible";

   public static void reset() {
      enabled = false;
      chamsDrawCallList.clear();
   }

   public static void formatRenderType() {
      renderType.format();
   }

   private static void renderModel(Model var0, LivingEntityRenderState var1, Pose var2, int var3, int var4, int var5, float var6, float var7) {
      Chams var8 = Chams.getActive();
      if (var8 != null && var0 != null && var1 != null && var2 != null) {
         var0.setupAnim(var1);
         PoseStack var9 = new PoseStack();
         var9.mulPose(getMatrix(var2));
         BufferBuilder var10 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.ENTITY);
         var0.renderToBuffer(var9, var10, var3, var4, ARGB.opaque(var5));
         MeshData var11 = var10.build();
         if (var11 != null) {
            try {
               DrawState var12 = var11.drawState();
               int var13 = var12.indexCount();
               if (var13 <= 0) {
                  return;
               }

               AutoStorageIndexBuffer var14 = RenderSystem.getSequentialBuffer(var12.primitiveTopology());
               GpuBuffer var15 = var14.getBuffer(var13);
               IndexType var16 = var14.type();
               GpuBufferSlice var17 = GpuBufferSlices.uploadBuffer(var11.vertexBuffer(), var12.format().getVertexSize());
               RenderTarget var18 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               if (var18 == null || var18.getColorTextureView() == null) {
                  return;
               }

               if (enabled && textureView != null && !textureView.isClosed()) {
                  boolean var19 = var6 > TEXT_5;
                  GpuBufferSlice var20 = render(var8, var1, var2, var19 ? 1.0F : var6, var7);
                  GpuBufferSlice var21 = var19 ? render(var8, var1, var2, 0.0F, var7) : null;
                  CommandEncoder var22 = RenderSystem.getDevice().createCommandEncoder();
                  RenderPipeline var23 = var6 > TEXT_6 ? pipeline2 : pipeline;
                  RenderPass var24 = var22.createRenderPass(
                     () -> PRISMATICCHAMS3, var18.getColorTextureView(), Optional.empty(), var18.getDepthTextureView(), OptionalDouble.empty()
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var24);
                     var24.setPipeline(var23);
                     var24.setUniform(PRISMATICCHAMS, var20);
                     var24.bindTexture(SAMPLER0, textureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var24.setVertexBuffer(0, var17);
                     var24.setIndexBuffer(var15, var16);
                     var24.drawIndexed(var13, 1, 0, 0, 0);
                     if (var19) {
                        var24.setPipeline(pipeline);
                        var24.setUniform(PRISMATICCHAMS2, var21);
                        var24.drawIndexed(var13, 1, 0, 0, 0);
                     }
                  } catch (Throwable var32) {
                     if (var24 != null) {
                        try {
                           var24.close();
                        } catch (Throwable var31) {
                           var32.addSuppressed(var31);
                        }
                     }

                     throw var32;
                  }

                  if (var24 != null) {
                     var24.close();
                  }

                  return;
               }
            } finally {
               var11.close();
            }
         }
      }
   }

   private static Vec3 getCameraPosition() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null && var0.gameRenderer != null && var0.gameRenderer.mainCamera() != null ? var0.gameRenderer.mainCamera().position() : Vec3.ZERO;
   }

   private static void ensureTexture(GpuTexture var0, int var1, int var2) {
      GpuFormat var3 = var0.getFormat();
      if (texture == null || textureView == null || texture.isClosed() || textureView.isClosed() || count != var1 || count2 != var2 || gpuFormat != var3) {
         close();
         texture = RenderSystem.getDevice().createTexture(DIMASIK_PRISMATIC_CHAMS, 5, var3, var1, var2, 1, 1);
         textureView = RenderSystem.getDevice().createTextureView(texture);
         gpuFormat = var3;
         count = var1;
         count2 = var2;
      }
   }

   private static Matrix4f getMatrix(Pose var0) {
      Matrix4f var1 = new Matrix4f();
      Matrix4f var2 = WorldToScreen.getMatrix();
      if (var2 != null) {
         var1.set(var2);
      }

      return var1.mul(var0.pose());
   }

   public static void addDrawCall(Model var0, LivingEntityRenderState var1, Pose var2, int var3, int var4, int var5, float var6) {
      if (var0 != null && var1 != null && var2 != null) {
         chamsDrawCallList.add(new PrismaticChamsRenderer.ChamsDrawCall(var0, var1, var2.copy(), var3, var4, var5, var6));
      }
   }

   private PrismaticChamsRenderer() {
   }

   private static void close() {
      GpuTextureView var0 = textureView;
      GpuTexture var1 = texture;
      textureView = null;
      texture = null;
      gpuFormat = null;
      count = 0;
      count2 = 0;
      if (var0 != null && !var0.isClosed()) {
         var0.close();
      }

      if (var1 != null && !var1.isClosed()) {
         var1.close();
      }
   }

   public static void flush() {
      if (!chamsDrawCallList.isEmpty() && !enabled) {
         render7();
      }
   }

   private static Vector4f transformPoint(Pose var0, Vector4f var1) {
      Matrix4f var2 = WorldToScreen.getMatrix2();
      if (var2 == null) {
         var2 = new Matrix4f();
      }

      Vector4f var3 = new Vector4f(0.0F, 1.0F, 0.0F, 1.0F);
      getMatrix(var0).transform(var3);
      var2.transform(var3);
      float var4 = Math.abs(var3.w) < value2 ? (var3.w < 0.0F ? value3 : value4) : var3.w;
      float var5 = (var3.x / var4 * TEXT_7 + TEXT_8) * var1.x;
      float var6 = (var3.y / var4 * TEXT_9 + TEXT_10) * var1.y;
      return new Vector4f(var5, var6, 0.0F, 0.0F);
   }

   public static RenderType getRenderType() {
      return renderType;
   }

   public static void render() {
      if (!chamsDrawCallList.isEmpty()) {
         try {
            Chams var0 = Chams.getActive();
            if (var0 == null || var0.getOpacity() <= TEXT_3) {
               return;
            }

            render7();
            if (!enabled || textureView == null || textureView.isClosed()) {
               return;
            }

            for (PrismaticChamsRenderer.ChamsDrawCall var2 : chamsDrawCallList) {
               float var3 = var0.getAnimationProgress(var2.state);
               if (!(var3 <= TEXT_4)) {
                  renderModel(var2.model, var2.state, var2.entry, var2.light, var2.overlay, var2.color, var2.depthPass, var3);
               }
            }
         } finally {
            chamsDrawCallList.clear();
         }
      }
   }

   private static Vector4f getViewport() {
      int var0 = enabled && count > 0 ? count : 0;
      int var1 = enabled && count2 > 0 ? count2 : 0;
      if (var0 <= 0 || var1 <= 0) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2 != null && var2.getWindow() != null) {
            var0 = var2.getWindow().getWidth();
            var1 = var2.getWindow().getHeight();
         }
      }

      var0 = Math.max(1, var0);
      var1 = Math.max(1, var1);
      return new Vector4f(var0, var1, 1.0F / var0, 1.0F / var1);
   }

   private static void render7() {
      if (!enabled) {
         Minecraft var0 = Minecraft.getInstance();
         if (var0 != null) {
            RenderTarget var1 = var0.gameRenderer.mainRenderTarget();
            if (var1 != null) {
               GpuTexture var2 = var1.getColorTexture();
               if (var2 != null && !var2.isClosed()) {
                  int var3 = Math.max(1, var2.getWidth(0));
                  int var4 = Math.max(1, var2.getHeight(0));
                  ensureTexture(var2, var3, var4);
                  if (texture != null && textureView != null && !texture.isClosed() && !textureView.isClosed()) {
                     RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var2, texture, 0, 0, 0, 0, 0, var3, var4);
                     count = var3;
                     count2 = var4;
                     enabled = true;
                  }
               }
            }
         }
      }
   }

   private static float computeHue(LivingEntityRenderState var0) {
      int var1 = Chams.getEntityId(var0);
      int var2 = var1 == count3 ? Float.floatToIntBits((float)var0.x * TEXT_11 + (float)var0.z * TEXT_12) : var1;
      var2 ^= var2 << 13;
      var2 ^= var2 >>> 17;
      var2 ^= var2 << 5;
      return (var2 & TEXT_13) / TEXT_14;
   }

   private static GpuBufferSlice render(Chams var0, LivingEntityRenderState var1, Pose var2, float var3, float var4) {
      float[] var5 = var0.getColors();
      float[] var6 = var0.getColor();
      Vec3 var7 = getCameraPosition();
      float var8 = (float)(System.nanoTime() - time) / value;
      float var9 = computeHue(var1);
      float var10 = var0.isSceneDepth() ? 0.0F : (var0.isHybrid() ? 1.0F : 2.0F);
      Vector4f var11 = getViewport();
      Vector4f var12 = transformPoint(var2, var11);
      MemoryStack var13 = MemoryStack.stackPush();

      GpuBufferSlice var15;
      try {
         ByteBuffer var14 = Std140Builder.onStack(var13, 112)
            .putVec4(var5[0], var5[1], var5[2], var5[3])
            .putVec4(var6[0], var6[1], var6[2], var6[3])
            .putVec4((float)var7.x, (float)var7.y, (float)var7.z, var8)
            .putVec4(var0.getIntensity(), var0.getOpacity(), var0.getRefraction(), var0.getRenderMode())
            .putVec4(var4, var3, var9, var10)
            .putVec4(var11.x, var11.y, var11.z, var11.w)
            .putVec4(var12.x, var12.y, var12.z, var12.w)
            .get();
         var15 = GpuBufferSlices.uploadUniformBuffer(var14);
      } catch (Throwable var17) {
         if (var13 != null) {
            try {
               var13.close();
            } catch (Throwable var16) {
               var17.addSuppressed(var16);
            }
         }

         throw var17;
      }

      if (var13 != null) {
         var13.close();
      }

      return var15;
   }

   private record ChamsDrawCall(Model model, LivingEntityRenderState state, Pose entry, int light, int overlay, int color, float depthPass) {
   }
}
