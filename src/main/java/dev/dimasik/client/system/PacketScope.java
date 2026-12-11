package dev.dimasik.client.system;

import lombok.Generated;

public enum PacketScope {
   CLIENT("cli"),
   SERVER("srv"),
   BOTH("both");

   private final String text;

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   PacketScope(String var3) {
      this.text = var3;
   }
}
