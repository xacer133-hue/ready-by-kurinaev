package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.scores.DisplaySlot;
import org.joml.Matrix4f;

public final class ScoreboardHud extends HudElementBase implements HudElement {
   private static final float TEXT_1 = 22.0F;
   private static final float TEXT_2 = 6.0F;
   private static ScoreboardHud scoreboardHud;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private boolean enabled5;
   private boolean enabled6;
   private boolean enabled7;
   private boolean enabled8;
   private boolean enabled9;
   private float value11;
   private float value22;
   private float value32;
   private float value42;
   private float value5 = Float.POSITIVE_INFINITY;
   private float value6 = Float.POSITIVE_INFINITY;
   private float value7 = Float.NEGATIVE_INFINITY;
   private float value8 = Float.NEGATIVE_INFINITY;
   private float value9;
   private float value10;
   private static final String SCOREBOARD = "Scoreboard";
   private static final float TEXT_3 = -1.0F;
   private static final float TEXT_4 = -1.0F;
   private static final float TEXT_5 = 0.01F;
   private static final float TEXT_6 = 0.01F;
   private static final float TEXT_7 = 8.0F;
   private static final float TEXT_8 = 4.0F;
   private static final double TEXT_9 = 90.0;
   private static final double TEXT_10 = 220.0;
   private static final double TEXT_11 = 210.0;
   private static final float TEXT_12 = 1.2F;
   private static final float TEXT_13 = 5.0F;
   private static final float TEXT_14 = 6.0F;
   private static final float TEXT_15 = 1.1F;
   private static final float TEXT_16 = 6.0F;
   private static final double TEXT_17 = 210.0;
   private static final float TEXT_18 = 7.0F;
   private static final float TEXT_19 = 7.0F;
   private static final float TEXT_20 = 8.0F;
   private static final float TEXT_21 = 8.0F;
   private static final float TEXT_22 = 4.0F;
   private static final double TEXT_23 = 235.0;
   private static final double TEXT_24 = 70.0;
   private static final float TEXT_25 = 22.0F;
   private static final float TEXT_26 = 6.0F;
   private static final float TEXT_27 = 4.0F;
   private static final float TEXT_28 = 6.0F;
   private static final float TEXT_29 = 22.0F;
   private static final float TEXT_30 = 22.0F;

   public void reset() {
      this.enabled9 = false;
      this.value11 = 0.0F;
      this.value22 = 0.0F;
   }

   public void update() {
      if (!this.enabled8) {
         this.resetAnimation();
         this.reset();
      }
   }

   public void updateBounds(int var1, int var2, int var3, int var4) {
      if (this.enabled4) {
         float var5 = Math.min(var1, var3);
         float var6 = Math.max(var1, var3);
         float var7 = Math.min(var2, var4);
         float var8 = Math.max(var2, var4);
         if (!(var6 - var5 < TEXT_7) && !(var8 - var7 < TEXT_8)) {
            this.value5 = Math.min(this.value5, var5);
            this.value6 = Math.min(this.value6, var7);
            this.value7 = Math.max(this.value7, var6);
            this.value8 = Math.max(this.value8, var8);
         }
      }
   }

   @Override
   public float getScaledValue() {
      return this.value4;
   }

   public void clampPosition(float var1, float var2) {
      if (this.enabled9) {
         Minecraft var3 = Minecraft.getInstance();
         float var4 = Math.max(0.0F, var3.getWindow().getScreenWidth() - this.getScaledWidth());
         float var5 = Math.max(0.0F, var3.getWindow().getScreenHeight() - this.getScaledValue());
         this.setValue(Math.clamp(var1 + this.value11, 0.0F, var4));
         this.setValue2(Math.clamp(var2 + this.value22, 0.0F, var5));
      }
   }

   @Override
   public float getScaledWidth() {
      return this.value3;
   }

   public boolean getEnabled3() {
      return this.enabled3;
   }

   public void setEnabled8() {
      this.enabled8 = false;
   }

   public void render() {
      if (shouldRender() && this.enabled8 && hasSidebar() && !(this.value3 <= 1.0F) && !(this.value4 <= 1.0F)) {
         Minecraft var1 = Minecraft.getInstance();
         if (var1.gui.screen() instanceof ChatScreen) {
            float var2 = this.getValue();
            float var3 = this.getLayoutY();
            float var4 = this.getScaledWidth();
            float var5 = this.getScaledValue();
            float[] var6 = this.getBounds();
            int var7 = ColorHelper.packArgb(255, 255, 255, this.enabled3 ? TEXT_9 : TEXT_10);
            int var8 = this.enabled3 ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : ColorHelper.packArgb(12, 14, 18, TEXT_11);
            RenderContext.setMatrix(new Matrix4f());
            Render2D.renderBatch(Fonts.getMediumFontPacket());

            try {
               Render2D.drawRoundedRect2(var2, var3, var4, var5, TEXT_12, TEXT_13, var7);
               Render2D.drawRoundedRect4(var6[0], var6[1], var6[2], var6[3], TEXT_14, var8);
               Render2D.drawRoundedRect2(var6[0], var6[1], var6[2], var6[3], TEXT_15, TEXT_16, ColorHelper.packArgb(255, 255, 255, TEXT_17));
               Render2D.drawRoundedRect4(
                  var6[0] + TEXT_18,
                  var6[1] + TEXT_19,
                  TEXT_20,
                  TEXT_21,
                  TEXT_22,
                  this.enabled3 ? ColorHelper.packArgb(255, 255, 255, TEXT_23) : ColorHelper.packArgb(255, 255, 255, TEXT_24)
               );
            } finally {
               Render2D.drawTextPackets();
            }
         }
      }
   }

