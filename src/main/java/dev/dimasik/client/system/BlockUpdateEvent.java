package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.core.BlockPos;

public class BlockUpdateEvent extends CancellableEvent implements EventMarker {
   public BlockPos blockPos;

   @Generated
   public BlockUpdateEvent(BlockPos var1) {
      this.blockPos = var1;
   }

   @Generated
   public BlockPos getBlockPos() {
      return this.blockPos;
   }
}
