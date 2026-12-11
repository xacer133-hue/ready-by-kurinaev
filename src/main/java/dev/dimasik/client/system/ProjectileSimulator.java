package dev.dimasik.client.system;

import java.util.Optional;
import java.util.function.DoubleFunction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class ProjectileSimulator {
   public static final int TEXT_1 = 64;
   public static final double TEXT_2 = 0.99F;
   public static final double TEXT_3 = 0.6F;
   public static final double TEXT_4 = 0.05;
   private static final double TEXT_5 = 0.05;
   private static final double TEXT_6 = 0.3;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 0.72;
   private static final double TEXT_9 = 0.28;
   private static final double TEXT_10 = 0.025;
   private static final double TEXT_11 = 0.25;
   private static final double TEXT_12 = 64.0;
   private static final double TEXT_13 = 0.5;
   private static final double TEXT_14 = 0.5;
   private static final double TEXT_15 = 0.01;
   private static final double TEXT_16 = 0.25;
   private static final double TEXT_17 = 0.6F;
   private static final double TEXT_18 = 0.99F;
   private static final double amount = 1.0E-10;
   private static final double TEXT_19 = 0.6F;
   private static final double TEXT_20 = 0.99F;
   private static final double TEXT_21 = 0.05;
   private static final double TEXT_22 = 64.0;
   private static final double amount2 = 1.0E-9;
   private static final double amount3 = 1.0E-5;
   private static final double amount4 = 1.0E-5;
   private static final double TEXT_23 = 0.6F;
   private static final double TEXT_24 = 0.99F;
   private static final double TEXT_25 = -0.05;
   private static final double TEXT_26 = 0.5;
   private static final double TEXT_27 = 0.5;

   private Vec3 simulatePath(Vec3 var1, Vec3 var2, double var3, ProjectileSimulator.ProjectileCollisionPredicate var5) {
      ProjectileSimulator.ProjectileDrop var6 = computeDrop(var3, var5.isWaterAt(var1) ? TEXT_17 : TEXT_18);
      Vec3 var7 = var2.subtract(var1).add(0.0, var6.drop(), 0.0).scale(1.0 / var6.distance());

      for (int var8 = 0; var8 < 4; var8++) {
         ProjectileSimulator.ProjectileDrop var9 = this.simulate(var1, var7, var3, var5);
         Vec3 var10 = var2.subtract(var1).add(0.0, var9.drop(), 0.0).scale(1.0 / var9.distance());
         if (var10.distanceToSqr(var7) < amount) {
            return var10;
         }

         var7 = var10;
      }

      return var7;
   }

   private static boolean isFiniteVec(Vec3 var0) {
      return Double.isFinite(var0.lengthSqr());
   }

   private ProjectileSimulator.ProjectileDrop simulate(Vec3 var1, Vec3 var2, double var3, ProjectileSimulator.ProjectileCollisionPredicate var5) {
      Vec3 var6 = var1;
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 1.0;
      double var13 = 0.0;

      for (int var15 = 0; var15 < Math.ceil(var3); var15++) {
         double var16 = Math.min(1.0, var3 - var15);
         double var18 = var5.isWaterAt(var6) ? TEXT_19 : TEXT_20;
         var7 += var11 * var16;
         var9 += var13 * var16;
         var6 = new Vec3(var1.x + var2.x * var7, var1.y + var2.y * var7 - var9, var1.z + var2.z * var7);
         var11 *= var18;
         var13 = var13 * var18 + TEXT_21;
      }

      return new ProjectileSimulator.ProjectileDrop(var7, var9);
   }

   private static Vec3 getCenter(AABB var0, double var1) {
      return new Vec3((var0.minX + var0.maxX) * TEXT_26, var0.minY + var0.getYsize() * var1, (var0.minZ + var0.maxZ) * TEXT_27);
   }

   public boolean hasCollision(Vec3 var1, Vec3 var2, DoubleFunction<AABB> var3, ProjectileSimulator.ProjectileCollisionPredicate var4, double var5) {
      Vec3 var7 = var1;

      for (int var8 = 0; var8 < Math.min(TEXT_22, Math.ceil(var5)); var8++) {
         Vec3 var9 = var7.add(var2);
         AABB var10 = (AABB)var3.apply(var8);
         AABB var11 = (AABB)var3.apply(var8 + 1);
         Vec3 var12 = var11.getCenter().subtract(var10.getCenter());
         Vec3 var13 = var9.subtract(var12);
         Optional var14 = var10.clip(var7, var13);
         if (var10.contains(var7)) {
            return true;
         }

         if (var14.isPresent()) {
            double var15 = var7.distanceTo(var13);
            double var17 = var15 < amount2 ? 0.0 : var7.distanceTo((Vec3)var14.get()) / var15;
            Vec3 var19 = var7.add(var2.scale(var17));
            return var4.getRayDistance(var7, var19) + amount3 >= var7.distanceTo(var19);
         }

         if (var4.getRayDistance(var7, var9) < var7.distanceTo(var9) - amount4) {
            return false;
         }

         var2 = var2.scale(var4.isWaterAt(var7) ? TEXT_23 : TEXT_24).add(0.0, TEXT_25, 0.0);
         var7 = var9;
      }

      return false;
   }

   public ProjectileSimulator.ProjectileSimRequest simulate(
      Vec3 var1, Vec3 var2, double var3, DoubleFunction<AABB> var5, ProjectileSimulator.ProjectileCollisionPredicate var6
   ) {
      if (Double.isFinite(var3) && !(var3 < TEXT_6) && isFiniteVec(var1) && isFiniteVec(var2)) {
         for (double var10 : new double[]{TEXT_7, TEXT_8, TEXT_9}) {
            double var12 = TEXT_10;
            double var14 = this.getMissDistance(var1, var2, var3, var5, var6, var12, var10);

            for (double var16 = TEXT_11; var16 <= TEXT_12; var16 += TEXT_16) {
               double var18 = this.getMissDistance(var1, var2, var3, var5, var6, var16, var10);
               if (Double.isFinite(var14) && Double.isFinite(var18) && (var14 <= 0.0 && var18 >= 0.0 || var14 >= 0.0 && var18 <= 0.0)) {
                  double var20 = var12;
                  double var22 = var16;
                  boolean var24 = var14 >= 0.0;

                  for (int var25 = 0; var25 < 22; var25++) {
                     double var26 = (var20 + var22) * TEXT_13;
                     double var28 = this.getMissDistance(var1, var2, var3, var5, var6, var26, var10);
                     if (var28 >= 0.0 == var24) {
                        var20 = var26;
                     } else {
                        var22 = var26;
                     }
                  }

                  double var33 = (var20 + var22) * TEXT_14;
                  Vec3 var27 = getCenter((AABB)var5.apply(var33), var10);
                  Vec3 var34 = this.simulatePath(var1, var27, var33, var6).subtract(var2);
                  if (Math.abs(var34.length() - var3) < TEXT_15) {
                     Vec3 var29 = var34.normalize();
                     float var30 = (float)Math.toDegrees(Math.atan2(-var29.x, var29.z));
                     float var31 = (float)(-Math.toDegrees(Math.atan2(var29.y, var29.horizontalDistance())));
                     ProjectileSimulator.ProjectileSimRequest var32 = new ProjectileSimulator.ProjectileSimRequest(var30, var31, var27, var33);
                     if (this.hasCollision(var1, var32.direction().scale(var3).add(var2), var5, var6, var33 + 1.0)) {
                        return var32;
                     }
                  }
               }

               var12 = var16;
               var14 = var18;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static ProjectileSimulator.ProjectileDrop computeDrop(double var0, double var2) {
      int var4 = (int)Math.floor(var0);
      double var5 = var0 - var4;
      double var7 = Math.pow(var2, var4);
      double var9 = (1.0 - var7) / (1.0 - var2);
      return new ProjectileSimulator.ProjectileDrop(var9 + var5 * var7, TEXT_5 / (1.0 - var2) * (var4 - var9 + var5 * (1.0 - var7)));
   }

   private double getMissDistance(Vec3 var1, Vec3 var2, double var3, DoubleFunction<AABB> var5, ProjectileSimulator.ProjectileCollisionPredicate var6, double var7, double var9) {
      return this.simulatePath(var1, getCenter((AABB)var5.apply(var7), var9), var7, var6).subtract(var2).length() - var3;
   }

   public record ProjectileDrop(double distance, double drop) {
   }

   public interface ProjectileCollisionPredicate {
      double getRayDistance(Vec3 var1, Vec3 var2);

      boolean isWaterAt(Vec3 var1);
   }

   public record ProjectileSimRequest(float yaw, float pitch, Vec3 targetPosition, double flightTicks) {
      public Vec3 direction() {
         return Vec3.directionFromRotation(this.pitch, this.yaw);
      }
   }
}
