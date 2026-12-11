package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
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
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.function.Consumer;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class ViewModelTargets {
   public static final ViewModelTargets viewModelTargets = new ViewModelTargets();
   private static final RenderPipeline pipeline = PipelineBuilder.create()
      .withLocation(ViewModelTargets.DIMASIK_VIEW_MODEL)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(ViewModelTargets.HANDS_FULLSCREEN))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(ViewModelTargets.VIEW_MODEL_EDITOR3))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(ViewModelTargets.VIEWMODELEDITOR2, UniformType.UNIFORM_BUFFER)
      .withSampler(ViewModelTargets.HANDSAMPLER2)
      .withSampler(ViewModelTargets.ITEMSAMPLER2)
      .withSampler(ViewModelTargets.HANDDEPTHSAMPLER2)
      .withSampler(ViewModelTargets.ITEMDEPTHSAMPLER2)
      .build2();
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private GpuBuffer buffer;
   private GpuBuffer buffer2;
   private boolean enabled;
   private boolean enabled2;
   private static final String VIEW_MODEL_EDITOR = "view-model-editor-hands";
   private static final String VIEW_MODEL_EDITOR2 = "view-model-editor-items";
   private static final float TEXT_1 = 255.0F;
   private static final float TEXT_2 = 255.0F;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 255.0F;
   private static final String HANDSAMPLER = "HandSampler";
   private static final String ITEMSAMPLER = "ItemSampler";
   private static final String HANDDEPTHSAMPLER = "HandDepthSampler";
   private static final String ITEMDEPTHSAMPLER = "ItemDepthSampler";
   private static final String VIEWMODELEDITOR = "ViewModelEditor";
   private static final String VIEWMODELEDITORHITREADBACK = "viewModelEditorHitReadback";
   private static final String VIEWMODELEDITORCOMPOSITE = "viewModelEditorComposite";
   private static final String VIEWMODELEDITORUNIFORMS = "viewModelEditorUniforms";
   private static final String DIMASIK_VIEW_MODEL = "dimasik/view_model_editor";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String VIEW_MODEL_EDITOR3 = "view_model_editor";
   private static final String VIEWMODELEDITOR2 = "ViewModelEditor";
   private static final String HANDSAMPLER2 = "HandSampler";
   private static final String ITEMSAMPLER2 = "ItemSampler";
   private static final String HANDDEPTHSAMPLER2 = "HandDepthSampler";
   private static final String ITEMDEPTHSAMPLER2 = "ItemDepthSampler";

   public RenderTarget clearTarget() {
      RenderSystem.getDevice()
         .createCommandEncoder()
         .clearColorAndDepthTextures(this.textureTarget2.getColorTexture(), new Vector4f(0.0F), this.textureTarget2.getDepthTexture(), 0.0);
      return this.textureTarget2;
   }

   private ViewModelTargets() {
   }

   public RenderTarget clearAndGet() {
      RenderSystem.getDevice()
         .createCommandEncoder()
         .clearColorAndDepthTextures(this.textureTarget.getColorTexture(), new Vector4f(0.0F), this.textureTarget.getDepthTexture(), 0.0);
      return this.textureTarget;
   }

   public void destroy() {
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      if (this.textureTarget2 != null) {
         this.textureTarget2.destroyBuffers();
         this.textureTarget2 = null;
      }

      if (this.buffer != null) {
         this.buffer.close();
      }

      if (this.buffer2 != null) {
         this.buffer2.close();
      }

      this.buffer = null;
      this.buffer2 = null;
      this.enabled = false;
      this.enabled2 = false;
   }

   private GpuBuffer updateBuffer(TextureTarget var1, GpuBuffer var2, int var3, int var4, Consumer<Boolean> var5, Runnable var6) {
      if (var1 != null && var1.getColorTexture() != null) {
         int var7 = var1.width;
         int var8 = var1.height;
         int var9 = Math.clamp(var3 - 2, 0, Math.max(0, var7 - 1));
         int var10 = Math.clamp(var4 - 2, 0, Math.max(0, var8 - 1));
         int var11 = Math.min(5, var7 - var9);
         int var12 = Math.min(5, var8 - var10);
         int var13 = var1.getColorTexture().getFormat().blockSize();
         long var14 = (long)var7 * var8 * var13;
         if (var2 == null || var2.size() < var14) {
            if (var2 != null) {
               var2.close();
            }

            var2 = RenderSystem.getDevice().createBuffer(() -> VIEWMODELEDITORHITREADBACK, 9, var14);
         }

         GpuBuffer var16 = var2;
         CommandEncoder var17 = RenderSystem.getDevice().createCommandEncoder();
         RenderSystem.getDevice().createCommandEncoder().copyTextureToBuffer(var1.getColorTexture(), var16, 0L, () -> {
            boolean var6x = false;

            try {
               MappedView var7x = var16.slice().map(true, false);

               try {
                  ByteBuffer var8x = var7x.data();
                  int var9x = var11 * var12;

                  for (int var10x = 0; var10x < var9x; var10x++) {
                     int var11x = var10x * var13;

                     for (int var12x = 0; var12x < var13; var12x++) {
                        if (var8x.get(var11x + var12x) != 0) {
                           var6x = true;
                           break;
                        }
                     }

                     if (var6x) {
                        break;
                     }
                  }
               } catch (Throwable var18) {
                  if (var7x != null) {
                     try {
                        var7x.close();
                     } catch (Throwable var17x) {
                        var18.addSuppressed(var17x);
                     }
                  }

                  throw var18;
               }

               if (var7x != null) {
                  var7x.close();
               }
            } finally {
               var6.run();
            }

            var5.accept(var6x);
         }, 0, var9, var10, var11, var12);
         return var2;
      } else {
         var6.run();
         return var2;
      }
   }

   public void renderTarget(int var1, int var2, Consumer<Boolean> var3) {
      if (!this.enabled) {
         this.enabled = true;
         this.buffer = this.updateBuffer(this.textureTarget, this.buffer, var1, var2, var3, () -> this.enabled = false);
      }
   }

   public void ensureTargets(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(VIEW_MODEL_EDITOR, var1, var2, true, GpuFormat.RGBA8_UNORM);
         this.textureTarget2 = new TextureTarget(VIEW_MODEL_EDITOR2, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
         this.textureTarget2.resize(var1, var2);
      }
   }

   public void render(RenderTarget var1, float var2, float var3, float var4, float var5, Vector2f var6, Vector2f var7, int var8) {
      if (this.textureTarget != null
         && this.textureTarget2 != null
         && var1 != null
         && this.textureTarget.getColorTextureView() != null
         && this.textureTarget2.getColorTextureView() != null
         && this.textureTarget.getDepthTextureView() != null
         && this.textureTarget2.getDepthTextureView() != null
         && var1.getColorTextureView() != null) {
         CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
         MemoryStack var10 = MemoryStack.stackPush();

         try {
            ByteBuffer var11 = Std140Builder.onStack(var10, 48)
               .putVec4(var2, var3, var4, var5)
               .putVec4(var6.x, var6.y, var7.x, var7.y)
               .putVec4(
                  ColorHelper.getRed(var8) / TEXT_1,
                  ColorHelper.getGreen(var8) / TEXT_2,
                  ColorHelper.getBlue(var8) / TEXT_3,
                  ColorHelper.getAlpha(var8) / TEXT_4
               )
               .get();
            GpuBuffer var12 = RenderSystem.getDevice().createBuffer(() -> VIEWMODELEDITORUNIFORMS, 128, var11);

            try {
               RenderPass var13 = var9.createRenderPass(() -> VIEWMODELEDITORCOMPOSITE, var1.getColorTextureView(), Optional.empty());

               try {
                  var13.setPipeline(pipeline);
                  var13.bindTexture(HANDSAMPLER, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var13.bindTexture(ITEMSAMPLER, this.textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var13.bindTexture(HANDDEPTHSAMPLER, this.textureTarget.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var13.bindTexture(ITEMDEPTHSAMPLER, this.textureTarget2.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var13.setUniform(VIEWMODELEDITOR, var12);
                  var13.draw(3, 1, 0, 0);
               } catch (Throwable var19) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var18) {
                        var19.addSuppressed(var18);
                     }
                  }

                  throw var19;
               }

               if (var13 != null) {
                  var13.close();
               }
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
         } catch (Throwable var21) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var16) {
                  var21.addSuppressed(var16);
               }
            }

            throw var21;
         }

         if (var10 != null) {
            var10.close();
         }
      }
   }

   public void ensureTarget(int var1, int var2, Consumer<Boolean> var3) {
      if (!this.enabled2) {
         this.enabled2 = true;
         this.buffer2 = this.updateBuffer(this.textureTarget2, this.buffer2, var1, var2, var3, () -> this.enabled2 = false);
      }
   }
}
