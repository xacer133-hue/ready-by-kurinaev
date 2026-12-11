package dev.dimasik.client.system;

import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import lombok.Generated;
import net.minecraft.client.Minecraft;

public abstract class SettingComponent<T extends Setting<?>> {
   private final Animation animation = new Animation();
   protected float value;
   protected float value2;
   protected float value3;
   protected float value4;
   protected T t3;
   private static final float TEXT_1 = 8.0F;
   private static final float TEXT_2 = 0.125F;
   private static final float TEXT_3 = 10.0F;
   private static final float TEXT_4 = 0.125F;
   private static final float TEXT_5 = 5.0F;

   public void render(float var1, float var2, float var3) {
   }

   public void incrementValue(String var1, int var2, int var3) {
   }

   @Generated
   public void setValue6(float var1) {
      this.value = var1;
   }

   public void setEnabled() {
   }

   public boolean mouseClicked3(float var1, float var2, int var3) {
      return false;
   }

   public void handleKeyInput(int var1) {
   }

   @Generated
   public float getValue4() {
      return this.value4;
   }

   public void onMouseReleased(float var1, float var2, int var3) {
   }

   public void onKeyReleased(int var1) {
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   @Generated
   public float getValue22() {
      return this.value;
   }

   @Generated
   public void setValue4(float var1) {
      this.value4 = var1;
   }

   @Generated
   public void setValue3(float var1) {
      this.value3 = var1;
   }

   public abstract void onMouseClick(float var1, float var2, int var3);

   @Generated
   public float getValue2() {
      return this.value2;
   }

   public boolean getEnabled() {
      return false;
   }

   @Generated
   public float getValue3() {
      return this.value3;
   }

   public SettingComponent(T var1) {
      this.t3 = (T)var1;
   }

   public boolean mouseClicked2(float var1, float var2, double var3) {
      return false;
   }

   public SettingComponent(T var1, float var2) {
      this((T)var1);
      this.value4 = var2;
   }

   protected float clampScroll(float var1, float var2) {
      if (Minecraft.getInstance().gui.screen() instanceof ClickGuiScreen var3) {
         float var7 = TEXT_3 + var2 * TEXT_4;
         float var5 = var3.getModuleViewportY() + var7;
         float var6 = var3.getModuleViewportY() + var3.getModuleViewportHeight() - var2 - var7;
         if (var1 > var6) {
            var1 = this.value2 - var2 - TEXT_5;
         }

         return Math.clamp(var1, var5, Math.max(var5, var6));
      } else {
         return var1;
      }
   }

   @Generated
   public Animation getAnimation() {
      return this.animation;
   }

   public abstract void onValueChanged2();

   protected float clampToViewport(float var1, float var2) {
      if (Minecraft.getInstance().gui.screen() instanceof ClickGuiScreen var3) {
         float var7 = TEXT_1 + var2 * TEXT_2;
         float var5 = var3.getModuleViewportX() + var7;
         float var6 = var3.getModuleViewportX() + var3.getModuleViewportWidth() - var2 - var7;
         return Math.clamp(var1, var5, Math.max(var5, var6));
      } else {
         return var1;
      }
   }

   @Generated
   public T getT3() {
      return this.t3;
   }

   public abstract void render4(float var1, float var2, float var3);
}
