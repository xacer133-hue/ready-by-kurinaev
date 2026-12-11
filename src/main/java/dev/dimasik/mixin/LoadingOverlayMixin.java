package dev.dimasik.mixin;

import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LoadingOverlay.class)
public abstract class LoadingOverlayMixin {
   @Unique
   private static final int BACKGROUND_WIDTH = 1672;
   @Unique
   private static final int BACKGROUND_HEIGHT = 941;
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private ReloadInstance reload;
   @Shadow
   @Final
   private boolean fadeIn;
   @Shadow
   private float currentProgress;
   @Shadow
   private long fadeOutStart;
   @Shadow
   private long fadeInStart;
   @Unique
   private long dimasik$openedAt;
   private static final long TEXT_1 = -1L;
   private static final long TEXT_2 = -1L;
   private static final long TEXT_3 = -1L;
   private static final long TEXT_4 = -1L;
   private static final float TEXT_5 = 1000.0F;
   private static final float TEXT_6 = -1.0F;
   private static final long TEXT_7 = -1L;
   private static final float TEXT_8 = 500.0F;
   private static final float TEXT_9 = -1.0F;
   private static final int TEXT_10 = -16447991;
   private static final float TEXT_11 = 1.7768332F;
   private static final float TEXT_12 = 1672.0F;
   private static final float TEXT_13 = 941.0F;
   private static final float TEXT_14 = 1672.0F;
   private static final float TEXT_15 = 941.0F;
   private static final float TEXT_16 = 1.035F;
   private static final float TEXT_17 = 0.007F;
   private static final double TEXT_18 = 2600.0;
   private static final float TEXT_19 = 1672.0F;
   private static final float TEXT_20 = 941.0F;
   private static final float TEXT_21 = 0.5F;
   private static final float TEXT_22 = 0.12F;
   private static final double TEXT_23 = 5200.0;
   private static final float TEXT_24 = 0.5F;
   private static final float TEXT_25 = 0.1F;
   private static final double TEXT_26 = 6100.0;
   private static final int TEXT_27 = -1811741432;
   private static final float TEXT_28 = 46.0F;
   private static final float TEXT_29 = 3.0F;
   private static final int TEXT_30 = 16777215;

   public LoadingOverlayMixin() {
      this.dimasik$openedAt = TEXT_1;
   }

   @Inject(method = "registerTextures", at = @At("TAIL"))
   private static void dimasik$initializeLoadingScreen(TextureManager var0, CallbackInfo var1) {
      LoadingScreenRenderer.registerTextures(var0);
   }

   @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
   private void dimasik$renderLoadingScreen(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (!ConfigLoadingState.isLoading()) {
         int var6 = var1.guiWidth();
         int var7 = var1.guiHeight();
         long var8 = Util.getMillis();
         if (this.dimasik$openedAt == TEXT_2) {
            this.dimasik$openedAt = var8;
         }

         if (this.fadeIn && this.fadeInStart == TEXT_3) {
            this.fadeInStart = var8;
         }

         float var10 = this.fadeOutStart > TEXT_4 ? (float)(var8 - this.fadeOutStart) / TEXT_5 : TEXT_6;
         float var11 = this.fadeInStart > TEXT_7 ? (float)(var8 - this.fadeInStart) / TEXT_8 : TEXT_9;
         float var12;
         if (var10 >= 1.0F) {
            this.dimasik$renderUnderlying(var1, 0, 0, var4);
            var12 = 1.0F - dimasik$smooth(Mth.clamp(var10 - 1.0F, 0.0F, 1.0F));
         } else if (this.fadeIn) {
            if (this.minecraft.gui.screen() != null && var11 < 1.0F) {
               this.minecraft.gui.screen().extractRenderStateWithTooltipAndSubtitles(var1, var2, var3, var4);
            } else {
               this.minecraft.gui.hud.extractDeferredSubtitles();
            }

            var12 = dimasik$smooth(Mth.clamp(var11, 0.0F, 1.0F));
         } else {
            var1.fill(0, 0, var6, var7, TEXT_10);
            var12 = 1.0F;
         }

         var1.nextStratum();
         dimasik$drawBackground(var1, var6, var7, var8, var12);
         this.currentProgress = Mth.clamp(this.reload.getActualProgress(), 0.0F, 1.0F);
         LoadingScreenRenderer.setFrame(this.dimasik$openedAt, var8, var6, var7, var12, this.currentProgress);
         if (var10 >= 2.0F) {
            this.minecraft.gui.setOverlay(null);
         }

         var5.cancel();
      }
   }

   @Unique
   private void dimasik$renderUnderlying(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.minecraft.gui.screen() != null) {
         this.minecraft.gui.screen().extractRenderStateWithTooltipAndSubtitles(var1, var2, var3, var4);
      } else {
         this.minecraft.gui.hud.extractDeferredSubtitles();
      }
   }

   @Unique
   private static void dimasik$drawBackground(GuiGraphicsExtractor var0, int var1, int var2, long var3, float var5) {
      float var6 = (float)var1 / Math.max(var2, 1);
      float var7 = TEXT_11;
      float var8 = TEXT_12;
      float var9 = TEXT_13;
      if (var6 > var7) {
         var9 = TEXT_14 / var6;
      } else {
         var8 = TEXT_15 * var6;
      }

      float var10 = TEXT_16 + TEXT_17 * (float)Math.sin(var3 / TEXT_18);
      var8 /= var10;
      var9 /= var10;
      float var11 = TEXT_19 - var8;
      float var12 = TEXT_20 - var9;
      float var13 = var11 * (TEXT_21 + TEXT_22 * (float)Math.sin(var3 / TEXT_23));
      float var14 = var12 * (TEXT_24 + TEXT_25 * (float)Math.cos(var3 / TEXT_26));
      var0.blit(
         RenderPipelines.GUI_TEXTURED,
         LoadingScreenRenderer.identifier,
         0,
         0,
         var13,
         var14,
         var1,
         var2,
         Math.max(1, Math.round(var8)),
         Math.max(1, Math.round(var9)),
         1672,
         941,
         dimasik$opacity(-1, var5)
      );
      var0.fill(0, 0, var1, var2, dimasik$opacity(TEXT_27, var5));
      int var15 = Math.round(TEXT_28 * var5);
      int var16 = Math.max(8, Math.min(28, Math.min(var1, var2) / 24));

      for (int var17 = 0; var17 < var16; var17++) {
         float var18 = 1.0F - (float)var17 / var16;
         int var19 = dimasik$argb(Math.round(var15 * var18 * var18 / var16), 0, 0, 0);
         var0.fill(var17, var17, var1 - var17, var17 + 1, var19);
         var0.fill(var17, var2 - var17 - 1, var1 - var17, var2 - var17, var19);
         var0.fill(var17, var17, var17 + 1, var2 - var17, var19);
         var0.fill(var1 - var17 - 1, var17, var1 - var17, var2 - var17, var19);
      }
   }

   @Unique
   private static float dimasik$smooth(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (TEXT_29 - 2.0F * var1);
   }

   @Unique
   private static int dimasik$opacity(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * Mth.clamp(var1, 0.0F, 1.0F));
      return var0 & TEXT_30 | var2 << 24;
   }

   @Unique
   private static int dimasik$argb(int var0, int var1, int var2, int var3) {
      return Mth.clamp(var0, 0, 255) << 24 | Mth.clamp(var1, 0, 255) << 16 | Mth.clamp(var2, 0, 255) << 8 | Mth.clamp(var3, 0, 255);
   }
}
