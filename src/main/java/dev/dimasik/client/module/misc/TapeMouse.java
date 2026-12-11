package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;

public class TapeMouse extends Module {
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private static final String TAPEMOUSE = "TapeMouse";
   private static final String AVTOMATICHESKIY_KLIK_LEVOY = "Автоматический клик левой кнопкой мыши";
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_22 = 0.9F;

   public TapeMouse() {
      super(TAPEMOUSE, AVTOMATICHESKIY_KLIK_LEVOY, Category.MISC);
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.player.getAttackStrengthScale(TEXT_12) > TEXT_22 && !mc.player.isUsingItem()) {
         mc.gameMode.attack(mc.player, mc.crosshairPickEntity);
      }
   }
}
