package dev.dimasik.client.system;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ShapeRayTracer {
   private static final double[][] amounts = new double[][]{
      {ShapeRayTracer.TEXT_5, ShapeRayTracer.TEXT_6},
      {ShapeRayTracer.TEXT_7, ShapeRayTracer.TEXT_8},
      {ShapeRayTracer.TEXT_9, ShapeRayTracer.TEXT_10},
      {ShapeRayTracer.TEXT_11, ShapeRayTracer.TEXT_12},
      {ShapeRayTracer.TEXT_13, ShapeRayTracer.TEXT_14}
   };
   private static final double TEXT_1 = 0.1;
   private static final double TEXT_2 = 0.1;
   private static final double TEXT_3 = 0.1;
   private static final double amount = 1.0E-7;
   private static final double amount2 = 1.0E-7;
   private static final double amount3 = 1.0E-7;
   private static final double amount4 = 1.0E-7;
   private static final double amount5 = 1.0E-7;
   private static final double amount6 = 1.0E-7;
   private static final double amount7 = 1.0E-10;
   private static final double TEXT_4 = 0.001;
   private static final double amount8 = 1.0E-6;
   private static final double TEXT_5 = 0.5;
   private static final double TEXT_6 = 0.5;
   private static final double TEXT_7 = 0.25;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 0.75;
   private static final double TEXT_10 = 0.5;
   private static final double TEXT_11 = 0.5;
   private static final double TEXT_12 = 0.25;
   private static final double TEXT_13 = 0.5;
   private static final double TEXT_14 = 0.75;

   private ShapeRayTracer() {
   }

   public static BlockFaceTarget traceShape(VoxelShape var0, BlockPos var1, Direction var2, Vec3 var3, double var4) {
      if (var0.isEmpty()) {
         return null;
      }

      AABB var6 = var0.bounds().move(var1);
      if (var6.contains(var3)) {
         Vec3 var7 = var3.add(-var2.getStepX() * TEXT_1, -var2.getStepY() * TEXT_2, -var2.getStepZ() * TEXT_3);
         BlockHitResult var8 = var0.clip(var3, var7, var1);
         if (var8 != null && var8.isInside() && var8.getDirection() == var2 && var3.distanceToSqr(var8.getLocation()) <= var4 * var4) {
            return new BlockFaceTarget(var1.immutable(), var2, var8.getLocation(), true);
         }
      }
      boolean var18 = switch (var2) {
         case UP -> var3.y >= var6.maxY - amount;
         case DOWN -> var3.y <= var6.minY + amount2;
         case EAST -> var3.x >= var6.maxX - amount3;
         case WEST -> var3.x <= var6.minX + amount4;
         case SOUTH -> var3.z >= var6.maxZ - amount5;
         case NORTH -> var3.z <= var6.minZ + amount6;
         default -> throw new MatchException(null, null);
      };
      if (!var6.contains(var3) && !var18) {
         return null;
      }

      for (AABB var9 : var0.toAabbs()) {
         AABB var10 = var9.move(var1);

         for (double[] var14 : amounts) {
            Vec3 var15 = switch (var2) {
               case UP -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), var10.maxY, Mth.lerp(var14[1], var10.minZ, var10.maxZ));
               case DOWN -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), var10.minY, Mth.lerp(var14[1], var10.minZ, var10.maxZ));
               case EAST -> new Vec3(var10.maxX, Mth.lerp(var14[1], var10.minY, var10.maxY), Mth.lerp(var14[0], var10.minZ, var10.maxZ));
               case WEST -> new Vec3(var10.minX, Mth.lerp(var14[1], var10.minY, var10.maxY), Mth.lerp(var14[0], var10.minZ, var10.maxZ));
               case SOUTH -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), Mth.lerp(var14[1], var10.minY, var10.maxY), var10.maxZ);
               case NORTH -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), Mth.lerp(var14[1], var10.minY, var10.maxY), var10.minZ);
               default -> throw new MatchException(null, null);
            };
            Vec3 var16 = var15.subtract(var3);
            if (!(var16.lengthSqr() < amount7) && !(var16.lengthSqr() > var4 * var4)) {
               BlockHitResult var17 = var0.clip(var3, var15.add(var16.normalize().scale(TEXT_4)), var1);
               if (var17 != null
                  && var17.getDirection() == var2
                  && !(var3.distanceToSqr(var17.getLocation()) > var4 * var4)
                  && (var17.isInside() || !(var17.getLocation().distanceToSqr(var15) > amount8))) {
                  return new BlockFaceTarget(var1.immutable(), var2, var17.getLocation(), var17.isInside());
               }
            }
         }
      }

      return null;
   }
}
