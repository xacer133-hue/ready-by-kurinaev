package dev.dimasik.client.system;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class MainPacketHandler extends SimpleChannelInboundHandler<IrcPacket> {
   protected void channelRead0(ChannelHandlerContext var1, IrcPacket var2) throws Exception {
      if (var2.getPacketId().getPacketScope().equals(PacketScope.BOTH) || var2.getPacketId().getPacketScope().equals(PacketScope.CLIENT)) {
         var2.send();
         if (var2 instanceof ClientPacket var3) {
            for (ClientPacket var5 : IrcConnection.getIrcConnection().getManagerBundle().getPacketList()) {
               if (var3.getPacketId().equals(var5.getPacketId())) {
                  var5.getEventMessageHandler().handle(var3.getPacketId().getText2());
                  IrcConnection.getIrcConnection().getManagerBundle().getPacketList().remove(var5);
               }
            }
         }
      }
   }
}
