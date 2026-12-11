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
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class ColorGradeEffect implements MinecraftAccess {
   public static final ColorGradeEffect colorGradeEffect = new ColorGradeEffect();
   private final RenderPipeline pipeline;
   private TextureTarget textureTarget;
   private static final String DIMASIK_COLOR_PLUS = "dimasik/color_plus_grade";
   private static final String WORLD_GRADE = "world_grade";
   private static final String WORLD_GRADE2 = "world_grade";
   private static final String COLORPLUSGRADE = "ColorPlusGrade";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER02 = "Sampler0";
   private static final String COLORPLUSGRADE2 = "ColorPlusGrade";
   private static final String COLOR_PLUS_SCENE = "color-plus-scene";
   private static final String COLORPLUSGRADE3 = "colorPlusGrade";
   private static final String COLORPLUSGRADEDATA = "colorPlusGradeData";

   private void writeUniforms(
      CommandEncoder var1,
      RenderTarget var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      MemoryStack var13 = MemoryStack.stackPush();

      try {
         ByteBuffer var14 = Std140Builder.onStack(var13, 112)
            .putVec2(var2.width, var2.height)
            .putVec4(var3, var4, var5, var6)
            .putVec4(var7, var8, var9, var10)
            .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
            .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
            .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
            .putVec4(var11, var12, 0.0F, 0.0F)
            .get();
         GpuBuffer var15 = RenderSystem.getDevice().createBuffer(() -> COLORPLUSGRADEDATA, 128, var14);

         try {
            RenderPass var16 = var1.createRenderPass(() -> COLORPLUSGRADE3, var2.getColorTextureView(), Optional.empty());

            try {
               var16.setPipeline(this.pipeline);
               var16.bindTexture(SAMPLER02, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var16.setUniform(COLORPLUSGRADE2, var15);
               var16.draw(3, 1, 0, 0);
            } catch (Throwable var22) {
               if (var16 != null) {
                  try {
                     var16.close();
                  } catch (Throwable var21) {
                     var22.addSuppressed(var21);
                  }
               }

               throw var22;
            }

            if (var16 != null) {
               var16.close();
            }
         } catch (Throwable var23) {
            if (var15 != null) {
               try {
                  var15.close();
               } catch (Throwable var20) {
                  var23.addSuppressed(var20);
               }
            }

            throw var23;
         }

         if (var15 != null) {
            var15.close();
         }
      } catch (Throwable var24) {
         if (var13 != null) {
            try {
               var13.close();
            } catch (Throwable var19) {
               var24.addSuppressed(var19);
            }
         }

         throw var24;
      }

      if (var13 != null) {
         var13.close();
      }
   }

   public void render(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
      this.resize(var11.width, var11.height);
      CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
      var12.copyTextureToTexture(var11.getColorTexture(), this.textureTarget.getColorTexture(), 0, 0, 0, 0, 0, var11.width, var11.height);
      this.writeUniforms(var12, var11, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private void resize(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(COLOR_PLUS_SCENE, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else {
         if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
            this.textureTarget.resize(var1, var2);
         }
      }
   }

   private ColorGradeEffect() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_COLOR_PLUS)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(WORLD_GRADE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(WORLD_GRADE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(COLORPLUSGRADE, UniformType.UNIFORM_BUFFER)
         .withSampler(SAMPLER0)
         .build2();
   }
}
