package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;

public class AutoMessage extends Module {
   private final ModeSetting message;
   private final SliderSetting delay;
   private final Stopwatch stopwatch;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String AUTOMESSAGE = "AutoMessage";
   private static final String OTPRAVLYAET_MESSAGE = "Отправляет сообщение";
   private static final String MESSAGE = "Message";
   private static final String HELLO = "Hello!";
   private static final String DELAY = "Delay";
   private static final float TEXT_12 = 30.0F;
   private static final float TEXT_22 = 120.0F;
   private static final long TEXT_32 = 1000L;

   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.stopwatch.hasElapsed(this.delay.getValue().longValue() * TEXT_32)) {
         ChatUtil.sendClientMessage(this.message.getValue());
         this.stopwatch.reset();
      }
   }

   public AutoMessage() {
      super(AUTOMESSAGE, OTPRAVLYAET_MESSAGE, Category.MISC);
      this.message = new ModeSetting(MESSAGE, HELLO);
      this.delay = new SliderSetting(DELAY, TEXT_12, 1.0F, TEXT_22).setValue4(1.0F);
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onPlayerTick;
      this.addSettings(this.message, this.delay);
   }
}
