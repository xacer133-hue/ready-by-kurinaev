package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.InteractEvent;
import net.minecraft.world.entity.LivingEntity;

public class AutoShift extends Module {
   private final SliderSetting delay;
   private final Stopwatch stopwatch;
   private boolean enabled3;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final String AUTOSHIFT = "AutoShift";
   private static final String AVTOMATICHESKI_PRISEDAET_PRI = "Автоматически приседает при ударе";
   private static final String DELAY = "Задержка";
   private static final float TEXT_12 = 100.0F;
   private static final float TEXT_22 = 500.0F;
   private static final float TEXT_32 = 10.0F;

   private void releaseShift() {
      if (this.enabled3) {
         if (mc.options != null) {
            mc.options.keyShift.setDown(false);
         }

         this.enabled3 = false;
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.enabled3) {
         if (this.stopwatch.hasElapsed2(this.delay.getValue().longValue())) {
            this.releaseShift();
         } else {
            mc.options.keyShift.setDown(true);
         }
      }
   }

   public AutoShift() {
      super(AUTOSHIFT, AVTOMATICHESKI_PRISEDAET_PRI, Category.COMBAT);
      this.delay = new SliderSetting(DELAY, TEXT_12, 0.0F, TEXT_22).setValue4(TEXT_32);
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onInteract;
      this.eventListener2 = this::onTick;
      this.addSettings(this.delay);
   }

   private void onInteract(InteractEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
            if (var1.getEntity() instanceof LivingEntity var2 && var2.isAlive()) {
               mc.options.keyShift.setDown(true);
               this.enabled3 = true;
               this.stopwatch.reset();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.releaseShift();
   }
}
