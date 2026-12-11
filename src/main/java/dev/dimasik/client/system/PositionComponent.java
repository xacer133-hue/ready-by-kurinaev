package dev.dimasik.client.system;

import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.PositionSetting;
import org.joml.Vector2f;

public class PositionComponent extends SettingComponent<PositionSetting> {
   private boolean enabled;
   private boolean enabled2;
   private static final float TEXT_110 = 34.0F;
   private static final double TEXT_28 = 255.0;
   private static final double TEXT_32 = 255.0;
   private static final float TEXT_42 = 23.0F;
   private static final float TEXT_52 = 5.0F;
   private static final double TEXT_6 = 255.0;
   private static final float TEXT_7 = 23.0F;
   private static final float TEXT_8 = 5.0F;
   private static final double TEXT_9 = 255.0;
   private static final float TEXT_10 = 4.0F;
   private static final float TEXT_11 = 20.0F;
   private static final float TEXT_12 = 12.0F;
   private static final float TEXT_13 = 12.0F;
   private static final float TEXT_14 = 5.0F;
   private static final double TEXT_15 = 255.0;
   private static final float TEXT_16 = 4.0F;
   private static final float TEXT_17 = 20.0F;
   private static final float TEXT_18 = 12.0F;
   private static final float TEXT_19 = 12.0F;
   private static final float TEXT_20 = 5.0F;
   private static final double TEXT_21 = 255.0;
   private static final float TEXT_22 = 34.0F;
   private static final float TEXT_23 = 22.0F;
   private static final double TEXT_24 = 8.0;
   private static final float TEXT_25 = 22.0F;
   private static final float TEXT_26 = 8.0F;
   private static final double TEXT_27 = 8.0;

   private float mapValue(float var1, float var2) {
      float var3 = (var2 - var1) / this.value3 * (this.t3.getOffset().y - this.t3.getOffset().x) + this.t3.getOffset().x;
      var3 = (float)RotationMath.roundToStep(var3, this.t3.getValue3());
      return Math.clamp(var3, this.t3.getOffset().x, this.t3.getOffset().y);
   }

   private Vector2f getNormalizedPosition() {
      float var1 = this.t3.getOffset().y - this.t3.getOffset().x;
      return new Vector2f((this.t3.getValue().x - this.t3.getOffset().x) / var1, (this.t3.getValue().y - this.t3.getOffset().x) / var1);
   }

   public PositionComponent(PositionSetting var1) {
      super(var1, TEXT_110);
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      float var4 = this.value3 * this.getNormalizedPosition().y - this.value3 * this.getNormalizedPosition().x;
      if (WorldToScreen.isPointInRect(var1, var2, this.value, this.value2 + TEXT_23, this.value3 * this.getNormalizedPosition().x + var4 / 2.0F, TEXT_24)) {
         this.enabled = true;
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SLIDER_GRAB);
      } else if (WorldToScreen.isPointInRect(
         var1, var2, this.value + this.value3 * this.getNormalizedPosition().y - var4 / 2.0F, this.value2 + TEXT_25, this.value3 - this.getNormalizedPosition().y - TEXT_26, TEXT_27
      )) {
         this.enabled2 = true;
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SLIDER_GRAB);
      }
   }

   @Override
   public void onValueChanged2() {
   }

   @Override
   public void onMouseReleased(float var1, float var2, int var3) {
      if (this.enabled || this.enabled2) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SLIDER_RELEASE);
      }

      this.enabled = false;
      this.enabled2 = false;
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      String var4 = "" + this.t3.getValue().x + this.t3.getValue().y;
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.t3.getName()),
         this.value,
         this.value2,
         13,
         ColorHelper.packArgb(206, 207, 210, TEXT_28)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var4,
         this.value + this.value3 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 12),
         this.value2,
         12,
         ColorHelper.packArgb(148, 151, 156, TEXT_32)
      );
      RenderContext.drawRoundedRect(this.value, this.value2 + TEXT_42, this.value3, TEXT_52, 2.0F, ColorHelper.packArgb(34, 38, 47, TEXT_6));
      float var5 = this.value3 * this.getNormalizedPosition().y - this.value3 * this.getNormalizedPosition().x;
      RenderContext.drawRoundedRect(
         this.value + this.value3 * this.getNormalizedPosition().x, this.value2 + TEXT_7, var5, TEXT_8, 2.0F, ColorHelper.packArgb(128, 179, 255, TEXT_9)
      );
      RenderContext.drawRoundedRect(
         this.value + this.value3 * this.getNormalizedPosition().x - TEXT_10,
         this.value2 + TEXT_11,
         TEXT_12,
         TEXT_13,
         TEXT_14,
         ColorHelper.packArgb(255, 255, 255, TEXT_15)
      );
      RenderContext.drawRoundedRect(
         this.value + this.value3 * this.getNormalizedPosition().y - TEXT_16,
         this.value2 + TEXT_17,
         TEXT_18,
         TEXT_19,
         TEXT_20,
         ColorHelper.packArgb(255, 255, 255, TEXT_21)
      );
      float var6 = this.t3.getValue().x;
      float var7 = this.t3.getValue().y;
      if (this.enabled) {
         this.t3.getValue().x = Math.min(this.mapValue(this.value, var1), this.t3.getValue().y - this.t3.getValue2());
      } else if (this.enabled2) {
         this.t3.getValue().y = Math.max(this.mapValue(this.value, var1), this.t3.getValue().x + this.t3.getValue2());
      }

      if (Float.compare(var6, this.t3.getValue().x) != 0 || Float.compare(var7, this.t3.getValue().y) != 0) {
         ClientSounds.playEntry(ClientSounds.ClientSoundEntry.SLIDER, this.enabled ? this.getNormalizedPosition().x : this.getNormalizedPosition().y);
      }

      this.value4 = TEXT_22;
   }
}
