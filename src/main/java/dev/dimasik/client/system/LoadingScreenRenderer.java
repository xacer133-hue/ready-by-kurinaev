package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector4i;

public final class LoadingScreenRenderer {
   public static final Identifier identifier = Identifier.fromNamespaceAndPath(LoadingScreenRenderer.DIMASIK, LoadingScreenRenderer.IMAGES_MAINMENU_GAVS);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(LoadingScreenRenderer.DIMASIK2, LoadingScreenRenderer.FONTS_ICONS_PNG);
   private static final int TEXT_1 = -2580225;
   private static final int TEXT_2 = -4690198;
   private static LoadingScreenRenderer.LoadingScreenFrame loadingScreenFrame;
   private static long time = LoadingScreenRenderer.time3;
   private static long time2;
   private static float value;
   private static final float TEXT_3 = 0.001F;
   private static final float TEXT_4 = 0.5F;
   private static final float TEXT_5 = 0.46F;
   private static final float TEXT_6 = 68.0F;
   private static final float TEXT_7 = 1000.0F;
   private static final float TEXT_8 = 0.1F;
   private static final float TEXT_9 = -10.0F;
   private static final float TEXT_10 = 0.001F;
   private static final float TEXT_11 = 0.5F;
   private static final String P = "P";
   private static final int TEXT_12 = -2580225;
   private static final int TEXT_13 = -4690198;
   private static final float TEXT_14 = 90.0F;
   private static final float TEXT_15 = 1050.0F;
   private static final float TEXT_16 = 860.0F;
   private static final float TEXT_17 = 620.0F;
   private static final float TEXT_18 = 1530.0F;
   private static final float TEXT_19 = 850.0F;
   private static final float TEXT_20 = 720.0F;
   private static final float TEXT_21 = 420.0F;
   private static final float TEXT_22 = 0.001F;
   private static final float TEXT_23 = 224.0F;
   private static final float TEXT_24 = 8.0F;
   private static final float TEXT_25 = 0.5F;
   private static final float TEXT_26 = 0.5F;
   private static final float TEXT_27 = 43.0F;
   private static final float TEXT_28 = 0.5F;
   private static final int TEXT_29 = -2580225;
   private static final int TEXT_30 = -4690198;
   private static final int TEXT_31 = 587202559;
   private static final int TEXT_32 = 1242567450;
   private static final float TEXT_33 = 1.5F;
   private static final float TEXT_34 = 0.35F;
   private static final float TEXT_35 = 0.5F;
   private static final float TEXT_36 = 0.5F;
   private static final float TEXT_37 = 0.96F;
   private static final float TEXT_38 = 0.96F;
   private static final int TEXT_39 = -16777216;
   private static final float TEXT_40 = 3.0F;
   private static final float TEXT_41 = 6.0F;
   private static final float TEXT_42 = 15.0F;
   private static final float TEXT_43 = 10.0F;
   private static final int TEXT_44 = 16777215;
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_MAINMENU_GAVS = "images/mainmenu/gavs_loading_background.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String FONTS_ICONS_PNG = "fonts/icons.png";
   private static final long time3 = Long.MIN_VALUE;

   private static float easeOut(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (TEXT_40 - 2.0F * var1);
   }

   private static float easeInOut(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * var1 * (var1 * (var1 * TEXT_41 - TEXT_42) + TEXT_43);
   }

   private static void render(float var0, float var1, float var2, long var3, float var5) {
      OutgoingPacket var6 = Fonts.getIconFontPacket();
      float var7 = var6.getBitmapFont().getGlyphWidth(80, var2);
      float var8 = var0 - var7 * TEXT_11;
      float var9 = RenderContext.getRightAlignedX(var6, P, var1, var2);
      int var10 = getThemeColor(ThemeColor.MAIN, TEXT_12);
      int var11 = getThemeColor(ThemeColor.MAIN_TWO, TEXT_13);
      float var12 = easeInOut(Mth.clamp(((float)var3 - TEXT_14) / TEXT_15, 0.0F, 1.0F));
      float var13 = easeInOut(Mth.clamp(((float)var3 - TEXT_16) / TEXT_17, 0.0F, 1.0F));
      float var14 = easeInOut(Mth.clamp(((float)var3 - TEXT_18) / TEXT_19, 0.0F, 1.0F));
      RenderContext.drawText(var6, 80, var8, var9, var2, applyAlpha(var10, var5), var11, var12, var13, var14);
   }

   private LoadingScreenRenderer() {
   }

