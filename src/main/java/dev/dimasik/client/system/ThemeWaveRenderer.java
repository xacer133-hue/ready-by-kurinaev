package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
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
import java.util.Arrays;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class ThemeWaveRenderer implements MinecraftAccess {
   public static final ThemeWaveRenderer renderer = new ThemeWaveRenderer();
   private static final int count = ThemeColor.values().length;
   private static final int TEXT_1 = 192;
   private static final int count2 = (2 + count * 2 + 192) * 16;
   private static final float TEXT_2 = 1.72F;
   private final RenderPipeline pipeline;
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private int[] counts;
   private int[] counts2;
   private float value;
   private float value2;
   private long time;
   private boolean enabled;
   private boolean enabled2;
   private int count3;
   private final float[] values;
   private int count4;
   private static final String DIMASIK_THEME_WAVE = "dimasik/theme_wave";
   private static final String THEME_WAVE = "theme_wave";
   private static final String THEME_WAVE2 = "theme_wave";
   private static final String THEMEWAVE = "ThemeWave";
   private static final String SAMPLER0 = "Sampler0";
   private static final String BASESAMPLER = "BaseSampler";
   private static final float value3 = 1.0E9F;
   private static final float TEXT_3 = 1.72F;
   private static final float TEXT_4 = 0.095F;
   private static final String SAMPLER02 = "Sampler0";
   private static final String BASESAMPLER2 = "BaseSampler";
   private static final String THEMEWAVE2 = "ThemeWave";
   private static final String THEME_WAVE_COPY = "theme-wave-copy";
   private static final String THEME_WAVE_BACKGROUND = "theme-wave-background";
   private static final float TEXT_5 = 255.0F;
   private static final float TEXT_6 = 255.0F;
   private static final float TEXT_7 = 255.0F;
   private static final float TEXT_8 = 255.0F;
   private static final String THEME_WAVE3 = "theme wave";
   private static final String THEME_WAVE_UNIFORMS = "theme wave uniforms";

   private void resizeTarget(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(THEME_WAVE_COPY, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }

      if (this.textureTarget2 == null) {
         this.textureTarget2 = new TextureTarget(THEME_WAVE_BACKGROUND, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget2.width != var1 || this.textureTarget2.height != var2) {
         this.textureTarget2.resize(var1, var2);
      }
   }

   public void renderWave() {
      if (this.time != 0L) {
         this.count4 = 0;
         this.enabled2 = true;
         RenderTarget var1 = mc.gameRenderer.mainRenderTarget();
         this.resizeTarget(var1.width, var1.height);
         CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
         var2.copyTextureToTexture(var1.getColorTexture(), this.textureTarget2.getColorTexture(), 0, 0, 0, 0, 0, var1.width, var1.height);
         this.enabled = true;
         this.renderWave(0.0F, 0.0F, var1.width, var1.height);
      }
   }

   public void tick() {
      if (this.count3 > 0) {
         this.count3--;
      }
   }

   private static int[] normalizeColors(int[] var0) {
      int[] var1 = new int[count];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var2 < var0.length ? var0[var2] : -1;
      }

      return var1;
   }

   public void renderWave(float var1, float var2, float var3, float var4) {
      if (this.enabled2 && this.count3 <= 0 && this.time != 0L && !(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         float var5 = var1;
         float var6 = var2;
         float var7 = var1 + var3;
         float var8 = var2 + var4;
         if (RenderContext.getEnabled()) {
            var5 = Math.max(var5, RenderContext.getColor().x);
            var6 = Math.max(var6, RenderContext.getColor().y);
            var7 = Math.min(var7, RenderContext.getColor().x + RenderContext.getColor().z);
            var8 = Math.min(var8, RenderContext.getColor().y + RenderContext.getColor().w);
         }

         if (!(var7 <= var5) && !(var8 <= var6)) {
            for (int var9 = 0; var9 < this.count4; var9++) {
               int var10 = var9 * 4;
               float var11 = this.values[var10];
               float var12 = this.values[var10 + 1];
               float var13 = this.values[var10 + 2];
               float var14 = this.values[var10 + 3];
               if (var7 >= var11 && var5 <= var13 && var8 >= var12 && var6 <= var14) {
                  this.values[var10] = Math.min(var5, var11);
                  this.values[var10 + 1] = Math.min(var6, var12);
                  this.values[var10 + 2] = Math.max(var7, var13);
                  this.values[var10 + 3] = Math.max(var8, var14);
                  return;
               }
            }

            if (this.count4 < 192) {
               int var15 = this.count4++ * 4;
               this.values[var15] = var5;
               this.values[var15 + 1] = var6;
               this.values[var15 + 2] = var7;
               this.values[var15 + 3] = var8;
            }
         }
      }
   }

   public void update() {
      this.enabled2 = false;
      if (this.time != 0L && this.counts != null && this.counts2 != null && this.enabled) {
         float var1 = (float)(System.nanoTime() - this.time) / value3 / TEXT_3;
         if (var1 >= 1.0F) {
            this.time = 0L;
            this.counts = null;
            this.counts2 = null;
            this.enabled = false;
         } else {
            RenderTarget var2 = mc.gameRenderer.mainRenderTarget();
            this.resizeTarget(var2.width, var2.height);
            CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
            var3.copyTextureToTexture(var2.getColorTexture(), this.textureTarget.getColorTexture(), 0, 0, 0, 0, 0, var2.width, var2.height);
            MemoryStack var4 = MemoryStack.stackPush();

            try {
               Std140Builder var5 = Std140Builder.onStack(var4, count2)
                  .putVec4(this.value, this.value2, var1, 1.0F)
                  .putVec4(var2.width, var2.height, TEXT_4, this.count4);

               for (int var9 : this.counts) {
                  putColor(var5, var9);
               }

               for (int var25 : this.counts2) {
                  putColor(var5, var25);
               }

               for (int var18 = 0; var18 < 192; var18++) {
                  if (var18 < this.count4) {
                     int var21 = var18 * 4;
                     var5.putVec4(
                        this.values[var21] / var2.width,
                        1.0F - this.values[var21 + 3] / var2.height,
                        this.values[var21 + 2] / var2.width,
                        1.0F - this.values[var21 + 1] / var2.height
                     );
                  } else {
                     var5.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                  }
               }

               ByteBuffer var19 = var5.get();
               GpuBuffer var22 = RenderSystem.getDevice().createBuffer(() -> THEME_WAVE_UNIFORMS, 128, var19);

               try {
                  RenderPass var24 = var3.createRenderPass(() -> THEME_WAVE3, var2.getColorTextureView(), Optional.empty());

                  try {
                     RenderSystem.bindDefaultUniforms(var24);
                     var24.setPipeline(this.pipeline);
                     var24.bindTexture(SAMPLER02, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var24.bindTexture(BASESAMPLER2, this.textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var24.setUniform(THEMEWAVE2, var22);
                     var24.draw(3, 1, 0, 0);
                  } catch (Throwable var14) {
                     if (var24 != null) {
                        try {
                           var24.close();
                        } catch (Throwable var13) {
                           var14.addSuppressed(var13);
                        }
                     }

                     throw var14;
                  }

                  if (var24 != null) {
                     var24.close();
                  }
               } catch (Throwable var15) {
                  if (var22 != null) {
                     try {
                        var22.close();
                     } catch (Throwable var12) {
                        var15.addSuppressed(var12);
                     }
                  }

                  throw var15;
               }

               if (var22 != null) {
                  var22.close();
               }
            } catch (Throwable var16) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var11) {
                     var16.addSuppressed(var11);
                  }
               }

               throw var16;
            }

            if (var4 != null) {
               var4.close();
            }

            this.enabled = false;
         }
      }
   }

   public boolean isActive() {
      return this.time != 0L;
   }

   private static void putColor(Std140Builder var0, int var1) {
      var0.putVec4((var1 >> 16 & 0xFF) / TEXT_5, (var1 >> 8 & 0xFF) / TEXT_6, (var1 & 0xFF) / TEXT_7, (var1 >>> 24 & 0xFF) / TEXT_8);
   }

   private ThemeWaveRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_THEME_WAVE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(THEME_WAVE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(THEME_WAVE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(THEMEWAVE, UniformType.UNIFORM_BUFFER)
         .withSampler(SAMPLER0)
         .withSampler(BASESAMPLER)
         .build2();
      this.values = new float[768];
   }

   public void tick4() {
      this.count3++;
   }

   public void update(float var1, float var2, int[] var3, int[] var4) {
      if (var3 != null && var4 != null && !Arrays.equals(var3, var4)) {
         RenderTarget var5 = mc.gameRenderer.mainRenderTarget();
         float var6 = Math.max(1.0F, var5.width);
         float var7 = Math.max(1.0F, var5.height);
         this.value = Math.clamp(var1 / var6, 0.0F, 1.0F);
         this.value2 = Math.clamp(1.0F - var2 / var7, 0.0F, 1.0F);
         this.counts = normalizeColors(var3);
         this.counts2 = normalizeColors(var4);
         this.time = System.nanoTime();
         this.enabled = false;
         this.count4 = 0;
      }
   }
}
