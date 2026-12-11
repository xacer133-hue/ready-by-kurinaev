package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public final class EntityEspStyle {
   public static final String NORMAL = "Обычный";
   public static final String KOSMOS = "Космос";
   public static final String PLAZMA = "Плазма";
   public static final String STEKLO = "Стекло";
   public static final String OBYCHNOE = "Обычное";
   public static final String MYAGKIY_NEON = "Мягкий неон";
   public static final String DYMCHATAYA_AURA = "Дымчатая аура";
   public static final String ENERGOPOTOK = "Энергопоток";
   private final String text;
   private final String text2;
   private final EntityEspStyle.EspEntityKind espEntityKind;
   private final List<Setting<?>> settingList = new ArrayList<>();
   private final CheckboxSetting checkboxSetting;
   private final CheckboxSetting checkboxSetting2;
   private final CheckboxSetting checkboxSetting3;
   private final CheckboxSetting checkboxSetting4;
   private final CheckboxSetting checkboxSetting5;
   private final CheckboxSetting checkboxSetting6;
   private final MultiChoiceSetting multiChoiceSetting;
   private final ColorSetting colorSetting;
   private final SliderSetting sliderSetting;
   private final CheckboxSetting checkboxSetting7;
   private final ColorSetting colorSetting2;
   private final SliderSetting sliderSetting2;
   private final CheckboxSetting checkboxSetting8;
   private final SliderSetting sliderSetting3;
   private final SliderSetting sliderSetting4;
   private final MultiChoiceSetting multiChoiceSetting2;
   private final SliderSetting sliderSetting5;
   private final SliderSetting sliderSetting6;
   private final SliderSetting sliderSetting7;
   private final SliderSetting sliderSetting8;
   private final SliderSetting sliderSetting9;
   private final SliderSetting sliderSetting10;
   private final SliderSetting sliderSetting11;
   private final SliderSetting sliderSetting12;
   private final CheckboxSetting checkboxSetting9;
   private final ColorSetting colorSetting3;
   private final ColorSetting colorSetting4;
   private final SliderSetting sliderSetting13;
   private static final String OTOBRAZHAT = "Отображать";
   private static final String NIK = "Ник";
   private static final String ARMOR = "Броня";
   private static final String ZACHAROVANIYA = "Зачарования";
   private static final String COLOR_UNDER_TEMU = "Цвет под тему";
   private static final String ZALIVKA = "Заливка";
   private static final String MODE_ZALIVKI = "Режим заливки";
   private static final String NORMAL2 = "Обычный";
   private static final String KOSMOS2 = "Космос";
   private static final String PLAZMA2 = "Плазма";
   private static final String STEKLO2 = "Стекло";
   private static final String COLOR_ZALIVKI = "Цвет заливки";
   private static final String OPACITY_ZALIVKI = "Прозрачность заливки";
   private static final float TEXT_1 = 0.45F;
   private static final float TEXT_2 = 0.05F;
   private static final float TEXT_3 = 0.05F;
   private static final String OUTLINE = "Обводка";
   private static final String GLOW = "Свечение";
   private static final String VID_SVECHENIYA = "Вид свечения";
   private static final String OBYCHNOE2 = "Обычное";
   private static final String MYAGKIY_NEON2 = "Мягкий неон";
   private static final String DYMCHATAYA_AURA2 = "Дымчатая аура";
   private static final String ENERGOPOTOK2 = "Энергопоток";
   private static final String RADIUS_SVECHENIYA = "Радиус свечения";
   private static final float TEXT_4 = 8.0F;
   private static final float TEXT_5 = 25.0F;
   private static final String YARKOST_SVECHENIYA = "Яркость свечения";
   private static final float TEXT_6 = 3.0F;
   private static final float TEXT_7 = 0.05F;
   private static final String MYAGKOST_SVECHENIYA = "Мягкость свечения";
   private static final float TEXT_8 = 0.7F;
   private static final float TEXT_9 = 0.1F;
   private static final float TEXT_10 = 1.5F;
   private static final float TEXT_11 = 0.05F;
   private static final String PLOTNOST_AURY = "Плотность ауры";
   private static final float TEXT_12 = 0.2F;
   private static final float TEXT_13 = 2.5F;
   private static final float TEXT_14 = 0.05F;
   private static final String SIZE_ZAVIKHRENIY = "Размер завихрений";
   private static final float TEXT_15 = 0.3F;
   private static final float TEXT_16 = 3.0F;
   private static final float TEXT_17 = 0.05F;
   private static final String SPEED_AURY = "Скорость ауры";
   private static final float TEXT_18 = 0.4F;
   private static final float TEXT_19 = 0.05F;
   private static final String SPEED_POTOKA = "Скорость потока";
   private static final float TEXT_20 = 0.8F;
   private static final float TEXT_21 = 3.0F;
   private static final float TEXT_22 = 0.05F;
   private static final String WIDTH_VOLN = "Ширина волн";
   private static final float TEXT_23 = 0.16F;
   private static final float TEXT_24 = 0.04F;
   private static final float TEXT_25 = 0.4F;
   private static final float TEXT_26 = 0.01F;
   private static final String IZGIB_VOLN = "Изгиб волн";
   private static final float TEXT_27 = 3.0F;
   private static final float TEXT_28 = 0.05F;
   private static final String DVUKHTSVETNOE_GLOW = "Двухцветное свечение";
   private static final String FIRST_COLOR_SVECHENIYA = "Первый цвет свечения";
   private static final int TEXT_29 = -10176769;
   private static final String SECOND_COLOR_SVECHENIYA = "Второй цвет свечения";
   private static final int TEXT_30 = -3770113;
   private static final String SPEED_PERELIVA = "Скорость перелива";
   private static final float TEXT_31 = 0.3F;
   private static final float TEXT_32 = 0.05F;
   private static final String VNUTRENNEE_GLOW = "Внутреннее свечение";
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 0.05F;
   private static final String COLOR_OBVODKI = "Цвет обводки";
   private static final String THICKNESS = "Толщина";
   private static final float TEXT_36 = 3.0F;
   private static final String ENERGOPOTOK3 = "Энергопоток";
   private static final String ENERGOPOTOK4 = "Энергопоток";
   private static final String ENERGOPOTOK5 = "Энергопоток";
   private static final String DYMCHATAYA_AURA3 = "Дымчатая аура";
   private static final String DYMCHATAYA_AURA4 = "Дымчатая аура";
   private static final String DYMCHATAYA_AURA5 = "Дымчатая аура";
   private static final String OBYCHNOE3 = "Обычное";

   @Generated
   public MultiChoiceSetting getMultiChoiceSetting() {
      return this.multiChoiceSetting;
   }

   @Generated
   public SliderSetting getSliderSetting5() {
      return this.sliderSetting5;
   }

   @Generated
   public ColorSetting getColorSetting() {
      return this.colorSetting;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting2() {
      return this.checkboxSetting2;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   public JsonObject serialize() {
      JsonObject var1 = new JsonObject();

      for (Setting var3 : this.settingList) {
         String var4 = var3.getName();
         if (var3 instanceof CheckboxSetting var5) {
            var1.addProperty(var4, var5.getValue());
            var1.addProperty(var4 + "", var5.getKeyBind().getKey());
         } else if (var3 instanceof ColorSetting var6) {
            var1.addProperty(var4, var6.getValue());
         } else if (var3 instanceof SliderSetting var7) {
            var1.addProperty(var4, var7.getValue());
         } else if (var3 instanceof MultiChoiceSetting var8) {
            var1.addProperty(var4, var8.getModuleOption().getText());
            JsonObject var9 = new JsonObject();

            for (ModuleOption var11 : var8.getValue()) {
               var9.addProperty(var11.getText(), var11.getKeyBind().getKey());
            }

            var1.add(var4 + "", var9);
         }
      }

      return var1;
   }

   @Generated
   public ColorSetting getColorSetting2() {
      return this.colorSetting2;
   }

   @Generated
   public MultiChoiceSetting getMultiChoiceSetting2() {
      return this.multiChoiceSetting2;
   }

   public void loadConfig(JsonObject var1) {
      for (Setting var3 : this.settingList) {
         String var4 = var3.getName();
         JsonElement var5 = var1.get(var4);
         if (var5 != null && var5.isJsonPrimitive()) {
            try {
               if (var3 instanceof CheckboxSetting var6) {
                  if (var5.getAsJsonPrimitive().isBoolean()) {
                     var6.setValue(var5.getAsBoolean());
                  }

                  JsonElement var17 = var1.get(var4 + "");
                  if (var17 != null && var17.isJsonPrimitive()) {
                     var6.getKeyBind().setKey(var17.getAsInt());
                  }
               } else if (var3 instanceof ColorSetting var7) {
                  if (var5.getAsJsonPrimitive().isNumber()) {
                     var7.setValue(var5.getAsInt());
                  }
               } else if (var3 instanceof SliderSetting var8) {
                  float var16 = var5.getAsFloat();
                  if (Float.isFinite(var16)) {
                     var8.setValue(Math.clamp(var16, var8.getOffsetX(), var8.getSliderValue()));
                  }
               } else if (var3 instanceof MultiChoiceSetting var9) {
                  for (ModuleOption var11 : var9.getValue()) {
                     if (var11.getText().equals(var5.getAsString())) {
                        var9.handleMessage(var11.getText());
                     }
                  }

                  JsonElement var15 = var1.get(var4 + "");
                  if (var15 != null && var15.isJsonObject()) {
                     for (ModuleOption var12 : var9.getValue()) {
                        JsonElement var13 = var15.getAsJsonObject().get(var12.getText());
                        if (var13 != null && var13.isJsonPrimitive()) {
                           var12.getKeyBind().setKey(var13.getAsInt());
                        }
                     }
                  }
               }
            } catch (IllegalArgumentException | UnsupportedOperationException var14) {
            }
         }
      }
   }

   @Generated
   public ColorSetting getColorSetting3() {
      return this.colorSetting3;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting9() {
      return this.checkboxSetting9;
   }

   @Generated
   public SliderSetting getSliderSetting12() {
      return this.sliderSetting12;
   }

   @Generated
   public EntityEspStyle.EspEntityKind getEspEntityKind() {
      return this.espEntityKind;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting6() {
      return this.checkboxSetting6;
   }

   @Generated
   public SliderSetting getSliderSetting13() {
      return this.sliderSetting13;
   }

   @Generated
   public SliderSetting getSliderSetting10() {
      return this.sliderSetting10;
   }

   public EntityEspStyle(String var1, String var2, EntityEspStyle.EspEntityKind var3, boolean var4) {
      this.text = var1;
      this.text2 = var2;
      this.espEntityKind = var3;
      this.checkboxSetting = this.registerSetting(new CheckboxSetting(OTOBRAZHAT, var4));
      this.checkboxSetting2 = this.registerSetting(new CheckboxSetting(NIK, true));
      if (var3 == EntityEspStyle.EspEntityKind.PLAYER) {
         this.checkboxSetting3 = this.registerSetting(new CheckboxSetting(ARMOR, true));
         this.checkboxSetting4 = this.registerSetting(new CheckboxSetting(ZACHAROVANIYA, false).visibleWhen(this.checkboxSetting3::getValue));
      } else {
         this.checkboxSetting3 = null;
         this.checkboxSetting4 = null;
      }

      this.checkboxSetting5 = this.registerSetting(new CheckboxSetting(COLOR_UNDER_TEMU, false));
      this.checkboxSetting6 = this.registerSetting(new CheckboxSetting(ZALIVKA, false));
      this.multiChoiceSetting = this.registerSetting(
         new MultiChoiceSetting(
               MODE_ZALIVKI,
               new ModuleOption(NORMAL2),
               new ModuleOption(KOSMOS2),
               new ModuleOption(PLAZMA2),
               new ModuleOption(STEKLO2)
            )
            .visibleWhen(this.checkboxSetting6::getValue)
      );
      this.colorSetting = this.registerSetting(new ColorSetting(COLOR_ZALIVKI, false, -1).visibleWhen(() -> this.checkboxSetting6.getValue() && !this.checkboxSetting5.getValue()));
      this.sliderSetting = this.registerSetting(new SliderSetting(OPACITY_ZALIVKI, TEXT_1, TEXT_2, 1.0F).setValue4(TEXT_3).visibleWhen(this.checkboxSetting6::getValue));
      this.checkboxSetting7 = this.registerSetting(new CheckboxSetting(OUTLINE, false));
      this.checkboxSetting8 = this.registerSetting(new CheckboxSetting(GLOW, false));
      this.multiChoiceSetting2 = this.registerSetting(
         new MultiChoiceSetting(
               VID_SVECHENIYA,
               new ModuleOption(OBYCHNOE2),
               new ModuleOption(MYAGKIY_NEON2),
               new ModuleOption(DYMCHATAYA_AURA2),
               new ModuleOption(ENERGOPOTOK2)
            )
            .visibleWhen(this.checkboxSetting8::getValue)
      );
      this.sliderSetting3 = this.registerSetting(new SliderSetting(RADIUS_SVECHENIYA, TEXT_4, 1.0F, TEXT_5).setValue4(1.0F).visibleWhen(() -> this.checkboxSetting8.getValue()));
      this.sliderSetting5 = this.registerSetting(new SliderSetting(YARKOST_SVECHENIYA, 1.0F, 0.0F, TEXT_6).setValue4(TEXT_7).visibleWhen(this.checkboxSetting8::getValue));
      this.sliderSetting6 = this.registerSetting(
         new SliderSetting(MYAGKOST_SVECHENIYA, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11).visibleWhen(() -> this.checkboxSetting8.getValue() && !this.multiChoiceSetting2.matchesOption(OBYCHNOE3))
      );
      this.sliderSetting7 = this.registerSetting(
         new SliderSetting(PLOTNOST_AURY, 1.0F, TEXT_12, TEXT_13).setValue4(TEXT_14).visibleWhen(() -> this.checkboxSetting8.getValue() && this.multiChoiceSetting2.matchesOption(DYMCHATAYA_AURA5))
      );
      this.sliderSetting8 = this.registerSetting(
         new SliderSetting(SIZE_ZAVIKHRENIY, 1.0F, TEXT_15, TEXT_16).setValue4(TEXT_17).visibleWhen(() -> this.checkboxSetting8.getValue() && this.multiChoiceSetting2.matchesOption(DYMCHATAYA_AURA4))
      );
      this.sliderSetting9 = this.registerSetting(
         new SliderSetting(SPEED_AURY, TEXT_18, 0.0F, 2.0F).setValue4(TEXT_19).visibleWhen(() -> this.checkboxSetting8.getValue() && this.multiChoiceSetting2.matchesOption(DYMCHATAYA_AURA3))
      );
      this.sliderSetting10 = this.registerSetting(
         new SliderSetting(SPEED_POTOKA, TEXT_20, 0.0F, TEXT_21).setValue4(TEXT_22).visibleWhen(() -> this.checkboxSetting8.getValue() && this.multiChoiceSetting2.matchesOption(ENERGOPOTOK5))
      );
      this.sliderSetting11 = this.registerSetting(
         new SliderSetting(WIDTH_VOLN, TEXT_23, TEXT_24, TEXT_25).setValue4(TEXT_26).visibleWhen(() -> this.checkboxSetting8.getValue() && this.multiChoiceSetting2.matchesOption(ENERGOPOTOK4))
      );
      this.sliderSetting12 = this.registerSetting(
         new SliderSetting(IZGIB_VOLN, 1.0F, 0.0F, TEXT_27).setValue4(TEXT_28).visibleWhen(() -> this.checkboxSetting8.getValue() && this.multiChoiceSetting2.matchesOption(ENERGOPOTOK3))
      );
      this.checkboxSetting9 = this.registerSetting(new CheckboxSetting(DVUKHTSVETNOE_GLOW, false).visibleWhen(this.checkboxSetting8::getValue));
      this.colorSetting3 = this.registerSetting(
         new ColorSetting(FIRST_COLOR_SVECHENIYA, false, TEXT_29).visibleWhen(() -> this.checkboxSetting8.getValue() && this.checkboxSetting9.getValue() && !this.checkboxSetting5.getValue())
      );
      this.colorSetting4 = this.registerSetting(
         new ColorSetting(SECOND_COLOR_SVECHENIYA, false, TEXT_30).visibleWhen(() -> this.checkboxSetting8.getValue() && this.checkboxSetting9.getValue() && !this.checkboxSetting5.getValue())
      );
      this.sliderSetting13 = this.registerSetting(new SliderSetting(SPEED_PERELIVA, TEXT_31, 0.0F, 2.0F).setValue4(TEXT_32).visibleWhen(() -> this.checkboxSetting8.getValue() && this.checkboxSetting9.getValue()));
      this.sliderSetting4 = this.registerSetting(new SliderSetting(VNUTRENNEE_GLOW, TEXT_33, 0.0F, TEXT_34).setValue4(TEXT_35).visibleWhen(() -> this.checkboxSetting8.getValue()));
      this.colorSetting2 = this.registerSetting(new ColorSetting(COLOR_OBVODKI, -1).visibleWhen(() -> (this.checkboxSetting7.getValue() || this.checkboxSetting8.getValue()) && !this.checkboxSetting5.getValue()));
      this.sliderSetting2 = this.registerSetting(new SliderSetting(THICKNESS, 2.0F, 1.0F, TEXT_36).setValue4(1.0F).visibleWhen(this.checkboxSetting7::getValue));
   }

   @Generated
   public CheckboxSetting getCheckboxSetting3() {
      return this.checkboxSetting3;
   }

   @Generated
   public SliderSetting getSliderSetting() {
      return this.sliderSetting;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting8() {
      return this.checkboxSetting8;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting5() {
      return this.checkboxSetting5;
   }

   @Generated
   public List<Setting<?>> getSettingList() {
      return this.settingList;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting4() {
      return this.checkboxSetting4;
   }

   @Generated
   public SliderSetting getSliderSetting9() {
      return this.sliderSetting9;
   }

   @Generated
   public ColorSetting getColorSetting4() {
      return this.colorSetting4;
   }

   @Generated
   public SliderSetting getSliderSetting8() {
      return this.sliderSetting8;
   }

   @Generated
   public SliderSetting getSliderSetting11() {
      return this.sliderSetting11;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public SliderSetting getSliderSetting6() {
      return this.sliderSetting6;
   }

   @Generated
   public SliderSetting getSliderSetting3() {
      return this.sliderSetting3;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting() {
      return this.checkboxSetting;
   }

   @Generated
   public SliderSetting getSliderSetting2() {
      return this.sliderSetting2;
   }

   @Generated
   public SliderSetting getSliderSetting4() {
      return this.sliderSetting4;
   }

   @Generated
   public CheckboxSetting getCheckboxSetting7() {
      return this.checkboxSetting7;
   }

   private <S extends Setting<?>> S registerSetting(S var1) {
      this.settingList.add(var1);
      return (S)var1;
   }

   @Generated
   public SliderSetting getSliderSetting7() {
      return this.sliderSetting7;
   }

   public enum EspEntityKind {
      PLAYER,
      LIVING,
      ITEM;
   }
}
