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
import com.mojang.blaze3d.vertex.MeshData;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class FontRenderer implements GuiRenderable, MinecraftAccess {
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final CommandEncoder encoder;
   private static final String DIMASIK_FONT = "dimasik/font";
   private static final String FONT2 = "font";
   private static final String FONT3 = "font";
   private static final String PARAMS2 = "Params";
   private static final String SCISSORS2 = "Scissors";
   private static final String SAMPLER02 = "Sampler0";
   private static final String DIMASIK_LOADING_LOGO = "dimasik/loading_logo";
   private static final String LOADING_LOGO = "loading_logo";
   private static final String LOADING_LOGO2 = "loading_logo";
   private static final String LOGOPARAMS = "LogoParams";
   private static final String SAMPLER03 = "Sampler0";
   private static final String SAMPLER04 = "Sampler0";
   private static final String LOGOPARAMS2 = "LogoParams";
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 1.25F;
   private static final float TEXT_4 = 1.25F;
   private static final float TEXT_5 = 1.25F;
   private static final String SAMPLER05 = "Sampler0";
   private static final String PARAMS3 = "Params";
   private static final String SCISSORS3 = "Scissors";
   private static final int TEXT_6 = 16777215;
   private static final float TEXT_7 = 1.25F;
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 0.15F;
   private static final float TEXT_10 = 1.25F;
   private static final float TEXT_11 = -1.0F;
   private static final float TEXT_12 = -1.0F;
   private static final float TEXT_13 = 0.8660254F;
   private static final float TEXT_14 = -0.5F;
   private static final String SAMPLER06 = "Sampler0";
   private static final String PARAMS4 = "Params";
   private static final String SCISSORS4 = "Scissors";
   private static final String SHINE2 = "Shine";
   private static final float TEXT_15 = 1.25F;
   private static final float TEXT_16 = 0.5F;
   private static final String SAMPLER07 = "Sampler0";
   private static final float TEXT_17 = 0.15F;
   private static final float TEXT_18 = 1.25F;
   private static final String PARAMS5 = "Params";
   private static final String SCISSORS5 = "Scissors";
   private static final float TEXT_19 = -1.0F;
   private static final String FONTPASS = "fontPass";
   private static final String SHINYTEXT = "shinyText";
   private static final String FONT_TEXT_PASS = "font_text_pass";
   private static final String LOADING_LOGO_PASS = "loading_logo_pass";

   @Override
   public GpuBufferSlice uploadQuad(Vector4f var1, MemoryStack var2) {
      Vector4f var3 = RenderContext.getColor();
      float var4 = var1.x;
      float var5 = var1.y;
      float var6 = var1.x + var1.z;
      float var7 = var1.y + var1.w;
      float var8 = var3.x;
      float var9 = var3.y;
      float var10 = var3.x + var3.z;
      float var11 = var3.y + var3.w;
      float var12 = Math.max(var4, var8);
      float var13 = Math.max(var5, var9);
      float var14 = Math.min(var6, var10);
      float var15 = Math.min(var7, var11);
      float var16 = var12;
      float var17 = var13;
      float var18 = var14 - var12;
      float var19 = var15 - var13;
      float var20 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var18;
      float var21 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var19;
      float var22 = TEXT_19 + var16 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var23 = 1.0F - var17 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var21;
      Vector3f var24 = RenderContext.getMatrix().transformPosition(var22, var23, 0.0F, new Vector3f());
      Vector3f var25 = RenderContext.getMatrix().transformPosition(var22 + var20, var23 + var21, 0.0F, new Vector3f());
      Vector4f var26 = new Vector4f(var24.x, var24.y, var25.x, var25.y);
      ByteBuffer var27 = Std140Builder.onStack(var2, 32)
         .putVec4(new Vector4f(var26))
         .putVec2(new Vector2f(mc.getWindow().getScreenWidth(), mc.getWindow().getScreenHeight()))
         .putFloat(RenderContext.getEnabled() ? 1.0F : 0.0F)
         .get();
      return GpuBufferSlices.uploadUniformBuffer(var27);
   }

   public void drawGlyph(OutgoingPacket var1, int var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10) {
      Vector4f var11 = var1.getBitmapFont().getGlyphUv(var2);
      if (var11 != null && ColorHelper.toVector4f(var6).w != 0.0F) {
         BufferBuilder var12 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         var1.getBitmapFont().drawString(var12, Character.toString(var2), var5, 0.0F, 0.0F, var3, var4 + var1.getBitmapFont().getMsdfFontMetrics().getBaselineHeight() * var5, var6);
         GpuBufferSlice var13 = null;
         RenderPass var14 = null;

         try {
            MemoryStack var15 = MemoryStack.stackPush();

            try {
               Vector4f var16 = ColorHelper.toVector4f(var7);
               ByteBuffer var17 = Std140Builder.onStack(var15, 48)
                  .putVec4(var11)
                  .putVec4(
                     new Vector4f(var1.getBitmapFont().getMsdfMetrics().getRange(), Mth.clamp(var8, 0.0F, 1.0F), Mth.clamp(var9, 0.0F, 1.0F), Mth.clamp(var10, 0.0F, 1.0F))
                  )
                  .putVec4(var16)
                  .get();
               var13 = GpuBufferSlices.uploadUniformBuffer(var17);
            } catch (Throwable var23) {
               if (var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }
               }

               throw var23;
            }

            if (var15 != null) {
               var15.close();
            }

            var14 = this.encoder.createRenderPass(() -> LOADING_LOGO_PASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
            RenderSystem.bindDefaultUniforms(var14);
            var14.bindTexture(SAMPLER04, var1.getBitmapFont().getAbstractTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.setUniform(LOGOPARAMS2, var13);
            this.drawMesh(var12, var14, this.pipeline3);
         } finally {
            if (var14 != null) {
               var14.close();
            }
         }
      }
   }

   private void flushBuffer(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         var2.close();
      }
   }

   public void drawTextShadow(OutgoingPacket var1, String var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      if (!var2.isEmpty() && !(var5 <= 0.0F) && ColorHelper.getAlpha(var6) != 0 && !(RenderContext.getValue() <= 0.0F)) {
         float var9 = var1.getBitmapFont().measureWidth(var2, var5, 0.0F, 1.0F);
         if (!(var9 <= 0.0F) && !this.isVisible(var3, var4, var9, var5 * TEXT_7)) {
            RenderPipeline var10 = FontRenderer.ShinyTextPipeline.pipeline;
            MemoryStack var14 = MemoryStack.stackPush();

            GpuBufferSlice var11;
            GpuBufferSlice var12;
            GpuBufferSlice var13;
            try {
               var11 = GpuBufferSlices.uploadUniformBuffer(
                  Std140Builder.onStack(var14, 16).putFloat(var1.getBitmapFont().getMsdfMetrics().getRange()).putFloat(0.0F).putFloat(TEXT_8).get()
               );
               var12 = this.uploadQuad(new Vector4f(var3, var4, var9 + var5 * TEXT_9, var5 * TEXT_10), var14);
               float var15 = mc.getWindow().getScreenWidth();
               float var16 = mc.getWindow().getScreenHeight();
               Vector3f var17 = RenderContext.getMatrix()
                  .transformPosition(TEXT_11 + var3 * 2.0F / var15, 1.0F - var4 * 2.0F / var16, 0.0F, new Vector3f());
               Vector3f var18 = RenderContext.getMatrix()
                  .transformPosition(TEXT_12 + (var3 + var9) * 2.0F / var15, 1.0F - (var4 + var5) * 2.0F / var16, 0.0F, new Vector3f());
               var13 = GpuBufferSlices.uploadUniformBuffer(
                  Std140Builder.onStack(var14, 48)
                     .putVec4(new Vector4f(var17.x, var17.y, var18.x - var17.x, var18.y - var17.y))
                     .putVec4(new Vector4f(Mth.clamp(var8, 0.0F, 1.0F), var5 / var9, TEXT_13, TEXT_14))
                     .putVec4(ColorHelper.toVector4f(var7))
                     .get()
               );
            } catch (Throwable var22) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var20) {
                     var22.addSuppressed(var20);
                  }
               }

               throw var22;
            }

            if (var14 != null) {
               var14.close();
            }

            BufferBuilder var23 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            var1.getBitmapFont().drawString(var23, var2, var5, 0.0F, 0.0F, var3, var4 + var1.getBitmapFont().getMsdfFontMetrics().getBaselineHeight() * var5, var6);
            RenderPass var24 = this.encoder.createRenderPass(() -> SHINYTEXT, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());

            try {
               RenderSystem.bindDefaultUniforms(var24);
               var24.bindTexture(SAMPLER06, var1.getBitmapFont().getAbstractTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var24.setUniform(PARAMS4, var11);
               var24.setUniform(SCISSORS4, var12);
               var24.setUniform(SHINE2, var13);
               this.drawMesh(var23, var24, var10);
            } catch (Throwable var21) {
               if (var24 != null) {
                  try {
                     var24.close();
                  } catch (Throwable var19) {
                     var21.addSuppressed(var19);
                  }
               }

               throw var21;
            }

            if (var24 != null) {
               var24.close();
            }
         }
      }
   }

   public void drawText(OutgoingPacket var1, @NotNull Component var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      if (!this.isVisible(var3, var4, var1.getBitmapFont().getTextWidth(var2.getString(), var5, 0.0F), var5 * TEXT_3) || ColorHelper.toVector4f(var6).w != 0.0F) {
         BufferBuilder var10 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         float var11 = var4 + var1.getBitmapFont().getMsdfFontMetrics().getBaselineHeight() * var5;
         float[] var12 = new float[]{var3};
         int var13 = var6 >>> 24;
         var2.visit((var10x, var11x) -> {
            if (!var11x.isEmpty()) {
               int var12x = var10x.getColor() == null ? var6 : this.packColor(var10x.getColor().getValue(), var13);
               var12[0] = this.drawText(var1, var10, var11x, var12[0], var11, var5, var7, var9, var12x, var13);
            }

            return Optional.empty();
         }, Style.EMPTY);
         float var14 = var12[0] - var3;
         if (!(var14 <= 0.0F) && !this.isVisible(var3, var4, var14, var5 * TEXT_4)) {
            GpuBufferSlice var15 = null;
            GpuBufferSlice var16 = null;
            RenderPass var17 = null;

            try {
               MemoryStack var18 = MemoryStack.stackPush();

               try {
                  ByteBuffer var19 = Std140Builder.onStack(var18, 16).putFloat(var1.getBitmapFont().getMsdfMetrics().getRange()).putFloat(var7).putFloat(var8).get();
                  var15 = GpuBufferSlices.uploadUniformBuffer(var19);
                  var16 = this.uploadQuad(new Vector4f(var3, var4, var14, var5 * TEXT_5), var18);
               } catch (Throwable var26) {
                  if (var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var25) {
                        var26.addSuppressed(var25);
                     }
                  }

                  throw var26;
               }

               if (var18 != null) {
                  var18.close();
               }

               var17 = this.encoder.createRenderPass(() -> FONT_TEXT_PASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
               RenderSystem.bindDefaultUniforms(var17);
               var17.bindTexture(SAMPLER05, var1.getBitmapFont().getAbstractTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var17.setUniform(PARAMS3, var15);
               var17.setUniform(SCISSORS3, var16);
               this.drawMesh(var10, var17, this.pipeline2);
            } finally {
               if (var17 != null) {
                  var17.close();
               }
            }
         } else {
            this.flushBuffer(var10);
         }
      }
   }

   public void precompilePipelines(ShaderSource var1) {
      RenderSystem.getDevice().precompilePipeline(this.pipeline2, var1);
      RenderSystem.getDevice().precompilePipeline(this.pipeline3, var1);
   }

   public void drawText(OutgoingPacket var1, @NotNull String var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      if (!var2.isEmpty()
         && !this.isVisible(var3, var4, var1.getBitmapFont().measureWidth(var2, var5, 0.0F, var9), var5 * TEXT_15)
         && ColorHelper.toVector4f(var6).w != 0.0F) {
         BufferBuilder var10 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         var1.getBitmapFont().drawString(var10, var2, var5, var7 * TEXT_16 * var5, 0.0F, var3, var4 + var1.getBitmapFont().getMsdfFontMetrics().getBaselineHeight() * var5, var6);
         RenderPass var11 = this.encoder.createRenderPass(() -> FONTPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var11);
         var11.bindTexture(SAMPLER07, var1.getBitmapFont().getAbstractTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         MemoryStack var14 = MemoryStack.stackPush();

         try {
            ByteBuffer var15 = Std140Builder.onStack(var14, 16).putFloat(var1.getBitmapFont().getMsdfMetrics().getRange()).putFloat(var7).putFloat(var8).get();
            GpuBufferSlice var12 = GpuBufferSlices.uploadUniformBuffer(var15);
            float var16 = var1.getBitmapFont().measureWidth(var2, var5, 0.0F, var9);
            float var17 = var5 * TEXT_17;
            GpuBufferSlice var13 = this.uploadQuad(new Vector4f(var3, var4, var16 + var17, var5 * TEXT_18), var14);
            var11.setUniform(PARAMS5, var12);
            var11.setUniform(SCISSORS5, var13);
         } catch (Throwable var19) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var14 != null) {
            var14.close();
         }

         this.drawMesh(var10, var11, this.pipeline2);
         var11.close();
      }
   }

   private float drawString(OutgoingPacket var1, BufferBuilder var2, String var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      if (var3.isEmpty()) {
         return var4;
      }

      var1.getBitmapFont().drawString(var2, var3, var6, var7, 0.0F, var4, var5, var9);
      return var4 + var1.getBitmapFont().measureWidth(var3, var6, 0.0F, var8);
   }

   public FontRenderer() {
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_FONT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FONT2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FONT3))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(PARAMS2, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS2, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(SAMPLER02)
         .build2();
      this.pipeline3 = PipelineBuilder.create()
         .withLocation(DIMASIK_LOADING_LOGO)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(LOADING_LOGO))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(LOADING_LOGO2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(LOGOPARAMS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(SAMPLER03)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   private float drawText(
      OutgoingPacket var1, BufferBuilder var2, String var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10
   ) {
      int var11 = var9;
      int var12 = 0;

      for (int var13 = 0; var13 < var3.length() - 1; var13++) {
         if (var3.charAt(var13) == 167) {
            if (var12 < var13) {
               var4 = this.drawString(var1, var2, var3.substring(var12, var13), var4, var5, var6, var7, var8, var11);
            }

            ChatFormatting var14 = ChatFormatting.getByCode(Character.toLowerCase(var3.charAt(var13 + 1)));
            if (var14 != null) {
               if (TextColor.fromLegacyFormat(var14) != null) {
                  Integer var15 = TextColor.fromLegacyFormat(var14).getValue();
                  if (var15 != null) {
                     var11 = this.packColor(var15, var10);
                  }
               } else if (var14 == ChatFormatting.RESET) {
                  var11 = var9;
               }
            }

            var12 = ++var13 + 1;
         }
      }

      if (var12 < var3.length()) {
         var4 = this.drawString(var1, var2, var12 == 0 ? var3 : var3.substring(var12), var4, var5, var6, var7, var8, var11);
      }

      return var4;
   }

   public void drawText(OutgoingPacket var1, @NotNull String var2, float var3, float var4, int var5, int var6) {
      this.drawText(var1, var2, var3, var4, var5, var6, 0.0F, TEXT_1, 1.0F);
   }

   public void drawText(OutgoingPacket var1, @NotNull Component var2, float var3, float var4, int var5, int var6) {
      this.drawText(var1, var2, var3, var4, var5, var6, 0.0F, TEXT_2, 1.0F);
   }

   private int packColor(int var1, int var2) {
      return var2 << 24 | var1 & TEXT_6;
   }

   private static final class ShinyTextPipeline {
      public static final RenderPipeline pipeline = PipelineBuilder.create()
         .withLocation(FontRenderer.ShinyTextPipeline.DIMASIK_SHINY_TEXT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FontRenderer.ShinyTextPipeline.FONT))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FontRenderer.ShinyTextPipeline.SHINY_TEXT))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(FontRenderer.ShinyTextPipeline.PARAMS, UniformType.UNIFORM_BUFFER)
         .withUniform(FontRenderer.ShinyTextPipeline.SCISSORS, UniformType.UNIFORM_BUFFER)
         .withUniform(FontRenderer.ShinyTextPipeline.SHINE, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(FontRenderer.ShinyTextPipeline.SAMPLER0)
         .build2();
      public static final String DIMASIK_SHINY_TEXT = "dimasik/shiny_text";
      public static final String FONT = "font";
      public static final String SHINY_TEXT = "shiny_text";
      public static final String PARAMS = "Params";
      public static final String SCISSORS = "Scissors";
      public static final String SHINE = "Shine";
      public static final String SAMPLER0 = "Sampler0";

      public ShinyTextPipeline() {
      }
   }
}
