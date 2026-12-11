package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;

public class EntityRenderEvent implements EventMarker {
   private final Entity entity;
   private final EntityRenderState entityRenderState;

   @Generated
   public EntityRenderEvent(Entity var1, EntityRenderState var2) {
      this.entity = var1;
      this.entityRenderState = var2;
   }

   @Generated
   public EntityRenderState getEntityRenderState() {
      return this.entityRenderState;
   }

   @Generated
   public Entity getEntity() {
      return this.entity;
   }
}
