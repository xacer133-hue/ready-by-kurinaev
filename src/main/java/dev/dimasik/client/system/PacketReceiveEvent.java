package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.network.protocol.Packet;

public class PacketReceiveEvent extends CancellableEvent implements EventMarker {
   private final Packet<?> packet;

   @Generated
   public Packet<?> getPacket() {
      return this.packet;
   }

   @Generated
   public PacketReceiveEvent(Packet<?> var1) {
      this.packet = var1;
   }
}
