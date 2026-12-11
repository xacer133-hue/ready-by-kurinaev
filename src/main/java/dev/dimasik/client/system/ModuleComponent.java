package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.PositionSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.setting.impl.StringSetting;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.ArrayList;
import lombok.Generated;

public class ModuleComponent extends GuiPanel {
   private static final long TEXT_1 = 1000L;
   private final ArrayList<SettingComponent<? extends Setting<?>>> settingComponentList = new ArrayList<>();
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final Module module;
   private float value5;
   private long time;
   private long time2;
   private boolean enabled;
   private String text;
   private static final float TEXT_2 = 10.0F;
   private static final float TEXT_3 = 7.0F;
   private static final float TEXT_4 = 6.0F;
   private static final float TEXT_5 = 8.0F;
   private static final float TEXT_6 = 8.0F;
   private static final float TEXT_7 = 33.0F;
   private static final float TEXT_8 = 296.0F;
   private static final float TEXT_9 = 0.01F;
   private static final float TEXT_10 = 0.01F;
   private static final float TEXT_11 = 0.2F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 58.0F;
   private static final double TEXT_15 = 50.0;
   private static final float TEXT_16 = 12.0F;
   private static final float TEXT_17 = 0.2F;
   private static final float TEXT_18 = 12.0F;
   private static final float TEXT_19 = 12.0F;
   private static final float TEXT_20 = 8.5F;
   private static final float TEXT_21 = 6.0F;
   private static final float TEXT_22 = 12.0F;
   private static final float TEXT_23 = 3.0F;
   private static final float TEXT_24 = 12.0F;
   private static final float TEXT_25 = 1.5F;
   private static final double TEXT_26 = 220.0;
   private static final double TEXT_27 = 255.0;
   private static final double TEXT_28 = 255.0;
   private static final float TEXT_29 = 12.0F;
   private static final double TEXT_30 = 255.0;
   private static final double TEXT_31 = 255.0;
   private static final float TEXT_32 = 58.0F;
   private static final float TEXT_33 = 19.0F;
   private static final float TEXT_34 = 6.2F;
   private static final float TEXT_35 = 42.0F;
   private static final float TEXT_36 = 10.0F;
   private static final float TEXT_37 = 30.0F;
   private static final float TEXT_38 = 18.0F;
   private static final float TEXT_39 = 7.0F;
   private static final float TEXT_40 = 40.0F;
   private static final float TEXT_41 = 12.0F;
   private static final float TEXT_42 = 14.0F;
   private static final float TEXT_43 = 14.0F;
   private static final float TEXT_44 = 6.0F;
   private static final float TEXT_45 = 0.01F;
   private static final float TEXT_46 = 1.5F;
   private static final float TEXT_47 = 0.5F;
   private static final float TEXT_48 = 9.0F;
   private static final float TEXT_49 = 10.0F;
   private static final float TEXT_50 = 8.0F;
   private static final float TEXT_51 = 4.0F;
   private static final float TEXT_52 = 3.0F;
   private static final float TEXT_53 = 12.0F;
   private static final float TEXT_54 = 58.0F;
   private static final float TEXT_55 = 24.0F;
   private static final float TEXT_56 = 5.0F;
   private static final float TEXT_57 = 0.016666668F;
   private static final float value22 = 1.0E9F;
   private static final float TEXT_58 = 0.05F;
   private static final float TEXT_59 = 0.001F;
   private static final float TEXT_60 = 38.0F;
   private static final float TEXT_61 = 13.0F;
   private static final float TEXT_62 = 29.0F;
   private static final float TEXT_63 = 26.0F;
   private static final float TEXT_64 = 18.0F;
   private static final float TEXT_65 = 255.0F;
   private static final float TEXT_66 = 8.0F;
   private static final float TEXT_67 = 32.0F;
   private static final float TEXT_68 = 255.0F;
   private static final float TEXT_69 = 255.0F;
   private static final float TEXT_70 = 42.0F;
   private static final float TEXT_71 = 32.0F;
   private static final float TEXT_72 = 255.0F;
   private static final float TEXT_73 = 32.0F;
   private static final float TEXT_74 = 0.01F;
   private static final float TEXT_75 = 68.0F;
   private static final float TEXT_76 = 8.0F;
   private static final double TEXT_77 = 20.0;
   private static final double TEXT_78 = 22.0;
   private static final double TEXT_79 = 50.0;
   private static final float TEXT_80 = 173.0F;
   private static final float TEXT_81 = 167.0F;
   private static final float TEXT_82 = 84.0F;
   private static final float TEXT_83 = 0.01F;
   private static final float TEXT_84 = 1000.0F;
   private static final float TEXT_85 = 0.9F;
   private static final float TEXT_86 = 0.5F;
   private static final float TEXT_87 = 1.5F;
   private static final float TEXT_88 = 255.0F;
   private static final float TEXT_89 = 0.001F;
   private static final float TEXT_90 = 0.45F;
   private static final float TEXT_91 = 0.01F;
   private static final float TEXT_92 = 0.01F;
   private static final float TEXT_93 = 0.01F;
   private static final float TEXT_94 = 0.01F;

