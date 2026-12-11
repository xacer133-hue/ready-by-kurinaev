package dev.dimasik.client.system;

import lombok.Generated;

public class HudElementBase implements MinecraftAccess {
   private final String text;
   protected float value;
   protected float value2;
   protected float value3;
   protected float value4;

   public void endBatch() {
      RenderContext.popMatrices();
   }

   public float getValue2() {
      return this.value2;
   }

   public float getScaledWidth() {
      return this.value3 * GuiScaleUtil.getGuiScale();
   }

   public float getScaledValue() {
      return this.value4 * GuiScaleUtil.getGuiScale();
   }

   public float getLayoutY() {
      return this.value2 + HudLayoutScaler.getOffset(this);
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public void setValue4(float var1) {
      this.value4 = var1;
   }

   @Generated
   public HudElementBase(String var1, float var2, float var3, float var4, float var5) {
      this.text = var1;
      this.value = var2;
      this.value2 = var3;
      this.value3 = var4;
      this.value4 = var5;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   public float getValue3() {
      return this.value3;
   }

   public float getValue4() {
      return this.value4;
   }

   public boolean isVisible() {
      return this.getScaledWidth() > 1.0F && this.getScaledValue() > 1.0F;
   }

   @Generated
   public void setValue3(float var1) {
      this.value3 = var1;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   public void drawBackground() {
      RenderContext.pushMatrix(this.getValue(), this.getLayoutY());
   }
}
