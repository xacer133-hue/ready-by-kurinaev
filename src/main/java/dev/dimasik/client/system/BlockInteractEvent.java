package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public class BlockInteractEvent extends CancellableEvent implements EventMarker {
   private final LocalPlayer player;
   private final InteractionHand interactionHand;
   private final BlockHitResult blockHitResult;

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof BlockInteractEvent var2)) {
         return false;
      } else {
         if (!var2.isBlockInteract(this)) {
            return false;
         }

         LocalPlayer var3 = this.getPlayer();
         LocalPlayer var4 = var2.getPlayer();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            InteractionHand var5 = this.getInteractionHand();
            InteractionHand var6 = var2.getInteractionHand();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
               BlockHitResult var7 = this.getBlockHitResult();
               BlockHitResult var8 = var2.getBlockHitResult();
               return var7 == null ? var8 == null : var7.equals(var8);
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean isBlockInteract(Object var1) {
      return var1 instanceof BlockInteractEvent;
   }

   @Generated
   public InteractionHand getInteractionHand() {
      return this.interactionHand;
   }

   @Generated
   public LocalPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public BlockHitResult getBlockHitResult() {
      return this.blockHitResult;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      LocalPlayer var3 = this.getPlayer();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      InteractionHand var4 = this.getInteractionHand();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      BlockHitResult var5 = this.getBlockHitResult();
      return var2 * 59 + (var5 == null ? 43 : var5.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "" + this.getPlayer() + this.getInteractionHand() + this.getBlockHitResult();
   }

   @Generated
   public BlockInteractEvent(LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      this.player = var1;
      this.interactionHand = var2;
      this.blockHitResult = var3;
   }
}
