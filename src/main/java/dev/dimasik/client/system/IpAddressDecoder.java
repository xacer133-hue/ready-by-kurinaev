package dev.dimasik.client.system;

import java.io.IOException;
import java.util.LinkedHashSet;

public final class IpAddressDecoder {
   private static final long TEXT_1 = 12L;
   private static final String TEXT_2 = ", ";

   private static boolean isPublicAddress(int var0, int var1, int var2) {
      return var0 != 0
         && var0 != 10
         && var0 != 127
         && var0 < 224
         && (var0 != 100 || var1 < 64 || var1 > 127)
         && (var0 != 169 || var1 != 254)
         && (var0 != 172 || var1 < 16 || var1 > 31)
         && (var0 != 192 || var1 != 168 && (var1 != 0 || var2 != 0 && var2 != 2) && (var1 != 88 || var2 != 99))
         && (var0 != 198 || var1 != 18 && var1 != 19 && (var1 != 51 || var2 != 100))
         && (var0 != 203 || var1 != 0 || var2 != 113);
   }

   private IpAddressDecoder() {
   }

   public static String decode(byte[] var0) throws IOException {
      RelayProtocol.decodePeerToken(var0);
      RelayProtocol.RelayPacketReader var1 = new RelayProtocol.RelayPacketReader(var0);
      var1.readBytes(TEXT_1);
      long var2 = var1.readInt32();
      LinkedHashSet var4 = new LinkedHashSet();

      for (long var5 = 0L; var5 < var2; var5++) {
         int var7 = var1.readUnsignedByte();
         int var8 = var1.readUnsignedByte();
         int var9 = var1.readUnsignedByte();
         int var10 = var1.readUnsignedByte();
         int var11 = var1.readUnsignedByte();
         int var12 = var1.readUnsignedShort();
         if ((var7 == 1 || var7 == 2) && var12 != 0 && isPublicAddress(var8, var9, var10)) {
            var4.add("" + var8 + var9 + var10 + var11);
         }
      }

      return var4.isEmpty() ? null : String.join(TEXT_2, var4);
   }
}
