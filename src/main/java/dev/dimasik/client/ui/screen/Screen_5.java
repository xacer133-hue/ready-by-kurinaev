package dev.dimasik.client.ui.screen;

import dev.dimasik.client.module.combat.AutoSwap;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.GuiScaler;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PotionWheelRenderer;
import dev.dimasik.client.system.AutoSwapScreen;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public final class Screen_5 extends Screen implements MinecraftAccess {
   private static final int TEXT_1 = 3;
   private static final float value = (float) (Math.PI * 2);
   private final AutoSwap autoSwap;
   private final int count;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] values = new float[3];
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
   private boolean enabled;
   private boolean enabled2;
   private long time = System.nanoTime();
   private static final String AUTOSWAP = "AutoSwap";
   private static final float TEXT_2 = 720.0F;
   private static final float TEXT_3 = 0.85F;
   private static final float TEXT_4 = 1.55F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 132.0F;
   private static final float TEXT_8 = 0.008F;
   private static final float TEXT_9 = 255.0F;
   private static final float TEXT_10 = 0.78F;
   private static final float TEXT_11 = 0.22F;
   private static final float TEXT_12 = 70.0F;
   private static final float value10 = (float) (Math.PI * 2.0 / 3.0);
   private static final float TEXT_13 = 0.16F;
   private static final float TEXT_14 = 0.002F;
   private static final float TEXT_15 = 16.0F;
   private static final float TEXT_16 = 0.7F;
   private static final float TEXT_17 = 0.3F;
   private static final float TEXT_18 = 6.0F;
   private static final float value11 = (float) (-Math.PI / 2);
   private static final float TEXT_19 = 0.34F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 0.5F;
   private static final float TEXT_22 = 4.0F;
   private static final float TEXT_23 = 1.38F;
   private static final float TEXT_24 = 0.32F;
   private static final float TEXT_25 = 0.48F;
   private static final float TEXT_26 = 0.52F;
   private static final float TEXT_27 = 16.0F;
   private static final String TEXT_28 = "+";
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 8.0F;
   private static final float TEXT_31 = 8.0F;
   private static final float TEXT_32 = 8.0F;
   private static final float TEXT_33 = 46.0F;
   private static final float TEXT_34 = 0.82F;
   private static final float TEXT_35 = 0.18F;
   private static final float TEXT_36 = 12.0F;
   private static final float TEXT_37 = 14.0F;
   private static final float TEXT_38 = 1.55F;
   private static final float TEXT_39 = 0.75F;
   private static final float TEXT_40 = 0.25F;
   private static final float TEXT_41 = 8.0F;
   private static final float TEXT_42 = 8.0F;
   private static final float TEXT_43 = 0.02F;
   private static final float TEXT_44 = 10.0F;
   private static final float TEXT_45 = 28.0F;
   private static final float TEXT_46 = 24.0F;
   private static final float TEXT_47 = 0.5F;
   private static final float TEXT_48 = 14.0F;
   private static final float TEXT_49 = 12.0F;
   private static final float TEXT_50 = 0.5F;
   private static final double TEXT_51 = 230.0;
   private static final float TEXT_52 = 0.5F;
   private static final double TEXT_53 = 100.0;
   private static final float TEXT_54 = 0.5F;
   private static final float TEXT_55 = 0.5F;
   private static final float TEXT_56 = 0.5F;
   private static final float TEXT_57 = 24.0F;
   private static final float TEXT_58 = 18.0F;
   private static final float value12 = (float) (Math.PI / 2);
   private static final float value13 = (float) (Math.PI * 2);
   private static final float value14 = (float) (Math.PI * 2);
   private static final float TEXT_59 = 3.0F;
   private static final float TEXT_60 = 12.0F;
   private static final float value15 = 1.0E9F;
   private static final float TEXT_61 = 0.05F;
   private static final float TEXT_62 = 12.0F;
   private static final float TEXT_63 = 8.5F;
   private static final float TEXT_64 = 0.008F;
   private static final float TEXT_65 = 255.0F;
   private static final float TEXT_66 = 3.0F;
   private static final float TEXT_67 = 2.70158F;
   private static final float TEXT_68 = 1.70158F;

   private Vector2f clampMouse(Vector2f var1) {
      float var2 = var1.x - this.value2;
      float var3 = var1.y - this.value3;
      float var4 = (float)Math.sqrt(var2 * var2 + var3 * var3);
      float var5 = this.value4 + TEXT_60 * this.value5;
      if (!(var4 <= var5) && var4 != 0.0F) {
         float var6 = this.value2 + var2 / var4 * var5;
         float var7 = this.value3 + var3 / var4 * var5;
         this.warpCursor(var6, var7);
         return new Vector2f(var6, var7);
      } else {
         return var1;
      }
   }

   public void onClose() {
      this.finish(false);
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   private float smooth(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return var2 * var2 * (TEXT_66 - 2.0F * var2);
   }

   private int animatedColor(int var1, int var2, int var3, int var4, float var5) {
      return ColorHelper.packArgb(var1, var2, var3, var4 * Math.clamp(var5, 0.0F, 1.0F));
   }

   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public void finish(boolean var1) {
      if (!this.enabled) {
         this.enabled = true;
         this.enabled2 = var1;
         this.autoSwap.setScreen_5(this);
         this.minecraft.gui.setScreen(null);
      }
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   private void updateAnimation() {
      long var1 = System.nanoTime();
      this.value7 = Math.clamp((float)(var1 - this.time) / value15, 0.0F, TEXT_61);
      this.time = var1;
      float var3 = this.enabled ? 0.0F : 1.0F;
      float var4 = this.enabled ? TEXT_62 : TEXT_63;
      this.value6 = this.value6 + (var3 - this.value6) * (1.0F - (float)Math.exp(-this.value7 * var4));
   }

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
         int var10 = this.count3;
         boolean var9 = this.enabled2;
         this.minecraft.gui.setScreen(null);
         if (var9 && var10 >= 0) {
            this.autoSwap.swapItem(var10);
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

   private void renderWheel(GuiGraphicsExtractor var1, float var2) {
      float var3 = this.minecraft.getWindow().getScreenWidth();
      float var4 = this.minecraft.getWindow().getScreenHeight();
      GuiScaler.drawBackground(var3, var4);
      float var5 = this.outBack(var2);
      float var6 = this.value4 * (TEXT_10 + TEXT_11 * var5);
      float var7 = TEXT_12 * this.value5;
      float var8 = value10;
      this.renderer.copyTexture();

      for (int var9 = 0; var9 < 3; var9++) {
         float var10 = TEXT_13 * var9 / 2.0F;
         float var11 = Math.clamp((this.value6 - var10) / (1.0F - var10), 0.0F, 1.0F);
         float var12 = this.smooth(var11);
         if (!(var12 < TEXT_14)) {
            float var13 = this.outBack(var11);
            float var14 = var9 == this.count3 ? 1.0F : 0.0F;
            this.values[var9] = this.values[var9] + (var14 - this.values[var9]) * (1.0F - (float)Math.exp(-this.value7 * TEXT_15));
            float var15 = this.values[var9];
            float var16 = TEXT_16 + TEXT_17 * var13;
            float var17 = var7 * var16;
            float var18 = var6 * var16 + var15 * TEXT_18 * this.value5;
            float var19 = value11 + var9 * var8 - (1.0F - var12) * TEXT_19;
            boolean var20 = this.autoSwap.isValidSlot(var9);
            float var21 = var19 + var8 * TEXT_20;
            GuiScaler.renderWheel(this.renderer, this.value2, this.value3, var17, var18, var19, var8, var20, var12, var15, this.value5);
            float var22 = (var17 + var18) * TEXT_21 + var15 * TEXT_22 * this.value5;
            float var23 = this.value2 + (float)Math.cos(var21) * var22;
            float var24 = this.value3 + (float)Math.sin(var21) * var22;
            ItemStack var25 = this.autoSwap.getStack(var9);
            float var26 = this.value5 * (TEXT_23 + var15 * TEXT_24) * (TEXT_25 + TEXT_26 * var13);
            if (var25.isEmpty()) {
               int var27 = Math.max(12, Math.round(TEXT_27 * this.value5));
               String var28 = TEXT_28;
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  var28,
                  var23 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var28, var27) * TEXT_29,
                  var24 - TEXT_30 * this.value5,
                  var27,
                  ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), var12)
               );
            } else {
               RenderContext.renderItem(var1, var25, var23 - TEXT_31 * var26, var24 - TEXT_32 * var26, var26, false);
            }
         }
      }

      float var29 = TEXT_33 * this.value5 * (TEXT_34 + TEXT_35 * var5);
      GuiScaler.drawHandle(this.value2, this.value3, var29, this.value5, var2);
      if (this.count3 != this.count2) {
         this.count2 = this.count3;
         if (this.count3 >= 0) {
            this.value9 = 0.0F;
         }
      }

      this.value9 = this.value9 + (1.0F - this.value9) * (1.0F - (float)Math.exp(-this.value7 * TEXT_36));
      ItemStack var30 = this.count3 >= 0 ? this.autoSwap.getStack(this.count3) : ItemStack.EMPTY;
      if (!var30.isEmpty()) {
         this.text = var30.getHoverName().getString();
      }

      float var31 = var30.isEmpty() ? 0.0F : 1.0F;
      this.value8 = this.value8 + (var31 - this.value8) * (1.0F - (float)Math.exp(-this.value7 * TEXT_37));
      if (!var30.isEmpty()) {
         float var32 = this.smooth(this.value9);
         float var34 = TEXT_38 * this.value5 * (TEXT_39 + TEXT_40 * this.outBack(var32));
         RenderContext.renderItem(var1, var30, this.value2 - TEXT_41 * var34, this.value3 - TEXT_42 * var34, var34, false);
      }

      if (this.value8 > TEXT_43 && !this.text.isEmpty()) {
         int var33 = Math.max(9, Math.round(TEXT_44 * this.value5));
         float var35 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.text, var33);
         float var36 = var35 + TEXT_45 * this.value5;
         float var37 = TEXT_46 * this.value5;
         float var38 = this.value2 - var36 * TEXT_47;
         float var39 = this.value3 + this.value4 + TEXT_48 * this.value5;
         float var40 = RenderContext.getValue();
         RenderContext.setValue(var40 * this.value8);
         RenderContext.drawRoundedRectColored(var38, var39, var36, var37, TEXT_49, var37 * TEXT_50, ColorHelper.packArgb(222, 229, 242, TEXT_51));
         RenderContext.drawRoundedRect(var38, var39, var36, var37, var37 * TEXT_52, ColorHelper.packArgb(7, 11, 19, TEXT_53));
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            this.text,
            this.value2 - var35 * TEXT_54,
            var39 + var37 * TEXT_55 - var33 * TEXT_56 - 1.0F,
            var33,
            this.count3 >= 0 && !this.autoSwap.isValidSlot(this.count3)
               ? ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
               : ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
         );
         RenderContext.setValue(var40);
      }
   }

   public boolean isPauseScreen() {
      return false;
   }

   private float outBack(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F) - 1.0F;
      return 1.0F + TEXT_67 * var2 * var2 * var2 + TEXT_68 * var2 * var2;
   }

   public boolean renderClosing(GuiGraphicsExtractor var1) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      this.updateAnimation();
      if (this.value6 < TEXT_64) {
         if (this.enabled2 && this.count3 >= 0) {
            this.autoSwap.swapItem(this.count3);
         }

         return true;
      } else {
         float var2 = this.smooth(this.value6);
         RenderContext.setValue(TEXT_65 * var2);
         this.renderWheel(var1, var2);
         RenderContext.resetValue();
         return false;
      }
   }

   public Screen_5(AutoSwap var1, int var2) {
      super(Component.literal(AUTOSWAP));
      this.autoSwap = var1;
      this.count = var2;
   }

   public boolean keyReleased(KeyEvent var1) {
      if (var1.key() == this.count) {
         this.finish(true);
         return true;
      } else {
         return super.keyReleased(var1);
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if ((var1.button() == 0 || var1.button() == 1) && this.count3 >= 0) {
         this.minecraft.gui.setScreen(new AutoSwapScreen(this.autoSwap, this.count3, this, this.count));
      }

      return true;
   }

   private int selectedAt(float var1, float var2) {
      float var3 = var1 - this.value2;
      float var4 = var2 - this.value3;
      float var5 = (float)Math.sqrt(var3 * var3 + var4 * var4);
      if (!(var5 < TEXT_57 * this.value5) && !(var5 > this.value4 + TEXT_58 * this.value5)) {
         float var6 = (float)Math.atan2(var4, var3) + value12;
         if (var6 < 0.0F) {
            var6 += value13;
         }

         return Math.min(2, (int)(var6 / value14 * TEXT_59));
      } else {
         return -1;
      }
   }

   private void warpCursor(float var1, float var2) {
      double var3 = var1 * this.minecraft.getWindow().getScreenWidth() / Math.max(1.0, this.minecraft.getWindow().getWidth());
      double var5 = var2 * this.minecraft.getWindow().getScreenHeight() / Math.max(1.0, this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), var3, var5);
   }
}
