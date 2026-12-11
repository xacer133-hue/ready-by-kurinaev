package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.DeviceInfo;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.MotionBlurHistory;
import dev.dimasik.client.system.IdentifierFactory;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MotionBlur extends Module {
   private static final Logger logger = LoggerFactory.getLogger(MotionBlur.class);
   private static final int TEXT_110 = 336;
   private static final float TEXT_210 = 0.24F;
   private final SliderSetting smoothness;
   private final RenderPipeline pipeline;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private final Matrix4f matrix3;
   private final Matrix4f matrix4;
   private final Matrix4f matrix5;
   private final Matrix4f matrix6;
   private final MotionBlurHistory motionBlurHistory;
   private final GpuBuffer[] buffers;
   private final GpuFence[] gpuFences;
   private TextureTarget textureTarget;
   private int count;
   private int count2;
   private int count3;
   private boolean enabled3;
   private Vec3 position;
   private float value;
   private float value2;
   private CameraType cameraType;
   private static final String MOTIONBLUR = "MotionBlur";
   private static final String FIZICHESKI_OSNOVANNYY_MOTIONBLUR = "Физически основанный MotionBlur, очень сильно повышает плавность картинки.";
   private static final String SMOOTHNESS = "Плавность";
   private static final float TEXT_32 = 0.68F;
   private static final float TEXT_42 = 0.01F;
   private static final String DIMASIK_MOTION_BLUR = "dimasik/motion_blur";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String MOTION_BLUR = "motion_blur";
   private static final String MOTIONBLUR2 = "MotionBlur";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final float value3 = 1.0E-5F;
   private static final float value4 = 1.0E-8F;
   private static final float value5 = 1.0E-8F;
   private static final float TEXT_5 = 0.0062F;
   private static final float TEXT_6 = -0.0074F;
   private static final float value6 = 4.0E-5F;
   private static final String MOTIONBLUR_SHADER_PIPELINE = "MotionBlur shader pipeline is invalid";
   private static final String MOTIONBLUR_OUTPUT_UNAVAILABLE = "MotionBlur output is unavailable";
   private static final long TEXT_7 = 336L;
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String MOTIONBLUR3 = "MotionBlur";
   private static final String MOTIONBLUR_APPLY_FAILED = "MotionBlur apply failed on {} / {} ({})";
   private static final float TEXT_8 = 3.0F;
   private static final float TEXT_9 = 0.38F;
   private static final float TEXT_10 = 0.92F;
   private static final float TEXT_11 = 1.1F;
   private static final float TEXT_12 = 2.25F;
   private static final float TEXT_13 = 7.0F;
   private static final float TEXT_14 = 24.0F;
   private static final float TEXT_15 = 82.0F;
   private static final float TEXT_16 = 0.3F;
   private static final float TEXT_17 = 0.42F;
   private static final float TEXT_18 = 0.22F;
   private static final float TEXT_19 = 1.12F;
   private static final float TEXT_20 = 0.68F;
   private static final float TEXT_21 = 2.85F;
   private static final float TEXT_22 = 1.35F;
   private static final float TEXT_23 = 0.035F;
   private static final float TEXT_24 = 0.075F;
   private static final float TEXT_25 = 0.00175F;
   private static final float TEXT_26 = 0.00225F;
   private static final double TEXT_27 = 0.12;
   private static final double TEXT_28 = 0.045;
   private static final String MOTIONBLUR_OUTPUT = "MotionBlur output";
   private static final float TEXT_29 = -0.24F;
   private static final float TEXT_30 = 0.24F;
   private static final String MOTIONBLUR4 = "MotionBlur";
   private static final String MOTIONBLUR_UNIFORMS = "MotionBlur uniforms";

   private float getBlurStrength(Camera var1) {
      float var2 = wrapDegrees(var1.yRot() - this.value);
      float var3 = var1.xRot() - this.value2;
      double var4 = var1.position().distanceTo(this.position);
      float var6 = Math.abs(var2) * TEXT_25 + Math.abs(var3) * TEXT_26;
      float var7 = (float)Math.min(TEXT_27, var4 * TEXT_28);
      return var6 + var7;
   }

   @Override
   public void onEnable() {
      this.enabled3 = false;
      this.reset();
   }

   private void destroyTarget() {
      TextureTarget var1 = this.textureTarget;
      this.textureTarget = null;
      if (var1 != null) {
         RenderSystem.queueFencedTask(var1::destroyBuffers);
      }
   }

   public void captureMatrices(Matrix4fc var1, Matrix4fc var2) {
      if (!this.enabled3
         && this.isEnabled()
         && mc.level != null
         && mc.player != null
         && mc.gui.screen() == null
         && var1 != null
         && var2 != null
         && var1.isFinite()
         && var2.isFinite()) {
         this.matrix.set(var1);
         this.matrix2.set(var2);
         Camera var3 = mc.gameRenderer.mainCamera();
         RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
         if (var4 != null && var3 != null) {
            GpuTexture var5 = var4.getColorTexture();
            GpuTextureView var6 = var4.getColorTextureView();
            GpuTexture var7 = var4.getDepthTexture();
            GpuTextureView var8 = var4.getDepthTextureView();
            if (var5 != null && !var5.isClosed() && var6 != null && !var6.isClosed() && var7 != null && !var7.isClosed() && var8 != null && !var8.isClosed()) {
               int var9 = var5.getWidth(0);
               int var10 = var5.getHeight(0);
               if (var9 > 1
                  && var10 > 1
                  && var4.width == var9
                  && var4.height == var10
                  && var7.getWidth(0) == var9
                  && var7.getHeight(0) == var10
                  && var5.getFormat() == GpuFormat.RGBA8_UNORM) {
                  MotionBlur.MotionBlurSettings var11 = this.buildSettings();
                  if (var11.strength <= value3) {
                     this.reset();
                  } else {
                     if (this.count2 != var9 || this.count3 != var10) {
                        this.reset();
                        this.count2 = var9;
                        this.count3 = var10;
                     }

                     if (!(Math.abs(this.matrix.determinant()) <= value4) && !(Math.abs(this.matrix2.determinant()) <= value5)) {
                        if (this.cameraType != mc.options.getCameraType()) {
                           this.reset();
                        }

                        this.cameraType = mc.options.getCameraType();
                        Vec3 var12 = var3.position();
                        if (this.motionBlurHistory.pushFrame(System.nanoTime(), this.matrix, this.matrix2, var12.x, var12.y, var12.z, var3.yRot(), var3.xRot())) {
                           this.matrix3.set(this.motionBlurHistory.getMatrix());
                           this.matrix4.set(this.motionBlurHistory.getMatrix2());
                           this.position = new Vec3(this.motionBlurHistory.getVector().x(), this.motionBlurHistory.getVector().y(), this.motionBlurHistory.getVector().z());
                           this.value = this.motionBlurHistory.getAmount();
                           this.value2 = this.motionBlurHistory.getFrameValue();
                           float var13 = this.getBlurStrength(var3);
                           float var14 = clampStrength(wrapDegrees(var3.yRot() - this.value) * TEXT_5);
                           float var15 = clampStrength((var3.xRot() - this.value2) * TEXT_6);
                           if (!(var13 < var11.activation * value6)) {
                              this.matrix5.set(this.matrix).invert();
                              this.matrix6.set(this.matrix2).invert();
                              if (this.matrix5.isFinite() && this.matrix6.isFinite() && this.matrix3.isFinite() && this.matrix4.isFinite()) {
                                 Vec3 var16 = var12.subtract(this.position);

                                 try {
                                    MemoryStack var17 = MemoryStack.stackPush();

                                    label203: {
                                       try {
                                          int var33 = this.findFreeBuffer();
                                          if (var33 < 0) {
                                             break label203;
                                          }

                                          if (!RenderSystem.getDevice().precompilePipeline(this.pipeline).isValid()) {
                                             throw new IllegalStateException(MOTIONBLUR_SHADER_PIPELINE);
                                          }

                                          TextureTarget var19 = this.ensureTarget(var9, var10);
                                          GpuTexture var20 = var19.getColorTexture();
                                          GpuTextureView var21 = var19.getColorTextureView();
                                          if (var20 == null || var20.isClosed() || var21 == null || var21.isClosed()) {
                                             throw new IllegalStateException(MOTIONBLUR_OUTPUT_UNAVAILABLE);
                                          }

                                          CommandEncoder var22 = RenderSystem.getDevice().createCommandEncoder();
                                          ByteBuffer var23 = Std140Builder.onStack(var17, 336)
                                             .putMat4f(this.matrix5)
                                             .putMat4f(this.matrix6)
                                             .putMat4f(this.matrix3)
                                             .putMat4f(this.matrix4)
                                             .putVec4((float)var16.x, (float)var16.y, (float)var16.z, var11.strength)
                                             .putVec4(var11.temporalScale, 0.0F, 0.0F, 0.0F)
                                             .putVec4(var11.maxRadius, var11.edgeFocus, var11.chromatic, var11.depthGuard)
                                             .putVec4(var11.decay, var11.activation, var13, var11.samples)
                                             .putVec4(var14, var15, var9, var10)
                                             .get();
                                          GpuBuffer var24 = this.buffers[var33];
                                          if (var24 == null || var24.isClosed()) {
                                             var24 = RenderSystem.getDevice().createBuffer(() -> MOTIONBLUR_UNIFORMS, 136, TEXT_7);
                                             this.buffers[var33] = var24;
                                          }

                                          var22.writeToBuffer(var24.slice(), var23);
                                          RenderPass var25 = var22.createRenderPass(() -> MOTIONBLUR4, var21, Optional.empty());

                                          try {
                                             var25.setPipeline(this.pipeline);
                                             var25.bindTexture(SCENESAMPLER2, var6, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                                             var25.bindTexture(DEPTHSAMPLER2, var8, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                                             var25.setUniform(MOTIONBLUR3, var24);
                                             var25.draw(3, 1, 0, 0);
                                          } catch (Throwable var30) {
                                             if (var25 != null) {
                                                try {
                                                   var25.close();
                                                } catch (Throwable var29) {
                                                   var30.addSuppressed(var29);
                                                }
                                             }

                                             throw var30;
                                          }

                                          if (var25 != null) {
                                             var25.close();
                                          }

                                          var22.copyTextureToTexture(var20, var5, 0, 0, 0, 0, 0, var9, var10);
                                          this.gpuFences[var33] = var22.createFence();
                                          this.count = (var33 + 1) % this.buffers.length;
                                       } catch (Throwable var31) {
                                          if (var17 != null) {
                                             try {
                                                var17.close();
                                             } catch (Throwable var28) {
                                                var31.addSuppressed(var28);
                                             }
                                          }

                                          throw var31;
                                       }

                                       if (var17 != null) {
                                          var17.close();
                                       }

                                       return;
                                    }

                                    if (var17 != null) {
                                       var17.close();
                                    }
                                 } catch (Throwable var32) {
                                    if (!this.enabled3) {
                                       DeviceInfo var18 = RenderSystem.getDevice().getDeviceInfo();
                                       logger.error(MOTIONBLUR_APPLY_FAILED, new Object[]{var18.name(), var18.backendName(), var18.driverInfo(), var32});
                                       this.enabled3 = true;
                                    }

                                    this.reset();
                                 }
                              } else {
                                 this.reset();
                              }
                           }
                        }
                     } else {
                        this.reset();
                     }
                  }
               } else {
                  this.reset();
               }
            } else {
               this.reset();
            }
         } else {
            this.reset();
         }
      } else {
         this.reset();
      }
   }

   @Override
   public void onDisable() {
      this.cleanup();
   }

   private static float wrapDegrees(float var0) {
      return Mth.wrapDegrees(var0);
   }

   private int findFreeBuffer() {
      int var1 = 0;

      int var2;
      while (true) {
         if (var1 >= this.buffers.length) {
            return -1;
         }

         var2 = (this.count + var1) % this.buffers.length;
         GpuFence var3 = this.gpuFences[var2];
         if (var3 == null) {
            break;
         }

         if (var3.awaitCompletion(0L)) {
            var3.close();
            this.gpuFences[var2] = null;
            break;
         }

         var1++;
      }

      return var2;
   }

   public void cleanup() {
      if (!RenderSystem.isOnRenderThread()) {
         mc.execute(this::cleanup);
      } else {
         this.reset();
         this.enabled3 = false;
         this.count = 0;

         for (int var1 = 0; var1 < this.buffers.length; var1++) {
            if (this.gpuFences[var1] != null) {
               this.gpuFences[var1].close();
               this.gpuFences[var1] = null;
            }

            GpuBuffer var2 = this.buffers[var1];
            this.buffers[var1] = null;
            if (var2 != null && !var2.isClosed()) {
               RenderSystem.queueFencedTask(var2::close);
            }
         }

         this.destroyTarget();
      }
   }

   public MotionBlur() {
      super(MOTIONBLUR, FIZICHESKI_OSNOVANNYY_MOTIONBLUR, Category.RENDER);
      this.smoothness = new SliderSetting(SMOOTHNESS, TEXT_32, 0.0F, 1.0F).setValue4(TEXT_42);
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_MOTION_BLUR)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(MOTION_BLUR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(MOTIONBLUR2, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .withSampler(DEPTHSAMPLER)
         .build2();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
      this.matrix3 = new Matrix4f();
      this.matrix4 = new Matrix4f();
      this.matrix5 = new Matrix4f();
      this.matrix6 = new Matrix4f();
      this.motionBlurHistory = new MotionBlurHistory();
      this.buffers = new GpuBuffer[3];
      this.gpuFences = new GpuFence[this.buffers.length];
      this.position = Vec3.ZERO;
      this.addSettings(this.smoothness);
   }

   private TextureTarget ensureTarget(int var1, int var2) {
      if (this.textureTarget != null && (this.textureTarget.width != var1 || this.textureTarget.height != var2)) {
         this.destroyTarget();
      }

      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(MOTIONBLUR_OUTPUT, var1, var2, false, GpuFormat.RGBA8_UNORM);
      }

      return this.textureTarget;
   }

   private MotionBlur.MotionBlurSettings buildSettings() {
      float var1 = Math.clamp(this.smoothness.getValue(), 0.0F, 1.0F);
      float var2 = var1 * var1 * (TEXT_8 - 2.0F * var1);
      return new MotionBlur.MotionBlurSettings(
         TEXT_9 + var2 * TEXT_10,
         TEXT_11 + var2 * TEXT_12,
         5 + Math.round(var2 * TEXT_13),
         TEXT_14 + var2 * TEXT_15,
         TEXT_16 + var2 * TEXT_17,
         TEXT_18 + var2 * TEXT_19,
         TEXT_20,
         TEXT_21 - var2 * TEXT_22,
         TEXT_23 + (1.0F - var2) * TEXT_24
      );
   }

   private static float clampStrength(float var0) {
      return !Float.isFinite(var0) ? 0.0F : Math.clamp(var0, TEXT_29, TEXT_30);
   }

   private void reset() {
      this.motionBlurHistory.clear();
      this.cameraType = null;
      this.position = Vec3.ZERO;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.matrix3.identity();
      this.matrix4.identity();
   }

   private record MotionBlurSettings(
      float strength, float temporalScale, int samples, float maxRadius, float edgeFocus, float chromatic, float depthGuard, float decay, float activation
   ) {
   }
}
