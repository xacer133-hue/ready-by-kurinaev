package dev.dimasik.client.system;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.phys.Vec3;

public final class PacketSanitizer extends ClientListener {
   private static final double amount = 1.0E9;
   private static final double TEXT_1 = 1000000.0;
   private static final int TEXT_2 = 100000;
   private static final int TEXT_3 = 1000000;
   private final EventListener<PacketReceiveEvent> eventListener = this::onPacket;
   private static final double amount2 = 1.0E9;
   private static final double amount3 = 1.0E9;
   private static final int TEXT_4 = 1000000;
   private static final double amount4 = 1.0E9;
   private static final double amount5 = 1.0E9;
   private static final double amount6 = 1.0E9;
   private static final double amount7 = 1.0E9;
   private static final double amount8 = 1.0E9;
   private static final double amount9 = 1.0E9;
   private static final double amount10 = 1.0E9;
   private static final int TEXT_5 = 100000;
   private static final double amount11 = 1.0E9;
   private static final double TEXT_6 = 1000000.0;
   private static final double TEXT_7 = 1000000.0;
   private static final double amount12 = 1.0E9;

   private void onPacket(PacketReceiveEvent var1) {
      if (mc.player != null && mc.level != null) {
         Packet var2 = var1.getPacket();
         if (var2 instanceof ClientboundExplodePacket var8) {
            if (this.isOutOfBounds(var8.center(), amount2)
               || this.isInvalidDouble(var8.radius(), amount3)
               || var8.blockCount() < 0
               || var8.blockCount() > TEXT_4
               || var8.playerKnockback().filter(var1x -> this.isOutOfBounds(var1x, amount12)).isPresent()) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundLevelParticlesPacket var7) {
            if (this.isInvalidDouble(var7.getX(), amount4)
               || this.isInvalidDouble(var7.getY(), amount5)
               || this.isInvalidDouble(var7.getZ(), amount6)
               || this.isInvalidDouble(var7.getXDist(), amount7)
               || this.isInvalidDouble(var7.getYDist(), amount8)
               || this.isInvalidDouble(var7.getZDist(), amount9)
               || this.isInvalidDouble(var7.getMaxSpeed(), amount10)
               || var7.getCount() < 0
               || var7.getCount() > TEXT_5) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundPlayerPositionPacket var6) {
            if (this.isWithinThreshold(var6.change(), amount11)) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundGameEventPacket var5) {
            if (var5.getEvent() == ClientboundGameEventPacket.DEMO_EVENT) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundTeleportEntityPacket var4) {
            if (this.isWithinThreshold(var4.change(), TEXT_6)) {
               var1.setEnabled(true);
            }
         } else {
            if (var2 instanceof ClientboundEntityPositionSyncPacket var3 && this.isWithinThreshold(var3.values(), TEXT_7)) {
               var1.setEnabled(true);
            }
         }
      }
   }

   private boolean isInvalidDouble(double var1, double var3) {
      return !Double.isFinite(var1) || Math.abs(var1) > var3;
   }

   private boolean isWithinThreshold(PositionMoveRotation var1, double var2) {
      return var1 == null
         || this.isOutOfBounds(var1.position(), var2)
         || this.isOutOfBounds(var1.deltaMovement(), var2)
         || this.isInvalidDouble(var1.yRot(), var2)
         || this.isInvalidDouble(var1.xRot(), var2);
   }

   private boolean isOutOfBounds(Vec3 var1, double var2) {
      return var1 == null || this.isInvalidDouble(var1.x, var2) || this.isInvalidDouble(var1.y, var2) || this.isInvalidDouble(var1.z, var2);
   }
}
