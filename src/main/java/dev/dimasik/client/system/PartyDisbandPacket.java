package dev.dimasik.client.system;

public class PartyDisbandPacket extends IrcPacket {
   @Override
   public void send() {
   }

   public PartyDisbandPacket() {
      super(new PacketId("party_disband", PacketScope.SERVER));
   }
}
