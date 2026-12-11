package dev.dimasik.client.system;

public class ClientUpdatePacket extends IrcPacket {
   @Override
   public void send() {
      new IrcChannelUpdater().handleDebugMessage(this);
   }

   public ClientUpdatePacket() {
      super(new PacketId("client_update", PacketScope.CLIENT));
   }
}
