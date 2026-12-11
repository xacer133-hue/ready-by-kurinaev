package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorGradeEffect;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;

public class Saturation extends Module {
   private final SliderSetting strengthEffekta;
   private final SliderSetting ekspozitsiya;
   private final SliderSetting kontrastnost;
   private final SliderSetting nasyschennost;
   private final SliderSetting sochnostTsvetov;
   private final SliderSetting gamma;
   private final SliderSetting temperatura;
   private final SliderSetting ottenok;
   private final SliderSetting rezkost;
   private final SliderSetting vinetka;
   private final EventListener<Render2DEvent> eventListener;
   private static final String SATURATION = "Saturation";
   private static final String TEXT_19 = "Расширенная цветокоррекция игры";
   private static final String STRENGTH_EFFEKTA = "Сила эффекта";
   private static final float TEXT_22 = 0.05F;
   private static final String EKSPOZITSIYA = "Экспозиция";
   private static final float TEXT_32 = -2.0F;
   private static final float TEXT_42 = 0.05F;
   private static final String KONTRASTNOST = "Контрастность";
   private static final float TEXT_5 = -1.0F;
   private static final float TEXT_6 = 0.05F;
   private static final String NASYSCHENNOST = "Насыщенность";
   private static final float TEXT_7 = -1.0F;
   private static final float TEXT_8 = 0.05F;
   private static final String SOCHNOST_TSVETOV = "Сочность цветов";
   private static final float TEXT_9 = -1.0F;
   private static final float TEXT_10 = 0.05F;
   private static final String GAMMA = "Гамма";
   private static final float TEXT_11 = -1.0F;
   private static final float TEXT_12 = 0.05F;
   private static final String TEMPERATURA = "Температура";
   private static final float TEXT_13 = -1.0F;
   private static final float TEXT_14 = 0.05F;
   private static final String OTTENOK = "Оттенок";
   private static final float TEXT_15 = -1.0F;
   private static final float TEXT_16 = 0.05F;
   private static final String REZKOST = "Резкость";
   private static final float TEXT_17 = 0.05F;
   private static final String VINETKA = "Виньетка";
   private static final float TEXT_18 = 0.05F;

   public void apply(Render2DEvent var1) {
      if (mc.level != null && mc.player != null) {
         ColorGradeEffect.colorGradeEffect
            .render(
               this.strengthEffekta.getValue(),
               this.ekspozitsiya.getValue(),
               this.kontrastnost.getValue(),
               this.nasyschennost.getValue(),
               this.sochnostTsvetov.getValue(),
               this.gamma.getValue(),
               this.temperatura.getValue(),
               this.ottenok.getValue(),
               this.rezkost.getValue(),
               this.vinetka.getValue()
            );
      }
   }

   public Saturation() {
      super(SATURATION, TEXT_19, Category.RENDER);
      this.strengthEffekta = new SliderSetting(STRENGTH_EFFEKTA, 0.0F, 0.0F, 1.0F).setValue4(TEXT_22);
      this.ekspozitsiya = new SliderSetting(EKSPOZITSIYA, 0.0F, TEXT_32, 2.0F).setValue4(TEXT_42);
      this.kontrastnost = new SliderSetting(KONTRASTNOST, 0.0F, TEXT_5, 1.0F).setValue4(TEXT_6);
      this.nasyschennost = new SliderSetting(NASYSCHENNOST, 0.0F, TEXT_7, 2.0F).setValue4(TEXT_8);
      this.sochnostTsvetov = new SliderSetting(SOCHNOST_TSVETOV, 0.0F, TEXT_9, 1.0F).setValue4(TEXT_10);
      this.gamma = new SliderSetting(GAMMA, 0.0F, TEXT_11, 1.0F).setValue4(TEXT_12);
      this.temperatura = new SliderSetting(TEMPERATURA, 0.0F, TEXT_13, 1.0F).setValue4(TEXT_14);
      this.ottenok = new SliderSetting(OTTENOK, 0.0F, TEXT_15, 1.0F).setValue4(TEXT_16);
      this.rezkost = new SliderSetting(REZKOST, 0.0F, 0.0F, 1.0F).setValue4(TEXT_17);
      this.vinetka = new SliderSetting(VINETKA, 0.0F, 0.0F, 1.0F).setValue4(TEXT_18);
      this.eventListener = this::apply;
      this.addSettings(this.strengthEffekta, this.ekspozitsiya, this.kontrastnost, this.nasyschennost, this.sochnostTsvetov, this.gamma, this.temperatura, this.ottenok, this.rezkost, this.vinetka);
   }
}
