package dev.dimasik.client.system;

public class PartyUpdatePacket extends IrcPacket {
   @Override
   public void send() {
      new FriendListSync().handleDebugMessage(this);
   }

   public PartyUpdatePacket() {
      super(new PacketId("party_update", PacketScope.CLIENT));
   }
}
