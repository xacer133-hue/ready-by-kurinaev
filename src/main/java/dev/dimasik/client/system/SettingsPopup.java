package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;

public final class SettingsPopup implements MinecraftAccess {
   private static final float TEXT_1 = 158.0F;
   private static final float TEXT_2 = 26.0F;
   private static final float TEXT_3 = 54.0F;
   private static final float TEXT_4 = 7.0F;
   private static final float TEXT_5 = 138.0F;
   private static final float TEXT_6 = 92.0F;
   private static final float TEXT_7 = 40.0F;
   private static final float TEXT_8 = 22.0F;
   private static final float TEXT_9 = 11.0F;
   private final String text;
   private final String text2;
   private final ItemListSetting itemListSetting;
   private final Supplier<MultiChoiceSetting> supplier;
   private final MultiChoiceSetting multiChoiceSetting;
   private final MultiChoiceSetting multiChoiceSetting2;
   private final CheckboxSetting checkboxSetting;
   private final CheckboxSetting checkboxSetting2;
   private final String text3;
   private final CheckboxSetting checkboxSetting3;
   private final String text4;
   private final SliderSetting sliderSetting;
   private final Function<Float, String> function;
   private CheckboxSetting checkboxSetting4;
   private SliderSetting sliderSetting2;
   private String text5;
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation6;
   private final CategoryAnimation animation7;
   private final IdentityHashMap<ModuleOption, CategoryAnimation> identityHashMap;
   private final IdentityHashMap<ModuleOption, CategoryAnimation> identityHashMap2;
   private final EventListener<Render2DEvent> eventListener;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private static final String TEXT_10 = "3D модель";
   private static final float TEXT_11 = 10.0F;
   private static final float TEXT_12 = 7.0F;
   private static final float TEXT_13 = 7.0F;
   private static final float TEXT_14 = 7.0F;
   private static final float TEXT_15 = 7.0F;
   private static final float TEXT_16 = 14.0F;
   private static final float TEXT_17 = 14.0F;
   private static final String TEXT_18 = "3D модель";
   private static final float TEXT_19 = 10.0F;
   private static final float TEXT_20 = 7.0F;
   private static final float TEXT_21 = 7.0F;
   private static final float TEXT_22 = 7.0F;
   private static final float TEXT_23 = 7.0F;
   private static final float TEXT_24 = 14.0F;
   private static final float TEXT_25 = 14.0F;
   private static final String TEXT_26 = "3D модель";
   private static final float TEXT_27 = 10.0F;
   private static final float TEXT_28 = 7.0F;
   private static final float TEXT_29 = 7.0F;
   private static final float TEXT_30 = 7.0F;
   private static final float TEXT_31 = 7.0F;
   private static final float TEXT_32 = 14.0F;
   private static final float TEXT_33 = 14.0F;
   private static final String PARTICLES = "Частицы";
   private static final String TEXT_34 = "3D модель";
   private static final float TEXT_35 = 10.0F;
   private static final float TEXT_36 = 7.0F;
   private static final float TEXT_37 = 7.0F;
   private static final float TEXT_38 = 7.0F;
   private static final float TEXT_39 = 7.0F;
   private static final float TEXT_40 = 14.0F;
   private static final float TEXT_41 = 14.0F;
   private static final String TEXT_42 = "3D модель";
   private static final float TEXT_43 = 10.0F;
   private static final float TEXT_44 = 7.0F;
   private static final float TEXT_45 = 7.0F;
   private static final float TEXT_46 = 7.0F;
   private static final float TEXT_47 = 7.0F;
   private static final float TEXT_48 = 14.0F;
   private static final float TEXT_49 = 14.0F;
   private static final float TEXT_50 = 30.0F;
   private static final float TEXT_51 = 26.0F;
   private static final float TEXT_52 = 26.0F;
   private static final float TEXT_53 = 26.0F;
   private static final float TEXT_54 = 48.0F;
   private static final float TEXT_55 = 26.0F;
   private static final float TEXT_56 = 26.0F;
   private static final float TEXT_57 = 26.0F;
   private static final float TEXT_58 = 40.0F;
   private static final float TEXT_59 = 26.0F;
   private static final String OFF = "Выкл";
   private static final String TEXT_60 = "Вкл";
   private static final String TEXT_61 = "Вкл";
   private static final String OFF2 = "Выкл";
   private static final float TEXT_62 = 6.0F;
   private static final float TEXT_63 = 4.0F;
   private static final float TEXT_64 = 158.0F;
   private static final float TEXT_65 = 4.0F;
   private static final float TEXT_66 = 6.0F;
   private static final float TEXT_67 = 4.0F;
   private static final float TEXT_68 = 4.0F;
   private static final float TEXT_69 = 158.0F;
   private static final float TEXT_70 = 4.0F;
   private static final float TEXT_71 = 4.0F;
   private static final float TEXT_72 = 8.0F;
   private static final float TEXT_73 = 158.0F;
   private static final float TEXT_74 = 4.0F;
   private static final float TEXT_75 = 4.0F;
   private static final float TEXT_76 = 4.0F;
   private static final float TEXT_77 = 4.0F;
   private static final float TEXT_78 = 4.0F;
   private static final float TEXT_79 = 54.0F;
   private static final float TEXT_80 = 26.0F;
   private static final float TEXT_81 = 26.0F;
   private static final float TEXT_82 = 7.0F;
   private static final double TEXT_83 = 144.0;
   private static final float TEXT_84 = 26.0F;
   private static final float TEXT_85 = 158.0F;
   private static final float TEXT_86 = 41.0F;
   private static final double TEXT_87 = 30.0;
   private static final double TEXT_88 = 18.0;
   private static final float TEXT_89 = 26.0F;
   private static final double TEXT_90 = 30.0;
   private static final double TEXT_91 = 18.0;
   private static final float TEXT_92 = 26.0F;
   private static final double TEXT_93 = 30.0;
   private static final double TEXT_94 = 18.0;
   private static final double TEXT_95 = 30.0;
   private static final double TEXT_96 = 18.0;
   private static final float TEXT_97 = 11.0F;
   private static final float TEXT_98 = 136.0F;
   private static final float TEXT_99 = 26.0F;
   private static final float TEXT_100 = 22.0F;
   private static final float TEXT_101 = 8.0F;
   private static final double TEXT_102 = 20.0;
   private static final float TEXT_103 = 11.0F;
   private static final float TEXT_104 = 136.0F;
   private static final float TEXT_105 = 54.0F;
   private static final float TEXT_106 = 22.0F;
   private static final float TEXT_107 = 8.0F;
   private static final double TEXT_108 = 20.0;
   private static final float TEXT_109 = 54.0F;
   private static final float TEXT_110 = 22.0F;
   private static final float TEXT_111 = 28.0F;
   private static final float TEXT_112 = 26.0F;
   private static final float TEXT_113 = 7.0F;
   private static final double TEXT_114 = 144.0;
   private static final float TEXT_115 = 26.0F;
   private static final double TEXT_116 = 158.0;
   private static final float TEXT_117 = 158.0F;
   private static final float TEXT_118 = 41.0F;
   private static final float TEXT_119 = 54.0F;
   private static final double TEXT_120 = 30.0;
   private static final double TEXT_121 = 18.0;
   private static final double TEXT_122 = 158.0;
   private static final float TEXT_123 = 11.0F;
   private static final float TEXT_124 = 136.0F;
   private static final float TEXT_125 = 54.0F;
   private static final float TEXT_126 = 8.0F;
   private static final double TEXT_127 = 20.0;
   private static final double TEXT_128 = 158.0;
   private static final float TEXT_129 = 54.0F;
   private static final float TEXT_130 = 26.0F;
   private static final float TEXT_131 = 26.0F;
   private static final float TEXT_132 = 7.0F;
   private static final float TEXT_133 = 54.0F;
   private static final double TEXT_134 = 144.0;
   private static final double TEXT_135 = 158.0;
   private static final String I = "I";
   private static final String OTKLYUCHITE_ZAMENENIE_SKINA = "Отключите Заменение скина";
   private static final String OTKLYUCHITE_ZAMENENIE_SKINA2 = "Отключите Заменение скина";
   private static final float TEXT_136 = 0.01F;
   private static final float TEXT_137 = 158.0F;
   private static final float TEXT_138 = 158.0F;
   private static final float TEXT_139 = 12.0F;
   private static final float TEXT_140 = 158.0F;
   private static final float TEXT_141 = 26.0F;
   private static final float TEXT_142 = 0.75F;
   private static final float TEXT_143 = 158.0F;
   private static final float TEXT_144 = 12.0F;
   private static final float TEXT_145 = 158.0F;
   private static final float TEXT_146 = 12.0F;
   private static final float TEXT_147 = 11.0F;
   private static final float TEXT_148 = 8.0F;
   private static final String F = "F";
   private static final String F2 = "F";
   private static final float TEXT_149 = 158.0F;
   private static final float TEXT_150 = 11.0F;
   private static final float TEXT_151 = 8.0F;
   private static final float TEXT_152 = 33.0F;
   private static final float TEXT_153 = 0.96F;
   private static final float TEXT_154 = 0.04F;
   private static final float TEXT_155 = 79.0F;
   private static final float TEXT_156 = 0.5F;
   private static final float TEXT_157 = 255.0F;
   private static final float TEXT_158 = 11.0F;
   private static final float TEXT_159 = 158.0F;
   private static final float TEXT_160 = 11.0F;
   private static final float TEXT_161 = 8.0F;
   private static final float TEXT_162 = 54.0F;
   private static final String VID = "Вид";
   private static final float TEXT_163 = 5.0F;
   private static final float TEXT_164 = 26.0F;
   private static final float TEXT_165 = 0.05F;
   private static final float TEXT_166 = 0.5F;
   private static final float TEXT_167 = 3.0F;
   private static final float TEXT_168 = 26.0F;
   private static final String OT_GOLOVY = "От головы";
   private static final String ENABLE_PARTICLES = "Включить частицы";
   private static final float TEXT_169 = 11.0F;
   private static final float TEXT_170 = 5.0F;
   private static final float TEXT_171 = 26.0F;
   private static final float TEXT_172 = 11.0F;
   private static final float TEXT_173 = 5.0F;
   private static final float TEXT_174 = 26.0F;
   private static final float TEXT_175 = 11.0F;
   private static final float TEXT_176 = 5.0F;
   private static final float TEXT_177 = 11.0F;
   private static final float TEXT_178 = 5.0F;
   private static final float TEXT_179 = 26.0F;
   private static final float TEXT_180 = 100.0F;
   private static final float TEXT_181 = 100.0F;
   private static final String SIZE_3D = "Размер 3D";
   private static final float TEXT_182 = 11.0F;
   private static final float TEXT_183 = 158.0F;
   private static final float TEXT_184 = 11.0F;
   private static final float TEXT_185 = 22.0F;
   private static final float TEXT_186 = 0.01F;
   private static final String PARTICLES2 = "Частицы";
   private static final float TEXT_187 = 11.0F;
   private static final float TEXT_188 = 158.0F;
   private static final float TEXT_189 = 11.0F;
   private static final float TEXT_190 = 22.0F;
   private static final float TEXT_191 = 22.0F;
   private static final float TEXT_192 = 28.0F;
   private static final float TEXT_193 = 0.05F;
   private static final float TEXT_194 = 0.5F;
   private static final float TEXT_195 = 3.0F;
   private static final float TEXT_196 = 26.0F;
   private static final float TEXT_197 = 54.0F;
   private static final float TEXT_198 = 11.0F;
   private static final float TEXT_199 = 5.0F;
   private static final float TEXT_200 = 158.0F;
   private static final float TEXT_201 = 41.0F;
   private static final float TEXT_202 = 30.0F;
   private static final float TEXT_203 = 18.0F;
   private static final float TEXT_204 = 7.0F;
   private static final float TEXT_205 = 12.0F;
   private static final float TEXT_206 = 4.0F;
   private static final float TEXT_207 = 14.0F;
   private static final float TEXT_208 = 14.0F;
   private static final float TEXT_209 = 6.0F;
   private static final float TEXT_210 = 54.0F;
   private static final float TEXT_211 = 11.0F;
   private static final float TEXT_212 = 14.0F;
   private static final float TEXT_213 = 158.0F;
   private static final float TEXT_214 = 11.0F;
   private static final float TEXT_215 = 14.0F;
   private static final float TEXT_216 = 11.0F;
   private static final float TEXT_217 = 136.0F;
   private static final float TEXT_218 = 4.0F;
   private static final float TEXT_219 = 13.0F;
   private static final float TEXT_220 = 6.5F;
   private static final float TEXT_221 = 0.35F;
   private static final float TEXT_222 = 5.5F;
   private static final float TEXT_223 = 11.0F;
   private static final float TEXT_224 = 136.0F;
   private static final float TEXT_225 = 11.0F;
   private static final float TEXT_226 = 136.0F;
   private static final float TEXT_227 = 4.0F;
   private static final float TEXT_228 = 13.0F;
   private static final float TEXT_229 = 6.5F;
   private static final float TEXT_230 = 0.35F;
   private static final float TEXT_231 = 5.5F;
   private static final float TEXT_232 = 54.0F;
   private static final float TEXT_233 = 26.0F;
   private static final float TEXT_234 = 7.0F;
   private static final double TEXT_235 = 144.0;
   private static final double TEXT_236 = 24.0;
   private static final float TEXT_237 = 6.0F;
   private static final float TEXT_238 = 0.35F;
   private static final String R = "r";
   private static final float TEXT_239 = 11.0F;
   private static final float TEXT_240 = 4.0F;
   private static final float TEXT_241 = 6.0F;
   private static final float TEXT_242 = 12.0F;
   private static final float TEXT_243 = 16.0F;
   private static final float TEXT_244 = 4.0F;
   private static final float TEXT_245 = 138.0F;
   private static final float TEXT_246 = 26.0F;
   private static final float TEXT_247 = 8.0F;
   private static final float TEXT_248 = 87.0F;
   private static final float TEXT_249 = 92.0F;
   private static final float TEXT_250 = 54.0F;
   private static final float TEXT_251 = 26.0F;
   private static final float TEXT_252 = 7.0F;
   private static final float TEXT_253 = 12.0F;
   private static final float TEXT_254 = 7.0F;

