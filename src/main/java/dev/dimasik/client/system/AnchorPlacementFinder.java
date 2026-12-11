package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.jetbrains.annotations.Nullable;

public final class AnchorPlacementFinder implements MinecraftAccess {
   private static final int TEXT_1 = 150;
   private static final int TEXT_2 = 3;
   private static final float TEXT_3 = 240.0F;
   private static final float TEXT_4 = 480.0F;
   public static boolean enabled;
   public static String text = "";
   private static final float TEXT_5 = 240.0F;
   private static final double TEXT_6 = 0.02;
   private static final double TEXT_7 = 0.02;
   private static final double TEXT_8 = 0.02;
   private static final double TEXT_9 = 0.02;
   private static final double TEXT_10 = 0.02;
   private static final double TEXT_11 = 0.02;
   private static final float value = -Float.MAX_VALUE;
   private static final double amount = 1.0E-4;
   private static final String NONE = "none";
   private static final double TEXT_12 = 2.0;
   private static final float TEXT_13 = 480.0F;
   private static final float TEXT_14 = -1.0F;
   private static final double TEXT_15 = 0.5;
   private static final double TEXT_16 = 0.5;

   public static boolean canPlace(BlockPos var0, Vec3 var1, float var2) {
      return mc.level != null && mc.level.getBlockState(var0).canBeReplaced() && !isBlocked(var0) && findPlacement(var0, var1, var2) != null;
   }

