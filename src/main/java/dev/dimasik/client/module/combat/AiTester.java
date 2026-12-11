package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.DatasetRecorder;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimEvent;

public class AiTester extends Module {
   private final IntegerSetting recordBind;
   private final DatasetRecorder datasetRecorder;
   private boolean enabled3;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<AimEvent> eventListener2;
   private static final String AITESTER = "AiTester";
   private static final String FUNKTSIYA_DLYA_RAZRABOTCHIKOV = "Функция для разработчиков";
   private static final String RECORD_BIND = "Record Bind";
   private static final String STOPPED_RECORDING = "Stopped recording";
   private static final String STARTED_RECORDING = "Started recording";

   public void handleKey(KeyInputEvent var1) {
      if (mc.gui.screen() == null && var1.getCount2() == 1 && var1.getCount() == this.recordBind.getValue()) {
         if (this.enabled3) {
            ChatUtil.sendChatMessage(STOPPED_RECORDING);
            this.datasetRecorder.finish();
            this.enabled3 = false;
         } else {
            ChatUtil.sendChatMessage(STARTED_RECORDING);
            this.datasetRecorder.openWriter();
            this.enabled3 = true;
         }
      }
   }

   public void onAim(AimEvent var1) {
      this.datasetRecorder.record(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
   }

   public AiTester() {
      super(AITESTER, FUNKTSIYA_DLYA_RAZRABOTCHIKOV, Category.COMBAT);
      this.recordBind = new IntegerSetting(RECORD_BIND, -1);
      this.datasetRecorder = new DatasetRecorder();
      this.enabled3 = false;
      this.eventListener = this::handleKey;
      this.eventListener2 = this::onAim;
      this.addSettings(this.recordBind);
   }
}
