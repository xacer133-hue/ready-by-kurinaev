package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.mixin.RenderPipelinesMixin;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LightningEspRenderer {
   public static final String AUTO = "Auto";
   public static final String ALWAYS = "Always";
   public static final String NEVER = "Never";
   private static final Minecraft mc = Minecraft.getInstance();
   private static final Logger logger = LoggerFactory.getLogger(LightningEspRenderer.DIMASIK_TARGET_LIGHTNING);
   private static final List<Runnable> runnableList = new ArrayList<>();
   private static final BlendFunction blendFunction = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO);
   private static final BlendFunction blendFunction2 = new BlendFunction(
      BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA
   );
   private static final RenderPipeline pipeline = createPipeline(LightningEspRenderer.TARGET_LIGHTNING2, CompareOp.ALWAYS_PASS);
   private static final RenderPipeline pipeline2 = createPipeline(LightningEspRenderer.TARGET_LIGHTNING_DEPTH, CompareOp.GREATER_THAN_OR_EQUAL);
   private static final RenderPipeline pipeline3 = RenderPipelinesMixin.register(
      PipelineBuilder.create()
         .withVertexShader(IdentifierFactory.getCoreIdentifier(LightningEspRenderer.ESP_ESP_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(LightningEspRenderer.TARGET_LIGHTNING_BLUR))
         .withSampler(LightningEspRenderer.SAMPLER03)
         .withUniform(LightningEspRenderer.LIGHTNINGBLUR2, UniformType.UNIFORM_BUFFER)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.TRIANGLE_STRIP)
         .withLocation(Identifier.fromNamespaceAndPath(LightningEspRenderer.DIMASIK2, LightningEspRenderer.PIPELINE_TARGET_LIGHTNING))
         .build2()
   );
   private static final RenderPipeline pipeline4 = RenderPipelinesMixin.register(
      PipelineBuilder.create()
         .withVertexShader(IdentifierFactory.getCoreIdentifier(LightningEspRenderer.ESP_ESP_FULLSCREEN2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(LightningEspRenderer.TARGET_LIGHTNING_COMPOSITE))
         .withSampler(LightningEspRenderer.SAMPLER04)
         .withUniform(LightningEspRenderer.LIGHTNINGCOMPOSITE2, UniformType.UNIFORM_BUFFER)
         .withBlend(blendFunction2)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.TRIANGLE_STRIP)
         .withLocation(Identifier.fromNamespaceAndPath(LightningEspRenderer.DIMASIK3, LightningEspRenderer.PIPELINE_TARGET_LIGHTNING2))
         .build2()
   );
   private static final DynamicUniformStorage<LightningEspRenderer.LightningEspUniform> dynamicUniformStorage = new DynamicUniformStorage(
      LightningEspRenderer.TARGET_LIGHTNING_LINE2, 96, 256
   );
   private static final DynamicUniformStorage<LightningEspRenderer.LightningUniform> dynamicUniformStorage2 = new DynamicUniformStorage(
      LightningEspRenderer.TARGET_LIGHTNING_BLUR2, 16, 256
   );
   private static final DynamicUniformStorage<LightningEspRenderer.LightningUniform> dynamicUniformStorage3 = new DynamicUniformStorage(
      LightningEspRenderer.TARGET_LIGHTNING_COMPOSITE2, 16, 256
   );
   private static GpuBuffer buffer;
   private static long time;
   private static GpuBuffer buffer2;
   private static GpuSampler gpuSampler;
   private static TextureTarget textureTarget;
   private static TextureTarget textureTarget2;
   private static TextureTarget textureTarget3;
   private static long time2;
   private static float value2;
   private static boolean enabled;
   private static final String TARGET_LIGHTNING_LINE = "target/lightning_line";
   private static final String TARGET_LIGHTNING = "target/lightning";
   private static final String LIGHTNINGLINE = "LightningLine";
   private static final String DIMASIK = "dimasik";
   private static final float TEXT_1 = 12.0F;
   private static final float TEXT_2 = 0.007843138F;
   private static final String LIGHTNING_TARGETESP_DISABLED = "Lightning TargetESP disabled after a render failure";
   private static final float TEXT_3 = 0.016666668F;
   private static final float value3 = 1.0E9F;
   private static final float TEXT_4 = 0.05F;
   private static final float TEXT_5 = 0.75F;
   private static final float TEXT_6 = 0.16F;
   private static final double TEXT_7 = 0.35;
   private static final int TEXT_8 = -16777216;
   private static final int TEXT_9 = 16718349;
   private static final float TEXT_10 = 0.5F;
   private static final float TEXT_11 = 0.085F;
   private static final float TEXT_12 = 10.0F;
   private static final float TEXT_13 = 22.0F;
   private static final float TEXT_14 = 0.4F;
   private static final float TEXT_15 = 9.0F;
   private static final float TEXT_16 = 6.0F;
   private static final float TEXT_17 = 1.3F;
   private static final float value4 = (float) (Math.PI * 2);
   private static final float TEXT_18 = 0.08F;
   private static final float TEXT_19 = 0.42F;
   private static final float TEXT_20 = 0.3F;
   private static final float TEXT_21 = 0.55F;
   private static final float TEXT_22 = 0.45F;
   private static final float TEXT_23 = 0.01F;
   private static final float TEXT_24 = 0.16F;
   private static final float TEXT_25 = 1.7F;
   private static final float TEXT_26 = 2.1F;
   private static final float value5 = (float) Math.PI;
   private static final float TEXT_27 = 0.6F;
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = -1.0F;
   private static final float TEXT_30 = 0.85F;
   private static final float TEXT_31 = 0.05F;
   private static final float TEXT_32 = 0.67F;
   private static final float TEXT_33 = 0.12F;
   private static final float TEXT_34 = 0.9F;
   private static final float TEXT_35 = 10.0F;
   private static final float TEXT_36 = 0.5F;
   private static final float value6 = 1.0E-4F;
   private static final float TEXT_37 = 0.9F;
   private static final float TEXT_38 = 0.9F;
   private static final float value7 = 1.0E-5F;
   private static final float TEXT_39 = 0.3F;
   private static final float TEXT_40 = 0.5F;
   private static final float TEXT_41 = 0.5F;
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 0.45F;
   private static final float TEXT_45 = 0.4F;
   private static final float TEXT_46 = 0.4F;
   private static final float TEXT_47 = 0.4F;
   private static final float value8 = 1.0E-5F;
   private static final float TEXT_48 = 0.75F;
   private static final float TEXT_49 = 0.55F;
   private static final float TEXT_50 = 0.7F;
   private static final float value9 = 1.0E-5F;
   private static final float TEXT_51 = 3.0F;
   private static final int TEXT_52 = 374761393;
   private static final int TEXT_53 = 668265263;
   private static final int TEXT_54 = 1274126177;
   private static final int TEXT_55 = 1274126177;
   private static final int TEXT_56 = 65535;
   private static final float TEXT_57 = 32768.0F;
   private static final String LIGHTNINGLINE2 = "LightningLine";
   private static final String DIMASIK_TARGETESP_LIGHTNING = "Dimasik TargetESP lightning blur horizontal";
   private static final float TEXT_58 = 0.5F;
   private static final String DIMASIK_TARGETESP_LIGHTNING2 = "Dimasik TargetESP lightning blur vertical";
   private static final String LIGHTNINGCOMPOSITE = "LightningComposite";
   private static final String SAMPLER0 = "Sampler0";
   private static final String LIGHTNINGBLUR = "LightningBlur";
   private static final String SAMPLER02 = "Sampler0";
   private static final String ALWAYS2 = "Always";
   private static final String NEVER2 = "Never";
   private static final double amount = 1.0E-8;
   private static final double TEXT_59 = 0.5;
   private static final float TEXT_60 = 36.0F;
   private static final int TEXT_61 = 16777215;
   private static final String DIMASIK_TARGETESP_LIGHTNING3 = "Dimasik TargetESP lightning capture";
   private static final String DIMASIK_TARGETESP_LIGHTNING4 = "Dimasik TargetESP lightning blur A";
   private static final String DIMASIK_TARGETESP_LIGHTNING5 = "Dimasik TargetESP lightning blur B";
   private static final long TEXT_62 = 8192L;
   private static final float TEXT_63 = -1.0F;
   private static final float TEXT_64 = -1.0F;
   private static final float TEXT_65 = -1.0F;
   private static final float TEXT_66 = -1.0F;
   private static final long TEXT_67 = 4L;
   private static final long TEXT_68 = 4L;
   private static final String DIMASIK_TARGETESP_LIGHTNING6 = "Dimasik TargetESP lightning fullscreen quad";
   private static final String DIMASIK_TARGETESP_LIGHTNING7 = "Dimasik TargetESP lightning vertices";
   private static final String DIMASIK_TARGETESP_LIGHTNING8 = "Dimasik TargetESP lightning bloom composite";
   private static final String DIMASIK_TARGETESP_LIGHTNING9 = "Dimasik TargetESP lightning";
   private static final String DIMASIK_TARGET_LIGHTNING = "dimasik-target-lightning";
   private static final String TARGET_LIGHTNING2 = "target_lightning";
   private static final String TARGET_LIGHTNING_DEPTH = "target_lightning_depth";
   private static final String ESP_ESP_FULLSCREEN = "esp/esp_fullscreen";
   private static final String TARGET_LIGHTNING_BLUR = "target/lightning_blur";
   private static final String SAMPLER03 = "Sampler0";
   private static final String LIGHTNINGBLUR2 = "LightningBlur";
   private static final String DIMASIK2 = "dimasik";
   private static final String PIPELINE_TARGET_LIGHTNING = "pipeline/target_lightning_blur";
   private static final String ESP_ESP_FULLSCREEN2 = "esp/esp_fullscreen";
   private static final String TARGET_LIGHTNING_COMPOSITE = "target/lightning_composite";
   private static final String SAMPLER04 = "Sampler0";
   private static final String LIGHTNINGCOMPOSITE2 = "LightningComposite";
   private static final String DIMASIK3 = "dimasik";
   private static final String PIPELINE_TARGET_LIGHTNING2 = "pipeline/target_lightning_composite";
   private static final String TARGET_LIGHTNING_LINE2 = "Target lightning line UBO";
   private static final String TARGET_LIGHTNING_BLUR2 = "Target lightning blur UBO";
   private static final String TARGET_LIGHTNING_COMPOSITE2 = "Target lightning composite UBO";

   private static void renderPass(RenderTarget var0, float var1, float var2, boolean var3, float var4) {
      if (textureTarget != null && textureTarget2 != null && textureTarget3 != null && buffer2 != null) {
         CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
         renderPass(var5, textureTarget.getColorTextureView(), textureTarget3, var1, DIMASIK_TARGETESP_LIGHTNING);
         renderPass(var5, textureTarget3.getColorTextureView(), textureTarget2, -var1 * TEXT_58, DIMASIK_TARGETESP_LIGHTNING2);
         if (var3) {
            GlowDistortionRenderer.renderer.render(textureTarget2, var4);
         }

         GpuBufferSlice var6 = dynamicUniformStorage3.writeUniform(new LightningEspRenderer.LightningUniform(var2));
         RenderPass var7 = var5.createRenderPass(() -> DIMASIK_TARGETESP_LIGHTNING8, var0.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty());

         try {
            var7.setPipeline(pipeline4);
            var7.setUniform(LIGHTNINGCOMPOSITE, var6);
            var7.bindTexture(SAMPLER0, textureTarget2.getColorTextureView(), getSampler());
            var7.setVertexBuffer(0, buffer2.slice());
            var7.draw(4, 1, 0, 0);
         } catch (Throwable var11) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   private static void cleanup() {
      queueDestroy(textureTarget);
      queueDestroy(textureTarget2);
      queueDestroy(textureTarget3);
      textureTarget = null;
      textureTarget2 = null;
      textureTarget3 = null;
      queueClose(buffer);
      buffer = null;
      time = 0L;
      queueClose(buffer2);
      buffer2 = null;
      gpuSampler = null;
   }

   private static void renderLightning(Camera var0, float var1, LivingEntity var2, float var3, int var4, boolean var5, String var6, boolean var7, float var8) {
      RenderTarget var9 = mc.gameRenderer.mainRenderTarget();
      if (var9 != null && var9.width > 0 && var9.height > 0) {
         resizeTargets(var9.width, var9.height);
         initBuffer(RenderSystem.getDevice());
         long var10 = System.nanoTime();
         float var12 = time2 == 0L ? TEXT_3 : Math.min((float)(var10 - time2) / value3, TEXT_4);
         time2 = var10;
         value2 += var12;
         Vec3 var13 = var0.position();
         float var14 = (float)(Mth.lerp(var1, var2.xOld, var2.getX()) - var13.x);
         float var15 = (float)(Mth.lerp(var1, var2.yOld, var2.getY()) - var13.y);
         float var16 = (float)(Mth.lerp(var1, var2.zOld, var2.getZ()) - var13.z);
         float var17 = var2.getBbHeight();
         float var18 = var2.getBbWidth() * TEXT_5 + TEXT_6;
         int var19 = var4;
         if (var5 && var2.hurtTime > 0) {
            float var20 = Math.max(0.0F, var2.hurtTime - var1);
            float var21 = Math.max(1.0F, var2.hurtDuration);
            float var22 = Mth.clamp(var20 / var21, 0.0F, 1.0F);
            float var23 = (float)Math.pow(var22, TEXT_7);
            var19 = lerpColor(var4, var4 & TEXT_8 | TEXT_9, var23);
         }

         boolean var30 = shouldRenderLine(var6, var13, var2);
         RenderPipeline var31 = var30 ? pipeline2 : pipeline;
         Matrix4f var32 = getModelView();
         if (var32 != null) {
            float var33 = var15 + var17 * TEXT_10;
            double var24 = Math.sqrt(var14 * var14 + var33 * var33 + var16 * var16);
            float var26 = computeLineWidth(TEXT_11, var24, var32, var9.height);
            MeshData var27 = buildLightningMesh(var14, var15, var16, var17, var18, var19, var3, TEXT_12, 1.0F);
            if (var27 != null) {
               renderMesh(var27, var31, var32, var9.width, var9.height, textureTarget.getColorTextureView(), var9.useDepth ? var9.getDepthTextureView() : null, true);
               renderPass(var9, var26, var3, var7, var8);
            }

            MeshData var28 = buildLightningMesh(var14, var15, var16, var17, var18, var19, var3, TEXT_13, TEXT_14);
            renderMesh(var28, var31, var32, var9.width, var9.height, var9.getColorTextureView(), var9.useDepth ? var9.getDepthTextureView() : null, false);
            MeshData var29 = buildLightningMesh(var14, var15, var16, var17, var18, var19, var3, TEXT_15, 1.0F);
            renderMesh(var29, var31, var32, var9.width, var9.height, var9.getColorTextureView(), var9.useDepth ? var9.getDepthTextureView() : null, false);
         }
      }
   }

   private static int applyAlpha(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * Mth.clamp(var1, 0.0F, 1.0F));
      return var2 << 24 | var0 & TEXT_61;
   }

   private static void drawLine(BufferBuilder var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      float var10 = var4 - var1;
      float var11 = var5 - var2;
      float var12 = var6 - var3;
      float var13 = (float)Math.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
      if (!(var13 < value9)) {
         float var14 = 1.0F / var13;
         float var15 = var10 * var14;
         float var16 = var11 * var14;
         float var17 = var12 * var14;
         var0.addVertex(var1, var2, var3).setColor(var7).setNormal(var15, var16, var17).setLineWidth(var9);
         var0.addVertex(var4, var5, var6).setColor(var8).setNormal(var15, var16, var17).setLineWidth(var9);
      }
   }

   private static void ensureBuffer(int var0) {
      if (buffer == null || buffer.isClosed() || time < var0) {
         queueClose(buffer);
         long var1 = TEXT_62;

         while (var1 < var0) {
            var1 <<= 1;
         }

         buffer = RenderSystem.getDevice().createBuffer(() -> DIMASIK_TARGETESP_LIGHTNING7, 40, var1);
         time = var1;
      }
   }

   private static void queueDestroy(TextureTarget var0) {
      if (var0 != null) {
         runnableList.add(var0::destroyBuffers);
      }
   }

   private LightningEspRenderer() {
   }

   public static void reset() {
      cleanup();
      runPendingTasks();
      time2 = 0L;
      value2 = 0.0F;
      enabled = false;
   }

   private static Matrix4f getModelView() {
      Matrix4f var0 = WorldToScreen.getMatrix2();
      Matrix4f var1 = WorldToScreen.getMatrix();
      return var0 != null && var1 != null ? var0.mul(var1) : null;
   }

   private static void initBuffer(GpuDevice var0) {
      if (buffer2 == null || buffer2.isClosed()) {
         buffer2 = null;
         float[] var1 = new float[]{TEXT_63, TEXT_64, 0.0F, 1.0F, TEXT_65, 0.0F, TEXT_66, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F};
         ByteBuffer var2 = ByteBuffer.allocateDirect(var1.length * 4).order(ByteOrder.nativeOrder());

         for (float var6 : var1) {
            var2.putFloat(var6);
         }

         var2.flip();
         buffer2 = var0.createBuffer(() -> DIMASIK_TARGETESP_LIGHTNING6, 40, var1.length * TEXT_67);
         var0.createCommandEncoder().writeToBuffer(buffer2.slice(0L, var1.length * TEXT_68), var2);
      }
   }

   public static void renderLightning2(Camera var0, float var1, LivingEntity var2, float var3, int var4, boolean var5, String var6, boolean var7, float var8) {
      if (!enabled && var0 != null && var2 != null && !(var3 <= TEXT_2) && mc.level != null && mc.player != null) {
         try {
            renderLightning(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         } catch (Throwable var10) {
            enabled = true;
            logger.error(LIGHTNING_TARGETESP_DISABLED, var10);
            cleanup();
         }
      }
   }

   private static int lerpColor(int var0, int var1, float var2) {
      float var3 = Mth.clamp(var2, 0.0F, 1.0F);
      int var4 = Mth.lerpInt(var3, var0 >>> 24 & 0xFF, var1 >>> 24 & 0xFF);
      int var5 = Mth.lerpInt(var3, var0 >>> 16 & 0xFF, var1 >>> 16 & 0xFF);
      int var6 = Mth.lerpInt(var3, var0 >>> 8 & 0xFF, var1 >>> 8 & 0xFF);
      int var7 = Mth.lerpInt(var3, var0 & 0xFF, var1 & 0xFF);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   private static void renderBoltSegment(
      BufferBuilder var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13,
      int var14,
      float var15
   ) {
      float var16 = var4 - var1;
      float var17 = var5 - var2;
      float var18 = var6 - var3;
      float var19 = (float)Math.sqrt(var16 * var16 + var17 * var17 + var18 * var18);
      if (var7 > 0 && !(var19 < value6)) {
         float var20 = var16 / var19;
         float var21 = var17 / var19;
         float var22 = var18 / var19;
         float var23 = Math.abs(var21) < TEXT_37 ? 0.0F : 1.0F;
         float var24 = Math.abs(var21) < TEXT_38 ? 1.0F : 0.0F;
         float var25 = -var22 * var24;
         float var26 = var22 * var23;
         float var27 = var20 * var24 - var21 * var23;
         float var28 = (float)Math.sqrt(var25 * var25 + var26 * var26 + var27 * var27);
         if (var28 < value7) {
            var28 = 1.0F;
         }

         var25 /= var28;
         var26 /= var28;
         var27 /= var28;
         float var29 = var21 * var27 - var22 * var26;
         float var30 = var22 * var25 - var20 * var27;
         float var31 = var20 * var26 - var21 * var25;
         float var32 = sampleNoise(var12, 0, 0, var14, var15);
         float var33 = sampleNoise(var12, 1, 0, var14, var15);
         float var34 = var19 * TEXT_39;
         float var35 = (var1 + var4) * TEXT_40 + (var25 * var32 + var29 * var33) * var34;
         float var36 = (var2 + var5) * TEXT_41 + (var26 * var32 + var30 * var33) * var34;
         float var37 = (var3 + var6) * TEXT_42 + (var27 * var32 + var31 * var33) * var34;
         float var38 = (var9 + var10) * TEXT_43;
         renderBoltSegment(var0, var1, var2, var3, var35, var36, var37, var7 - 1, var8, var9, var38, var11, var12 * 2 + 7, var13, var14, var15);
         renderBoltSegment(var0, var35, var36, var37, var4, var5, var6, var7 - 1, var8, var38, var10, var11, var12 * 2 + 9, var13, var14, var15);
         if (var13 < 2 && var7 >= 2 && sampleNoise(var12, 2, 0, var14, var15) > TEXT_44) {
            float var39 = sampleNoise(var12, 3, 0, var14, var15);
            float var40 = sampleNoise(var12, 4, 0, var14, var15);
            float var41 = var20 * TEXT_45 + var25 * var39 + var29 * var40;
            float var42 = var21 * TEXT_46 + var26 * var39 + var30 * var40;
            float var43 = var22 * TEXT_47 + var27 * var39 + var31 * var40;
            float var44 = (float)Math.sqrt(var41 * var41 + var42 * var42 + var43 * var43);
            if (var44 < value8) {
               var44 = 1.0F;
            }

            float var45 = var19 * TEXT_48 / var44;
            renderBoltSegment(
               var0,
               var35,
               var36,
               var37,
               var35 + var41 * var45,
               var36 + var42 * var45,
               var37 + var43 * var45,
               Math.min(var7 - 1, 3),
               var8 * TEXT_49,
               var38 * TEXT_50,
               0.0F,
               var11,
               var12 * 3 + 13,
               var13 + 1,
               var14,
               var15
            );
         }
      } else {
         drawLine(var0, var1, var2, var3, var4, var5, var6, applyAlpha(var11, var9), applyAlpha(var11, var10), var8);
      }
   }

   private static MeshData buildLightningMesh(float var0, float var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8) {
      BufferBuilder var9 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH);
      byte var10 = 3;
      byte var11 = 3;
      float var12 = value2 * TEXT_16;
      int var13 = (int)var12;
      float var14 = var12 - var13;
      float var15 = TEXT_17;
      float var16 = value4;

      for (int var17 = 0; var17 < var10; var17++) {
         float var18 = value2 * var15 + (float)var17 / var10;
         int var19 = (int)Math.floor(var18);
         float var20 = var18 - var19;
         float var21 = Mth.clamp(var20 / TEXT_18, 0.0F, 1.0F);
         float var22 = 1.0F - Mth.clamp((var20 - TEXT_19) / TEXT_20, 0.0F, 1.0F);
         float var23 = Mth.clamp(TEXT_21 + TEXT_22 * sampleNoise(var17, 900, 0, var13, var14), 0.0F, 1.0F);
         float var24 = var21 * var22 * var23;
         if (!(var24 <= TEXT_23)) {
            float var25 = var6 * var24 * var8;
            float var26 = var3 * TEXT_24 * (float)Math.sin(value2 * TEXT_25 + var17 * TEXT_26);
            float var27 = noise(var17, 11, var19) * value5;
            float var28 = TEXT_27 + TEXT_28 * Math.abs(noise(var17, 12, var19));
            float var29 = noise(var17, 13, var19) >= 0.0F ? 1.0F : TEXT_29;
            float var30 = var1 + var3 * (TEXT_30 + TEXT_31 * noise(var17, 14, var19));
            float var31 = var3 * TEXT_32;
            float var32 = var4 * (1.0F + TEXT_33 * noise(var17, 15, var19));
            float var33 = 0.0F;
            float var34 = 0.0F;
            float var35 = 0.0F;

            for (int var36 = 0; var36 <= var11; var36++) {
               float var37 = (float)var36 / var11;
               float var38 = var27 + value2 * TEXT_34 + var29 * var28 * var16 * var37;
               float var39 = var0 + (float)Math.cos(var38) * var32;
               float var40 = var2 + (float)Math.sin(var38) * var32;
               float var41 = var30 - var31 * var37 + var26;
               if (var7 == TEXT_35 && var36 > 0 && var36 < var11) {
                  TargetLightingRenderer.draw(var39, var41, var40, TEXT_36, applyAlpha(var5, var25));
               }

               if (var36 > 0) {
                  int var42 = (var17 * 131 + var36) * 17 + var19 * 101 | 1;
                  renderBoltSegment(var9, var33, var34, var35, var39, var41, var40, 4, var7, var25, var25, var5, var42, 0, var13, var14);
               }

               var33 = var39;
               var34 = var41;
               var35 = var40;
            }
         }
      }

      return var9.build();
   }

   private static GpuSampler getSampler() {
      if (gpuSampler == null) {
         gpuSampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
      }

      return gpuSampler;
   }

   public static void render(Camera var0, float var1, LivingEntity var2, float var3, int var4, boolean var5, String var6) {
      renderLightning2(var0, var1, var2, var3, var4, var5, var6, false, TEXT_1);
   }

   private static float noise(int var0, int var1, int var2) {
      int var3 = var0 * TEXT_52 + var1 * TEXT_53 + var2 * TEXT_54;
      var3 = (var3 ^ var3 >>> 13) * TEXT_55;
      var3 ^= var3 >>> 16;
      return (var3 & TEXT_56) / TEXT_57 - 1.0F;
   }

   public static void endFrame() {
      dynamicUniformStorage.endFrame();
      dynamicUniformStorage2.endFrame();
      dynamicUniformStorage3.endFrame();
      runPendingTasks();
   }

   private static void renderPass(CommandEncoder var0, GpuTextureView var1, TextureTarget var2, float var3, String var4) {
      GpuBufferSlice var5 = dynamicUniformStorage2.writeUniform(new LightningEspRenderer.LightningUniform(var3));
      RenderPass var6 = var0.createRenderPass(() -> var4, var2.getColorTextureView(), Optional.of(new Vector4f(0.0F)), null, OptionalDouble.empty());

      try {
         var6.setPipeline(pipeline3);
         var6.setUniform(LIGHTNINGBLUR, var5);
         var6.bindTexture(SAMPLER02, var1, getSampler());
         var6.setVertexBuffer(0, buffer2.slice());
         var6.draw(4, 1, 0, 0);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private static void runPendingTasks() {
      for (int var0 = 0; var0 < runnableList.size(); var0++) {
         try {
            runnableList.get(var0).run();
         } catch (Throwable var2) {
         }
      }

      runnableList.clear();
   }

   private static void renderMesh(MeshData var0, RenderPipeline var1, Matrix4f var2, int var3, int var4, GpuTextureView var5, GpuTextureView var6, boolean var7) {
      if (var0 != null && var5 != null) {
         MeshData var8 = var0;

         label72: {
            try {
               ByteBuffer var9 = var0.vertexBuffer();
               int var10 = var9.remaining();
               if (var10 <= 0) {
                  break label72;
               }

               ensureBuffer(var10);
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               var11.writeToBuffer(buffer.slice(0L, var10), var9);
               GpuBufferSlice var12 = dynamicUniformStorage.writeUniform(new LightningEspRenderer.LightningEspUniform(var2, var3, var4));
               RenderPass var13 = var11.createRenderPass(
                  () -> DIMASIK_TARGETESP_LIGHTNING9, var5, var7 ? Optional.of(new Vector4f(0.0F)) : Optional.empty(), var6, OptionalDouble.empty()
               );

               try {
                  var13.setPipeline(var1);
                  var13.setUniform(LIGHTNINGLINE2, var12);
                  var13.setVertexBuffer(0, buffer.slice());
                  DrawState var14 = var0.drawState();
                  AutoStorageIndexBuffer var15 = RenderSystem.getSequentialBuffer(var14.primitiveTopology());
                  var13.setIndexBuffer(var15.getBuffer(var14.indexCount()), var15.type());
                  var13.drawIndexed(var14.indexCount(), 1, 0, 0, 0);
               } catch (Throwable var18) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var17) {
                        var18.addSuppressed(var17);
                     }
                  }

                  throw var18;
               }

               if (var13 != null) {
                  var13.close();
               }
            } catch (Throwable var19) {
               if (var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var16) {
                     var19.addSuppressed(var16);
                  }
               }

               throw var19;
            }

            if (var8 != null) {
               var8.close();
            }

            return;
         }

         if (var8 != null) {
            var8.close();
         }
      }
   }

   private static void resizeTargets(int var0, int var1) {
      int var2 = Math.max(1, var0 / 2);
      int var3 = Math.max(1, var1 / 2);
      if (textureTarget == null || textureTarget.width != var0 || textureTarget.height != var1) {
         queueDestroy(textureTarget);
         textureTarget = new TextureTarget(DIMASIK_TARGETESP_LIGHTNING3, var0, var1, false, GpuFormat.RGBA8_UNORM);
      }

      if (textureTarget2 == null || textureTarget2.width != var2 || textureTarget2.height != var3) {
         queueDestroy(textureTarget2);
         textureTarget2 = new TextureTarget(DIMASIK_TARGETESP_LIGHTNING4, var2, var3, false, GpuFormat.RGBA8_UNORM);
      }

      if (textureTarget3 == null || textureTarget3.width != var2 || textureTarget3.height != var3) {
         queueDestroy(textureTarget3);
         textureTarget3 = new TextureTarget(DIMASIK_TARGETESP_LIGHTNING5, var2, var3, false, GpuFormat.RGBA8_UNORM);
      }
   }

   private static float computeLineWidth(float var0, double var1, Matrix4f var3, int var4) {
      float var5 = (float)Math.sqrt(var3.m01() * var3.m01() + var3.m11() * var3.m11() + var3.m21() * var3.m21());
      float var6 = var5 * var4 / (2.0F * (float)Math.max(var1, TEXT_59));
      return Mth.clamp(var0 * var6, 1.0F, TEXT_60);
   }

   private static float sampleNoise(int var0, int var1, int var2, int var3, float var4) {
      float var5 = noise(var0, var1, var3 * 4 + var2);
      float var6 = noise(var0, var1, (var3 + 1) * 4 + var2);
      float var7 = var4 * var4 * (TEXT_51 - 2.0F * var4);
      return var5 + (var6 - var5) * var7;
   }

   private static void queueClose(GpuBuffer var0) {
      if (var0 != null) {
         runnableList.add(() -> {
            if (!var0.isClosed()) {
               var0.close();
            }
         });
      }
   }

   private static boolean shouldRenderLine(String var0, Vec3 var1, LivingEntity var2) {
      if (ALWAYS2.equalsIgnoreCase(var0)) {
         return true;
      }

      if (!NEVER2.equalsIgnoreCase(var0) && mc.level != null) {
         AABB var3 = var2.getBoundingBox();
         Vec3 var4 = new Vec3(Mth.clamp(var1.x, var3.minX, var3.maxX), Mth.clamp(var1.y, var3.minY, var3.maxY), Mth.clamp(var1.z, var3.minZ, var3.maxZ));
         if (var4.distanceToSqr(var1) < amount) {
            return false;
         }

         BlockHitResult var5 = mc.level.clip(new ClipContext(var1, var4, Block.OUTLINE, Fluid.NONE, mc.player));
         return var5.getType() != Type.MISS;
      } else {
         return false;
      }
   }

   private static RenderPipeline createPipeline(String var0, CompareOp var1) {
      return RenderPipelinesMixin.register(
         PipelineBuilder.create()
            .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_LIGHTNING_LINE))
            .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_LIGHTNING))
            .withUniform(LIGHTNINGLINE, UniformType.UNIFORM_BUFFER)
            .withBlend(blendFunction)
            .setCompareOp(var1)
            .setEnabled(false)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH, PrimitiveTopology.LINES)
            .withLocation(Identifier.fromNamespaceAndPath(DIMASIK, var0 + ""))
            .build2()
      );
   }

   private record LightningUniform(float value) implements DynamicUniform {
      public void write(ByteBuffer var1) {
         var1.putFloat(this.value).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      }
   }

   private record LightningEspUniform(Matrix4f mvp, float screenWidth, float screenHeight) implements DynamicUniform {
      public void write(ByteBuffer var1) {
         this.mvp.get(var1);
         var1.position(var1.position() + 64);
         var1.putFloat(1.0F).putFloat(1.0F).putFloat(1.0F).putFloat(1.0F);
         var1.putFloat(this.screenWidth).putFloat(this.screenHeight).putFloat(0.0F).putFloat(0.0F);
      }
   }
}
