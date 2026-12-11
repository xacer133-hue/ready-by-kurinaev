package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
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
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public final class ClickGuiBackground implements MinecraftAccess, GuiRenderable {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(ClickGuiBackground.NIGHTIX_BACKGROUND);
   private static final Identifier identifier2 = IdentifierFactory.getImageIdentifier(ClickGuiBackground.NIGHTIX_CIRCLES_EFFECT);
   private static final Identifier identifier3 = IdentifierFactory.getImageIdentifier(ClickGuiBackground.NIGHTIX_TOP_GLOW);
   private final long time = System.nanoTime();
   private final RenderPipeline pipeline;
   private static final String DIMASIK_CLICK_GUI = "dimasik/click_gui_background";
   private static final String CLICK_GUI_BACKGROUND = "click_gui_background";
   private static final String CLICK_GUI_BACKGROUND2 = "click_gui_background";
   private static final String CLICKGUIBACKGROUND = "ClickGuiBackground";
   private static final float value = 1.0E9F;
   private static final float TEXT_1 = 255.0F;
   private static final float TEXT_2 = 0.82F;
   private static final float TEXT_3 = 0.82F;
   private static final float TEXT_4 = 0.48F;
   private static final float TEXT_5 = 0.48F;
   private static final float TEXT_6 = 20.0F;
   private static final float TEXT_7 = 30.0F;
   private static final float TEXT_8 = 30.0F;
   private static final float TEXT_9 = -30.0F;
   private static final float TEXT_10 = 30.0F;
   private static final String CLICKGUIBACKGROUND2 = "ClickGuiBackground";
   private static final String CLICKGUIBACKGROUNDUNIFORMS = "clickGuiBackgroundUniforms";
   private static final String CLICKGUIBACKGROUNDPASS = "clickGuiBackgroundPass";
   private static final String NIGHTIX_BACKGROUND = "nightix/background";
   private static final String NIGHTIX_CIRCLES_EFFECT = "nightix/circles_effect";
   private static final String NIGHTIX_TOP_GLOW = "nightix/top_glow";

   public ClickGuiBackground() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_CLICK_GUI)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(CLICK_GUI_BACKGROUND))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(CLICK_GUI_BACKGROUND2))
         .withBlend(BlendFunction.TRANSLUCENT)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(CLICKGUIBACKGROUND, UniformType.UNIFORM_BUFFER)
         .build2();
   }

   public void renderBackground(float var1, float var2, float var3, int var4, int var5) {
      float var6 = mc.getWindow().getScreenWidth();
      float var7 = mc.getWindow().getScreenHeight();
      float var8 = (float)(System.nanoTime() - this.time) / value;
      int var9 = ColorHelper.packArgb(255, 255, 255, TEXT_1 * var3);
      int var10 = ColorHelper.withAlpha(var4, var3 * TEXT_2);
      int var11 = ColorHelper.withAlpha(var5, var3 * TEXT_3);
      int var12 = ColorHelper.withAlpha(var4, var3 * TEXT_4);
      int var13 = ColorHelper.withAlpha(var5, var3 * TEXT_5);
      RenderContext.drawRoundedRectColored(0.0F, 0.0F, var6, var7, TEXT_6, 0.0F, var9);
      RenderContext.drawTextureRegion(0.0F, 0.0F, var6, var7, 0.0F, new Vector4i(var10, var11, var11, var10), identifier);
      Vector4i var14 = new Vector4i(var12, var13, var13, var12);
      RenderContext.drawTextureRegion(0.0F, TEXT_7 - TEXT_8 * var3, var6, var7, 0.0F, var14, identifier2);
      RenderContext.drawTextureRegion(0.0F, TEXT_9 + TEXT_10 * var3, var6, var7, 0.0F, var14, identifier3);
      BufferBuilder var15 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
      this.addGuiVertex(var15, 0.0F, 0.0F, var6, var7);
      CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
      RenderPass var17 = var16.createRenderPass(() -> CLICKGUIBACKGROUNDPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
      RenderSystem.bindDefaultUniforms(var17);
      MemoryStack var19 = MemoryStack.stackPush();

      GpuBuffer var18;
      try {
         Vector4f var20 = ColorHelper.toVector4f(var4);
         Vector4f var21 = ColorHelper.toVector4f(var5);
         ByteBuffer var22 = Std140Builder.onStack(var19, 64)
            .putVec4(var6, var7, var8, var3)
            .putVec4(var1, var2, 0.0F, 0.0F)
            .putVec4(var20)
            .putVec4(var21)
            .get();
         var18 = RenderSystem.getDevice().createBuffer(() -> CLICKGUIBACKGROUNDUNIFORMS, 128, var22);
         var17.setUniform(CLICKGUIBACKGROUND2, var18);
      } catch (Throwable var24) {
         if (var19 != null) {
            try {
               var19.close();
            } catch (Throwable var23) {
               var24.addSuppressed(var23);
            }
         }

         throw var24;
      }

      if (var19 != null) {
         var19.close();
      }

      this.drawMesh(var15, var17, this.pipeline);
      var18.close();
   }
}
