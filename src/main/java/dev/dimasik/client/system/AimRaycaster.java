package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AimRaycaster {
   private static final double TEXT_1 = 0.03;
   private static final double TEXT_2 = 3.0;
   private static final double TEXT_3 = 3.0;
   private static final float TEXT_4 = -90.0F;
   private static final float TEXT_5 = 90.0F;
   private static final double TEXT_6 = 0.01;
   private static final double TEXT_7 = 0.16;
   private static final double TEXT_8 = 2.0;
   private static final double TEXT_9 = 2.0;
   private static final double TEXT_10 = -0.08;
   private static final double TEXT_11 = 0.05;
   private static final double TEXT_12 = 0.2;
   private static final double TEXT_13 = 2.0;
   private static final double TEXT_14 = 0.03;
   private static final double TEXT_15 = -0.15;
   private static final double TEXT_16 = 0.15;
   private static final double TEXT_17 = -0.15;
   private static final double TEXT_18 = -0.15;
   private static final double TEXT_19 = 0.15;
   private static final double TEXT_20 = 0.25;
   private static final double TEXT_21 = 0.05;
   private static final double TEXT_22 = 0.25;
   private static final double amount = 1.0E-7;
   private static final double amount2 = 1.0E-7;
   private static final double amount3 = 1.0E-7;
   private static final double amount4 = 1.0E-7;
   private static final double amount5 = 1.0E-7;
   private static final double TEXT_23 = 2.0;
   private static final double TEXT_24 = -1.0;
   private static final double TEXT_25 = 0.75;
   private static final double amount6 = 1.0E-8;
   private static final double TEXT_26 = 0.1;
   private static final double amount7 = 1.0E-8;
   private static final double TEXT_27 = 0.04;
   private static final double TEXT_28 = 3.2;
   private static final double amount8 = 1.0E-8;
   private static final double TEXT_29 = 0.1;
   private static final double TEXT_30 = 0.1;
   private static final double TEXT_31 = 0.99F;
   private static final double TEXT_32 = 0.98F;
   private static final double TEXT_33 = 0.99F;
   private static final double TEXT_34 = 0.5;
   private static final double TEXT_35 = 0.85;
   private static final double amount9 = 1.0E-7;
   private static final double amount10 = 1.0E-7;

   public static Vec3 computeAimPoint(Vec3 var0, float var1, float var2, double var3) {
      Vec3 var5 = Vec3.directionFromRotation(var2, var1);
      double var6 = var5.horizontalDistance();
      double var8 = var0.horizontalDistance();
      double var10 = Math.toRadians(var2);
      double var12 = Math.pow(Math.cos(var10), TEXT_23);
      Vec3 var14 = var0.add(0.0, var3 * (TEXT_24 + var12 * TEXT_25), 0.0);
      if (var14.y < 0.0 && var6 > amount6) {
         double var15 = -var14.y * TEXT_26 * var12;
         var14 = var14.add(var5.x * var15 / var6, var15, var5.z * var15 / var6);
      }

      if (var2 < 0.0F && var6 > amount7) {
         double var17 = var8 * -Math.sin(var10) * TEXT_27;
         var14 = var14.add(-var5.x * var17 / var6, var17 * TEXT_28, -var5.z * var17 / var6);
      }

      if (var6 > amount8) {
         var14 = var14.add((var5.x / var6 * var8 - var14.x) * TEXT_29, 0.0, (var5.z / var6 * var8 - var14.z) * TEXT_30);
      }

      return var14.multiply(TEXT_31, TEXT_32, TEXT_33);
   }

   private static boolean isOutsideThreshold(Vec3 var0, Vec3 var1) {
      return Math.abs(var0.x - var1.x) > amount9 || Math.abs(var0.z - var1.z) > amount10;
   }

   public static AABB interpolateBox(List<AABB> var0, double var1) {
      double var3 = Mth.clamp(var1, 0.0, var0.size() - 1);
      int var5 = (int)var3;
      AABB var6 = (AABB)var0.get(var5);
      if (var5 == var0.size() - 1) {
         return var6;
      }

      Vec3 var7 = ((AABB)var0.get(var5 + 1)).getCenter().subtract(var6.getCenter()).scale(var3 - var5);
      return var6.move(var7);
   }

   public static Vec3 getRayPoint(Vec3 var0, float var1, float var2) {
      return var0.scale(TEXT_34).add(Vec3.directionFromRotation(var2, var1).scale(TEXT_35));
   }

   public static List<AABB> collectPositions(
      AABB var0,
      MotionPredictor.MotionState var1,
      AimRaycaster.AimMovementState var2,
      int var3,
      AimRaycaster.AimRayOffsetFunction var4,
      Predicate<AABB> var5
   ) {
      ArrayList var6 = new ArrayList();
      AABB var7 = var0;
      Vec3 var8 = var1.velocity();
      boolean var9 = var2.grounded() && var8.y <= TEXT_1;
      boolean var10 = var2.gliding();
      var6.add(var7);

      for (int var11 = 1; var11 <= Math.clamp(var3, 0, 80); var11++) {
         double var12 = TEXT_2 * (1.0 - Math.exp(-var11 / TEXT_3));
         float var14 = var2.yaw() + (float)(var1.yawRate() * var12);
         float var15 = Mth.clamp(var2.pitch() + (float)(var1.pitchRate() * var12), TEXT_4, TEXT_5);
         double var16 = var2.slowFalling() && var8.y <= 0.0 ? Math.min(TEXT_6, var2.gravity()) : var2.gravity();
         Vec3 var18;
         if (var10 && !var9 && !var2.fluid()) {
            if (var2.boosted() && var11 <= 8) {
               var8 = getRayPoint(var8, var14, var15);
            }

            var18 = computeAimPoint(var8, var14, var15, var16);
            if (!var2.boosted()) {
               Vec3 var31 = computeAimPoint(var1.velocity().subtract(var1.acceleration()), var2.yaw(), var2.pitch(), var16);
               Vec3 var20 = var1.velocity().subtract(var31);
               if (var20.lengthSqr() < TEXT_7) {
                  var18 = var18.add(var20.scale(Math.exp(-var11 / TEXT_8)));
               }
            }
         } else if (!var2.flying() && !var2.fluid()) {
            double var19 = var9 ? TEXT_10 : (var8.y - var16) * var2.verticalDrag();
            if (var2.levitation() >= 0) {
               var19 = (var8.y + (TEXT_11 * (var2.levitation() + 1) - var8.y) * TEXT_12) * var2.verticalDrag();
            }

            double var21 = Math.exp(-var11 / TEXT_13);
            double var23 = var9
               ? var8.x + var1.acceleration().x * var21
               : var8.x * var2.horizontalDrag() + (var1.acceleration().x + var1.velocity().x * (1.0 - var2.horizontalDrag())) * var21;
            double var25 = var9
               ? var8.z + var1.acceleration().z * var21
               : var8.z * var2.horizontalDrag() + (var1.acceleration().z + var1.velocity().z * (1.0 - var2.horizontalDrag())) * var21;
            if (var9) {
               double var27 = Math.hypot(var23, var25);
               double var29 = var1.velocity().horizontalDistance() + TEXT_14;
               if (var27 > var29) {
                  var23 *= var29 / var27;
                  var25 *= var29 / var27;
               }
            }

            var18 = new Vec3(var23, var19, var25);
            if (var2.climbing()) {
               var18 = new Vec3(Mth.clamp(var23, TEXT_15, TEXT_16), Math.max(var19, TEXT_17), Mth.clamp(var25, TEXT_18, TEXT_19));
            }
         } else {
            var18 = var8.add(var1.acceleration().scale(Math.exp(-var11 / TEXT_9)));
         }

         if (var5.test(var7)) {
            var18 = var18.multiply(TEXT_20, TEXT_21, TEXT_22);
         }

         Vec3 var32 = var4.raycast(var7, var18);
         if (var9 && var2.stepHeight() > 0.0 && isOutsideThreshold(var18, var32)) {
            Vec3 var33 = var4.raycast(var7, new Vec3(0.0, var2.stepHeight(), 0.0));
            Vec3 var34 = var4.raycast(var7.move(var33), new Vec3(var18.x, 0.0, var18.z));
            Vec3 var22 = var4.raycast(var7.move(var33).move(var34), new Vec3(0.0, var18.y - var33.y, 0.0));
            Vec3 var35 = var33.add(var34).add(var22);
            if (var35.horizontalDistanceSqr() > var32.horizontalDistanceSqr() + amount) {
               var32 = var35;
            }
         }

         var9 = var18.y < 0.0 && var32.y > var18.y + amount2;
         if (var9) {
            var10 = false;
         }

         var7 = var7.move(var32);
         var6.add(var7);
         var8 = new Vec3(
            Math.abs(var32.x - var18.x) > amount3 ? 0.0 : var18.x,
            Math.abs(var32.y - var18.y) > amount4 ? 0.0 : var18.y,
            Math.abs(var32.z - var18.z) > amount5 ? 0.0 : var18.z
         );
      }

      return var6;
   }

   private AimRaycaster() {
   }

   public record AimMovementState(
      boolean grounded,
      boolean gliding,
      boolean flying,
      boolean fluid,
      boolean climbing,
      boolean slowFalling,
      int levitation,
      boolean boosted,
      double gravity,
      double horizontalDrag,
      double verticalDrag,
      double stepHeight,
      float yaw,
      float pitch
   ) {
   }

   @FunctionalInterface
   public interface AimRayOffsetFunction {
      Vec3 raycast(AABB var1, Vec3 var2);
   }
}
