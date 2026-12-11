package dev.dimasik.client.system;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.function.Supplier;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public class BlurRenderer implements MinecraftAccess, GuiRenderable {
   private final RenderPipeline pipeline;
   private final Supplier<TextureTarget> supplier;
   private final RenderTarget renderTarget;
   private final CommandEncoder encoder;
   private static final String DIMASIK_BLUR = "dimasik/blur";
   private static final String BLUR = "blur";
   private static final String BLUR2 = "blur";
   private static final String FORMS = "Forms";
   private static final String COLORS = "Colors";
   private static final String SCISSORS = "Scissors";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER02 = "Sampler0";
   private static final float TEXT_1 = 1.5F;
   private static final String FORMS2 = "Forms";
   private static final String COLORS2 = "Colors";
   private static final String SCISSORS2 = "Scissors";
   private static final String BLURPASS = "blurPass";
   private static final String TEMP = "temp";

   public BlurRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_BLUR)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(BLUR))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BLUR2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(FORMS, UniformType.UNIFORM_BUFFER)
         .withUniform(COLORS, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(SAMPLER0)
         .build2();
      this.supplier = Suppliers.memoize(() -> new TextureTarget(TEMP, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
      this.renderTarget = mc.gameRenderer.mainRenderTarget();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void render(float var1, float var2, float var3, float var4, float var5, Vector4f var6, Vector4i var7) {
      if (!this.isVisible(var1, var2, var3, var4) && !this.hasVisibleColor(var7)) {
         TextureTarget var8 = this.supplier.get();
         if (var8.width != this.renderTarget.width || var8.height != this.renderTarget.height) {
            var8.resize(this.renderTarget.width, this.renderTarget.height);
         }

         this.encoder.copyTextureToTexture(this.renderTarget.getColorTexture(), var8.getColorTexture(), 0, 0, 0, 0, 0, this.renderTarget.width, this.renderTarget.height);
         BufferBuilderPool var9 = BufferBuilderPool.getPooledBufferBuilder();
         BufferBuilder var10 = var9.createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addGuiVertex(var10, var1, var2, var3, var4);
         RenderPass var11 = this.encoder.createRenderPass(() -> BLURPASS, this.renderTarget.getColorTextureView(), Optional.empty());
         var11.bindTexture(SAMPLER02, var8.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         RenderSystem.bindDefaultUniforms(var11);
         MemoryStack var15 = MemoryStack.stackPush();

         try {
            ByteBuffer var16 = Std140Builder.onStack(var15, 32).putVec4(var6).putVec2(var4, var3).putFloat(TEXT_1).putFloat(var5).get();
            GpuBufferSlice var12 = this.uploadQuad(new Vector4f(var1, var2, var3, var4), var15);
            GpuBufferSlice var13 = GpuBufferSlices.uploadUniformBuffer(var16);
            GpuBufferSlice var14 = this.buildColorUniform(var15, var7);
            var11.setUniform(FORMS2, var13);
            var11.setUniform(COLORS2, var14);
            var11.setUniform(SCISSORS2, var12);
         } catch (Throwable var19) {
            if (var15 != null) {
               try {
                  var15.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var15 != null) {
            var15.close();
         }

         this.drawMesh(var10, var11, this.pipeline);
      }
   }
}
