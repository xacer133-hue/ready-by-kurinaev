package dev.dimasik.client.system;

import lombok.Generated;

public class OutgoingPacket implements MinecraftAccess, GuiRenderable {
   private final BitmapFont bitmapFont;

   public OutgoingPacket(String var1, String var2) {
      this.bitmapFont = BitmapFont.createBuilder().setText(var2).setTexture(var1).withTexture(var2).load();
   }

   public OutgoingPacket(String var1) {
      this(var1, var1);
   }

   @Generated
   public BitmapFont getBitmapFont() {
      return this.bitmapFont;
   }
}