   public boolean shouldShowSettings() {
      return !this.settingComponentList.isEmpty() && (this.enabled || this.clickGuiScreen.areSettingsPinned());
   }

   public void setExpanded(boolean var1) {
      this.enabled = var1 && !this.settingComponentList.isEmpty();
      if (!this.shouldShowSettings()) {
         this.enableSettings();
      }
   }

   public void openSettings() {
      if (!this.settingComponentList.isEmpty()) {
         this.time2 = System.currentTimeMillis();
         if (!this.clickGuiScreen.areSettingsPinned()) {
            this.enabled = true;
            this.clickGuiScreen.focusModule(this);
         }
      }
   }

   public void rebuildSettings() {
      this.settingComponentList.clear();
      boolean var1 = this.module.getSettings().stream().filter(BooleanSetting.class::isInstance).map(BooleanSetting.class::cast).anyMatch(BooleanSetting::getEnabled);

      for (Setting var3 : this.module.getSettings()) {
         if (var3 instanceof BooleanSetting var4) {
            Runnable var15 = var4.getRunnable();
            this.settingComponentList.add(new BooleanComponent(var4, var15));
         } else if (!var1) {
            if (var3 instanceof CheckboxSetting var5) {
               this.settingComponentList.add(new CheckboxComponent(var5));
            } else if (var3 instanceof IntegerSetting var6) {
               this.settingComponentList.add(new IntegerSettingComponent(var6));
            } else if (var3 instanceof ColorSetting var7) {
               this.settingComponentList.add(new ColorPickerPopup(var7));
            } else if (var3 instanceof SliderSetting var8) {
               this.settingComponentList.add(new SliderComponent(var8));
            } else if (var3 instanceof ModeSetting var9) {
               this.settingComponentList.add(new ModeComponent(var9));
            } else if (var3 instanceof TimeSetting var10) {
               this.settingComponentList.add(new TimeOfDayComponent(var10));
            } else if (var3 instanceof MultiChoiceSetting var11) {
               this.settingComponentList.add(new MultiChoiceComponent(var11));
            } else if (var3 instanceof ItemListSetting var12) {
               this.settingComponentList.add(new ItemListComponent(var12));
            } else if (var3 instanceof PositionSetting var13) {
               this.settingComponentList.add(new PositionComponent(var13));
            } else if (var3 instanceof StringSetting var14) {
               this.settingComponentList.add(new StringSettingComponent(var14));
            }
         }
      }

      this.text = this.getSettingsSignature();
      if (this.settingComponentList.isEmpty()) {
         this.enabled = false;
      }
   }

   @Override
   public void handleKeyPress3(int var1) {
      if (this.shouldShowSettings() && this.animation2.getValue() > TEXT_92) {
         for (SettingComponent var3 : this.settingComponentList) {
            var3.handleKeyInput(var1);
         }
      }
   }

   public void refresh() {
      this.enableSettings();
   }

