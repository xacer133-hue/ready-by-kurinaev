package dev.dimasik.client.system;

import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class SubscriptionPanel implements MinecraftAccess {
   private static final float TEXT_1 = 242.0F;
   private static final float TEXT_2 = 288.0F;
   private static final float TEXT_3 = 12.0F;
   private static final float TEXT_4 = 225.0F;
   private static final float TEXT_5 = 47.0F;
   private static final float TEXT_6 = 8.0F;
   private static final String UE120 = "\ue120";
   private static final String UE125 = "\ue125";
   private static final String UE126 = "\ue126";
   private static final String UE127 = "\ue127";
   private static final String UE128 = "\ue128";
   private static final String UE129 = "\ue129";
   private final ClickGuiScreen clickGuiScreen;
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private boolean enabled;
   private boolean enabled2;
   private float value;
   private boolean enabled3;
   private static final float TEXT_7 = 7.5F;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 254.0F;
   private static final float TEXT_10 = 242.0F;
   private static final float TEXT_11 = 12.0F;
   private static final float TEXT_12 = 8.0F;
   private static final float TEXT_13 = 288.0F;
   private static final float TEXT_14 = 14.0F;
   private static final float TEXT_15 = 10.0F;
   private static final float TEXT_16 = 10.0F;
   private static final float TEXT_17 = 53.0F;
   private static final float TEXT_18 = 18.0F;
   private static final float TEXT_19 = 4.0F;
   private static final float TEXT_20 = 6.0F;
   private static final float TEXT_21 = 32.0F;
   private static final float TEXT_22 = 0.01F;
   private static final float TEXT_23 = 70.0F;
   private static final float TEXT_24 = 40.0F;
   private static final float TEXT_25 = 42.0F;
   private static final float TEXT_26 = 45.0F;
   private static final float TEXT_27 = 66.0F;
   private static final float TEXT_28 = 44.0F;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 12.0F;
   private static final float TEXT_31 = 66.0F;
   private static final float TEXT_32 = 44.0F;
   private static final float TEXT_33 = 25.0F;
   private static final float TEXT_34 = 10.0F;
   private static final String UE1272 = "\ue127";
   private static final float TEXT_35 = 15.0F;
   private static final float TEXT_36 = 16.0F;
   private static final float TEXT_37 = 12.0F;
   private static final float TEXT_38 = 10.0F;
   private static final float TEXT_39 = 53.0F;
   private static final float TEXT_40 = 18.0F;
   private static final double TEXT_41 = 45.0;
   private static final float TEXT_42 = 0.001F;
   private static final float TEXT_43 = 12.0F;
   private static final float TEXT_44 = 24.0F;
   private static final float TEXT_45 = 12.0F;
   private static final float TEXT_46 = 48.0F;
   private static final float TEXT_47 = 242.0F;
   private static final float TEXT_48 = 288.0F;
   private static final float TEXT_49 = 14.0F;
   private static final float TEXT_50 = 14.0F;
   private static final float TEXT_51 = 32.0F;
   private static final float TEXT_52 = 154.0F;
   private static final float TEXT_53 = 56.0F;
   private static final float TEXT_54 = 14.0F;
   private static final float TEXT_55 = 13.0F;
   private static final float TEXT_56 = 154.0F;
   private static final float TEXT_57 = 56.0F;
   private static final float TEXT_58 = 32.0F;
   private static final float TEXT_59 = 10.0F;
   private static final String TEXT_60 = "9";
   private static final float TEXT_61 = 242.0F;
   private static final float TEXT_62 = 25.0F;
   private static final float TEXT_63 = 16.0F;
   private static final float TEXT_64 = 10.0F;
   private static final String UE1282 = "\ue128";
   private static final String UID = "UID";
   private static final float TEXT_65 = 60.0F;
   private static final String TEXT_66 = "—";
   private static final float TEXT_67 = 61.0F;
   private static final String UE1292 = "\ue129";
   private static final String PODPISKA = "Подписка";
   private static final String SUBSCRIPTION = "Subscription";
   private static final float TEXT_68 = 80.0F;
   private static final String NO_DANNYKH = "Нет данных";
   private static final String CRACKED = "ready by";
   private static final String TEXT_69 = "до ";
   private static final String UNTIL = "until ";
   private static final float TEXT_70 = 81.0F;
   private static final float TEXT_71 = 100.0F;
   private static final String UE1202 = "\ue120";
   private static final String YAZYK = "Язык";
   private static final String LANGUAGE = "Language";
   private static final float TEXT_72 = 110.0F;
   private static final String ENGLISH = "English";
   private static final String RUSSKIY = "Русский";
   private static final float TEXT_73 = 111.0F;
   private static final String UE1252 = "\ue125";
   private static final String MASSHTAB_GUI = "Масштаб GUI";
   private static final String GUI_SCALE = "GUI scale";
   private static final float TEXT_74 = 142.0F;
   private static final float TEXT_75 = 100.0F;
   private static final float TEXT_76 = 143.0F;
   private static final float TEXT_77 = 204.0F;
   private static final float TEXT_78 = 0.7F;
   private static final float TEXT_79 = 0.5F;
   private static final float TEXT_80 = 19.0F;
   private static final float TEXT_81 = 172.0F;
   private static final float TEXT_82 = 3.0F;
   private static final float TEXT_83 = 1.5F;
   private static final float TEXT_84 = 19.0F;
   private static final float TEXT_85 = 172.0F;
   private static final float TEXT_86 = 3.0F;
   private static final float TEXT_87 = 3.0F;
   private static final float TEXT_88 = 1.5F;
   private static final float TEXT_89 = 15.0F;
   private static final float TEXT_90 = 169.5F;
   private static final float TEXT_91 = 8.0F;
   private static final float TEXT_92 = 8.0F;
   private static final float TEXT_93 = 4.0F;
   private static final float TEXT_94 = 190.0F;
   private static final String UE1262 = "\ue126";
   private static final String VID_GUI = "Вид GUI";
   private static final String GUI_LAYOUT = "GUI layout";
   private static final float TEXT_95 = 202.0F;
   private static final float TEXT_96 = 15.0F;
   private static final float TEXT_97 = 55.0F;
   private static final float TEXT_98 = 225.0F;
   private static final double TEXT_99 = 47.0;
   private static final double TEXT_100 = 32.0;
   private static final float TEXT_101 = 47.0F;
   private static final float TEXT_102 = 32.0F;
   private static final float TEXT_103 = 7.0F;
   private static final float TEXT_104 = 0.85F;
   private static final float TEXT_105 = 0.45F;
   private static final float TEXT_106 = 0.18F;
   private static final float TEXT_107 = 47.0F;
   private static final float TEXT_108 = 32.0F;
   private static final float TEXT_109 = 7.0F;
   private static final float TEXT_110 = 0.5F;
   private static final float TEXT_111 = 15.0F;
   private static final float TEXT_112 = 7.0F;
   private static final float TEXT_113 = 17.0F;
   private static final float TEXT_114 = 242.0F;
   private static final float TEXT_115 = 0.5F;
   private static final float TEXT_116 = 268.0F;
   private static final float TEXT_117 = 10.0F;
   private static final float TEXT_118 = 14.0F;
   private static final float TEXT_119 = 142.0F;
   private static final double TEXT_120 = 103.0;
   private static final double TEXT_121 = 32.0;
   private static final float TEXT_122 = 103.0F;
   private static final float TEXT_123 = 32.0F;
   private static final float TEXT_124 = 7.0F;
   private static final float TEXT_125 = 0.55F;
   private static final float TEXT_126 = 0.18F;
   private static final float TEXT_127 = 103.0F;
   private static final float TEXT_128 = 32.0F;
   private static final float TEXT_129 = 7.0F;
   private static final float TEXT_130 = 0.5F;
   private static final String RUSSKIY2 = "Русский";
   private static final String ENGLISH2 = "English";
   private static final float TEXT_131 = 12.0F;
   private static final float TEXT_132 = 9.0F;
   private static final float TEXT_133 = 12.0F;
   private static final double TEXT_134 = 103.0;
   private static final double TEXT_135 = 32.0;
   private static final double TEXT_136 = 242.0;
   private static final double TEXT_137 = 288.0;
   private static final float TEXT_138 = 242.0F;
   private static final float TEXT_139 = 34.0F;
   private static final float TEXT_140 = 6.0F;
   private static final double TEXT_141 = 28.0;
   private static final double TEXT_142 = 28.0;
   private static final float TEXT_143 = 110.0F;
   private static final float TEXT_144 = 12.0F;
   private static final float TEXT_145 = 164.0F;
   private static final double TEXT_146 = 218.0;
   private static final double TEXT_147 = 20.0;
   private static final float TEXT_148 = 15.0F;
   private static final float TEXT_149 = 55.0F;
   private static final float TEXT_150 = 225.0F;
   private static final double TEXT_151 = 47.0;
   private static final double TEXT_152 = 32.0;
   private static final float TEXT_153 = 0.7F;
   private static final float TEXT_154 = 19.0F;
   private static final float TEXT_155 = 204.0F;
   private static final float TEXT_156 = 0.5F;
   private static final float TEXT_157 = 0.7F;
   private static final float TEXT_158 = 1.2F;
   private static final float TEXT_159 = 9.0F;
   private static final float TEXT_160 = 4.0F;
   private static final double TEXT_161 = 224.0;
   private static final double TEXT_162 = 26.0;
   private static final float TEXT_163 = 9.0F;
   private static final float TEXT_164 = 4.0F;
   private static final double TEXT_165 = 224.0;
   private static final double TEXT_166 = 26.0;
   private static final float TEXT_167 = 9.0F;
   private static final float TEXT_168 = 4.0F;
   private static final float TEXT_169 = 224.0F;
   private static final float TEXT_170 = 26.0F;
   private static final float TEXT_171 = 6.0F;
   private static final float TEXT_172 = 0.45F;
   private static final float TEXT_173 = 16.0F;
   private static final float TEXT_174 = 12.0F;
   private static final float TEXT_175 = 36.0F;
   private static final float TEXT_176 = 11.0F;
   private static final float TEXT_177 = 242.0F;
   private static final float TEXT_178 = 34.0F;
   private static final float TEXT_179 = 11.0F;
   private static final String TEXT_180 = ">";
   private static final float TEXT_181 = 242.0F;
   private static final float TEXT_182 = 25.0F;
   private static final float TEXT_183 = 9.0F;
   private static final float TEXT_184 = 242.0F;
   private static final float TEXT_185 = 17.0F;
   private static final float TEXT_186 = 10.0F;
   private static final float TEXT_187 = 16.0F;
   private static final float TEXT_188 = 210.0F;
   private static final float TEXT_189 = 18.0F;
   private static final float TEXT_190 = 22.0F;
   private static final float TEXT_191 = 12.0F;
   private static final float TEXT_192 = 12.0F;
   private static final float TEXT_193 = 12.0F;
   private static final String POLZOVATEL = "Пользователь";
   private static final String USER = "User";
   private static final float TEXT_194 = 9.0F;
   private static final String W = "W";
   private static final float TEXT_195 = 0.25F;
   private static final float TEXT_196 = 0.22F;
   private static final float TEXT_197 = 0.5F;
   private static final float TEXT_198 = 9.0F;
   private static final float TEXT_199 = 0.125F;
   private static final float TEXT_200 = 9.0F;
   private static final float TEXT_201 = 0.625F;
   private static final float TEXT_202 = 0.125F;
   private static final float TEXT_203 = 0.125F;
   private static final float TEXT_204 = 0.125F;
   private static final float TEXT_205 = 0.5F;
   private static final float TEXT_206 = 0.5F;

   private void renderTooltip(float var1, float var2, String var3, String var4, float var5) {
      if (WorldToScreen.isPointInRect(var1, var2, this.getContentX() + TEXT_163, var5 - TEXT_164, TEXT_165, TEXT_166)) {
         RenderContext.drawRoundedRect(
            this.getContentX() + TEXT_167,
            var5 - TEXT_168,
            TEXT_169,
            TEXT_170,
            TEXT_171,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.SELECTED), TEXT_172)
         );
      }

      this.drawLabels(var3, var4, var5);
   }

   private void renderLayoutModes(float var1, float var2) {
      ClickGuiConfig.ClickGuiLayoutMode var3 = ClickGuiConfig.getClickGuiLayoutMode();

      for (ClickGuiConfig.ClickGuiLayoutMode var7 : ClickGuiConfig.ClickGuiLayoutMode.values()) {
         float var8 = this.getContentX() + TEXT_96 + var7.ordinal() * TEXT_97;
         float var9 = this.getBottomY() + TEXT_98;
         boolean var10 = var7 == ClickGuiConfig.getClickGuiLayoutMode();
         boolean var11 = WorldToScreen.isPointInRect(var1, var2, var8, var9, TEXT_99, TEXT_100);
         if (var11) {
            var3 = var7;
         }

         RenderContext.drawRoundedRect(
            var8,
            var9,
            TEXT_101,
            TEXT_102,
            TEXT_103,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.SELECTED), var10 ? TEXT_104 : (var11 ? TEXT_105 : TEXT_106))
         );
         RenderContext.drawRoundedRect(
            var8,
            var9,
            TEXT_107,
            TEXT_108,
            1.0F,
            TEXT_109,
            var10 ? ColorHelper.withAlpha(getAccentColor(), TEXT_110) : ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
         );
         drawText(var7.getText4(), var8 + TEXT_111, var9 + TEXT_112, TEXT_113, var10 ? getAccentColor() : (var11 ? getActiveTextColor() : getTextColor()));
      }

      String var12 = var3.getTitle();
      drawCenteredText(
         var12,
         this.getContentX() + (TEXT_114 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var12, 10)) * TEXT_115,
         this.getBottomY() + TEXT_116,
         TEXT_117,
         getTextColor()
      );
   }

   private static Object getAccount() {
      return null;
   }

   public void render9(float var1, float var2) {
      float var3 = this.getAnimation();
      if (!(var3 < TEXT_42)) {
         float var4 = RenderContext.getValue();
         RenderContext.pushClipRect(
            this.clickGuiScreen.getGuiX() - this.getAnimatedHeight() - TEXT_43, this.clickGuiScreen.getGuiY() - TEXT_44, this.getAnimatedHeight() + TEXT_45, this.clickGuiScreen.getGuiHeight() + TEXT_46
         );

         try {
            RenderContext.setValue(var4 * var3);
            this.render12(var1, var2);
         } finally {
            RenderContext.setValue(var4);
            RenderContext.popState();
         }
      }
   }

   private static String getWatermarkText(Object var0) {
      return "ready by";
   }

   public SubscriptionPanel(ClickGuiScreen var1) {
      this.animation = new CategoryAnimation(0.0F, TEXT_7, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_8, EasingCurves.doubleTransform6);
      this.clickGuiScreen = var1;
   }

   public float getAnimatedHeight() {
      return TEXT_9 * this.getAnimation();
   }

   private void reloadConfig() {
      ConfigManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3();
      String var2 = var1.getText();
      var1.getModuleConfig().save();
      var1.setText(var2);
   }

   private float getBottomY() {
      return this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() - TEXT_13 - TEXT_14 + TEXT_15 * (1.0F - this.getAnimation());
   }

   public void setScroll(float var1) {
      this.updateSlider(var1);
   }

   private static int getAccentColor() {
      return ThemeManager.getThemeColor2(ThemeColor.MAIN);
   }

   public boolean handleKey(int var1) {
      if (!this.enabled) {
         return false;
      }

      if (var1 == 256) {
         if (this.enabled3) {
            this.enabled3 = false;
         } else {
            this.reset();
         }
      }

      return true;
   }

   private float getRowsBottom() {
      return this.getBottomY() + TEXT_119;
   }

   public boolean isHovered(float var1, float var2) {
      return WorldToScreen.isPointInRect(
         var1,
         var2,
         this.clickGuiScreen.getGuiX() + TEXT_38,
         this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() - TEXT_39,
         this.clickGuiScreen.getSidebarWidth() - TEXT_40,
         TEXT_41
      );
   }

   private void drawLabels(String var1, String var2, float var3) {
      drawText(var1, this.getContentX() + TEXT_173, var3 + 1.0F, TEXT_174, getTextColor());
      drawCenteredText(var2, this.getContentX() + TEXT_175, var3 + 1.0F, TEXT_176, getActiveTextColor());
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      if (this.enabled3) {
         for (int var4 = 0; var4 < 2; var4++) {
            if (WorldToScreen.isPointInRect(var1, var2, this.getRowY(var4), this.getRowsBottom(), TEXT_134, TEXT_135)) {
               if (var3 == 0) {
                  ClickGuiConfig.setLanguage(var4 == 1);
                  this.enabled3 = false;
                  this.reloadConfig();
               }

               return true;
            }
         }
      }

      if (!WorldToScreen.isPointInRect(var1, var2, this.getContentX(), this.getBottomY(), TEXT_136, TEXT_137)) {
         this.reset();
         return true;
      }

      if (var3 != 0) {
         return true;
      }

      if (WorldToScreen.isPointInRect(var1, var2, this.getContentX() + TEXT_138 - TEXT_139, this.getBottomY() + TEXT_140, TEXT_141, TEXT_142)) {
         this.reset();
      } else if (this.isOverRow(var1, var2, TEXT_143)) {
         this.enabled3 = !this.enabled3;
      } else if (!this.enabled3 && WorldToScreen.isPointInRect(var1, var2, this.getContentX() + TEXT_144, this.getBottomY() + TEXT_145, TEXT_146, TEXT_147)) {
         this.enabled2 = true;
         this.updateSlider(var1);
      } else {
         for (ClickGuiConfig.ClickGuiLayoutMode var7 : ClickGuiConfig.ClickGuiLayoutMode.values()) {
            float var8 = this.getContentX() + TEXT_148 + var7.ordinal() * TEXT_149;
            if (WorldToScreen.isPointInRect(var1, var2, var8, this.getBottomY() + TEXT_150, TEXT_151, TEXT_152)) {
               this.clickGuiScreen.setLayout(var7);
               this.reloadConfig();
               return true;
            }
         }
      }

      return true;
   }

   public void update() {
      this.animation.setTargetValue(this.enabled ? 1.0F : 0.0F);
   }

   private static String getCredits(Object var0) {
      return "kurinaev";
   }

   private static int getActiveTextColor() {
      return ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
   }

   private void updateSlider(float var1) {
      if (this.enabled2) {
         this.value = Math.clamp(TEXT_153 + (var1 - this.getContentX() - TEXT_154) / TEXT_155 * TEXT_156, TEXT_157, TEXT_158);
      }
   }

   public void close2() {
      if (this.enabled2) {
         ClickGuiConfig.setScale(this.value);
         this.enabled2 = false;
         this.reloadConfig();
      }
   }

   private boolean isOverRow(float var1, float var2, float var3) {
      return WorldToScreen.isPointInRect(var1, var2, this.getContentX() + TEXT_159, this.getBottomY() + var3 - TEXT_160, TEXT_161, TEXT_162);
   }

   private static void drawCenteredText(String var0, float var1, float var2, float var3, int var4) {
      RenderContext.drawText(Fonts.getMediumFontPacket(), var0, var1, var2, Math.round(var3), var4);
   }

   public void close() {
      this.reset();
      this.animation.snapTo(0.0F);
   }

   private void render(float var1, float var2) {
      for (int var3 = 0; var3 < 2; var3++) {
         float var4 = this.getRowY(var3);
         float var5 = this.getRowsBottom();
         boolean var6 = var3 == (ClickGuiConfig.getEnabled3() ? 1 : 0);
         boolean var7 = WorldToScreen.isPointInRect(var1, var2, var4, var5, TEXT_120, TEXT_121);
         RenderContext.drawRoundedRect(
            var4,
            var5,
            TEXT_122,
            TEXT_123,
            TEXT_124,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.SELECTED), var6 ? TEXT_125 : TEXT_126)
         );
         RenderContext.drawRoundedRect(
            var4,
            var5,
            TEXT_127,
            TEXT_128,
            1.0F,
            TEXT_129,
            var6 ? ColorHelper.withAlpha(getAccentColor(), TEXT_130) : ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
         );
         drawCenteredText(var3 == 0 ? RUSSKIY2 : ENGLISH2, var4 + TEXT_131, var5 + TEXT_132, TEXT_133, var6 ? getAccentColor() : (var7 ? getActiveTextColor() : getTextColor()));
      }
   }

   private static int getTextColor() {
      return ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT);
   }

   public void renderButton(float var1, float var2) {
      float var3 = this.clickGuiScreen.getGuiX() + TEXT_16;
      float var4 = this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() - TEXT_17;
      float var5 = this.clickGuiScreen.getSidebarWidth() - TEXT_18;
      this.animation2.setTargetValue(!this.isHovered(var1, var2) && !this.enabled ? 0.0F : 1.0F);
      renderAvatar(var3 + TEXT_19, var4 + TEXT_20, TEXT_21);
      float var6 = this.clickGuiScreen.getSidebarLabelAlpha();
      if (var6 > TEXT_22 && var5 > TEXT_23) {
         float var7 = RenderContext.getValue();
         RenderContext.pushClipRect(var3 + TEXT_24, var4, Math.max(0.0F, var5 - TEXT_25), TEXT_26);
         RenderContext.setValue(var7 * var6);
         Object var8 = getAccount();
         drawCenteredText(truncateText(getWatermarkText(var8), var5 - TEXT_27, 12), var3 + TEXT_28, var4 + TEXT_29, TEXT_30, getActiveTextColor());
         drawCenteredText(truncateText(getCredits(var8), var5 - TEXT_31, 10), var3 + TEXT_32, var4 + TEXT_33, TEXT_34, getTextColor());
         drawText(UE1272, var3 + var5 - TEXT_35, var4 + TEXT_36, TEXT_37, ColorHelper.lerpColor(getTextColor(), getAccentColor(), this.animation2.getValue()));
         RenderContext.setValue(var7);
         RenderContext.popState();
      }
   }

   private void renderDivider(float var1) {
      RenderContext.drawRoundedRect(this.getContentX() + TEXT_187, var1, TEXT_188, 1.0F, 0.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
   }

   private float getRowY(int var1) {
      return this.getContentX() + TEXT_118 + var1 * 111;
   }

   private float getAnimation() {
      return Math.clamp(this.animation.getValue(), 0.0F, 1.0F);
   }

   public void reset() {
      this.close2();
      this.enabled = false;
      this.enabled3 = false;
   }

   private void render12(float var1, float var2) {
      float var3 = this.getContentX();
      float var4 = this.getBottomY();
      renderPanel(var3, var4, TEXT_47, TEXT_48);
      Object var5 = getAccount();
      renderAvatar(var3 + TEXT_49, var4 + TEXT_50, TEXT_51);
      drawCenteredText(truncateText(getWatermarkText(var5), TEXT_52, 13), var3 + TEXT_53, var4 + TEXT_54, TEXT_55, getActiveTextColor());
      drawCenteredText(truncateText(getCredits(var5), TEXT_56, 10), var3 + TEXT_57, var4 + TEXT_58, TEXT_59, getAccentColor());
      drawText(TEXT_60, var3 + TEXT_61 - TEXT_62, var4 + TEXT_63, TEXT_64, getTextColor());
      this.drawLabels(UE1282, UID, var4 + TEXT_65);
      this.drawRightText(var5 == null ? TEXT_66 : String.valueOf(-1), var4 + TEXT_67, getTextColor());
      this.drawLabels(UE1292, Translator.translateOrFallback(PODPISKA, SUBSCRIPTION), var4 + TEXT_68);
      String var10000;
      if (var5 != null && null != null) {
         var10000 = Translator.translateOrFallback(TEXT_69, UNTIL);
         Object var10001 = null;
         var10000 = var10000 + "ready by";
      } else {
         var10000 = Translator.translateOrFallback(NO_DANNYKH, CRACKED);
      }

      String var6 = var10000;
      this.drawRightText(var6, var4 + TEXT_70, getTextColor());
      this.renderDivider(var4 + TEXT_71);
      this.renderTooltip(var1, var2, UE1202, Translator.translateOrFallback(YAZYK, LANGUAGE), var4 + TEXT_72);
      this.renderHeader(ClickGuiConfig.getEnabled3() ? ENGLISH : RUSSKIY, var4 + TEXT_73);
      if (this.enabled3) {
         this.render(var1, var2);
      } else {
         this.drawLabels(UE1252, Translator.translateOrFallback(MASSHTAB_GUI, GUI_SCALE), var4 + TEXT_74);
         float var7 = this.enabled2 ? this.value : ClickGuiConfig.getValue();
         this.drawRightText(Math.round(var7 * TEXT_75) + "", var4 + TEXT_76, getActiveTextColor());
         float var8 = TEXT_77;
         float var9 = (var7 - TEXT_78) / TEXT_79 * var8;
         RenderContext.drawRoundedRect(
            var3 + TEXT_80, var4 + TEXT_81, var8, TEXT_82, TEXT_83, ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_STATE)
         );
         RenderContext.drawRoundedRect(var3 + TEXT_84, var4 + TEXT_85, Math.max(TEXT_86, var9), TEXT_87, TEXT_88, getAccentColor());
         RenderContext.drawRoundedRect(var3 + TEXT_89 + var9, var4 + TEXT_90, TEXT_91, TEXT_92, TEXT_93, getActiveTextColor());
      }

      this.renderDivider(var4 + TEXT_94);
      this.drawLabels(UE1262, Translator.translateOrFallback(VID_GUI, GUI_LAYOUT), var4 + TEXT_95);
      this.renderLayoutModes(var1, var2);
   }

   private static String truncateText(String var0, float var1, int var2) {
      if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var0, var2) <= var1) {
         return var0;
      }

      while (!var0.isEmpty() && RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var0 + "", var2) > var1) {
         var0 = var0.substring(0, var0.offsetByCodePoints(var0.length(), -1));
      }

      return var0 + "";
   }

   private static void renderPanel(float var0, float var1, float var2, float var3) {
      RenderContext.drawRoundedRect5(var0, var1, var2, var3, TEXT_189, ThemeManager.getThemeColor2(ThemeColor.SHADOW));
      if (ClickGuiConfig.getCount() > 0) {
         RenderContext.drawRoundedRectColored(var0, var1, var2, var3, TEXT_190, TEXT_191, -1);
      }

      RenderContext.drawRoundedRect(var0, var1, var2, var3, TEXT_192, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND));
      RenderContext.drawRoundedRect(var0, var1, var2, var3, 1.0F, TEXT_193, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
   }

   private static void renderAvatar(float var0, float var1, float var2) {
      Identifier var3 = mc.player == null ? null : SkinTextureProvider.getSkinTexture(mc.player);
      if (var3 == null) {
         RenderContext.drawRoundedRect(var0, var1, var2, var2, TEXT_194, ThemeManager.getThemeColor2(ThemeColor.SELECTED));
         drawText(W, var0 + var2 * TEXT_195, var1 + var2 * TEXT_196, var2 * TEXT_197, getTextColor());
      } else {
         RenderContext.drawTexture(var0, var1, var2, var2, new Vector4f(TEXT_198), new Vector4f(TEXT_199), new Vector4i(-1), var3, FilterMode.NEAREST);
         RenderContext.drawTexture(
            var0, var1, var2, var2, new Vector4f(TEXT_200), new Vector4f(TEXT_201, TEXT_202, TEXT_203, TEXT_204), new Vector4i(-1), var3, FilterMode.NEAREST
         );
      }
   }

   private float getContentX() {
      return this.clickGuiScreen.getGuiX() - TEXT_10 - TEXT_11 + TEXT_12 * (1.0F - this.getAnimation());
   }

   private void renderHeader(String var1, float var2) {
      drawCenteredText(var1, this.getContentX() + TEXT_177 - TEXT_178 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, 11), var2, TEXT_179, getTextColor());
      drawText(TEXT_180, this.getContentX() + TEXT_181 - TEXT_182, var2 + 2.0F, TEXT_183, getTextColor());
   }

   public void toggle() {
      if (this.enabled) {
         this.reset();
      } else {
         this.enabled = true;
         this.enabled3 = false;
      }
   }

   private void drawRightText(String var1, float var2, int var3) {
      drawCenteredText(var1, this.getContentX() + TEXT_184 - TEXT_185 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, 10), var2, TEXT_186, var3);
   }

   private static void drawText(String var0, float var1, float var2, float var3, int var4) {
      int var5 = Math.round(var3);
      float var6 = Fonts.getIconFontPacket().getBitmapFont().getGlyphWidth(var0.codePointAt(0), var5);
      RenderContext.drawText(
         Fonts.getIconFontPacket(),
         var0,
         var1 + (var3 - var6) * TEXT_205,
         RenderContext.getRightAlignedX(Fonts.getIconFontPacket(), var0, var2 + var3 * TEXT_206, var5),
         var5,
         var4
      );
   }
}
