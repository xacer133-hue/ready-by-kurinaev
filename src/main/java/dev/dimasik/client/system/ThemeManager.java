package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ThemeManager {
   public static final EnumMap<ThemeColor, ColorSetting> enumMap = new EnumMap<>(ThemeColor.class);
   private final List<ColorPickerPopup> colorPickerPopupList = new ArrayList<>();
   private final Map<String, int[]> map = new LinkedHashMap<>();
   private final ClickGuiScreen clickGuiScreen;
   private final CategoryAnimation animation;
   private final ThemePresetPanel themePresetPanel;
   private final ThemePresetList themePresetList;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   public boolean enabled;
   public boolean enabled2;
   private ColorThemeManager manager;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private boolean enabled3;
   private float value5;
   private long time;
   private long time2;
   private static final float TEXT_1 = 10.0F;
   private static final float TEXT_2 = 10.0F;
   private static final float TEXT_3 = 5.0F;
   private static final float TEXT_4 = 10.0F;
   private static final float TEXT_5 = 18.0F;
   private static final float TEXT_6 = 56.0F;
   private static final float TEXT_7 = 200.0F;
   private static final float TEXT_8 = 574.0F;
   private static final float TEXT_9 = 12.0F;
   private static final float TEXT_10 = 26.0F;
   private static final float TEXT_11 = 114.0F;
   private static final float TEXT_12 = 56.0F;
   private static final float TEXT_13 = 122.0F;
   private static final float TEXT_14 = 0.08F;
   private static final float TEXT_15 = 0.34F;
   private static final float TEXT_16 = 34.0F;
   private static final float TEXT_17 = 78.0F;
   private static final float TEXT_18 = 118.0F;
   private static final float TEXT_19 = 24.0F;
   private static final float TEXT_20 = 12.0F;
   private static final float TEXT_21 = 6.0F;
   private static final String KASTOMIZIRUY_SVOY_STYLE = "Кастомизируй свой стиль";
   private static final float TEXT_22 = 12.0F;
   private static final float TEXT_23 = 8.0F;
   private static final double TEXT_24 = 255.0;
   private static final float TEXT_25 = 14.0F;
   private static final String KASTOMIZIRUY_SVOY_STYLE2 = "Кастомизируй свой стиль";
   private static final float TEXT_26 = 14.0F;
   private static final float TEXT_27 = 8.0F;
   private static final float TEXT_28 = 12.0F;
   private static final float TEXT_29 = 10.0F;
   private static final double TEXT_30 = 255.0;
   private static final float TEXT_31 = 8.0F;
   private static final double TEXT_32 = 28.0;
   private static final double TEXT_33 = 13.0;
   private static final String GOTOVYE_TEMY = "Готовые темы";
   private static final String GOTOVYE_TEMY2 = "Готовые темы";
   private static final float TEXT_34 = 12.0F;
   private static final float TEXT_35 = 4.5F;
   private static final double TEXT_36 = 255.0;
   private static final double TEXT_37 = 255.0;
   private static final float TEXT_38 = 10.0F;
   private static final double TEXT_39 = 13.0;
   private static final float TEXT_40 = 4.0F;
   private static final float TEXT_41 = 24.0F;
   private static final float TEXT_42 = 36.0F;
   private static final float TEXT_43 = 48.0F;
   private static final double TEXT_44 = 13.0;
   private static final float TEXT_45 = 44.0F;
   private static final float TEXT_46 = 6.0F;
   private static final float TEXT_47 = 6.0F;
   private static final float TEXT_48 = 0.13F;
   private static final float TEXT_49 = 0.026F;
   private static final float TEXT_50 = 0.26F;
   private static final float TEXT_51 = 12.0F;
   private static final float TEXT_52 = 18.0F;
   private static final float TEXT_53 = 6.0F;
   private static final float TEXT_54 = 8.0F;
   private static final float TEXT_55 = 32.0F;
   private static final float TEXT_56 = 22.0F;
   private static final float TEXT_57 = 6.0F;
   private static final float TEXT_58 = 9.0F;
   private static final float TEXT_59 = 3.0F;
   private static final float TEXT_60 = 1.5F;
   private static final float TEXT_61 = 0.01F;
   private static final float TEXT_62 = 255.0F;
   private static final float TEXT_63 = 0.5F;
   private static final float TEXT_64 = 150.0F;
   private static final float TEXT_65 = 0.5F;
   private static final float TEXT_66 = 75.0F;
   private static final float TEXT_67 = 0.01F;
   private static final float TEXT_68 = 255.0F;
   private static final float TEXT_69 = 0.3F;
   private static final float TEXT_70 = 34.0F;
   private static final float TEXT_71 = 124.0F;
   private static final float TEXT_72 = 12.0F;
   private static final float TEXT_73 = 46.0F;
   private static final float TEXT_74 = 30.0F;
   private static final float TEXT_75 = 10.0F;
   private static final double TEXT_76 = 13.0;
   private static final String SOZDAT_PRESET = "Создать пресет";
   private static final float TEXT_77 = 12.0F;
   private static final float TEXT_78 = 40.0F;
   private static final double TEXT_79 = 255.0;
   private static final String TEXT_80 = "}";
   private static final float TEXT_81 = 12.0F;
   private static final String TEXT_82 = "}";
   private static final float TEXT_83 = 14.0F;
   private static final float TEXT_84 = 39.0F;
   private static final double TEXT_85 = 255.0;
   private static final float TEXT_86 = 0.07F;
   private static final float TEXT_87 = 0.045F;
   private static final float TEXT_88 = 0.3F;
   private static final float TEXT_89 = -20.0F;
   private static final float TEXT_90 = 20.0F;
   private static final float TEXT_91 = 18.0F;
   private static final float TEXT_92 = 52.0F;
   private static final float TEXT_93 = 52.0F;
   private static final float TEXT_94 = 10.0F;
   private static final double TEXT_95 = 13.0;
   private static final float TEXT_96 = 12.0F;
   private static final float TEXT_97 = 8.0F;
   private static final double TEXT_98 = 255.0;
   private static final double TEXT_99 = 255.0;
   private static final float TEXT_100 = 12.0F;
   private static final float TEXT_101 = 28.0F;
   private static final double TEXT_102 = 255.0;
   private static final String TEXT_103 = "{";
   private static final float TEXT_104 = 12.0F;
   private static final String TEXT_105 = "{";
   private static final float TEXT_106 = 12.0F;
   private static final float TEXT_107 = 8.0F;
   private static final double TEXT_108 = 255.0;
   private static final float TEXT_109 = 60.0F;
   private static final float TEXT_110 = 0.3F;
   private static final float TEXT_111 = 34.0F;
   private static final float TEXT_112 = 124.0F;
   private static final float TEXT_113 = 78.0F;
   private static final double TEXT_114 = 30.0;
   private static final float TEXT_115 = 0.08F;
   private static final float TEXT_116 = 0.34F;
   private static final float TEXT_117 = 34.0F;
   private static final float TEXT_118 = 118.0F;
   private static final float TEXT_119 = 24.0F;
   private static final float TEXT_120 = 12.0F;
   private static final float TEXT_121 = 78.0F;
   private static final float TEXT_122 = 6.0F;
   private static final float TEXT_123 = 12.0F;
   private static final float TEXT_124 = 0.07F;
   private static final float TEXT_125 = 0.045F;
   private static final float TEXT_126 = 0.3F;
   private static final float TEXT_127 = -20.0F;
   private static final float TEXT_128 = 20.0F;
   private static final float TEXT_129 = 18.0F;
   private static final float TEXT_130 = 52.0F;
   private static final double TEXT_131 = 52.0;
   private static final float TEXT_132 = 60.0F;
   private static final float TEXT_133 = 122.0F;
   private static final float TEXT_134 = 13.0F;
   private static final float TEXT_135 = 122.0F;
   private static final double TEXT_136 = 12.0;
   private static final float value6 = 1.0E9F;
   private static final String TEXT_137 = "...";
   private static final float TEXT_138 = 0.5F;
   private static final float TEXT_139 = 0.5F;
   private static final float TEXT_140 = 0.5F;
   private static final float TEXT_141 = 0.5F;
   private static final float TEXT_142 = 0.3F;
   private static final float TEXT_143 = 34.0F;
   private static final float TEXT_144 = 124.0F;
   private static final float TEXT_145 = 12.0F;
   private static final float TEXT_146 = 124.0F;
   private static final float TEXT_147 = 12.0F;
   private static final float TEXT_148 = 124.0F;
   private static final float TEXT_149 = 42.0F;
   private static final float TEXT_150 = 0.08F;
   private static final float TEXT_151 = 0.34F;
   private static final float TEXT_152 = 34.0F;
   private static final float TEXT_153 = 122.0F;
   private static final float TEXT_154 = 42.0F;
   private static final float TEXT_155 = 28.0F;
   private static final float TEXT_156 = 122.0F;
   private static final float TEXT_157 = 122.0F;
   private static final float TEXT_158 = 0.5F;
   private static final int TEXT_159 = 16777215;
   private static final int TEXT_160 = 16777215;
   private static final String INTERFACE = "Interface";
   private static final String OCEAN = "Ocean";

   @Generated
   public ThemePresetPanel getThemePresetPanel() {
      return this.themePresetPanel;
   }

   @Generated
   public CategoryAnimation getAnimation4() {
      return this.animation4;
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   public static boolean hasDifferentColors() {
      return isCustomThemeEnabled() ? false : (getThemeColor(ThemeColor.MAIN) & TEXT_159) != (getThemeColor(ThemeColor.MAIN_TWO) & TEXT_160);
   }

   public boolean handleClick4(float var1, float var2, int var3) {
      float var4 = this.clickGuiScreen.getGuiY();
      float var5 = this.getAnimationProgress(this.time, 0.0F, TEXT_110);
      float var6 = this.getPanelX() - TEXT_111 * (1.0F - var5);
      float var7 = var4 + TEXT_112;
      if (this.enabled2) {
         return this.themePresetList.onClick(var1, var2, var3);
      }

      if (WorldToScreen.isPointInRect(var1, var2, var6, var4 + TEXT_113, this.getContentWidth(), TEXT_114)) {
         this.enabled = true;
      }

      float var8 = this.getAnimationProgress(this.time2, TEXT_115, TEXT_116);
      float var9 = this.getHeaderHeight() + TEXT_117 * (1.0F - var8);
      float var10 = TEXT_118;
      float var11 = TEXT_119;
      float var12 = var9 + this.getScrollbarX() - TEXT_120 - var10;
      float var13 = var4 + TEXT_121 + TEXT_122;
      if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, var12, var13, var10, var11)) {
         this.themePresetList.resetAnimations();
         this.enabled2 = true;
         return true;
      }

      if (this.enabled && this.themePresetPanel.isHovering(var1, var2, var3)) {
         return true;
      }

      if (this.enabled) {
         return false;
      }

      float var14 = var4 + this.clickGuiScreen.getGuiHeight() - TEXT_123 - var7;
      float var15 = this.animation.getValue();
      float var16 = var15;
      int var17 = 0;

      for (FriendEntry var19 : this.manager) {
         float var20 = this.getAnimationProgress(this.time, TEXT_124 + Math.min(var17, 8) * TEXT_125, TEXT_126);
         float var21 = var6 + (var17 % 2 == 0 ? TEXT_127 : TEXT_128) * (1.0F - var20);
         float var22 = var7 + var16 + TEXT_129 * (1.0F - var20);
         boolean var23 = var22 + TEXT_130 >= var7 && var22 <= var7 + var14;
         if (var23 && WorldToScreen.isPointInRect(var1, var2, var21, var22, this.getContentWidth(), TEXT_131)) {
            if (var3 == 0) {
               ClientSounds.playEntry(ClientSounds.ClientSoundEntry.THEME, (float)var17 / Math.max(1, this.manager.size() - 1));
               this.applyTheme(var1, var2, () -> this.manager.addFriend2(var19));
               this.time2 = System.nanoTime();
            } else if (var3 == 1 && var19.getEnabled()) {
               this.manager.hasEntry(var19);
               float var24 = this.manager.isEmpty() ? 0.0F : this.manager.size() * 60 - 8;
               float var25 = Math.max(0.0F, var24 - var14);
               this.value2 = Math.clamp(this.value2, -var25, 0.0F);
            }

            return true;
         }

         var16 += TEXT_132;
         var17++;
      }

      boolean var26 = WorldToScreen.isPointInRect(var1, var2, var9, var4 + TEXT_133, this.getScrollbarX(), this.getContentTop());
      if (this.manager.isActiveTheme()) {
         for (int var27 = this.colorPickerPopupList.size() - 1; var27 >= 0; var27--) {
            ColorPickerPopup var29 = this.colorPickerPopupList.get(var27);
            if (this.isPopupInBounds(var29) && var29.mouseClicked3(var1, var2, var3)) {
               return true;
            }
         }
      }

      if (var3 == 0
         && this.value4 > this.getContentTop()
         && WorldToScreen.isPointInRect(var1, var2, var9 + this.getScrollbarX() - TEXT_134, var4 + TEXT_135, TEXT_136, this.getContentTop())) {
         this.renderAnimation(var2);
         return true;
      }

      if (this.manager.isActiveTheme() && var26) {
         boolean var28 = false;

         for (ColorPickerPopup var31 : this.colorPickerPopupList) {
            boolean var32 = this.isPopupInBounds(var31);
            if (var32) {
               if (var31.isOverButton(var1, var2)) {
                  var28 = true;
               }

               var31.onMouseClick(var1, var2, var3);
            }
         }

         return var28;
      } else {
         return false;
      }
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   private void applyTheme(float var1, float var2, Runnable var3) {
      int[] var4 = this.manager.getThemeColors();
      var3.run();
      ThemeWaveRenderer.renderer.update(var1, var2, var4, this.manager.getThemeColors());
   }

   public void handleClick(float var1, float var2, int var3) {
      if (var3 == 0) {
         this.enabled3 = false;
      }

      if (this.manager.isActiveTheme()) {
         float var4 = this.clickGuiScreen.getGuiY();

         for (ColorPickerPopup var6 : this.colorPickerPopupList) {
            if (this.isPopupInBounds(var6)) {
               var6.onMouseReleased(var1, var2, var3);
            }
         }

         this.manager.updateFriendColor();
      }
   }

   @Generated
   public CategoryAnimation getAnimation3() {
      return this.animation3;
   }

   private void updateScroll(float var1) {
      float var2 = Math.max(0.0F, this.value4 - this.getContentTop());
      float var3 = this.getContentTop() - this.getScaledRadius();
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
         float var4 = Math.clamp((var1 - this.value5 - (this.clickGuiScreen.getGuiY() + TEXT_157)) / var3, 0.0F, 1.0F);
         float var5 = this.value3;
         this.value3 = -var4 * var2;
         this.animation4.snapTo(this.value3);
         if (var5 != this.value3) {
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
         }
      } else {
         this.value3 = 0.0F;
         this.animation4.snapTo(0.0F);
         this.enabled3 = false;
      }
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   private float getScaledRadius() {
      float var1 = this.getContentTop();
      return Math.min(var1, Math.max(TEXT_155, var1 * var1 / Math.max(1.0F, this.value4)));
   }

   @Generated
   public float getValue3() {
      return this.value3;
   }

   public static int getThemeColor2(ThemeColor var0) {
      int var1 = getThemeColor(var0);
      int var2 = ColorHelper.getAlpha(var1);
      if (isAccentColor(var0) && isCustomThemeEnabled()) {
         return ColorPalette.getThemeAccent(var0, var2);
      } else if (isAccentColor(var0) && hasDifferentColors()) {
         float var3 = var0 == ThemeColor.MAIN_TWO ? TEXT_158 : 0.0F;
         return ColorHelper.fadeColor(getThemeColor(ThemeColor.MAIN), getThemeColor(ThemeColor.MAIN_TWO), var3, var2);
      } else {
         return var1;
      }
   }

   private float getPanelX() {
      return this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getSidebarWidth() + TEXT_5;
   }

   @Generated
   public CategoryAnimation getAnimation2() {
      return this.animation2;
   }

   @Generated
   public CategoryAnimation getAnimation() {
      return this.animation;
   }

   @Generated
   public long getTime2() {
      return this.time2;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   public FriendEntry getFriend(String var1) {
      return this.manager.getFriend(var1);
   }

   private static ColorSetting getColorSetting(ThemeColor var0) {
      DimasikClient var1 = DimasikClient.getDimasikClient();
      if (var1 != null && var1.getClientManagerRegistry() != null && var1.getClientManagerRegistry().getManager5() != null) {
         ColorSetting var2 = var1.getClientManagerRegistry().getManager5().getColorSetting(var0);
         if (var2 != null) {
            enumMap.put(var0, var2);
            return var2;
         }
      }

      return enumMap.get(var0);
   }

   public void render(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.clickGuiScreen.getGuiY();
      float var6 = this.getAnimationProgress(this.time2, TEXT_14, TEXT_15);
      float var7 = this.getHeaderHeight() + TEXT_16 * (1.0F - var6);
      float var8 = var5 + TEXT_17;
      float var9 = RenderContext.getValue();
      RenderContext.setValue(var9 * var6);
      FriendEntry var10 = this.manager.getActiveFriend();
      String var11 = var10 == null ? "" : Translator.translate(var10.getText());
      float var12 = TEXT_18;
      float var13 = TEXT_19;
      float var14 = var7 + this.getScrollbarX() - TEXT_20 - var12;
      float var15 = var8 + TEXT_21;
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(KASTOMIZIRUY_SVOY_STYLE),
         var7 + TEXT_22,
         var8 + TEXT_23,
         14,
         ColorHelper.packArgb(135, 135, 135, TEXT_24)
      );
      float var16 = var7 + TEXT_25 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(Translator.translate(KASTOMIZIRUY_SVOY_STYLE2), TEXT_26, 0.0F);
      float var17 = Math.max(0.0F, var14 - TEXT_27 - var16);
      String var18 = this.trimText(var11 + "", var17, TEXT_28);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var18, var16, var8 + TEXT_29, 12, ColorHelper.packArgb(90, 90, 90, TEXT_30));
      boolean var19 = WorldToScreen.isPointInRect(var2, var3, var14, var15, var12, var13);
      RenderContext.drawRoundedRect(var14, var15, var12, var13, 1.0F, TEXT_31, ColorHelper.packArgb(255, 255, 255, var19 ? TEXT_32 : TEXT_33));
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(GOTOVYE_TEMY),
         var14 + (var12 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(Translator.translate(GOTOVYE_TEMY2), TEXT_34, 0.0F)) / 2.0F,
         var15 + TEXT_35,
         12,
         var19 ? ColorHelper.packArgb(220, 220, 220, TEXT_36) : ColorHelper.packArgb(135, 135, 135, TEXT_37)
      );
      RenderContext.drawRoundedRect(var7, var8, this.getScrollbarX(), this.getGuiHeight(), 1.0F, TEXT_38, ColorHelper.packArgb(255, 255, 255, TEXT_39));
      float var20 = TEXT_40 * var6 * (1.0F - var6);
      RenderContext.drawRoundedRect(var7 + TEXT_41, var8 + TEXT_42, this.getScrollbarX() - TEXT_43, 1.0F, 0.0F, ColorHelper.packArgb(255, 255, 255, TEXT_44));
      float var21 = var8 + TEXT_45;
      float var22 = this.getContentTop();
      this.value4 = this.colorPickerPopupList.isEmpty() ? 0.0F : TEXT_46;

      for (ColorPickerPopup var24 : this.colorPickerPopupList) {
         this.value4 = this.value4 + (var24.getValue4() + TEXT_47);
      }

      float var30 = Math.max(0.0F, this.value4 - var22);
      this.value3 = Math.clamp(this.value3, -var30, 0.0F);
      if (this.isAnyEnabled()) {
         this.enabled3 = false;
      }

      if (this.enabled3) {
         this.updateScroll(var3);
      }

      this.animation4.setTargetValue(this.value3);
      float var31 = this.animation4.getValue();
      float var25 = var31;
      RenderContext.setColor(var7, var21, this.getScrollbarX(), var22);
      int var26 = 0;

      for (ColorPickerPopup var28 : this.colorPickerPopupList) {
         float var29 = this.getAnimationProgress(this.time2, TEXT_48 + Math.min(var26, 8) * TEXT_49, TEXT_50);
         var28.setValue6(var7 + TEXT_51 + TEXT_52 * (1.0F - var29));
         var28.setValue2(var21 + var25 + TEXT_53 + TEXT_54 * (1.0F - var29));
         var28.setValue3(this.getScrollbarX() - (var30 > 0.0F ? TEXT_55 : TEXT_56));
         if (var28.getValue2() + var28.getValue4() >= var21 && var28.getValue2() <= var21 + var22) {
            RenderContext.setValue(var9 * var6 * var29);
            var28.render4(var2, var3, 0.0F);
            RenderContext.setValue(var9 * var6);
         }

         var25 += var28.getValue4() + TEXT_57;
         var26++;
      }

      RenderContext.disable();
      if (var30 > 0.0F) {
         float var32 = this.getScaledRadius();
         float var34 = var22 - var32;
         float var36 = Math.clamp(-var31 / var30, 0.0F, 1.0F);
         RenderContext.drawRoundedRect(var7 + this.getScrollbarX() - TEXT_58, var21 + var34 * var36, TEXT_59, var32, TEXT_60, getThemeColor2(ThemeColor.SCROLL));
      }

      RenderContext.setValue(var9);
      this.renderPanel2(var1, var2, var3, var4);
      if (this.manager.isActiveTheme()) {
         RenderContext.setValue(var9 * var6);

         for (ColorPickerPopup var35 : this.colorPickerPopupList) {
            if (this.isPopupInBounds(var35)) {
               var35.render(var2, var3, 0.0F);
            }
         }

         RenderContext.setValue(var9);
      }

      this.value = this.clickGuiScreen.getModuleViewportHeight();
   }

   public void closePickers() {
      for (ColorPickerPopup var2 : this.colorPickerPopupList) {
         var2.onValueChanged2();
      }

      this.manager.updateFriendColor2();
   }

   private void reload() {
      this.colorPickerPopupList.clear();
      enumMap.clear();
      this.manager = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager5();

      for (ThemeColor var4 : ThemeColor.values()) {
         ColorSetting var5 = this.manager.getColorSetting(var4);
         if (var5 == null) {
            throw new IllegalStateException(var4 + "");
         }

         enumMap.put(var4, var5);
         this.colorPickerPopupList.add(new ColorPickerPopup(var5));
      }
   }

   public void renderPanel(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.clickGuiScreen.getGuiY();
      this.animation2.setTargetValue(this.enabled ? 1.0F : 0.0F);
      if (this.animation2.getValue() > TEXT_61) {
         RenderContext.setValue(TEXT_62 * this.animation2.getValue());
         this.themePresetPanel
            .renderBackground(
               var1,
               var2,
               var3,
               var4,
               this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() * TEXT_63 - TEXT_64,
               var5 + this.clickGuiScreen.getGuiHeight() * TEXT_65 - TEXT_66
            );
         RenderContext.resetValue();
      }

      this.animation3.setTargetValue(this.enabled2 ? 1.0F : 0.0F);
      if (this.animation3.getValue() > TEXT_67) {
         ThemeWaveRenderer.renderer.tick4();
         RenderContext.setValue(TEXT_68 * this.animation3.getValue());
         this.themePresetList.render(var1, var2, var3, var4);
         RenderContext.resetValue();
         ThemeWaveRenderer.renderer.tick();
      }
   }

   public boolean hasTheme(String var1) {
      return this.manager.removeFriend(var1);
   }

   public boolean isHovered(String var1) {
      boolean[] var2 = new boolean[1];
      this.applyTheme(
         this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() * TEXT_140,
         this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() * TEXT_141,
         () -> var2[0] = this.manager.removeFriend2(var1)
      );
      return var2[0];
   }

   private float getScrollbarX() {
      return this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() - TEXT_10 - this.getHeaderHeight();
   }

   public void reset() {
      this.enabled3 = false;
      long var1 = System.nanoTime();
      this.time = var1;
      this.time2 = var1;
   }

   private static int applyAlpha(ThemeColor var0, int var1) {
      if (var0 != null && var1 >>> 24 == 0) {
         if (!INTERFACE.equals(var0.getText2())) {
            return var1;
         } else {
            int[] var2 = ThemeColors.getColors().get(OCEAN);
            if (var2 == null) {
               return var1;
            } else {
               int var3 = var0.ordinal();
               if (var3 >= 0 && var3 < var2.length) {
                  int var4 = var2[var3];
                  return var4 >>> 24 != 0 ? var4 : var1;
               } else {
                  return var1;
               }
            }
         }
      } else {
         return var1;
      }
   }

   @Generated
   public Map<String, int[]> getMap() {
      return this.map;
   }

   private String trimText(String var1, float var2, float var3) {
      if (var2 <= 0.0F) {
         return "";
      }

      if (Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1, var3, 0.0F) <= var2) {
         return var1;
      }

      String var4 = TEXT_137;
      float var5 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var4, var3, 0.0F);
      if (var5 >= var2) {
         return var4;
      }

      int var6 = var1.length();

      while (var6 > 0) {
         var6 = var1.offsetByCodePoints(var6, -1);
         String var7 = var1.substring(0, var6) + var4;
         if (Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var7, var3, 0.0F) <= var2) {
            return var7;
         }
      }

      return var4;
   }

   public float getValue9() {
      return this.value;
   }

   public static boolean isCustomThemeEnabled() {
      DimasikClient var0 = DimasikClient.getDimasikClient();
      return var0 != null && var0.getClientManagerRegistry() != null && var0.getClientManagerRegistry().getManager5() != null ? var0.getClientManagerRegistry().getManager5().isActive() : false;
   }

   @Generated
   public List<ColorPickerPopup> getColorPickerPopupList() {
      return this.colorPickerPopupList;
   }

   private float getContentTop() {
      return this.getGuiHeight() - TEXT_12;
   }

   public static int getThemeColor(ThemeColor var0) {
      ColorSetting var1 = getColorSetting(var0);
      int var2 = var1 != null ? var1.getValue() : 0;
      return applyAlpha(var0, var2);
   }

   @Generated
   public ColorThemeManager getManager() {
      return this.manager;
   }

   @Generated
   public float getValue4() {
      return this.value4;
   }

   public FriendEntry addFriend(String var1, String var2) {
      return this.manager.addFriend(var1, var2);
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   public boolean handleClick(float var1, float var2, double var3) {
      if (this.enabled2) {
         return this.themePresetList.isHovered(var1, var2, var3);
      }

      if (this.enabled) {
         return true;
      }

      float var5 = this.clickGuiScreen.getGuiY();
      float var6 = this.getAnimationProgress(this.time, 0.0F, TEXT_142);
      float var7 = this.getPanelX() - TEXT_143 * (1.0F - var6);
      if (WorldToScreen.isPointInRect(var1, var2, var7, var5 + TEXT_144, this.getContentWidth(), var5 + this.clickGuiScreen.getGuiHeight() - TEXT_145 - (var5 + TEXT_146))) {
         float var11 = var5 + this.clickGuiScreen.getGuiHeight() - TEXT_147 - (var5 + TEXT_148);
         float var12 = this.manager.isEmpty() ? 0.0F : this.manager.size() * 60 - 8;
         float var13 = Math.max(0.0F, var12 - var11);
         if (var13 <= 0.0F) {
            this.value2 = 0.0F;
            return true;
         } else {
            this.value2 = this.value2 + (float)var3 * TEXT_149;
            this.value2 = Math.clamp(this.value2, -var13, 0.0F);
            return true;
         }
      } else {
         float var8 = this.getAnimationProgress(this.time2, TEXT_150, TEXT_151);
         float var9 = this.getHeaderHeight() + TEXT_152 * (1.0F - var8);
         if (WorldToScreen.isPointInRect(var1, var2, var9, var5 + TEXT_153, this.getScrollbarX(), this.getContentTop())) {
            float var10 = Math.max(0.0F, this.value4 - this.getContentTop());
            if (var10 <= 0.0F) {
               this.value3 = 0.0F;
               return true;
            } else {
               this.value3 = this.value3 + (float)var3 * TEXT_154;
               this.value3 = Math.clamp(this.value3, -var10, 0.0F);
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public boolean isAnyEnabled() {
      return this.enabled || this.enabled2;
   }

   public static float getAlpha(ThemeColor var0) {
      return getThemeColor2(var0) >>> 24 & 0xFF;
   }

   @Generated
   public float getValue5() {
      return this.value5;
   }

   private static boolean isAccentColor(ThemeColor var0) {
      return var0 == ThemeColor.MAIN
         || var0 == ThemeColor.MAIN_TWO
         || var0 == ThemeColor.ACTIVE_STATE
         || var0 == ThemeColor.CIRCLE
         || var0 == ThemeColor.SCROLL;
   }

   private void renderPanel2(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.clickGuiScreen.getGuiY();
      float var6 = this.getAnimationProgress(this.time, 0.0F, TEXT_69);
      float var7 = this.getPanelX() - TEXT_70 * (1.0F - var6);
      float var8 = var5 + TEXT_71;
      float var9 = RenderContext.getValue();
      float var10 = var5 + this.clickGuiScreen.getGuiHeight() - TEXT_72 - var8;
      float var11 = this.manager.isEmpty() ? 0.0F : this.manager.size() * 60 - 8;
      float var12 = Math.max(0.0F, var11 - var10);
      this.value2 = Math.clamp(this.value2, -var12, 0.0F);
      this.animation.setTargetValue(this.value2);
      float var13 = this.animation.getValue();
      RenderContext.setValue(var9 * var6);
      RenderContext.drawRoundedRect(var7, var8 - TEXT_73, this.getContentWidth(), TEXT_74, 1.0F, TEXT_75, ColorHelper.packArgb(255, 255, 255, TEXT_76));
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(SOZDAT_PRESET),
         var7 + TEXT_77,
         var8 - TEXT_78,
         14,
         ColorHelper.packArgb(135, 135, 135, TEXT_79)
      );
      RenderContext.drawText(
         Fonts.getIconFontPacket(),
         TEXT_80,
         var7 + this.getContentWidth() - TEXT_81 - Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_82, TEXT_83, 0.0F),
         var8 - TEXT_84,
         14,
         ColorHelper.packArgb(135, 135, 135, TEXT_85)
      );
      RenderContext.setValue(var9);
      RenderContext.setColor(var7, var8, this.getContentWidth(), var10);
      float var14 = var13;
      int var15 = 0;

      for (FriendEntry var17 : this.manager) {
         float var18 = this.getAnimationProgress(this.time, TEXT_86 + Math.min(var15, 8) * TEXT_87, TEXT_88);
         float var19 = var7 + (var15 % 2 == 0 ? TEXT_89 : TEXT_90) * (1.0F - var18);
         float var20 = var8 + var14 + TEXT_91 * (1.0F - var18);
         if (var20 + TEXT_92 >= var8 && var20 <= var8 + var10) {
            boolean var21 = var17 == this.manager.getActiveFriend();
            RenderContext.setValue(var9 * var18);
            RenderContext.drawRoundedRect(var19, var20, this.getContentWidth(), TEXT_93, 1.0F, TEXT_94, ColorHelper.packArgb(255, 255, 255, TEXT_95));
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               Translator.translate(var17.getText()),
               var19 + TEXT_96,
               var20 + TEXT_97,
               14,
               var21 ? ColorHelper.packArgb(255, 255, 255, TEXT_98) : ColorHelper.packArgb(175, 175, 175, TEXT_99)
            );
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               var17.getText2() + "",
               var19 + TEXT_100,
               var20 + TEXT_101,
               14,
               ColorHelper.packArgb(135, 135, 135, TEXT_102)
            );
            if (!var17.getEnabled()) {
               RenderContext.drawText(
                  Fonts.getIconFontPacket(),
                  TEXT_103,
                  var19 + this.getContentWidth() - TEXT_104 - Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_105, TEXT_106, 0.0F),
                  var20 + TEXT_107,
                  12,
                  ColorHelper.packArgb(135, 135, 135, TEXT_108)
               );
            }

            RenderContext.setValue(var9);
         }

         var14 += TEXT_109;
         var15++;
      }

      RenderContext.disable();
   }

   public ThemeManager(ClickGuiScreen var1) {
      this.animation = new CategoryAnimation(0.0F, TEXT_1);
      this.themePresetPanel = new ThemePresetPanel(this);
      this.themePresetList = new ThemePresetList(this);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_2);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform6);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_4);
      this.enabled = false;
      this.enabled2 = false;
      this.time = System.nanoTime();
      this.time2 = this.time;
      this.clickGuiScreen = var1;
      this.reload();
   }

   public FriendEntry createPaletteEntry(ColorPalette.PaletteDefinition var1, float var2, float var3) {
      if (var1 == null) {
         return null;
      }

      FriendEntry[] var4 = new FriendEntry[1];
      this.applyTheme(var2, var3, () -> var4[0] = this.manager.addFriend(var1.getText(), var1.getCounts(), var1.getEnabled()));
      this.time2 = System.nanoTime();
      return var4[0];
   }

   private void renderAnimation(float var1) {
      float var2 = this.value4 - this.getContentTop();
      float var3 = this.getScaledRadius();
      float var4 = this.getContentTop() - var3;
      float var5 = Math.clamp(-this.animation4.getValue() / var2, 0.0F, 1.0F);
      float var6 = this.clickGuiScreen.getGuiY() + TEXT_156 + var4 * var5;
      this.value5 = var1 >= var6 && var1 <= var6 + var3 ? var1 - var6 : var3 / 2.0F;
      this.enabled3 = true;
      this.updateScroll(var1);
   }

   private float getGuiHeight() {
      return this.clickGuiScreen.getGuiHeight() - TEXT_11;
   }

   @Generated
   public void setEnabled2(boolean var1) {
      this.enabled2 = var1;
   }

   @Generated
   public ClickGuiScreen getClickGuiScreen() {
      return this.clickGuiScreen;
   }

   public FriendEntry getPalettePosition(ColorPalette.PaletteDefinition var1) {
      return this.createPaletteEntry(var1, this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() * TEXT_138, this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() * TEXT_139);
   }

   @Generated
   public ThemePresetList getThemePresetList() {
      return this.themePresetList;
   }

   private float getContentWidth() {
      return (this.clickGuiScreen.getGuiWidth() - this.clickGuiScreen.getSidebarWidth() - TEXT_6) * TEXT_7 / TEXT_8;
   }

   @Generated
   public long getTime() {
      return this.time;
   }

   private float getHeaderHeight() {
      return this.getPanelX() + this.getContentWidth() + TEXT_9;
   }

   private float getAnimationProgress(long var1, float var3, float var4) {
      float var5 = (float)(System.nanoTime() - var1) / value6 - var3;
      float var6 = Math.clamp(var5 / var4, 0.0F, 1.0F);
      return (float)EasingCurves.doubleTransform6.apply(var6);
   }

   private boolean isPopupInBounds(ColorPickerPopup var1) {
      float var2 = this.clickGuiScreen.getGuiY() + TEXT_13;
      return var1.getValue2() + var1.getValue4() >= var2 && var1.getValue2() <= var2 + this.getContentTop();
   }
}
