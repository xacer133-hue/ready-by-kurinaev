package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class VolumeFogRenderer implements AutoCloseable {
   private static final int TEXT_1 = 176;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private GpuBuffer buffer;
   private TextureTarget textureTarget;
   private static final String DIMASIK_AMBIENCE_VOLUME = "dimasik/ambience_volume_fog";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String AMBIENCE_VOLUME_FOG = "ambience_volume_fog";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String DENSITYSAMPLER = "DensitySampler";
   private static final String VOLUMEFOG = "VolumeFog";
   private static final String DIMASIK_AMBIENCE_FOG = "dimasik/ambience_fog_density";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String AMBIENCE_VOLUME_FOG2 = "ambience_volume_fog";
   private static final String FOG_DENSITY_PASS = "FOG_DENSITY_PASS";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String VOLUMEFOG2 = "VolumeFog";
   private static final float value = 1.0E-8F;
   private static final float value2 = 1.0E-8F;
   private static final long TEXT_2 = 176L;
   private static final String AMBIENCE_FOG_DENSITY = "Ambience fog density";
   private static final double TEXT_3 = 8192.0;
   private static final double TEXT_4 = 8192.0;
   private static final double TEXT_5 = 8192.0;
   private static final float TEXT_6 = 255.0F;
   private static final float TEXT_7 = 255.0F;
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 3.0F;
   private static final String VOLUMEFOG3 = "VolumeFog";
   private static final String DEPTHSAMPLER3 = "DepthSampler";
   private static final String VOLUMEFOG4 = "VolumeFog";
   private static final String DEPTHSAMPLER4 = "DepthSampler";
   private static final String DENSITYSAMPLER2 = "DensitySampler";
   private static final String AMBIENCE_VOLUMETRIC_FOG = "Ambience volumetric fog";
   private static final String AMBIENCE_FOG_DENSITY2 = "Ambience fog density";
   private static final String AMBIENCE_VOLUME_FOG3 = "Ambience volume fog uniforms";

   public void renderFog(RenderTarget var1, Matrix4f var2, Matrix4f var3, Vec3 var4, float var5, int var6, float var7, float var8) {
      if (var1 != null
         && var1.getColorTextureView() != null
         && var1.getDepthTextureView() != null
         && !var1.getDepthTexture().isClosed()
         && var2 != null
         && var3 != null
         && !(Math.abs(var2.determinant()) < value)
         && !(Math.abs(var3.determinant()) < value2)) {
         if (this.buffer == null || this.buffer.isClosed()) {
            this.buffer = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_VOLUME_FOG3, 136, TEXT_2);
         }

         int var9 = Math.max(1, (var1.width + 3) / 4);
         int var10 = Math.max(1, (var1.height + 3) / 4);
         if (this.textureTarget == null) {
            this.textureTarget = new TextureTarget(AMBIENCE_FOG_DENSITY, var9, var10, false, GpuFormat.RGBA8_UNORM);
         } else if (this.textureTarget.width != var9 || this.textureTarget.height != var10) {
            this.textureTarget.resize(var9, var10);
         }

         this.matrix.set(var2).invert();
         this.matrix2.set(var3).invert();
         CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
         MemoryStack var12 = MemoryStack.stackPush();

         try {
            ByteBuffer var13 = Std140Builder.onStack(var12, 176)
               .putMat4f(this.matrix)
               .putMat4f(this.matrix2)
               .putVec4((float)(var4.x % TEXT_3), (float)(var4.y % TEXT_4), (float)(var4.z % TEXT_5), var5)
               .putVec4((var6 >> 16 & 0xFF) / TEXT_6, (var6 >> 8 & 0xFF) / TEXT_7, (var6 & 0xFF) / TEXT_8, 1.0F)
               .putVec4(var7, var8 * 2.0F, TEXT_9 / Math.max(1.0F, var8 - var7), 0.0F)
               .get();
            var11.writeToBuffer(this.buffer.slice(), var13);
         } catch (Throwable var20) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var17) {
                  var20.addSuppressed(var17);
               }
            }

            throw var20;
         }

         if (var12 != null) {
            var12.close();
         }

         RenderPass var21 = var11.createRenderPass(() -> AMBIENCE_FOG_DENSITY2, this.textureTarget.getColorTextureView(), Optional.empty());

         try {
            var21.setPipeline(this.pipeline2);
            var21.setUniform(VOLUMEFOG3, this.buffer);
            var21.bindTexture(DEPTHSAMPLER3, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var21.draw(3, 1, 0, 0);
         } catch (Throwable var19) {
            if (var21 != null) {
               try {
                  var21.close();
               } catch (Throwable var16) {
                  var19.addSuppressed(var16);
               }
            }

            throw var19;
         }

         if (var21 != null) {
            var21.close();
         }

         RenderPass var22 = var11.createRenderPass(() -> AMBIENCE_VOLUMETRIC_FOG, var1.getColorTextureView(), Optional.empty());

         try {
            var22.setPipeline(this.pipeline);
            var22.setUniform(VOLUMEFOG4, this.buffer);
            var22.bindTexture(DEPTHSAMPLER4, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var22.bindTexture(DENSITYSAMPLER2, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var22.draw(3, 1, 0, 0);
         } catch (Throwable var18) {
            if (var22 != null) {
               try {
                  var22.close();
               } catch (Throwable var15) {
                  var18.addSuppressed(var15);
               }
            }

            throw var18;
         }

         if (var22 != null) {
            var22.close();
         }
      }
   }

   public VolumeFogRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_VOLUME)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_VOLUME_FOG))
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ZERO, BlendFactor.ONE))
         .withSampler(DEPTHSAMPLER)
         .withSampler(DENSITYSAMPLER)
         .withUniform(VOLUMEFOG, UniformType.UNIFORM_BUFFER)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_FOG)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_VOLUME_FOG2))
         .addShaderDefine(FOG_DENSITY_PASS)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withSampler(DEPTHSAMPLER2)
         .withUniform(VOLUMEFOG2, UniformType.UNIFORM_BUFFER)
         .build2();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
   }

   @Override
   public void close() {
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      if (this.buffer != null) {
         this.buffer.close();
         this.buffer = null;
      }
   }
}
