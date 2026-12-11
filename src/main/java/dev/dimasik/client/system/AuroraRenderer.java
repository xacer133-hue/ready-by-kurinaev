package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Optional;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class AuroraRenderer implements AutoCloseable {
   private final RenderPipeline pipeline;
   private GpuBuffer buffer;
   private GpuBuffer buffer2;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private static final String DIMASIK_NIGHTIX_AURORA = "dimasik/nightix_aurora";
   private static final String NIGHTIX_AURORA = "nightix_aurora";
   private static final String NIGHTIX_AURORA2 = "nightix_aurora";
   private static final String SHADERSKYDATA = "ShaderSkyData";
   private static final String AURORAVIEW = "AuroraView";
   private static final long TEXT_1 = 96L;
   private static final long TEXT_2 = 128L;
   private static final float TEXT_3 = 0.78F;
   private static final float TEXT_4 = 1000.0F;
   private static final String SHADERSKYDATA2 = "ShaderSkyData";
   private static final String AURORAVIEW2 = "AuroraView";
   private static final String NIGHTIX_AURORA3 = "Nightix Aurora";
   private static final String AURORA_CAMERA = "Aurora camera";
   private static final String AURORA_SETTINGS = "Aurora settings";

   public AuroraRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_NIGHTIX_AURORA)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(NIGHTIX_AURORA))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(NIGHTIX_AURORA2))
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withUniform(SHADERSKYDATA, UniformType.UNIFORM_BUFFER)
         .withUniform(AURORAVIEW, UniformType.UNIFORM_BUFFER)
         .build2();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
   }

   public void render(
      RenderTarget var1, Matrix4f var2, Matrix4f var3, long var4, float var6, float var7, float var8, float var9, int var10, int var11, boolean var12
   ) {
      if (this.buffer == null) {
         this.buffer = RenderSystem.getDevice().createBuffer(() -> AURORA_SETTINGS, 136, TEXT_1);
         this.buffer2 = RenderSystem.getDevice().createBuffer(() -> AURORA_CAMERA, 136, TEXT_2);
      }

      Vector4f var13 = ColorHelper.toVector4f(var10);
      Vector4f var14 = ColorHelper.toVector4f(var11);
      float var15 = var12 ? TEXT_3 : 1.0F;
      CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack var17 = MemoryStack.stackPush();

      try {
         var16.writeToBuffer(
            this.buffer.slice(),
            Std140Builder.onStack(var17, 96)
               .putVec4(var1.width, var1.height, (float)(System.currentTimeMillis() - var4) / TEXT_4, var15)
               .putVec4(var13.x, var13.y, var13.z, var13.w * var15)
               .putVec4(var14.x, var14.y, var14.z, var14.w * var15)
               .putVec4(1.0F, 1.0F, 1.0F, var15)
               .putVec4(0.0F, var7, var8, var6)
               .putVec4(var9, var12 ? 1.0F : 0.0F, 0.0F, 0.0F)
               .get()
         );
         var16.writeToBuffer(
            this.buffer2.slice(), Std140Builder.onStack(var17, 128).putMat4f(this.matrix.set(var2).invert()).putMat4f(this.matrix2.set(var3).invert()).get()
         );
      } catch (Throwable var23) {
         if (var17 != null) {
            try {
               var17.close();
            } catch (Throwable var21) {
               var23.addSuppressed(var21);
            }
         }

         throw var23;
      }

      if (var17 != null) {
         var17.close();
      }

      RenderPass var24 = var16.createRenderPass(() -> NIGHTIX_AURORA3, var1.getColorTextureView(), Optional.empty());

      try {
         var24.setPipeline(this.pipeline);
         var24.setUniform(SHADERSKYDATA2, this.buffer);
         var24.setUniform(AURORAVIEW2, this.buffer2);
         var24.draw(3, 1, 0, 0);
      } catch (Throwable var22) {
         if (var24 != null) {
            try {
               var24.close();
            } catch (Throwable var20) {
               var22.addSuppressed(var20);
            }
         }

         throw var22;
      }

      if (var24 != null) {
         var24.close();
      }
   }

   @Override
   public void close() {
      if (this.buffer != null) {
         this.buffer.close();
      }

      if (this.buffer2 != null) {
         this.buffer2.close();
      }

      this.buffer = this.buffer2 = null;
   }
}
