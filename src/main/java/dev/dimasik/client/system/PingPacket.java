package dev.dimasik.client.system;

public class PingPacket extends IrcPacket {
   @Override
   public void send() {
      new PingPacketHandler().handleDebugMessage(this);
   }

   public PingPacket() {
      super(new PacketId("ping", PacketScope.BOTH));
   }
}
