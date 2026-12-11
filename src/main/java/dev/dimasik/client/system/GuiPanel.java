package dev.dimasik.client.system;

import dev.dimasik.client.ui.screen.ClickGuiScreen;
import lombok.Generated;

public abstract class GuiPanel {
   protected final ClickGuiScreen clickGuiScreen;
   protected float value;
   protected float value2;
   protected float value3;
   protected float value4;

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   public void render3(float var1, float var2, int var3) {
   }

   public void handleKeyPress2(int var1) {
   }

   public abstract void update();

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   public boolean handleClick(float var1, float var2, int var3) {
      return false;
   }

   public abstract void render5(float var1, float var2, int var3);

   @Generated
   public float getValue() {
      return this.value;
   }

   protected GuiPanel(ClickGuiScreen var1) {
      this.clickGuiScreen = var1;
   }

   public abstract void updateAnimation(float var1, float var2, float var3);

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public float getValue4() {
      return this.value4;
   }

   public void handleKeyPress3(int var1) {
   }

   @Generated
   public void setValue3(float var1) {
      this.value3 = var1;
   }

   public void render2(float var1, float var2, float var3) {
   }

   @Generated
   public float getValue3() {
      return this.value3;
   }

   public void onCharTyped(String var1, int var2, int var3) {
   }

   @Generated
   public void setValue4(float var1) {
      this.value4 = var1;
   }
}
