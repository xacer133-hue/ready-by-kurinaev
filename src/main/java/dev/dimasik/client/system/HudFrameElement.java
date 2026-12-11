package dev.dimasik.client.system;

public class HudFrameElement extends HudElementBase {
   private final EventListener<Render2DEvent> eventListener = new EventListener<Render2DEvent>() {
      @Override
      public int getDefaultPitch() {
         return 200;
      }

      public void onAimTarget(Render2DEvent var1) {
         HudFrameElement.this.prepareRender(var1);
      }
   };
   private static final String HUD_WITHOUT_CONFIG = "hud_without_config";

   public HudFrameElement() {
      super(HUD_WITHOUT_CONFIG, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public void prepareRender(Render2DEvent var1) {
      HudLayoutScaler.update18();
      Render2D.flush3();
      GuiShapeBatcher.clear();
      TextureBatch.clear();
      RenderContext.resetValue();
      RenderContext.reset();
      Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
   }
}
