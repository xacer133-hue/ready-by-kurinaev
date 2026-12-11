package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.ItemListSetting;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;

public class ItemListComponent extends SettingComponent<ItemListSetting> {
   private static final int TEXT_110 = 5;
   private static final float TEXT_210 = 26.0F;
   private static final float TEXT_310 = 22.0F;
   private static final float TEXT_410 = 4.0F;
   private static final float TEXT_510 = 42.0F;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation2;
   private final IdentityHashMap<ModuleOption, CategoryAnimation> identityHashMap;
   private boolean enabled;
   private ModuleOption moduleOption;
   private float value5;
   private float value22;
   private boolean enabled2;
   private float value32;
   private static final float TEXT_6 = 24.0F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 14.0F;
   private static final float TEXT_9 = 26.0F;
   private static final float TEXT_10 = 26.0F;
   private static final float TEXT_11 = 50.0F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 4.0F;
   private static final float TEXT_14 = 26.0F;
   private static final float TEXT_15 = 4.0F;
   private static final float TEXT_16 = 1.25F;
   private static final float TEXT_17 = 4.0F;
   private static final float TEXT_18 = 26.0F;
   private static final float TEXT_19 = 24.0F;
   private static final float TEXT_20 = 5.0F;
   private static final float TEXT_21 = 100.0F;
   private static final float TEXT_22 = 100.0F;
   private static final float TEXT_23 = 6.0F;
   private static final String VYBRAT = "Выбрать";
   private static final float TEXT_24 = 92.0F;
   private static final float TEXT_25 = 5.0F;
   private static final float TEXT_26 = 22.0F;
   private static final float TEXT_27 = 5.0F;
   private static final float TEXT_28 = 16.0F;
   private static final float TEXT_29 = 16.0F;
   private static final String GUI_ARROW = "gui/arrow";
   private static final float TEXT_30 = 26.0F;
   private static final float TEXT_31 = 26.0F;
   private static final float TEXT_32 = 50.0F;
   private static final float TEXT_33 = 5.0F;
   private static final float TEXT_34 = 4.0F;
   private static final float TEXT_35 = 26.0F;
   private static final float TEXT_36 = 4.0F;
   private static final float TEXT_37 = 4.0F;
   private static final float TEXT_38 = 1.25F;
   private static final float TEXT_39 = 4.0F;
   private static final float TEXT_40 = 24.0F;
   private static final float TEXT_41 = 22.0F;
   private static final float TEXT_42 = 14.0F;
   private static final float TEXT_43 = 255.0F;
   private static final float TEXT_44 = 14.0F;
   private static final float TEXT_45 = 8.0F;
   private static final float TEXT_46 = 4.0F;
   private static final float TEXT_47 = 26.0F;
   private static final float TEXT_48 = 26.0F;
   private static final float TEXT_49 = 16.0F;
   private static final String R = "r";
   private static final float TEXT_50 = 11.0F;
   private static final float TEXT_51 = 4.0F;
   private static final float TEXT_52 = 6.0F;
   private static final float TEXT_53 = 255.0F;
   private static final float TEXT_54 = 12.0F;
   private static final float TEXT_55 = 4.0F;
   private static final float TEXT_56 = 0.85F;
   private static final float TEXT_57 = 4.0F;
   private static final float TEXT_58 = 4.0F;
   private static final float TEXT_59 = 5.0F;
   private static final float TEXT_60 = 100.0F;
   private static final double TEXT_61 = 100.0;
   private static final float TEXT_62 = 4.0F;
   private static final float TEXT_63 = 26.0F;
   private static final float TEXT_64 = 50.0F;
   private static final float TEXT_65 = 5.0F;
   private static final float TEXT_66 = 4.0F;
   private static final float TEXT_67 = 26.0F;
   private static final float TEXT_68 = 26.0F;
   private static final float TEXT_69 = 26.0F;
   private static final float TEXT_70 = 50.0F;
   private static final float TEXT_71 = 5.0F;
   private static final float TEXT_72 = 4.0F;
   private static final float TEXT_73 = 26.0F;
   private static final float TEXT_74 = 4.0F;
   private static final float TEXT_75 = 4.0F;
   private static final float TEXT_76 = 8.0F;
   private static final float TEXT_77 = 15.0F;
   private static final float TEXT_78 = 4.0F;
   private static final double TEXT_79 = 10.0;
   private static final float TEXT_80 = 4.0F;
   private static final float TEXT_81 = 26.0F;
   private static final String R2 = "r";
   private static final float TEXT_82 = 159.0F;
   private static final String TEXT_83 = "...";
   private static final long TEXT_84 = 280L;
   private static final long TEXT_85 = 3L;
   private static final String TEXT_86 = ".";
   private static final String SPC = "SPC";
   private static final String LSH = "LSH";
   private static final String RSH = "RSH";
   private static final String LCT = "LCT";
   private static final String RCT = "RCT";
   private static final String LAL = "LAL";
   private static final String RAL = "RAL";
   private static final String ENT = "ENT";
   private static final String TAB = "TAB";
   private static final String CAP = "CAP";
   private static final String UP = "UP";
   private static final String DN = "DN";
   private static final String LT = "LT";
   private static final String RT = "RT";
   private static final String DEL = "DEL";
   private static final String BS = "BS";
   private static final float TEXT_87 = 15.0F;
   private static final float TEXT_88 = 3.5F;
   private static final float TEXT_89 = 3.5F;
   private static final float TEXT_90 = 255.0F;
   private static final float TEXT_91 = 0.9F;
   private static final float TEXT_92 = 0.7F;
   private static final float TEXT_93 = 22.0F;
   private static final float TEXT_94 = 7.0F;

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_60, this.value2, TEXT_61, this.value4)) {
         this.enabled = !this.enabled;
         ClientSounds.playSound(this.enabled ? ClientSounds.ClientSoundEntry.PICKER_OPEN : ClientSounds.ClientSoundEntry.PICKER_CLOSE);
         if (!this.enabled) {
            this.enabled2 = false;
         }
      } else if (this.enabled) {
         List var4 = this.getEnabledOptions();
         if (var4.isEmpty()) {
            this.enabled = false;
         } else {
            float var5 = this.getListHeight(var4);
            int var6 = Math.min(5, var4.size());
            float var7 = TEXT_62 + var6 * TEXT_63;
            float var8 = this.clampToViewport(this.value + this.value3 - TEXT_64, var5);
            float var9 = this.clampScroll(this.value2 + this.value4 + TEXT_65, TEXT_66 + Math.min(5, var4.size()) * TEXT_67);
            if (!WorldToScreen.isPointInRect(var1, var2, var8, var9, var5, var7)) {
               this.enabled = false;
               this.moduleOption = null;
               this.enabled2 = false;
            }
         }
      }
   }

   private float computeScaled(float var1, float var2) {
      return Math.max(TEXT_93, var1 * var1 / var2);
   }

   private void renderScrollbar(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 + var2 - TEXT_87;
      float var8 = this.computeScaled(var4, var5);
      float var9 = var4 - var8;
      float var10 = var3 + var9 * (this.value5 / var6) - 1.0F;
      RenderContext.drawRoundedRect(var7, var3, TEXT_88, var4, 1.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      RenderContext.drawRoundedRect(
         var7,
         var10,
         TEXT_89,
         var8,
         1.0F,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.SCROLL),
            ThemeManager.getAlpha(ThemeColor.SCROLL) / TEXT_90 * (this.enabled2 ? TEXT_91 : TEXT_92)
         )
      );
   }

   @Override
   public void render(float var1, float var2, float var3) {
      List var4 = this.getEnabledOptions();
      if (var4.isEmpty()) {
         this.value5 = 0.0F;
         this.value22 = 0.0F;
         this.animation2.snapTo(0.0F);
         this.enabled2 = false;
      } else {
         float var5 = this.getListHeight(var4);
         int var6 = Math.min(5, var4.size());
         float var7 = var6 * TEXT_30;
         float var8 = var4.size() * TEXT_31;
         float var9 = Math.max(0.0F, var8 - var7);
         this.value22 = Math.clamp(this.value22, 0.0F, var9);
         this.animation2.setTargetValue(this.value22);
         this.value5 = this.animation2.getValue();
         float var10 = this.clampToViewport(this.value + this.value3 - TEXT_32, var5);
         float var11 = this.clampScroll(this.value2 + this.value4 + TEXT_33, TEXT_34 + Math.min(5, var4.size()) * TEXT_35);
         float var12 = var11 + TEXT_36;
         float var13 = TEXT_37 + var7;
         if (this.enabled2 && var9 > 0.0F) {
            this.updateScroll(var2, var12, var7, var8, var9);
         }

         if (var9 <= 0.0F) {
            this.value5 = 0.0F;
            this.value22 = 0.0F;
            this.animation2.snapTo(0.0F);
            this.enabled2 = false;
         }

         float var14 = Math.max(1.0F, TEXT_38 * (1.0F - this.animation3.getValue() / TEXT_39));
         float var15 = RenderContext.getValue();
         WorldToScreen.renderQuad(var10, var11, var5, var13, var14);
         RenderContext.setValue(var15 * this.animation3.getValue());
         RenderContext.drawRoundedRect5(var10, var11, var5, var13, TEXT_40, ThemeManager.getThemeColor2(ThemeColor.SHADOW));
         RenderContext.drawRoundedRectColored(var10, var11, var5, var13, TEXT_41, TEXT_42, ColorHelper.packArgb(255, 255, 255, TEXT_43 * this.animation3.getValue()));
         RenderContext.drawRoundedRect(var10, var11, var5, var13, 1.0F, TEXT_44, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
         boolean var16 = var9 > 0.0F;
         float var17 = var5 - TEXT_45 - (var16 ? 8 : 0);
         RenderContext.pushClipRect(var10 + TEXT_46, var12, var17, var7);

         for (int var18 = 0; var18 < var4.size(); var18++) {
            ModuleOption var19 = (ModuleOption)var4.get(var18);
            float var20 = var12 + var18 * TEXT_47 - this.value5;
            if (!(var20 + TEXT_48 < var12) && !(var20 > var12 + var7)) {
               CategoryAnimation var21 = this.identityHashMap
                  .computeIfAbsent(var19, var0 -> new CategoryAnimation(0.0F, TEXT_94, EasingCurves.doubleTransform7));
               var21.setTargetValue(var19.getEnabled() ? 1.0F : 0.0F);
               float var22 = var21.getValue();
               int var23 = ColorHelper.lerpColor(
                  ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var22
               );
               float var24 = TEXT_49 * var22;
               RenderContext.drawText(
                  Fonts.getIconFontPacket(),
                  R,
                  var10 + TEXT_50 + TEXT_51 * (1.0F - var22),
                  var20 + TEXT_52,
                  11,
                  ColorHelper.withAlpha(
                     ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
                     ThemeManager.getAlpha(ThemeColor.ACTIVE_TEXT) / TEXT_53 * var22
                  )
               );
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(), Translator.translate(var19.getText()), var10 + TEXT_54 + var24, var20 + TEXT_55, 11, var23
               );
               String var25 = var19 == this.moduleOption ? this.getLoadingDots() : this.getKeyName(var19.getKeyBind().getKey());
               float var26 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var25, 10);
               int var27 = BindManager.getBindColor(
                  var19.getKeyBind().getKey(),
                  var19 == this.moduleOption,
                  ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), TEXT_56),
                  ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
                  this.t3
               );
               RenderContext.drawText(Fonts.getMediumFontPacket(), var25, var10 + TEXT_57 + var17 - var26 - TEXT_58, var20 + TEXT_59, 10, var27);
            }
         }

         RenderContext.popState();
         RenderContext.setValue(var15);
         WorldToScreen.project(var10, var11, var5, var13, var14);
      }
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   @Override
   public boolean mouseClicked3(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      List var4 = this.getEnabledOptions();
      if (var4.isEmpty()) {
         return false;
      }

      float var5 = this.getListHeight(var4);
      int var6 = Math.min(5, var4.size());
      float var7 = var6 * TEXT_68;
      float var8 = var4.size() * TEXT_69;
      float var9 = Math.max(0.0F, var8 - var7);
      this.value5 = Math.clamp(this.value5, 0.0F, var9);
      float var10 = this.clampToViewport(this.value + this.value3 - TEXT_70, var5);
      float var11 = this.clampScroll(this.value2 + this.value4 + TEXT_71, TEXT_72 + Math.min(5, var4.size()) * TEXT_73);
      float var12 = var11 + TEXT_74;
      float var13 = TEXT_75 + var7;
      boolean var14 = var9 > 0.0F;
      float var15 = var5 - TEXT_76 - (var14 ? 8 : 0);
      if (this.moduleOption != null) {
         if (var3 != 0) {
            this.moduleOption.getKeyBind().setKey(var3);
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_SET);
            BindManager.notifyConflict(var3);
            this.moduleOption = null;
            this.saveConfig();
         }

         return true;
      } else {
         if (var3 == 0 && var14) {
            float var16 = var10 + var5 - TEXT_77;
            if (WorldToScreen.isPointInRect(var1, var2, var16 - TEXT_78, var12, TEXT_79, var7)) {
               this.handleDrag(var2, var12, var7, var8, var9);
               return true;
            }
         }

         if (WorldToScreen.isPointInRect(var1, var2, var10 + TEXT_80, var12, var15, var7)) {
            float var19 = var2 - var12 + this.value5;
            int var17 = (int)(var19 / TEXT_81);
            if (var17 >= 0 && var17 < var4.size()) {
               ModuleOption var18 = (ModuleOption)var4.get(var17);
               if (var3 == 1) {
                  this.moduleOption = var18;
                  ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_START);
               } else if (var3 == 0) {
                  var18.setEnabled(!var18.getEnabled());
                  ClientSounds.playSound(var18.getEnabled() ? ClientSounds.ClientSoundEntry.MULTI_ON : ClientSounds.ClientSoundEntry.MULTI_OFF);
               }
            }

            return true;
         } else {
            return var3 == 0 && WorldToScreen.isPointInRect(var1, var2, var10, var11, var5, var13);
         }
      }
   }

   @Override
   public boolean getEnabled() {
      return this.moduleOption != null;
   }

   @Override
   public boolean mouseClicked2(float var1, float var2, double var3) {
      if (!this.enabled) {
         return false;
      }

      List var5 = this.getEnabledOptions();
      float var6 = this.getListHeight(var5);
      int var7 = Math.min(5, var5.size());
      float var8 = var7 * TEXT_9;
      float var9 = var5.size() * TEXT_10;
      float var10 = var9 - var8;
      float var11 = this.clampToViewport(this.value + this.value3 - TEXT_11, var6);
      float var12 = this.clampScroll(this.value2 + this.value4 + TEXT_12, TEXT_13 + Math.min(5, var5.size()) * TEXT_14);
      float var13 = TEXT_15 + var8;
      float var14 = Math.max(1.0F, TEXT_16 * (1.0F - this.animation3.getValue() / TEXT_17));
      float var15 = var11 + var6 / 2.0F;
      float var16 = var12 + var13 / 2.0F;
      float var17 = var15 + (var1 - var15) / var14;
      float var18 = var16 + (var2 - var16) / var14;
      if (!WorldToScreen.isPointInRect(var17, var18, var11, var12, var6, var13)) {
         return false;
      }

      float var19 = this.value22;
      this.value22 = this.value22 - (float)var3 * TEXT_18;
      this.value22 = Math.clamp(this.value22, 0.0F, var10);
      if (var19 != this.value22) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
      }

      return true;
   }

   private void updateScroll(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.computeScaled(var3, var4);
      float var7 = var3 - var6;
      if (!(var7 <= 0.0F) && !(var5 <= 0.0F)) {
         float var8 = var1 - this.value32;
         float var9 = Math.clamp((var8 - var2) / var7, 0.0F, 1.0F);
         this.value5 = var9 * var5;
         this.value22 = this.value5;
         this.animation2.snapTo(this.value5);
      } else {
         this.value5 = 0.0F;
      }
   }

   @Override
   public void onMouseReleased(float var1, float var2, int var3) {
      if (var3 == 0) {
         this.enabled2 = false;
      }
   }

   public ItemListComponent(ItemListSetting var1) {
      super(var1, TEXT_6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_7);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_8, EasingCurves.doubleTransform6);
      this.identityHashMap = new IdentityHashMap<>();
   }

   @Override
   public void onValueChanged2() {
      for (ModuleOption var2 : this.t3.getValue()) {
         var2.getAnimation2().update(var2.getBooleanSupplier().getAsBoolean());
         var2.getAnimation().setTargetValue(var2.getEnabled() ? 1.0F : 0.0F);
      }
   }

   @Override
   public void setEnabled() {
      this.enabled = false;
      this.moduleOption = null;
      this.enabled2 = false;
   }

   private String getLoadingDots() {
      int var1 = (int)(System.currentTimeMillis() / TEXT_84 % TEXT_85) + 1;
      return TEXT_86.repeat(var1);
   }

   private String getKeyName(int var1) {
      if (var1 < 0) {
         return "";
      }

      if (var1 >= 0 && var1 <= 7) {
         return var1 + 1 + "";
      }

      return switch (var1) {
         case 32 -> SPC;
         case 257 -> ENT;
         case 258 -> TAB;
         case 259 -> BS;
         case 261 -> DEL;
         case 262 -> RT;
         case 263 -> LT;
         case 264 -> DN;
         case 265 -> UP;
         case 280 -> CAP;
         case 340 -> LSH;
         case 341 -> LCT;
         case 342 -> LAL;
         case 344 -> RSH;
         case 345 -> RCT;
         case 346 -> RAL;
         default -> {
            String var2 = KeyNames.getKeyName(var1);
            yield var2.isEmpty() ? var1 + "" : var2.toUpperCase(Locale.ROOT);
         }
      };
   }

   private float getListHeight(List<ModuleOption> var1) {
      boolean var2 = var1.size() > 5;
      float var3 = RenderContext.measureTextWidth(Fonts.getIconFontPacket(), R2, 11);
      float var4 = TEXT_82;

      for (ModuleOption var6 : var1) {
         String var7 = var6 == this.moduleOption ? TEXT_83 : this.getKeyName(var6.getKeyBind().getKey());
         float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var7, 10);
         var4 = Math.max(
            var4,
            RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), Translator.translate(var6.getText()), 11) + var3 + var8 + (var2 ? 56 : 48)
         );
      }

      return var4;
   }

   private List<ModuleOption> getEnabledOptions() {
      return this.t3.getValue().stream().filter(var0 -> var0.getBooleanSupplier().getAsBoolean()).toList();
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.value4 = TEXT_19;
      this.animation3.setTargetValue(this.enabled ? 1.0F : 0.0F);
      int var4 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT),
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
         this.animation3.getValue()
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.t3.getName()),
         this.value,
         this.value2 + TEXT_20,
         13,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      RenderContext.drawRoundedRect(
         this.value + this.value3 - TEXT_21, this.value2, TEXT_22, this.value4, 1.0F, TEXT_23, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), Translator.translate(VYBRAT), this.value + this.value3 - TEXT_24, this.value2 + TEXT_25, 11, var4
      );
      RenderContext.drawTexturedRect(
         this.value + this.value3 - TEXT_26, this.value2 + TEXT_27, TEXT_28, TEXT_29, 0.0F, var4, IdentifierFactory.getImageIdentifier(GUI_ARROW)
      );
   }

   @Override
   public void handleKeyInput(int var1) {
      if (this.moduleOption != null) {
         if (var1 == 256) {
            this.moduleOption = null;
         } else if (var1 != 261 && var1 != 259) {
            this.moduleOption.getKeyBind().setKey(var1);
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_SET);
            BindManager.notifyConflict(var1);
            this.moduleOption = null;
            this.saveConfig();
         } else {
            this.moduleOption.getKeyBind().setKey(-1);
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_RESET);
            this.moduleOption = null;
            this.saveConfig();
         }
      }
   }

   private void handleDrag(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.computeScaled(var3, var4);
      float var7 = var3 - var6;
      float var8 = var5 <= 0.0F ? 0.0F : this.value5 / var5;
      float var9 = var2 + var7 * var8;
      if (var1 >= var9 && var1 <= var9 + var6) {
         this.value32 = var1 - var9;
      } else {
         this.value32 = var6 / 2.0F;
      }

      this.enabled2 = true;
      this.updateScroll(var1, var2, var3, var4, var5);
   }
}
