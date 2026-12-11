package dev.dimasik.client.system;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class Watermark extends HudElementBase implements HudElement {
   private static final long TEXT_1 = 190000000L;
   private final CategoryAnimation animation;
   private final List<Watermark.WatermarkText> watermarkTextList;
   private String text3;
   private int count;
   private final EventListener<Render2DEvent> eventListener;
   private static final String WATERMARK = "WaterMark";
   private static final float TEXT_2 = 41.0F;
   private static final float TEXT_3 = 44.0F;
   private static final float TEXT_4 = 120.0F;
   private static final float TEXT_5 = 35.0F;
   private static final float TEXT_6 = 12.0F;
   private static final String LOGO = "Логотип";
   private static final float TEXT_7 = 130.0F;
   private static final String P = "P";
   private static final float TEXT_8 = 17.0F;
   private static final String U = "U";
   private static final float TEXT_9 = 13.0F;
   private static final String TEXT_10 = "|";
   private static final float TEXT_11 = 13.0F;
   private static final float TEXT_12 = 13.0F;
   private static final float TEXT_13 = 13.0F;
   private static final float TEXT_14 = 34.0F;
   private static final float TEXT_15 = 34.0F;
   private static final float TEXT_16 = 12.0F;
   private static final String P2 = "P";
   private static final float TEXT_17 = 10.0F;
   private static final float TEXT_18 = 6.0F;
   private static final float TEXT_19 = 18.0F;
   private static final String P3 = "P";
   private static final float TEXT_20 = 17.0F;
   private static final float TEXT_21 = 17.0F;
   private static final float TEXT_22 = 3.0F;
   private static final float TEXT_23 = 6.0F;
   private static final float TEXT_24 = 6.0F;
   private static final float TEXT_25 = 2.5F;
   private static final float TEXT_26 = 14.0F;
   private static final float TEXT_27 = 17.0F;
   private static final float TEXT_28 = 11.0F;
   private static final float TEXT_29 = 20.0F;
   private static final float TEXT_30 = 20.0F;
   private static final float TEXT_31 = 9.0F;
   private static final float TEXT_32 = 0.125F;
   private static final float TEXT_33 = 28.0F;
   private static final float TEXT_34 = 9.0F;
   private static final float TEXT_35 = 13.0F;
   private static final float TEXT_36 = 36.0F;
   private static final float TEXT_37 = 17.0F;
   private static final float TEXT_38 = 3.0F;
   private static final float TEXT_39 = 6.0F;
   private static final float TEXT_40 = 6.0F;
   private static final float TEXT_41 = 2.5F;
   private static final float TEXT_42 = 14.0F;
   private static final String U2 = "U";
   private static final float TEXT_43 = 9.0F;
   private static final String U3 = "U";
   private static final float TEXT_44 = 13.0F;
   private static final float TEXT_45 = 8.0F;
   private static final float TEXT_46 = 16.0F;
   private static final String U4 = "U";
   private static final float TEXT_47 = 13.0F;
   private static final float TEXT_48 = 17.0F;
   private static final float TEXT_49 = 3.0F;
   private static final float TEXT_50 = 6.0F;
   private static final float TEXT_51 = 6.0F;
   private static final float TEXT_52 = 2.5F;
   private static final float TEXT_53 = 14.0F;
   private static final String TEXT_54 = "|";
   private static final float TEXT_55 = 9.0F;
   private static final String TEXT_56 = "|";
   private static final float TEXT_57 = 13.0F;
   private static final float TEXT_58 = 8.0F;
   private static final float TEXT_59 = 9.0F;
   private static final String MS = " ms";
   private static final float TEXT_60 = 13.0F;
   private static final String TEXT_61 = "|";
   private static final float TEXT_62 = 13.0F;
   private static final float TEXT_63 = 8.0F;
   private static final float TEXT_64 = 9.0F;
   private static final float TEXT_65 = 9.0F;
   private static final float TEXT_66 = 13.0F;
   private static final double TEXT_67 = 3.0;
   private static final float TEXT_68 = 6.0F;
   private static final double amount = Math.PI;
   private static final float TEXT_69 = 0.28F;
   private static final float TEXT_70 = 6.0F;
   private static final float TEXT_71 = 6.0F;
   private static final float TEXT_72 = 13.0F;
   private static final String FPS = " fps";
   private static final float TEXT_73 = 13.0F;

   public Watermark() {
      super(WATERMARK, TEXT_2, TEXT_3, TEXT_4, TEXT_5);
      this.animation = new CategoryAnimation(0.0F, TEXT_6, EasingCurves.doubleTransform6);
      this.watermarkTextList = new ArrayList<>();
      this.text3 = "";
      this.count = -1;
      this.eventListener = this::render;
   }

   @Override
   public void render() {
   }

   private void render(float var1) {
      int var2 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
      int var3 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      float var4 = this.getLayoutY() + TEXT_65;
      long var5 = System.nanoTime();

      for (int var7 = 0; var7 < this.watermarkTextList.size(); var7++) {
         Watermark.WatermarkText var8 = this.watermarkTextList.get(var7);
         float var9 = var1 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.text3.substring(0, var7), TEXT_66, 0.0F);
         float var10 = var8.getFadeProgress(var5);
         float var11 = 1.0F - (float)Math.pow(1.0F - var10, TEXT_67);
         if (var10 < 1.0F) {
            Render2D.drawText(
               Fonts.getMediumFontPacket(), var8.text, var9, var4 - var11 * TEXT_68, 13, ColorHelper.withAlpha(var2, 1.0F - var11)
            );
            float var12 = (float)Math.sin(var10 * amount);
            int var13 = ColorHelper.mixColors(var2, var3, var12 * TEXT_69);
            Render2D.drawText(
               Fonts.getMediumFontPacket(), var8.text2, var9, var4 + TEXT_70 - var11 * TEXT_71, 13, ColorHelper.withAlpha(var13, var11)
            );
         } else {
            Render2D.drawText(Fonts.getMediumFontPacket(), var8.text2, var9, var4, 13, var2);
         }
      }

      float var14 = var1 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.text3, TEXT_72, 0.0F);
      Render2D.drawText(
         Fonts.getMediumFontPacket(), FPS, var14, var4, 13, ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
      );
   }

   private boolean isAnimating() {
      long var1 = System.nanoTime();

      for (Watermark.WatermarkText var4 : this.watermarkTextList) {
         if (var4.getFadeProgress(var1) < 1.0F) {
            return true;
         }
      }

      return false;
   }

   private void setText2(String var1) {
      this.watermarkTextList.clear();

      for (int var2 = 0; var2 < var1.length(); var2++) {
         this.watermarkTextList.add(new Watermark.WatermarkText(var1.charAt(var2)));
      }
   }

   private float getTextWidth() {
      return Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.text3 + "", TEXT_73, 0.0F);
   }

   private void setText(String var1) {
      if (var1.length() != this.watermarkTextList.size()) {
         this.text3 = var1;
         this.setText2(var1);
      } else {
         long var2 = System.nanoTime();

         for (int var4 = 0; var4 < var1.length(); var4++) {
            this.watermarkTextList.get(var4).handleKey(var1.charAt(var4), var2);
         }

         this.text3 = var1;
      }
   }

   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(LOGO)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         RenderContext.setMatrix(new Matrix4f());
         this.updateFps();
         float var10001 = TEXT_7
            + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(P, TEXT_8, 0.0F)
            + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(U, TEXT_9, 0.0F)
            + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_10, TEXT_11, 0.0F)
            + this.animation.getValue()
            + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(SystemInfo.getPing(mc.player) + "", TEXT_12, 0.0F);
         BitmapFont var10002 = Fonts.getMediumFontPacket().getBitmapFont();
         Object var10003 = null;
         var10003 = null;
         this.setValue3(var10001 + var10002.getTextWidth("ready by kurinaev", TEXT_13, 0.0F));
         this.setValue4(TEXT_14);
         float var2 = this.getValue();
         float var3 = this.getLayoutY();
         this.drawBackground();
         Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

         try {
            Render2D.drawRect(var2, var3 - 1.0F, this.value3, TEXT_15, TEXT_16);
            Render2D.drawText(
               Fonts.getIconFontPacket(), P2, var2 + TEXT_17, var3 + TEXT_18, 17, ThemeManager.getThemeColor2(ThemeColor.MAIN)
            );
            var2 += TEXT_19 + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(P3, TEXT_20, 0.0F);
            Render2D.drawRoundedRect4(var2, var3 + TEXT_21 - TEXT_22, TEXT_23, TEXT_24, TEXT_25, ColorHelper.packRgb(108, 108, 108));
            var2 += TEXT_26;
            GpuTextureView var4 = SkinTextureProvider.getSkinTextureView(mc.player);
            Render2D.drawTexture3(var2, var3 + TEXT_27 - TEXT_28, TEXT_29, TEXT_30, new Vector4f(TEXT_31), new Vector4f(TEXT_32), new Vector4i(-1), var4);
            OutgoingPacket var10000 = Fonts.getMediumFontPacket();
            // nulls removed
            Render2D.drawText(
               var10000,
               "ready by kurinaev",
               var2 + TEXT_33,
               var3 + TEXT_34,
               13,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
            );
            BitmapFont var16 = Fonts.getMediumFontPacket().getBitmapFont();
            Object var17 = null;
            var17 = null;
            var2 += var16.getTextWidth("ready by kurinaev", TEXT_35, 0.0F) + TEXT_36;
            Render2D.drawRoundedRect4(var2, var3 + TEXT_37 - TEXT_38, TEXT_39, TEXT_40, TEXT_41, ColorHelper.packRgb(108, 108, 108));
            var2 += TEXT_42;
            Render2D.drawText(
               Fonts.getIconFontPacket(), U2, var2, var3 + TEXT_43, 13, ThemeManager.getThemeColor2(ThemeColor.MAIN)
            );
            this.render(var2 + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(U3, TEXT_44, 0.0F) + TEXT_45);
            var2 += this.animation.getValue() + TEXT_46 + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(U4, TEXT_47, 0.0F);
            Render2D.drawRoundedRect4(var2, var3 + TEXT_48 - TEXT_49, TEXT_50, TEXT_51, TEXT_52, ColorHelper.packRgb(108, 108, 108));
            var2 += TEXT_53;
            Render2D.drawText(
               Fonts.getIconFontPacket(), TEXT_54, var2, var3 + TEXT_55, 13, ThemeManager.getThemeColor2(ThemeColor.MAIN)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               SystemInfo.getPing(mc.player) + "",
               var2 + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_56, TEXT_57, 0.0F) + TEXT_58,
               var3 + TEXT_59,
               13,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
            );
            Render2D.drawText(
               Fonts.getMediumFontPacket(),
               MS,
               var2
                  + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(SystemInfo.getPing(mc.player) + "", TEXT_60, 0.0F)
                  + Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_61, TEXT_62, 0.0F)
                  + TEXT_63,
               var3 + TEXT_64,
               13,
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
            );
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            this.endBatch();
         }
      }
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      return false;
   }

   private void updateFps() {
      int var1 = mc.getFps();
      if (this.text3.isEmpty()) {
         this.text3 = Integer.toString(var1);
         this.setText2(this.text3);
         this.animation.snapTo(this.getTextWidth());
      } else {
         this.count = !this.text3.equals(Integer.toString(var1)) ? var1 : -1;
      }

      if (!this.isAnimating() && this.count >= 0) {
         String var2 = Integer.toString(this.count);
         this.count = -1;
         this.setText(var2);
      }

      this.animation.setTargetValue(this.getTextWidth());
   }

   private static final class WatermarkText {
      public String text;
      public String text2;
      public long time;
      public static final float value = 1.9E8F;

      public WatermarkText(char var1) {
         this.text = Character.toString(var1);
         this.text2 = this.text;
         this.time = 0L;
      }

      public float getFadeProgress(long var1) {
         return this.time == 0L ? 1.0F : Math.clamp((float)(var1 - this.time) / value, 0.0F, 1.0F);
      }

      public void handleKey(char var1, long var2) {
         String var4 = Character.toString(var1);
         if (!this.text2.equals(var4)) {
            this.text = this.text2;
            this.text2 = var4;
            this.time = var2;
         }
      }
   }
}
