package dev.dimasik.client.system;

import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class GpsHud extends HudElementBase {
   private final EventListener<Render2DEvent> eventListener = this::render;
   private static final String GPS = "GPS";
   private static final float TEXT_1 = 300.0F;
   private static final float TEXT_2 = 100.0F;
   private static final float TEXT_3 = 80.0F;
   private static final float TEXT_4 = 39.0F;
   private static final double TEXT_5 = 90.0;
   private static final float TEXT_6 = 39.0F;
   private static final float TEXT_7 = 30.0F;
   private static final float TEXT_8 = 20.0F;
   private static final float TEXT_9 = 7.0F;
   private static final float TEXT_10 = 10.0F;
   private static final float TEXT_11 = 12.0F;
   private static final float TEXT_12 = 6.0F;
   private static final float TEXT_13 = 5.0F;
   private static final float TEXT_14 = 55.0F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 0.5F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = -1.0F;
   private static final String HUD_ARROW = "hud/arrow";
   private static final float TEXT_20 = 18.0F;
   private static final float TEXT_21 = 0.5F;
   private static final float TEXT_22 = 7.0F;
   private static final float TEXT_23 = 0.5F;
   private static final float TEXT_24 = 21.0F;

   public void render(Render2DEvent var1) {
      if (GpsCommand.enabled && mc.player != null) {
         double var2 = GpsCommand.amount - mc.player.getX();
         double var4 = GpsCommand.amount2 - mc.player.getZ();
         float var6 = (float)Math.sqrt(var2 * var2 + var4 * var4);
         float var7 = mc.gameRenderer.mainCamera().yRot();
         float var8 = (float)(Math.toDegrees(Math.atan2(var4, var2)) - var7 - TEXT_5);
         float var9 = mc.getWindow().getScreenWidth();
         float var10 = mc.getWindow().getScreenHeight();
         String var11 = Math.round(var6) + "";
         String var12 = "" + Math.round(GpsCommand.amount) + Math.round(GpsCommand.amount2);
         byte var13 = 11;
         byte var14 = 8;
         float var15 = Math.max(
            RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var11, var13),
            RenderContext.measureTextWidth(Fonts.getRegularFont(), var12, var14)
         );
         float var16 = TEXT_6;
         float var17 = TEXT_7;
         float var18 = TEXT_8 + var17 + TEXT_9 + var15 + TEXT_10;
         this.setValue3(var18);
         this.setValue4(var16);
         float var19 = this.getValue();
         float var20 = this.getLayoutY();
         this.drawBackground();

         try {
            RenderContext.setMatrix(new Matrix4f());
            RenderContext.drawGlow(var19, var20, var18, var16, TEXT_11);
            float var21 = var19 + TEXT_12;
            float var22 = var20 + TEXT_13;
            float var23 = TEXT_14;
            float var24 = var21 + (var17 - var23) * TEXT_15;
            float var25 = var22 + (var17 - var23) * TEXT_16;
            float var26 = var24 + var23 * TEXT_17;
            float var27 = var25 + var23 * TEXT_18;
            Matrix4f var28 = RenderContext.getMatrix();
            float var29 = TEXT_19 + var26 * 2.0F / var9;
            float var30 = 1.0F - var27 * 2.0F / var10;
            float var31 = var9 / var10;
            var28.translate(var29, var30, 0.0F)
               .scale(1.0F, var31, 1.0F)
               .rotateZ((float)(-Math.toRadians(var8)))
               .scale(1.0F, 1.0F / var31, 1.0F)
               .translate(-var29, -var30, 0.0F);
            Render2D.setBlend(true);
            RenderContext.drawWhiteTexture(var24, var25 - 1.0F, var23, var23, new Vector4f(0.0F), new Vector4i(-1), IdentifierFactory.getImageIdentifier(HUD_ARROW));
            RenderContext.setMatrix(new Matrix4f());
            float var32 = var21 + var17 + TEXT_20;
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               var11,
               var32 + (var15 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var11, var13)) * TEXT_21,
               var20 + TEXT_22,
               var13,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
            );
            RenderContext.drawText(
               Fonts.getRegularFont(),
               var12,
               var32 + (var15 - RenderContext.measureTextWidth(Fonts.getRegularFont(), var12, var14)) * TEXT_23,
               var20 + TEXT_24,
               var14,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
         } finally {
            this.endBatch();
         }

         Render2D.setBlend(false);
      } else {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      }
   }

   public GpsHud() {
      super(GPS, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
   }
}
