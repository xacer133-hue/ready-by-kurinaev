package dev.dimasik.client.system;

import lombok.Generated;

public final class PacketSender {
   @Generated
   private PacketSender() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void send(Object var0) {
      if (!(var0 instanceof IrcPacket) && !(var0 instanceof IrcOutboundPacket)) {
         System.out.println("Cannot send not packet!");
      } else {
         IrcConnection.getIrcConnection().getConnectionHolder().getChannel().writeAndFlush(var0);
      }
   }
}