   private static int applyAlpha(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * Mth.clamp(var1, 0.0F, 1.0F));
      return var0 & TEXT_44 | var2 << 24;
   }

   public static void finish() {
      LoadingScreenRenderer.LoadingScreenFrame var0 = loadingScreenFrame;
      loadingScreenFrame = null;
      if (var0 != null) {
         Minecraft var1 = Minecraft.getInstance();
         int var2 = var1.getWindow().getScreenWidth();
         int var3 = var1.getWindow().getScreenHeight();
         if (var2 > 0 && var3 > 0) {
            update(var0);
            if (!(var0.alpha <= TEXT_3)) {
               float var4 = (float)var2 / var0.scaledWidth;
               float var5 = (float)var3 / var0.scaledHeight;
               float var6 = Math.min(var4, var5);
               float var7 = var2 * TEXT_4;
               float var8 = var3 * TEXT_5;
               float var9 = TEXT_6 * var6;
               long var10 = Math.max(0L, var0.now - var0.session);
               RenderContext.setMatrix(new Matrix4f());
               RenderContext.disable();
               RenderContext.resetValue();
               render(var7, var8, var9, var10, var0.alpha);
               renderProgress(var7, var8, var9, var4, var5, var10, var0.alpha);
               RenderContext.disable();
               RenderContext.resetValue();
               RenderContext.setMatrix(new Matrix4f());
            }
         }
      }
   }

   public static void registerTextures(TextureManager var0) {
      var0.registerAndLoad(identifier, new MetadataTexture(identifier));
      var0.registerAndLoad(identifier2, new MetadataTexture(identifier2, true));
      RenderContext.precompileShaders(ShaderSourceLoader.getShaderSource());
   }

   private static void update(LoadingScreenRenderer.LoadingScreenFrame var0) {
      if (time != var0.session) {
         time = var0.session;
         time2 = var0.now;
         value = 0.0F;
      }

      float var1 = Mth.clamp((float)(var0.now - time2) / TEXT_7, 0.0F, TEXT_8);
      time2 = var0.now;
      float var2 = 1.0F - (float)Math.exp(TEXT_9 * var1);
      value = value + (var0.progress - value) * var2;
      if (var0.progress >= 1.0F && 1.0F - value < TEXT_10) {
         value = 1.0F;
      }
   }

   public static void setFrame(long var0, long var2, int var4, int var5, float var6, float var7) {
      loadingScreenFrame = new LoadingScreenRenderer.LoadingScreenFrame(
         var0, var2, Math.max(1, var4), Math.max(1, var5), Mth.clamp(var6, 0.0F, 1.0F), Mth.clamp(var7, 0.0F, 1.0F)
      );
   }

   private static void renderProgress(float var0, float var1, float var2, float var3, float var4, long var5, float var7) {
      float var8 = easeOut(Mth.clamp(((float)var5 - TEXT_20) / TEXT_21, 0.0F, 1.0F));
      float var9 = var7 * var8;
      if (!(var9 <= TEXT_22)) {
         float var10 = TEXT_23 * var3;
         float var11 = TEXT_24 * var4;
         float var12 = var0 - var10 * TEXT_25;
         float var13 = var1 + var2 * TEXT_26 + TEXT_27 * var4;
         float var14 = Math.max(1.0F, 1.0F * Math.min(var3, var4));
         float var15 = var11 * TEXT_28;
         int var16 = getThemeColor(ThemeColor.MAIN, TEXT_29);
         int var17 = getThemeColor(ThemeColor.MAIN_TWO, TEXT_30);
         RenderContext.drawRoundedRect(var12 - var14, var13 - var14, var10 + var14 * 2.0F, var11 + var14 * 2.0F, var15 + var14, applyAlpha(TEXT_31, var9));
         RenderContext.drawRoundedRect(var12, var13, var10, var11, var15, applyAlpha(TEXT_32, var9));
         float var18 = Math.max(1.0F, TEXT_33 * Math.min(var3, var4));
         float var19 = Math.max(0.0F, var10 - var18 * 2.0F);
         float var20 = Math.max(1.0F, var11 - var18 * 2.0F);
         float var21 = var19 * Mth.clamp(value, 0.0F, 1.0F);
         if (var21 > TEXT_34) {
            float var22 = Math.min(var20 * TEXT_35, var21 * TEXT_36);
            int var23 = applyAlpha(var16, var9 * TEXT_37);
            int var24 = applyAlpha(var17, var9 * TEXT_38);
            RenderContext.drawRect(var12 + var18, var13 + var18, var21, var20, var22, new Vector4i(var23, var24, var23, var24));
         }
      }
   }

   private static int getThemeColor(ThemeColor var0, int var1) {
      try {
         DimasikClient var2 = DimasikClient.getDimasikClient();
         if (var2 != null && var2.getClientManagerRegistry() != null && var2.getClientManagerRegistry().getManager5() != null) {
            return ThemeManager.getThemeColor2(var0) | TEXT_39;
         }
      } catch (RuntimeException var3) {
      }

      return var1;
   }

   private record LoadingScreenFrame(long session, long now, int scaledWidth, int scaledHeight, float alpha, float progress) {
   }
}
