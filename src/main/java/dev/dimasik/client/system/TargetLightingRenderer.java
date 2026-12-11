package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Optional;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class TargetLightingRenderer implements MinecraftAccess {
   private static final int TEXT_1 = 4;
   private static final int TEXT_2 = 4448;
   private static final RenderPipeline pipeline = PipelineBuilder.create()
      .withLocation(TargetLightingRenderer.DIMASIK_TARGET_SURFACE)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(TargetLightingRenderer.HANDS_FULLSCREEN))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(TargetLightingRenderer.TARGET_SURFACE_LIGHT))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO, BlendFactor.ONE))
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(TargetLightingRenderer.TARGETLIGHTING2, UniformType.UNIFORM_BUFFER)
      .withSampler(TargetLightingRenderer.DEPTHSAMPLER2)
      .withSampler(TargetLightingRenderer.SCENESAMPLER2)
      .build2();
   private static final Vector3f[] vectors = new Vector3f[4];
   private static final Vector3f[] vectors2 = new Vector3f[4];
   private static final float[] values = new float[4];
   private static final float[] values2 = new float[4];
   private static final float[] values3 = new float[4];
   private static final Matrix4f matrix = new Matrix4f();
   private static final Matrix4f matrix2 = new Matrix4f();
   private static final Matrix4f matrix3 = new Matrix4f();
   private static final BlockColorSampler blockColorSampler = new BlockColorSampler();
   private static final Vector3f vector = new Vector3f();
   private static final Vector4f color = new Vector4f();
   private static GpuTexture texture;
   private static GpuTextureView textureView;
   private static GpuTexture texture2;
   private static GpuTextureView textureView2;
   private static boolean enabled;
   private static boolean enabled2;
   private static int count;
   private static final String DIMASIK_TARGET_LIGHTING = "dimasik-target-lighting-depth";
   private static final String DIMASIK_TARGET_LIGHTING2 = "dimasik-target-lighting-color";
   private static final float TEXT_3 = 0.02F;
   private static final float TEXT_4 = 255.0F;
   private static final float TEXT_5 = 0.025F;
   private static final float TEXT_6 = 6400.0F;
   private static final float TEXT_7 = 1.2F;
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 255.0F;
   private static final float TEXT_10 = 255.0F;
   private static final float TEXT_11 = 1.6F;
   private static final float TEXT_12 = 1.6F;
   private static final float TEXT_13 = 1.8F;
   private static final float TEXT_14 = 3.8F;
   private static final float TEXT_15 = 0.64F;
   private static final float TEXT_16 = 0.01F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 4.5F;
   private static final String TARGETLIGHTING = "TargetLighting";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String TARGET_SURFACE_LIGHTING = "Target surface lighting";
   private static final String DIMASIK_TARGET_SURFACE = "dimasik/target_surface_light";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String TARGET_SURFACE_LIGHT = "target_surface_light";
   private static final String TARGETLIGHTING2 = "TargetLighting";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String SCENESAMPLER2 = "SceneSampler";

   public static void reset() {
      enabled = false;
      enabled2 = false;
      count = 0;
   }

   public static void destroyTargets() {
      reset();
      if (textureView != null && !textureView.isClosed()) {
         textureView.close();
      }

      if (texture != null && !texture.isClosed()) {
         texture.close();
      }

      if (textureView2 != null && !textureView2.isClosed()) {
         textureView2.close();
      }

      if (texture2 != null && !texture2.isClosed()) {
         texture2.close();
      }

      textureView = null;
      texture = null;
      textureView2 = null;
      texture2 = null;
      blockColorSampler.reset();
   }

   public static void beginFrame(boolean var0, Matrix4f var1) {
      enabled2 = var0 && enabled;
      count = 0;
      matrix.set(var1);
   }

   public static void draw(float var0, float var1, float var2, float var3, int var4) {
      renderGlow(matrix, var0, var1, var2, var3, var4);
   }

   public static void render(Matrix4f var0) {
      enabled2 = false;
      if (enabled && count != 0 && mc.level != null && var0 != null) {
         enabled = false;
         RenderTarget var1 = mc.gameRenderer.mainRenderTarget();
         if (var1 != null
            && var1.getColorTextureView() != null
            && texture != null
            && !texture.isClosed()
            && textureView != null
            && !textureView.isClosed()
            && texture2 != null
            && !texture2.isClosed()
            && textureView2 != null
            && !textureView2.isClosed()
            && texture.getWidth(0) == var1.width
            && texture.getHeight(0) == var1.height) {
            matrix2.set(var0).invert();
            matrix3.set(matrix).invert();
            if (matrix2.isFinite() && matrix3.isFinite()) {
               float var2 = 1.0F;
               float var3 = 1.0F;
               float var4 = 0.0F;
               float var5 = 0.0F;

               for (int var6 = 0; var6 < count; var6++) {
                  Vector3f var7 = vectors[var6];
                  float var8 = values3[var6];
                  if (!(var7.z - var8 >= 0.0F)) {
                     for (int var9 = 0; var9 < 8; var9++) {
                        color.set(
                              var7.x + ((var9 & 1) == 0 ? -var8 : var8),
                              var7.y + ((var9 & 2) == 0 ? -var8 : var8),
                              var7.z + ((var9 & 4) == 0 ? -var8 : var8),
                              1.0F
                           )
                           .mul(var0);
                        if (color.w <= TEXT_16) {
                           var3 = 0.0F;
                           var2 = 0.0F;
                           var5 = 1.0F;
                           var4 = 1.0F;
                           break;
                        }

                        float var10 = color.x / color.w * TEXT_17 + TEXT_18;
                        float var11 = color.y / color.w * TEXT_19 + TEXT_20;
                        var2 = Math.min(var2, var10);
                        var3 = Math.min(var3, var11);
                        var4 = Math.max(var4, var10);
                        var5 = Math.max(var5, var11);
                     }
                  }
               }

               int var22 = Math.max(0, (int)Math.floor(var2 * var1.width) - 2);
               int var23 = Math.max(0, (int)Math.floor(var3 * var1.height) - 2);
               int var24 = Math.min(var1.width, (int)Math.ceil(var4 * var1.width) + 2);
               int var25 = Math.min(var1.height, (int)Math.ceil(var5 * var1.height) + 2);
               if (var24 > var22 && var25 > var23) {
                  Vec3 var26 = mc.gameRenderer.mainCamera().position();
                  blockColorSampler.computeBounds(matrix3, vectors, values3, count, var26);
                  MemoryStack var27 = MemoryStack.stackPush();

                  try {
                     Std140Builder var12 = Std140Builder.onStack(var27, 4448)
                        .putMat4f(var0)
                        .putMat4f(matrix2)
                        .putVec4(1.0F / var1.width, 1.0F / var1.height, count, TEXT_21);

                     for (int var13 = 0; var13 < 4; var13++) {
                        Vector3f var14 = vectors[var13];
                        var12.putVec4(var14.x, var14.y, var14.z, values3[var13]);
                     }

                     for (int var28 = 0; var28 < 4; var28++) {
                        Vector3f var30 = vectors2[var28];
                        var12.putVec4(var30.x, var30.y, var30.z, values2[var28]);
                     }

                     var12.putMat4f(matrix3).putVec4(blockColorSampler.distanceX(var26), blockColorSampler.getHeightOffset(var26), blockColorSampler.getDepth(var26), 2.0F);
                     int[] var29 = blockColorSampler.getCounts();

                     for (int var31 = 0; var31 < var29.length; var31 += 4) {
                        var12.putIVec4(var29[var31], var29[var31 + 1], var29[var31 + 2], var29[var31 + 3]);
                     }

                     GpuBufferSlice var32 = GpuBufferSlices.uploadUniformBuffer(var12.get());
                     RenderPass var15 = RenderSystem.getDevice()
                        .createCommandEncoder()
                        .createRenderPass(() -> TARGET_SURFACE_LIGHTING, var1.getColorTextureView(), Optional.empty());

                     try {
                        var15.setPipeline(pipeline);
                        var15.setUniform(TARGETLIGHTING, var32);
                        var15.bindTexture(DEPTHSAMPLER, textureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        var15.bindTexture(SCENESAMPLER, textureView2, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        var15.enableScissor(var22, var23, var24 - var22, var25 - var23);
                        var15.draw(3, 1, 0, 0);
                     } catch (Throwable var20) {
                        if (var15 != null) {
                           try {
                              var15.close();
                           } catch (Throwable var19) {
                              var20.addSuppressed(var19);
                           }
                        }

                        throw var20;
                     }

                     if (var15 != null) {
                        var15.close();
                     }
                  } catch (Throwable var21) {
                     if (var27 != null) {
                        try {
                           var27.close();
                        } catch (Throwable var18) {
                           var21.addSuppressed(var18);
                        }
                     }

                     throw var21;
                  }

                  if (var27 != null) {
                     var27.close();
                  }
               }
            }
         }
      }
   }

   private TargetLightingRenderer() {
   }

   static {
      for (int var0 = 0; var0 < 4; var0++) {
         vectors[var0] = new Vector3f();
         vectors2[var0] = new Vector3f();
      }
   }

   public static void renderGlow(Matrix4f var0, float var1, float var2, float var3, float var4, int var5) {
      if (enabled2 && !(var4 <= TEXT_3)) {
         float var6 = (var5 >>> 24) / TEXT_4;
         if (!(var6 <= TEXT_5)) {
            var0.transformPosition(var1, var2, var3, vector);
            if (vector.isFinite() && !(vector.lengthSquared() > TEXT_6)) {
               float var7 = Math.min(var4, TEXT_7) * var6;
               int var8 = -1;
               float var9 = Float.POSITIVE_INFINITY;

               for (int var10 = 0; var10 < count; var10++) {
                  float var11 = vectors[var10].distanceSquared(vector);
                  if (var11 < var9) {
                     var8 = var10;
                     var9 = var11;
                  }
               }

               float var17 = (var5 >> 16 & 0xFF) / TEXT_8;
               float var18 = (var5 >> 8 & 0xFF) / TEXT_9;
               float var12 = (var5 & 0xFF) / TEXT_10;
               float var13 = Math.clamp(TEXT_11 + var4 * TEXT_12, TEXT_13, TEXT_14);
               if (var8 >= 0 && (!(var9 > TEXT_15) || count >= 4)) {
                  float var19 = values[var8] + var7;
                  float var15 = var7 / var19;
                  vectors[var8].lerp(vector, var15);
                  Vector3f var16 = vectors2[var8];
                  var16.set(var16.x + (var17 - var16.x) * var15, var16.y + (var18 - var16.y) * var15, var16.z + (var12 - var16.z) * var15);
                  values[var8] = var19;
                  values2[var8] = Math.max(values2[var8], var7);
                  values3[var8] = Math.max(values3[var8], var13);
               } else {
                  int var14 = count++;
                  vectors[var14].set(vector);
                  vectors2[var14].set(var17, var18, var12);
                  values[var14] = values2[var14] = var7;
                  values3[var14] = var13;
               }
            }
         }
      }
   }

   public static void ensureTargets() {
      if (!enabled && mc.level != null) {
         RenderTarget var0 = mc.gameRenderer.mainRenderTarget();
         if (var0 != null) {
            GpuTexture var1 = var0.getDepthTexture();
            GpuTexture var2 = var0.getColorTexture();
            if (var1 != null && !var1.isClosed() && var2 != null && !var2.isClosed()) {
               int var3 = var1.getWidth(0);
               int var4 = var1.getHeight(0);
               if (var3 > 0 && var4 > 0) {
                  if (texture == null
                     || texture.isClosed()
                     || textureView == null
                     || textureView.isClosed()
                     || texture.getWidth(0) != var3
                     || texture.getHeight(0) != var4
                     || texture.getFormat() != var1.getFormat()
                     || texture2 == null
                     || texture2.isClosed()
                     || textureView2 == null
                     || textureView2.isClosed()
                     || texture2.getFormat() != var2.getFormat()) {
                     destroyTargets();
                     texture = RenderSystem.getDevice().createTexture(DIMASIK_TARGET_LIGHTING, 5, var1.getFormat(), var3, var4, 1, 1);
                     textureView = RenderSystem.getDevice().createTextureView(texture);
                     texture2 = RenderSystem.getDevice().createTexture(DIMASIK_TARGET_LIGHTING2, 5, var2.getFormat(), var3, var4, 1, 1);
                     textureView2 = RenderSystem.getDevice().createTextureView(texture2);
                  }

                  CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
                  var5.copyTextureToTexture(var1, texture, 0, 0, 0, 0, 0, var3, var4);
                  var5.copyTextureToTexture(var2, texture2, 0, 0, 0, 0, 0, var3, var4);
                  enabled = true;
               }
            }
         }
      }
   }
}
