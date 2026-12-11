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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public class TextureRenderPipeline implements MinecraftAccess, GuiRenderable {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String DIMASIK_TEXTURE = "dimasik/texture";
   private static final String TEXTURE = "texture";
   private static final String TEXTURE2 = "texture";
   private static final String FORMS = "Forms";
   private static final String COLORS = "Colors";
   private static final String SCISSORS = "Scissors";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER02 = "Sampler0";
   private static final float TEXT_1 = 1.5F;
   private static final String FORMS2 = "Forms";
   private static final String COLORS2 = "Colors";
   private static final String SCISSORS2 = "Scissors";
   private static final float TEXT_2 = -1.0F;
   private static final String TEXTUREPASS = "texturePass";

   public void drawTexture(float var1, float var2, float var3, float var4, Vector4f var5, Vector4f var6, Vector4i var7, Identifier var8, FilterMode var9) {
      if (!this.isVisible(var1, var2, var3, var4) && !this.hasVisibleColor(var7)) {
         BufferBuilderPool var10 = BufferBuilderPool.getPooledBufferBuilder();
         BufferBuilder var11 = var10.createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
         this.addQuad(var11, var1, var2, var3, var4, var6);
         AbstractTexture var12 = TextureCache.getTexture(var8);
         RenderPass var13 = this.encoder.createRenderPass(() -> TEXTUREPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var13);
         var13.bindTexture(SAMPLER02, var12.getTextureView(), var9 != null ? RenderSystem.getSamplerCache().getClampToEdge(var9) : var12.getSampler());
         MemoryStack var17 = MemoryStack.stackPush();

         try {
            float var18 = TEXT_1;
            if (var5.x == 0.0F && var5.y == 0.0F && var5.z == 0.0F && var5.w == 0.0F) {
               var18 = 0.0F;
            }

            ByteBuffer var19 = Std140Builder.onStack(var17, 32).putVec4(var5).putVec2(var4, var3).putFloat(var18).get();
            GpuBufferSlice var14 = this.uploadQuad(new Vector4f(var1, var2, var3, var4), var17);
            GpuBufferSlice var15 = GpuBufferSlices.uploadUniformBuffer(var19);
            GpuBufferSlice var16 = this.buildColorUniform(var17, var7);
            var13.setUniform(FORMS2, var15);
            var13.setUniform(COLORS2, var16);
            var13.setUniform(SCISSORS2, var14);
         } catch (Throwable var21) {
            if (var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (var17 != null) {
            var17.close();
         }

         this.drawMesh(var11, var13, this.pipeline);
      }
   }

   public void drawTexture(float var1, float var2, float var3, float var4, Vector4f var5, Vector4f var6, Vector4i var7, Identifier var8) {
      this.drawTexture(var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public TextureRenderPipeline() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_TEXTURE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TEXTURE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TEXTURE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(FORMS, UniformType.UNIFORM_BUFFER)
         .withUniform(COLORS, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(SAMPLER0)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void addQuad(BufferBuilder var1, float var2, float var3, float var4, float var5, Vector4f var6) {
      float var7 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var4;
      float var8 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var5;
      float var9 = TEXT_2 + var2 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var10 = 1.0F - var3 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var8;
      var1.addVertex(RenderContext.getMatrix(), var9, var10, 0.0F).setUv(var6.x, var6.y + var6.w);
      var1.addVertex(RenderContext.getMatrix(), var9 + var7, var10, 0.0F).setUv(var6.x + var6.z, var6.y + var6.w);
      var1.addVertex(RenderContext.getMatrix(), var9 + var7, var10 + var8, 0.0F).setUv(var6.x + var6.z, var6.y);
      var1.addVertex(RenderContext.getMatrix(), var9, var10 + var8, 0.0F).setUv(var6.x, var6.y);
   }

   public void precompile(ShaderSource var1) {
      RenderSystem.getDevice().precompilePipeline(this.pipeline, var1);
   }
}
