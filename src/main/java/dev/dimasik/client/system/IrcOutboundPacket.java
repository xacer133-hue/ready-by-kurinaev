package dev.dimasik.client.system;

import lombok.Generated;

public abstract class IrcOutboundPacket {
   private final ThemeEntry themeEntry;

   public abstract void applyEmote();

   public IrcOutboundPacket(ThemeEntry var1) {
      this.themeEntry = new ThemeEntry("custom_" + var1.getText(), var1.getMessageVisibility(), var1.getText2());
   }

   @Generated
   public ThemeEntry getThemeEntry() {
      return this.themeEntry;
   }
}
