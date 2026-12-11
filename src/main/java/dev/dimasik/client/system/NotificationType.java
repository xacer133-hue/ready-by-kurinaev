package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.ItemListSetting;

public enum NotificationType {
   ARMOR("Броня"),
   EFFECTS("Эффекты зелий"),
   SELF_USE("Мои предметы"),
   PLAYER_USE("Предметы игроков"),
   TNT("TNT рядом"),
   MODULES("Модули"),
   OTHER("Прочее");

   private final String text;

   NotificationType(String var3) {
      this.text = var3;
   }

   public boolean isEnabledFor(ItemListSetting var1) {
      return var1.isOptionEnabled(this.text);
   }

   public static ItemListSetting createSetting() {
      NotificationType[] var0 = values();
      ModuleOption[] var1 = new ModuleOption[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = new ModuleOption(var0[var2].text, true);
      }

      return new ItemListSetting("Типы уведомлений", var1);
   }
}
