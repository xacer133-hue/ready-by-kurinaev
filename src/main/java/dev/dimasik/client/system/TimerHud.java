package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.movement.Timer;
import net.minecraft.util.Mth;

public class TimerHud extends HudElementBase {
   private static final float TEXT_1 = 35.0F;
   private static final float TEXT_2 = 13.5F;
   private final CategoryAnimation animation;
   private final EventListener<Render2DEvent> eventListener;
   private static final String TIMER = "Timer";
   private static final float TEXT_3 = 65.0F;
   private static final float TEXT_4 = 427.0F;
   private static final float TEXT_5 = 100.0F;
   private static final float TEXT_6 = 33.0F;
   private static final float TEXT_7 = 18.0F;
   private static final String TIMER2 = "Таймер";
   private static final String T = "T";
   private static final float TEXT_8 = 16.0F;
   private static final float TEXT_9 = 14.0F;
   private static final float TEXT_10 = 28.0F;
   private static final float TEXT_11 = 22.0F;
   private static final float TEXT_12 = 35.0F;
   private static final float TEXT_13 = 12.0F;
   private static final String T2 = "T";
   private static final float TEXT_14 = 10.0F;
   private static final float TEXT_15 = 8.0F;
   private static final float TEXT_16 = 18.0F;
   private static final float TEXT_17 = 8.0F;
   private static final float TEXT_18 = 17.0F;
   private static final float TEXT_19 = 14.5F;
   private static final float TEXT_20 = 5.75F;
   private static final float TEXT_21 = 5.75F;
   private static final float TEXT_22 = 13.5F;
   private static final float TEXT_23 = 1.65F;
   private static final float TEXT_24 = 0.28F;
   private static final float TEXT_25 = 0.001F;
   private static final float TEXT_26 = 5.75F;
   private static final float TEXT_27 = 5.75F;
   private static final float TEXT_28 = 13.5F;
   private static final float TEXT_29 = 1.65F;
   private static final float TEXT_30 = 33.0F;

   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(TIMER2)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         float var2 = Mth.clamp(Timer.value2 / Timer.value, 0.0F, 1.0F);
         this.animation.setTargetValue(var2);
         String var3 = (int)Timer.value2 + "";
         float var4 = Fonts.getIconFontPacket().getBitmapFont().getTextWidth(T, TEXT_8, 0.0F);
         float var5 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var3, TEXT_9, 0.0F);
         float var6 = TEXT_10 + var4 + var5 + TEXT_11;
         float var7 = this.getValue();
         float var8 = this.getLayoutY();
         this.drawBackground();
         Render2D.renderBatch(Fonts.getIconFontPacket(), Fonts.getMediumFontPacket());

         try {
            Render2D.drawRoundedRect(var7, var8 - 1.0F, var6, TEXT_12, TEXT_13);
            int var9 = GuiShapeBatcher.getMainColor(9);
            int var10 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
            int var11 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT);
            Render2D.drawText(Fonts.getIconFontPacket(), T2, var7 + TEXT_14, var8 + TEXT_15, 16, var9);
            Render2D.drawText(Fonts.getMediumFontPacket(), var3, var7 + TEXT_16 + var4, var8 + TEXT_17, 14, var10);
            float var12 = var7 + var6 - TEXT_18;
            float var13 = var8 + TEXT_19;
            float var14 = this.animation.getValue();
            Render2D.drawRect(var12 - TEXT_20, var13 - TEXT_21, TEXT_22, TEXT_23, 1.0F, ColorHelper.withAlpha(var11, TEXT_24));
            if (var14 > TEXT_25) {
               Render2D.drawRect(
                  var12 - TEXT_26, var13 - TEXT_27, TEXT_28, TEXT_29, var14, ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
            }
         } finally {
            Render2D.drawTextPackets(Fonts.getIconFontPacket(), Fonts.getMediumFontPacket());
            this.endBatch();
         }

         this.setValue3(var6);
         this.setValue4(TEXT_30);
      }
   }

   public TimerHud() {
      super(TIMER, TEXT_3, TEXT_4, TEXT_5, TEXT_6);
      this.animation = new CategoryAnimation(0.0F, TEXT_7);
      this.eventListener = this::render;
   }
}
