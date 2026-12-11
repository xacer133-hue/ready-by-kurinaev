package dev.dimasik.client.system;

import lombok.Generated;

public abstract class ClientPacket extends IrcPacket {
   private EventMessageHandler eventMessageHandler;

   public ClientPacket register(EventMessageHandler var1) {
      IrcConnection.getIrcConnection().getManagerBundle().getPacketList().add(this);
      this.eventMessageHandler = var1;
      return this;
   }

   @Override
   public void send() {
   }

   @Generated
   public EventMessageHandler getEventMessageHandler() {
      return this.eventMessageHandler;
   }

   public ClientPacket(PacketId var1) {
      super(var1);
   }
}
