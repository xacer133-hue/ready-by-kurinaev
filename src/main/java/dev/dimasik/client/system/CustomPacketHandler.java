package dev.dimasik.client.system;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class CustomPacketHandler extends SimpleChannelInboundHandler<IrcOutboundPacket> {
   protected void channelRead0(ChannelHandlerContext var1, IrcOutboundPacket var2) throws Exception {
      var2.applyEmote();
   }
}
