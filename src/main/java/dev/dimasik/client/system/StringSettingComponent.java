package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.StringSetting;

public class StringSettingComponent extends SettingComponent<StringSetting> {
   private static final float TEXT_12 = 22.0F;
   private static final float TEXT_22 = 17.0F;
   private static final float TEXT_32 = 22.0F;

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
   }

   @Override
   public void handleKeyInput(int var1) {
   }

   @Override
   public void onValueChanged2() {
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.t3.getName()),
         this.value
            + this.value3 / 2.0F
            - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(Translator.translate(this.t3.getName()), TEXT_22, 0.0F) / 2.0F,
         this.value2 + 1.0F,
         17,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      this.value4 = TEXT_32;
   }

   @Override
   public void incrementValue(String var1, int var2, int var3) {
   }

   public StringSettingComponent(StringSetting var1) {
      super(var1, TEXT_12);
   }
}
