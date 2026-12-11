package dev.dimasik.client.system;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.Hud;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class Render2D implements GuiRenderable, MinecraftAccess {
   private static final BatchRenderer renderer = new BatchRenderer();
   private static final float TEXT_1 = 16.0F;
   private static final float TEXT_2 = 30.0F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_4 = 18.0F;
   private static final float TEXT_5 = 10.0F;
   private static final float TEXT_6 = 1.5F;
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 22.0F;
   private static final float TEXT_9 = 30.0F;
   private static final float TEXT_10 = 11.0F;
   private static final float TEXT_11 = 11.0F;
   private static final float TEXT_12 = 255.0F;
   private static final float TEXT_13 = 255.0F;
   private static final double TEXT_14 = 255.0;
   private static final float TEXT_15 = 1.5F;
   private static final float TEXT_16 = 3.0F;
   private static final float TEXT_17 = 1.5F;
   private static final float TEXT_18 = 3.0F;
   private static final float TEXT_19 = 16.0F;
   private static final float TEXT_20 = 16.0F;
   private static final float TEXT_21 = 13.0F;
   private static final float TEXT_22 = 13.0F;
   private static final int TEXT_23 = -16777216;
   private static final float TEXT_24 = 13.0F;
   private static final int TEXT_25 = -16777216;
   private static final float TEXT_26 = 16.0F;
   private static final float TEXT_27 = 16.0F;
   private static final float TEXT_28 = 16.0F;
   private static final int count = Integer.MAX_VALUE;
   private static final float TEXT_29 = 9.0F;
   private static final float TEXT_30 = 17.0F;
   private static final float TEXT_31 = 17.0F;
   private static final float TEXT_32 = 36.0F;
   private static final float TEXT_33 = 3.0F;
   private static final float TEXT_34 = 16.0F;
   private static final float TEXT_35 = 15.0F;
   private static final float TEXT_36 = 36.0F;
   private static final float TEXT_37 = 4.0F;
   private static final float TEXT_38 = 16.0F;
   private static final float TEXT_39 = 14.0F;
   private static final float TEXT_40 = 255.0F;
   private static final float TEXT_41 = 255.0F;
   private static final double TEXT_42 = 255.0;
   private static final float TEXT_43 = 3.0F;
   private static final float TEXT_44 = 3.0F;
   private static final float TEXT_45 = 3.0F;
   private static final float TEXT_46 = 3.0F;
   private static final float TEXT_47 = 255.0F;
   private static final float TEXT_48 = 255.0F;
   private static final float TEXT_49 = 255.0F;
   private static final float TEXT_50 = 255.0F;
   private static final float TEXT_51 = 0.12F;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void drawTexture(float var0, float var1, float var2, float var3, Vector4f var4, Vector4f var5, Vector4i var6, Identifier var7) {
      renderer.drawQuad(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && !(RenderContext.getValue() <= 0.0F)) {
         boolean var5 = GuiShapeBatcher.isGlassEnabled();
         boolean var6 = DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getGlow().getValue();
         if (!var5 && var6) {
            drawRoundedRect(var0, var1, var2, var3, TEXT_1, ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW));
         }

         if (var5) {
            GuiShapeBatcher.drawShadow(var0, var1, var2, var3, var4);
         } else {
            GuiShapeBatcher.drawPanel(var0, var1, var2, var3, var4, true);
         }
      }
   }

   public static void drawText(OutgoingPacket var0, String var1, float var2, float var3, int var4, int var5) {
      if (var4 > 0 && var5 >>> 24 != 0 && !(RenderContext.getValue() <= 0.0F)) {
         renderer.drawText(var0, NameProtectFormatter.applyNameProtection(var1), var2, var3, var4, var5);
      }
   }

   public static void drawRoundedRect2(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      draw(var0, var1, var2, var3, var4, new Vector4f(var5), var6);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && !(RenderContext.getValue() <= 0.0F)) {
         if (GuiShapeBatcher.isGlassEnabled()) {
            GuiShapeBatcher.drawShadow(var0, var1, var2, var3, var4);
         } else {
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().glow.getValue()) {
               drawRoundedRect(var0, var1, var2, var3, var4 * 2.0F, ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW));
            }

            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().razmytie.getValue()) {
               drawRoundedRect(var0, var1, var2, var3, TEXT_2, var4, -1);
            }

            drawRoundedRect4(var0, var1, var2, var3, var4, ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND));
            GuiShapeBatcher.drawShadow3(var0, var1, var2, var3, var4);
         }
      }
   }

   public static void drawTextureRect(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5, Identifier var6) {
      drawTexture(var0, var1, var2, var3, var4, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), var5, var6);
   }

   public static void drawItem(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5, ItemStack var6) {
      renderer.drawItem(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, float var4, int var5) {
      renderer.drawRect(var0, var1, var2, var2, Math.clamp(var4, 0.0F, 1.0F), 10, new Vector4f(var3), var5);
   }

   public static void drawText(OutgoingPacket var0, Component var1, float var2, float var3, int var4, int var5) {
      if (var4 > 0 && var5 >>> 24 != 0 && !(RenderContext.getValue() <= 0.0F)) {
         renderer.drawText(var0, NameProtectFormatter.formatComponent4(var1), var2, var3, var4, var5);
      }
   }

   public static void drawTextPackets(OutgoingPacket... var0) {
      renderer.flush2(var0);
   }

   public static void drawTexture(float var0, float var1, float var2, float var3, Vector4f var4, Vector4f var5, Vector4i var6, GpuTextureView var7) {
      renderer.drawTexture2(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, Vector4f var4, int var5) {
      float var6 = Math.max(Math.max(var4.x, var4.y), Math.max(var4.z, var4.w));
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && !(var6 <= 0.0F)) {
         Vector4f var7 = ColorHelper.toVector4f(var5);
         int var8 = (int)(var7.x * TEXT_47);
         int var9 = (int)(var7.y * TEXT_48);
         int var10 = (int)(var7.z * TEXT_49);
         float var11 = var7.w * TEXT_50;

         for (int var12 = (int)var6; var12 > 0; var12--) {
            float var13 = 1.0F - var12 / var6;
            int var14 = (int)(var11 * TEXT_51 * var13 * var13);
            if (var14 > 0) {
               int var15 = ColorHelper.packArgb(var8, var9, var10, var14);
               float var16 = var12;
               renderer.drawQuad(
                  var0 - var16,
                  var1 - var16,
                  var2 + var16 * 2.0F,
                  var3 + var16 * 2.0F,
                  0.0F,
                  7,
                  new Vector4f(var4).add(var16, var16, var16, var16),
                  new Vector4i(var15)
               );
            }
         }
      }
   }

   public static void drawTextBatch(OutgoingPacket... var0) {
      renderer.flush(var0);
   }

   public static void drawItemWithCount(ItemStack var0, float var1, float var2, float var3, boolean var4, BatchedItemAtlas.BatchedItemEntry var5) {
      if (var0 != null && !var0.isEmpty() && !(var3 <= 0.0F) && !(RenderContext.getValue() <= 0.0F)) {
         drawItem(var1, var2, TEXT_19 * var3, TEXT_20 * var3, var0, false, var5);
         if (var4) {
            if (var0.isBarVisible()) {
               drawRoundedRect4(var1 + 2.0F * var3, var2 + TEXT_21 * var3, TEXT_22 * var3, 2.0F * var3, 0.0F, TEXT_23);
               drawRoundedRect4(var1 + 2.0F * var3, var2 + TEXT_24 * var3, var0.getBarWidth() * var3, var3, 0.0F, TEXT_25 | var0.getBarColor());
            }

            if (mc.player != null) {
               float var6 = mc.player.getCooldowns().getCooldownPercent(var0, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
               if (var6 > 0.0F) {
                  drawRoundedRect4(var1, var2 + TEXT_26 * var3 * (1.0F - var6), TEXT_27 * var3, TEXT_28 * var3 * var6, 0.0F, count);
               }
            }

            if (var0.getCount() != 1) {
               String var9 = Integer.toString(var0.getCount());
               int var7 = Math.max(7, Math.round(TEXT_29 * var3));
               float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, var7);
               drawText(Fonts.getMediumFontPacket(), var9, var1 + TEXT_30 * var3 - var8, var2 + TEXT_31 * var3 - var7, var7, -1);
            }
         }
      }
   }

   public static void drawRect(float var0, float var1, float var2, float var3, float var4, Vector4i var5) {
      drawRoundedRectInternal(var0, var1, var2, var3, new Vector4f(var4), var5);
   }

   public static void drawRoundedRect4(float var0, float var1, float var2, float var3, float var4, int var5) {
      drawRoundedRectInternal(var0, var1, var2, var3, new Vector4f(var4), new Vector4i(var5));
   }

   public static void drawGradient(float var0, float var1, float var2, float var3, float var4, Vector4i var5) {
      renderer.drawQuad(var0, var1, var2, var2, Math.clamp(var4, 0.0F, 1.0F), 10, new Vector4f(var3), var5);
   }

   public static void renderBatch(OutgoingPacket... var0) {
      renderer.batchPackets(var0);
   }

   public static void drawBatchedItem(
      float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5, ItemStack var6, BatchedItemAtlas.BatchedItemEntry var7
   ) {
      renderer.drawItem(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   @Generated
   private Render2D() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void drawItem(float var0, float var1, float var2, float var3, ItemStack var4, boolean var5) {
      drawItem(var0, var1, var2, var3, new Vector4f(0.0F), new Vector4i(-1), var4);
      if (var5) {
         if (var4.getCount() > 1) {
            drawText(
               Fonts.getMediumFontPacket(),
               var4.getCount() + "",
               var0 + TEXT_32 - TEXT_33 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var4.getCount() + "", TEXT_34, 0.0F),
               var1 + TEXT_35,
               16,
               ColorHelper.packRgb(0, 0, 0)
            );
            drawText(
               Fonts.getMediumFontPacket(),
               var4.getCount() + "",
               var0 + TEXT_36 - TEXT_37 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var4.getCount() + "", TEXT_38, 0.0F),
               var1 + TEXT_39,
               16,
               -1
            );
         }

         if (var4.isDamageableItem() && var4.isDamaged()) {
            float var6 = (float)(var4.getMaxDamage() - var4.getDamageValue()) / var4.getMaxDamage();
            int var7 = Math.round(var2 * var6);
            int var8 = ColorHelper.packArgb((int)(TEXT_40 * (1.0F - var6)), (int)(TEXT_41 * var6), 0, TEXT_42);
            drawRoundedRect4(var0, var1 + var3 - TEXT_43, var2, TEXT_44, 0.0F, ColorHelper.packRgb(0, 0, 0));
            drawRoundedRect4(var0, var1 + var3 - TEXT_45, var7, TEXT_46, 0.0F, var8);
         }
      }
   }

   public static void setBlend(boolean var0) {
      renderer.setPipeline(var0);
   }

   public static void drawItem3(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5, ItemStack var6) {
      renderer.drawItem4(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void drawItem(float var0, float var1, float var2, float var3, ItemStack var4, boolean var5, BatchedItemAtlas.BatchedItemEntry var6) {
      if (var4 != null && !var4.isEmpty() && !(var2 <= 0.0F) && !(var3 <= 0.0F) && !(RenderContext.getValue() <= 0.0F)) {
         if (var6 == null) {
            drawItem(var0, var1, var2, var3, new Vector4f(0.0F), new Vector4i(-1), var4);
         } else {
            renderer.drawItem2(var0, var1, var2, var3, new Vector4f(0.0F), new Vector4i(-1), var4, var6);
         }

         if (var5) {
            if (var4.getCount() > 1) {
               drawText(
                  Fonts.getMediumFontPacket(),
                  var4.getCount() + "",
                  var0 + var2 / 2.0F - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var4.getCount() + "", TEXT_10, 0.0F) / 2.0F,
                  var1 - TEXT_11,
                  11,
                  -1
               );
            }

            if (var4.isDamageableItem() && var4.isDamaged()) {
               float var7 = (float)(var4.getMaxDamage() - var4.getDamageValue()) / var4.getMaxDamage();
               int var8 = Math.round(var2 * var7);
               int var9 = ColorHelper.packArgb((int)(TEXT_12 * (1.0F - var7)), (int)(TEXT_13 * var7), 0, TEXT_14);
               drawRoundedRect4(var0, var1 + var3 - TEXT_15, var2, TEXT_16, 0.0F, ColorHelper.packRgb(0, 0, 0));
               drawRoundedRect4(var0, var1 + var3 - TEXT_17, var8, TEXT_18, 0.0F, var9);
            }
         }
      }
   }

   public static void flush3() {
      renderer.reset();
   }

   public static void flush() {
      renderer.flush();
   }

   public static void drawTexture3(float var0, float var1, float var2, float var3, Vector4f var4, Vector4f var5, Vector4i var6, GpuTextureView var7) {
      renderer.drawTexture(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void drawGradientRect(float var0, float var1, float var2, float var3, float var4, float var5, Vector4i var6) {
      drawBlur(var0, var1, var2, var3, var4, new Vector4f(var5), var6);
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
      drawRoundedRect(var0, var1, var2, var3, new Vector4f(var4), var5);
   }

   public static void drawBlur(float var0, float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6) {
      renderer.drawQuad(var0, var1, var2, var3, var4, 9, var5, var6);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, Vector4f var4, int var5) {
      drawRoundedRectInternal(var0, var1, var2, var3, var4, new Vector4i(var5));
   }

   public static void drawRoundedRectAlt(float var0, float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6) {
      renderer.drawQuad(var0, var1, var2, var3, var4, 8, var5, var6);
   }

   public static void drawRoundedRect3(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && !(RenderContext.getValue() <= 0.0F)) {
         Hud var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud();
         boolean var6 = var5.getSteklo().getValue();
         boolean var7 = var5.getRazmytie().getValue();
         Vector4f var8 = new Vector4f(Math.clamp(var4, 0.0F, Math.min(var2, var3) * TEXT_3));
         if (var6 || var5.getGlow().getValue()) {
            float var9 = var6 ? TEXT_4 : Math.max(TEXT_5, var4 * TEXT_6);
            int var10 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW);
            if (var6) {
               var10 = ColorHelper.withAlpha(var10, TEXT_7);
            }

            renderer.drawRect(var0 - var9, var1 - var9, var2 + var9 * 2.0F, var3 + var9 * 2.0F, var9, 12, var8, var10);
         }

         if (var6 || var7) {
            renderer.drawRect(var0, var1, var2, var3, var6 ? TEXT_8 : TEXT_9, 11, var8, -1);
         }

         int var11 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND);
         if (var7 && !var6) {
            var11 = ColorHelper.packArgb(
               ColorHelper.getRed(var11),
               ColorHelper.getGreen(var11),
               ColorHelper.getBlue(var11),
               Math.max(230, ColorHelper.getAlpha(var11))
            );
         }

         Vector4i var12 = var6 ? GuiShapeBatcher.getItemColors(ThemeColor.WINDOW_BACKGROUND) : new Vector4i(var11);
         renderer.drawQuad(var0, var1, var2, var3, 0.0F, 7, var8, var12);
      }
   }

   public static void draw(float var0, float var1, float var2, float var3, float var4, Vector4f var5, int var6) {
      drawRoundedRectAlt(var0, var1, var2, var3, var4, var5, new Vector4i(var6));
   }

   public static void drawTexture(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5, GpuTextureView var6) {
      renderer.drawTexture(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void drawRoundedRectSingle(float var0, float var1, float var2, float var3, float var4, Vector4f var5, int var6) {
      drawBlur(var0, var1, var2, var3, var4, var5, new Vector4i(var6));
   }

   public static void drawRoundedRect(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      drawBlur(var0, var1, var2, var3, var4, new Vector4f(var5), new Vector4i(var6));
   }

   public static void drawRoundedRectInternal(float var0, float var1, float var2, float var3, Vector4f var4, Vector4i var5) {
      renderer.drawQuad(var0, var1, var2, var3, 0.0F, 7, var4, var5);
   }

   public static void drawTextComponent(OutgoingPacket var0, Component var1, float var2, float var3, int var4, int var5, float var6, float var7) {
      if (var4 > 0 && var5 >>> 24 != 0 && !(RenderContext.getValue() <= 0.0F)) {
         renderer.drawText(var0, NameProtectFormatter.formatComponent4(var1), var2, var3, var4, var5, var6, var7);
      }
   }

   public static void drawItem5(float var0, float var1, float var2, float var3, ItemStack var4, boolean var5) {
      drawItem(var0, var1, var2, var3, var4, var5, null);
   }
}
