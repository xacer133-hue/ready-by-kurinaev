package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PlacementBlocker;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Rotation;
import dev.dimasik.client.system.MouseSensitivityModel;
import dev.dimasik.mixin.MultiPlayerGameModeMixin;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class Blocker extends Module {
   private static final int TEXT_5 = 3;
   private static final int TEXT_6 = 40;
   private static final float TEXT_7 = 180.0F;
   private static final double TEXT_8 = 6.0;
   private final EventListener<PlayerTickEvent> eventListener = this::tick;
   private final Blocker.BlockerRotation blockerRotation = new Blocker.BlockerRotation();
   private final PlacementBlocker placementBlocker = new PlacementBlocker();
   private BlockPos blockPos;
   private BlockPos blockPos2;
   private int count = -1;
   private static final String BLOCKER = "Blocker";
   private static final String ZASTRAIVAET_NOGI_OBSIDIANOM = "Застраивает ноги обсидианом со всех сторон чтоб не бахали ";
   private static final double TEXT_9 = 36.0;
   private static final double TEXT_10 = 6.0;
   private static final double TEXT_11 = 0.5;
   private static final double TEXT_12 = 0.5;
   private static final double TEXT_13 = 0.5;
   private static final double TEXT_14 = 0.5;
   private static final double TEXT_15 = 0.5;
   private static final double TEXT_16 = 0.5;
   private static final double TEXT_17 = 36.0;
   private static final float TEXT_18 = 90.0F;
   private static final float TEXT_19 = -90.0F;
   private static final float TEXT_20 = 90.0F;

   private boolean canBlock(BlockPos var1, int var2) {
      BlockPos var3 = this.findSupportBlock(var1);
      if (var3 == null) {
         return false;
      }

      Direction var4 = this.getDirection(var1, var3);
      Vec3 var5 = new Vec3(
         var3.getX() + TEXT_11 + var4.getStepX() * TEXT_12, var3.getY() + TEXT_13 + var4.getStepY() * TEXT_14, var3.getZ() + TEXT_15 + var4.getStepZ() * TEXT_16
      );
      if (mc.player.getEyePosition().distanceToSqr(var5) > TEXT_17) {
         return false;
      }

      this.setTarget(var5);
      this.rememberSlot();
      if (mc.player.getInventory().selected != var2) {
         mc.player.getInventory().selected = var2;
         mc.gameMode.ensureHasSentCarriedItem();
      }

      InteractionResult var6 = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, new BlockHitResult(var5, var4, var3, false));
      if (var6.consumesAction()) {
         mc.player.swing(InteractionHand.MAIN_HAND);
      }

      this.restoreSlot();
      return var6.consumesAction();
   }

   private Direction getDirection(BlockPos var1, BlockPos var2) {
      if (var2.equals(var1.below())) {
         return Direction.UP;
      } else if (var2.equals(var1.above())) {
         return Direction.DOWN;
      } else if (var2.equals(var1.north())) {
         return Direction.SOUTH;
      } else if (var2.equals(var1.south())) {
         return Direction.NORTH;
      } else if (var2.equals(var1.west())) {
         return Direction.EAST;
      } else {
         return var2.equals(var1.east()) ? Direction.WEST : Direction.UP;
      }
   }

   private void restoreSlot() {
      if (this.count != -1 && mc.player != null && mc.gameMode != null) {
         if (mc.player.getInventory().selected != this.count) {
            mc.player.getInventory().selected = this.count;
            mc.gameMode.ensureHasSentCarriedItem();
         }

         this.count = -1;
      }
   }

   private Vector2f getRotation(Vec3 var1) {
      Vec3 var2 = var1.subtract(mc.player.getEyePosition());
      double var3 = Math.hypot(var2.x, var2.z);
      float var5 = (float)Math.toDegrees(Math.atan2(var2.z, var2.x)) - TEXT_18;
      float var6 = (float)(-Math.toDegrees(Math.atan2(var2.y, var3)));
      return new Vector2f(Mth.wrapDegrees(var5), Mth.clamp(var6, TEXT_19, TEXT_20));
   }

   public Blocker() {
      super(BLOCKER, ZASTRAIVAET_NOGI_OBSIDIANOM, Category.COMBAT);
   }

   public boolean hasTarget() {
      return this.blockPos2 != null;
   }

   @Override
   public void onDisable() {
      if (mc.gameMode != null && mc.gameMode.isDestroying()) {
         mc.gameMode.stopDestroyBlock();
      }

      this.restoreSlot();
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.blockerRotation);
      this.placementBlocker.reset();
      this.blockPos = null;
      this.blockPos2 = null;
      super.onDisable();
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null && this.blockPos != null) {
         BlockPos[] var2 = this.getNeighborPositions();
         if (!this.isAllObsidian(var2)) {
            int var3 = this.findObsidianSlot();
            if (var3 != -1) {
               if (this.blockPos2 != null) {
                  BlockState var4 = mc.level.getBlockState(this.blockPos2);
                  if (!var4.is(Blocks.OBSIDIAN) && !var4.canBeReplaced()) {
                     if (this.isSolidBlock(var4, this.blockPos2)) {
                        this.place(this.blockPos2, var4);
                        return;
                     }

                     this.blockPos2 = null;
                  } else {
                     BlockPos var5 = this.blockPos2;
                     if (mc.gameMode.isDestroying()) {
                        mc.gameMode.stopDestroyBlock();
                     }

                     this.blockPos2 = null;
                     this.restoreSlot();
                     if (var4.canBeReplaced() && this.canBlock(var5, var3)) {
                        return;
                     }
                  }
               }

               for (BlockPos var7 : var2) {
                  BlockState var8 = mc.level.getBlockState(var7);
                  if (!var8.is(Blocks.OBSIDIAN)) {
                     if (!var8.canBeReplaced()) {
                        if (this.isSolidBlock(var8, var7)) {
                           this.blockPos2 = var7.immutable();
                           this.place(this.blockPos2, var8);
                           return;
                        }
                     } else if (this.canBlock(var7, var3)) {
                        return;
                     }
                  }
               }

               if (this.isAllObsidian(var2)) {
               }
            }
         }
      }
   }

   private void setTarget(Vec3 var1) {
      this.blockerRotation.setPosition(var1);
      this.blockerRotation.setOffset(this.getRotation(var1));
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.blockerRotation, 3, 40);
   }

   private BlockPos findSupportBlock(BlockPos var1) {
      BlockPos[] var2 = new BlockPos[]{var1.below(), var1.north(), var1.south(), var1.west(), var1.east(), var1.above()};

      for (BlockPos var6 : var2) {
         BlockState var7 = mc.level.getBlockState(var6);
         if (!var7.isAir() && var7.isRedstoneConductor(mc.level, var6)) {
            return var6;
         }
      }

      return null;
   }

   private void place(BlockPos var1, BlockState var2) {
      Vec3 var3 = Vec3.atCenterOf(var1);
      if (!(mc.player.getEyePosition().distanceToSqr(var3) > TEXT_9)) {
         this.setTarget(var3);
         int var4 = InventorySlots.findBestTool(var2);
         if (var4 >= 0 && var4 <= 8) {
            this.rememberSlot();
            if (mc.player.getInventory().selected != var4) {
               mc.player.getInventory().selected = var4;
               mc.gameMode.ensureHasSentCarriedItem();
            }
         }

         this.placementBlocker.setBlock(var1);

         BlockHitResult var5;
         try {
            var5 = this.placementBlocker.checkPlacement(var1, TEXT_10);
         } finally {
            this.placementBlocker.reset();
         }

         if (var5 != null) {
            ((MultiPlayerGameModeMixin)mc.gameMode).setBlockBreakingCooldown(0);
            boolean var6 = mc.gameMode.continueDestroyBlock(var1, var5.getDirection());
            if (var6) {
               mc.player.swing(InteractionHand.MAIN_HAND);
            }

            if (mc.level.getBlockState(var1).canBeReplaced()) {
               this.blockPos2 = null;
               this.restoreSlot();
               int var7 = this.findObsidianSlot();
               if (var7 != -1) {
                  this.canBlock(var1, var7);
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.blockPos = mc.player == null ? null : mc.player.blockPosition().immutable();
      this.blockPos2 = null;
      this.count = -1;
      super.onEnable();
   }

   private void rememberSlot() {
      if (this.count == -1 && mc.player != null) {
         this.count = mc.player.getInventory().selected;
      }
   }

   private boolean isSolidBlock(BlockState var1, BlockPos var2) {
      return !var1.isAir() && var1.getFluidState().isEmpty() && var1.getDestroySpeed(mc.level, var2) >= 0.0F && !var1.is(Blocks.BEDROCK);
   }

   private int findObsidianSlot() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (mc.player.getInventory().getItem(var1).is(Items.OBSIDIAN)) {
            return var1;
         }
      }

      return -1;
   }

   private boolean isAllObsidian(BlockPos[] var1) {
      for (BlockPos var5 : var1) {
         BlockState var6 = mc.level.getBlockState(var5);
         if (!var6.is(Blocks.OBSIDIAN) && !var6.is(Blocks.BEDROCK)) {
            return false;
         }
      }

      return true;
   }

   private BlockPos[] getNeighborPositions() {
      return new BlockPos[]{this.blockPos.below(), this.blockPos.north(), this.blockPos.south(), this.blockPos.west(), this.blockPos.east()};
   }

   private static final class BlockerRotation extends Rotation {
      public final Vector2f offset = new Vector2f();
      public static final float TEXT_1 = 180.0F;
      public static final float TEXT_2 = 180.0F;
      public static final float TEXT_3 = -90.0F;
      public static final float TEXT_4 = 90.0F;

      @Override
      public Vector2f getRotationOffset() {
         return new Vector2f(this.offset);
      }

      public BlockerRotation() {
         super(null);
         this.setEnabled(false);
      }

      @Override
      public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
         float var3 = Mth.wrapDegrees(var2.x - var1.x);
         float var4 = var2.y - var1.y;
         float var5 = Math.abs(var3) + Math.abs(var4);
         float var6 = var5 == 0.0F ? 0.0F : Math.abs(var3 / var5) * TEXT_1;
         float var7 = var5 == 0.0F ? 0.0F : Math.abs(var4 / var5) * TEXT_2;
         float var8 = var1.x + this.scaleSensitivity(Mth.clamp(var3, -var6, var6));
         float var9 = Mth.clamp(var1.y + this.scaleSensitivity(Mth.clamp(var4, -var7, var7)), TEXT_3, TEXT_4);
         return new Vector2f(var8, var9);
      }

      public void setOffset(Vector2f var1) {
         this.offset.set(var1);
      }

      public float scaleSensitivity(float var1) {
         float var2 = MouseSensitivityModel.getSensitivity3();
         return var2 <= 0.0F ? var1 : MouseSensitivityModel.toSliderValue(var1) * var2;
      }
   }
}
