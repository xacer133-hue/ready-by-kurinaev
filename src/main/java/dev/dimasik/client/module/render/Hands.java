package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.HandsCompositor;
import dev.dimasik.client.system.ThemeColor;
import org.joml.Vector4f;

public class Hands extends Module {
   private static final String ZALIVKA = "Заливка";
   private static final String SHEYDER = "Шейдер";
   private static final String ZERKALO = "Зеркало";
   private static final String SHEYDER_ZERKALO = "Шейдер + Зеркало";
   private static final String NOTHING = "Nothing";
   private static final String NORMAL = "Обычный";
   private static final String ENERGY = "Энергия";
   private static final String LENTY = "Ленты";
   public static volatile boolean enabled3;
   public static RenderTarget renderTarget;
   private final MultiChoiceSetting mode;
   private final CheckboxSetting autoColorUnder;
   private final CheckboxSetting autoColorUnder2;
   private final SliderSetting smeshivanie;
   private final SliderSetting iskazhenieZerkala;
   private final SliderSetting strengthRazmytiya;
   private final CheckboxSetting raduzhnaya;
   private final SliderSetting speedRadugi;
   private final SliderSetting masshtabRadugi;
   private final ColorSetting colorZalivki;
   private final SliderSetting opacityZalivki;
   private final CheckboxSetting sokhranitTeni;
   private final SliderSetting strengthTeney;
   private final MultiChoiceSetting styleSheydera;
   private final ColorSetting colorSheydera1;
   private final CheckboxSetting secondColor;
   private final ColorSetting colorSheydera2;
   private final SliderSetting speedSheydera;
   private final SliderSetting masshtabSheydera;
   private final SliderSetting glowSheydera;
   private final SliderSetting kachestvoSheydera;
   private final CheckboxSetting zvezdy;
   private final SliderSetting opacitySheydera;
   private final CheckboxSetting sokhranitTeniSheydera;
   private final SliderSetting strengthTeneySheydera;
   private final CheckboxSetting glov;
   private final SliderSetting razmytie;
   private final SliderSetting yarkost;
   private final ColorSetting colorGlova1;
   private final ColorSetting colorGlova2;
   private final SliderSetting vnutrenneeGlow;
   private final CheckboxSetting outline;
   private final ColorSetting colorObvodki;
   private final SliderSetting thicknessObvodki;
   private final CheckboxSetting shleyf;
   private final MultiChoiceSetting modeShleyfa;
   private final SliderSetting dlinaEnergii;
   private final SliderSetting yarkostEnergii;
   private final SliderSetting movementEnergii;
   private final SliderSetting pulsatsiyaEnergii;
   private final SliderSetting shleyfZaKameroy;
   private final SliderSetting dlinaLent;
   private final SliderSetting widthLent;
   private final SliderSetting yarkostLent;
   private final SliderSetting strengthLentZa;
   private final SliderSetting podemLent;
   private final SliderSetting izgibLent;
   private final SliderSetting speedVoln;
   private final CheckboxSetting lentyPriUdare;
   private final SliderSetting dlinaPriUdare;
   private final SliderSetting strengthPriUdare;
   private final CheckboxSetting lentyPriEde;
   private final SliderSetting dlinaPriEde;
   private final SliderSetting strengthPriEde;
   private final SliderSetting speedZatukhaniya;
   private final SliderSetting podem;
   private final SliderSetting kachanie;
   private final SliderSetting shleyfOtKamery;
   private final SliderSetting turbulentnost;
   private final SliderSetting mertsanie;
   private final CheckboxSetting sduvPriUdare;
   private final SliderSetting strengthSduva;
   private TextureTarget textureTarget;
   private boolean enabled22;
   private long time;
   private static final String HANDS = "Hands";
   private static final String VIZUALNYE_EFFECTS_RUK = "Визуальные эффекты рук от первого лица";
   private static final String MODE = "Режим";
   private static final String NOTHING2 = "Nothing";
   private static final String ZALIVKA2 = "Заливка";
   private static final String SHEYDER2 = "Шейдер";
   private static final String ZERKALO2 = "Зеркало";
   private static final String SHEYDER_ZERKALO2 = "Шейдер + Зеркало";
   private static final String NOTHING3 = "Nothing";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String AUTO_COLOR_UNDER2 = "Авто цвет под предмет";
   private static final String SMESHIVANIE = "Смешивание";
   private static final float TEXT_110 = 0.5F;
   private static final float TEXT_210 = 0.01F;
   private static final String ISKAZHENIE_ZERKALA = "Искажение зеркала";
   private static final float TEXT_310 = 0.05F;
   private static final String STRENGTH_RAZMYTIYA = "Сила размытия";
   private static final float TEXT_410 = 0.1F;
   private static final float TEXT_5 = 3.0F;
   private static final float TEXT_6 = 0.05F;
   private static final String RADUZHNAYA = "Радужная";
   private static final String SPEED_RADUGI = "Скорость радуги";
   private static final float TEXT_7 = 0.4F;
   private static final float TEXT_8 = 0.05F;
   private static final String MASSHTAB_RADUGI = "Масштаб радуги";
   private static final float TEXT_9 = 0.2F;
   private static final float TEXT_10 = 3.0F;
   private static final float TEXT_11 = 0.1F;
   private static final String COLOR_ZALIVKI = "Цвет заливки";
   private static final int TEXT_12 = -48060;
   private static final String OPACITY_ZALIVKI = "Прозрачность заливки";
   private static final float TEXT_13 = 0.8F;
   private static final float TEXT_14 = 0.05F;
   private static final String SOKHRANIT_TENI = "Сохранить тени";
   private static final String STRENGTH_TENEY = "Сила теней";
   private static final float TEXT_15 = 0.3F;
   private static final float TEXT_16 = 0.05F;
   private static final String STYLE_SHEYDERA = "Стиль шейдера";
   private static final String SHEYDER3 = "Шейдер";
   private static final String HANDSHADER = "HandShader";
   private static final String TUMANNOST = "Туманность";
   private static final String KOSMOS = "Космос";
   private static final String GRADIENT = "Градиент";
   private static final String HOMIE = "Homie";
   private static final String COLOR_SHEYDERA_1 = "Цвет шейдера 1";
   private static final int TEXT_17 = -3632385;
   private static final String SECOND_COLOR = "Второй цвет";
   private static final String COLOR_SHEYDERA_2 = "Цвет шейдера 2";
   private static final int TEXT_18 = -11534136;
   private static final String SPEED_SHEYDERA = "Скорость шейдера";
   private static final float TEXT_19 = 1.5F;
   private static final float TEXT_20 = 0.05F;
   private static final float TEXT_21 = 2.5F;
   private static final float TEXT_22 = 0.05F;
   private static final String MASSHTAB_SHEYDERA = "Масштаб шейдера";
   private static final float TEXT_23 = 1.5F;
   private static final float TEXT_24 = 0.2F;
   private static final float TEXT_25 = 5.0F;
   private static final float TEXT_26 = 0.1F;
   private static final String GLOW_SHEYDERA = "Свечение шейдера";
   private static final float TEXT_27 = 1.2F;
   private static final float TEXT_28 = 3.0F;
   private static final float TEXT_29 = 0.05F;
   private static final String KACHESTVO_SHEYDERA = "Качество шейдера";
   private static final float TEXT_30 = 3.0F;
   private static final String ZVEZDY = "Звёзды";
   private static final String OPACITY_SHEYDERA = "Прозрачность шейдера";
   private static final float TEXT_31 = 0.05F;
   private static final String SOKHRANIT_TENI_SHEYDERA = "Сохранить тени шейдера";
   private static final String STRENGTH_TENEY_SHEYDERA = "Сила теней шейдера";
   private static final float TEXT_32 = 0.5F;
   private static final float TEXT_33 = 0.05F;
   private static final String GLOV = "Глов";
   private static final String RAZMYTIE = "Размытие";
   private static final float TEXT_34 = 3.0F;
   private static final float TEXT_35 = 5.0F;
   private static final String YARKOST = "Яркость";
   private static final float TEXT_36 = 0.5F;
   private static final float TEXT_37 = 5.0F;
   private static final float TEXT_38 = 0.1F;
   private static final String COLOR_GLOVA_1 = "Цвет глова 1";
   private static final String COLOR_GLOVA_2 = "Цвет глова 2";
   private static final int TEXT_39 = -54784;
   private static final String VNUTRENNEE_GLOW = "Внутреннее свечение";
   private static final float TEXT_40 = 0.65F;
   private static final float TEXT_41 = 1.5F;
   private static final float TEXT_42 = 0.05F;
   private static final String OUTLINE = "Обводка";
   private static final String COLOR_OBVODKI = "Цвет обводки";
   private static final String THICKNESS_OBVODKI = "Толщина обводки";
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 0.5F;
   private static final String SHLEYF = "Шлейф";
   private static final String MODE_SHLEYFA = "Режим шлейфа";
   private static final String NORMAL2 = "Обычный";
   private static final String ENERGY2 = "Энергия";
   private static final String LENTY2 = "Ленты";
   private static final String DLINA_ENERGII = "Длина энергии";
   private static final float TEXT_45 = 0.4F;
   private static final float TEXT_46 = 0.05F;
   private static final String YARKOST_ENERGII = "Яркость энергии";
   private static final float TEXT_47 = 1.35F;
   private static final float TEXT_48 = 0.5F;
   private static final float TEXT_49 = 2.5F;
   private static final float TEXT_50 = 0.05F;
   private static final String MOVEMENT_ENERGII = "Движение энергии";
   private static final float TEXT_51 = 1.3F;
   private static final float TEXT_52 = 0.05F;
   private static final String PULSATSIYA_ENERGII = "Пульсация энергии";
   private static final float TEXT_53 = 0.05F;
   private static final String SHLEYF_ZA_KAMEROY = "Шлейф за камерой";
   private static final float TEXT_54 = 0.05F;
   private static final float TEXT_55 = 0.05F;
   private static final String DLINA_LENT = "Длина лент";
   private static final float TEXT_56 = 0.3F;
   private static final float TEXT_57 = 0.15F;
   private static final float TEXT_58 = 3.0F;
   private static final float TEXT_59 = 0.05F;
   private static final String WIDTH_LENT = "Ширина лент";
   private static final float TEXT_60 = 0.55F;
   private static final float TEXT_61 = 0.25F;
   private static final float TEXT_62 = 1.5F;
   private static final float TEXT_63 = 0.05F;
   private static final String YARKOST_LENT = "Яркость лент";
   private static final float TEXT_64 = 2.5F;
   private static final float TEXT_65 = 0.05F;
   private static final String STRENGTH_LENT_ZA = "Сила лент за камерой";
   private static final float TEXT_66 = 0.1F;
   private static final float TEXT_67 = 0.05F;
   private static final String PODEM_LENT = "Подъём лент";
   private static final float TEXT_68 = 0.32F;
   private static final float TEXT_69 = 0.01F;
   private static final String IZGIB_LENT = "Изгиб лент";
   private static final float TEXT_70 = 0.05F;
   private static final String SPEED_VOLN = "Скорость волн";
   private static final float TEXT_71 = 1.5F;
   private static final float TEXT_72 = 3.0F;
   private static final float TEXT_73 = 0.05F;
   private static final String LENTY_PRI_UDARE = "Ленты при ударе";
   private static final String DLINA_PRI_UDARE = "Длина при ударе";
   private static final float TEXT_74 = 0.15F;
   private static final float TEXT_75 = 3.0F;
   private static final float TEXT_76 = 0.05F;
   private static final String STRENGTH_PRI_UDARE = "Сила при ударе";
   private static final float TEXT_77 = 1.15F;
   private static final float TEXT_78 = 2.5F;
   private static final float TEXT_79 = 0.05F;
   private static final String LENTY_PRI_EDE = "Ленты при еде";
   private static final String DLINA_PRI_EDE = "Длина при еде";
   private static final float TEXT_80 = 0.65F;
   private static final float TEXT_81 = 0.15F;
   private static final float TEXT_82 = 3.0F;
   private static final float TEXT_83 = 0.05F;
   private static final String STRENGTH_PRI_EDE = "Сила при еде";
   private static final float TEXT_84 = 0.7F;
   private static final float TEXT_85 = 2.5F;
   private static final float TEXT_86 = 0.05F;
   private static final String SPEED_ZATUKHANIYA = "Скорость затухания";
   private static final float TEXT_87 = 0.04F;
   private static final float TEXT_88 = 0.002F;
   private static final float TEXT_89 = 0.2F;
   private static final float TEXT_90 = 0.002F;
   private static final String PODEM = "Подъём";
   private static final float TEXT_91 = 0.2F;
   private static final float TEXT_92 = 1.5F;
   private static final float TEXT_93 = 0.05F;
   private static final String KACHANIE = "Качание";
   private static final float TEXT_94 = 0.2F;
   private static final float TEXT_95 = 0.005F;
   private static final String SHLEYF_OT_KAMERY = "Шлейф от камеры";
   private static final float TEXT_96 = 0.05F;
   private static final String TURBULENTNOST = "Турбулентность";
   private static final float TEXT_97 = 0.02F;
   private static final float TEXT_98 = 0.6F;
   private static final float TEXT_99 = 0.01F;
   private static final String MERTSANIE = "Мерцание";
   private static final float TEXT_100 = 0.2F;
   private static final float TEXT_101 = 0.2F;
   private static final float TEXT_102 = 0.01F;
   private static final String SDUV_PRI_UDARE = "Сдув при ударе";
   private static final String STRENGTH_SDUVA = "Сила сдува";
   private static final float TEXT_103 = 4.0F;
   private static final float TEXT_104 = 10.0F;
   private static final float TEXT_105 = 0.5F;
   private static final String HANDS_CAPTURE = "hands-capture";
   private static final String ZALIVKA3 = "Заливка";
   private static final String SHEYDER4 = "Шейдер";
   private static final String ZERKALO3 = "Зеркало";
   private static final String SHEYDER_ZERKALO3 = "Шейдер + Зеркало";
   private static final String NOTHING4 = "Nothing";
   private static final String SHEYDER5 = "Шейдер";
   private static final String ZERKALO4 = "Зеркало";
   private static final String HANDSHADER2 = "HandShader";
   private static final String TUMANNOST2 = "Туманность";
   private static final String KOSMOS2 = "Космос";
   private static final String GRADIENT2 = "Градиент";
   private static final String HOMIE2 = "Homie";
   private static final float TEXT_106 = 1000.0F;
   private static final String NORMAL3 = "Обычный";
   private static final String ENERGY3 = "Энергия";
   private static final String LENTY3 = "Ленты";
   private static final String GRADIENT3 = "Градиент";

