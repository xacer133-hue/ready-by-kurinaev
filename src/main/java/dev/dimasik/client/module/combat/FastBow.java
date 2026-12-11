package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.item.BowItem;

public class FastBow extends Module {
   private final SliderSetting delay;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String FASTBOW = "FastBow";
   private static final String UBIRAET_ZADERZHKU_PRI = "Убирает задержку при стрельбе из лука";
   private static final String DELAY = "Задержка";
   private static final float TEXT_12 = 3.0F;
   private static final float TEXT_22 = 10.0F;

   public void onTick(PlayerTickEvent var1) {
      if (mc.player != null) {
         if (mc.player.getInventory().getSelectedItem().getItem() instanceof BowItem
            && mc.player.isUsingItem()
            && mc.player.getTicksUsingItem() >= this.delay.getValue()
            && mc.player.getTicksUsingItem() >= this.delay.getValue()) {
            mc.gameMode.releaseUsingItem(mc.player);
         }
      }
   }

   public FastBow() {
      super(FASTBOW, UBIRAET_ZADERZHKU_PRI, Category.COMBAT);
      this.delay = new SliderSetting(DELAY, TEXT_12, 1.0F, TEXT_22).setValue4(1.0F);
      this.eventListener = this::onTick;
      this.addSettings(this.delay);
   }
}
