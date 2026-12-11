package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.ItemListSetting;
import lombok.Generated;

public enum WatermarkElement {
   CLIENT("Клиент", true),
   USERNAME("Ник", true),
   FPS("FPS", true),
   PING("Пинг", true),
   CFG("Конфиг", false),
   SERVER_IP("Айпи сервера", false),
   LOSS("MS Loss", false),
   USEMEMORY("Используемая память", false),
   TPS("ТПС", false),
   GPU("GPU", false),
   TIME("Время", false),
   BRAND("Версия клиента", false);

   private final String text;
   private final boolean enabled;

   public boolean isElementEnabled(ItemListSetting var1) {
      return var1.isOptionEnabled(this.text);
   }

   public static ItemListSetting createSetting() {
      ModuleOption[] var0 = new ModuleOption[values().length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = new ModuleOption(values()[var1].text, values()[var1].enabled);
      }

      return new ItemListSetting("Элементы WaterMark", var0);
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   @Generated
   WatermarkElement(String var3, boolean var4) {
      this.text = var3;
      this.enabled = var4;
   }
}
