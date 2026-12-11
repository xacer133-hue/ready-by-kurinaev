package dev.dimasik.client.system;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.CorruptedFrameException;
import java.nio.charset.StandardCharsets;

public abstract class IrcPacket {
   protected final PacketId packetId;
   private final ByteBuf byteBuf = Unpooled.buffer(0, 1048576);

   public void writeBytes(byte[] var1) {
      this.byteBuf.writeInt(var1.length);
      this.byteBuf.writeBytes(var1);
   }

   public String getPayload() {
      return new String(this.readBytes(), StandardCharsets.UTF_8);
   }

   @Override
   public String toString() {
      return "Packet[name=" + this.packetId.getText() + ", bound=" + this.packetId.getPacketScope() + "]";
   }

   public abstract void send();

   public IrcPacket(PacketId var1) {
      this.packetId = var1;
   }

   public void setPayload(String var1) {
      this.writeBytes(var1.getBytes(StandardCharsets.UTF_8));
   }

   public PacketId getPacketId() {
      return this.packetId;
   }

   public byte[] readBytes() {
      if (this.byteBuf.readableBytes() < 4) {
         throw new CorruptedFrameException("Missing IRC packet field");
      } else {
         int var1 = this.byteBuf.readInt();
         if (var1 >= 0 && var1 <= this.byteBuf.readableBytes()) {
            byte[] var2 = new byte[var1];
            this.byteBuf.readBytes(var2);
            return var2;
         } else {
            throw new CorruptedFrameException("Invalid IRC packet field length");
         }
      }
   }

   public ByteBuf getByteBuf() {
      return this.byteBuf;
   }
}
