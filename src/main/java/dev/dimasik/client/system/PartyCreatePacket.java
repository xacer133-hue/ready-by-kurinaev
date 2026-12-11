package dev.dimasik.client.system;

public class PartyCreatePacket extends IrcPacket {
   @Override
   public void send() {
   }

   public PartyCreatePacket(String var1) {
      super(new PacketId("party_create", PacketScope.SERVER, var1));
   }
}
