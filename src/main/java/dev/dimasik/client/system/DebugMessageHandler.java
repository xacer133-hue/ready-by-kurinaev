package dev.dimasik.client.system;

public class DebugMessageHandler extends PacketHandler<DebugMessageEvent> {
   public void handleDebugMessage(DebugMessageEvent var1) {
      String[] var2 = var1.getPacketId().getText2().split(":");
      var1.dispatchEvent(var2[0], IrcConnection.getIrcConnection().getManagerBundle().getLanguageFileLoader().getMap().getOrDefault(var2[1], var2[1]));
   }
}
