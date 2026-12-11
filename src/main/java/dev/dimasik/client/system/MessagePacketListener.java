package dev.dimasik.client.system;

public class MessagePacketListener extends PacketHandler<MessageCommand> {
   public void handleDebugMessage(MessageCommand var1) {
      String var2 = var1.getPayload();
      String var3 = var1.getPayload();
      var1.dispatchEvent(var2, var3, var1.getPacketId().getText2());
   }
}
