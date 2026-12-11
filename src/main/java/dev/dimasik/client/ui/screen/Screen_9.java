package dev.dimasik.client.ui.screen;

import dev.dimasik.client.module.misc.PlayerEmotes;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.AvatarCosmeticsRenderer;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PotionWheelRenderer;
import dev.dimasik.client.system.Emote;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public final class Screen_9 extends Screen implements MinecraftAccess {
   private static final int TEXT_1 = 8;
   private static final float value = (float) (Math.PI * 2);
   private final PlayerEmotes playerEmotes;
   private final int count;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] values = new float[8];
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9 = 1.0F;
   private int count2 = -1;
   private String text = "";
   private int count3 = -1;
   private int count4;
   private boolean enabled;
   private boolean enabled2;
   private long time = System.nanoTime();
   private static final String EMOTSII = "Эмоции";
   private static final float TEXT_2 = 720.0F;
   private static final float TEXT_3 = 0.85F;
   private static final float TEXT_4 = 1.55F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 174.0F;
   private static final float TEXT_8 = 0.008F;
   private static final float TEXT_9 = 255.0F;
   private static final double TEXT_10 = 60.0;
   private static final float TEXT_11 = 0.78F;
   private static final float TEXT_12 = 0.22F;
   private static final float TEXT_13 = 72.0F;
   private static final float value10 = (float) (Math.PI / 4);
   private static final float TEXT_14 = 0.16F;
   private static final float TEXT_15 = 7.0F;
   private static final float TEXT_16 = 0.002F;
   private static final float TEXT_17 = 16.0F;
   private static final float TEXT_18 = 0.7F;
   private static final float TEXT_19 = 0.3F;
   private static final float TEXT_20 = 6.0F;
   private static final float value11 = (float) (-Math.PI / 2);
   private static final float TEXT_21 = 0.34F;
   private static final float TEXT_22 = 0.8F;
   private static final float TEXT_23 = 6.5F;
   private static final float TEXT_24 = 2.2F;
   private static final float TEXT_25 = 6.5F;
   private static final float TEXT_26 = 2.2F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = 4.0F;
   private static final float TEXT_30 = 31.0F;
   private static final float TEXT_31 = 5.0F;
   private static final float TEXT_32 = 0.48F;
   private static final float TEXT_33 = 0.52F;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 0.5F;
   private static final float TEXT_36 = 6.0F;
   private static final float TEXT_37 = 0.25F;
   private static final long TEXT_38 = 5000L;
   private static final float TEXT_39 = 5000.0F;
   private static final float value12 = (float) (Math.PI * 2);
   private static final float TEXT_40 = 0.7F;
   private static final float TEXT_41 = 0.55F;
   private static final float TEXT_42 = 26.0F;
   private static final double TEXT_43 = 20.0;
   private static final float TEXT_44 = 46.0F;
   private static final float TEXT_45 = 0.82F;
   private static final float TEXT_46 = 0.18F;
   private static final float TEXT_47 = 14.0F;
   private static final double TEXT_48 = 200.0;
   private static final double TEXT_49 = 150.0;
   private static final float TEXT_50 = 12.0F;
   private static final float TEXT_51 = 14.0F;
   private static final float TEXT_52 = 39.0F;
   private static final float TEXT_53 = 0.75F;
   private static final float TEXT_54 = 0.25F;
   private static final float TEXT_55 = 0.5F;
   private static final float TEXT_56 = 0.62F;
   private static final float TEXT_57 = 8.0F;
   private static final float TEXT_58 = 11.0F;
   private static final String EMOTSII2 = "Эмоции";
   private static final float TEXT_59 = 0.5F;
   private static final float TEXT_60 = 8.0F;
   private static final float TEXT_61 = 8.0F;
   private static final float TEXT_62 = 0.5F;
   private static final float TEXT_63 = 25.0F;
   private static final float TEXT_64 = 0.02F;
   private static final float TEXT_65 = 10.0F;
   private static final float TEXT_66 = 28.0F;
   private static final float TEXT_67 = 24.0F;
   private static final float TEXT_68 = 0.5F;
   private static final float TEXT_69 = 14.0F;
   private static final float TEXT_70 = 12.0F;
   private static final float TEXT_71 = 0.5F;
   private static final double TEXT_72 = 230.0;
   private static final float TEXT_73 = 0.5F;
   private static final double TEXT_74 = 100.0;
   private static final float TEXT_75 = 0.5F;
   private static final float TEXT_76 = 0.5F;
   private static final float TEXT_77 = 0.5F;
   private static final float TEXT_78 = 24.0F;
   private static final float TEXT_79 = 18.0F;
   private static final float value13 = (float) (Math.PI / 2);
   private static final float value14 = (float) (Math.PI * 2);
   private static final float value15 = (float) (Math.PI * 2);
   private static final float TEXT_80 = 8.0F;
   private static final float TEXT_81 = 12.0F;
   private static final float value16 = 1.0E9F;
   private static final float TEXT_82 = 0.05F;
   private static final float TEXT_83 = 12.0F;
   private static final float TEXT_84 = 8.5F;
   private static final float TEXT_85 = 0.008F;
   private static final float TEXT_86 = 255.0F;
   private static final float TEXT_87 = 3.0F;
   private static final float TEXT_88 = 2.70158F;
   private static final float TEXT_89 = 1.70158F;

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      float var5 = this.minecraft.getWindow().getScreenWidth();
      float var6 = this.minecraft.getWindow().getScreenHeight();
      this.value5 = Math.clamp(var6 / TEXT_2, TEXT_3, TEXT_4);
      this.value2 = Math.round(var5 * TEXT_5);
      this.value3 = Math.round(var6 * TEXT_6);
      this.value4 = TEXT_7 * this.value5;
      Vector2f var7 = this.clampMouse(WorldToScreen.toGuiCoords(var2, var3));
      this.updateAnimation();
      if (this.enabled && this.value6 < TEXT_8) {
         boolean var9 = this.enabled2;
         this.minecraft.gui.setScreen(null);
         if (var9) {
            this.activateSelected();
         }
      } else {
         if (!this.enabled) {
            this.count3 = this.selectedAt(var7.x, var7.y);
         }

         float var8 = this.smooth(this.value6);
         RenderContext.setValue(TEXT_9 * var8);
         this.renderWheel(var1, var8);
         RenderContext.resetValue();
      }
   }

   private void warpCursor(float var1, float var2) {
      double var3 = var1 * this.minecraft.getWindow().getScreenWidth() / Math.max(1.0, this.minecraft.getWindow().getWidth());
      double var5 = var2 * this.minecraft.getWindow().getScreenHeight() / Math.max(1.0, this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), var3, var5);
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (var1.button() == 0 && this.count3 >= 0) {
         this.finish(true);
         return true;
      } else if (var1.button() == 1) {
         AvatarCosmeticsRenderer.startEmote();
         this.finish(false);
         return true;
      } else {
         return true;
      }
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   public void onClose() {
      this.finish(false);
   }

   private float smooth(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return var2 * var2 * (TEXT_87 - 2.0F * var2);
   }

   public boolean renderClosing(GuiGraphicsExtractor var1) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      this.updateAnimation();
      if (this.value6 < TEXT_85) {
         if (this.enabled2) {
            this.activateSelected();
         }

         return true;
      } else {
         float var2 = this.smooth(this.value6);
         RenderContext.setValue(TEXT_86 * var2);
         this.renderWheel(var1, var2);
         RenderContext.resetValue();
         return false;
      }
   }

   private Vector2f clampMouse(Vector2f var1) {
      float var2 = var1.x - this.value2;
      float var3 = var1.y - this.value3;
      float var4 = (float)Math.sqrt(var2 * var2 + var3 * var3);
      float var5 = this.value4 + TEXT_81 * this.value5;
      if (!(var4 <= var5) && var4 != 0.0F) {
         float var6 = this.value2 + var2 / var4 * var5;
         float var7 = this.value3 + var3 / var4 * var5;
         this.warpCursor(var6, var7);
         return new Vector2f(var6, var7);
      } else {
         return var1;
      }
   }

   public boolean keyReleased(KeyEvent var1) {
      if (var1.key() == this.count) {
         this.finish(true);
         return true;
      } else {
         return super.keyReleased(var1);
      }
   }

   private static int pageCount() {
      return (Emote.ALL.size() + 8 - 1) / 8;
   }

   public void finish(boolean var1) {
      if (!this.enabled) {
         this.enabled = true;
         this.enabled2 = var1;
         this.playerEmotes.setScreen_9(this);
         this.minecraft.gui.setScreen(null);
      }
   }

   private void updateAnimation() {
      long var1 = System.nanoTime();
      this.value7 = Math.clamp((float)(var1 - this.time) / value16, 0.0F, TEXT_82);
      this.time = var1;
      float var3 = this.enabled ? 0.0F : 1.0F;
      float var4 = this.enabled ? TEXT_83 : TEXT_84;
      this.value6 = this.value6 + (var3 - this.value6) * (1.0F - (float)Math.exp(-this.value7 * var4));
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (!this.enabled && var7 != 0.0) {
         this.count4 = Math.floorMod(this.count4 + (var7 < 0.0 ? 1 : -1), pageCount());
         this.count3 = -1;
         this.count2 = -1;
         this.value8 = 0.0F;

         for (int var9 = 0; var9 < this.values.length; var9++) {
            this.values[var9] = 0.0F;
         }
      }

      return true;
   }

   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   private void activateSelected() {
      int var1 = this.count4 * 8 + this.count3;
      if (this.count3 >= 0 && var1 >= 0 && var1 < Emote.ALL.size()) {
         AvatarCosmeticsRenderer.playEmote(Emote.ALL.get(var1));
      }
   }

   private int selectedAt(float var1, float var2) {
      float var3 = var1 - this.value2;
      float var4 = var2 - this.value3;
      float var5 = (float)Math.sqrt(var3 * var3 + var4 * var4);
      if (!(var5 < TEXT_78 * this.value5) && !(var5 > this.value4 + TEXT_79 * this.value5)) {
         float var6 = (float)Math.atan2(var4, var3) + value13;
         if (var6 < 0.0F) {
            var6 += value14;
         }

         int var7 = Math.min(7, (int)(var6 / value15 * TEXT_80));
         return this.count4 * 8 + var7 < Emote.ALL.size() ? var7 : -1;
      } else {
         return -1;
      }
   }

   private int animatedColor(int var1, int var2, int var3, int var4, float var5) {
      return ColorHelper.packArgb(var1, var2, var3, var4 * Math.clamp(var5, 0.0F, 1.0F));
   }

   private void renderWheel(GuiGraphicsExtractor var1, float var2) {
      float var3 = this.minecraft.getWindow().getScreenWidth();
      float var4 = this.minecraft.getWindow().getScreenHeight();
      int var5 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var6 = this.count4 * 8;
      int var7 = Math.min(8, Emote.ALL.size() - var6);
      RenderContext.drawRoundedRect(0.0F, 0.0F, var3, var4, 0.0F, ColorHelper.packArgb(6, 9, 16, TEXT_10));
      float var8 = this.outBack(var2);
      float var9 = this.value4 * (TEXT_11 + TEXT_12 * var8);
      float var10 = TEXT_13 * this.value5;
      float var11 = value10;
      this.renderer.copyTexture();

      for (int var12 = 0; var12 < 8; var12++) {
         float var13 = TEXT_14 * var12 / TEXT_15;
         float var14 = Math.clamp((this.value6 - var13) / (1.0F - var13), 0.0F, 1.0F);
         float var15 = this.smooth(var14);
         if (!(var15 < TEXT_16)) {
            float var16 = this.outBack(var14);
            float var17 = var12 == this.count3 ? 1.0F : 0.0F;
            this.values[var12] = this.values[var12] + (var17 - this.values[var12]) * (1.0F - (float)Math.exp(-this.value7 * TEXT_17));
            float var18 = this.values[var12];
            float var19 = TEXT_18 + TEXT_19 * var16;
            float var20 = var10 * var19;
            float var21 = var9 * var19 + var18 * TEXT_20 * this.value5;
            float var22 = value11 + var12 * var11 - (1.0F - var15) * TEXT_21;
            boolean var23 = var12 < var7;
            int var24 = ColorHelper.lerpColor(
               var23 ? this.animatedColor(222, 229, 242, 230, var15) : this.animatedColor(150, 158, 174, 150, var15),
               this.animatedColor(248, 251, 255, 245, var15),
               var18
            );
            int var25 = ColorHelper.lerpColor(
               var23 ? this.animatedColor(7, 11, 19, 150, var15) : this.animatedColor(7, 11, 19, 72, var15),
               ColorHelper.withAlpha(var5, TEXT_22 * var15),
               var18
            );
            this.renderer.renderCircle(this.value2, this.value3, var20, var21, var22, var11, TEXT_23 * this.value5, TEXT_24 * this.value5, var24);
            this.renderer.renderWheel(this.value2, this.value3, var20, var21, var22, var11, TEXT_25 * this.value5, TEXT_26 * this.value5, var25);
            if (var23) {
               Emote var26 = Emote.ALL.get(var6 + var12);
               float var27 = var22 + var11 * TEXT_27;
               float var28 = (var20 + var21) * TEXT_28 + var18 * TEXT_29 * this.value5;
               float var29 = (TEXT_30 + var18 * TEXT_31) * this.value5 * (TEXT_32 + TEXT_33 * var16);
               float var30 = this.value2 + (float)Math.cos(var27) * var28 - var29 * TEXT_34;
               float var31 = this.value3 + (float)Math.sin(var27) * var28 - var29 * TEXT_35;
               RenderContext.drawTexturedRect(var30, var31, var29, var29, TEXT_36 * this.value5, var18 > TEXT_37 ? var5 : -1, var26.icon());
            }
         }
      }

      float var32 = (float)(System.currentTimeMillis() % TEXT_38) / TEXT_39 * value12;
      this.renderer
         .renderWheel(
            this.value2,
            this.value3,
            var10 * TEXT_40,
            var9,
            var32,
            TEXT_41,
            0.0F,
            TEXT_42 * this.value5,
            ColorHelper.packArgb(255, 255, 255, TEXT_43)
         );
      float var33 = TEXT_44 * this.value5 * (TEXT_45 + TEXT_46 * var8);
      RenderContext.drawRoundedRectColored(
         this.value2 - var33, this.value3 - var33, var33 * 2.0F, var33 * 2.0F, TEXT_47, var33, ColorHelper.packArgb(222, 229, 242, TEXT_48)
      );
      RenderContext.drawRoundedRect(
         this.value2 - var33, this.value3 - var33, var33 * 2.0F, var33 * 2.0F, var33, ColorHelper.packArgb(7, 11, 19, TEXT_49)
      );
      if (this.count3 != this.count2) {
         this.count2 = this.count3;
         if (this.count3 >= 0) {
            this.value9 = 0.0F;
         }
      }

      this.value9 = this.value9 + (1.0F - this.value9) * (1.0F - (float)Math.exp(-this.value7 * TEXT_50));
      Emote var34 = this.count3 >= 0 && this.count3 < var7 ? Emote.ALL.get(var6 + this.count3) : null;
      if (var34 != null) {
         this.text = var34.title();
      }

      float var35 = var34 == null ? 0.0F : 1.0F;
      this.value8 = this.value8 + (var35 - this.value8) * (1.0F - (float)Math.exp(-this.value7 * TEXT_51));
      if (var34 != null) {
         float var36 = this.smooth(this.value9);
         float var39 = TEXT_52 * this.value5 * (TEXT_53 + TEXT_54 * this.outBack(var36));
         RenderContext.drawTexturedRect(this.value2 - var39 * TEXT_55, this.value3 - var39 * TEXT_56, var39, var39, TEXT_57 * this.value5, var5, var34.icon());
      } else {
         int var37 = Math.max(10, Math.round(TEXT_58 * this.value5));
         String var40 = Translator.translate(EMOTSII2);
         float var42 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var40, var37);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            var40,
            this.value2 - var42 * TEXT_59,
            this.value3 - TEXT_60 * this.value5,
            var37,
            ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
         );
      }

      String var38 = "" + (this.count4 + 1) + pageCount();
      int var41 = Math.max(8, Math.round(TEXT_61 * this.value5));
      float var43 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var38, var41);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var38,
         this.value2 - var43 * TEXT_62,
         this.value3 + TEXT_63 * this.value5,
         var41,
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
      );
      if (this.value8 > TEXT_64 && !this.text.isEmpty()) {
         int var44 = Math.max(9, Math.round(TEXT_65 * this.value5));
         float var45 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), Translator.translate(this.text), var44);
         float var46 = var45 + TEXT_66 * this.value5;
         float var47 = TEXT_67 * this.value5;
         float var48 = this.value2 - var46 * TEXT_68;
         float var49 = this.value3 + this.value4 + TEXT_69 * this.value5;
         float var50 = RenderContext.getValue();
         RenderContext.setValue(var50 * this.value8);
         RenderContext.drawRoundedRectColored(var48, var49, var46, var47, TEXT_70, var47 * TEXT_71, ColorHelper.packArgb(222, 229, 242, TEXT_72));
         RenderContext.drawRoundedRect(var48, var49, var46, var47, var47 * TEXT_73, ColorHelper.packArgb(7, 11, 19, TEXT_74));
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            Translator.translate(this.text),
            this.value2 - var45 * TEXT_75,
            var49 + var47 * TEXT_76 - var44 * TEXT_77 - 1.0F,
            var44,
            ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
         );
         RenderContext.setValue(var50);
      }
   }

   public Screen_9(PlayerEmotes var1, int var2) {
      super(Component.literal(Translator.translate(EMOTSII)));
      this.playerEmotes = var1;
      this.count = var2;
   }

   private float outBack(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F) - 1.0F;
      return 1.0F + TEXT_88 * var2 * var2 * var2 + TEXT_89 * var2 * var2;
   }
}
