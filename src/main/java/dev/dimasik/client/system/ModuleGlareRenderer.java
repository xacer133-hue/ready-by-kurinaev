package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class ModuleGlareRenderer implements GuiRenderable, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String DIMASIK_MODULE_GLARE = "dimasik/module_glare";
   private static final String MODULE_GLARE = "module_glare";
   private static final String MODULE_GLARE2 = "module_glare";
   private static final String GLAREDATA = "GlareData";
   private static final String SCISSORS = "Scissors";
   private static final String GLAREDATA2 = "GlareData";
   private static final String SCISSORS2 = "Scissors";
   private static final String MODULEGLAREPASS = "moduleGlarePass";

   public ModuleGlareRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_MODULE_GLARE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(MODULE_GLARE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(MODULE_GLARE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(GLAREDATA, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void render(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      BufferBuilderPool var9 = BufferBuilderPool.getPooledBufferBuilder();
      BufferBuilder var10 = var9.createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
      this.addGuiVertex(var10, var1, var2, var3, var4);
      RenderPass var11 = this.encoder.createRenderPass(() -> MODULEGLAREPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
      RenderSystem.bindDefaultUniforms(var11);
      MemoryStack var14 = MemoryStack.stackPush();

      try {
         ByteBuffer var15 = Std140Builder.onStack(var14, 48)
            .putVec4(new Vector4f(var8))
            .putVec4(new Vector4f(var4, var3, var5, var6))
            .putVec4(new Vector4f(var7, 0.0F, 0.0F, 0.0F))
            .get();
         GpuBufferSlice var12 = this.uploadQuad(new Vector4f(var1, var2, var3, var4), var14);
         GpuBufferSlice var13 = GpuBufferSlices.uploadUniformBuffer(var15);
         var11.setUniform(GLAREDATA2, var13);
         var11.setUniform(SCISSORS2, var12);
      } catch (Throwable var18) {
         if (var14 != null) {
            try {
               var14.close();
            } catch (Throwable var17) {
               var18.addSuppressed(var17);
            }
         }

         throw var18;
      }

      if (var14 != null) {
         var14.close();
      }

      this.drawMesh(var10, var11, this.pipeline);
   }
}
