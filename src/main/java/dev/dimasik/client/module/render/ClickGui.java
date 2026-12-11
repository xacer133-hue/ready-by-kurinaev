package dev.dimasik.client.module.render;

import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.ClickGuiConfig;
import lombok.Generated;

public class ClickGui extends Module {
   private final CheckboxSetting blik;
   private final SliderSetting speedAnimations;
   private final CheckboxSetting fonovyySheyder;
   private static final String CLICKGUI = "ClickGui";
   private static final String MAIN_MENU_CHITA = "Главное меню чита";
   private static final String BLIK = "Блик";
   private static final String SPEED_ANIMATIONS = "Скорость анимации";
   private static final float TEXT_12 = 0.1F;
   private static final float TEXT_22 = 3.0F;
   private static final float TEXT_32 = 0.1F;
   private static final String FONOVYY_SHEYDER = "Фоновый шейдер";
   private static final String INTERFACE = "Interface";
   private static final String INTERFACE2 = "Interface";
   private static final String INTERFACE3 = "Interface";
   private static final String INTERFACE4 = "Interface";
   private static final String SETTINGS4 = "Settings";
   private static final String SETTINGS22 = "Settings";
   private static final String SETTINGS32 = "Settings";
   private static final String YAZYK = "Язык";
   private static final String ENGLISH = "English";
   private static final String YAZYK2 = "Язык";
   private static final float TEXT_42 = 0.1F;
   private static final float TEXT_5 = 2000.0F;
   private static final float TEXT_6 = 0.55F;
   private static final float TEXT_7 = 255.0F;
   private static final float TEXT_8 = 0.001F;
   private static final float TEXT_9 = 0.45F;

   public float getAnimationPhase() {
      float var1 = Math.max(TEXT_42, this.speedAnimations.getValue());
      float var2 = TEXT_5 / var1;
      return (float)(System.currentTimeMillis() % (long)var2) / var2;
   }

   @Override
   public void toggle() {
      this.applyLanguage();
      mc.gui.setScreen(DimasikClient.getDimasikClient().getManager().getClickGuiScreen());
   }

   public boolean isShaderEnabled() {
      return this.fonovyySheyder.getValue();
   }

   @Generated
   public SliderSetting getSpeedAnimations() {
      return this.speedAnimations;
   }

   public float getScaledTextSize() {
      return TEXT_6 * (RenderContext.getValue() / TEXT_7);
   }

   public boolean isBlurEnabled() {
      return this.blik.getValue();
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      if (var1 != null) {
         if (var1.has(INTERFACE2) && var1.get(INTERFACE3).isJsonObject()) {
            ClickGuiConfig.load(var1.getAsJsonObject(INTERFACE4));
         } else if (var1.has(SETTINGS4) && var1.get(SETTINGS22).isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject(SETTINGS32);
            if (var2.has(YAZYK)) {
               ClickGuiConfig.setLanguage(ENGLISH.equals(var2.get(YAZYK2).getAsString()));
            }
         }

         this.applyLanguage();
      }
   }

   public ClickGui() {
      super(CLICKGUI, MAIN_MENU_CHITA, Category.RENDER);
      this.blik = new CheckboxSetting(BLIK, false);
      this.speedAnimations = new SliderSetting(SPEED_ANIMATIONS, 1.0F, TEXT_12, TEXT_22).setValue4(TEXT_32).visibleWhen(this.blik::getValue);
      this.fonovyySheyder = new CheckboxSetting(FONOVYY_SHEYDER, true);
      this.getKeyBind().setKey(344);
      this.addSettings(this.speedAnimations, this.fonovyySheyder);
   }

   public void applyLanguage() {
      Translator.setEnabled(this.isConfigEnabled());
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = super.toJson();
      var1.add(INTERFACE, ClickGuiConfig.serialize());
      return var1;
   }

   @Generated
   public CheckboxSetting getBlik() {
      return this.blik;
   }

   public void renderScrollbar(float var1, float var2, float var3, float var4, float var5) {
      if (this.isBlurEnabled()) {
         float var6 = this.getScaledTextSize();
         if (!(var6 <= TEXT_8)) {
            RenderContext.drawRoundedRect(var1, var2, var3, var4, this.getAnimationPhase(), var6, TEXT_9, var5);
         }
      }
   }

   @Generated
   public CheckboxSetting getFonovyySheyder() {
      return this.fonovyySheyder;
   }

   public boolean isConfigEnabled() {
      return ClickGuiConfig.getEnabled3();
   }
}
