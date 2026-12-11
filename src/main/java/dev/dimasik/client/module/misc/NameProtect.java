package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.NameProtectFormatter;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.NameObfuscator;
import dev.dimasik.client.system.NameTagRenderEvent;
import dev.dimasik.client.system.RankRegistry;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ChatScreenCloseEvent;
import java.util.Objects;

public class NameProtect extends Module {
   private static final String PROTECTED = "Protected";
   private static final String DIMASIK = "dimasik";
   private final ModeSetting customName;
   private final MultiChoiceSetting donat;
   private final CheckboxSetting zamenyatKlan;
   private final ModeSetting klan;
   private final CheckboxSetting skrytGrif;
   private final CheckboxSetting skrytSsylki;
   private final CheckboxSetting polnyyKastom;
   private final EventListener<NameTagRenderEvent> eventListener;
   private final EventListener<ChatScreenCloseEvent> eventListener2;
   private static final String NAMEPROTECT = "NameProtect";
   private static final String SKRYVAET_VASH_NIK = "Скрывает ваш ник и ники друзей";
   private static final String CUSTOM_NAME = "Custom name";
   private static final String PROTECTED2 = "Protected";
   private static final String DONAT = "Донат";
   private static final String ZAMENYAT_KLAN = "Заменять клан";
   private static final String KLAN = "Клан";
   private static final String DIMASIK2 = "dimasik";
   private static final String SKRYT_GRIF = "Скрыть гриф";
   private static final String SKRYT_SSYLKI = "Скрыть ссылки";
   private static final String POLNYY_KASTOM = "Полный Кастом";
   private static final String DIMASIK3 = "dimasik";
   private static final String DIMASIK4 = "dimasik";
   private static final String PROTECTED3 = "Protected";
   private static final String PROTECTED4 = "Protected";
   private static final String DEFAULT = "Default";
   private static final String DEFAULT2 = "Default";

   public int applyRankColor(int var1) {
      return this.isActive() && RankRegistry.isValidRankId(var1) ? this.getRankChar() : var1;
   }

   public char getRankChar() {
      return RankRegistry.getSymbol(this.donat.getModuleOption().getText());
   }

   public boolean isFullCustom() {
      return this.polnyyKastom.getValue();
   }

   public boolean isActive() {
      return !this.donat.matchesOption(DEFAULT);
   }

   private static ModuleOption[] buildRankOptions() {
      String[] var0 = RankRegistry.getRanks();
      ModuleOption[] var1 = new ModuleOption[var0.length + 1];
      var1[0] = new ModuleOption(DEFAULT2);

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2 + 1] = new ModuleOption(var0[var2]);
      }

      return var1;
   }

   public String getClanName() {
      String var1 = this.klan.getValue();
      return var1 != null && !var1.isBlank() ? var1.trim() : DIMASIK3;
   }

   public String replaceRanks(String var1) {
      if (var1 != null && !var1.isEmpty() && this.isActive()) {
         char var2 = this.getRankChar();
         StringBuilder var3 = null;

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            if (RankRegistry.isValidRankId(var5)) {
               if (var3 == null) {
                  var3 = new StringBuilder(var1);
               }

               var3.setCharAt(var4, var2);
            }
         }

         return var3 == null ? var1 : var3.toString();
      } else {
         return var1;
      }
   }

   @Override
   public void onDisable() {
      NameObfuscator.refresh2();
   }

   public void setCustomName(String var1) {
      String var2 = Objects.requireNonNullElse(var1, "").trim();
      this.customName.setValue(var2.isEmpty() ? PROTECTED4 : var2);
      NameProtectFormatter.reset();
   }

   public String getProtectedName() {
      String var1 = this.customName.getValue();
      return var1 != null && !var1.isBlank() ? var1 : PROTECTED3;
   }

   public boolean isHideLinks() {
      return this.skrytSsylki.getValue();
   }

   public void setClan(String var1) {
      String var2 = Objects.requireNonNullElse(var1, "").trim();
      this.klan.setValue(var2.isEmpty() ? DIMASIK4 : var2);
   }

   public NameProtect() {
      super(NAMEPROTECT, SKRYVAET_VASH_NIK, Category.MISC);
      this.customName = new ModeSetting(CUSTOM_NAME, PROTECTED2);
      this.donat = new MultiChoiceSetting(DONAT, buildRankOptions());
      this.zamenyatKlan = new CheckboxSetting(ZAMENYAT_KLAN, false);
      this.klan = new ModeSetting(KLAN, DIMASIK2).visibleWhen(() -> this.zamenyatKlan.getValue());
      this.skrytGrif = new CheckboxSetting(SKRYT_GRIF, false);
      this.skrytSsylki = new CheckboxSetting(SKRYT_SSYLKI, false);
      this.polnyyKastom = new CheckboxSetting(POLNYY_KASTOM, false);
      this.eventListener = this::onNameTagRender;
      this.eventListener2 = var0 -> NameObfuscator.refresh2();
      this.addSettings(this.customName, this.donat, this.zamenyatKlan, this.klan, this.skrytGrif, this.skrytSsylki, this.polnyyKastom);
   }

   public boolean isHidingName() {
      return this.skrytGrif.getValue();
   }

   private void onNameTagRender(NameTagRenderEvent var1) {
      if (!var1.getEnabled()) {
         if (NameObfuscator.handleClick(var1.getValue(), var1.getValue2(), var1.getCount())) {
            var1.setEnabled(true);
         }
      }
   }

   public boolean shouldReplaceClan() {
      return this.zamenyatKlan.getValue();
   }
}
