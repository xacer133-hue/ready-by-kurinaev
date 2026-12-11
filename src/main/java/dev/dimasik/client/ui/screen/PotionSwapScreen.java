package dev.dimasik.client.ui.screen;

import dev.dimasik.client.module.misc.PotionSwap;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.GuiScaler;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PotionWheelRenderer;
import dev.dimasik.client.system.Fonts;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public final class PotionSwapScreen extends Screen implements MinecraftAccess {
   private static final float value = (float) (Math.PI * 2);
   private final PotionSwap potionSwap;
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
   private int count2 = -1;
   private int count3 = -1;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private float value9;
   private long time = System.nanoTime();
   private static final String POTIONSWAP = "PotionSwap";
   private static final float TEXT_1 = 720.0F;
   private static final float TEXT_2 = 0.85F;
   private static final float TEXT_3 = 1.65F;
   private static final float TEXT_4 = 0.5F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 116.0F;
   private static final float TEXT_7 = 0.008F;
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 0.76F;
   private static final float TEXT_10 = 0.24F;
   private static final float TEXT_11 = 76.0F;
   private static final float value10 = (float) (Math.PI * 2);
   private static final float TEXT_12 = 0.16F;
   private static final float TEXT_13 = 0.002F;
   private static final float TEXT_14 = 15.0F;
   private static final float TEXT_15 = 0.7F;
   private static final float TEXT_16 = 0.3F;
   private static final float TEXT_17 = 6.0F;
   private static final float value11 = (float) (-Math.PI / 2);
   private static final float TEXT_18 = 0.34F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 1.22F;
   private static final float TEXT_22 = 0.48F;
   private static final float TEXT_23 = 0.52F;
   private static final float TEXT_24 = 0.27F;
   private static final String TEXT_25 = "+";
   private static final float TEXT_26 = 8.0F;
   private static final float TEXT_27 = 16.0F;
   private static final float TEXT_28 = 8.0F;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 0.78F;
   private static final float TEXT_31 = 0.22F;
   private static final float TEXT_32 = 8.0F;
   private static final float TEXT_33 = 0.5F;
   private static final double amount = 4.2E8;
   private static final float TEXT_34 = 0.035F;
   private static final float TEXT_35 = 1.9F;
   private static final float TEXT_36 = 8.0F;
   private static final float TEXT_37 = 13.0F;
   private static final float TEXT_38 = 8.0F;
   private static final String NO_INVENTARE = "нет в инвентаре";
   private static final String OTPUSTI_DLYA_BROSKA = "отпусти для броска";
   private static final float TEXT_39 = 26.0F;
   private static final float TEXT_40 = 8.0F;
   private static final String SKM_DOBAVIT_LMB = "СКМ — добавить   •   ЛКМ — удалить   •   ПКМ — выбрать";
   private static final float TEXT_41 = 25.0F;
   private static final float TEXT_42 = 9.0F;
   private static final float TEXT_43 = 22.0F;
   private static final float TEXT_44 = 13.0F;
   private static final double TEXT_45 = 220.0;
   private static final float TEXT_46 = 13.0F;
   private static final double TEXT_47 = 202.0;
   private static final float TEXT_48 = 13.0F;
   private static final double TEXT_49 = 34.0;
   private static final String VYBERI_ZELE = "Выбери зелье";
   private static final float TEXT_50 = 12.0F;
   private static final float TEXT_51 = 10.0F;
   private static final float TEXT_52 = 10.0F;
   private static final double TEXT_53 = 245.0;
   private static final String INVENTARE_NO_METATELNYKH = "В инвентаре нет метательных зелий";
   private static final float TEXT_54 = 0.5F;
   private static final float TEXT_55 = 43.0F;
   private static final float TEXT_56 = 8.0F;
   private static final double TEXT_57 = 230.0;
   private static final float TEXT_58 = 8.0F;
   private static final double TEXT_59 = 235.0;
   private static final float TEXT_60 = 1.32F;
   private static final float TEXT_61 = 1.14F;
   private static final float TEXT_62 = 0.5F;
   private static final float TEXT_63 = 8.0F;
   private static final float TEXT_64 = 0.5F;
   private static final float TEXT_65 = 8.0F;
   private static final float TEXT_66 = 0.008F;
   private static final float TEXT_67 = 255.0F;
   private static final float TEXT_68 = 35.0F;
   private static final float TEXT_69 = 65.0F;
   private static final float value12 = (float) (Math.PI / 2);
   private static final float value13 = (float) (Math.PI * 2);
   private static final float value14 = (float) (Math.PI * 2);
   private static final float TEXT_70 = 7.0F;
   private static final float TEXT_71 = 11.0F;
   private static final float value15 = 1.0E9F;
   private static final float TEXT_72 = 0.05F;
   private static final float TEXT_73 = 12.0F;
   private static final float TEXT_74 = 8.5F;
   private static final float TEXT_75 = 3.0F;
   private static final float TEXT_76 = 2.70158F;
   private static final float TEXT_77 = 1.70158F;
   private static final float TEXT_78 = 34.0F;
   private static final float TEXT_79 = 5.0F;
   private static final float TEXT_80 = 20.0F;
   private static final float TEXT_81 = 37.0F;
   private static final float TEXT_82 = 10.0F;
   private static final float TEXT_83 = 18.0F;
   private static final float TEXT_84 = 10.0F;
   private static final float TEXT_85 = 18.0F;
   private static final float TEXT_86 = 0.5F;
   private static final float TEXT_87 = 0.5F;

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      float var5 = this.minecraft.getWindow().getScreenWidth();
      float var6 = this.minecraft.getWindow().getScreenHeight();
      this.value6 = Math.clamp(var6 / TEXT_1, TEXT_2, TEXT_3);
      this.value3 = var5 * TEXT_4;
      this.value4 = var6 * TEXT_5;
      this.value5 = TEXT_6 * this.value6;
      if (!this.enabled2) {
         Vector2f var7 = this.clampMouse(WorldToScreen.toGuiCoords(var2, var3));
         this.value7 = var7.x;
         this.value8 = var7.y;
      }

      this.updateAnimation();
      if (this.enabled2 && this.value2 < TEXT_7) {
         int var10 = this.count2;
         boolean var8 = this.enabled3;
         this.minecraft.gui.setScreen(null);
         if (var8) {
            this.potionSwap.startSwap(var10);
         }
      } else {
         this.count2 = this.enabled2 ? this.count2 : (this.enabled ? this.count3 : this.selectedAt(this.value7, this.value8));
         float var9 = this.smooth(this.value2);
         RenderContext.setValue(TEXT_8 * var9);
         this.renderWheel(var1, var9);
         if (this.enabled) {
            this.renderPicker(var1);
         }

         RenderContext.resetValue();
      }
   }

   private void warpCursor(float var1, float var2) {
      double var3 = var1 * this.minecraft.getWindow().getScreenWidth() / Math.max(1.0, this.minecraft.getWindow().getWidth());
      double var5 = var2 * this.minecraft.getWindow().getScreenHeight() / Math.max(1.0, this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), var3, var5);
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      if (var1.button() == this.count) {
         this.finish(true);
         return true;
      } else {
         return super.mouseReleased(var1);
      }
   }

   private int selectedAt(float var1, float var2) {
      float var3 = var1 - this.value3;
      float var4 = var2 - this.value4;
      float var5 = (float)Math.sqrt(var3 * var3 + var4 * var4);
      if (!(var5 < TEXT_68 * this.value6) && !(var5 > this.value5 + TEXT_69 * this.value6)) {
         float var6 = (float)Math.atan2(var4, var3) + value12;
         if (var6 < 0.0F) {
            var6 += value13;
         }

         return Math.min(this.potionSwap.getItemStackList().size() - 1, (int)(var6 / value14 * this.potionSwap.getItemStackList().size()));
      } else {
         return -1;
      }
   }

   private float outBack(float var1) {
      float var2 = this.clamp01(var1) - 1.0F;
      return 1.0F + TEXT_76 * var2 * var2 * var2 + TEXT_77 * var2 * var2;
   }

   private int animatedColor(int var1, int var2, int var3, int var4, float var5) {
      return ColorHelper.packArgb(var1, var2, var3, var4 * this.clamp01(var5));
   }

   public void finish(boolean var1) {
      if (!this.enabled2) {
         this.enabled2 = true;
         this.enabled3 = var1 && !this.enabled;
         this.potionSwap.setPotionSwapScreen(this);
         this.minecraft.gui.setScreen(null);
      }
   }

   private ItemStack centerStack() {
      if (this.count2 >= 0 && this.count2 < this.potionSwap.getItemStackList().size()) {
         ItemStack var1 = this.potionSwap.getItemStackList().get(this.count2);
         if (!var1.isEmpty()) {
            return var1;
         }
      }

      for (ItemStack var2 : this.potionSwap.getItemStackList()) {
         if (!var2.isEmpty()) {
            return var2;
         }
      }

      return ItemStack.EMPTY;
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   private void renderWheel(GuiGraphicsExtractor var1, float var2) {
      float var3 = this.outBack(var2);
      float var4 = this.value5 * (TEXT_9 + TEXT_10 * var3);
      float var5 = TEXT_11 * this.value6;
      GuiScaler.drawBackground(this.minecraft.getWindow().getScreenWidth(), this.minecraft.getWindow().getScreenHeight());
      this.renderer.copyTexture();
      int var6 = this.potionSwap.getItemStackList().size();
      float var7 = value10 / var6;

      for (int var8 = 0; var8 < var6; var8++) {
         float var9 = var6 == 1 ? 0.0F : TEXT_12 * var8 / (var6 - 1.0F);
         float var10 = this.clamp01((this.value2 - var9) / (1.0F - var9));
         float var11 = this.smooth(var10);
         if (!(var11 < TEXT_13)) {
            float var12 = this.outBack(var10);
            float var13 = var8 == this.count2 ? 1.0F : 0.0F;
            this.values[var8] = this.values[var8] + (var13 - this.values[var8]) * (1.0F - (float)Math.exp(-this.value9 * TEXT_14));
            float var14 = this.values[var8];
            float var15 = TEXT_15 + TEXT_16 * var12;
            float var16 = var5 * var15;
            float var17 = var4 * var15 + var14 * TEXT_17 * this.value6;
            float var18 = value11 + var8 * var7 - (1.0F - var11) * TEXT_18;
            ItemStack var19 = this.potionSwap.getItemStackList().get(var8);
            boolean var20 = this.potionSwap.hasPotion(var19);
            GuiScaler.renderWheel(this.renderer, this.value3, this.value4, var16, var17, var18, var7, var20, var11, var14, this.value6);
            float var21 = var18 + var7 * TEXT_19;
            float var22 = (var16 + var17) * TEXT_20;
            float var23 = this.value6 * TEXT_21 * (TEXT_22 + TEXT_23 * var12) * (1.0F + var14 * TEXT_24);
            float var24 = this.value3 + (float)Math.cos(var21) * var22;
            float var25 = this.value4 + (float)Math.sin(var21) * var22;
            if (var19.isEmpty()) {
               this.centered(
                  TEXT_25, var24, var25 - TEXT_26 * this.value6, Math.max(12, Math.round(TEXT_27 * this.value6)), this.animatedColor(106, 132, 154, 220, var11)
               );
            } else {
               RenderContext.renderItem(var1, var19, var24 - TEXT_28 * var23, var25 - TEXT_29 * var23, var23, false);
            }
         }
      }

      float var26 = TEXT_30 + TEXT_31 * var3;
      float var27 = (var5 - TEXT_32 * this.value6) * 2.0F * var26;
      GuiScaler.drawHandle(this.value3, this.value4, var27 * TEXT_33, this.value6, var2);
      ItemStack var28 = this.centerStack();
      if (!var28.isEmpty()) {
         float var29 = 1.0F + (float)Math.sin(System.nanoTime() / amount) * TEXT_34;
         float var30 = this.value6 * TEXT_35 * var26 * var29;
         RenderContext.renderItem(var1, var28, this.value3 - TEXT_36 * var30, this.value4 - TEXT_37 * this.value6 - TEXT_38 * var30, var30, false);
      }

      this.centered(
         this.count2 >= 0 && !this.potionSwap.hasPotion(this.potionSwap.getItemStackList().get(this.count2))
            ? Translator.translate(NO_INVENTARE)
            : Translator.translate(OTPUSTI_DLYA_BROSKA),
         this.value3,
         this.value4 + TEXT_39 * this.value6,
         Math.max(7, Math.round(TEXT_40 * this.value6)),
         this.animatedColor(104, 135, 158, 220, var2)
      );
      this.centered(
         Translator.translate(SKM_DOBAVIT_LMB),
         this.value3,
         this.value4 + var4 + TEXT_41 * this.value6,
         Math.max(8, Math.round(TEXT_42 * this.value6)),
         this.animatedColor(142, 169, 190, 220, var2)
      );
   }

   private float smooth(float var1) {
      float var2 = this.clamp01(var1);
      return var2 * var2 * (TEXT_75 - 2.0F * var2);
   }

   private float clamp01(float var1) {
      return Math.clamp(var1, 0.0F, 1.0F);
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   public boolean isPauseScreen() {
      return false;
   }

   public PotionSwapScreen(PotionSwap var1, int var2) {
      super(Component.literal(POTIONSWAP));
      this.potionSwap = var1;
      this.count = var2;
   }

   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public void onClose() {
      this.finish(false);
   }

   private PotionSwapScreen.GridSlotLayout pickerLayout(int var1) {
      byte var2 = 5;
      int var3 = Math.max(1, (var1 + var2 - 1) / var2);
      float var4 = TEXT_78 * this.value6;
      float var5 = TEXT_79 * this.value6;
      float var6 = var2 * var4 + (var2 - 1) * var5 + TEXT_80 * this.value6;
      float var7 = TEXT_81 * this.value6 + var3 * var4 + Math.max(0, var3 - 1) * var5 + TEXT_82 * this.value6;
      float var8 = this.value3 + this.value5 + TEXT_83 * this.value6;
      if (var8 + var6 > this.minecraft.getWindow().getScreenWidth() - TEXT_84 * this.value6) {
         var8 = this.value3 - this.value5 - TEXT_85 * this.value6 - var6;
      }

      return new PotionSwapScreen.GridSlotLayout(var8, this.value4 - var7 * TEXT_86, var6, var7, var4, var5, var2);
   }

   private void updateAnimation() {
      long var1 = System.nanoTime();
      float var3 = Math.clamp((float)(var1 - this.time) / value15, 0.0F, TEXT_72);
      this.time = var1;
      this.value9 = var3;
      float var4 = this.enabled2 ? 0.0F : 1.0F;
      float var5 = 1.0F - (float)Math.exp(-var3 * (this.enabled2 ? TEXT_73 : TEXT_74));
      this.value2 = this.value2 + (var4 - this.value2) * var5;
   }

   private void centered(String var1, float var2, float var3, int var4, int var5) {
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), var1, var2 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var4) * TEXT_87, var3, var4, var5
      );
   }

   private Vector2f clampMouse(Vector2f var1) {
      if (!this.enabled) {
         float var8 = var1.x - this.value3;
         float var9 = var1.y - this.value4;
         float var10 = (float)Math.sqrt(var8 * var8 + var9 * var9);
         float var11 = this.value5 + TEXT_71 * this.value6;
         if (!(var10 <= var11) && var10 != 0.0F) {
            float var6 = this.value3 + var8 / var10 * var11;
            float var7 = this.value4 + var9 / var10 * var11;
            this.warpCursor(var6, var7);
            return new Vector2f(var6, var7);
         } else {
            return var1;
         }
      } else {
         PotionSwapScreen.GridSlotLayout var2 = this.pickerLayout(Math.min(15, this.potionSwap.collectPotions().size()));
         float var3 = TEXT_70 * this.value6;
         float var4 = Math.clamp(
            var1.x, Math.min(this.value3 - this.value5 - var3, var2.x - var3), Math.max(this.value3 + this.value5 + var3, var2.x + var2.width + var3)
         );
         float var5 = Math.clamp(
            var1.y, Math.min(this.value4 - this.value5 - var3, var2.y - var3), Math.max(this.value4 + this.value5 + var3, var2.y + var2.height + var3)
         );
         if (var4 != var1.x || var5 != var1.y) {
            this.warpCursor(var4, var5);
         }

         return new Vector2f(var4, var5);
      }
   }

   private void renderPicker(GuiGraphicsExtractor var1) {
      List var2 = this.potionSwap.collectPotions();
      int var3 = Math.min(15, var2.size());
      PotionSwapScreen.GridSlotLayout var4 = this.pickerLayout(var3);
      RenderContext.drawRoundedRectColored(var4.x, var4.y, var4.width, var4.height, TEXT_43, TEXT_44 * this.value6, ColorHelper.packArgb(255, 255, 255, TEXT_45));
      RenderContext.drawRoundedRect(var4.x, var4.y, var4.width, var4.height, TEXT_46 * this.value6, ColorHelper.packArgb(4, 7, 12, TEXT_47));
      RenderContext.drawRoundedRect(
         var4.x, var4.y, var4.width, var4.height, this.value6, TEXT_48 * this.value6, ColorHelper.packArgb(116, 207, 248, TEXT_49)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(VYBERI_ZELE),
         var4.x + TEXT_50 * this.value6,
         var4.y + TEXT_51 * this.value6,
         Math.max(9, Math.round(TEXT_52 * this.value6)),
         ColorHelper.packArgb(226, 244, 255, TEXT_53)
      );
      if (var2.isEmpty()) {
         this.centered(
            Translator.translate(INVENTARE_NO_METATELNYKH),
            var4.x + var4.width * TEXT_54,
            var4.y + TEXT_55 * this.value6,
            Math.max(7, Math.round(TEXT_56 * this.value6)),
            ColorHelper.packArgb(113, 137, 157, TEXT_57)
         );
      } else {
         for (int var5 = 0; var5 < var3; var5++) {
            float var6 = var4.cellX(var5);
            float var7 = var4.cellY(var5);
            boolean var8 = WorldToScreen.isPointInRect(this.value7, this.value8, var6, var7, var4.cell, var4.cell);
            RenderContext.drawRoundedRect(
               var6,
               var7,
               var4.cell,
               var4.cell,
               TEXT_58 * this.value6,
               var8 ? ColorHelper.packArgb(18, 55, 76, TEXT_59) : ColorHelper.packArgb(16, 23, 34, 0.0)
            );
            float var9 = this.value6 * (var8 ? TEXT_60 : TEXT_61);
            RenderContext.renderItem(
               var1, (ItemStack)var2.get(var5), var6 + var4.cell * TEXT_62 - TEXT_63 * var9, var7 + var4.cell * TEXT_64 - TEXT_65 * var9, var9, false
            );
         }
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

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
      if (var1.button() == 2) {
         this.count2 = this.potionSwap.allocateSlot();
         return true;
      }

      if (var1.button() == 1 && this.count2 >= 0) {
         this.count3 = this.count2;
         this.enabled = true;
         return true;
      }

      if (var1.button() == 0 && this.enabled) {
         List var4 = this.potionSwap.collectPotions();
         int var5 = Math.min(15, var4.size());
         int var6 = this.pickerLayout(var5).findHoveredCell(var3.x, var3.y, var5);
         if (var6 >= 0) {
            this.potionSwap.setSlotItem(this.count3, (ItemStack)var4.get(var6));
            this.enabled = false;
            this.count2 = this.count3;
         }

         return true;
      } else if (var1.button() == 0 && this.count2 >= 0) {
         this.potionSwap.removePotion(this.count2);
         this.count2 = -1;
         return true;
      } else {
         return true;
      }
   }

   public boolean renderClosing(GuiGraphicsExtractor var1) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      this.updateAnimation();
      if (this.value2 < TEXT_66) {
         if (this.enabled3) {
            this.potionSwap.startSwap(this.count2);
         }

         return true;
      } else {
         float var2 = this.smooth(this.value2);
         RenderContext.setValue(TEXT_67 * var2);
         this.renderWheel(var1, var2);
         RenderContext.resetValue();
         return false;
      }
   }

   private record GridSlotLayout(float x, float y, float width, float height, float cell, float gap, int columns) {
      public float cellX(int var1) {
         return this.x + 10.0F * (this.cell / 34.0F) + var1 % this.columns * (this.cell + this.gap);
      }

      public int findHoveredCell(float var1, float var2, int var3) {
         for (int var4 = 0; var4 < var3; var4++) {
            if (WorldToScreen.isPointInRect(var1, var2, this.cellX(var4), this.cellY(var4), this.cell, this.cell)) {
               return var4;
            }
         }

         return -1;
      }

      public float cellY(int var1) {
         return this.y + 37.0F * (this.cell / 34.0F) + var1 / this.columns * (this.cell + this.gap);
      }
   }
}
