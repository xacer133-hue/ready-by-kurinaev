package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class TrailBuffer {
   public static final double TEXT_1 = 0.8;
   private static final double TEXT_2 = 0.03;
   private static final double TEXT_3 = 0.05;
   private final List<TrailBuffer.MotionTrailPoint> motionTrailPointList = new ArrayList<>();
   private TrailBuffer.MotionTrailPoint motionTrailPoint;
   private double amount;
   private static final double TEXT_4 = 0.8;
   private static final double TEXT_5 = 256.0;
   private static final double TEXT_6 = 0.03;
   private static final double TEXT_7 = 0.05;
   private static final double TEXT_8 = 0.8;
   private static final double TEXT_9 = 0.8;
   private static final double TEXT_10 = 0.8;

   public void clear() {
      this.motionTrailPointList.clear();
      this.motionTrailPoint = null;
      this.amount = 0.0;
   }

   public void addPoint(Vec3 var1, double var2, int var4) {
      if (this.motionTrailPoint != null && (var2 < this.motionTrailPoint.time() || var2 - this.motionTrailPoint.time() >= TEXT_4 || var1.distanceToSqr(this.motionTrailPoint.position()) > TEXT_5)) {
         this.clear();
      }

      TrailBuffer.MotionTrailPoint var5 = new TrailBuffer.MotionTrailPoint(var1, var2);
      if (this.motionTrailPoint == null) {
         this.motionTrailPoint = var5;
         this.motionTrailPointList.add(var5);
      } else {
         double var6 = Math.max(var1.distanceTo(this.motionTrailPoint.position()) / TEXT_6, (var2 - this.motionTrailPoint.time()) / TEXT_7);
         if (var6 > 0.0) {
            double var8 = this.amount + var6;
            int var10 = (int)Math.floor(var8);

            for (int var11 = 1; var11 <= var10; var11++) {
               this.motionTrailPointList.add(this.motionTrailPoint.lerp(var5, (var11 - this.amount) / var6));
            }

            this.amount = var8 - var10;
         }

         this.motionTrailPoint = var5;
         int var12 = 0;

         while (var12 + 1 < this.motionTrailPointList.size() && this.motionTrailPointList.get(var12 + 1).time() <= var2 - TEXT_8) {
            var12++;
         }

         var12 = Math.max(var12, this.motionTrailPointList.size() - var4 - 1);
         if (var12 > 0) {
            this.motionTrailPointList.subList(0, var12).clear();
         }
      }
   }

   public TrailBuffer.TrailSnapshot createSnapshot(int var1) {
      if (this.motionTrailPoint == null) {
         return new TrailBuffer.TrailSnapshot(List.of(), 0.0);
      }

      double var2 = 0.0;
      if (this.motionTrailPointList.size() > 1 && this.motionTrailPointList.getFirst().time() < this.motionTrailPoint.time() - TEXT_9) {
         TrailBuffer.MotionTrailPoint var4 = this.motionTrailPointList.getFirst();
         TrailBuffer.MotionTrailPoint var5 = this.motionTrailPointList.get(1);
         var2 = Math.clamp((this.motionTrailPoint.time() - TEXT_10 - var4.time()) / (var5.time() - var4.time()), 0.0, 1.0);
      }

      double var10 = Math.min(var1 - 1, this.motionTrailPointList.size() - 1 + this.amount - var2);
      int var6 = Math.min(this.motionTrailPointList.size(), (int)var10 + 1);
      ArrayList var7 = new ArrayList(var6);
      var7.add(this.motionTrailPoint);

      for (int var8 = 1; var8 < var6; var8++) {
         int var9 = this.motionTrailPointList.size() - 1 - var8;
         var7.add(this.motionTrailPointList.get(var9).lerp(this.motionTrailPointList.get(var9 + 1), this.amount));
      }

      return new TrailBuffer.TrailSnapshot(var7, var10 + 1.0);
   }

   public record TrailSnapshot(List<TrailBuffer.MotionTrailPoint> points, double length) {
   }

   public record MotionTrailPoint(Vec3 position, double time) {
      public TrailBuffer.MotionTrailPoint lerp(TrailBuffer.MotionTrailPoint var1, double var2) {
         return new TrailBuffer.MotionTrailPoint(this.position.lerp(var1.position(), var2), this.time + (var1.time - this.time) * var2);
      }
   }
}
