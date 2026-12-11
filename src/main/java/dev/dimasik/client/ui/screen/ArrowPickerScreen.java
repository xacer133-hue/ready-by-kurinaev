package dev.dimasik.client.ui.screen;

import dev.dimasik.client.module.combat.ArrowSwap;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.GuiScaler;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PotionWheelRenderer;
import dev.dimasik.client.system.ArrowSwapScreen;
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

public final class ArrowPickerScreen extends Screen implements MinecraftAccess {
   private static final float value = (float) (Math.PI * 2);
   private final ArrowSwap arrowSwap;
   private final int count;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] values = new float[6];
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
   private static final String ARROWSWAP = "ArrowSwap";
   private static final float TEXT_1 = 720.0F;
   private static final float TEXT_2 = 0.85F;
   private static final float TEXT_3 = 1.55F;
   private static final float TEXT_4 = 0.5F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 132.0F;
   private static final float TEXT_7 = 0.008F;
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 0.78F;
   private static final float TEXT_10 = 0.22F;
   private static final float TEXT_11 = 70.0F;
   private static final float value10 = (float) (Math.PI * 2);
   private static final float TEXT_12 = 0.16F;
   private static final float TEXT_13 = 0.002F;
   private static final float TEXT_14 = 16.0F;
   private static final float TEXT_15 = 0.7F;
   private static final float TEXT_16 = 0.3F;
   private static final float TEXT_17 = 6.0F;
   private static final float value11 = (float) (-Math.PI / 2);
   private static final float TEXT_18 = 0.34F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 4.0F;
   private static final float TEXT_22 = 1.38F;
   private static final float TEXT_23 = 0.32F;
   private static final float TEXT_24 = 0.48F;
   private static final float TEXT_25 = 0.52F;
   private static final float TEXT_26 = 16.0F;
   private static final String TEXT_27 = "+";
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 8.0F;
   private static final float TEXT_31 = 8.0F;
   private static final float TEXT_32 = 46.0F;
   private static final float TEXT_33 = 0.82F;
   private static final float TEXT_34 = 0.18F;
   private static final float TEXT_35 = 12.0F;
   private static final float TEXT_36 = 14.0F;
   private static final float TEXT_37 = 1.55F;
   private static final float TEXT_38 = 0.75F;
   private static final float TEXT_39 = 0.25F;
   private static final float TEXT_40 = 8.0F;
   private static final float TEXT_41 = 8.0F;
   private static final float TEXT_42 = 0.02F;
   private static final float TEXT_43 = 10.0F;
   private static final float TEXT_44 = 28.0F;
   private static final float TEXT_45 = 24.0F;
   private static final float TEXT_46 = 0.5F;
   private static final float TEXT_47 = 14.0F;
   private static final float TEXT_48 = 12.0F;
   private static final float TEXT_49 = 0.5F;
   private static final double TEXT_50 = 230.0;
   private static final float TEXT_51 = 0.5F;
   private static final double TEXT_52 = 100.0;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 0.5F;
   private static final float TEXT_55 = 0.5F;
   private static final float TEXT_56 = 24.0F;
   private static final float TEXT_57 = 18.0F;
   private static final float value12 = (float) (Math.PI / 2);
   private static final float value13 = (float) (Math.PI * 2);
   private static final float value14 = (float) (Math.PI * 2);
   private static final float TEXT_58 = 12.0F;
   private static final float value15 = 1.0E9F;
   private static final float TEXT_59 = 0.05F;
   private static final float TEXT_60 = 12.0F;
   private static final float TEXT_61 = 8.5F;
   private static final float TEXT_62 = 0.008F;
   private static final float TEXT_63 = 255.0F;
   private static final float TEXT_64 = 3.0F;
   private static final float TEXT_65 = 2.70158F;
   private static final float TEXT_66 = 1.70158F;

   public void finish(boolean var1) {
      if (!this.enabled) {
         this.enabled = true;
         this.enabled2 = var1;
         this.arrowSwap.setArrowPickerScreen(this);
         this.minecraft.gui.setScreen(null);
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      float var5 = this.minecraft.getWindow().getScreenWidth();
      float var6 = this.minecraft.getWindow().getScreenHeight();
      this.value5 = Math.clamp(var6 / TEXT_1, TEXT_2, TEXT_3);
      this.value2 = Math.round(var5 * TEXT_4);
      this.value3 = Math.round(var6 * TEXT_5);
      this.value4 = TEXT_6 * this.value5;
      Vector2f var7 = this.clampMouse(WorldToScreen.toGuiCoords(var2, var3));
      this.updateAnimation();
      if (this.enabled && this.value6 < TEXT_7) {
         int var10 = this.count3;
         boolean var9 = this.enabled2;
         this.minecraft.gui.setScreen(null);
         if (var9 && var10 >= 0) {
            this.arrowSwap.selectArrow(var10);
         }
      } else {
         if (!this.enabled) {
            this.count3 = this.selectedAt(var7.x, var7.y);
         }

         float var8 = this.smooth(this.value6);
         RenderContext.setValue(TEXT_8 * var8);
         this.renderWheel(var1, var8);
         RenderContext.resetValue();
      }
   }

   public void onClose() {
      this.finish(false);
   }

   private void warpCursor(float var1, float var2) {
      double var3 = var1 * this.minecraft.getWindow().getScreenWidth() / Math.max(1.0, this.minecraft.getWindow().getWidth());
      double var5 = var2 * this.minecraft.getWindow().getScreenHeight() / Math.max(1.0, this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), var3, var5);
   }

   private void renderWheel(GuiGraphicsExtractor var1, float var2) {
      float var3 = this.minecraft.getWindow().getScreenWidth();
      float var4 = this.minecraft.getWindow().getScreenHeight();
      int var5 = this.arrowSwap.getSize();
      GuiScaler.drawBackground(var3, var4);
      float var6 = this.outBack(var2);
      float var7 = this.value4 * (TEXT_9 + TEXT_10 * var6);
      float var8 = TEXT_11 * this.value5;
      float var9 = value10 / var5;
      this.renderer.copyTexture();

      for (int var10 = 0; var10 < var5; var10++) {
         float var11 = var5 <= 1 ? 0.0F : TEXT_12 * var10 / (var5 - 1.0F);
         float var12 = Math.clamp((this.value6 - var11) / (1.0F - var11), 0.0F, 1.0F);
         float var13 = this.smooth(var12);
         if (!(var13 < TEXT_13)) {
            float var14 = this.outBack(var12);
            float var15 = var10 == this.count3 ? 1.0F : 0.0F;
            this.values[var10] = this.values[var10] + (var15 - this.values[var10]) * (1.0F - (float)Math.exp(-this.value7 * TEXT_14));
            float var16 = this.values[var10];
            float var17 = TEXT_15 + TEXT_16 * var14;
            float var18 = var8 * var17;
            float var19 = var7 * var17 + var16 * TEXT_17 * this.value5;
            float var20 = value11 + var10 * var9 - (1.0F - var13) * TEXT_18;
            boolean var21 = this.arrowSwap.isValidSlot(var10);
            float var22 = var20 + var9 * TEXT_19;
            GuiScaler.renderWheel(this.renderer, this.value2, this.value3, var18, var19, var20, var9, var21, var13, var16, this.value5);
            float var23 = (var18 + var19) * TEXT_20 + var16 * TEXT_21 * this.value5;
            float var24 = this.value2 + (float)Math.cos(var22) * var23;
            float var25 = this.value3 + (float)Math.sin(var22) * var23;
            ItemStack var26 = this.arrowSwap.getArrow(var10);
            float var27 = this.value5 * (TEXT_22 + var16 * TEXT_23) * (TEXT_24 + TEXT_25 * var14);
            if (var26.isEmpty()) {
               int var28 = Math.max(12, Math.round(TEXT_26 * this.value5));
               String var29 = TEXT_27;
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  var29,
                  var24 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var29, var28) * TEXT_28,
                  var25 - TEXT_29 * this.value5,
                  var28,
                  ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), var13)
               );
            } else {
               RenderContext.renderItem(var1, var26, var24 - TEXT_30 * var27, var25 - TEXT_31 * var27, var27, false);
            }
         }
      }

      float var30 = TEXT_32 * this.value5 * (TEXT_33 + TEXT_34 * var6);
      GuiScaler.drawHandle(this.value2, this.value3, var30, this.value5, var2);
      if (this.count3 != this.count2) {
         this.count2 = this.count3;
         if (this.count3 >= 0) {
            this.value9 = 0.0F;
         }
      }

      this.value9 = this.value9 + (1.0F - this.value9) * (1.0F - (float)Math.exp(-this.value7 * TEXT_35));
      ItemStack var31 = this.count3 >= 0 ? this.arrowSwap.getArrow(this.count3) : ItemStack.EMPTY;
      if (!var31.isEmpty()) {
         this.text = var31.getHoverName().getString();
      }

      float var32 = var31.isEmpty() ? 0.0F : 1.0F;
      this.value8 = this.value8 + (var32 - this.value8) * (1.0F - (float)Math.exp(-this.value7 * TEXT_36));
      if (!var31.isEmpty()) {
         float var33 = this.smooth(this.value9);
         float var35 = TEXT_37 * this.value5 * (TEXT_38 + TEXT_39 * this.outBack(var33));
         RenderContext.renderItem(var1, var31, this.value2 - TEXT_40 * var35, this.value3 - TEXT_41 * var35, var35, false);
      }

      if (this.value8 > TEXT_42 && !this.text.isEmpty()) {
         int var34 = Math.max(9, Math.round(TEXT_43 * this.value5));
         float var36 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.text, var34);
         float var37 = var36 + TEXT_44 * this.value5;
         float var38 = TEXT_45 * this.value5;
         float var39 = this.value2 - var37 * TEXT_46;
         float var40 = this.value3 + this.value4 + TEXT_47 * this.value5;
         float var41 = RenderContext.getValue();
         RenderContext.setValue(var41 * this.value8);
         RenderContext.drawRoundedRectColored(var39, var40, var37, var38, TEXT_48, var38 * TEXT_49, ColorHelper.packArgb(222, 229, 242, TEXT_50));
         RenderContext.drawRoundedRect(var39, var40, var37, var38, var38 * TEXT_51, ColorHelper.packArgb(7, 11, 19, TEXT_52));
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            this.text,
            this.value2 - var36 * TEXT_53,
            var40 + var38 * TEXT_54 - var34 * TEXT_55 - 1.0F,
            var34,
            this.count3 >= 0 && !this.arrowSwap.isValidSlot(this.count3)
               ? ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
               : ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
         );
         RenderContext.setValue(var41);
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

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (var1.button() == 0 && this.count3 >= 0) {
         this.minecraft.gui.setScreen(new ArrowSwapScreen(this.arrowSwap, this.count3, this, this.count));
         return true;
      }

      if (var1.button() == 0) {
         this.count3 = this.arrowSwap.reserveSlot();
         return true;
      }

      if (var1.button() == 1) {
         this.arrowSwap.removeSlot(this.count3);
         if (this.count3 >= this.arrowSwap.getSize()) {
            this.count3 = this.arrowSwap.getSize() - 1;
         }

         return true;
      } else {
         return true;
      }
   }

   private float outBack(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F) - 1.0F;
      return 1.0F + TEXT_65 * var2 * var2 * var2 + TEXT_66 * var2 * var2;
   }

   private float smooth(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return var2 * var2 * (TEXT_64 - 2.0F * var2);
   }

   public boolean isPauseScreen() {
      return false;
   }

   public ArrowPickerScreen(ArrowSwap var1, int var2) {
      super(Component.literal(ARROWSWAP));
      this.arrowSwap = var1;
      this.count = var2;
   }

   public boolean renderClosing(GuiGraphicsExtractor var1) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      this.updateAnimation();
      if (this.value6 < TEXT_62) {
         if (this.enabled2 && this.count3 >= 0) {
            this.arrowSwap.selectArrow(this.count3);
         }

         return true;
      } else {
         float var2 = this.smooth(this.value6);
         RenderContext.setValue(TEXT_63 * var2);
         this.renderWheel(var1, var2);
         RenderContext.resetValue();
         return false;
      }
   }

   private int selectedAt(float var1, float var2) {
      int var3 = this.arrowSwap.getSize();
      if (var3 <= 0) {
         return -1;
      }

      float var4 = var1 - this.value2;
      float var5 = var2 - this.value3;
      float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
      if (!(var6 < TEXT_56 * this.value5) && !(var6 > this.value4 + TEXT_57 * this.value5)) {
         float var7 = (float)Math.atan2(var5, var4) + value12;
         if (var7 < 0.0F) {
            var7 += value13;
         }

         return Math.min(var3 - 1, (int)(var7 / value14 * var3));
      } else {
         return -1;
      }
   }

   private Vector2f clampMouse(Vector2f var1) {
      float var2 = var1.x - this.value2;
      float var3 = var1.y - this.value3;
      float var4 = (float)Math.sqrt(var2 * var2 + var3 * var3);
      float var5 = this.value4 + TEXT_58 * this.value5;
      if (!(var4 <= var5) && var4 != 0.0F) {
         float var6 = this.value2 + var2 / var4 * var5;
         float var7 = this.value3 + var3 / var4 * var5;
         this.warpCursor(var6, var7);
         return new Vector2f(var6, var7);
      } else {
         return var1;
      }
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   private int animatedColor(int var1, int var2, int var3, int var4, float var5) {
      return ColorHelper.packArgb(var1, var2, var3, var4 * Math.clamp(var5, 0.0F, 1.0F));
   }

   private void updateAnimation() {
      long var1 = System.nanoTime();
      this.value7 = Math.clamp((float)(var1 - this.time) / value15, 0.0F, TEXT_59);
      this.time = var1;
      float var3 = this.enabled ? 0.0F : 1.0F;
      float var4 = this.enabled ? TEXT_60 : TEXT_61;
      this.value6 = this.value6 + (var3 - this.value6) * (1.0F - (float)Math.exp(-this.value7 * var4));
   }

   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }
}
