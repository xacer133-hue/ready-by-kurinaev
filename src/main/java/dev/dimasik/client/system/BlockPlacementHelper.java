package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.NoInteract;
import dev.dimasik.mixin.BlockStatePredictionHandlerMixin;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class BlockPlacementHelper implements MinecraftAccess {
   private static final double amount = Double.MAX_VALUE;
   private static final double amount2 = Double.MAX_VALUE;

   public static BlockFaceTarget findPlacement(BlockPos var0, Vec3 var1, double var2) {
      if (!AnchorPlacementFinder.isAnchorBase(var0)) {
         return null;
      }

      BlockFaceTarget var4 = raycastFace(var0, Direction.UP, var1, clampReachDistance(var2));
      return var4 != null ? var4 : findClosestFace(var0, var1, var2);
   }

   private static boolean matches(BlockFaceTarget var0, BlockHitResult var1) {
      return var1 != null && var1.getType() == Type.BLOCK && var1.getBlockPos().equals(var0.neighbor()) && var1.getDirection() == var0.side();
   }

   public static boolean canPlaceAt(BlockPos var0, BlockHitResult var1, ItemStack var2) {
      if (var1 != null && mc.player != null && mc.level != null && !var2.isEmpty()) {
         BlockPlaceContext var3 = new BlockPlaceContext(mc.player, InteractionHand.MAIN_HAND, var2, var1);
         return var3.getClickedPos().equals(var0) && var3.canPlace();
      } else {
         return false;
      }
   }

   public static BlockHitResult raycastPlacement(BlockFaceTarget var0, double var1, AimTargetEvent.AimTargetUpdateEvent var3) {
      if (var0 != null && mc.player != null && mc.level != null && !hasPendingBlockState(var0.neighbor())) {
         double var4 = clampReachDistance(var1);
         if (!(var4 <= 0.0) && !var3.getEnabled()) {
            Vec3 var6 = var3.getPosition().add(0.0, mc.player.getEyeHeight(), 0.0);
            Vec3 var7 = Vec3.directionFromRotation(var3.getValue2(), var3.getValue());
            BlockPos var8 = var0.neighbor();
            BlockHitResult var9 = mc.level.getBlockState(var8).getShape(mc.level, var8).clip(var6, var6.add(var7.scale(var4)), var8);
            return matches(var0, var9) && var6.distanceToSqr(var9.getLocation()) <= var4 * var4 ? var9 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static double clampReachDistance(double var0) {
      return mc.player == null ? 0.0 : Math.max(0.0, Math.min(var0, mc.player.blockInteractionRange()));
   }

   public static int getLatency() {
      if (mc.player != null && mc.getConnection() != null) {
         PlayerInfo var0 = mc.getConnection().getPlayerInfo(mc.player.getUUID());
         int var1 = var0 == null ? 0 : Math.max(0, var0.getLatency());
         return Mth.clamp(12 + (var1 + 49) / 50 * 2, 12, 60);
      } else {
         return 20;
      }
   }

   public static BlockFaceTarget findPlacement(BlockPos var0, Vec3 var1, double var2, boolean var4) {
      if (mc.level != null && mc.player != null && mc.level.getBlockState(var0).canBeReplaced()) {
         BlockFaceTarget var5 = null;
         double var6 = amount;
         ItemStack var8 = (var4 ? Items.COBWEB : Items.OBSIDIAN).getDefaultInstance();

         for (Direction var12 : Direction.values()) {
            BlockPos var13 = var0.relative(var12.getOpposite());
            BlockState var14 = mc.level.getBlockState(var13);
            if (!var14.canBeReplaced() && !var14.isAir() && (var4 || !var14.is(Blocks.COBWEB)) && !canInteract(var13)) {
               BlockFaceTarget var15 = raycastFace(var13, var12, var1, clampReachDistance(var2));
               if (var15 != null && canPlace(var0, var15, var8) && var1.distanceToSqr(var15.hitVec()) < var6) {
                  var5 = var15;
                  var6 = var1.distanceToSqr(var15.hitVec());
               }
            }
         }

         return var5;
      } else {
         return null;
      }
   }

   public static BlockFaceTarget findClosestFace(BlockPos var0, Vec3 var1, double var2) {
      if (mc.level != null && mc.player != null) {
         BlockFaceTarget var4 = null;
         double var5 = amount2;

         for (Direction var10 : Direction.values()) {
            BlockFaceTarget var11 = raycastFace(var0, var10, var1, clampReachDistance(var2));
            if (var11 != null && var1.distanceToSqr(var11.hitVec()) < var5) {
               var4 = var11;
               var5 = var1.distanceToSqr(var11.hitVec());
            }
         }

         return var4;
      } else {
         return null;
      }
   }

   private static BlockFaceTarget raycastFace(BlockPos var0, Direction var1, Vec3 var2, double var3) {
      return hasPendingBlockState(var0) ? null : ShapeRayTracer.traceShape(mc.level.getBlockState(var0).getShape(mc.level, var0), var0, var1, var2, var3);
   }

   public static boolean canPlace(BlockPos var0, BlockFaceTarget var1, ItemStack var2) {
      return var1 != null && canPlaceAt(var0, new BlockHitResult(var1.hitVec(), var1.side(), var1.neighbor(), var1.inside()), var2);
   }

   public static boolean hasPendingBlockState(BlockPos var0) {
      return mc.level != null
         && ((BlockStatePredictionHandlerMixin)mc.level.getBlockStatePredictionHandler()).dimasik$getPendingBlockStates().containsKey(var0.asLong());
   }

   private BlockPlacementHelper() {
   }

   private static boolean canInteract(BlockPos var0) {
      if (mc.player.isSecondaryUseActive()) {
         return false;
      }

      BlockState var1 = mc.level.getBlockState(var0);
      Block var2 = var1.getBlock();
      NoInteract var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNoInteract();
      return var1.getMenuProvider(mc.level, var0) != null
         || var2 instanceof DoorBlock
         || var2 instanceof TrapDoorBlock
         || var2 instanceof FenceGateBlock
         || var2 instanceof ButtonBlock
         || var2 instanceof BedBlock
         || var2 instanceof LeverBlock
         || var2 instanceof CakeBlock
         || var2 instanceof NoteBlock
         || var2 instanceof RespawnAnchorBlock
         || var1.is(Blocks.ENDER_CHEST)
         || var1.is(Blocks.JUKEBOX)
         || var3 != null && var3.isEnabled() && var2 instanceof FenceBlock;
   }
}
