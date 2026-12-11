package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;

public class SpeedHud extends HudElementBase {
   private final EventListener<Render2DEvent> eventListener = this::onRender2D;
   private static final String SPEED = "Speed";
   private static final float TEXT_1 = 40.0F;
   private static final float TEXT_2 = 133.0F;
   private static final float TEXT_3 = 100.0F;
   private static final float TEXT_4 = 100.0F;
   private static final String SPEED2 = "Скорость";
   private static final String C = "c";
   private static final float TEXT_5 = 16.0F;
   private static final float TEXT_6 = 28.0F;
   private static final float TEXT_7 = 14.0F;
   private static final float TEXT_8 = 35.0F;
   private static final float TEXT_9 = 12.0F;
   private static final String C2 = "c";
   private static final float TEXT_10 = 10.0F;
   private static final float TEXT_11 = 8.0F;
   private static final float TEXT_12 = 18.0F;
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 33.0F;

   public SpeedHud() {
      super(SPEED, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
   }

   public void onRender2D(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(SPEED2)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         String var2 = SystemInfo.formatSpeed() + "";
         float var3 = Fonts.getIconFontPacket().getBitmapFont().getTextWidth(C, TEXT_5, 0.0F);
         float var4 = TEXT_6 + var3 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var2, TEXT_7, 0.0F);
         float var5 = this.getValue();
         float var6 = this.getLayoutY();
         this.drawBackground();
         Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

         try {
            Render2D.drawRect(var5, var6 - 1.0F, var4, TEXT_8, TEXT_9);
            Render2D.drawText(Fonts.getIconFontPacket(), C2, var5 + TEXT_10, var6 + TEXT_11, 16, GuiShapeBatcher.getMainColor(11));
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var2,
               var5 + TEXT_12 + var3,
               var6 + TEXT_13,
               14,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
            );
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            this.endBatch();
         }

         this.setValue3(var4);
         this.setValue4(TEXT_14);
      }
   }
}
