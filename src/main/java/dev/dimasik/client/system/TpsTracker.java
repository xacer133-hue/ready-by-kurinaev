package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.util.Mth;

public class TpsTracker extends ClientListener {
   private static float value = 0.0F;
   public long time;
   private static float value2 = TpsTracker.TEXT_2;
   private final EventListener<PacketReceiveEvent> eventListener = this::handlePacket;
   private static final float TEXT_1 = 20.0F;
   private static final float value3 = 1.0E9F;
   private static final float TEXT_2 = 20.0F;

   @Generated
   public static float getValue2() {
      return value2;
   }

   @Generated
   public static float getValue() {
      return value;
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSetTimePacket) {
         this.update();
      }
   }

   private void update() {
      long var1 = System.nanoTime() - this.time;
      float var3 = TEXT_1;
      float var4 = var3 * (value3 / (float)var1);
      float var5 = Mth.clamp(var4, 0.0F, var3);
      value2 = Math.round(var5 * 2.0F) / 2.0F;
      value = var5 - var3;
      this.time = System.nanoTime();
   }
}
