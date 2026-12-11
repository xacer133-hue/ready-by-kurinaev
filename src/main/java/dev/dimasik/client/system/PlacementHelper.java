package dev.dimasik.client.system;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PlacementHelper {
   public static final double TEXT_1 = 3.0;
   private int count;
   private PlacementHelper.PlacementSample placementSample;
   private PlacementHelper.PlacementSample placementSample2;
   private static final int count2 = Integer.MIN_VALUE;
   private static final double TEXT_2 = 256.0;
   private static final double TEXT_3 = 6.0;
   private static final double amount = 1.0E-10;
   private static final double TEXT_4 = 6.0;
   private static final double amount2 = 1.0E-8;
   private static final double TEXT_5 = 6.0;
   private static final double TEXT_6 = 0.3;
   private static final double amount3 = 1.0E-8;
   private static final double amount4 = 1.0E-8;
   private static final double TEXT_7 = 8.0;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 2.0;
   private static final double TEXT_10 = 3.0;
   private static final int count3 = Integer.MIN_VALUE;

   public void resetSamples() {
      this.count = count3;
      this.placementSample = this.placementSample2 = null;
   }

   private MotionPredictor.MotionState getMotionState() {
      int var1 = this.placementSample.velocity().lengthSqr() < amount4 ? 0 : Math.clamp(this.placementSample.tick() - this.placementSample.positionTick(), 0, 2);
      return new MotionPredictor.MotionState(this.placementSample.position(), this.placementSample.velocity(), this.placementSample.acceleration(), 0.0F, 0.0F, var1);
   }

   public MotionPredictor.MotionState updateSample(int var1, int var2, Vec3 var3, Vec3 var4) {
      if (this.placementSample == null
         || var1 != this.count
         || var2 < this.placementSample.tick()
         || var2 - this.placementSample.tick() > 10
         || var3.distanceToSqr(this.placementSample.position()) > TEXT_2) {
         this.resetSamples();
         this.count = var1;
         this.placementSample = new PlacementHelper.PlacementSample(var2, var2, var3, clampLength(var4, TEXT_3), Vec3.ZERO);
         return this.getMotionState();
      }

      if (var2 == this.placementSample.tick() && var3.distanceToSqr(this.placementSample.position()) < amount) {
         return this.getMotionState();
      }

      if (var2 > this.placementSample.tick()) {
         this.placementSample2 = this.placementSample;
      }

      PlacementHelper.PlacementSample var5 = this.placementSample2;
      if (var5 == null) {
         this.placementSample = new PlacementHelper.PlacementSample(var2, var2, var3, clampLength(var4, TEXT_4), Vec3.ZERO);
         return this.getMotionState();
      }

      Vec3 var6 = var3.subtract(var5.position());
      int var7 = Math.max(1, var2 - var5.positionTick());
      Vec3 var9 = Vec3.ZERO;
      int var10 = var5.positionTick();
      Vec3 var8;
      if (var6.lengthSqr() > amount2) {
         var8 = clampLength(var6.scale(1.0 / var7), TEXT_5);
         double var11 = var8.x * var5.velocity().x + var8.z * var5.velocity().z;
         if (var11 > 0.0) {
            Vec3 var13 = var8.subtract(var5.velocity()).scale(1.0 / var7);
            if (var13.x * var8.x + var13.z * var8.z >= 0.0) {
               var9 = clampLength(var13, TEXT_6);
            }
         }

         var10 = var2;
      } else {
         var8 = var7 >= 3 ? Vec3.ZERO : var5.velocity();
         if (var8.lengthSqr() < amount3) {
            var10 = var2;
         }
      }

      this.placementSample = new PlacementHelper.PlacementSample(var2, var10, var3, var8, var9);
      return this.getMotionState();
   }

   public static AABB moveBox(AABB var0, Vec3 var1, Vec3 var2) {
      return var0.move(var2.subtract(var1));
   }

   public static PlacementHelper.PlacementPrediction predictPlacement(
      AABB var0,
      MotionPredictor.MotionState var1,
      AimRaycaster.AimMovementState var2,
      double var3,
      boolean var5,
      AimRaycaster.AimRayOffsetFunction var6,
      Predicate<AABB> var7
   ) {
      double var8 = Math.clamp(var3, 0.0, TEXT_7);
      double var10 = var8 + var1.age() + TEXT_8 + (var5 ? 1 : 0);
      double var12 = Math.max(1.0, Math.ceil(var8)) + 1.0 + (var5 ? 1 : 0);
      int var14 = (int)Math.ceil(var10 + TEXT_9 * var12 + TEXT_10 + 1.0);
      List var15 = AimRaycaster.collectPositions(var0, var1, var2, var14, var6, var7);
      return new PlacementHelper.PlacementPrediction(var15, var10, var12);
   }

   public PlacementHelper() {
      this.count = count2;
   }

   private static Vec3 clampLength(Vec3 var0, double var1) {
      double var3 = var0.length();
      if (!Double.isFinite(var3)) {
         return Vec3.ZERO;
      } else {
         return var3 > var1 ? var0.scale(var1 / var3) : var0;
      }
   }

   private record PlacementSample(int tick, int positionTick, Vec3 position, Vec3 velocity, Vec3 acceleration) {
   }

   public record PlacementPrediction(List<AABB> boxes, double leadTicks, double supportTicks) {
      public double readyAt(int var1) {
         return this.leadTicks + Math.max(0, var1 - 1) * this.supportTicks;
      }
   }
}