   @Nullable
   public static CrystalTarget findCrystalTarget(List<Player> var0, Vec3 var1, float var2, float var3, float var4, float var5, List<Player> var6) {
      if (mc.level != null && mc.player != null && !var0.isEmpty()) {
         CrystalTarget var7 = null;
         float var8 = value;

         for (Entity var10 : mc.level.entitiesForRendering()) {
            if (var10 instanceof EndCrystal var11 && clampToCrystal(var11, var1, var2) != null) {
               float var12 = getMaxDamage(var11.position(), var0);
               if (!(var12 < var4)) {
                  float var13 = ExplosionUtil.getExposure(var11.position(), mc.player);
                  if (!(var13 >= var5) && !(var13 > var3)) {
                     float var14 = getMaxDamage(var11.position(), var6, null, List.of(), var3);
                     if (!(var14 < 0.0F)) {
                        float var15 = var12 - var13 * 2.0F - var14 * 2.0F;
                        if (var15 > var8) {
                           var8 = var15;
                           var7 = new CrystalTarget(var11, var12, var13);
                        }
                     }
                  }
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   @Nullable
   public static PlacementTarget findBestPlacement(
      List<PlayerBounds> var0,
      Vec3 var1,
      float var2,
      float var3,
      float var4,
      float var5,
      boolean var6,
      boolean var7,
      float var8,
      List<Player> var9,
      @Nullable BlockPos var10,
      float var11,
      @Nullable BlockPos var12,
      Collection<BlockPos> var13
   ) {
      if (mc.level != null && mc.player != null && !var0.isEmpty()) {
         Collection var14 = var13 == null ? List.of() : var13;
         HashMap var15 = new HashMap();
         ExplosionUtil.reset();

         try {
            for (PlayerBounds var17 : var0) {
               BlockPos var18 = BlockPos.containing(var17.center());

               for (int var19 = -3; var19 <= 3; var19++) {
                  for (int var20 = -3; var20 <= 3; var20++) {
                     for (int var21 = -4; var21 <= 1; var21++) {
                        BlockPos var22 = var18.offset(var19, var21, var20);
                        if (!var15.containsKey(var22) && !var14.contains(var22)) {
                           AnchorPlacementFinder.AnchorPlacement var23 = createPlacement(var22, var18, var1, var2, var3, var6, var7, var10, var11, var12, var14);
                           if (var23 != null) {
                              var15.put(var22, var23);
                           }
                        }
                     }
                  }
               }
            }

            ArrayList var32 = new ArrayList(var15.values());
            var32.sort(
               Comparator.<AnchorPlacementFinder.AnchorPlacement, PathCostEvaluator.PathNodeScore>comparing(var0x -> var0x.cost())
                  .thenComparingLong(var0x -> var0x.base().asLong())
            );
            PlacementTarget var33 = null;
            PathCostEvaluator.PathNodeScore var34 = null;
            int var35 = 0;

            for (Object var37_obj : var32) {
            AnchorPlacementFinder.AnchorPlacement var37 = (AnchorPlacementFinder.AnchorPlacement)var37_obj;
               if (var35++ >= 150 || var34 != null && var34.blocks() == 0 && !var37.digs().isEmpty()) {
                  break;
               }

               Vec3 var38 = getAnchorCenter(var37.base());
               AABB var39 = var37.obsidian() ? new AABB(var37.base()).deflate(amount) : null;
               float var24 = 0.0F;

               for (PlayerBounds var26 : var0) {
                  float var27 = ExplosionUtil.calculateDamage(var38, var26.player(), var26.box(), var39, var37.digs());
                  if (var26.box() != var26.player().getBoundingBox()) {
                     var27 = Math.min(var27, ExplosionUtil.calculateDamage(var38, var26.player(), var26.player().getBoundingBox(), var39, var37.digs()));
                  }

                  var24 = Math.max(var24, var27);
               }

               if (!(var24 < var5)) {
                  float var40 = ExplosionUtil.calculateDamage(var38, mc.player, mc.player.getBoundingBox(), var39, var37.digs());
                  if (!(var40 >= var8) && !(var40 > var4)) {
                     float var41 = getMaxDamage(var38, var9, var39, var37.digs(), var4);
                     if (!(var41 < 0.0F)) {
                        float var42 = var24 - var40 * 2.0F - var41 * 2.0F - (var37.obsidian() ? 3 : 0);
                        PathCostEvaluator.PathNodeScore var28 = new PathCostEvaluator.PathNodeScore(
                           var37.digs().size(), var37.cost().ticks(), var37.cost().current(), var37.cost().preferred(), var42
                        );
                        if (var34 == null || var28.compareTo(var34) < 0) {
                           var34 = var28;
                           var33 = new PlacementTarget(
                              var37.base(), var38, var37.obsidian(), var37.digs().isEmpty() ? null : var37.digs().getFirst(), var24, var40
                           );
                        }
                     }
                  }
               }
            }

            text = "" + var32.size() + Math.min(var35, 150) + (var33 == null ? NONE : var33.pos().toShortString() + var33.digPos() + var34.ticks());
            return var33;
         } finally {
            ExplosionUtil.disable();
         }
      } else {
         return null;
      }
   }

   private static float getMaxDamage(Vec3 var0, List<Player> var1, AABB var2, List<BlockPos> var3, float var4) {
      float var5 = 0.0F;
      if (var1 == null) {
         return var5;
      }

      for (Player var7 : var1) {
         if (var7 != mc.player && var7.isAlive()) {
            float var8 = ExplosionUtil.calculateDamage(var0, var7, var7.getBoundingBox(), var2, var3);
            if (var8 > var4 || var8 > 0.0F && var8 >= var7.getHealth() + var7.getAbsorptionAmount() - 1.0F) {
               return TEXT_14;
            }

            var5 = Math.max(var5, var8);
         }
      }

      return var5;
   }

   private AnchorPlacementFinder() {
   }

   private static boolean hasSpace(BlockPos var0, List<BlockPos> var1) {
      for (Direction var5 : Direction.values()) {
         BlockPos var6 = var0.relative(var5);
         BlockState var7 = mc.level.getBlockState(var6);
         if (!var1.contains(var6) && !var7.canBeReplaced() && !var7.is(Blocks.COBWEB) && !var7.getShape(mc.level, var6).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static boolean isAnchorBase(BlockPos var0) {
      return mc.level != null && (mc.level.getBlockState(var0).is(Blocks.OBSIDIAN) || mc.level.getBlockState(var0).is(Blocks.BEDROCK));
   }

   private static AnchorPlacementFinder.AnchorPlacement createPlacement(
      BlockPos var0,
      BlockPos var1,
      Vec3 var2,
      float var3,
      float var4,
      boolean var5,
      boolean var6,
      BlockPos var7,
      float var8,
      BlockPos var9,
      Collection<BlockPos> var10
   ) {
      BlockPos var11 = var0.above();
      if (distanceTo(var2, var0) > var3 * var3) {
         return null;
      }

      Vec3 var12 = getAnchorCenter(var0);
      AABB var13 = new AABB(var12.x - 1.0, var12.y, var12.z - 1.0, var12.x + 1.0, var12.y + TEXT_12, var12.z + 1.0);
      if (distanceToBox(var2, var13) > var4 * var4) {
         return null;
      }

      BlockState var14 = mc.level.getBlockState(var0);
      BlockState var15 = mc.level.getBlockState(var11);
      ArrayList var16 = new ArrayList(2);
      if (!var15.isAir()) {
         if (!var6 || !isValidAnchor(var15, var11)) {
            return null;
         }

         var16.add(var11);
      }

      boolean var17 = !isAnchorBase(var0);
      if (var17) {
         if (!var5) {
            return null;
         }

         if (!var14.canBeReplaced()) {
            if (!var6 || !isValidAnchor(var14, var0)) {
               return null;
            }

            var16.add(var0);
         }
      }

      if (!hasEntities(var11) && (!var17 || hasSpace(var0, var16))) {
         float var18 = 0.0F;

         for (Object var20_obj : var16) {
            BlockPos var20 = (BlockPos)var20_obj;
            if (var10.contains(var20) || var20.getY() > var1.getY() + 1 || var20.getY() < var1.getY() - 4 || distanceTo(var2, var20) > var3 * var3) {
               return null;
            }

            float var21 = ExplosionUtil.getResistance(mc.level.getBlockState(var20), var20);
            if (var20.equals(var7)) {
               var21 *= 1.0F - Mth.clamp(var8, 0.0F, 1.0F);
            }

            var18 += var21;
         }

         if (var18 > TEXT_13) {
            return null;
         }

         if (var16.isEmpty()) {
            if (var17 ? !canPlace(var0, var2, var3) : BlockPlacementHelper.findPlacement(var0, var2, var3) == null) {
               return null;
            }
         } else if (BlockPlacementHelper.findClosestFace((BlockPos)var16.getFirst(), var2, var3) == null) {
            if (var16.size() != 2 || BlockPlacementHelper.findClosestFace((BlockPos)var16.getLast(), var2, var3) == null) {
               return null;
            }

            BlockPos var22 = (BlockPos)var16.removeLast();
            var16.addFirst(var22);
         }

         return new AnchorPlacementFinder.AnchorPlacement(
            var0.immutable(),
            var17,
            List.copyOf(var16),
            new PathCostEvaluator.PathNodeScore(var16.size(), var18, var16.contains(var7), var0.equals(var9), -((float)var2.distanceToSqr(var12)))
         );
      } else {
         return null;
      }
   }

   public static boolean isSolidBlock(BlockState var0) {
      return var0 != null
         && mc.level != null
         && !var0.isAir()
         && !(var0.getBlock() instanceof LiquidBlock)
         && var0.getDestroySpeed(mc.level, BlockPos.ZERO) >= 0.0F;
   }

   private static Vec3 getAnchorCenter(BlockPos var0) {
      return new Vec3(var0.getX() + TEXT_15, var0.getY() + 1, var0.getZ() + TEXT_16);
   }

   public static boolean isValidAnchor(BlockState var0) {
      return isValidAnchor(var0, BlockPos.ZERO);
   }

   private static boolean isValidAnchor(BlockState var0, BlockPos var1) {
      if (isSolidBlock(var0) && mc.player != null && !var0.is(Blocks.COBWEB) && !var0.is(Blocks.SWEET_BERRY_BUSH)) {
         float var2 = ExplosionUtil.getResistance(var0, var1);
         boolean var3 = var0.is(Blocks.OBSIDIAN) || var0.is(Blocks.CRYING_OBSIDIAN);
         boolean var4 = !mc.player.onGround();
         return var2 <= TEXT_5 && PathCostEvaluator.isBlocked(var3, var4, var3 && var4 && PlayerBoxTracker.isTracked(mc.player), var2);
      } else {
         return false;
      }
   }

   public static double distanceToBox(Vec3 var0, AABB var1) {
      return var0.distanceToSqr(Mth.clamp(var0.x, var1.minX, var1.maxX), Mth.clamp(var0.y, var1.minY, var1.maxY), Mth.clamp(var0.z, var1.minZ, var1.maxZ));
   }

   public static double distanceTo(Vec3 var0, BlockPos var1) {
      return distanceToBox(var0, new AABB(var1));
   }

   private static boolean hasEntities(BlockPos var0) {
      return !mc.level
         .getEntities(
            (Entity)null,
            new AABB(var0.getX(), var0.getY(), var0.getZ(), var0.getX() + 1, var0.getY() + 2, var0.getZ() + 1),
            var0x -> var0x.isAlive() && !var0x.isSpectator()
         )
         .isEmpty();
   }

   public static boolean isBlocked(BlockPos var0) {
      return mc.player == null
         || mc.level == null
         || mc.player.getBoundingBox().intersects(new AABB(var0))
         || !mc.level.isUnobstructed(Blocks.OBSIDIAN.defaultBlockState(), var0, CollisionContext.empty());
   }

   @Nullable
   public static Vec3 clampToCrystal(EndCrystal var0, Vec3 var1, double var2) {
      if (var0 != null && var0.isAlive()) {
         AABB var4 = var0.getBoundingBox();
         Vec3 var5 = new Vec3(
            Mth.clamp(var1.x, var4.minX + TEXT_6, var4.maxX - TEXT_7),
            Mth.clamp(var1.y, var4.minY + TEXT_8, var4.maxY - TEXT_9),
            Mth.clamp(var1.z, var4.minZ + TEXT_10, var4.maxZ - TEXT_11)
         );
         return distanceToBox(var1, var4) <= var2 * var2 ? var5 : null;
      } else {
         return null;
      }
   }

   public static boolean isSafeCrystal(EndCrystal var0, List<Player> var1, float var2, float var3, float var4, List<Player> var5) {
      if (var0 != null && var0.isAlive() && mc.player != null && mc.level != null) {
         if (getMaxDamage(var0.position(), var1) < var3) {
            return false;
         }

         float var6 = ExplosionUtil.getExposure(var0.position(), mc.player);
         return var6 < var4 && var6 <= var2 && getMaxDamage(var0.position(), var5, null, List.of(), var2) >= 0.0F;
      } else {
         return false;
      }
   }

   private static float getMaxDamage(Vec3 var0, List<Player> var1) {
      float var2 = 0.0F;

      for (Player var4 : var1) {
         if (var4.isAlive()) {
            var2 = Math.max(var2, ExplosionUtil.getExposure(var0, var4));
         }
      }

      return var2;
   }

   public static boolean canPlaceAnchor(BlockPos var0) {
      return isAnchorBase(var0) && mc.level.getBlockState(var0.above()).isAir() && !hasEntities(var0.above());
   }

   @Nullable
   public static BlockFaceTarget findPlacement(BlockPos var0, Vec3 var1, float var2) {
      return BlockPlacementHelper.findPlacement(var0, var1, var2, false);
   }

   private record AnchorPlacement(BlockPos base, boolean obsidian, List<BlockPos> digs, PathCostEvaluator.PathNodeScore cost) {
   }
}
