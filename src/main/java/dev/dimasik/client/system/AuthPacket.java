package dev.dimasik.client.system;

public class AuthPacket extends IrcPacket {
   public AuthPacket(String var1) {
      super(new PacketId("auth", PacketScope.BOTH, var1));
   }

   @Override
   public void send() {
      new SignedDataHandler().handleDebugMessage(this);
   }
}
