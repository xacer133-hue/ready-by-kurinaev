package dev.dimasik.client.system;

public class SimpleHudElement extends HudElementBase {
   private final EventListener<Render2DEvent> eventListener = new EventListener<Render2DEvent>() {
      @Override
      public int getDefaultPitch() {
         return -50;
      }

      public void onAimTarget(Render2DEvent var1) {
         SimpleHudElement.this.flushBatches(var1);
      }
   };
   private static final String HUD_WITHOUT_CONFIG = "hud_without_config";

   public void flushBatches(Render2DEvent var1) {
      Render2D.flush();
      GuiShapeBatcher.flushRoundedRects();
      TextureBatch.flush();
      RenderContext.resetValue();
      RenderContext.reset();
   }

   public SimpleHudElement() {
      super(HUD_WITHOUT_CONFIG, 0.0F, 0.0F, 0.0F, 0.0F);
   }
}