   public float getRainbowSpeed() {
      return this.speedRadugi.getValue();
   }

   public int getShaderQuality() {
      int var1 = Math.round(this.kachestvoSheydera.getValue());
      return var1 == 1 ? 3 : (var1 == 3 ? 8 : 5);
   }

   public int getColor3() {
      return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorSheydera1.getValue();
   }

   public float getShaderGlow() {
      return this.glowSheydera.getValue();
   }

   public float getPulsation() {
      return this.pulsatsiyaEnergii.getValue();
   }

   public float getRibbonLength() {
      return this.dlinaLent.getValue();
   }

   public float getBlend() {
      return this.smeshivanie.getValue();
   }

   public void renderTrail() {
      if (this.shouldRender() && !this.enabled22 && mc.player != null && mc.level != null) {
         RenderTarget var1 = mc.gameRenderer.mainRenderTarget();
         int var2 = Math.max(1, var1.width);
         int var3 = Math.max(1, var1.height);
         if (this.textureTarget == null) {
            this.textureTarget = new TextureTarget(HANDS_CAPTURE, var2, var3, true, GpuFormat.RGBA8_UNORM);
         } else if (this.textureTarget.width != var2 || this.textureTarget.height != var3) {
            this.textureTarget.resize(var2, var3);
         }

         RenderSystem.getDevice()
            .createCommandEncoder()
            .clearColorAndDepthTextures(this.textureTarget.getColorTexture(), new Vector4f(0.0F), this.textureTarget.getDepthTexture(), 0.0);
         renderTarget = this.textureTarget;
         enabled3 = true;
         this.enabled22 = true;
      }
   }

