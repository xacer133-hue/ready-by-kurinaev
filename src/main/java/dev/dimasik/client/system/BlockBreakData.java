package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public class BlockBreakData extends CancellableEvent implements EventMarker {
   private BlockState blockState;
   private BlockPos blockPos;
   private BlockBreakData.BreakPhase breakPhase;
   private Direction direction;

   @Generated
   public Direction getDirection() {
      return this.direction;
   }

   @Generated
   public BlockBreakData.BreakPhase getBreakPhase() {
      return this.breakPhase;
   }

   @Generated
   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   @Generated
   public void setDirection(Direction var1) {
      this.direction = var1;
   }

   @Generated
   public void setBlockState(BlockState var1) {
      this.blockState = var1;
   }

   @Generated
   public void setBreakPhase(BlockBreakData.BreakPhase var1) {
      this.breakPhase = var1;
   }

   @Generated
   public BlockBreakData(BlockState var1, BlockPos var2, BlockBreakData.BreakPhase var3, Direction var4) {
      this.blockState = var1;
      this.blockPos = var2;
      this.breakPhase = var3;
      this.direction = var4;
   }

   @Generated
   public BlockState getBlockState() {
      return this.blockState;
   }

   @Generated
   public void setBlockPos(BlockPos var1) {
      this.blockPos = var1;
   }

   public enum BreakPhase {
      START,
      STOP;
   }
}
