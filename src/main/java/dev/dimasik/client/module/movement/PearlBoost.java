package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PlayerPositionEvent;
import dev.dimasik.client.system.EventListener;

public class PearlBoost extends Module {
   private final SliderSetting valueBusta;
   private final EventListener<PlayerPositionEvent> eventListener;
   private static final String PEARLBOOST = "PearlBoost";
   private static final String UVELICHIVAET_BUST_ENDER = "Увеличивает буст эндер-жемчуга по Y";
   private static final String VALUE_BUSTA = "Значение буста";
   private static final float TEXT_12 = 1.2F;
   private static final float TEXT_22 = 3.0F;
   private static final float TEXT_32 = 0.1F;

   public void boost(PlayerPositionEvent var1) {
      mc.player.setPosRaw(mc.player.getX(), mc.player.getY() + this.valueBusta.getValue().floatValue(), mc.player.getZ());
   }

   public PearlBoost() {
      super(PEARLBOOST, UVELICHIVAET_BUST_ENDER, Category.MOVEMENT);
      this.valueBusta = new SliderSetting(VALUE_BUSTA, TEXT_12, 0.0F, TEXT_22).setValue4(TEXT_32);
      this.eventListener = this::boost;
      this.addSettings(this.valueBusta);
   }
}
