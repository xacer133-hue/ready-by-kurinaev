package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.BlockBreakData;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.mixin.MultiPlayerGameModeMixin;

public class FastBreak extends Module {
   private final SliderSetting speed;
   private final EventListener<BlockBreakData> eventListener;
   private static final String FASTBREAK = "FastBreak";
   private static final String POZVOLYAET_BYSTRO_BREAK = "Позволяет быстро ломать блоки";
   private static final String SPEED = "Скорость";
   private static final float TEXT_12 = 0.8F;
   private static final float TEXT_22 = 0.1F;
   private static final float TEXT_32 = 0.1F;

   public void applySpeed(BlockBreakData var1) {
      if (mc.gameMode != null) {
         MultiPlayerGameModeMixin var2 = (MultiPlayerGameModeMixin)mc.gameMode;
         var2.setBlockBreakingCooldown(0);
         if (var2.getCurrentBreakingProgress() > this.speed.getValue()) {
            var2.setCurrentBreakingProgress(1.0F);
         }
      }
   }

   public FastBreak() {
      super(FASTBREAK, POZVOLYAET_BYSTRO_BREAK, Category.MISC);
      this.speed = new SliderSetting(SPEED, TEXT_12, TEXT_22, 1.0F).setValue4(TEXT_32);
      this.eventListener = this::applySpeed;
      this.addSettings(this.speed);
   }
}
