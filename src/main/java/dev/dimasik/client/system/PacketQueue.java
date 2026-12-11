package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.protocol.Packet;

public final class PacketQueue implements MinecraftAccess {
   private static final List<Packet<?>> packetList = new ArrayList<>();
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private PacketQueue() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void sendPacket2(Packet<?> var0) {
      packetList.add(var0);
      mc.getConnection().send(var0);
   }

   @Generated
   public static List<Packet<?>> getPacketList() {
      return packetList;
   }

   public static void sendPacket(Packet<?> var0) {
      mc.getConnection().send(var0);
   }
}
