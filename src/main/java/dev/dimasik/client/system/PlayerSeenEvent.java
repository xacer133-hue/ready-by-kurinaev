package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.LivingEntity;

public class PlayerSeenEvent implements EventMarker {
   private final LivingEntity entity;
   private final float value;

   @Generated
   public PlayerSeenEvent(LivingEntity var1, float var2) {
      this.entity = var1;
      this.value = var2;
   }

   @Generated
   public LivingEntity getEntity() {
      return this.entity;
   }

   @Generated
   public float getValue() {
      return this.value;
   }
}
