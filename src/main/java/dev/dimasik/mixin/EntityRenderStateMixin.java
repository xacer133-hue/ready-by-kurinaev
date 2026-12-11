package dev.dimasik.mixin;

import dev.dimasik.client.system.EntityIdAccess;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public abstract class EntityRenderStateMixin implements EntityIdAccess {
   @Unique
   private int dimasik$entityId;
   private static final int count = Integer.MIN_VALUE;

   public EntityRenderStateMixin() {
      this.dimasik$entityId = count;
   }

   @Override
   public int dimasik$getEntityId() {
      return this.dimasik$entityId;
   }

   @Override
   public void dimasik$setEntityId(int var1) {
      this.dimasik$entityId = var1;
   }
}
