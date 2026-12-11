package dev.dimasik.client.system;

public enum IrcFrameType {
   Handshake,
   Frame,
   Close,
   Ping,
   Pong;

   private static final IrcFrameType[] ircFrameTypes = values();

   public static IrcFrameType byId(int var0) {
      return ircFrameTypes[var0];
   }
}
