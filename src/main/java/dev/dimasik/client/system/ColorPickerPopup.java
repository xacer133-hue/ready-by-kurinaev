package dev.dimasik.client.system;

import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.ColorSetting;
import java.awt.Color;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.glfw.GLFW;

public class ColorPickerPopup extends SettingComponent<ColorSetting> {
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private float value5;
   private float value22;
   private float value32;
   private float value42;
   private int count;
   private final CategoryAnimation animation11;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation6;
   private final CategoryAnimation animation7;
   private final CategoryAnimation animation8;
   private final CategoryAnimation animation9;
   private final CategoryAnimation animation10;
   private static final float TEXT_164 = 20.0F;
   private static final float TEXT_210 = 10.0F;
   private static final float TEXT_310 = 10.0F;
   private static final float TEXT_410 = 4.0F;
   private static final float TEXT_510 = 3.0F;
   private static final float TEXT_6 = 3.0F;
   private static final float TEXT_7 = 4.0F;
   private static final float TEXT_8 = 4.0F;
   private static final float TEXT_9 = 8.0F;
   private static final float TEXT_10 = 8.0F;
   private static final float TEXT_11 = 8.0F;
   private static final String TEXT_12 = "#%02X%02X%02X%02X";
   private static final int TEXT_13 = -16777216;
   private static final float TEXT_14 = 0.65F;
   private static final double TEXT_15 = 255.0;
   private static final float TEXT_16 = 0.8F;
   private static final float TEXT_17 = 22.0F;
   private static final float TEXT_18 = 12.0F;
   private static final double TEXT_19 = 300.0;
   private static final double TEXT_20 = 0.5;
   private static final double TEXT_21 = 0.5;
   private static final float TEXT_22 = 1.5F;
   private static final float TEXT_23 = 5.0F;
   private static final float TEXT_24 = 16.0F;
   private static final float TEXT_25 = 7.0F;
   private static final float TEXT_26 = 0.3F;
   private static final float TEXT_27 = 0.35F;
   private static final float TEXT_28 = 0.3F;
   private static final float TEXT_29 = 0.25F;
   private static final float TEXT_30 = 0.55F;
   private static final float TEXT_31 = 0.01F;
   private static final float TEXT_32 = 8.0F;
   private static final float TEXT_33 = 0.01F;
   private static final double TEXT_34 = 255.0;
   private static final float TEXT_35 = 0.7F;
   private static final float TEXT_36 = 20.0F;
   private static final float TEXT_37 = 0.01F;
   private static final float TEXT_38 = 255.0F;
   private static final float TEXT_39 = 10.0F;
   private static final float TEXT_40 = 25.0F;
   private static final int TEXT_41 = -16777216;
   private static final int TEXT_42 = 16777215;
   private static final int TEXT_43 = -16777216;
   private static final float TEXT_44 = 150.0F;
   private static final float TEXT_45 = 16.0F;
   private static final float TEXT_46 = 0.3F;
   private static final float TEXT_47 = 150.0F;
   private static final float TEXT_48 = 6.0F;
   private static final float TEXT_49 = 150.0F;
   private static final float TEXT_50 = 6.0F;
   private static final float TEXT_51 = 0.35F;
   private static final float TEXT_52 = 6.0F;
   private static final float TEXT_53 = 6.0F;
   private static final float TEXT_54 = 138.0F;
   private static final float TEXT_55 = 80.0F;
   private static final float TEXT_56 = 3.0F;
   private static final int TEXT_57 = -16777216;
   private static final int TEXT_58 = -16777216;
   private static final float TEXT_59 = 6.0F;
   private static final float TEXT_60 = 6.0F;
   private static final float TEXT_61 = 92.0F;
   private static final float TEXT_62 = 6.0F;
   private static final float TEXT_63 = 138.0F;
   private static final double TEXT_64 = 255.0;
   private static final String HUD_HUE = "hud/hue";
   private static final int TEXT_65 = 16777215;
   private static final float TEXT_66 = 6.0F;
   private static final float TEXT_67 = 6.0F;
   private static final float TEXT_68 = 103.0F;
   private static final float TEXT_69 = 6.0F;
   private static final float TEXT_70 = 138.0F;
   private static final float TEXT_71 = 6.0F;
   private static final float TEXT_72 = 138.0F;
   private static final float TEXT_73 = 6.0F;
   private static final float TEXT_74 = 80.0F;
   private static final float TEXT_75 = 12.0F;
   private static final float TEXT_76 = 4.0F;
   private static final float TEXT_77 = 6.0F;
   private static final float TEXT_78 = 0.4F;
   private static final float TEXT_79 = 0.3F;
   private static final float TEXT_80 = 4.0F;
   private static final float TEXT_81 = 4.0F;
   private static final float TEXT_82 = 1.5F;
   private static final float TEXT_83 = 6.0F;
   private static final float TEXT_84 = 138.0F;
   private static final float TEXT_85 = 3.0F;
   private static final float TEXT_86 = 10.0F;
   private static final float TEXT_87 = 0.01F;
   private static final float TEXT_88 = 90.0F;
   private static final float TEXT_89 = 5.0F;
   private static final float TEXT_90 = 0.6F;
   private static final float TEXT_91 = 90.0F;
   private static final float TEXT_92 = 6.0F;
   private static final float TEXT_93 = 138.0F;
   private static final float TEXT_94 = 3.0F;
   private static final float TEXT_95 = 10.0F;
   private static final float TEXT_96 = 0.01F;
   private static final float TEXT_97 = 101.0F;
   private static final float TEXT_98 = 5.0F;
   private static final float TEXT_99 = 0.6F;
   private static final float TEXT_100 = 101.0F;
   private static final float TEXT_101 = 6.0F;
   private static final float TEXT_102 = 66.0F;
   private static final String KOPIROVAT = "Копировать";
   private static final float TEXT_103 = 78.0F;
   private static final float TEXT_104 = 66.0F;
   private static final String VSTAVIT = "Вставить";
   private static final float TEXT_105 = 0.72F;
   private static final float TEXT_106 = 0.82F;
   private static final float TEXT_107 = 6.0F;
   private static final float TEXT_108 = 6.0F;
   private static final double TEXT_109 = 138.0;
   private static final double TEXT_110 = 80.0;
   private static final float TEXT_111 = 6.0F;
   private static final float TEXT_112 = 92.0F;
   private static final double TEXT_113 = 138.0;
   private static final double TEXT_114 = 6.0;
   private static final float TEXT_115 = 6.0F;
   private static final float TEXT_116 = 103.0F;
   private static final double TEXT_117 = 138.0;
   private static final double TEXT_118 = 6.0;
   private static final float TEXT_119 = 6.0F;
   private static final double TEXT_120 = 66.0;
   private static final double TEXT_121 = 18.0;
   private static final float TEXT_122 = 78.0F;
   private static final double TEXT_123 = 66.0;
   private static final double TEXT_124 = 18.0;
   private static final float TEXT_125 = 16.0F;
   private static final double TEXT_126 = 16.0;
   private static final double TEXT_127 = 16.0;
   private static final float TEXT_128 = 6.0F;
   private static final float TEXT_129 = 138.0F;
   private static final float TEXT_130 = 6.0F;
   private static final float TEXT_131 = 80.0F;
   private static final float TEXT_132 = 6.0F;
   private static final float TEXT_133 = 138.0F;
   private static final float TEXT_134 = 6.0F;
   private static final float TEXT_135 = 138.0F;
   private static final int TEXT_136 = 16777215;
   private static final float TEXT_137 = 255.0F;
   private static final float TEXT_138 = 255.0F;
   private static final float TEXT_139 = 112.0F;
   private static final float TEXT_140 = 150.0F;
   private static final float TEXT_141 = 24.0F;
   private static final float TEXT_142 = 25.0F;
   private static final float TEXT_143 = 114.0F;
   private static final float TEXT_144 = 103.0F;
   private static final double TEXT_145 = 18.0;
   private static final float TEXT_146 = 0.65F;
   private static final float TEXT_147 = 0.8F;
   private static final float TEXT_148 = 18.0F;
   private static final float TEXT_149 = 4.0F;
   private static final float TEXT_150 = 4.0F;
   private static final String TEXT_151 = "#%02X%02X%02X%02X";
   private static final String TEXT_152 = "#%02X%02X%02X";
   private static final float TEXT_153 = 0.88F;
   private static final String TEXT_154 = "_";
   private static final String TEXT_155 = " ";
   private static final String TEXT_156 = "0X";
   private static final String TEXT_157 = "[0-9A-F]{8}";
   private static final int TEXT_158 = -16777216;
   private static final int TEXT_159 = 16777215;
   private static final String TEXT_160 = "#";
   private static final String TEXT_161 = "[0-9A-F]{6}|[0-9A-F]{8}";
   private static final double TEXT_162 = 150.0;
   private static final float TEXT_163 = 25.0F;

