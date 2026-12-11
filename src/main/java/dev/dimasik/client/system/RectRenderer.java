package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.ShaderSource;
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

public class RectRenderer implements GuiRenderable, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String DIMASIK_RECT = "dimasik/rect";
   private static final String RECT = "rect";
   private static final String RECT2 = "rect";
   private static final String ALLINONE = "AllInOne";
   private static final float TEXT_1 = 1.5F;
   private static final float TEXT_2 = 255.0F;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 255.0F;
   private static final float TEXT_5 = 255.0F;
   private static final String ALLINONE2 = "AllInOne";
   private static final String RECTPASS = "rectPass";

   public void precompile(ShaderSource var1) {
      RenderSystem.getDevice().precompilePipeline(this.pipeline, var1);
   }

   public void drawRect(float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6) {
      if (!this.isVisible(var1, var2, var3, var4) && !this.hasVisibleColor(var6)) {
         BufferBuilderPool var7 = BufferBuilderPool.getPooledBufferBuilder();
         BufferBuilder var8 = var7.createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addGuiVertex(var8, var1, var2, var3, var4);
         RenderPass var9 = this.encoder.createRenderPass(() -> RECTPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var9);
         MemoryStack var11 = MemoryStack.stackPush();

         try {
            float var12 = TEXT_1;
            if (var5.x == 0.0F && var5.y == 0.0F && var5.z == 0.0F && var5.w == 0.0F) {
               var12 = 0.0F;
            }

            Vector4f var13 = ColorHelper.toVector4f(var6.x);
            Vector4f var14 = ColorHelper.toVector4f(var6.y);
            Vector4f var15 = ColorHelper.toVector4f(var6.z);
            Vector4f var16 = ColorHelper.toVector4f(var6.w);
            var13.w = var13.w * (RenderContext.getValue() / TEXT_2);
            var14.w = var14.w * (RenderContext.getValue() / TEXT_3);
            var15.w = var15.w * (RenderContext.getValue() / TEXT_4);
            var16.w = var16.w * (RenderContext.getValue() / TEXT_5);
            ByteBuffer var17 = Std140Builder.onStack(var11, 128)
               .putVec4(var5)
               .putVec2(var4, var3)
               .putFloat(var12)
               .putVec4(var13)
               .putVec4(var14)
               .putVec4(var15)
               .putVec4(var16)
               .putVec4(this.clipRect(new Vector4f(var1, var2, var3, var4)))
               .putFloat(RenderContext.getEnabled() ? 1.0F : 0.0F)
               .get();
            GpuBufferSlice var10 = GpuBufferSlices.uploadUniformBuffer(var17);
            var9.setUniform(ALLINONE2, var10);
         } catch (Throwable var19) {
            if (var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var11 != null) {
            var11.close();
         }

         this.drawMesh(var8, var9, this.pipeline);
      }
   }

   public RectRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_RECT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(RECT))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(RECT2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(ALLINONE, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }
}
