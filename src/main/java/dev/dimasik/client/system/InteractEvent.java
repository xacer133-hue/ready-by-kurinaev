package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class InteractEvent implements EventMarker {
   private final Player player;
   private final Entity entity;
   private final InteractEvent.InteractPhase interactPhase;

   @Generated
   public InteractEvent(Player var1, Entity var2, InteractEvent.InteractPhase var3) {
      this.player = var1;
      this.entity = var2;
      this.interactPhase = var3;
   }

   @Generated
   public Entity getEntity() {
      return this.entity;
   }

   @Generated
   public Player getPlayer() {
      return this.player;
   }

   @Generated
   public InteractEvent.InteractPhase getInteractPhase() {
      return this.interactPhase;
   }

   public enum InteractPhase {
      PRE,
      POST;
   }
}