   @Override
   public void render3(float var1, float var2, int var3) {
      if (this.shouldShowSettings() && this.animation2.getValue() > TEXT_91) {
         for (SettingComponent var5 : this.settingComponentList) {
            var5.onMouseReleased(var1, var2, var3);
         }
      }
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   @Generated
   public CategoryAnimation getAnimation2() {
      return this.animation2;
   }

   @Override
   public void render2(float var1, float var2, float var3) {
      if (this.animation2.getValue() > TEXT_74) {
         float var4 = RenderContext.getValue();
         RenderContext.setValue(var4 * this.animation2.getValue());

         for (SettingComponent var6 : this.settingComponentList) {
            if (!this.clickGuiScreen.intersectsModuleViewport(var6.getValue22(), var6.getValue2(), var6.getValue3(), var6.getValue4())) {
               var6.setEnabled();
            } else {
               var6.render(var1, var2, var3);
            }
         }

         RenderContext.setValue(var4);
      }
   }

   @Override
   public void handleKeyPress2(int var1) {
      for (SettingComponent var3 : this.settingComponentList) {
         var3.onKeyReleased(var1);
      }
   }

   private void enableSettings() {
      for (SettingComponent var2 : this.settingComponentList) {
         var2.setEnabled();
      }
   }

   @Override
   public void render5(float var1, float var2, int var3) {
      if (WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_75, this.value2 + TEXT_76, TEXT_77, TEXT_78) && var3 == 0) {
         this.module.toggleFavorite();
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
      } else {
         if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value2, this.value3, TEXT_79)) {
            if (var3 == 0) {
               this.module.toggle();
            } else if (var3 == 1 && !this.settingComponentList.isEmpty() && !this.clickGuiScreen.areSettingsPinned()) {
               this.enabled = !this.enabled;
               if (this.enabled) {
                  this.clickGuiScreen.focusModule(this);
               } else {
                  this.enableSettings();
                  this.clickGuiScreen.clearFocusedModule();
               }
            } else if (var3 == 2) {
               for (BindButton var5 : this.clickGuiScreen.getBinds()) {
                  var5.setEnabled();
                  if (var5.getModule() == this.module) {
                     return;
                  }
               }

               this.clickGuiScreen.getBinds().add(new BindButton(this.module, this.clickGuiScreen.getGuiX() - TEXT_80, this.clickGuiScreen.getGuiY(), TEXT_81, TEXT_82));
            }
         }

