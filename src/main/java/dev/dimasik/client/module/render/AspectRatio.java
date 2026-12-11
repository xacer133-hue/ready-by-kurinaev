package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.AspectRatioEvent;
import dev.dimasik.client.system.EventListener;

public class AspectRatio extends Module {
   private final SliderSetting value;
   private final EventListener<AspectRatioEvent> eventListener;
   private static final String ASPECTRATIO = "AspectRatio";
   private static final String IZMENYAET_SOOTNOSHENIE_STORON = "Изменяет соотношение сторон экрана";
   private static final String VALUE = "Значение";
   private static final float TEXT_12 = 1.7F;
   private static final float TEXT_22 = 0.05F;

   public AspectRatio() {
      super(ASPECTRATIO, IZMENYAET_SOOTNOSHENIE_STORON, Category.RENDER);
      this.value = new SliderSetting(VALUE, TEXT_12, 1.0F, 2.0F).setValue4(TEXT_22);
      this.eventListener = this::applyAspectRatio;
      this.addSettings(this.value);
   }

   public void applyAspectRatio(AspectRatioEvent var1) {
      var1.setValue9(this.value.getValue());
   }
}
