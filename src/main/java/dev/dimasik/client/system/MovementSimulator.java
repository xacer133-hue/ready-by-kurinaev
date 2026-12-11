package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class MovementSimulator {
   private static final double TEXT_1 = -0.08;
   private static final double TEXT_2 = 0.25;
   private static final double TEXT_3 = 0.05;
   private static final double TEXT_4 = 0.25;
   private static final double amount = 1.0E-7;
   private static final double amount2 = 1.0E-7;
   private static final double amount3 = 1.0E-7;
   private static final double amount4 = 1.0E-7;
   private static final double TEXT_5 = 0.98;
   private static final double TEXT_6 = 0.98;
   private static final double TEXT_7 = 0.98;

   private MovementSimulator() {
   }

   public static List<MovementSimulator.SimulatedTick> simulate(
      AABB var0, Vec3 var1, boolean var2, double var3, int var5, MovementSimulator.MoveCollisionResolver var6, Predicate<AABB> var7
   ) {
      ArrayList var8 = new ArrayList();
      var8.add(new MovementSimulator.SimulatedTick(0, var0, var2));

      for (int var9 = 1; var9 <= Math.clamp(var5, 0, 12); var9++) {
         boolean var10 = var7.test(var0);
         Vec3 var11 = var1;
         if (var2 && var11.y <= 0.0) {
            var11 = new Vec3(var11.x, TEXT_1, var11.z);
         }

         if (var10) {
            var11 = var11.multiply(TEXT_2, TEXT_3, TEXT_4);
         }

         Vec3 var12 = var6.clipMovement(var0, var11);
         var2 = var11.y < 0.0 && Math.abs(var12.y - var11.y) > amount;
         var0 = var0.move(var12);
         var8.add(new MovementSimulator.SimulatedTick(var9, var0, var2));
         double var13 = Math.abs(var12.x - var11.x) > amount2 ? 0.0 : var11.x;
         double var15 = Math.abs(var12.z - var11.z) > amount3 ? 0.0 : var11.z;
         double var17 = Math.abs(var12.y - var11.y) > amount4 ? 0.0 : var11.y;
         var1 = new Vec3(var13 * (var2 ? 1.0 : TEXT_5), var2 ? 0.0 : (var17 - var3) * TEXT_6, var15 * (var2 ? 1.0 : TEXT_7));
      }

      return var8;
   }

   @FunctionalInterface
   public interface MoveCollisionResolver {
      Vec3 clipMovement(AABB var1, Vec3 var2);
   }

   public record SimulatedTick(int tick, AABB box, boolean grounded) {
   }
}