   public void updatePosition(float var1, float var2) {
      if (this.enabled) {
         this.resetToggles();
      } else {
         float var3 = this.getTotalHeight();
         this.value = Math.clamp(var1 + TEXT_62, TEXT_63, mc.getWindow().getScreenWidth() - TEXT_64 - TEXT_65);
         this.value2 = Math.clamp(var2 + TEXT_66, TEXT_67, mc.getWindow().getScreenHeight() - var3 - TEXT_68);
         this.enabled = true;
         this.updateLayout();
      }
   }

   private void renderCheckbox(float var1, float var2, float var3) {
      if (this.enabled2 && this.isCheckboxEnabled()) {
         this.updateSlider(var1);
      }

      this.animation2.setTargetValue(this.checkboxSetting.getValue() ? 1.0F : 0.0F);
      if (this.checkboxSetting3 != null) {
         this.animation4.setTargetValue(this.checkboxSetting3.getValue() ? 1.0F : 0.0F);
      }

      float var4 = this.animation2.getValue();
      float var5 = var3;
      float var6 = this.value3 + TEXT_162;
      if (this.multiChoiceSetting != null) {
         this.drawSettingText(
            VID,
            this.multiChoiceSetting.getModuleOption().getText(),
            var6 + TEXT_163,
            getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var5),
            getThemeColorAlpha(ThemeColor.WINDOW_SUR_TEXT, var5)
         );
         List var7 = this.multiChoiceSetting.getValue();
         float var8 = var6 + TEXT_164;
         float var9 = Math.min(TEXT_165, TEXT_166 / var7.size());

         for (int var10 = 0; var10 < var7.size(); var10++) {
            float var11 = Math.clamp(var3 * (1.0F + var7.size() * var9) - var10 * var9, 0.0F, 1.0F);
            var11 = var11 * var11 * (TEXT_167 - 2.0F * var11);
            this.renderChoice(this.multiChoiceSetting, (ModuleOption)var7.get(var10), var8 + var10 * TEXT_168, var3, var11, var1, var2);
         }
      }

