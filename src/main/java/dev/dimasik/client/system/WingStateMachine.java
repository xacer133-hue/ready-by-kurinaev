package dev.dimasik.client.system;

import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

public abstract class WingStateMachine {
   public static final int TEXT_2 = 2;
   private final int count;
   private final Consumer<WingAnimator> consumer;
   private int count2;

   protected WingStateMachine createInitialState() {
      return new WingStateMachine.WingDiveState();
   }

   public final void accept(WingAnimator var1) {
      this.consumer.accept(var1);
   }

   protected WingStateMachine createAirborneState() {
      return new WingStateMachine.WingAirborneState();
   }

   private WingStateMachine resolveState(boolean var1, double var2, double var4, double var6, Player var8) {
      if (var1) {
         return var4 < 0.0 && var8.getXRot() >= this.computePitch(var2, var4, var6) ? this.createInitialState() : this.createTransition();
      } else {
         return var4 < 0.0 ? this.create(var8) : this.getStateMachine(var4);
      }
   }

   protected WingStateMachine(int var1, Consumer<WingAnimator> var2) {
      this.count = var1;
      this.consumer = var2;
   }

   protected WingStateMachine(Consumer<WingAnimator> var1) {
      this(2, var1);
   }

   protected WingStateMachine createIdleState() {
      return new WingStateMachine.WingIdleState();
   }

   protected WingStateMachine getStateMachine(double var1) {
      return this.createAirborneState();
   }

   public final WingStateMachine advance(boolean var1, double var2, double var4, double var6, Player var8) {
      return this.count2++ > this.count ? this.resolveState(var1, var2, var4, var6, var8) : this;
   }

   protected WingStateMachine createTransitionState() {
      return new WingStateMachine.WingStateTransition();
   }

   protected WingStateMachine createTransition() {
      return new WingStateMachine.WingPoseTransition();
   }

   private float computePitch(double var1, double var3, double var5) {
      return MathUtil.scale((float)(-Math.atan2(var3, Math.sqrt(var1 * var1 + var5 * var5))));
   }

   protected WingStateMachine create(Player var1) {
      return this.createTransitionState();
   }

   public static final class WingDiveState extends WingStateMachine {
      public WingDiveState() {
         super(WingAnimator::reset23);
      }

      @Override
      protected WingStateMachine createTransition() {
         return new WingStateMachine.WingPoseTransition(6);
      }

      @Override
      protected WingStateMachine createInitialState() {
         return this;
      }
   }

   public static final class WingStateTransition extends WingStateMachine {
      public WingStateTransition() {
         super(WingAnimator::applyBobbing);
      }

      @Override
      protected WingStateMachine createTransitionState() {
         return this;
      }
   }

   public static final class WingPoseTransition extends WingStateMachine {
      public WingPoseTransition() {
         this(2);
      }

      public WingPoseTransition(int var1) {
         super(var1, WingAnimator::setValue10);
      }

      @Override
      protected WingStateMachine getStateMachine(double var1) {
         return var1 >= 0.0 ? this.createInitialState() : super.getStateMachine(var1);
      }

      @Override
      protected WingStateMachine createTransition() {
         return this;
      }
   }

   public static final class WingAirborneState extends WingStateMachine {
      public static final double TEXT_1 = 0.25;

      public WingAirborneState() {
         super(WingAnimator::setValue12);
      }

      @Override
      protected WingStateMachine create(Player var1) {
         BlockPos var2 = BlockPos.containing(var1.getX(), var1.getY() - TEXT_1, var1.getZ());
         return var1.level().getBlockState(var2).isAir() && var1.level().getBlockState(var2.below()).isAir() ? super.create(var1) : this.createAirborneState();
      }

      @Override
      protected WingStateMachine createAirborneState() {
         return this;
      }
   }

   public static final class WingIdleState extends WingStateMachine {
      public WingIdleState() {
         super(WingAnimator::update5);
      }

      @Override
      protected WingStateMachine createIdleState() {
         return this;
      }
   }
}
