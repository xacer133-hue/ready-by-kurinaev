package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class NotificationEntry extends Notification {
   private static final float TEXT_110 = 32.0F;
   private static final float TEXT_210 = 10.0F;
   private static final float TEXT_38 = 20.0F;
   private static final float TEXT_4 = 25.0F;
   private static final Vector4f color = new Vector4f(0.0F);
   private static final Vector4i vector4i = new Vector4i(-1);
   private static final float TEXT_5 = 20.0F;
   private static final float TEXT_6 = 30.0F;
   private final String text;
   private final Integer integer;
   private final ItemStack itemStack;
   private final BatchedItemAtlas.BatchedItemEntry batchedItemEntry = new BatchedItemAtlas.BatchedItemEntry();
   private static final long TEXT_7 = 1500L;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 25.0F;
   private static final float TEXT_10 = 20.0F;
   private static final float TEXT_11 = 30.0F;
   private static final float TEXT_12 = 32.0F;
   private static final String H = "H";
   private static final String I = "I";
   private static final String M = "M";
   private static final float TEXT_13 = 255.0F;
   private static final float TEXT_14 = 9.0F;
   private static final float TEXT_15 = 10.0F;
   private static final float TEXT_16 = 6.0F;
   private static final float TEXT_17 = 20.0F;
   private static final float TEXT_18 = 20.0F;
   private static final float TEXT_19 = 25.0F;
   private static final float TEXT_20 = 15.5F;
   private static final float TEXT_21 = 15.0F;
   private static final float TEXT_22 = 20.0F;
   private static final float TEXT_23 = 15.5F;
   private static final float TEXT_24 = 16.0F;
   private static final float TEXT_25 = 17.0F;
   private static final float TEXT_26 = 14.5F;
   private static final float TEXT_27 = 0.28F;
   private static final float TEXT_28 = 0.72F;
   private static final float TEXT_29 = 5.75F;
   private static final float TEXT_30 = 5.75F;
   private static final float TEXT_31 = 13.5F;
   private static final float TEXT_32 = 1.65F;
   private static final float TEXT_33 = 0.001F;
   private static final float TEXT_34 = 5.75F;
   private static final float TEXT_35 = 5.75F;
   private static final float TEXT_36 = 13.5F;
   private static final float TEXT_37 = 1.65F;
   private static final String H2 = "H";
   private static final String I2 = "I";
   private static final String R = "r";
   private static final String S = "s";

   public NotificationEntry(String var1, Component var2, int var3, ItemStack var4) {
      this(var1, var2, var3, var4, TEXT_7);
   }

   @Generated
   public BatchedItemAtlas.BatchedItemEntry getBatchedItemEntry() {
      return this.batchedItemEntry;
   }

   @Generated
   public Integer getInteger() {
      return this.integer;
   }

   @Override
   public float getWidth() {
      return RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.label.getString(), 14)
         + TEXT_8
         + (this.hasItem() ? TEXT_9 : 0.0F)
         + (this.hasText() ? TEXT_10 : 0.0F)
         + TEXT_11;
   }

   @Override
   public void updateAnimation(float var1, float var2, float var3) {
      this.startAnimation(var3);
      boolean var4 = this.isActive();
      this.animation2.setTargetValue(var4 ? 0.0F : 1.0F);
      this.animation.setTargetValue(this.enabled && var4 ? var3 - 2.0F : var3);
      float var5 = var2 + this.animation.getValue();
      float var6 = this.animation2.getValue();
      float var7 = this.getWidth();

      int var8 = switch (this.text) {
         case H -> ColorHelper.packRgb(22, 251, 27);
         case I -> ColorHelper.packRgb(251, 22, 22);
         case M -> ColorHelper.packRgb(255, 165, 0);
         default -> this.integer;
      };
      float var17 = Mth.clamp(1.0F - (float)this.stopwatch.getElapsed() / (float)this.time, 0.0F, 1.0F);
      RenderContext.setValue(TEXT_13 * var6);
      Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
      Render2D.drawRect(var1, var5 - 1.0F, var7, this.getText12(), TEXT_14);
      float var18 = var1 + TEXT_15;
      if (this.hasItem()) {
         Render2D.drawBatchedItem(var18, var5 - 1.0F + TEXT_16, TEXT_17, TEXT_18, color, vector4i, this.itemStack, this.batchedItemEntry);
         var18 += TEXT_19;
      }

      String var11 = this.getIcon();
      if (!var11.isEmpty()) {
         float var12 = RenderContext.getRightAlignedX(Fonts.getIconFontPacket(), var11, var5 + TEXT_20, TEXT_21);
         Render2D.drawText(Fonts.getIconFontPacket(), var11, var18 + 1.0F, var12 + 1.0F, 12, var8);
         var18 += TEXT_22;
      }

      float var19 = RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), var5 + TEXT_23, TEXT_24);
      Render2D.drawText(
         Fonts.getMediumFontPacket(), this.label, var18, var19, 14, ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
      );
      float var13 = var1 + var7 - TEXT_25;
      float var14 = var5 + TEXT_26;
      int var15 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT), TEXT_27);
      int var16 = ColorHelper.mixColors(var8, ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), TEXT_28);
      Render2D.drawRect(var13 - TEXT_29, var14 - TEXT_30, TEXT_31, TEXT_32, 1.0F, var15);
      if (var17 > TEXT_33) {
         Render2D.drawRect(var13 - TEXT_34, var14 - TEXT_35, TEXT_36, TEXT_37, var17, ThemeManager.getThemeColor2(ThemeColor.MAIN));
      }

      RenderContext.resetValue();
      Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
   }

   public NotificationEntry(String var1, Component var2, int var3) {
      this(var1, var2, var3, ItemStack.EMPTY);
   }

   private boolean hasText() {
      return !this.getIcon().isEmpty();
   }

   public NotificationEntry(String var1, Component var2, int var3, ItemStack var4, long var5) {
      super(var2, var5);
      this.text = var1;
      this.integer = var3;
      this.itemStack = var4 != null && !var4.isEmpty() ? var4.copy() : ItemStack.EMPTY;
   }

   private boolean hasItem() {
      return !this.itemStack.isEmpty();
   }

   @Generated
   public ItemStack getItemStack() {
      return this.itemStack;
   }

   public NotificationEntry(String var1, String var2, int var3) {
      this(var1, Component.literal(var2), var3, ItemStack.EMPTY);
   }

   @Override
   public float getText12() {
      return TEXT_12;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   private String getIcon() {
      return switch (this.text) {
         case H2 -> R;
         case I2 -> S;
         default -> "";
      };
   }
}
