package dev.dimasik.client.system;

public class EncryptionPacket extends IrcPacket {
   public EncryptionPacket() {
      super(new PacketId("encryption", PacketScope.CLIENT, ""));
   }

   @Override
   public void send() {
      new EncryptionHandler().handleDebugMessage(this);
   }
}