   @Override
   public void render(float var1, float var2, float var3) {
      this.animation11.setTargetValue(this.enabled ? 1.0F : 0.0F);
      float var4 = this.animation11.getValue();
      if (!(var4 <= TEXT_37)) {
         RenderContext.setValue(TEXT_38 * var4);
         if (this.enabled2) {
            this.updatePickerPosition(var1, var2);
         }

         if (this.enabled3) {
            this.updateHue(var1);
         }

         if (this.enabled4) {
            this.setAlpha(var1);
         }

         this.animation8.setTargetValue(this.enabled2 ? 1.0F : 0.0F);
         this.animation9.setTargetValue(this.enabled3 ? 1.0F : 0.0F);
         this.animation10.setTargetValue(this.enabled4 ? 1.0F : 0.0F);
         float var5 = this.getHuePosition();
         float var6 = this.getHueX() - TEXT_39 * (1.0F - var4);
         float var7 = var6 + this.getPanelAlpha();
         float var8 = this.getPanelAlpha() + TEXT_40;
         int var9 = TEXT_41 | Color.HSBtoRGB(this.value5, 1.0F, 1.0F) & TEXT_42;
         int var10 = this.t3.getValue() | TEXT_43;
         RenderContext.drawRoundedRect5(var5, var6, TEXT_44, var8, TEXT_45, ColorHelper.withAlpha(var10, TEXT_46 * var4));
         RenderContext.drawRoundedRect(var5, var6, TEXT_47, var8, TEXT_48, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND));
         RenderContext.drawRoundedRect(
            var5,
            var6,
            TEXT_49,
            var8,
            1.0F,
            TEXT_50,
            ColorHelper.lerpColor(ThemeManager.getThemeColor2(ThemeColor.OUTLINE), var10, TEXT_51)
         );
         RenderContext.drawRect(var5 + TEXT_52, var6 + TEXT_53, TEXT_54, TEXT_55, TEXT_56, new Vector4i(TEXT_57, -1, TEXT_58, var9));
         float var11 = TEXT_59 + this.animation9.getValue() * 2.0F;
         RenderContext.drawTextureColored(
            var5 + TEXT_60,
            var6 + TEXT_61 - (var11 - TEXT_62) / 2.0F,
            TEXT_63,
            var11,
            new Vector4f(0.0F),
            ColorHelper.packArgb(255, 255, 255, TEXT_64),
            IdentifierFactory.getImageIdentifier(HUD_HUE)
         );
         if (this.t3.getEnabled()) {
            int var12 = this.t3.getValue() & TEXT_65;
            float var13 = TEXT_66 + this.animation10.getValue() * 2.0F;
            RenderContext.drawRect(
               var5 + TEXT_67, var6 + TEXT_68 - (var13 - TEXT_69) / 2.0F, TEXT_70, var13, 2.0F, new Vector4i(var10, var10, var12, var12)
            );
         }

         float var22 = var5 + TEXT_71 + this.value22 * TEXT_72;
         float var23 = var6 + TEXT_73 + (1.0F - this.value32) * TEXT_74;
         float var14 = TEXT_75 + this.animation8.getValue() * TEXT_76;
         float var15 = var14 / 2.0F;
         RenderContext.drawRoundedRect5(
            var22 - var15, var23 - var15, var14, var14, TEXT_77, ColorHelper.withAlpha(var10, TEXT_78 + TEXT_79 * this.animation8.getValue())
         );
         RenderContext.drawRoundedRect(var22 - var15 + 2.0F, var23 - var15 + 2.0F, var14 - TEXT_80, var14 - TEXT_81, var15 - 2.0F, var10);
         RenderContext.drawRoundedRect(var22 - var15, var23 - var15, var14, var14, TEXT_82, var15 - 1.0F, -1);
         float var16 = var5 + TEXT_83 + this.value5 * TEXT_84;
         float var17 = TEXT_85 + this.animation9.getValue() * 2.0F;
         float var18 = TEXT_86 + this.animation9.getValue() * 2.0F;
         if (this.animation9.getValue() > TEXT_87) {
            RenderContext.drawRoundedRect5(
               var16 - var17 / 2.0F,
               var6 + TEXT_88 - this.animation9.getValue(),
               var17,
               var18,
               TEXT_89,
               ColorHelper.withAlpha(var9, TEXT_90 * this.animation9.getValue())
            );
         }

         RenderContext.drawRoundedRect(var16 - var17 / 2.0F, var6 + TEXT_91 - this.animation9.getValue(), var17, var18, var17 / 2.0F, -1);
         if (this.t3.getEnabled()) {
            float var19 = var5 + TEXT_92 + (1.0F - this.value42) * TEXT_93;
            float var20 = TEXT_94 + this.animation10.getValue() * 2.0F;
            float var21 = TEXT_95 + this.animation10.getValue() * 2.0F;
            if (this.animation10.getValue() > TEXT_96) {
               RenderContext.drawRoundedRect5(
                  var19 - var20 / 2.0F,
                  var6 + TEXT_97 - this.animation10.getValue(),
                  var20,
                  var21,
                  TEXT_98,
                  ColorHelper.withAlpha(var10, TEXT_99 * this.animation10.getValue())
               );
            }

            RenderContext.drawRoundedRect(var19 - var20 / 2.0F, var6 + TEXT_100 - this.animation10.getValue(), var20, var21, var20 / 2.0F, -1);
         }

         this.renderPopup(var1, var2, var5 + TEXT_101, var7, TEXT_102, Translator.translate(KOPIROVAT), this.animation6.getValue());
         this.renderPopup(var1, var2, var5 + TEXT_103, var7, TEXT_104, Translator.translate(VSTAVIT), this.animation7.getValue());
         RenderContext.resetValue();
      }
   }

   private float getHueX() {
      return this.clampScroll(this.value2 + TEXT_141, this.getPanelAlpha() + TEXT_142);
   }

   public boolean isOverButton(float var1, float var2) {
      return WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_125, this.value2 + 1.0F, TEXT_126, TEXT_127);
   }

   private void updatePickerPosition(float var1, float var2) {
      this.value22 = Math.clamp((var1 - this.getHuePosition() - TEXT_128) / TEXT_129, 0.0F, 1.0F);
      this.value32 = 1.0F - Math.clamp((var2 - this.getHueX() - TEXT_130) / TEXT_131, 0.0F, 1.0F);
      this.applyColor();
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.animation2.setTargetValue(!this.isOverButton(var1, var2) && !this.enabled ? 0.0F : 1.0F);
      this.animation3.setTargetValue(1.0F);
      this.animation4.setTargetValue(0.0F);
      this.animation5.setTargetValue(0.0F);
      this.animation6.setTargetValue(0.0F);
      this.animation7.setTargetValue(0.0F);
      if (this.t3.getValue() != this.count) {
         this.count = this.t3.getValue();
         this.animation4.snapTo(1.0F);
      }

      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.t3.getName()),
         this.value,
         this.value2 + 2.0F,
         12,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      Color var4 = new Color(this.t3.getValue(), true);
      String var5 = String.format(TEXT_12, var4.getRed(), var4.getGreen(), var4.getBlue(), var4.getAlpha());
      int var6 = this.t3.getValue() | TEXT_13;
      int var7 = ColorHelper.lerpColor(ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var6, TEXT_14 * this.animation11.getValue());
      var7 = ColorHelper.lerpColor(var7, ColorHelper.packArgb(255, 255, 255, TEXT_15), this.animation4.getValue() * TEXT_16);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var5,
         this.value + this.value3 - TEXT_17 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var5, TEXT_18, 0.0F),
         this.value2 + 2.0F,
         12,
         var7
      );
      float var8 = (float)(Math.sin(System.currentTimeMillis() / TEXT_19) * TEXT_20 + TEXT_21);
      float var9 = this.animation2.getValue() * TEXT_22 + (this.animation3.getValue() - 1.0F) * TEXT_23;
      float var10 = TEXT_24 + var9 * 2.0F;
      float var11 = this.value + this.value3 - var10;
      float var12 = this.value2 + 1.0F - var9;
      float var13 = TEXT_25 + var9 * TEXT_26;
      float var14 = Math.max(this.animation2.getValue() * TEXT_27, this.animation11.getValue() * (TEXT_28 + TEXT_29 * var8));
      var14 = Math.max(var14, this.animation4.getValue() * TEXT_30);
      if (var14 > TEXT_31) {
         RenderContext.drawRoundedRect5(var11, var12, var10, var10, TEXT_32, ColorHelper.withAlpha(var6, var14));
      }

      RenderContext.drawRoundedRect(var11, var12, var10, var10, var13, this.t3.getValue());
      if (this.animation5.getValue() > TEXT_33) {
         RenderContext.drawRoundedRect(
            var11,
            var12,
            var10,
            var10,
            var13,
            ColorHelper.withAlpha(ColorHelper.packArgb(255, 255, 255, TEXT_34), this.animation5.getValue() * TEXT_35)
         );
      }

      this.value4 = TEXT_36;
   }

   private void renderPopup(float var1, float var2, float var3, float var4, float var5, String var6, float var7) {
      boolean var8 = WorldToScreen.isPointInRect(var1, var2, var3, var4, var5, TEXT_145);
      float var9 = Math.max(var8 ? TEXT_146 : 0.0F, var7);
      int var10 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_STATE), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_STATE), var9
      );
      int var11 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT),
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
         Math.max(var8 ? TEXT_147 : 0.0F, var7)
      );
      RenderContext.drawRoundedRect(var3, var4, var5, TEXT_148, TEXT_149, var10);
      float var12 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, 9);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var6, var3 + (var5 - var12) / 2.0F, var4 + TEXT_150, 9, var11);
   }

   private boolean isCtrlDown() {
      long var1 = Minecraft.getInstance().getWindow().handle();
      return GLFW.glfwGetKey(var1, 341) == 1 || GLFW.glfwGetKey(var1, 345) == 1;
   }

   @Override
   public boolean mouseClicked3(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      if (!this.isHovered(var1, var2)) {
         this.setEnabled();
         return true;
      }

      if (var3 != 0) {
         return true;
      }

      float var4 = this.getHuePosition();
      float var5 = this.getHueX();
      this.enabled2 = false;
      this.enabled3 = false;
      this.enabled4 = false;
      if (WorldToScreen.isPointInRect(var1, var2, var4 + TEXT_107, var5 + TEXT_108, TEXT_109, TEXT_110)) {
         this.enabled2 = true;
         this.updatePickerPosition(var1, var2);
      } else if (WorldToScreen.isPointInRect(var1, var2, var4 + TEXT_111, var5 + TEXT_112, TEXT_113, TEXT_114)) {
         this.enabled3 = true;
         this.updateHue(var1);
      } else if (this.t3.getEnabled() && WorldToScreen.isPointInRect(var1, var2, var4 + TEXT_115, var5 + TEXT_116, TEXT_117, TEXT_118)) {
         this.enabled4 = true;
         this.setAlpha(var1);
      } else if (WorldToScreen.isPointInRect(var1, var2, var4 + TEXT_119, var5 + this.getPanelAlpha(), TEXT_120, TEXT_121)) {
         this.updateText();
      } else if (WorldToScreen.isPointInRect(var1, var2, var4 + TEXT_122, var5 + this.getPanelAlpha(), TEXT_123, TEXT_124)) {
         this.pasteColor();
      }

      return true;
   }

   @Override
   public void onMouseReleased(float var1, float var2, int var3) {
      if (this.enabled2 || this.enabled3 || this.enabled4) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SLIDER_RELEASE);
      }

      if (var3 == 0) {
         this.enabled2 = false;
         this.enabled3 = false;
         this.enabled4 = false;
      }
   }

   @Override
   public void handleKeyInput(int var1) {
      if (this.enabled && this.isCtrlDown()) {
         if (var1 == 67) {
            this.updateText();
         } else if (var1 == 86) {
            this.pasteColor();
         }
      }
   }

   private void updateText() {
      Color var1 = new Color(this.t3.getValue(), true);
      String var2 = this.t3.getEnabled()
         ? String.format(TEXT_151, var1.getRed(), var1.getGreen(), var1.getBlue(), var1.getAlpha())
         : String.format(TEXT_152, var1.getRed(), var1.getGreen(), var1.getBlue());
      GLFW.glfwSetClipboardString(Minecraft.getInstance().getWindow().handle(), var2);
      this.animation6.snapTo(1.0F);
   }

   private void initFromColor() {
      Color var1 = new Color(this.t3.getValue(), true);
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.value5 = var2[0];
      this.value22 = var2[1];
      this.value32 = var2[2];
      this.value42 = this.t3.getEnabled() ? var1.getAlpha() / TEXT_138 : 1.0F;
   }

   private Integer parseColor(String var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.trim().replace(TEXT_154, "").replace(TEXT_155, "").toUpperCase(Locale.ROOT);
      if (var2.startsWith(TEXT_156)) {
         String var9 = var2.substring(2);
         if (!var9.matches(TEXT_157)) {
            return null;
         }

         int var11 = (int)Long.parseLong(var9, 16);
         return this.t3.getEnabled() ? var11 : TEXT_158 | var11 & TEXT_159;
      } else {
         if (var2.startsWith(TEXT_160)) {
            var2 = var2.substring(1);
         }

         if (!var2.matches(TEXT_161)) {
            return null;
         } else if (var2.length() == 6) {
            int var8 = Integer.parseInt(var2, 16);
            int var10 = this.t3.getEnabled() ? this.t3.getValue() >>> 24 & 0xFF : 255;
            return var10 << 24 | var8;
         } else {
            int var3 = Integer.parseInt(var2.substring(0, 2), 16);
            int var4 = Integer.parseInt(var2.substring(2, 4), 16);
            int var5 = Integer.parseInt(var2.substring(4, 6), 16);
            int var6 = Integer.parseInt(var2.substring(6, 8), 16);
            int var7 = this.t3.getEnabled() ? var6 : 255;
            return var7 << 24 | var3 << 16 | var4 << 8 | var5;
         }
      }
   }

   private void applyColor() {
      int var1 = Color.HSBtoRGB(this.value5, this.value22, this.value32) & TEXT_136;
      int var2 = this.t3.getEnabled() ? Math.round(this.value42 * TEXT_137) : 255;
      int var3 = this.t3.getValue();
      this.t3.setValue(var2 << 24 | var1);
      if (var3 != this.t3.getValue()) {
         ClientSounds.playEntry(ClientSounds.ClientSoundEntry.COLOR, this.enabled3 ? this.value5 : (this.enabled4 ? 1.0F - this.value42 : this.value22));
      }
   }

   @Override
   public void setEnabled() {
      this.enabled = false;
      this.enabled2 = false;
      this.enabled3 = false;
      this.enabled4 = false;
   }

   private void updateHue(float var1) {
      this.value5 = Math.clamp((var1 - this.getHuePosition() - TEXT_132) / TEXT_133, 0.0F, 1.0F);
      this.applyColor();
   }

   @Override
   public void onValueChanged2() {
   }

   private boolean isHovered(float var1, float var2) {
      return WorldToScreen.isPointInRect(var1, var2, this.getHuePosition(), this.getHueX(), TEXT_162, this.getPanelAlpha() + TEXT_163);
   }

   private void pasteColor() {
      String var1 = GLFW.glfwGetClipboardString(Minecraft.getInstance().getWindow().handle());
      Integer var2 = this.parseColor(var1);
      if (var2 != null) {
         this.t3.setValue(var2);
         this.initFromColor();
         this.count = var2;
         this.animation4.snapTo(1.0F);
         this.animation7.snapTo(1.0F);
         this.animation3.snapTo(TEXT_153);
      }
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (this.isOverButton(var1, var2)) {
         if (var3 == 0) {
            this.enabled = !this.enabled;
            ClientSounds.playSound(this.enabled ? ClientSounds.ClientSoundEntry.PICKER_OPEN : ClientSounds.ClientSoundEntry.PICKER_CLOSE);
            this.enabled2 = false;
            this.enabled3 = false;
            this.enabled4 = false;
            this.animation3.snapTo(TEXT_105);
            if (this.enabled) {
               this.initFromColor();
            }
         } else if (var3 == 1) {
            this.t3.setValue(this.t3.getCount());
            this.initFromColor();
            this.animation5.snapTo(1.0F);
            this.animation3.snapTo(TEXT_106);
         }
      } else {
         if (this.enabled && !this.isHovered(var1, var2)) {
            this.enabled = false;
            this.enabled2 = false;
            this.enabled3 = false;
            this.enabled4 = false;
         }
      }
   }

   private float getHuePosition() {
      return this.clampToViewport(this.value + this.value3 - TEXT_139, TEXT_140);
   }

   private float getPanelAlpha() {
      return this.t3.getEnabled() ? TEXT_143 : TEXT_144;
   }

   private void setAlpha(float var1) {
      this.value42 = 1.0F - Math.clamp((var1 - this.getHuePosition() - TEXT_134) / TEXT_135, 0.0F, 1.0F);
      this.applyColor();
   }

   public ColorPickerPopup(ColorSetting var1) {
      super(var1, TEXT_164);
      this.animation11 = new CategoryAnimation(0.0F, TEXT_210, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_310, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(1.0F, TEXT_410, EasingCurves.doubleTransform21);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_510, EasingCurves.doubleTransform6);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_6, EasingCurves.doubleTransform6);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_7, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_8, EasingCurves.doubleTransform6);
      this.animation8 = new CategoryAnimation(0.0F, TEXT_9, EasingCurves.doubleTransform6);
      this.animation9 = new CategoryAnimation(0.0F, TEXT_10, EasingCurves.doubleTransform6);
      this.animation10 = new CategoryAnimation(0.0F, TEXT_11, EasingCurves.doubleTransform6);
      this.initFromColor();
      this.count = var1.getValue();
   }
}
