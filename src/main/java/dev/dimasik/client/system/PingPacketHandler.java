package dev.dimasik.client.system;

public class PingPacketHandler extends PacketHandler<PingPacket> {
   public void handleDebugMessage(PingPacket var1) {
      PacketSender.send(var1);
   }
}