      float var17 = var6 + this.getPopupHeight();
      Render2D.drawText(
         Fonts.getMediumFontPacket(),
         this.checkboxSetting3 != null ? OT_GOLOVY : ENABLE_PARTICLES,
         this.value + TEXT_169,
         var17 + TEXT_170,
         11,
         getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var5)
      );
      this.renderSlider(var17, var4, var5);
      if (this.checkboxSetting3 != null) {
         float var18 = var17 + TEXT_171;
         Render2D.drawText(
            Fonts.getMediumFontPacket(), this.text4, this.value + TEXT_172, var18 + TEXT_173, 11, getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var5)
         );
         this.renderSlider(var18, this.animation4.getValue(), var5);
      }

      if (this.checkboxSetting2 != null) {
         this.animation3.setTargetValue(this.checkboxSetting2.getValue() ? 1.0F : 0.0F);
         float var19 = var17 + TEXT_174 + this.getHeaderHeight();
         Render2D.drawText(
            Fonts.getMediumFontPacket(), this.text3, this.value + TEXT_175, var19 + TEXT_176, 11, getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var5)
         );
         this.renderSlider(var19, this.animation3.getValue(), var5);
      }

      if (this.checkboxSetting4 != null) {
         this.animation5.setTargetValue(this.checkboxSetting4.getValue() ? 1.0F : 0.0F);
         float var20 = this.getContentHeight(var17);
         Render2D.drawText(
            Fonts.getMediumFontPacket(), this.text5, this.value + TEXT_177, var20 + TEXT_178, 11, getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var5)
         );
         this.renderSlider(var20, this.animation5.getValue(), var5);
         if (this.isSliderEnabled()) {
            if (this.enabled3) {
               this.setSliderValue(var1);
            }

            float var22 = var20 + TEXT_179;
            String var24 = Math.round(this.sliderSetting2.getValue() * TEXT_180) / TEXT_181 + "";
            Render2D.drawText(
               Fonts.getMediumFontPacket(), SIZE_3D, this.value + TEXT_182, var22, 11, getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var5)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var24,
               this.value + TEXT_183 - TEXT_184 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var24, 11),
               var22,
               11,
               getThemeColorAlpha(ThemeColor.WINDOW_SUR_TEXT, var5)
            );
            this.render(var22 + TEXT_185, var5);
         }
      }

      float var21 = this.checkboxSetting3 == null ? var4 : Math.max(var4, this.animation4.getValue());
      float var23 = var5 * var21;
      if (!(var23 <= TEXT_186)) {
         float var25 = var6 + this.getContentHeight();
         String var27 = this.function.apply(this.sliderSetting.getValue());
         Render2D.drawText(
            Fonts.getMediumFontPacket(), PARTICLES2, this.value + TEXT_187, var25, 11, getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var23)
         );
         Render2D.drawText(
            Fonts.getMediumFontPacket(),
            var27,
            this.value + TEXT_188 - TEXT_189 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var27, 11),
            var25,
            11,
            getThemeColorAlpha(ThemeColor.WINDOW_SUR_TEXT, var23)
         );
         this.render6(var25 + TEXT_190, var23);
         if (this.multiChoiceSetting2 != null) {
            List var12 = this.multiChoiceSetting2.getValue();
            float var13 = var25 + TEXT_191 + TEXT_192;
            float var14 = Math.min(TEXT_193, TEXT_194 / var12.size());

            for (int var15 = 0; var15 < var12.size(); var15++) {
               float var16 = Math.clamp(var3 * (1.0F + var12.size() * var14) - var15 * var14, 0.0F, 1.0F);
               var16 = var16 * var16 * (TEXT_195 - 2.0F * var16);
               this.renderOption((ModuleOption)var12.get(var15), var13 + var15 * TEXT_196, var3 * var23, var16, var1, var2);
            }
         }
      }
   }

   public SettingsPopup(String var1, CheckboxSetting var2, SliderSetting var3, MultiChoiceSetting var4) {
      this(var1, var2, var3, var4, null, null);
   }

   private void setSliderValue(float var1) {
      if (this.sliderSetting2 != null) {
         this.handleSliderDrag(this.sliderSetting2, var1);
      }
   }

   private float getSliderValue() {
      return this.getSliderProgress(this.sliderSetting);
   }

   private float smoothScroll2(float var1) {
      float var2 = this.value3 + this.value4 * TEXT_156;
      return var2 + (var1 - var2) / this.value5;
   }

   private float getSliderProgress(SliderSetting var1) {
      float var2 = var1.getSliderValue() - var1.getOffsetX();
      return var2 == 0.0F ? 0.0F : (var1.getValue() - var1.getOffsetX()) / var2;
   }

   private void renderOption(ModuleOption var1, float var2, float var3, float var4, float var5, float var6) {
      this.renderOption(var1, this.isHoveredOption(var1), var2, var3, var4, var5, var6);
   }

   private void toggleOption(ModuleOption var1) {
      if (this.multiChoiceSetting2 != null) {
         this.multiChoiceSetting2.onOptionChanged(var1);
      } else if (this.itemListSetting != null) {
         var1.setEnabled(!var1.getEnabled());
      } else {
         this.supplier.get().onOptionChanged(var1);
      }
   }

   private void updateSlider(float var1) {
      this.handleSliderDrag(this.sliderSetting, var1);
   }

   public boolean onMouseClicked(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      var1 = this.smoothScroll(var1);
      var2 = this.smoothScroll2(var2);
      if (var3 == 0 && this.hasControls()) {
         float var18 = this.value3 + TEXT_79;
         if (this.multiChoiceSetting != null) {
            float var21 = var18 + TEXT_80;
            int var23 = (int)((var2 - var21) / TEXT_81);
            if (var23 >= 0
               && var23 < this.multiChoiceSetting.getValue().size()
               && WorldToScreen.isPointInRect(var1, var2, this.value + TEXT_82, var21, TEXT_83, this.multiChoiceSetting.getValue().size() * TEXT_84)) {
               this.multiChoiceSetting.onOptionChanged(this.multiChoiceSetting.getValue().get(var23));
               return true;
            }
         }

         float var22 = var18 + this.getPopupHeight();
         float var24 = this.value + TEXT_85 - TEXT_86;
         float var7 = var22 + 2.0F;
         if (WorldToScreen.isPointInRect(var1, var2, var24, var7, TEXT_87, TEXT_88)) {
            this.checkboxSetting.setValue(!this.checkboxSetting.getValue());
            return true;
         }

         if (this.checkboxSetting3 != null) {
            float var8 = var22 + TEXT_89 + 2.0F;
            if (WorldToScreen.isPointInRect(var1, var2, var24, var8, TEXT_90, TEXT_91)) {
               this.checkboxSetting3.setValue(!this.checkboxSetting3.getValue());
               return true;
            }
         }

         if (this.checkboxSetting2 != null) {
            float var25 = var22 + TEXT_92 + this.getHeaderHeight() + 2.0F;
            if (WorldToScreen.isPointInRect(var1, var2, var24, var25, TEXT_93, TEXT_94)) {
               boolean var29 = !this.checkboxSetting2.getValue();
               this.checkboxSetting2.setValue(var29);
               if (var29 && this.checkboxSetting4 != null) {
                  this.checkboxSetting4.setValue(false);
               }

               return true;
            }
         }

         if (this.checkboxSetting4 != null) {
            float var26 = this.getContentHeight(var22);
            if (WorldToScreen.isPointInRect(var1, var2, var24, var26 + 2.0F, TEXT_95, TEXT_96)) {
               if (!this.checkboxSetting4.getValue() && this.checkboxSetting2 != null && this.checkboxSetting2.getValue()) {
                  this.warnSkinReplacement();
                  return true;
               }

               this.checkboxSetting4.setValue(!this.checkboxSetting4.getValue());
               return true;
            }

            if (this.isSliderEnabled()) {
               float var9 = this.value + TEXT_97;
               float var10 = TEXT_98;
               float var11 = var26 + TEXT_99 + TEXT_100;
               if (WorldToScreen.isPointInRect(var1, var2, var9, var11 - TEXT_101, var10, TEXT_102)) {
                  this.enabled3 = true;
                  this.setSliderValue(var1);
                  return true;
               }
            }
         }

         if (this.isCheckboxEnabled()) {
            float var27 = this.value + TEXT_103;
            float var28 = TEXT_104;
            float var30 = this.value3 + TEXT_105 + this.getContentHeight() + TEXT_106;
            if (WorldToScreen.isPointInRect(var1, var2, var27, var30 - TEXT_107, var28, TEXT_108)) {
               this.enabled2 = true;
               this.updateSlider(var1);
               return true;
            }

            if (this.multiChoiceSetting2 != null) {
               List var31 = this.multiChoiceSetting2.getValue();
               float var12 = this.value3 + TEXT_109 + this.getContentHeight() + TEXT_110 + TEXT_111;
               int var13 = (int)((var2 - var12) / TEXT_112);
               if (var13 >= 0
                  && var13 < var31.size()
                  && WorldToScreen.isPointInRect(var1, var2, this.value + TEXT_113, var12, TEXT_114, var31.size() * TEXT_115)) {
                  this.multiChoiceSetting2.onOptionChanged((ModuleOption)var31.get(var13));
                  return true;
               }
            }
         }

         if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value3, TEXT_116, this.getTotalHeight())) {
            return true;
         }

         this.resetToggles();
         return false;
      } else if (var3 == 0 && this.isCheckboxOnly()) {
         float var17 = this.value + TEXT_117 - TEXT_118;
         float var20 = this.value3 + TEXT_119 + 2.0F;
         if (WorldToScreen.isPointInRect(var1, var2, var17, var20, TEXT_120, TEXT_121)) {
            this.checkboxSetting.setValue(!this.checkboxSetting.getValue());
            return true;
         }

         if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value3, TEXT_122, this.getTotalHeight())) {
            return true;
         }

         this.resetToggles();
         return false;
      } else if (var3 == 0 && this.isSlider()) {
         float var16 = this.value + TEXT_123;
         float var19 = TEXT_124;
         if (WorldToScreen.isPointInRect(var1, var2, var16, this.value3 + TEXT_125 - TEXT_126, var19, TEXT_127)) {
            this.enabled2 = true;
            this.updateSlider(var1);
            return true;
         }

         if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value3, TEXT_128, this.getTotalHeight())) {
            return true;
         }

         this.resetToggles();
         return false;
      } else {
         if (var3 == 0 && !this.hasControls() && !this.isCheckboxOnly()) {
            List var4 = this.getOptions();
            int var5 = (int)((var2 - this.value3 - TEXT_129) / TEXT_130);
            float var6 = var4.size() * TEXT_131;
            if (var5 >= 0 && var5 < var4.size() && WorldToScreen.isPointInRect(var1, var2, this.value + TEXT_132, this.value3 + TEXT_133, TEXT_134, var6)) {
               this.toggleOption((ModuleOption)var4.get(var5));
               return true;
            }
         }

         if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value3, TEXT_135, this.getTotalHeight())) {
            return true;
         }

         this.resetToggles();
         return false;
      }
   }

   public SettingsPopup(String var1, String var2, ItemListSetting var3) {
      this.text5 = TEXT_10;
      this.animation = new CategoryAnimation(0.0F, TEXT_11, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_12, EasingCurves.doubleTransform7);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_13, EasingCurves.doubleTransform7);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_14, EasingCurves.doubleTransform7);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_15, EasingCurves.doubleTransform7);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_16, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_17, EasingCurves.doubleTransform6);
      this.identityHashMap = new IdentityHashMap<>();
      this.identityHashMap2 = new IdentityHashMap<>();
      this.eventListener = new EventListener<Render2DEvent>() {
         public void onAimTarget(Render2DEvent var1) {
            SettingsPopup.this.render(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -100;
         }
      };
      this.value5 = 1.0F;
      this.text = var1;
      this.text2 = var2;
      this.itemListSetting = var3;
      this.supplier = null;
      this.multiChoiceSetting = null;
      this.multiChoiceSetting2 = null;
      this.checkboxSetting = null;
      this.checkboxSetting2 = null;
      this.text3 = null;
      this.checkboxSetting3 = null;
      this.text4 = null;
      this.sliderSetting = null;
      this.function = null;
   }

   private void renderSlider(float var1, float var2, float var3) {
      int var4 = ColorHelper.lerpColor(getThemeColorAlpha(ThemeColor.DEACTIVE_STATE, var3), getThemeColorAlpha(ThemeColor.ACTIVE_STATE, var3), var2);
      int var5 = getThemeColorAlpha(ThemeColor.CIRCLE, var3);
      float var6 = this.value + TEXT_200 - TEXT_201;
      Render2D.drawRoundedRect4(var6, var1 + 2.0F, TEXT_202, TEXT_203, TEXT_204, var4);
      Render2D.drawRoundedRect4(var6 + 2.0F + TEXT_205 * var2, var1 + TEXT_206, TEXT_207, TEXT_208, TEXT_209, var5);
   }

   private boolean isHoveredOption(ModuleOption var1) {
      if (this.multiChoiceSetting2 != null) {
         return this.multiChoiceSetting2.getModuleOption() == var1;
      } else {
         return this.itemListSetting != null ? var1.getEnabled() : this.supplier.get().getModuleOption() == var1;
      }
   }

   private void render(float var1, float var2) {
      this.animation7.setTargetValue(this.getSliderProgress(this.sliderSetting2));
      float var3 = Math.clamp(this.animation7.getValue(), 0.0F, 1.0F);
      float var4 = this.value + TEXT_225;
      float var5 = TEXT_226;
      float var6 = TEXT_227;
      Render2D.drawRoundedRect4(var4, var1, var5, var6, 2.0F, getThemeColorAlpha(ThemeColor.WINDOW_BACKGROUND_TWO, var2));
      Render2D.drawRoundedRect4(var4, var1, Math.max(var6, var5 * var3), var6, 2.0F, getThemeColorAlpha(ThemeColor.MAIN, var2));
      float var7 = TEXT_228;
      float var8 = var4 + var5 * var3 - var7 / 2.0F;
      float var9 = var1 + var6 / 2.0F - var7 / 2.0F;
      Render2D.drawRoundedRect4(var8 - 1.0F, var9 - 1.0F, var7 + 2.0F, var7 + 2.0F, TEXT_229, getThemeColorAlpha(ThemeColor.MAIN, TEXT_230 * var2));
      Render2D.drawRoundedRect4(var8, var9, var7, var7, TEXT_231, getThemeColorAlpha(ThemeColor.CIRCLE, var2));
   }

   private void handleSliderDrag(SliderSetting var1, float var2) {
      float var3 = this.value + TEXT_223;
      float var4 = TEXT_224;
      float var5 = (var2 - var3) / var4 * (var1.getSliderValue() - var1.getOffsetX()) + var1.getOffsetX();
      if (var1.getValue4() > 0.0F) {
         var5 = (float)RotationMath.roundToStep(var5, var1.getValue4());
      }

      var1.setValue(var5);
   }

   private boolean hasControls() {
      return this.checkboxSetting != null && this.sliderSetting != null;
   }

   private String getValueText() {
      if (this.hasControls()) {
         if (!this.isCheckboxEnabled()) {
            return OFF;
         } else {
            return this.multiChoiceSetting2 != null ? this.multiChoiceSetting2.getModuleOption().getText() : TEXT_60;
         }
      } else if (this.isCheckboxOnly()) {
         return this.checkboxSetting.getValue() ? TEXT_61 : OFF2;
      } else if (this.isSlider()) {
         return this.function.apply(this.sliderSetting.getValue());
      } else if (this.itemListSetting != null) {
         long var1 = this.itemListSetting.getValue().stream().filter(ModuleOption::getEnabled).count();
         return "" + var1 + this.itemListSetting.getValue().size();
      } else {
         return this.supplier.get().getModuleOption().getText();
      }
   }

   public SettingsPopup(String var1, String var2, CheckboxSetting var3) {
      this.text5 = TEXT_42;
      this.animation = new CategoryAnimation(0.0F, TEXT_43, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_44, EasingCurves.doubleTransform7);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_45, EasingCurves.doubleTransform7);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_46, EasingCurves.doubleTransform7);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_47, EasingCurves.doubleTransform7);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_48, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_49, EasingCurves.doubleTransform6);
      this.identityHashMap = new IdentityHashMap<>();
      this.identityHashMap2 = new IdentityHashMap<>();
      this.eventListener = new EventListener<Render2DEvent>() {
         public void onAimTarget(Render2DEvent var1) {
            SettingsPopup.this.render(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -100;
         }
      };
      this.value5 = 1.0F;
      this.text = var1;
      this.text2 = var2;
      this.itemListSetting = null;
      this.supplier = null;
      this.multiChoiceSetting = null;
      this.multiChoiceSetting2 = null;
      this.checkboxSetting = var3;
      this.checkboxSetting2 = null;
      this.text3 = null;
      this.checkboxSetting3 = null;
      this.text4 = null;
      this.sliderSetting = null;
      this.function = null;
   }

   private void renderSlider(float var1, float var2) {
      if (this.enabled2) {
         this.updateSlider(var1);
      }

      float var3 = this.value3 + TEXT_210;
      this.render6(var3, var2);
      String var4 = this.function.apply(this.sliderSetting.getOffsetX());
      String var5 = this.function.apply(this.sliderSetting.getSliderValue());
      int var6 = getThemeColorAlpha(ThemeColor.WINDOW_SUR_TEXT, var2);
      Render2D.drawText(Fonts.getMediumFontPacket(), var4, this.value + TEXT_211, var3 + TEXT_212, 10, var6);
      Render2D.drawText(
         Fonts.getMediumFontPacket(),
         var5,
         this.value + TEXT_213 - TEXT_214 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5, 10),
         var3 + TEXT_215,
         10,
         var6
      );
   }

   private void render(float var1) {
      this.animation2.setTargetValue(this.checkboxSetting.getValue() ? 1.0F : 0.0F);
      float var2 = this.animation2.getValue();
      float var3 = this.value3 + TEXT_197;
      Render2D.drawText(
         Fonts.getMediumFontPacket(), this.text2, this.value + TEXT_198, var3 + TEXT_199, 11, getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var1)
      );
      this.renderSlider(var3, var2, var1);
   }

   public SettingsPopup setSetting(CheckboxSetting var1, SliderSetting var2) {
      this.checkboxSetting4 = var1;
      this.sliderSetting2 = var2;
      return this;
   }

   private float smoothScroll(float var1) {
      float var2 = this.value + TEXT_155;
      return var2 + (var1 - var2) / this.value5;
   }

   public void reset() {
      this.enabled2 = false;
      this.enabled3 = false;
   }

   private void render(Render2DEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (!(mc.gui.screen() instanceof ChatScreen)) {
            this.resetToggles();
         }

         this.animation.setTargetValue(this.enabled ? 1.0F : 0.0F);
         float var2 = Math.clamp(this.animation.getValue(), 0.0F, 1.0F);
         if (!(var2 <= TEXT_136)) {
            if (mc.getWindow().getScreenWidth() > 0 && mc.getWindow().getScreenHeight() > 0) {
               this.updateLayout();
               float var3 = this.smoothScroll(var1.getValue());
               float var4 = this.smoothScroll2(var1.getValue2());
               Matrix4f var5 = new Matrix4f(RenderContext.getMatrix());
               float var6 = RenderContext.getValue();

               try {
                  RenderContext.setMatrix(new Matrix4f());
                  WorldToScreen.renderQuad(this.value, this.value3, TEXT_137, this.value4, this.value5);
                  RenderContext.setValue(var6 * var2);
                  Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

                  try {
                     if (GuiShapeBatcher.isGlassEnabled()) {
                        GuiShapeBatcher.drawShadow(this.value, this.value3, TEXT_138, this.value4, TEXT_139);
                     } else {
                        Render2D.drawRoundedRect(
                           this.value, this.value3, TEXT_140, this.value4, TEXT_141, getThemeColorAlpha(ThemeColor.WINDOW_SHADOW, TEXT_142)
                        );
                        Render2D.drawRoundedRect4(
                           this.value, this.value3, TEXT_143, this.value4, TEXT_144, ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND)
                        );
                        GuiShapeBatcher.drawShadow3(this.value, this.value3, TEXT_145, this.value4, TEXT_146);
                     }

                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        this.text,
                        this.value + TEXT_147,
                        this.value3 + TEXT_148,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     float var7 = RenderContext.measureTextWidth(Fonts.getIconFontPacket(), F, 12);
                     Render2D.drawText(
                        Fonts.getIconFontPacket(),
                        F2,
                        this.value + TEXT_149 - TEXT_150 - var7,
                        this.value3 + TEXT_151,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.MAIN)
                     );
                     int var8 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT);
                     this.drawSettingText(this.text2, this.getValueText(), this.value3 + TEXT_152, var8, var8);
                     if (this.hasControls()) {
                        this.renderCheckbox(var3, var4, 1.0F);
                     } else if (this.isCheckboxOnly()) {
                        this.render(1.0F);
                     } else if (this.isSlider()) {
                        this.renderSlider(var3, 1.0F);
                     } else {
                        List var9 = this.getOptions();

                        for (int var10 = 0; var10 < var9.size(); var10++) {
                           this.renderSetting((ModuleOption)var9.get(var10), var10, 1.0F, 1.0F, var3, var4);
                        }
                     }
                  } finally {
                     Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
                     GuiShapeBatcher.flushRoundedRects();
                  }
               } finally {
                  RenderContext.getMatrix().set(var5);
                  RenderContext.setValue(var6);
               }
            }
         }
      } else {
         this.resetToggles();
         this.animation.snapTo(0.0F);
      }
   }

   private float getHeaderHeight() {
      return this.checkboxSetting3 != null ? TEXT_59 : 0.0F;
   }

   public SettingsPopup(String var1, CheckboxSetting var2, SliderSetting var3) {
      this(var1, var2, var3, null, null, null);
   }

   private void warnSkinReplacement() {
      NotificationManager.addNotification(I, OTKLYUCHITE_ZAMENENIE_SKINA, ColorHelper.packRgb(255, 70, 70));
      if (mc.player != null) {
         ChatUtil.sendChatMessage(OTKLYUCHITE_ZAMENENIE_SKINA2);
      }
   }

   private void renderChoice(MultiChoiceSetting var1, ModuleOption var2, float var3, float var4, float var5, float var6, float var7) {
      this.renderOption(var2, var1.getModuleOption() == var2, var3, var4, var5, var6, var7);
   }

   private void updateLayout() {
      this.value3 = this.value2;
      this.value4 = this.getTotalHeight();
      this.value5 = TEXT_153 + TEXT_154 * Math.clamp(this.animation.getValue(), 0.0F, 1.0F);
   }

   private void render6(float var1, float var2) {
      this.animation6.setTargetValue(this.getSliderValue());
      float var3 = Math.clamp(this.animation6.getValue(), 0.0F, 1.0F);
      float var4 = this.value + TEXT_216;
      float var5 = TEXT_217;
      float var6 = TEXT_218;
      Render2D.drawRoundedRect4(var4, var1, var5, var6, 2.0F, getThemeColorAlpha(ThemeColor.WINDOW_BACKGROUND_TWO, var2));
      Render2D.drawRoundedRect4(var4, var1, Math.max(var6, var5 * var3), var6, 2.0F, getThemeColorAlpha(ThemeColor.MAIN, var2));
      float var7 = TEXT_219;
      float var8 = var4 + var5 * var3 - var7 / 2.0F;
      float var9 = var1 + var6 / 2.0F - var7 / 2.0F;
      Render2D.drawRoundedRect4(var8 - 1.0F, var9 - 1.0F, var7 + 2.0F, var7 + 2.0F, TEXT_220, getThemeColorAlpha(ThemeColor.MAIN, TEXT_221 * var2));
      Render2D.drawRoundedRect4(var8, var9, var7, var7, TEXT_222, getThemeColorAlpha(ThemeColor.CIRCLE, var2));
   }

   private void renderOption(ModuleOption var1, boolean var2, float var3, float var4, float var5, float var6, float var7) {
      CategoryAnimation var8 = this.identityHashMap.computeIfAbsent(var1, var0 -> new CategoryAnimation(0.0F, TEXT_254, EasingCurves.doubleTransform7));
      CategoryAnimation var9 = this.identityHashMap2.computeIfAbsent(var1, var0 -> new CategoryAnimation(0.0F, TEXT_253, EasingCurves.doubleTransform6));
      var8.setTargetValue(var2 ? 1.0F : 0.0F);
      boolean var10 = this.enabled && WorldToScreen.isPointInRect(var6, var7, this.value + TEXT_234, var3 - 2.0F, TEXT_235, TEXT_236);
      var9.setTargetValue(var10 ? 1.0F : 0.0F);
      float var11 = var8.getValue();
      float var12 = var9.getValue();
      float var13 = var4 * var5;
      float var14 = TEXT_237 * (1.0F - var5);
      int var15 = ColorHelper.lerpColor(
         getThemeColorAlpha(ThemeColor.WINDOW_SUR_TEXT, var13), getThemeColorAlpha(ThemeColor.WINDOW_TEXT, var13), Math.max(var11, var12 * TEXT_238)
      );
      Render2D.drawText(
         Fonts.getIconFontPacket(),
         R,
         this.value + TEXT_239 + TEXT_240 * (1.0F - var11) + var14,
         var3 + TEXT_241,
         11,
         getThemeColorAlpha(ThemeColor.MAIN, var11 * var13)
      );
      Render2D.drawText(
         Fonts.getMediumFontPacket(), var1.getText(), this.value + TEXT_242 + TEXT_243 * var11 + 2.0F * var12 + var14, var3 + TEXT_244, 11, var15
      );
   }

   public void updatePosition(float var1, float var2, float var3) {
      if (this.enabled) {
         this.resetToggles();
      } else {
         float var4 = this.getTotalHeight();
         float var5 = mc.getWindow().getScreenWidth();
         float var6 = mc.getWindow().getScreenHeight();
         float var7 = var5 - TEXT_69 - TEXT_70;
         float var8 = var6 - var4 - TEXT_71;
         float var9 = TEXT_72;
         float var10 = var1 + var3 + var9;
         float var11 = var1 - TEXT_73 - var9;
         if (var10 <= var7) {
            this.value = Math.max(TEXT_74, var10);
         } else if (var11 >= TEXT_75) {
            this.value = Math.min(var11, var7);
         } else {
            this.value = Math.clamp(var10, TEXT_76, var7);
         }

         this.value2 = Math.clamp(var2, TEXT_77, Math.max(TEXT_78, var8));
         this.enabled = true;
         this.updateLayout();
      }
   }

   private float getTotalHeight() {
      if (this.hasControls()) {
         float var1 = TEXT_245 + this.getContentHeight4();
         if (this.multiChoiceSetting2 != null) {
            var1 += this.multiChoiceSetting2.getValue().size() * TEXT_246 + TEXT_247;
         }

         return var1;
      } else if (this.isCheckboxOnly()) {
         return TEXT_248;
      } else {
         return this.isSlider() ? TEXT_249 : TEXT_250 + this.getOptions().size() * TEXT_251 + TEXT_252;
      }
   }

   public void resetToggles() {
      this.enabled = false;
      this.enabled2 = false;
      this.enabled3 = false;
   }

   private float getContentHeight() {
      return TEXT_58 + this.getContentHeight4();
   }

   private float getPopupHeight() {
      return this.multiChoiceSetting == null ? 0.0F : (this.multiChoiceSetting.getValue().size() + 1) * TEXT_57;
   }

   private float getContentHeight(float var1) {
      return var1 + TEXT_55 + this.getHeaderHeight() + (this.checkboxSetting2 != null ? TEXT_56 : 0.0F);
   }

   private boolean isSlider() {
      return this.checkboxSetting == null && this.sliderSetting != null;
   }

   public SettingsPopup(String var1, String var2, Supplier<MultiChoiceSetting> var3) {
      this.text5 = TEXT_18;
      this.animation = new CategoryAnimation(0.0F, TEXT_19, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_20, EasingCurves.doubleTransform7);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_21, EasingCurves.doubleTransform7);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_22, EasingCurves.doubleTransform7);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_23, EasingCurves.doubleTransform7);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_24, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_25, EasingCurves.doubleTransform6);
      this.identityHashMap = new IdentityHashMap<>();
      this.identityHashMap2 = new IdentityHashMap<>();
      this.eventListener = new EventListener<Render2DEvent>() {
         public void onAimTarget(Render2DEvent var1) {
            SettingsPopup.this.render(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -100;
         }
      };
      this.value5 = 1.0F;
      this.text = var1;
      this.text2 = var2;
      this.itemListSetting = null;
      this.supplier = var3;
      this.multiChoiceSetting = null;
      this.multiChoiceSetting2 = null;
      this.checkboxSetting = null;
      this.checkboxSetting2 = null;
      this.text3 = null;
      this.checkboxSetting3 = null;
      this.text4 = null;
      this.sliderSetting = null;
      this.function = null;
   }

   public SettingsPopup(
      String var1, CheckboxSetting var2, SliderSetting var3, MultiChoiceSetting var4, CheckboxSetting var5, String var6, MultiChoiceSetting var7
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, null, null);
   }

   private boolean isCheckboxEnabled() {
      return this.checkboxSetting.getValue() || this.checkboxSetting3 != null && this.checkboxSetting3.getValue();
   }

   public SettingsPopup(String var1, String var2, SliderSetting var3, Function<Float, String> var4) {
      this.text5 = TEXT_34;
      this.animation = new CategoryAnimation(0.0F, TEXT_35, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_36, EasingCurves.doubleTransform7);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_37, EasingCurves.doubleTransform7);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_38, EasingCurves.doubleTransform7);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_39, EasingCurves.doubleTransform7);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_40, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_41, EasingCurves.doubleTransform6);
      this.identityHashMap = new IdentityHashMap<>();
      this.identityHashMap2 = new IdentityHashMap<>();
      this.eventListener = new EventListener<Render2DEvent>() {
         public void onAimTarget(Render2DEvent var1) {
            SettingsPopup.this.render(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -100;
         }
      };
      this.value5 = 1.0F;
      this.text = var1;
      this.text2 = var2;
      this.itemListSetting = null;
      this.supplier = null;
      this.multiChoiceSetting = null;
      this.multiChoiceSetting2 = null;
      this.checkboxSetting = null;
      this.checkboxSetting2 = null;
      this.text3 = null;
      this.checkboxSetting3 = null;
      this.text4 = null;
      this.sliderSetting = var3;
      this.function = var4;
   }

   private boolean isSliderEnabled() {
      return this.checkboxSetting4 != null && this.checkboxSetting4.getValue() && this.sliderSetting2 != null;
   }

   private void renderSetting(ModuleOption var1, int var2, float var3, float var4, float var5, float var6) {
      this.renderOption(var1, this.value3 + TEXT_232 + var2 * TEXT_233, var3, var4, var5, var6);
   }

   private List<ModuleOption> getOptions() {
      if (this.multiChoiceSetting2 != null) {
         return this.multiChoiceSetting2.getValue();
      } else {
         return this.itemListSetting != null ? this.itemListSetting.getValue() : this.supplier.get().getValue();
      }
   }

   private void drawSettingText(String var1, String var2, float var3, int var4, int var5) {
      float var6 = this.value + TEXT_158;
      float var7 = this.value + TEXT_159 - TEXT_160;
      float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, 11);
      float var9 = Math.max(0.0F, var7 - var6 - var8 - TEXT_161);
      String var10 = RolePrefix.trimToWidth(Fonts.getMediumFontPacket(), var2, var9, 11);
      Render2D.drawText(Fonts.getMediumFontPacket(), var1, var6, var3, 11, var4);
      Render2D.drawText(
         Fonts.getMediumFontPacket(), var10, var7 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var10, 11), var3, 11, var5
      );
   }

   public SettingsPopup(
      String var1,
      CheckboxSetting var2,
      SliderSetting var3,
      MultiChoiceSetting var4,
      CheckboxSetting var5,
      String var6,
      MultiChoiceSetting var7,
      CheckboxSetting var8,
      String var9
   ) {
      this.text5 = TEXT_26;
      this.animation = new CategoryAnimation(0.0F, TEXT_27, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_28, EasingCurves.doubleTransform7);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_29, EasingCurves.doubleTransform7);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_30, EasingCurves.doubleTransform7);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_31, EasingCurves.doubleTransform7);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_32, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_33, EasingCurves.doubleTransform6);
      this.identityHashMap = new IdentityHashMap<>();
      this.identityHashMap2 = new IdentityHashMap<>();
      this.eventListener = new EventListener<Render2DEvent>() {
         public void onAimTarget(Render2DEvent var1) {
            SettingsPopup.this.render(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -100;
         }
      };
      this.value5 = 1.0F;
      this.text = var1;
      this.text2 = PARTICLES;
      this.itemListSetting = null;
      this.supplier = null;
      this.multiChoiceSetting = var7;
      this.multiChoiceSetting2 = var4;
      this.checkboxSetting = var2;
      this.checkboxSetting2 = var5;
      this.text3 = var6;
      this.checkboxSetting3 = var8;
      this.text4 = var9;
      this.sliderSetting = var3;
      this.function = var0 -> Math.round(var0) + "";
   }

   private static int getThemeColorAlpha(ThemeColor var0, float var1) {
      int var2 = ThemeManager.getThemeColor2(var0);
      return ColorHelper.withAlpha(var2, ColorHelper.getAlpha(var2) / TEXT_157 * Math.clamp(var1, 0.0F, 1.0F));
   }

   public SettingsPopup(String var1, CheckboxSetting var2, SliderSetting var3, MultiChoiceSetting var4, CheckboxSetting var5, String var6) {
      this(var1, var2, var3, var4, var5, var6, null);
   }

   private float getContentHeight4() {
      float var1 = this.checkboxSetting2 != null ? TEXT_50 : 0.0F;
      if (this.checkboxSetting3 != null) {
         var1 += TEXT_51;
      }

      if (this.multiChoiceSetting != null) {
         var1 += (this.multiChoiceSetting.getValue().size() + 1) * TEXT_52;
      }

      if (this.checkboxSetting4 != null) {
         var1 += TEXT_53;
         if (this.checkboxSetting4.getValue() && this.sliderSetting2 != null) {
            var1 += TEXT_54;
         }
      }

      return var1;
   }

   private boolean isCheckboxOnly() {
      return this.checkboxSetting != null && this.sliderSetting == null;
   }
}
