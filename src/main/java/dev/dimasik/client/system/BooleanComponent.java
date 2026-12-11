package dev.dimasik.client.system;

import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.BooleanSetting;

public class BooleanComponent extends SettingComponent<BooleanSetting> {
   private final Runnable runnable;
   private static final float TEXT_12 = 28.0F;
   private static final float TEXT_22 = 28.0F;
   private static final float TEXT_32 = 0.8F;
   private static final float TEXT_42 = 0.55F;
   private static final float TEXT_52 = 7.0F;
   private static final float TEXT_6 = 7.0F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 7.0F;
   private static final String TEXT_9 = "}";
   private static final float TEXT_10 = 18.0F;
   private static final float TEXT_11 = 8.0F;

   @Override
   public void onValueChanged2() {
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, this.value, this.value2, this.value3, this.value4)) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.BUTTON);
         this.runnable.run();
      }
   }

   public BooleanComponent(BooleanSetting var1, Runnable var2) {
      super(var1, TEXT_12);
      this.runnable = var2;
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.value4 = TEXT_22;
      boolean var4 = WorldToScreen.isPointInRect(var1, var2, this.value, this.value2, this.value3, this.value4);
      int var5 = ColorHelper.withAlpha(
         var4 ? ThemeManager.getThemeColor2(ThemeColor.SELECTED) : ThemeManager.getThemeColor2(ThemeColor.BACKGROUND),
         var4 ? TEXT_32 : TEXT_42
      );
      int var6 = var4 ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : ThemeManager.getThemeColor2(ThemeColor.OUTLINE);
      int var7 = var4 ? ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT) : ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT);
      RenderContext.drawRoundedRect(this.value, this.value2, this.value3, this.value4, TEXT_52, var5);
      RenderContext.drawRoundedRect(this.value, this.value2, this.value3, this.value4, 1.0F, TEXT_6, var6);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), Translator.translate(this.t3.getName()), this.value + TEXT_7, this.value2 + TEXT_8, 12, var7
      );
      RenderContext.drawText(Fonts.getIconFontPacket(), TEXT_9, this.value + this.value3 - TEXT_10, this.value2 + TEXT_11, 11, var7);
   }
}
