package dev.dimasik.client.system;

public class PartyLeavePacket extends IrcPacket {
   public PartyLeavePacket() {
      super(new PacketId("party_leave", PacketScope.SERVER));
   }

   @Override
   public void send() {
   }
}
