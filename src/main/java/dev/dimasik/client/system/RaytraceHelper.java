package dev.dimasik.client.system;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;

public final class RaytraceHelper {
   public static final int TEXT_1 = 65;
   public static final double amount = 1.0E-7;
   private static final int TEXT_2 = 1;
   private static final double TEXT_3 = 0.25;
   private static final double TEXT_4 = 0.29;
   private static final double TEXT_5 = 1.0;
   private static final double TEXT_6 = 1.8;
   private static final double TEXT_7 = 0.5;
   private static final double amount2 = 1.0E-7;
   private static final double amount3 = 1.0E-7;
   private static final double TEXT_8 = 65.0;
   private static final double amount4 = 1.0E-7;
   private static final double amount5 = Double.MAX_VALUE;
   private static final double TEXT_9 = 0.25;
   private static final double TEXT_10 = 0.29;
   private static final double TEXT_11 = 0.29;
   private static final double TEXT_12 = 0.29;
   private static final double TEXT_13 = 1.8;
   private static final double TEXT_14 = 0.29;
   private static final double TEXT_15 = 0.29;
   private static final double TEXT_16 = 0.29;
   private static final double TEXT_17 = 0.29;
   private static final double TEXT_18 = 1.8;
   private static final double TEXT_19 = 0.29;
   private static final double TEXT_20 = 65.0000001;

   private boolean canStand(ClientLevel var1, LocalPlayer var2, double var3, double var5, double var7) {
      AABB var9 = new AABB(var3 - TEXT_10, var5 + 1.0, var7 - TEXT_11, var3 + TEXT_12, var5 + TEXT_13, var7 + TEXT_14);
      return var1.noCollision(var2, var9);
   }

   public RaytraceHelper.RaytraceHit traceColumn(ClientLevel var1, int var2, int var3) {
      int var4 = Math.min(var1.getHeight(Types.WORLD_SURFACE, var2, var3) - 1, var1.getMaxY());
      boolean var5 = false;

      for (int var6 = var4; var6 >= var1.getMinY(); var6--) {
         BlockPos var7 = new BlockPos(var2, var6, var3);
         BlockState var8 = var1.getBlockState(var7);
         if (var8.getFluidState().is(FluidTags.WATER)) {
            var5 = true;
         }

         if (!var8.getCollisionShape(var1, var7).isEmpty()) {
            return new RaytraceHelper.RaytraceHit(var6, var5);
         }
      }

      return null;
   }

   private boolean isInRange(double var1, double var3, double var5, double var7) {
      return Math.hypot(var5 - var1, var7 - var3) <= TEXT_20;
   }

   private boolean hasNoCollision(ClientLevel var1, LocalPlayer var2, double var3, double var5, double var7) {
      AABB var9 = new AABB(var3 - TEXT_15, var5, var7 - TEXT_16, var3 + TEXT_17, var5 + TEXT_18, var7 + TEXT_19);
      return var1.noCollision(var2, var9);
   }

   public boolean isChunkLoaded(ClientLevel var1, int var2, int var3) {
      return var1.getChunkSource().getChunk(var2 >> 4, var3 >> 4, ChunkStatus.FULL, false) != null;
   }

   private RaytraceHelper.SurfaceColumnHit raytraceSurface(
      ClientLevel var1, LocalPlayer var2, double var3, double var5, double var7, double var9, double var11, double var13
   ) {
      int var15 = (int)Math.floor(var7);
      int var16 = (int)Math.floor(var9);
      double var17 = Math.hypot(var11 - var3, var13 - var5);
      RaytraceHelper.SurfaceColumnHit var19 = null;
      double var20 = amount5;

      for (int var22 = -1; var22 <= 1; var22++) {
         for (int var23 = -1; var23 <= 1; var23++) {
            int var24 = var15 + var22;
            int var25 = var16 + var23;
            double var26 = this.asDouble(var24);
            double var28 = this.asDouble(var25);
            if (this.isInRange(var3, var5, var26, var28)) {
               double var30 = Math.hypot(var11 - var26, var13 - var28);
               if (!(var30 > var17 - TEXT_9) && this.isChunkLoaded(var1, var26, var28)) {
                  RaytraceHelper.RaytraceHit var32 = this.traceColumn(var1, var24, var25);
                  if (var32 != null && this.canStand(var1, var2, var26, var32.y(), var28) && this.hasNoCollision(var1, var2, var26, var32.y() + 1.0, var28)) {
                     double var33 = var26 - var7;
                     double var35 = var28 - var9;
                     double var37 = var33 * var33 + var35 * var35;
                     if (var37 < var20) {
                        var20 = var37;
                        var19 = new RaytraceHelper.SurfaceColumnHit(var26, var28, var32);
                     }
                  }
               }
            }
         }
      }

      return var19;
   }

   public RaytraceHelper.SurfaceColumnHit traceSurface(ClientLevel var1, LocalPlayer var2, double var3, double var5, int var7, int var8) {
      double var9 = this.asDouble(var7);
      double var11 = this.asDouble(var8);
      double var13 = var9 - var3;
      double var15 = var11 - var5;
      double var17 = Math.hypot(var13, var15);
      if (var17 <= amount3) {
         return null;
      }

      for (double var19 = Math.min(var17, TEXT_8); var19 > amount4; var19 -= Math.min(1.0, var19)) {
         double var21 = var19 / var17;
         double var23 = var3 + var13 * var21;
         double var25 = var5 + var15 * var21;
         RaytraceHelper.SurfaceColumnHit var27 = this.raytraceSurface(var1, var2, var3, var5, var23, var25, var9, var11);
         if (var27 != null) {
            return var27;
         }
      }

      return null;
   }

   private boolean isChunkLoaded(ClientLevel var1, double var2, double var4) {
      int var6 = (int)Math.floor(var2) >> 4;
      int var7 = (int)Math.floor(var4) >> 4;
      return var1.getChunkSource().getChunk(var6, var7, ChunkStatus.FULL, false) != null;
   }

   public double asDouble(int var1) {
      return var1 + TEXT_7;
   }

   public boolean isNearColumn(double var1, double var3, int var5, int var6) {
      return Math.hypot(this.asDouble(var5) - var1, this.asDouble(var6) - var3) <= amount2;
   }

   record RaytraceHit(int y, boolean underwater) {
   }

   record SurfaceColumnHit(double x, double z, RaytraceHelper.RaytraceHit surface) {
   }
}
