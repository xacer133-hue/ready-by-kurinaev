package dev.dimasik.client.system;

import java.util.List;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AnchorPlacementHelper implements MinecraftAccess {
   public static final double TEXT_1 = 10.0;
   private static final int TEXT_2 = 2;
   private static final int TEXT_3 = -2;
   private static final int TEXT_4 = 2;
   private static final float value = -Float.MAX_VALUE;
   private static final double TEXT_5 = 0.5;
   private static final double TEXT_6 = 0.5;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 10.0;
   private static final float TEXT_9 = 0.5F;
   private static final double TEXT_10 = 10.0;
   private static final double TEXT_11 = 10.0;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private AnchorPlacementHelper() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   private static float getMaxDamage2(Vec3 var0, List<Player> var1) {
      float var2 = 0.0F;

      for (Player var4 : var1) {
         if (var4 != null && var4.isAlive()) {
            var2 = Math.max(var2, ExplosionUtil.getDamage(var0, var4, var4.getBoundingBox(), null, List.of(), TEXT_10));
         }
      }

      return var2;
   }

   private static float getMaxDamage(Vec3 var0, List<Player> var1) {
      if (var1 != null && !var1.isEmpty()) {
         float var2 = 0.0F;

         for (Player var4 : var1) {
            if (var4 != null && var4 != mc.player && var4.isAlive()) {
               var2 = Math.max(var2, ExplosionUtil.getDamage(var0, var4, var4.getBoundingBox(), null, List.of(), TEXT_11));
            }
         }

         return var2;
      } else {
         return 0.0F;
      }
   }

   private static boolean isOccupied(BlockPos var0) {
      if (mc.level == null) {
         return true;
      }

      AABB var1 = new AABB(var0);
      return !mc.level.getEntities((Entity)null, var1, var0x -> var0x.isAlive() && !var0x.isSpectator()).isEmpty();
   }

   public static AnchorPlacementHelper.AnchorPlacementResult findPlacement(
      List<Player> var0, Vec3 var1, float var2, float var3, float var4, float var5, boolean var6, float var7, List<Player> var8
   ) {
      if (mc.level != null && mc.player != null && var0 != null && !var0.isEmpty()) {
         if (mc.level.dimension().identifier().equals(Level.NETHER.identifier())) {
            return null;
         }

         double var9 = var2 * var2;
         double var11 = var3 * var3;
         AABB var13 = mc.player.getBoundingBox();
         AnchorPlacementHelper.AnchorPlacementResult var14 = null;
         float var15 = value;

         for (Player var17 : var0) {
            BlockPos var18 = BlockPos.containing(var17.getX(), var17.getY(), var17.getZ());

            for (int var19 = -2; var19 <= 2; var19++) {
               for (int var20 = -2; var20 <= 2; var20++) {
                  if (var19 != 0 || var20 != 0) {
                     for (int var21 = -2; var21 <= 2; var21++) {
                        BlockPos var22 = var18.offset(var19, var21, var20);
                        BlockState var23 = mc.level.getBlockState(var22);
                        boolean var24;
                        if (!var23.isAir() && !var23.canBeReplaced()) {
                           var24 = false;
                        } else {
                           if (!var6 || !var23.canBeReplaced()) {
                              continue;
                           }

                           var24 = true;
                        }

                        BlockPos var25 = var22.above();
                        if (mc.level.getBlockState(var25).canBeReplaced()) {
                           Vec3 var26 = new Vec3(var25.getX() + TEXT_5, var25.getY() + TEXT_6, var25.getZ() + TEXT_7);
                           double var27 = var1.distanceToSqr(var26);
                           if (!(var27 > var9) && !(var27 > var11) && !isOccupied(var25)) {
                              float var29 = getMaxDamage2(var26, var0);
                              if (!(var29 < var5)) {
                                 float var30 = ExplosionUtil.getDamage(var26, mc.player, var13, null, List.of(), TEXT_8);
                                 if (!(var30 >= var7) && (!(var30 > var4) || !(var30 >= var29))) {
                                    float var31 = getMaxDamage(var26, var8);
                                    if (!(var31 > var4) || !(var31 >= var29)) {
                                       float var32 = var29 - var30 * 2.0F - var31 * 2.0F - (float)Math.sqrt(var27) * TEXT_9;
                                       if (var32 > var15) {
                                          var15 = var32;
                                          var14 = new AnchorPlacementHelper.AnchorPlacementResult(var22.immutable(), var25.immutable(), var24);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var14;
      } else {
         return null;
      }
   }

   public record AnchorPlacementResult(BlockPos base, BlockPos anchorPos, boolean needsObsidian) {
   }
}
