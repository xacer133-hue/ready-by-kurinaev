package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import net.minecraft.util.Mth;

public class Timer extends Module {
   private static final Timer.TimerAimListener timerAimListener = new Timer.TimerAimListener();
   private final SliderSetting speed;
   private final CheckboxSetting umnyy;
   private final SliderSetting speedUbyvaniya;
   public static float value = Timer.TEXT_9;
   public static float value2 = 0.0F;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private final EventListener<PlayerTickEvent.PlayerTickUpdateEvent> eventListener2;
   private static final String TIMER = "Timer";
   private static final String USKORYAET_VAS_NEKOTOROE = "Ускоряет вас на некоторое время";
   private static final String SPEED = "Скорость";
   private static final float TEXT_12 = 1.8F;
   private static final float TEXT_22 = 5.0F;
   private static final float TEXT_32 = 0.1F;
   private static final String UMNYY = "Умный";
   private static final String SPEED_UBYVANIYA = "Скорость убывания";
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_5 = 3.0F;
   private static final float TEXT_6 = 0.1F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 100.0F;

   public Timer() {
      super(TIMER, USKORYAET_VAS_NEKOTOROE, Category.MOVEMENT);
      this.speed = new SliderSetting(SPEED, TEXT_12, 1.0F, TEXT_22).setValue4(TEXT_32);
      this.umnyy = new CheckboxSetting(UMNYY, true);
      this.speedUbyvaniya = new SliderSetting(SPEED_UBYVANIYA, 1.0F, TEXT_42, TEXT_5).setValue4(TEXT_6).visibleWhen(this.umnyy::getValue);
      this.eventListener2 = this::updateTimer;
      this.addSettings(this.speed, this.umnyy, this.speedUbyvaniya);
      DimasikClient.getDimasikClient().getEventBus().registerListener(timerAimListener);
   }

   @Override
   public void onDisable() {
      TimerSpeed.setValue(1.0F);
      super.onDisable();
   }

   public void update(float var1, float var2, float var3, float var4, float var5) {
      if (this.matchesState(var3, var4, var5, var1, var2)) {
         value2 += 2.0F;
      } else if (this.isEnabled()) {
         value2 = value2 - this.speed.getValue() * 2.0F * this.speedUbyvaniya.getValue();
      }

      value2 = Mth.clamp(value2, 0.0F, value);
      this.value3 = var3;
      this.value4 = var4;
      this.value5 = var5;
      this.value6 = var1;
      this.value7 = var2;
   }

   private boolean matchesState(float var1, float var2, float var3, float var4, float var5) {
      return var1 == this.value3 && var2 == this.value4 && var3 == this.value5 && var4 == this.value6 && var5 == this.value7;
   }

   public void updateTimer(PlayerTickEvent.PlayerTickUpdateEvent var1) {
      if (this.umnyy.getValue()) {
         if (value2 > TEXT_7) {
            TimerSpeed.setValue(this.speed.getValue());
         } else {
            TimerSpeed.setValue(1.0F);
         }

         if (value2 < TEXT_8) {
            this.toggle();
         }
      } else {
         TimerSpeed.setValue(this.speed.getValue());
      }
   }

   public static class TimerAimListener implements MinecraftAccess {
      public final EventListener<AimTargetEvent> eventListener = this::applyTimer;

      public void applyTimer(AimTargetEvent var1) {
         if (mc.player != null) {
            Timer var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getTimer();
            if (var2 != null) {
               var2.update(var1.getValue(), var1.getValue2(), (float)var1.getPosition().x, (float)var1.getPosition().y, (float)var1.getPosition().z);
            }
         }
      }
   }
}