   public void render(GuiGraphicsExtractor var1) {
      this.value9 = 0.0F;
      this.value10 = 0.0F;
      this.enabled5 = false;
      this.enabled4 = false;
      this.enabled6 = true;
      this.resetBounds();
      if (shouldRender() && var1 != null && hasSidebar()) {
         this.enabled4 = true;
         Minecraft var2 = Minecraft.getInstance();
         float var3 = Math.max(1.0F, var2.getWindow().getGuiScale());
         if (this.enabled && this.enabled7 && this.value3 > 1.0F && this.value4 > 1.0F) {
            this.value9 = this.getValue() / var3 - this.value32;
            this.value10 = this.getValue2() / var3 - this.value42;
            if (Math.abs(this.value9) > TEXT_5 || Math.abs(this.value10) > TEXT_6) {
               var1.pose().pushMatrix();
               var1.pose().translate(this.value9, this.value10);
               this.enabled5 = true;
            }
         }
      } else {
         this.resetAnimation();
      }
   }

   public static float getHeight() {
      return scoreboardHud == null ? 0.0F : scoreboardHud.value10;
   }

   public void setEnabled3(boolean var1) {
      this.enabled3 = var1;
   }

   public void endRender(GuiGraphicsExtractor var1) {
      if (this.enabled6) {
         this.enabled6 = false;
         if (this.enabled5 && var1 != null) {
            var1.pose().popMatrix();
         }

         this.enabled5 = false;
         this.enabled4 = false;
         if (!shouldRender() || !hasSidebar()) {
            this.resetAnimation();
            this.value9 = 0.0F;
            this.value10 = 0.0F;
         } else if (this.value7 > this.value5 && this.value8 > this.value6) {
            Minecraft var2 = Minecraft.getInstance();
            float var3 = Math.max(1.0F, var2.getWindow().getGuiScale());
            this.value32 = this.value5;
            this.value42 = this.value6;
            this.enabled7 = true;
            this.enabled8 = true;
            this.enabled2 = true;
            this.setValue3((this.value7 - this.value5) * var3);
            this.setValue4((this.value8 - this.value6) * var3);
            if (!this.enabled) {
               this.setValue(this.value32 * var3);
               this.setValue2(this.value42 * var3);
            }

            this.enabled2 = false;
         } else {
            this.resetAnimation();
         }
      }
   }

   private float[] getBounds() {
      if (Minecraft.getInstance().gui.screen() instanceof ChatScreen && !(this.value3 <= 1.0F) && !(this.value4 <= 1.0F)) {
         float var1 = this.getValue();
         float var2 = this.getLayoutY();
         float var3 = var1 - TEXT_25 - TEXT_26;
         if (var3 < TEXT_27) {
            var3 = var1 + this.getScaledWidth() + TEXT_28;
         }

         return new float[]{var3, var2, TEXT_29, TEXT_30};
      } else {
         return new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      }
   }

   public static float getHudHeight() {
      return scoreboardHud == null ? 0.0F : scoreboardHud.value9;
   }

   @Override
   public void setValue(float var1) {
      super.setValue(var1);
      if (!this.enabled2 && var1 >= 0.0F) {
         this.enabled = true;
      }
   }

   public static ScoreboardHud getScoreboardHud() {
      return scoreboardHud;
   }

   @Override
   public void setValue2(float var1) {
      super.setValue2(var1);
      if (!this.enabled2 && var1 >= 0.0F) {
         this.enabled = true;
      }
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public static boolean hasSidebar() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.level == null) {
         return false;
      }

      try {
         return var0.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR) != null;
      } catch (Throwable var2) {
         return false;
      }
   }

   public void setEnabled() {
      this.enabled = true;
   }

   public boolean handleDrag(float var1, float var2, int var3) {
      if (var3 == 0 && this.isVisible()) {
         if (!WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
            return false;
         }

         this.enabled9 = true;
         this.value11 = this.getValue() - var1;
         this.value22 = this.getValue2() - var2;
         this.enabled = true;
         return true;
      } else {
         return false;
      }
   }

   public static boolean shouldRender() {
      try {
         GameEvents.BooleanQueryEvent var0 = new GameEvents.BooleanQueryEvent();
         DimasikClient.getDimasikClient().getEventBus().post(var0);
         return var0.getEnabled2();
      } catch (Throwable var1) {
         return false;
      }
   }

   private void resetBounds() {
      this.value5 = Float.POSITIVE_INFINITY;
      this.value6 = Float.POSITIVE_INFINITY;
      this.value7 = Float.NEGATIVE_INFINITY;
      this.value8 = Float.NEGATIVE_INFINITY;
   }

   @Override
   public float getLayoutY() {
      return this.value2;
   }

   public void resetAnimation() {
      this.enabled6 = false;
      this.enabled2 = true;
      this.setValue3(0.0F);
      this.setValue4(0.0F);
      this.enabled2 = false;
   }

   public ScoreboardHud() {
      super(SCOREBOARD, TEXT_3, TEXT_4, 0.0F, 0.0F);
      scoreboardHud = this;
   }

   @Override
   public boolean isVisible() {
      return shouldRender() && !this.enabled3 && hasSidebar() && super.isVisible();
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (shouldRender() && hasSidebar() && var3 == 0) {
         float[] var4 = this.getBounds();
         if (var4[2] > 0.0F && WorldToScreen.isPointInRect(var1, var2, var4[0], var4[1], var4[2], var4[3])) {
            this.enabled3 = !this.enabled3;
            if (this.enabled3) {
               this.enabled = true;
            }

            return true;
         } else {
            return this.enabled3 && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue());
         }
      } else {
         return false;
      }
   }
}
