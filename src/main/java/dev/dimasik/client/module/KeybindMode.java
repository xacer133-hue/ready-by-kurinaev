package dev.dimasik.client.module;

import lombok.Generated;

public enum KeybindMode {
   TOGGLE("Toggle"),
   HOLD("Hold");

   private final String text;

   public static KeybindMode fromName(String var0) {
      return var0.equals("Hold") ? HOLD : TOGGLE;
   }

   @Generated
   public String getName() {
      return this.text;
   }

   @Generated
   KeybindMode(String var3) {
      this.text = var3;
   }
}
