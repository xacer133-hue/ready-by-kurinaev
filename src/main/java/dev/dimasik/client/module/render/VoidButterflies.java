package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ButterflyRenderer;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;

public final class VoidButterflies extends Module {
   private final SliderSetting radius;
   private final SliderSetting plotnost;
   private final ButterflyRenderer renderer;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String VOIDBUTTERFLIES = "VoidButterflies";
   private static final String BABOCHKI_PUSTOTY_VSEKH = "Бабочки пустоты на всех гранях блоков";
   private static final String RADIUS = "Радиус";
   private static final float TEXT_12 = 12.0F;
   private static final float TEXT_22 = 4.0F;
   private static final float TEXT_32 = 24.0F;
   private static final String PLOTNOST = "Плотность";
   private static final float TEXT_42 = 0.25F;
   private static final float TEXT_5 = 0.25F;

   @Override
   public void onEnable() {
      this.renderer.clear();
   }

   public VoidButterflies() {
      super(VOIDBUTTERFLIES, BABOCHKI_PUSTOTY_VSEKH, Category.RENDER);
      this.radius = new SliderSetting(RADIUS, TEXT_12, TEXT_22, TEXT_32).setValue4(1.0F);
      this.plotnost = new SliderSetting(PLOTNOST, 1.0F, TEXT_42, 2.0F).setValue4(TEXT_5);
      this.renderer = new ButterflyRenderer();
      this.eventListener = var1 -> this.renderer.update(this.radius.getValue(), this.plotnost.getValue());
      this.eventListener2 = var1 -> this.renderer.onRender(var1, this.radius.getValue());
      this.addSettings(this.radius, this.plotnost);
   }

   @Override
   public void onDisable() {
      this.renderer.clear();
   }
}
