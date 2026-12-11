package dev.dimasik.client.system;

public class MessageCommand extends ClientPacket implements Configurable {
   @Override
   public void send() {
      new MessagePacketListener().handleDebugMessage(this);
   }

   public MessageCommand(String var1) {
      super(new PacketId("message", PacketScope.BOTH, var1));
   }
}
