package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class AttackEntityEvent extends CancellableEvent implements EventMarker {
   private final Player player;
   private final Entity entity;

   @Generated
   public Entity getEntity() {
      return this.entity;
   }

   @Generated
   public AttackEntityEvent(Player var1, Entity var2) {
      this.player = var1;
      this.entity = var2;
   }

   @Generated
   public Player getPlayer() {
      return this.player;
   }
}
