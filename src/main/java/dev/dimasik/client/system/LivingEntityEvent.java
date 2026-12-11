package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.LivingEntity;

public class LivingEntityEvent extends CancellableEvent implements EventMarker {
   private LivingEntity entity;

   @Generated
   protected boolean isInstance(Object var1) {
      return var1 instanceof LivingEntityEvent;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      LivingEntity var3 = this.getEntity();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Generated
   public void setEntity3(LivingEntity var1) {
      this.entity = var1;
   }

   @Generated
   public LivingEntity getEntity() {
      return this.entity;
   }

   @Generated
   public LivingEntityEvent(LivingEntity var1) {
      this.entity = var1;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof LivingEntityEvent var2)) {
         return false;
      } else {
         if (!var2.isInstance(this)) {
            return false;
         }

         LivingEntity var3 = this.getEntity();
         LivingEntity var4 = var2.getEntity();
         return var3 == null ? var4 == null : var3.equals(var4);
      }
   }

   @Generated
   @Override
   public String toString() {
      return this.getEntity() + "";
   }
}