   public float getYarkost() {
      return this.yarkost.getValue();
   }

   public float getHitLength() {
      return this.dlinaPriUdare.getValue();
   }

   public int getRenderMode() {
      if (this.isNothingMode()) {
         return 4;
      } else {
         return this.isFillMode() ? 0 : (this.mode.matchesOption(SHEYDER5) ? 1 : (this.mode.matchesOption(ZERKALO4) ? 2 : 3));
      }
   }

   public int getColor2() {
      if (this.autoColorUnder.getValue()) {
         return this.secondColor.getValue()
            ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO)
            : ThemeManager.getThemeColor2(ThemeColor.MAIN);
      } else {
         return this.secondColor.getValue() ? this.colorSheydera2.getValue() : this.colorSheydera1.getValue();
      }
   }

   public float getSwingLength() {
      return this.dlinaPriEde.getValue();
   }

   public int getFillColor() {
      return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorZalivki.getValue();
   }

   public boolean isKeepShadows() {
      return this.sokhranitTeni.getValue();
   }

   public boolean isGlowOn() {
      return this.lentyPriUdare.getValue();
   }

   public boolean isFillMode() {
      return this.mode.matchesOption(ZALIVKA3);
   }

   public boolean isNothingMode() {
      return this.mode.matchesOption(NOTHING4);
   }

   public boolean isOutlineEnabled() {
      return this.outline.getValue();
   }

   public void release() {
      if (this.enabled22) {
         enabled3 = false;
         renderTarget = null;
         this.enabled22 = false;
         if (this.isEnabled() && this.textureTarget != null && mc.gameRenderer.mainRenderTarget() != null) {
            HandsCompositor.handsCompositor.prepare(this.textureTarget, mc.gameRenderer.mainRenderTarget(), this);
         }
      }
   }

   public boolean isShaderEnabled() {
      return this.mode.matchesOption(SHEYDER4) || this.isShaderMirror();
   }

   public boolean isKeepShaderShadows() {
      return this.sokhranitTeniSheydera.getValue();
   }

   public float getBlur() {
      return this.razmytie.getValue();
   }

   public boolean isEnergyTrail() {
      return this.hasGloveAndShield() && this.modeShleyfa.matchesOption(ENERGY3);
   }

   public float getBrightness() {
      return this.yarkostEnergii.getValue();
   }

   public Hands() {
      super(HANDS, VIZUALNYE_EFFECTS_RUK, Category.RENDER);
      this.mode = new MultiChoiceSetting(
         MODE,
         new ModuleOption(NOTHING2),
         new ModuleOption(ZALIVKA2),
         new ModuleOption(SHEYDER2),
         new ModuleOption(ZERKALO2),
         new ModuleOption(SHEYDER_ZERKALO2),
         new ModuleOption(NOTHING3)
      );
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true);
      this.autoColorUnder2 = new CheckboxSetting(AUTO_COLOR_UNDER2, false);
      this.smeshivanie = new SliderSetting(SMESHIVANIE, TEXT_110, 0.0F, 1.0F).setValue4(TEXT_210).visibleWhen(this::isMirrorMode);
      this.iskazhenieZerkala = new SliderSetting(ISKAZHENIE_ZERKALA, 0.0F, 0.0F, 1.0F).setValue4(TEXT_310).visibleWhen(this::isMirrorMode);
      this.strengthRazmytiya = new SliderSetting(STRENGTH_RAZMYTIYA, 1.0F, TEXT_410, TEXT_5).setValue4(TEXT_6).visibleWhen(this::isMirrorMode);
      this.raduzhnaya = new CheckboxSetting(RADUZHNAYA, false).visibleWhen(this::isFillMode);
      this.speedRadugi = new SliderSetting(SPEED_RADUGI, TEXT_7, 0.0F, 2.0F).setValue4(TEXT_8).visibleWhen(() -> this.isFillMode() && this.raduzhnaya.getValue());
      this.masshtabRadugi = new SliderSetting(MASSHTAB_RADUGI, 1.0F, TEXT_9, TEXT_10).setValue4(TEXT_11).visibleWhen(() -> this.isFillMode() && this.raduzhnaya.getValue());
      this.colorZalivki = new ColorSetting(COLOR_ZALIVKI, false, TEXT_12).visibleWhen(() -> this.isFillMode() && !this.raduzhnaya.getValue() && !this.autoColorUnder.getValue());
      this.opacityZalivki = new SliderSetting(OPACITY_ZALIVKI, TEXT_13, 0.0F, 1.0F).setValue4(TEXT_14).visibleWhen(this::isFillMode);
      this.sokhranitTeni = new CheckboxSetting(SOKHRANIT_TENI, true).visibleWhen(this::isFillMode);
      this.strengthTeney = new SliderSetting(STRENGTH_TENEY, TEXT_15, 0.0F, 1.0F).setValue4(TEXT_16).visibleWhen(() -> this.isFillMode() && this.sokhranitTeni.getValue());
      this.styleSheydera = new MultiChoiceSetting(
            STYLE_SHEYDERA,
            new ModuleOption(SHEYDER3),
            new ModuleOption(HANDSHADER),
            new ModuleOption(TUMANNOST),
            new ModuleOption(KOSMOS),
            new ModuleOption(GRADIENT),
            new ModuleOption(HOMIE)
         )
         .visibleWhen(this::isShaderEnabled);
      this.colorSheydera1 = new ColorSetting(COLOR_SHEYDERA_1, false, TEXT_17).visibleWhen(() -> this.isShaderEnabled() && !this.autoColorUnder.getValue());
      this.secondColor = new CheckboxSetting(SECOND_COLOR, false).visibleWhen(this::isShaderEnabled);
      this.colorSheydera2 = new ColorSetting(COLOR_SHEYDERA_2, false, TEXT_18).visibleWhen(() -> this.isShaderEnabled() && this.secondColor.getValue() && !this.autoColorUnder.getValue());
      this.speedSheydera = new SliderSetting(SPEED_SHEYDERA, TEXT_19, TEXT_20, TEXT_21).setValue4(TEXT_22).visibleWhen(this::isShaderEnabled);
      this.masshtabSheydera = new SliderSetting(MASSHTAB_SHEYDERA, TEXT_23, TEXT_24, TEXT_25).setValue4(TEXT_26).visibleWhen(this::isShaderEnabled);
      this.glowSheydera = new SliderSetting(GLOW_SHEYDERA, TEXT_27, 0.0F, TEXT_28).setValue4(TEXT_29).visibleWhen(this::isShaderEnabled);
      this.kachestvoSheydera = new SliderSetting(KACHESTVO_SHEYDERA, 2.0F, 1.0F, TEXT_30).setValue4(1.0F).visibleWhen(() -> this.isShaderEnabled() && !this.styleSheydera.matchesOption(GRADIENT3));
      this.zvezdy = new CheckboxSetting(ZVEZDY, true).visibleWhen(this::isShaderEnabled);
      this.opacitySheydera = new SliderSetting(OPACITY_SHEYDERA, 1.0F, 0.0F, 1.0F).setValue4(TEXT_31).visibleWhen(this::isShaderEnabled);
      this.sokhranitTeniSheydera = new CheckboxSetting(SOKHRANIT_TENI_SHEYDERA, false).visibleWhen(this::isShaderEnabled);
      this.strengthTeneySheydera = new SliderSetting(STRENGTH_TENEY_SHEYDERA, TEXT_32, 0.0F, 1.0F).setValue4(TEXT_33).visibleWhen(() -> this.isShaderEnabled() && this.sokhranitTeniSheydera.getValue());
      this.glov = new CheckboxSetting(GLOV, true);
      this.razmytie = new SliderSetting(RAZMYTIE, TEXT_34, 1.0F, TEXT_35).setValue4(1.0F).visibleWhen(this.glov::getValue);
      this.yarkost = new SliderSetting(YARKOST, 1.0F, TEXT_36, TEXT_37).setValue4(TEXT_38).visibleWhen(this.glov::getValue);
      this.colorGlova1 = new ColorSetting(COLOR_GLOVA_1, false, -11713).visibleWhen(() -> this.glov.getValue() && !this.autoColorUnder.getValue() && !this.autoColorUnder2.getValue());
      this.colorGlova2 = new ColorSetting(COLOR_GLOVA_2, false, TEXT_39).visibleWhen(() -> this.glov.getValue() && !this.autoColorUnder.getValue() && !this.autoColorUnder2.getValue());
      this.vnutrenneeGlow = new SliderSetting(VNUTRENNEE_GLOW, TEXT_40, 0.0F, TEXT_41).setValue4(TEXT_42).visibleWhen(this.glov::getValue);
      this.outline = new CheckboxSetting(OUTLINE, true);
      this.colorObvodki = new ColorSetting(COLOR_OBVODKI, true, -1).visibleWhen(() -> this.outline.getValue() && !this.autoColorUnder.getValue() && !this.autoColorUnder2.getValue());
      this.thicknessObvodki = new SliderSetting(THICKNESS_OBVODKI, 1.0F, TEXT_43, 2.0F).setValue4(TEXT_44).visibleWhen(this.outline::getValue);
      this.shleyf = new CheckboxSetting(SHLEYF, true).visibleWhen(this.glov::getValue);
      this.modeShleyfa = new MultiChoiceSetting(
            MODE_SHLEYFA, new ModuleOption(NORMAL2), new ModuleOption(ENERGY2), new ModuleOption(LENTY2)
         )
         .visibleWhen(this::hasGloveAndShield);
      this.dlinaEnergii = new SliderSetting(DLINA_ENERGII, 1.0F, TEXT_45, 2.0F).setValue4(TEXT_46).visibleWhen(this::isEnergyTrail);
      this.yarkostEnergii = new SliderSetting(YARKOST_ENERGII, TEXT_47, TEXT_48, TEXT_49).setValue4(TEXT_50).visibleWhen(this::isEnergyTrail);
      this.movementEnergii = new SliderSetting(MOVEMENT_ENERGII, TEXT_51, 0.0F, 2.0F).setValue4(TEXT_52).visibleWhen(this::isEnergyTrail);
      this.pulsatsiyaEnergii = new SliderSetting(PULSATSIYA_ENERGII, 1.0F, 0.0F, 2.0F).setValue4(TEXT_53).visibleWhen(this::isEnergyTrail);
      this.shleyfZaKameroy = new SliderSetting(SHLEYF_ZA_KAMEROY, TEXT_54, 0.0F, 2.0F).setValue4(TEXT_55).visibleWhen(this::isEnergyTrail);
      this.dlinaLent = new SliderSetting(DLINA_LENT, TEXT_56, TEXT_57, TEXT_58).setValue4(TEXT_59).visibleWhen(this::isRibbonEnabled);
      this.widthLent = new SliderSetting(WIDTH_LENT, TEXT_60, TEXT_61, TEXT_62).setValue4(TEXT_63).visibleWhen(this::isRibbonEnabled);
      this.yarkostLent = new SliderSetting(YARKOST_LENT, 1.0F, 0.0F, TEXT_64).setValue4(TEXT_65).visibleWhen(this::isRibbonEnabled);
      this.strengthLentZa = new SliderSetting(STRENGTH_LENT_ZA, TEXT_66, 0.0F, 2.0F).setValue4(TEXT_67).visibleWhen(this::isRibbonEnabled);
      this.podemLent = new SliderSetting(PODEM_LENT, TEXT_68, 0.0F, 1.0F).setValue4(TEXT_69).visibleWhen(this::isRibbonEnabled);
      this.izgibLent = new SliderSetting(IZGIB_LENT, 2.0F, 0.0F, 2.0F).setValue4(TEXT_70).visibleWhen(this::isRibbonEnabled);
      this.speedVoln = new SliderSetting(SPEED_VOLN, TEXT_71, 0.0F, TEXT_72).setValue4(TEXT_73).visibleWhen(this::isRibbonEnabled);
      this.lentyPriUdare = new CheckboxSetting(LENTY_PRI_UDARE, true).visibleWhen(this::isRibbonEnabled);
      this.dlinaPriUdare = new SliderSetting(DLINA_PRI_UDARE, 0.0F, TEXT_74, TEXT_75).setValue4(TEXT_76).visibleWhen(() -> this.isRibbonEnabled() && this.lentyPriUdare.getValue());
      this.strengthPriUdare = new SliderSetting(STRENGTH_PRI_UDARE, TEXT_77, 0.0F, TEXT_78).setValue4(TEXT_79).visibleWhen(() -> this.isRibbonEnabled() && this.lentyPriUdare.getValue());
      this.lentyPriEde = new CheckboxSetting(LENTY_PRI_EDE, true).visibleWhen(this::isRibbonEnabled);
      this.dlinaPriEde = new SliderSetting(DLINA_PRI_EDE, TEXT_80, TEXT_81, TEXT_82).setValue4(TEXT_83).visibleWhen(() -> this.isRibbonEnabled() && this.lentyPriEde.getValue());
      this.strengthPriEde = new SliderSetting(STRENGTH_PRI_EDE, TEXT_84, 0.0F, TEXT_85).setValue4(TEXT_86).visibleWhen(() -> this.isRibbonEnabled() && this.lentyPriEde.getValue());
      this.speedZatukhaniya = new SliderSetting(SPEED_ZATUKHANIYA, TEXT_87, TEXT_88, TEXT_89).setValue4(TEXT_90).visibleWhen(this::isNormalMode);
      this.podem = new SliderSetting(PODEM, TEXT_91, 0.0F, TEXT_92).setValue4(TEXT_93).visibleWhen(this::isNormalMode);
      this.kachanie = new SliderSetting(KACHANIE, 0.0F, 0.0F, TEXT_94).setValue4(TEXT_95).visibleWhen(this::isNormalMode);
      this.shleyfOtKamery = new SliderSetting(SHLEYF_OT_KAMERY, 0.0F, 0.0F, 2.0F).setValue4(TEXT_96).visibleWhen(this::isNormalMode);
      this.turbulentnost = new SliderSetting(TURBULENTNOST, TEXT_97, 0.0F, TEXT_98).setValue4(TEXT_99).visibleWhen(this::isNormalMode);
      this.mertsanie = new SliderSetting(MERTSANIE, TEXT_100, 0.0F, TEXT_101).setValue4(TEXT_102).visibleWhen(this::isNormalMode);
      this.sduvPriUdare = new CheckboxSetting(SDUV_PRI_UDARE, false).visibleWhen(this::isNormalMode);
      this.strengthSduva = new SliderSetting(STRENGTH_SDUVA, TEXT_103, 1.0F, TEXT_104).setValue4(TEXT_105).visibleWhen(() -> this.isNormalMode() && this.sduvPriUdare.getValue());
      this.addSettings(
         this.mode,
         this.autoColorUnder,
         this.autoColorUnder2,
         this.smeshivanie,
         this.iskazhenieZerkala,
         this.strengthRazmytiya,
         this.raduzhnaya,
         this.speedRadugi,
         this.masshtabRadugi,
         this.colorZalivki,
         this.opacityZalivki,
         this.sokhranitTeni,
         this.strengthTeney,
         this.styleSheydera,
         this.colorSheydera1,
         this.secondColor,
         this.colorSheydera2,
         this.speedSheydera,
         this.masshtabSheydera,
         this.glowSheydera,
         this.kachestvoSheydera,
         this.zvezdy,
         this.opacitySheydera,
         this.sokhranitTeniSheydera,
         this.strengthTeneySheydera,
         this.glov,
         this.razmytie,
         this.yarkost,
         this.colorGlova1,
         this.colorGlova2,
         this.vnutrenneeGlow,
         this.outline,
         this.colorObvodki,
         this.thicknessObvodki,
         this.shleyf,
         this.modeShleyfa,
         this.dlinaEnergii,
         this.yarkostEnergii,
         this.movementEnergii,
         this.pulsatsiyaEnergii,
         this.shleyfZaKameroy,
         this.dlinaLent,
         this.widthLent,
         this.yarkostLent,
         this.strengthLentZa,
         this.podemLent,
         this.izgibLent,
         this.speedVoln,
         this.lentyPriUdare,
         this.dlinaPriUdare,
         this.strengthPriUdare,
         this.lentyPriEde,
         this.dlinaPriEde,
         this.strengthPriEde,
         this.speedZatukhaniya,
         this.podem,
         this.kachanie,
         this.shleyfOtKamery,
         this.turbulentnost,
         this.mertsanie,
         this.sduvPriUdare,
         this.strengthSduva
      );
   }

   public float getShaderScale() {
      return this.masshtabSheydera.getValue();
   }

   public float getGlowStrength() {
      return this.strengthPriEde.getValue();
   }

   @Override
   public void onEnable() {
      this.time = System.currentTimeMillis();
   }

   public float getSwingAmount() {
      return this.kachanie.getValue();
   }

   public float getFillOpacity() {
      return this.opacityZalivki.getValue();
   }

   public int getThemeColor() {
      return ThemeManager.getThemeColor2(ThemeColor.MAIN);
   }

   public float getRibbonBend() {
      return this.izgibLent.getValue();
   }

   public boolean isShiftOnHit() {
      return this.sduvPriUdare.getValue();
   }

   public boolean isEatRibbon() {
      return this.lentyPriEde.getValue();
   }

   public float getBehindCameraOffset() {
      return this.shleyfZaKameroy.getValue();
   }

   public float getCameraTrail() {
      return this.shleyfOtKamery.getValue();
   }

   public float getGradient() {
      return this.podem.getValue();
   }

   public float getHitStrength() {
      return this.strengthPriUdare.getValue();
   }

   public boolean isMirrorMode() {
      return this.mode.matchesOption(ZERKALO3) || this.isShaderMirror();
   }

   public float getShaderSpeed() {
      return this.speedSheydera.getValue();
   }

   public boolean isRibbonEnabled() {
      return this.hasGloveAndShield() && this.modeShleyfa.matchesOption(LENTY3);
   }

   public int getOutlineColor() {
      if (this.autoColorUnder2.getValue()) {
         return -1;
      } else {
         return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorObvodki.getValue();
      }
   }

   public float getRainbowScale() {
      return this.masshtabRadugi.getValue();
   }

   public float getMirrorDistortion() {
      return this.iskazhenieZerkala.getValue();
   }

   public int getStyleIndex() {
      if (this.styleSheydera.matchesOption(HANDSHADER2)) {
         return 4;
      } else if (this.styleSheydera.matchesOption(TUMANNOST2)) {
         return 1;
      } else if (this.styleSheydera.matchesOption(KOSMOS2)) {
         return 2;
      } else if (this.styleSheydera.matchesOption(GRADIENT2)) {
         return 3;
      } else {
         return this.styleSheydera.matchesOption(HOMIE2) ? 5 : 0;
      }
   }

   public float getOutlineThickness() {
      return this.thicknessObvodki.getValue();
   }

   public float getFadeSpeed() {
      return this.speedZatukhaniya.getValue();
   }

   public float getLiftAmount() {
      return this.podemLent.getValue();
   }

   public float getStripBrightness() {
      return this.yarkostLent.getValue();
   }

   public float getWaveSpeed() {
      return this.speedVoln.getValue();
   }

   public boolean isNormalMode() {
      return this.hasGloveAndShield() && this.modeShleyfa.matchesOption(NORMAL3);
   }

   public int getGlowColor() {
      return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorGlova1.getValue();
   }

   public float getEnergyLength() {
      return this.dlinaEnergii.getValue();
   }

   public float getBlurStrength() {
      return this.strengthRazmytiya.getValue();
   }

   public float getFlicker() {
      return this.mertsanie.getValue();
   }

   public float getRibbonWidth() {
      return this.widthLent.getValue();
   }

   public int getColor() {
      return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : this.colorGlova2.getValue();
   }

   public float getShadowStrength2() {
      return this.strengthTeney.getValue();
   }

   public boolean isShaderMirror() {
      return this.mode.matchesOption(SHEYDER_ZERKALO3);
   }

   public float getGradientStrength() {
      return this.strengthLentZa.getValue();
   }

   public float getShiftStrength() {
      return this.strengthSduva.getValue();
   }

   @Override
   public void onDisable() {
      enabled3 = false;
      renderTarget = null;
      this.enabled22 = false;
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      HandsCompositor.handsCompositor.closeTargets();
   }

   public float getTurbulence() {
      return this.turbulentnost.getValue();
   }

   public boolean shouldRender() {
      return this.isEnabled() && (!this.isNothingMode() || this.glov.getValue() || this.outline.getValue());
   }

   public float getInnerGlow() {
      return this.vnutrenneeGlow.getValue();
   }

   public float getElapsedTime() {
      return (float)(System.currentTimeMillis() - this.time) / TEXT_106;
   }

   public boolean hasGloveAndShield() {
      return this.glov.getValue() && this.shleyf.getValue();
   }

   public float getShaderOpacity() {
      return this.opacitySheydera.getValue();
   }

   public boolean isAutoColorUnder() {
      return this.autoColorUnder2.getValue();
   }

   public boolean isStarsEnabled() {
      return this.zvezdy.getValue();
   }

   public boolean isRainbow() {
      return this.raduzhnaya.getValue();
   }

   public int getHandMode() {
      return this.isRibbonEnabled() ? 2 : (this.isEnergyTrail() ? 1 : 0);
   }

   public float getShadowStrength() {
      return this.strengthTeneySheydera.getValue();
   }

   public boolean isGloveEnabled() {
      return this.glov.getValue();
   }

   public float getMovementEnergy() {
      return this.movementEnergii.getValue();
   }
}
