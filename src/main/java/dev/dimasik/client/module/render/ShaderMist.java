package dev.dimasik.client.module.render;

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
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.DepthConverter;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.DeltaTracker;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class ShaderMist extends Module {
   private static final int TEXT_110 = 80;
   private final SliderSetting speed;
   private final SliderSetting size;
   private final SliderSetting intensivnost;
   private final SliderSetting opacity;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color;
   private final RenderPipeline pipeline;
   private TextureTarget textureTarget;
   private long time;
   private static final String SHADERMIST = "ShaderMist";
   private static final String SHEYDERNOE_SKY_PULSAR = "Шейдерное небо Pulsar";
   private static final String SPEED = "Скорость";
   private static final float TEXT_22 = 0.1F;
   private static final float TEXT_32 = 5.0F;
   private static final float TEXT_42 = 0.1F;
   private static final String SIZE = "Размер";
   private static final float TEXT_5 = 5.0F;
   private static final float TEXT_6 = 20.0F;
   private static final float TEXT_7 = 0.5F;
   private static final String INTENSIVNOST = "Интенсивность";
   private static final float TEXT_8 = 0.01F;
   private static final float TEXT_9 = 0.001F;
   private static final float TEXT_10 = 0.05F;
   private static final float TEXT_11 = 0.001F;
   private static final String OPACITY = "Прозрачность";
   private static final float TEXT_12 = 0.3F;
   private static final float TEXT_13 = 0.05F;
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR = "Цвет";
   private static final int TEXT_14 = -11885569;
   private static final String DIMASIK_SHADER_MIST = "dimasik/shader_mist_pulsar";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String SHADER_MIST_PULSAR = "shader_mist_pulsar";
   private static final String SHADERMIST2 = "ShaderMist";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final long TEXT_15 = -1L;
   private static final float TEXT_16 = 1000.0F;
   private static final float TEXT_17 = 16.0F;
   private static final float TEXT_18 = 16.0F;
   private static final float TEXT_19 = 0.98F;
   private static final float TEXT_20 = 1.05F;
   private static final float value = 5.0E-4F;
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String SHADERMIST3 = "ShaderMist";
   private static final String SHADERMIST_SCENE = "ShaderMist scene";
   private static final long TEXT_21 = -1L;
   private static final String SHADERMIST4 = "ShaderMist";
   private static final String SHADERMIST_UNIFORMS = "ShaderMist uniforms";

   public ShaderMist() {
      super(SHADERMIST, SHEYDERNOE_SKY_PULSAR, Category.RENDER);
      this.speed = new SliderSetting(SPEED, 1.0F, TEXT_22, TEXT_32).setValue4(TEXT_42);
      this.size = new SliderSetting(SIZE, TEXT_5, 1.0F, TEXT_6).setValue4(TEXT_7);
      this.intensivnost = new SliderSetting(INTENSIVNOST, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11);
      this.opacity = new SliderSetting(OPACITY, 1.0F, TEXT_12, 1.0F).setValue4(TEXT_13);
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true);
      this.color = new ColorSetting(COLOR, false, TEXT_14).visibleWhen(() -> !this.autoColorUnder.getValue());
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_SHADER_MIST)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SHADER_MIST_PULSAR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(SHADERMIST2, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .withSampler(DEPTHSAMPLER)
         .build2();
      this.time = TEXT_15;
      this.addSettings(this.speed, this.size, this.intensivnost, this.opacity, this.autoColorUnder, this.color);
   }

   public void render(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      if (this.isEnabled() && mc.player != null && mc.level != null && var1 != null && var2 != null) {
         RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
         if (var4 != null && var4.getColorTexture() != null && var4.getDepthTexture() != null && !var4.getDepthTexture().isClosed()) {
            if (this.time < 0L) {
               this.time = System.currentTimeMillis();
            }

            int var5 = Math.max(1, var4.width);
            int var6 = Math.max(1, var4.height);
            this.resizeTarget(var5, var6);
            CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
            var7.copyTextureToTexture(var4.getColorTexture(), this.textureTarget.getColorTexture(), 0, 0, 0, 0, 0, var5, var6);
            float var8 = (float)(System.currentTimeMillis() - this.time) / TEXT_16;
            Vector4f var9 = ColorHelper.toVector4f(
               this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue()
            );
            float var10 = (float)Math.toRadians(-mc.gameRenderer.mainCamera().yRot());
            float var11 = (float)Math.toRadians(mc.gameRenderer.mainCamera().xRot());
            float var12 = ((Integer)mc.options.fov().get()).intValue();
            float var13 = var1.m22();
            float var14 = var1.m32();
            float var15 = Math.max(TEXT_17, mc.options.getEffectiveRenderDistance() * TEXT_18);
            float var16 = getDepthFactor(var15 * TEXT_19, var13, var14);
            float var17 = Math.max(getDepthFactor(var15 * TEXT_20, var13, var14), var16 + value);
            MemoryStack var18 = MemoryStack.stackPush();

            try {
               ByteBuffer var19 = Std140Builder.onStack(var18, 80)
                  .putVec4(var5, var6, var8, var12)
                  .putVec4(var9.x, var9.y, var9.z, this.opacity.getValue())
                  .putVec4(this.speed.getValue(), this.size.getValue(), this.intensivnost.getValue(), 0.0F)
                  .putVec4(var10, var11, 0.0F, 0.0F)
                  .putVec4(0.0F, var16, var17, 0.0F)
                  .get();
               GpuBuffer var20 = RenderSystem.getDevice().createBuffer(() -> SHADERMIST_UNIFORMS, 128, var19);

               try {
                  RenderPass var21 = var7.createRenderPass(() -> SHADERMIST4, var4.getColorTextureView(), Optional.empty());

                  try {
                     var21.setPipeline(this.pipeline);
                     var21.bindTexture(SCENESAMPLER2, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var21.bindTexture(DEPTHSAMPLER2, var4.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var21.setUniform(SHADERMIST3, var20);
                     var21.draw(3, 1, 0, 0);
                  } catch (Throwable var27) {
                     if (var21 != null) {
                        try {
                           var21.close();
                        } catch (Throwable var26) {
                           var27.addSuppressed(var26);
                        }
                     }

                     throw var27;
                  }

                  if (var21 != null) {
                     var21.close();
                  }
               } catch (Throwable var28) {
                  if (var20 != null) {
                     try {
                        var20.close();
                     } catch (Throwable var25) {
                        var28.addSuppressed(var25);
                     }
                  }

                  throw var28;
               }

               if (var20 != null) {
                  var20.close();
               }
            } catch (Throwable var29) {
               if (var18 != null) {
                  try {
                     var18.close();
                  } catch (Throwable var24) {
                     var29.addSuppressed(var24);
                  }
               }

               throw var29;
            }

            if (var18 != null) {
               var18.close();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.time = TEXT_21;
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }
   }

   private static float getDepthFactor(float var0, float var1, float var2) {
      return 1.0F - DepthConverter.convertDepth(var0, var1, var2, RenderSystem.getDevice().getDeviceInfo().isZZeroToOne());
   }

   public boolean isEnabled2() {
      return this.isEnabled();
   }

   private void resizeTarget(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(SHADERMIST_SCENE, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }
   }
}
