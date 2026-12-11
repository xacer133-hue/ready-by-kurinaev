package dev.dimasik.client.system;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class AnchorItemOption extends TotemHandler {
   private final TickCooldown tickCooldown = new TickCooldown();
   private boolean enabled = false;
   private static final String YAKOR = "Якорь";

   @Override
   public boolean shouldPlaceAnchor() {
      if (!this.autoTotem.getProverki().isOptionEnabled(YAKOR)) {
         return false;
      } else {
         BlockState var1 = BlockStateHelper.findBlock(Blocks.RESPAWN_ANCHOR, Math.round(this.autoTotem.getDistanceYakorya().getValue()));
         if (var1 != null) {
            this.tickCooldown.reset();
            this.enabled = true;
            return true;
         } else {
            return this.enabled && !this.tickCooldown.hasElapsed(this.autoTotem.getDelaySvapaYakor().getValue().intValue());
         }
      }
   }
}
