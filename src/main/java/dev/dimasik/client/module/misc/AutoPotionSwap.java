package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;

public class AutoPotionSwap extends Module {
   private int count = 0;
   private final EventListener<PlayerTickEvent> eventListener = this::tick;
   private static final String AUTOPOTIONSWAP = "AutoPotionSwap";

   public void tick(PlayerTickEvent var1) {
   }

   private void setCount(int var1) {
      this.count = var1;
   }

   public AutoPotionSwap() {
      super(AUTOPOTIONSWAP, "", Category.MISC);
   }
}
