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
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public class OutlineRenderer implements GuiRenderable, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String DIMASIK_OUTLINE = "dimasik/outline";
   private static final String OUTLINE = "outline";
   private static final String OUTLINE2 = "outline";
   private static final String FORMS = "Forms";
   private static final String COLORS = "Colors";
   private static final String SCISSORS = "Scissors";
   private static final float TEXT_1 = 1.5F;
   private static final float TEXT_2 = 1.5F;
   private static final String FORMS2 = "Forms";
   private static final String COLORS2 = "Colors";
   private static final String SCISSORS2 = "Scissors";
   private static final String OUTLINEPASS = "outlinePass";

   public OutlineRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_OUTLINE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(OUTLINE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(OUTLINE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(FORMS, UniformType.UNIFORM_BUFFER)
         .withUniform(COLORS, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void drawRect(float var1, float var2, float var3, float var4, float var5, Vector4f var6, Vector4i var7) {
      if (!this.isVisible(var1, var2, var3, var4) && !this.hasVisibleColor(var7)) {
         BufferBuilderPool var8 = BufferBuilderPool.getPooledBufferBuilder();
         BufferBuilder var9 = var8.createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addGuiVertex(var9, var1, var2, var3, var4);
         RenderPass var10 = this.encoder.createRenderPass(() -> OUTLINEPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var10);
         MemoryStack var14 = MemoryStack.stackPush();

         try {
            float var15 = TEXT_1;
            if (var6.x == 0.0F && var6.y == 0.0F && var6.z == 0.0F && var6.w == 0.0F) {
               var15 = 0.0F;
            }

            ByteBuffer var16 = Std140Builder.onStack(var14, 32).putVec4(var6).putVec2(var4, var3).putFloat(var15).putFloat(var5 - TEXT_2).get();
            GpuBufferSlice var11 = this.uploadQuad(new Vector4f(var1, var2, var3, var4), var14);
            GpuBufferSlice var12 = GpuBufferSlices.uploadUniformBuffer(var16);
            GpuBufferSlice var13 = this.buildColorUniform(var14, var7);
            var10.setUniform(FORMS2, var12);
            var10.setUniform(COLORS2, var13);
            var10.setUniform(SCISSORS2, var11);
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

         this.drawMesh(var9, var10, this.pipeline);
      }
   }
}
