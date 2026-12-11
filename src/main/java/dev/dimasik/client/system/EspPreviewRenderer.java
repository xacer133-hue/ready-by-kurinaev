package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.gui.pip.GuiEntityRenderState;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class EspPreviewRenderer {
   private static final Map<EntityRenderState, EspPreviewRenderer.EspPreviewDraw> map = new IdentityHashMap<>();
   private static final RenderPipeline pipeline = PipelineBuilder.create()
      .withLocation(EspPreviewRenderer.DIMASIK_ENTITY_ESP1)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EspPreviewRenderer.HANDS_FULLSCREEN))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EspPreviewRenderer.GUI_PREVIEW_FADE))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EspPreviewRenderer.PREVIEWFADE2, UniformType.UNIFORM_BUFFER)
      .withSampler(EspPreviewRenderer.INSAMPLER2)
      .build2();
   private static TextureTarget textureTarget;
   private static final float TEXT_1 = -1.0F;
   private static final float TEXT_2 = 0.001F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_4 = 0.5F;
   private static final float TEXT_5 = 0.001F;
   private static final String INSAMPLER = "InSampler";
   private static final String PREVIEWFADE = "PreviewFade";
   private static final String ENTITY_ESP1_GUI = "entity-esp1-gui-preview-fade";
   private static final String ENTITYESP1GUIPREVIEWFADE = "entityEsp1GuiPreviewFade";
   private static final String ENTITYESP1GUIPREVIEWFADEUNIFORMS = "entityEsp1GuiPreviewFadeUniforms";
   private static final String DIMASIK_ENTITY_ESP1 = "dimasik/entity_esp1_gui_preview_fade";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String GUI_PREVIEW_FADE = "gui_preview_fade";
   private static final String PREVIEWFADE2 = "PreviewFade";
   private static final String INSAMPLER2 = "InSampler";

   public static void putPreview(EntityRenderState var0, float var1) {
      map.put(var0, new EspPreviewRenderer.EspPreviewDraw(Math.clamp(var1, 0.0F, 1.0F), null, null));
   }

   public static void submitPreview(EntityRenderState var0, float var1, EntityEspSurfaceRenderer var2, EntityEspStyle var3) {
      map.put(var0, new EspPreviewRenderer.EspPreviewDraw(Math.clamp(var1, 0.0F, 1.0F), var2, var3));
   }

   private EspPreviewRenderer() {
   }

   public static GpuTextureView renderPreview(GuiEntityRenderState var0, GpuTexture var1, GpuTextureView var2, GpuTextureView var3, Matrix4f var4, int var5) {
      EspPreviewRenderer.EspPreviewDraw var6 = map.remove(var0.renderState());
      if (var6 != null && var1 != null && var2 != null) {
         int var7 = var1.getWidth(0);
         int var8 = var1.getHeight(0);
         if (var7 > 0 && var8 > 0) {
            GpuTextureView var9 = var2;
            if (var6.renderer() != null && var6.settings() != null) {
               float var10 = Math.max(TEXT_2, var0.scale() * var5);
               Matrix4f var11 = new Matrix4f(RenderSystem.getModelViewStack())
                  .translate(var7 * TEXT_3, var8 * TEXT_4, 0.0F)
                  .scale(var10, var10, -var10)
                  .translate(var0.translation())
                  .rotate(var0.rotation());
               Matrix4f var12 = new Matrix4f(var4).mul(var11).invert();
               GpuTextureView var13 = var6.renderer()
                  .renderSurface(var9, var7, var8, var6.settings(), var3, var12, Math.max(TEXT_5, var0.renderState().boundingBoxHeight));
               if (var13 != null) {
                  var9 = var13;
               }
            }

            return var9;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void resizeTarget(int var0, int var1) {
      if (textureTarget == null) {
         textureTarget = new TextureTarget(ENTITY_ESP1_GUI, var0, var1, false, GpuFormat.RGBA8_UNORM);
      } else if (textureTarget.width != var0 || textureTarget.height != var1) {
         textureTarget.resize(var0, var1);
      }
   }

   public static float getAlpha(EntityRenderState var0) {
      EspPreviewRenderer.EspPreviewDraw var1 = map.get(var0);
      return var1 == null ? TEXT_1 : var1.alpha();
   }

   public static void removeState(EntityRenderState var0) {
      map.remove(var0);
   }

   private static GpuTextureView render(GpuTextureView var0, int var1, int var2, float var3) {
      resizeTarget(var1, var2);
      GpuBuffer var4 = null;

      GpuTextureView var22;
      try {
         MemoryStack var5 = MemoryStack.stackPush();

         try {
            ByteBuffer var6 = Std140Builder.onStack(var5, 16).putVec4(var3, 0.0F, 0.0F, 0.0F).get();
            var4 = RenderSystem.getDevice().createBuffer(() -> ENTITYESP1GUIPREVIEWFADEUNIFORMS, 128, var6);
            CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var8 = var7.createRenderPass(() -> ENTITYESP1GUIPREVIEWFADE, textureTarget.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

            try {
               var8.setPipeline(pipeline);
               var8.bindTexture(INSAMPLER, var0, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var8.setUniform(PREVIEWFADE, var4);
               var8.draw(3, 1, 0, 0);
            } catch (Throwable var19) {
               if (var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }
               }

               throw var19;
            }

            if (var8 != null) {
               var8.close();
            }

            var22 = textureTarget.getColorTextureView();
         } catch (Throwable var20) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var17) {
                  var20.addSuppressed(var17);
               }
            }

            throw var20;
         }

         if (var5 != null) {
            var5.close();
         }
      } finally {
         if (var4 != null) {
            var4.close();
         }
      }

      return var22;
   }

   public static GpuTextureView processTexture(GpuTexture var0, GpuTextureView var1, float var2) {
      if (var0 != null && var1 != null) {
         int var3 = var0.getWidth(0);
         int var4 = var0.getHeight(0);
         return var3 > 0 && var4 > 0 ? render(var1, var3, var4, var2) : null;
      } else {
         return null;
      }
   }

   private record EspPreviewDraw(float alpha, EntityEspSurfaceRenderer renderer, EntityEspStyle settings) {
   }
}
