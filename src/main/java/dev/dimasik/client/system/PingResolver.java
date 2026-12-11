package dev.dimasik.client.system;

import java.util.UUID;
import lombok.Generated;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

public final class PingResolver implements MinecraftAccess {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static int getPing(UUID var0) {
      ClientPacketListener var1 = mc.getConnection();
      if (var1 == null) {
         return -1;
      }

      PlayerInfo var2 = var1.getPlayerInfo(var0);
      return var2 == null ? -1 : var2.getLatency();
   }

   @Generated
   private PingResolver() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }
}
