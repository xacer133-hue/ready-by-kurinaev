package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;

public class DragonFly extends Module {
   private final SliderSetting speedXz;
   private final SliderSetting speedY;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String DRAGONFLY = "DragonFly";
   private static final String USKORYAET_POLET_FLY = "Ускоряет полет на /fly";
   private static final String SPEED_XZ = "Speed XZ";
   private static final float TEXT_12 = 1.012F;
   private static final float TEXT_22 = 0.1F;
   private static final float TEXT_32 = 5.0F;
   private static final float TEXT_42 = 0.1F;
   private static final String SPEED_Y = "Speed Y";
   private static final float TEXT_5 = 0.1F;
   private static final float TEXT_6 = 5.0F;
   private static final float TEXT_7 = 0.1F;

   public DragonFly() {
      super(DRAGONFLY, USKORYAET_POLET_FLY, Category.MOVEMENT);
      this.speedXz = new SliderSetting(SPEED_XZ, TEXT_12, TEXT_22, TEXT_32).setValue4(TEXT_42);
      this.speedY = new SliderSetting(SPEED_Y, 1.0F, TEXT_5, TEXT_6).setValue4(TEXT_7);
      this.eventListener = this::onTick;
      this.addSettings(this.speedXz, this.speedY);
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.player.getAbilities().flying) {
         RotationUtil.applyTravel(this.speedXz.getValue().floatValue(), this.speedY.getValue().floatValue());
      }
   }
}
