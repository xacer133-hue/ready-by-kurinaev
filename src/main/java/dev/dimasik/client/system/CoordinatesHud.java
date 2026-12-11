package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;

public class CoordinatesHud extends HudElementBase {
   private final EventListener<Render2DEvent> eventListener = this::render;
   private static final String COORDINATES = "Coordinates";
   private static final float TEXT_1 = 41.0F;
   private static final float TEXT_2 = 92.0F;
   private static final float TEXT_3 = 100.0F;
   private static final float TEXT_4 = 100.0F;
   private static final String COORDINATES2 = "Координаты";
   private static final String TEXT_5 = "$";
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 28.0F;
   private static final float TEXT_8 = 14.0F;
   private static final float TEXT_9 = 35.0F;
   private static final float TEXT_10 = 12.0F;
   private static final String TEXT_11 = "$";
   private static final float TEXT_12 = 10.0F;
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 18.0F;
   private static final float TEXT_15 = 8.0F;
   private static final float TEXT_16 = 33.0F;

   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(COORDINATES2)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         String var2 = (int)mc.player.getX() + " " + (int)mc.player.getY() + " " + (int)mc.player.getZ();
         float var3 = Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_5, TEXT_6, 0.0F);
         float var4 = TEXT_7 + var3 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var2, TEXT_8, 0.0F);
         float var5 = this.getValue();
         float var6 = this.getLayoutY();
         this.drawBackground();
         Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

         try {
            Render2D.drawRect(var5, var6 - 1.0F, var4, TEXT_9, TEXT_10);
            Render2D.drawText(Fonts.getIconFontPacket(), TEXT_11, var5 + TEXT_12, var6 + TEXT_13, 16, GuiShapeBatcher.getMainColor(3));
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               var2,
               var5 + TEXT_14 + var3,
               var6 + TEXT_15,
               14,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
            );
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            this.endBatch();
         }

         this.setValue3(var4);
         this.setValue4(TEXT_16);
      }
   }

   public CoordinatesHud() {
      super(COORDINATES, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
   }
}
