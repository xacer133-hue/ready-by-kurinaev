package dev.dimasik.client.system;

import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.DimasikClient;
import java.util.ArrayDeque;
import java.util.Deque;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class RenderContext {
   private static Matrix4f matrix = new Matrix4f();
   private static final Matrix4f matrix2 = new Matrix4f();
   private static final Deque<RenderContext.RenderMatrices> deque = new ArrayDeque<>();
   private static Matrix4f matrix3;
   private static boolean enabled = false;
   private static final Vector4f color = new Vector4f();
   private static float value = RenderContext.TEXT_28;
   private static final Deque<Vector4f> deque2 = new ArrayDeque<>();
   private static final Deque<Boolean> deque3 = new ArrayDeque<>();
   private static boolean enabled2;
   private static final float TEXT_1 = 13.0F;
   private static final float TEXT_2 = 13.0F;
   private static final double TEXT_3 = 255.0;
   private static final float TEXT_4 = 13.0F;
   private static final double TEXT_5 = 255.0;
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 16.0F;
   private static final float TEXT_8 = 16.0F;
   private static final double TEXT_9 = 127.0;
   private static final float TEXT_10 = 9.0F;
   private static final float TEXT_11 = 17.0F;
   private static final float TEXT_12 = 17.0F;
   private static final double TEXT_13 = 255.0;
   private static final float TEXT_14 = 2.2F;
   private static final String TEXT_15 = "*";
   private static final String TEXT_16 = "*";
   private static final float TEXT_17 = 0.5F;
   private static final String TEXT_18 = "*";
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 255.0F;
   private static final float TEXT_21 = 255.0F;
   private static final float TEXT_22 = 255.0F;
   private static final float TEXT_23 = 255.0F;
   private static final float TEXT_24 = 0.18F;
   private static final float TEXT_25 = 12.0F;
   private static final float TEXT_26 = -1.0F;
   private static final float TEXT_27 = 255.0F;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";
   private static final float TEXT_28 = 255.0F;

   public static void precompileShaders(ShaderSource var0) {
      getRectRenderer().precompile(var0);
      getFontRenderer().precompilePipelines(var0);
   }

   public static void drawItem(ItemStack var0, float var1, float var2, float var3) {
      drawItem(var0, var1, var2, var3, true);
   }

   public static void drawRoundedRectRadii(float var0, float var1, float var2, float var3, float var4, Vector4f var5, int var6) {
      renderWave(var0, var1, var2, var3, var4, var5, new Vector4i(var6));
   }

   private static ItemStackRenderer getItemStackRenderer() {
      enabled2 = true;
      return RenderContext.ItemStackRendererHolder.renderer3;
   }

   public static void drawTexturedRect(float var0, float var1, float var2, float var3, float var4, int var5, Identifier var6, FilterMode var7) {
      drawTexture(var0, var1, var2, var3, new Vector4f(var4), new Vector4f(1.0F), new Vector4i(var5), var6, var7);
   }

   public static void drawTextureRegion(float var0, float var1, float var2, float var3, float var4, Vector4i var5, Identifier var6) {
      drawTexture(var0, var1, var2, var3, new Vector4f(var4), new Vector4f(1.0F), var5, var6);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      getGlareRenderer().render(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void drawTexture(float var0, float var1, float var2, float var3, float var4, Vector4f var5, int var6, Identifier var7) {
      drawTexture(var0, var1, var2, var3, new Vector4f(var4), var5, new Vector4i(var6), var7);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, float var4, Vector4f var5, int var6) {
      drawRoundedRectInternal(var0, var1, var2, var3, var4, var5, new Vector4i(var6));
   }

   private static TextureRenderPipeline getTexturePipeline() {
      return RenderContext.TexturePipelineHolder.textureRenderPipeline;
   }

   private static FontRenderer getFontRenderer() {
      return RenderContext.FontRendererHolder.renderer;
   }

   public static GpuTextureView getItemTexture(ItemStack var0, float var1) {
      return getItemStackRenderer().renderIcon(var0, var1);
   }

   @Generated
   private RenderContext() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   private static Matrix4f createProjection(float var0, float var1) {
      float var2 = GuiScaleUtil.getGuiScale();
      float var3 = Math.max(1.0F, MinecraftAccess.mc.getWindow().getScreenWidth());
      float var4 = Math.max(1.0F, MinecraftAccess.mc.getWindow().getScreenHeight());
      float var5 = TEXT_26 + var0 * 2.0F / var3;
      float var6 = 1.0F - var1 * 2.0F / var4;
      return new Matrix4f().translate(var5, var6, 0.0F).scale(var2, var2, 1.0F).translate(-var5, -var6, 0.0F);
   }

   @Generated
   public static boolean getEnabled() {
      return enabled;
   }

   public static void drawGradientRect(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, Vector4i var8) {
      drawRoundedRect(var0, var1, var2, var3, new Vector4f(var4, var7, var6, var5), var8);
   }

   public static void setMatrix(Matrix4f var0) {
      Matrix4f var1 = var0 == null ? new Matrix4f() : new Matrix4f(var0);
      matrix = matrix3 == null ? var1 : new Matrix4f(matrix3).mul(var1);
   }

   public static void resetMatrix() {
      reset();
   }

   public static void drawTextureColored(float var0, float var1, float var2, float var3, Vector4f var4, int var5, Identifier var6) {
      drawTexture(var0, var1, var2, var3, var4, new Vector4f(1.0F), new Vector4i(var5), var6);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
      drawRoundedRect(var0, var1, var2, var3, new Vector4f(var4), new Vector4i(var5));
   }

   public static void renderItem(ItemStack var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      getItemStackRenderer().render(var0, var1, var2, var3, var4, var5, var6);
   }

   private static ModuleGlareRenderer getGlareRenderer() {
      return RenderContext.GlareRenderTypeHolder.renderer5;
   }

   public static void drawItem(ItemStack var0, float var1, float var2, float var3, float var4) {
      getItemStackRenderer().renderItem(var0, var1, var2, var3, var4);
   }

   @Generated
   public static float getValue() {
      return value;
   }

   public static void setColor(float var0, float var1, float var2, float var3) {
      enabled = true;
      color.x = var0;
      color.y = var1;
      color.z = var2;
      color.w = var3;
   }

   public static float getTextWidth(OutgoingPacket var0, float var1) {
      return var0.getBitmapFont().getAscender(var1);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      drawRoundedRect(var0, var1, var2, var3, var4, var5, var6, TEXT_25);
   }

   public static void drawGradient(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      drawRoundedRect(var0, var1, var2, var3, new Vector4f(var4, var7, var6, var5), new Vector4i(var8));
   }

   public static float getTextWidth(OutgoingPacket var0, String var1, float var2, float var3) {
      return var0.getBitmapFont().measureWidth(NameProtectFormatter.applyNameProtection(var1), var2, 0.0F, var3);
   }

   public static void drawTextureTinted(float var0, float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, Identifier var7) {
      drawTexture(var0, var1, var2, var3, new Vector4f(var4), var5, var6, var7);
   }

   public static void popState() {
      if (!deque2.isEmpty() && !deque3.isEmpty()) {
         Vector4f var0 = deque2.pop();
         boolean var1 = deque3.pop();
         color.set(var0);
         enabled = var1;
      } else {
         disable();
      }
   }

   public static void drawRoundedTexture(float var0, float var1, float var2, float var3, float var4, Vector4f var5, int var6, Identifier var7, FilterMode var8) {
      drawTexture(var0, var1, var2, var3, new Vector4f(var4), var5, new Vector4i(var6), var7, var8);
   }

   public static void disable() {
      enabled = false;
   }

   public static void popMatrices() {
      if (deque.isEmpty()) {
         matrix3 = null;
         matrix = new Matrix4f();
      } else {
         RenderContext.RenderMatrices var0 = deque.pop();
         matrix = var0.matrix();
         matrix3 = var0.transform();
      }
   }

   public static void renderItem(GuiGraphicsExtractor var0, ItemStack var1, float var2, float var3, float var4, boolean var5) {
      drawItem(var1, var2, var3, var4, var5);
   }

   public static void drawItem(GuiGraphicsExtractor var0, ItemStack var1, float var2, float var3, float var4) {
      renderItem(var0, var1, var2, var3, var4, true);
   }

   @Generated
   public static Vector4f getColor() {
      return color;
   }

   public static void drawCenteredText(float var0, float var1, float var2, int var3) {
      float var4 = var2 * TEXT_14;
      OutgoingPacket var5 = Fonts.getIconFontPacket();
      float var6 = var5.getBitmapFont().getTextWidth(TEXT_15, var4, 0.0F);
      drawGradientText(var5, TEXT_16, var0 - var6 * TEXT_17, getRightAlignedX(var5, TEXT_18, var1, var4), var4, var3, 0.0F, TEXT_19, 1.0F);
   }

   private static TimeDialRenderer getTimeDialRenderer() {
      return RenderContext.TimeDialContext.renderer6;
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, float var5, Vector4i var6) {
      renderWave(var0, var1, var2, var3, var4, new Vector4f(var5), var6);
   }

   public static void drawTexturedRect(float var0, float var1, float var2, float var3, float var4, int var5, Identifier var6) {
      drawTexture(var0, var1, var2, var3, new Vector4f(var4), new Vector4f(1.0F), new Vector4i(var5), var6);
   }

   public static float getRightAlignedX(OutgoingPacket var0, float var1, float var2) {
      return var1 - var0.getBitmapFont().getBaseline(var2);
   }

   public static void drawShadow(float var0, float var1, float var2, float var3, float var4, float var5) {
      getTimeDialRenderer().render(var0, var1, var2, var3, var4, var5);
   }

   private static OutlineRenderer getOutlineRenderer() {
      return RenderContext.OutlineRendererHolder.renderer2;
   }

   public static void drawWhiteTexture(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5, Identifier var6) {
      drawTexture(var0, var1, var2, var3, var4, new Vector4f(1.0F), var5, var6);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, float var4, Vector4i var5) {
      drawRoundedRect(var0, var1, var2, var3, new Vector4f(var4), var5);
   }

   public static void resetValue() {
      value = TEXT_27;
   }

   private static void drawDurabilityBar(ItemStack var0, float var1, float var2, float var3) {
      if (var0.isBarVisible()) {
         int var4 = var0.getBarColor();
         drawRoundedRect(var1 + 2.0F * var3, var2 + TEXT_1 * var3, TEXT_2 * var3, 2.0F * var3, 0.0F, ColorHelper.packArgb(0, 0, 0, TEXT_3));
         drawRoundedRect(
            var1 + 2.0F * var3,
            var2 + TEXT_4 * var3,
            var0.getBarWidth() * var3,
            var3,
            0.0F,
            ColorHelper.packArgb(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, TEXT_5)
         );
      }

      if (MinecraftAccess.mc.player != null) {
         float var7 = MinecraftAccess.mc
            .player
            .getCooldowns()
            .getCooldownPercent(var0, MinecraftAccess.mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
         if (var7 > 0.0F) {
            drawRoundedRect(
               var1, var2 + TEXT_6 * var3 * (1.0F - var7), TEXT_7 * var3, TEXT_8 * var3 * var7, 0.0F, ColorHelper.packArgb(255, 255, 255, TEXT_9)
            );
         }
      }

      if (var0.getCount() != 1) {
         String var8 = String.valueOf(var0.getCount());
         int var5 = Math.max(7, Math.round(TEXT_10 * var3));
         float var6 = measureTextWidth(Fonts.getMediumFontPacket(), var8, var5);
         drawText(
            Fonts.getMediumFontPacket(),
            var8,
            var1 + TEXT_11 * var3 - var6,
            var2 + TEXT_12 * var3 - var5,
            var5,
            ColorHelper.packArgb(255, 255, 255, TEXT_13)
         );
      }
   }

   public static void setMatrixTranslation(float var0, float var1) {
      if (matrix3 != null) {
         matrix3 = createProjection(var0, var1);
         matrix = new Matrix4f(matrix3);
      }
   }

   public static float measureTextWidth(OutgoingPacket var0, String var1, int var2) {
      return var0.getBitmapFont().getTextWidth(NameProtectFormatter.applyNameProtection(var1), var2, 0.0F);
   }

   public static void drawGlow(float var0, float var1, float var2, float var3, float var4) {
      boolean var5 = GuiShapeBatcher.isGlassEnabled();
      boolean var6 = DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getGlow().getValue();
      if (!var5 && var6) {
         drawRoundedRect5(var0, var1, var2, var3, var4 * 2.0F, ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW));
      }

      if (var5) {
         GuiShapeBatcher.drawWindowShadow(var0, var1, var2, var3, var4);
      } else {
         GuiShapeBatcher.drawPanel(var0, var1, var2, var3, var4, false);
      }
   }

   private static RectRenderer getRectRenderer() {
      return RenderContext.RectRendererHolder.renderer4;
   }

   public static void drawTexture(float var0, float var1, float var2, float var3, Vector4f var4, Vector4f var5, Vector4i var6, Identifier var7, FilterMode var8) {
      getTexturePipeline().drawTexture(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void drawItem(ItemStack var0, float var1, float var2, float var3, boolean var4) {
      if (!var0.isEmpty()) {
         getItemStackRenderer().renderStack(var0, var1, var2, var3);
         if (var4) {
            drawDurabilityBar(var0, var1, var2, var3);
         }
      }
   }

   public static void drawRoundedRectInternal(float var0, float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6) {
      getOutlineRenderer().drawRect(var0, var1, var2, var3, var4, var5, var6);
   }

   @Generated
   public static Matrix4f getMatrix() {
      return matrix;
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      drawRoundedRectInternal(var0, var1, var2, var3, var4, new Vector4f(var5), new Vector4i(var6));
   }

   public static void drawTexture(float var0, float var1, float var2, float var3, Vector4f var4, Vector4f var5, Vector4i var6, Identifier var7) {
      getTexturePipeline().drawTexture(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void drawText(OutgoingPacket var0, int var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8, float var9) {
      getFontRenderer().drawGlyph(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static void drawGradientText(OutgoingPacket var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8) {
      getFontRenderer().drawText(var0, NameProtectFormatter.applyNameProtection(var1), var2, var3, var4, var5, var6, var7, var8);
   }

   public static void drawRoundedRectColored(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      renderWave(var0, var1, var2, var3, var4, new Vector4f(var5), new Vector4i(var6));
   }

   public static void drawRoundedRect5(float var0, float var1, float var2, float var3, float var4, int var5) {
      drawShadow(var0, var1, var2, var3, new Vector4f(var4), var5);
   }

   public static void pushClipRect(float var0, float var1, float var2, float var3) {
      deque3.push(enabled);
      deque2.push(new Vector4f(color));
      if (enabled) {
         float var4 = Math.max(color.x, var0);
         float var5 = Math.max(color.y, var1);
         float var6 = Math.min(color.x + color.z, var0 + var2);
         float var7 = Math.min(color.y + color.w, var1 + var3);
         setColor(var4, var5, Math.max(0.0F, var6 - var4), Math.max(0.0F, var7 - var5));
      } else {
         setColor(var0, var1, var2, var3);
      }
   }

   public static void drawText(OutgoingPacket var0, String var1, float var2, float var3, float var4, int var5, int var6, float var7) {
      getFontRenderer().drawTextShadow(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void pushMatrix(float var0, float var1) {
      deque.push(new RenderContext.RenderMatrices(new Matrix4f(matrix), matrix3 == null ? null : new Matrix4f(matrix3)));
      matrix3 = createProjection(var0, var1);
      matrix = new Matrix4f(matrix3);
   }

   public static float getRightAlignedX(OutgoingPacket var0, String var1, float var2, float var3) {
      return var2 - var0.getBitmapFont().getWidth(var1, var3);
   }

   public static void setValue(float var0) {
      value = var0;
   }

   public static void renderWave(float var0, float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6) {
      ThemeWaveRenderer.renderer.renderWave(var0, var1, var2, var3);
      getBlurRenderer().render(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void drawText(OutgoingPacket var0, String var1, float var2, float var3, int var4, int var5) {
      getFontRenderer().drawText(var0, NameProtectFormatter.applyNameProtection(var1), var2, var3, var4, var5);
   }

   public static void endItemRender() {
      if (enabled2) {
         RenderContext.ItemStackRendererHolder.renderer3.tick();
      }
   }

   public static void drawTexturedRect(float var0, float var1, float var2, float var3, Vector4f var4, Vector4f var5, int var6, Identifier var7) {
      drawTexture(var0, var1, var2, var3, var4, var5, new Vector4i(var6), var7);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5) {
      ThemeWaveRenderer.renderer.renderWave(var0, var1, var2, var3);
      getRectRenderer().drawRect(var0, var1, var2, var3, var4, var5);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, Vector4f var4, int var5) {
      drawRoundedRect(var0, var1, var2, var3, var4, new Vector4i(var5));
   }

   public static void reset() {
      deque.clear();
      matrix3 = null;
      matrix = new Matrix4f();
   }

   public static void drawRect(float var0, float var1, float var2, float var3, float var4, float var5, Vector4i var6) {
      drawRoundedRectInternal(var0, var1, var2, var3, var4, new Vector4f(var5), var6);
   }

   public static void drawTooltip(OutgoingPacket var0, Component var1, float var2, float var3, int var4, int var5) {
      getFontRenderer().drawText(var0, NameProtectFormatter.formatComponent4(var1), var2, var3, var4, var5);
   }

   public static void drawShadow(float var0, float var1, float var2, float var3, Vector4f var4, int var5) {
      float var6 = Math.max(Math.max(var4.x, var4.y), Math.max(var4.z, var4.w));
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && !(var6 <= 0.0F)) {
         Vector4f var7 = ColorHelper.toVector4f(var5);
         int var8 = (int)(var7.x * TEXT_20);
         int var9 = (int)(var7.y * TEXT_21);
         int var10 = (int)(var7.z * TEXT_22);
         float var11 = var7.w * TEXT_23;

         for (int var12 = (int)var6; var12 > 0; var12 -= 2) {
            float var13 = 1.0F - var12 / var6;
            int var14 = (int)(var11 * TEXT_24 * var13 * var13);
            if (var14 > 0) {
               int var15 = ColorHelper.packArgb(var8, var9, var10, var14);
               float var16 = var12;
               getRectRenderer()
                  .drawRect(
                     var0 - var16,
                     var1 - var16,
                     var2 + var16 * 2.0F,
                     var3 + var16 * 2.0F,
                     new Vector4f(var4).add(var16, var16, var16, var16),
                     new Vector4i(var15)
                  );
            }
         }
      }
   }

   private static BlurRenderer getBlurRenderer() {
      return RenderContext.BlurRendererHolder.renderer7;
   }

   private static final class FontRendererHolder {
      public static final FontRenderer renderer = new FontRenderer();

      public FontRendererHolder() {
      }
   }

   private static final class OutlineRendererHolder {
      public static final OutlineRenderer renderer2 = new OutlineRenderer();

      public OutlineRendererHolder() {
      }
   }

   private static final class ItemStackRendererHolder {
      public static final ItemStackRenderer renderer3 = new ItemStackRenderer();

      public ItemStackRendererHolder() {
      }
   }

   private static final class RectRendererHolder {
      public static final RectRenderer renderer4 = new RectRenderer();

      public RectRendererHolder() {
      }
   }

   private static final class GlareRenderTypeHolder {
      public static final ModuleGlareRenderer renderer5 = new ModuleGlareRenderer();

      public GlareRenderTypeHolder() {
      }
   }

   private static final class TimeDialContext {
      public static final TimeDialRenderer renderer6 = new TimeDialRenderer();

      public TimeDialContext() {
      }
   }

   private static final class BlurRendererHolder {
      public static final BlurRenderer renderer7 = new BlurRenderer();

      public BlurRendererHolder() {
      }
   }

   private record RenderMatrices(Matrix4f matrix, Matrix4f transform) {
   }

   private static final class TexturePipelineHolder {
      public static final TextureRenderPipeline textureRenderPipeline = new TextureRenderPipeline();

      public TexturePipelineHolder() {
      }
   }
}
