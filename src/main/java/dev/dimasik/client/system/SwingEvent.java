package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.InteractionHand;

public class SwingEvent extends CancellableEvent implements EventMarker {
   private InteractionHand interactionHand;
   private int count;

   @Generated
   public void setInteractionHand(InteractionHand var1) {
      this.interactionHand = var1;
   }

   @Generated
   public SwingEvent(InteractionHand var1, int var2) {
      this.interactionHand = var1;
      this.count = var2;
   }

   @Generated
   public void setCount(int var1) {
      this.count = var1;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public InteractionHand getInteractionHand() {
      return this.interactionHand;
   }
}
