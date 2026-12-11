package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.FlyMotionTracker;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.RotationRequest;

public class BlockFly extends Module {
   private final SliderSetting delay;
   private final Stopwatch stopwatch;
   private final EventListener<RotationRequest> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final String BLOCKFLY = "BlockFly";
   private static final String POZVOLYAET_LETAT_BLOKAMI = "Позволяет летать блоками на RW";
   private static final String DELAY = "Задержка";
   private static final float TEXT_12 = 500.0F;
   private static final float TEXT_22 = 500.0F;
   private static final float TEXT_32 = 50.0F;

   public BlockFly() {
      super(BLOCKFLY, POZVOLYAET_LETAT_BLOKAMI, Category.MOVEMENT);
      this.delay = new SliderSetting(DELAY, TEXT_12, 0.0F, TEXT_22).setValue4(TEXT_32);
      this.stopwatch = new Stopwatch();
      this.eventListener = this::disableRotation;
      this.eventListener2 = this::tick;
      this.addSettings(this.delay);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.stopwatch.reset();
      FlyMotionTracker.reset();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (mc.player != null) {
         mc.player.noPhysics = false;
      }

      FlyMotionTracker.reset();
   }

   private void disableRotation(RotationRequest var1) {
      if (this.isEnabled()) {
         var1.setEnabled6(false);
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (this.isEnabled() && mc.player != null && mc.level != null && mc.gameMode != null) {
         boolean var2 = mc.options.keyUp.isDown();
         boolean var3 = mc.options.keyJump.isDown();
         boolean var4 = mc.options.keyShift.isDown();
         if (!mc.player.onGround()) {
            double var5 = (var3 ? 1.0 : 0.0) - (var4 ? 1.0 : 0.0);
            if (var2 || var5 != 0.0) {
               if (this.stopwatch.hasElapsed(this.delay.getValue().longValue())) {
                  double var7 = Math.toRadians(mc.player.getYRot());
                  double var9 = var2 ? -Math.sin(var7) : 0.0;
                  double var11 = var2 ? Math.cos(var7) : 0.0;
                  if (mc.options.getCameraType().isFirstPerson()) {
                     FlyMotionTracker.update(mc.player);
                  } else {
                     FlyMotionTracker.reset();
                  }

                  mc.player.setPos(mc.player.getX() + var9, mc.player.getY() + var5, mc.player.getZ() + var11);
                  this.stopwatch.reset();
               }
            }
         }
      }
   }
}
