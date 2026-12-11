package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PlayerBoxTracker implements MinecraftAccess {
   private static final Map<UUID, PlayerBoxTracker.PlayerBoxSample> map = new HashMap<>();
   private static ClientLevel level;
   private static final double amount = 1.0E-5;
   private static final double amount2 = 1.0E-6;
   private static final double TEXT_1 = 16.0;
   private static final double TEXT_2 = 0.75;
   private static final double TEXT_3 = 0.25;
   private static final double TEXT_4 = 0.75;
   private static final double TEXT_5 = 0.25;
   private static final double TEXT_6 = 16.0;
   private static final double amount3 = 1.0E-5;
   private static final double amount4 = 1.0E-5;
   private static final double amount5 = 1.0E-5;
   private static final double amount6 = 1.0E-5;
   private static final double amount7 = 1.0E-5;
   private static final double amount8 = 1.0E-5;

   public static boolean isTracked(Player var0) {
      return var0 != null && isBoxBlocked(var0.getBoundingBox());
   }

   public static List<MovementSimulator.SimulatedTick> simulateTicks(Player var0, int var1) {
      return mc.level == null
         ? List.of(new MovementSimulator.SimulatedTick(0, var0.getBoundingBox(), var0.onGround()))
         : MovementSimulator.simulate(
            var0.getBoundingBox(),
            getTrackedBox(var0),
            var0.onGround(),
            var0.isNoGravity() ? 0.0 : var0.getGravity(),
            var1,
            (var1x, var2) -> Entity.collideBoundingBox(var0, var2, var1x, mc.level, List.of()),
            PlayerBoxTracker::isBoxBlocked
         );
   }

   private PlayerBoxTracker() {
   }

   private static Vec3 getTrackedBox(Player var0) {
      if (level != mc.level) {
         map.clear();
         level = mc.level;
      }

      if (map.size() > 128) {
         map.clear();
      }

      int var1 = mc.player == null ? var0.tickCount : mc.player.tickCount;
      Vec3 var2 = var0.getPositionCodec().getBase();
      PlayerBoxTracker.PlayerBoxSample var3 = map.get(var0.getUUID());
      if (var3 != null && var3.tick == var1) {
         return var3.velocity;
      }

      Vec3 var4 = new Vec3(var0.getX() - var0.xo, var0.getY() - var0.yo, var0.getZ() - var0.zo);
      Vec3 var5 = var0.getDeltaMovement();
      Vec3 var6 = var5.lengthSqr() > amount ? var5 : var4;
      int var7 = var1;
      if (var3 != null && var1 > var3.tick && var1 - var3.tick <= 5) {
         if (var2.distanceToSqr(var3.server) > amount2) {
            int var8 = Math.max(1, var1 - var3.serverTick);
            Vec3 var9 = var2.subtract(var3.server).scale(1.0 / var8);
            if (var9.lengthSqr() <= TEXT_1) {
               var6 = new Vec3(var9.x * TEXT_2 + var3.velocity.x * TEXT_3, var9.y, var9.z * TEXT_4 + var3.velocity.z * TEXT_5);
            }
         } else {
            var7 = var3.serverTick;
            if (var1 - var7 <= 2) {
               var6 = var3.velocity;
            }
         }
      }

      if (!Double.isFinite(var6.lengthSqr()) || var6.lengthSqr() > TEXT_6) {
         var6 = Vec3.ZERO;
      }

      map.put(var0.getUUID(), new PlayerBoxTracker.PlayerBoxSample(var1, var7, var2, var6));
      return var6;
   }

   public static boolean isBoxBlocked(AABB var0) {
      if (mc.level == null) {
         return false;
      }

      for (BlockPos var2 : BlockPos.betweenClosed(
         Mth.floor(var0.minX + amount3),
         Mth.floor(var0.minY + amount4),
         Mth.floor(var0.minZ + amount5),
         Mth.floor(var0.maxX - amount6),
         Mth.floor(var0.maxY - amount7),
         Mth.floor(var0.maxZ - amount8)
      )) {
         if (mc.level.getBlockState(var2).is(Blocks.COBWEB)) {
            return true;
         }
      }

      return false;
   }

   public static AABB getBox(Player var0, int var1) {
      return var0 == null ? null : simulateTicks(var0, var1).getLast().box();
   }

   private record PlayerBoxSample(int tick, int serverTick, Vec3 server, Vec3 velocity) {
   }
}
