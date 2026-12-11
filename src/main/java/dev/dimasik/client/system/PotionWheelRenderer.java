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
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public final class PotionWheelRenderer implements MinecraftAccess, GuiRenderable {
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final CommandEncoder encoder;
   private final Supplier<TextureTarget> supplier;
   private static final String DIMASIK_POTION_WHEEL = "dimasik/potion_wheel";
   private static final String POTION_WHEEL = "potion_wheel";
   private static final String POTION_WHEEL2 = "potion_wheel";
   private static final String WHEEL = "Wheel";
   private static final String COLORS = "Colors";
   private static final String DIMASIK_POTION_WHEEL2 = "dimasik/potion_wheel_blur";
   private static final String POTION_WHEEL3 = "potion_wheel";
   private static final String POTION_WHEEL_BLUR = "potion_wheel_blur";
   private static final String WHEEL2 = "Wheel";
   private static final String COLORS2 = "Colors";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER02 = "Sampler0";
   private static final String WHEEL3 = "Wheel";
   private static final String COLORS3 = "Colors";
   private static final String WHEEL4 = "Wheel";
   private static final String COLORS4 = "Colors";
   private static final String POTIONWHEELPASS = "potionWheelPass";
   private static final String POTIONWHEELBLURPASS = "potionWheelBlurPass";
   private static final String POTION_WHEEL_BLUR2 = "potion_wheel_blur";

   public void renderWheel(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      if (!(var4 <= var3) && !(var4 <= 0.0F)) {
         float var10 = var4 * 2.0F;
         BufferBuilder var11 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addGuiVertex(var11, var1 - var4, var2 - var4, var10, var10);
         RenderPass var12 = this.encoder.createRenderPass(() -> POTIONWHEELPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var12);
         MemoryStack var15 = MemoryStack.stackPush();

         try {
            ByteBuffer var16 = Std140Builder.onStack(var15, 32)
               .putVec2(var10, var10)
               .putFloat(var3)
               .putFloat(var4)
               .putFloat(var5)
               .putFloat(var6)
               .putFloat(var7)
               .putFloat(var8)
               .get();
            GpuBufferSlice var13 = GpuBufferSlices.uploadUniformBuffer(var16);
            GpuBufferSlice var14 = this.buildColorUniform(var15, new Vector4i(var9));
            var12.setUniform(WHEEL4, var13);
            var12.setUniform(COLORS4, var14);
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

         this.drawMesh(var11, var12, this.pipeline);
      }
   }

   public void copyTexture() {
      RenderTarget var1 = mc.gameRenderer.mainRenderTarget();
      TextureTarget var2 = this.supplier.get();
      if (var2.width != var1.width || var2.height != var1.height) {
         var2.resize(var1.width, var1.height);
      }

      this.encoder.copyTextureToTexture(var1.getColorTexture(), var2.getColorTexture(), 0, 0, 0, 0, 0, var1.width, var1.height);
   }

   public PotionWheelRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_POTION_WHEEL)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(POTION_WHEEL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(POTION_WHEEL2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(WHEEL, UniformType.UNIFORM_BUFFER)
         .withUniform(COLORS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_POTION_WHEEL2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(POTION_WHEEL3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(POTION_WHEEL_BLUR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(WHEEL2, UniformType.UNIFORM_BUFFER)
         .withUniform(COLORS2, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(SAMPLER0)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
      this.supplier = Suppliers.memoize(() -> new TextureTarget(POTION_WHEEL_BLUR2, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
   }

   public void renderCircle(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      if (!(var4 <= var3) && !(var4 <= 0.0F)) {
         float var10 = var4 * 2.0F;
         BufferBuilder var11 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addGuiVertex(var11, var1 - var4, var2 - var4, var10, var10);
         RenderPass var12 = this.encoder.createRenderPass(() -> POTIONWHEELBLURPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         var12.bindTexture(SAMPLER02, this.supplier.get().getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         RenderSystem.bindDefaultUniforms(var12);
         MemoryStack var15 = MemoryStack.stackPush();

         try {
            ByteBuffer var16 = Std140Builder.onStack(var15, 32)
               .putVec2(var10, var10)
               .putFloat(var3)
               .putFloat(var4)
               .putFloat(var5)
               .putFloat(var6)
               .putFloat(var7)
               .putFloat(var8)
               .get();
            GpuBufferSlice var13 = GpuBufferSlices.uploadUniformBuffer(var16);
            GpuBufferSlice var14 = this.buildColorUniform(var15, new Vector4i(var9));
            var12.setUniform(WHEEL3, var13);
            var12.setUniform(COLORS3, var14);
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

         this.drawMesh(var11, var12, this.pipeline2);
      }
   }
}
