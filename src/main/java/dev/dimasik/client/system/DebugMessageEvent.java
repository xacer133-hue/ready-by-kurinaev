package dev.dimasik.client.system;

public class DebugMessageEvent extends ClientPacket implements Configurable {
   public DebugMessageEvent() {
      super(new PacketId("debug_message", PacketScope.CLIENT));
   }

   @Override
   public void send() {
      new DebugMessageHandler().handleDebugMessage(this);
   }
}
