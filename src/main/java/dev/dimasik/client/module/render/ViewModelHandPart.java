package dev.dimasik.client.module.render;

import net.minecraft.world.InteractionHand;

public class ViewModelHandPart {
   public InteractionHand hand;
   public ViewModelBone part;

   public ViewModelHandPart(InteractionHand hand, ViewModelBone part) {
      this.hand = hand;
      this.part = part;
   }
}