         if (this.shouldShowSettings() && this.animation2.getValue() > TEXT_83) {
            for (SettingComponent var7 : this.settingComponentList) {
               if (var7.getAnimation().isMoving()) {
                  var7.onMouseClick(var1, var2, var3);
               }
            }
         }
      }
   }

   @Generated
   public CategoryAnimation getAnimation4() {
      return this.animation4;
   }

   private void updateAnimation(boolean var1) {
      if (ClickGuiConfig.getEnabled4()) {
         long var2 = System.nanoTime();
         float var4 = this.time == 0L ? TEXT_57 : Math.clamp((float)(var2 - this.time) / value22, 0.0F, TEXT_58);
         this.time = var2;
         float var5 = Math.clamp(this.animation4.getValue(), 0.0F, 1.0F);
         if (!var1 && !(var5 > TEXT_59)) {
            this.value5 = 0.0F;
         } else {
            this.value5 = this.value5 + var4 * TEXT_60;
         }

         float var6 = this.value + TEXT_61;
         float var7 = this.value2 + TEXT_62;
         float var8 = this.value3 - TEXT_63;
         float var9 = TEXT_64;
         String var10 = Translator.translate(this.module.getDescription());
         if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var10, 13) > var8) {
            RenderContext.pushClipRect(var6, var7, var8, var9);
            int var11 = (int)(TEXT_65 * (1.0F - var5));
            if (var11 > 0) {
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  var10,
                  var6 + var5 * TEXT_66,
                  this.value2 + TEXT_67,
                  13,
                  ColorHelper.withAlpha(
                     ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT),
                     ThemeManager.getAlpha(ThemeColor.SUR_TEXT) / TEXT_68 * (1.0F - var5)
                  )
               );
            }

            int var12 = (int)(TEXT_69 * var5);
            if (var12 > 0) {
               float var13 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var10, 13);
               float var14 = Math.max(1.0F, var13 + TEXT_70);
               float var15 = var6 - this.value5 % var14;
               int var16 = (int)Math.ceil(var8 / var14) + 3;

               for (int var17 = 0; var17 <= var16; var17++) {
                  RenderContext.drawText(
                     Fonts.getMediumFontPacket(),
                     var10,
                     var15 + var17 * var14,
                     this.value2 + TEXT_71,
                     13,
                     ColorHelper.withAlpha(
                        ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT),
                        ThemeManager.getAlpha(ThemeColor.SUR_TEXT) / TEXT_72 * var5
                     )
                  );
               }
            }

            RenderContext.popState();
         } else {
            RenderContext.drawText(
               Fonts.getMediumFontPacket(), var10, var6, this.value2 + TEXT_73, 13, ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT)
            );
         }
      }
   }

   @Override
   public boolean handleClick(float var1, float var2, int var3) {
      if (!this.shouldShowSettings()) {
         return false;
      }

      boolean var4 = false;

      for (SettingComponent var6 : this.settingComponentList) {
         if (var6.mouseClicked3(var1, var2, var3)) {
            var4 = true;
            break;
         }
      }

      return var4;
   }

   @Generated
   public CategoryAnimation getAnimation5() {
      return this.animation5;
   }

   @Generated
   public ArrayList<SettingComponent<? extends Setting<?>>> getSettingComponentList() {
      return this.settingComponentList;
   }

   @Generated
   public float getValue5() {
      return this.value5;
   }

   @Generated
   public Module getModule() {
      return this.module;
   }

   @Override
   public void onCharTyped(String var1, int var2, int var3) {
      if (this.shouldShowSettings() && this.animation2.getValue() > TEXT_93) {
         for (SettingComponent var5 : this.settingComponentList) {
            var5.incrementValue(var1, var2, var3);
         }
      }
   }

   @Generated
   public long getTime() {
      return this.time;
   }

   @Generated
   public CategoryAnimation getAnimation3() {
      return this.animation3;
   }

   public void update(float var1) {
      this.updateText();
      this.animation2.setTargetValue(this.shouldShowSettings() ? 1.0F : 0.0F);
      this.animation3.setTargetValue(this.shouldShowSettings() ? 1.0F : 0.0F);
      float var2 = 0.0F;
      if (this.animation2.getValue() > TEXT_10) {
         for (SettingComponent var4 : this.settingComponentList) {
            var4.getAnimation().setup(0.0F, 1.0F, TEXT_11, EasingFunctions.easingFunction2, var1);
            var2 += (var4.getValue4() + TEXT_12) * var4.getAnimation().getValue6();
         }

         var2 += TEXT_13;
      }

      this.value4 = TEXT_14 + var2 * Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
   }

   public boolean handleClick2(float var1, float var2, double var3) {
      if (this.shouldShowSettings() && !(this.animation2.getValue() <= TEXT_9)) {
         for (SettingComponent var6 : this.settingComponentList) {
            if (var6.mouseClicked2(var1, var2, var3)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Generated
   public String getText() {
      return this.text;
   }

   public ModuleComponent(Module var1, ClickGuiScreen var2) {
      super(var2);
      this.animation = new CategoryAnimation(0.0F, TEXT_2);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_4, EasingCurves.doubleTransform27);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_5, EasingCurves.doubleTransform6);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_6, EasingCurves.doubleTransform6);
      this.enabled = false;
      this.text = "";
      this.module = var1;
      this.value4 = TEXT_7;
      this.value3 = TEXT_8;
      this.rebuildSettings();
   }

   @Override
   public void updateAnimation(float var1, float var2, float var3) {
      this.animation.setTargetValue(this.module.isEnabled() ? 1.0F : 0.0F);
      this.animation5.setTargetValue(this.module.isFavorite() ? 1.0F : 0.0F);
      boolean var4 = WorldToScreen.isPointInRect(var1, var2, this.value, this.value2, this.value3, TEXT_15);
      this.animation4.setTargetValue(var4 ? 1.0F : 0.0F);
      float var5 = Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
      float var6 = this.animation3.getValue();
      RenderContext.drawRoundedRect(
         this.value,
         this.value2,
         this.value3,
         this.value4,
         TEXT_16,
         ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.BACKGROUND), TEXT_17)
      );
      RenderContext.drawRoundedRect(
         this.value, this.value2, this.value3, this.value4, 1.0F, TEXT_18, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      this.updateAnimation();
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.module.getName()),
         this.value + TEXT_19,
         this.value2 + TEXT_20,
         15,
         ThemeManager.getThemeColor2(ThemeColor.TEXT)
      );
      if (BindManager.isModuleBound(this.module)) {
         RenderContext.drawRoundedRect(
            this.value + TEXT_21, this.value2 + TEXT_22, TEXT_23, TEXT_24, TEXT_25, ColorHelper.packArgb(255, 92, 92, TEXT_26)
         );
      }

      this.updateAnimation(var4);
      int var7 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_STATE),
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_STATE),
         this.animation.getValue()
      );
      int var8 = ColorHelper.lerpColor(
         ColorHelper.packArgb(125, 135, 145, TEXT_27), ColorHelper.packArgb(255, 255, 255, TEXT_28), this.animation.getValue()
      );
      float var9 = TEXT_29 * this.animation.getValue();
      float var10 = this.animation5.getValue();
      int var11 = ColorHelper.lerpColor(
         ColorHelper.packArgb(186, 190, 200, TEXT_30), ColorHelper.packArgb(255, 210, 64, TEXT_31), var10
      );
      RenderContext.drawCenteredText(this.value + this.value3 - TEXT_32, this.value2 + TEXT_33, TEXT_34, var11);
      RenderContext.drawRoundedRect(this.value + this.value3 - TEXT_35, this.value2 + TEXT_36, TEXT_37, TEXT_38, TEXT_39, var7);
      RenderContext.drawRoundedRect(this.value + this.value3 - TEXT_40 + var9, this.value2 + TEXT_41, TEXT_42, TEXT_43, TEXT_44, var8);
      float var12 = RenderContext.getColor().x;
      float var13 = RenderContext.getColor().y;
      float var14 = RenderContext.getColor().z;
      float var15 = RenderContext.getColor().w;
      float var16 = Math.max(this.value, var12);
      float var17 = Math.max(this.value2, var13);
      float var18 = Math.min(this.value + this.value3, var12 + var14);
      float var19 = Math.min(this.value2 + this.value4, var13 + var15);
      RenderContext.setColor(var16, var17, Math.max(0.0F, var18 - var16), Math.max(0.0F, var19 - var17));
      float var20 = 0.0F;
      if (this.animation2.getValue() > TEXT_45) {
         float var21 = RenderContext.getValue();
         int var22 = 0;

         for (SettingComponent var24 : this.settingComponentList) {
            float var25 = this.settingComponentList.size() <= 1 ? 0.0F : (float)var22 / (this.settingComponentList.size() - 1);
            float var26 = Math.clamp(var5 * TEXT_46 - var25 * TEXT_47, 0.0F, 1.0F);
            float var27 = (1.0F - var26) * TEXT_48;
            float var28 = (1.0F - var26) * (TEXT_49 + var25 * TEXT_50);
            float var29 = (var6 - var5) * (TEXT_51 + var25 * TEXT_52);
            var24.setValue6(this.value + TEXT_53 + var27);
            var24.setValue2(this.value2 + TEXT_54 + var20 * var5 + var28 - var29);
            var24.setValue3(this.value3 - TEXT_55 - var27 * 2.0F);
            RenderContext.setValue(var21 * var26 * var24.getAnimation().getValue6());
            if (var24.getAnimation().isMoving() && this.clickGuiScreen.intersectsModuleViewport(var24.getValue22(), var24.getValue2(), var24.getValue3(), var24.getValue4())) {
               var24.render4(var1, var2, var3);
            }

            var20 += (var24.getValue4() + TEXT_56) * var24.getAnimation().getValue6();
            var22++;
         }

         RenderContext.setValue(var21);
      }

      RenderContext.setColor(var12, var13, var14, var15);
   }

   @Override
   public void update() {
      if (this.animation2.getValue() > TEXT_94) {
         for (SettingComponent var2 : this.settingComponentList) {
            var2.getAnimation().update(var2.getT3().getVisiblePredicate().getAsBoolean());
            var2.onValueChanged2();
         }
      }
   }

   private void updateText() {
      String var1 = this.getSettingsSignature();
      if (!var1.equals(this.text)) {
         this.rebuildSettings();
      }
   }

   private void updateAnimation() {
      if (this.time2 != 0L) {
         float var1 = (float)(System.currentTimeMillis() - this.time2) / TEXT_84;
         if (var1 >= 1.0F) {
            this.time2 = 0L;
         } else {
            float var2 = TEXT_85;
            float var3 = Math.clamp(var1 / var2, 0.0F, 1.0F);
            float var4 = var3;
            float var5 = TEXT_86;
            if (var1 > var2) {
               float var6 = Math.clamp((var1 - var2) / (1.0F - var2), 0.0F, 1.0F);
               var4 = 1.0F;
               var5 = TEXT_87 - var6;
            }

            var5 *= RenderContext.getValue() / TEXT_88;
            if (var5 > TEXT_89) {
               RenderContext.drawRoundedRect(this.value, this.value2, this.value3, this.value4, var4, var5, TEXT_90);
            }
         }
      }
   }

   private String getSettingsSignature() {
      StringBuilder var1 = new StringBuilder();

      for (Setting var3 : this.module.getSettings()) {
         var1.append(var3.getName()).append('\u0000').append(var3.getClass().getName()).append('\n');
      }

      return var1.toString();
   }

   @Generated
   public long getTime2() {
      return this.time2;
   }

   @Generated
   public CategoryAnimation getAnimation() {
      return this.animation;
   }
}
