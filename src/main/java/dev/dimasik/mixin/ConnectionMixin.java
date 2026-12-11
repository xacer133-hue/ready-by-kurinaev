package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.PacketSendEvent;
import dev.dimasik.client.system.PacketEvent;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Connection.class)
public class ConnectionMixin {
   @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void onSend(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3, CallbackInfo var4) {
      boolean var5 = PacketQueue.getPacketList().remove(var1);
      Minecraft var6 = Minecraft.getInstance();
      if (var6.player != null && var6.getConnection() != null) {
         if (!var5) {
            PacketSendEvent var7 = new PacketSendEvent(var1);
            DimasikClient.getDimasikClient().getEventBus().post(var7);
            if (var7.getEnabled()) {
               var4.cancel();
               return;
            }
         }

         DimasikClient.getDimasikClient().getEventBus().post(new PacketEvent(var1));
      }
   }

   @Inject(
      method = "channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/network/Connection;packetListener:Lnet/minecraft/network/PacketListener;", opcode = 180),
      cancellable = true
   )
   private void onReceive(ChannelHandlerContext var1, Packet<?> var2, CallbackInfo var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var4.player != null && var4.getConnection() != null) {
         PacketReceiveEvent var5 = new PacketReceiveEvent(var2);
         DimasikClient.getDimasikClient().getEventBus().post(var5);
         if (var5.getEnabled()) {
            var3.cancel();
         }
      }
   }
}
