package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.OnnxAimModel;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimEvent;

public class AiAimbot extends Module {
   private final OnnxAimModel onnxAimModel;
   private final EventListener<AimEvent> eventListener = this::onAim;
   private static final String AIAIMBOT = "AiAimbot";
   private static final String FUNKTSIYA_DLYA_RAZRABOTCHIKOV = "Функция для разработчиков";

   public void onAim(AimEvent var1) {
      this.onnxAimModel.update();
      OnnxAimModel.setYaw(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
   }

   public AiAimbot() {
      super(AIAIMBOT, FUNKTSIYA_DLYA_RAZRABOTCHIKOV, Category.COMBAT);
      this.onnxAimModel = new OnnxAimModel();
      this.onnxAimModel.initialize();
   }
}
