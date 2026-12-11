package dev.dimasik.client.system;

import net.minecraft.world.entity.player.Player;

public final class PlayerSimulationState {
   private final WingType wingType;
   private final WingAnimator wingAnimator;
   private WingStateMachine wingStateMachine;
   private int count;
   private static final int count2 = Integer.MIN_VALUE;

   public WingAnimator getWingAnimator() {
      return this.wingAnimator;
   }

   public WingType getWingType() {
      return this.wingType;
   }

   public PlayerSimulationState(WingType var1) {
      this.count = count2;
      this.wingType = var1;
      this.wingAnimator = var1.createAnimator();
      this.wingStateMachine = new WingStateMachine.WingAirborneState();
   }

   public void update(Player var1) {
      if (var1.tickCount != this.count) {
         this.count = var1.tickCount;
         this.wingAnimator.update();
         double var2 = var1.getX() - var1.xo;
         double var4 = var1.getY() - var1.yo;
         double var6 = var1.getZ() - var1.zo;
         WingStateMachine var8 = this.wingStateMachine.advance(!var1.onGround(), var2, var4, var6, var1);
         if (var8 != this.wingStateMachine) {
            var8.accept(this.wingAnimator);
            this.wingStateMachine = var8;
         }
      }
   }
}
