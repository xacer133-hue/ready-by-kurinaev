package dev.dimasik.client.system;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.CorruptedFrameException;
import java.nio.charset.StandardCharsets;

public final class IrcPacketCodec {
   public static ByteBuf encode(Object var0, ByteBufAllocator var1) {
      ByteBuf var2 = var1.buffer();

      try {
         if (var0 instanceof IrcPacket var4) {
            writeString(var2, var4.getPacketId().getText());
            writeString(var2, var4.getPacketId().getPacketScope().getText());
            writeString(var2, var4.getPacketId().getText2());
            ByteBuf var5 = var4.getByteBuf();
            var2.writeInt(var5.readableBytes());
            var2.writeBytes(var5);
            var5.clear();
         } else {
            if (!(var0 instanceof IrcOutboundPacket var3)) {
               throw new IllegalArgumentException("Unsupported IRC packet");
            }

            writeString(var2, var3.getThemeEntry().getText());
            writeString(var2, var3.getThemeEntry().getMessageVisibility().getText());
            writeString(var2, var3.getThemeEntry().getText2());
         }

         return var2;
      } catch (Throwable var6) {
         var2.release();
         throw var6;
      }
   }

   public static Object decode(ByteBuf var0) {
      String var1 = readString(var0);
      String var2 = readString(var0);
      String var3 = readString(var0);
      IrcConnection var4 = IrcConnection.getIrcConnection();
      if (var4 == null) {
         return null;
      }

      if (var1.startsWith("custom_")) {
         MessageVisibility var5 = MessageVisibility.fromName(var2);
         if (var5 == null) {
            return null;
         }

         for (IrcOutboundPacket var7 : var4.getManagerBundle().getCustomPacketList()) {
            if (var7.getThemeEntry().getText().equals(var1) && var7.getThemeEntry().getMessageVisibility() == var5) {
               var7.getThemeEntry().setText2(var3);
               return var7;
            }
         }
      } else {
         int var8 = readLength(var0);

         for (IrcPacket var10 : var4.getManagerBundle().getIrcPacketRegistry()) {
            if (var10.getPacketId().getText().equals(var1) && var10.getPacketId().getPacketScope().getText().equals(var2)) {
               var10.getPacketId().setText2(var3);
               var10.getByteBuf().clear().writeBytes(var0, var8);
               return var10;
            }
         }
      }

      return null;
   }

   private static int readLength(ByteBuf var0) {
      if (var0.readableBytes() < 4) {
         throw new CorruptedFrameException("Missing IRC field length");
      } else {
         int var1 = var0.readInt();
         if (var1 >= 0 && var1 <= var0.readableBytes() && var1 <= 1048576) {
            return var1;
         } else {
            throw new CorruptedFrameException("Invalid IRC field length");
         }
      }
   }

   private static String readString(ByteBuf var0) {
      return var0.readCharSequence(readLength(var0), StandardCharsets.UTF_8).toString();
   }

   private static void writeString(ByteBuf var0, String var1) {
      byte[] var2 = var1.getBytes(StandardCharsets.UTF_8);
      var0.writeInt(var2.length);
      var0.writeBytes(var2);
   }

   private IrcPacketCodec() {
   }
}
