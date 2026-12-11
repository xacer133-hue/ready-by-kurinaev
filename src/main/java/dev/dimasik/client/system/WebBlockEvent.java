package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public class WebBlockEvent extends CancellableEvent implements EventMarker {
   private final Vec3 position;
   private final BlockPos blockPos;

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   @Generated
   public WebBlockEvent(Vec3 var1, BlockPos var2) {
      this.position = var1;
      this.blockPos = var2;
   }

   @Generated
   public BlockPos getBlockPos() {
      return this.blockPos;
   }
}
