package dev.dimasik.client.system;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

public final class FlyMotionTracker {
   private static final long TEXT_1 = 300000000L;
   private static LocalPlayer player;
   private static Vec3 position;
   private static Vec3 position2;
   private static long time;
   private static boolean enabled;
   private static final double amount = 3.0E8;
   private static final double TEXT_2 = 3.0;
   private static final double TEXT_3 = 2.0;

   public static void update(LocalPlayer var0) {
      if (var0 != null && player == var0 && position != null) {
         position2 = position;
         time = System.nanoTime();
         enabled = true;
      } else {
         enabled = false;
      }
   }

   public static Vec3 track(LocalPlayer var0, Vec3 var1) {
      if (player != var0) {
         reset();
         player = var0;
      }

      if (enabled && position2 != null) {
         double var2 = (System.nanoTime() - time) / amount;
         if (var2 >= 1.0) {
            enabled = false;
            position2 = null;
            position = var1;
            return var1;
         } else {
            var2 = Math.max(0.0, var2);
            double var4 = var2 * var2 * (TEXT_2 - TEXT_3 * var2);
            position = new Vec3(position2.x + (var1.x - position2.x) * var4, position2.y + (var1.y - position2.y) * var4, position2.z + (var1.z - position2.z) * var4);
            return position;
         }
      } else {
         position = var1;
         return var1;
      }
   }

   public static void reset() {
      player = null;
      position = null;
      position2 = null;
      time = 0L;
      enabled = false;
   }

   private FlyMotionTracker() {
   }
}
