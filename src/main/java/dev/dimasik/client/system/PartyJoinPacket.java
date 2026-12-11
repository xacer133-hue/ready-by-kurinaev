package dev.dimasik.client.system;

public class PartyJoinPacket extends IrcPacket {
   @Override
   public void send() {
   }

   public PartyJoinPacket(String var1) {
      super(new PacketId("party_join", PacketScope.SERVER, var1));
   }
}
