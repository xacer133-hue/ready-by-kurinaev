package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.Entity;

public class EntityLeaveEvent implements EventMarker {
   private Entity entity;

   @Generated
   public void setEntity4(Entity var1) {
      this.entity = var1;
   }

   @Generated
   public EntityLeaveEvent(Entity var1) {
      this.entity = var1;
   }

   @Generated
   public Entity getEntity() {
      return this.entity;
   }
}
