package dev.dimasik.client.system;

import net.minecraft.core.BlockPos;

public class DeathCoords extends ClientListener {
   private boolean enabled;
   private final EventListener<PlayerTickEvent> eventListener = this::handleTick;

   private void handleTick(PlayerTickEvent var1) {
      if (mc.player != null) {
         if (mc.player.getHealth() <= 0.0F) {
            if (!this.enabled) {
               this.enabled = true;
               BlockPos var2 = mc.player.blockPosition();
               ChatUtil.sendChatMessage("" + var2.getX() + var2.getY() + var2.getZ());
            }
         } else {
            this.enabled = false;
         }
      }
   }
}
