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

public class TimeDialRenderer implements MinecraftAccess, GuiRenderable {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String DIMASIK_TIME_DIAL = "dimasik/time_dial";
   private static final String TIME_DIAL = "time_dial";
   private static final String TIME_DIAL2 = "time_dial";
   private static final String TIMEDIAL = "TimeDial";
   private static final String SCISSORS = "Scissors";
   private static final float TEXT_1 = 255.0F;
   private static final String TIMEDIAL2 = "TimeDial";
   private static final String SCISSORS2 = "Scissors";
   private static final String TIMEDIALPASS = "timeDialPass";

   public void render(float var1, float var2, float var3, float var4, float var5, float var6) {
      if (!this.isVisible(var1, var2, var3, var4)) {
         BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addGuiVertex(var7, var1, var2, var3, var4);
         RenderPass var8 = this.encoder.createRenderPass(() -> TIMEDIALPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var8);
         MemoryStack var11 = MemoryStack.stackPush();

         try {
            ByteBuffer var12 = Std140Builder.onStack(var11, 32)
               .putVec2(var3, var4)
               .putFloat(var5)
               .putFloat(var6)
               .putFloat(RenderContext.getValue() / TEXT_1)
               .align(16)
               .get();
            GpuBufferSlice var9 = GpuBufferSlices.uploadUniformBuffer(var12);
            GpuBufferSlice var10 = this.uploadQuad(new Vector4f(var1, var2, var3, var4), var11);
            var8.setUniform(TIMEDIAL2, var9);
            var8.setUniform(SCISSORS2, var10);
         } catch (Throwable var15) {
            if (var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var14) {
                  var15.addSuppressed(var14);
               }
            }

            throw var15;
         }

         if (var11 != null) {
            var11.close();
         }

         this.drawMesh(var7, var8, this.pipeline);
      }
   }

   public TimeDialRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_TIME_DIAL)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TIME_DIAL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TIME_DIAL2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(TIMEDIAL, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS, UniformType.UNIFORM_BUFFER)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }
}
