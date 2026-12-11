package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import java.util.Locale;

public class CheckboxComponent extends SettingComponent<CheckboxSetting> {
   private final Animation animation2 = new Animation();
   private boolean enabled;
   private static final float TEXT_110 = 20.0F;
   private static final float TEXT_210 = 0.2F;
   private static final float TEXT_34 = 32.0F;
   private static final float TEXT_42 = 24.0F;
   private static final float TEXT_52 = 8.0F;
   private static final float TEXT_6 = 4.0F;
   private static final float TEXT_7 = 13.0F;
   private static final float TEXT_8 = 4.0F;
   private static final float TEXT_9 = 0.85F;
   private static final float TEXT_10 = 6.0F;
   private static final float TEXT_11 = 5.0F;
   private static final double TEXT_12 = 255.0;
   private static final double TEXT_13 = 255.0;
   private static final float TEXT_14 = 12.0F;
   private static final float TEXT_15 = 3.0F;
   private static final float TEXT_16 = 30.0F;
   private static final float TEXT_17 = 18.0F;
   private static final float TEXT_18 = 7.0F;
   private static final float TEXT_19 = 30.0F;
   private static final float TEXT_20 = 5.0F;
   private static final float TEXT_21 = 14.0F;
   private static final float TEXT_22 = 14.0F;
   private static final float TEXT_23 = 6.0F;
   private static final float TEXT_24 = 20.0F;
   private static final float TEXT_25 = 32.0F;
   private static final double TEXT_26 = 30.0;
   private static final double TEXT_27 = 18.0;
   private static final float TEXT_28 = 20.0F;
   private static final long TEXT_29 = 280L;
   private static final long TEXT_30 = 3L;
   private static final String TEXT_31 = ".";
   private static final String TEXT_32 = "...";
   private static final String TEXT_33 = "-";
   private static final String SPC = "SPC";
   private static final String LSH = "LSH";
   private static final String RSH = "RSH";
   private static final String LCT = "LCT";
   private static final String RCT = "RCT";
   private static final String LAL = "LAL";
   private static final String RAL = "RAL";
   private static final String ENT = "ENT";
   private static final String TAB = "TAB";
   private static final String CAP = "CAP";
   private static final String UP = "UP";
   private static final String DN = "DN";
   private static final String LT = "LT";
   private static final String RT = "RT";
   private static final String DEL = "DEL";
   private static final String BS = "BS";

   private void setKey(int var1) {
      this.t3.getKeyBind().setKey(var1);
      ClientSounds.playSound(var1 < 0 ? ClientSounds.ClientSoundEntry.BIND_RESET : ClientSounds.ClientSoundEntry.BIND_SET);
      this.enabled = false;
      BindManager.notifyConflict(var1);
      this.saveConfig();
   }

   @Override
   public boolean getEnabled() {
      return this.enabled;
   }

   @Override
   public boolean mouseClicked3(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      if (var3 != 0) {
         this.setKey(var3);
      }

      return true;
   }

   private String truncateText(String var1, float var2, float var3) {
      if (var1 != null && !var1.isEmpty()) {
         if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, (int)var3) <= var2) {
            return var1;
         }

         String var4 = TEXT_32;
         int var5 = var1.length();

         while (var5 > 0) {
            var5 = var1.offsetByCodePoints(var5, -1);
            String var6 = var1.substring(0, var5) + var4;
            if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, (int)var3) <= var2) {
               return var6;
            }
         }

         return var4;
      } else {
         return "";
      }
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (this.enabled) {
         if (var3 != 0) {
            this.setKey(var3);
         }
      } else {
         boolean var4 = WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_25, this.value2 + 2.0F, TEXT_26, TEXT_27);
         boolean var5 = WorldToScreen.isPointInRect(var1, var2, this.value, this.value2, this.value3, Math.max(this.value4, TEXT_28));
         if (var3 == 0) {
            if (var4) {
               this.t3.setValue(!this.t3.getValue());
               ClientSounds.playSound(this.t3.getValue() ? ClientSounds.ClientSoundEntry.CHECKBOX_ON : ClientSounds.ClientSoundEntry.CHECKBOX_OFF);
            }
         } else if (var3 == 1 && var5) {
            this.enabled = true;
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_START);
         }
      }
   }

   @Override
   public void handleKeyInput(int var1) {
      if (this.enabled) {
         if (var1 == 256) {
            this.enabled = false;
         } else if (var1 != 261 && var1 != 259) {
            this.setKey(var1);
         } else {
            this.setKey(-1);
         }
      }
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.animation2.setup(0.0F, 1.0F, TEXT_210, EasingFunctions.easingFunction2, var3);
      int var4 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT),
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
         this.animation2.getValue6()
      );
      float var5 = this.value + this.value3 - TEXT_34;
      String var6 = this.getKeyName();
      float var7 = var6 == null ? 0.0F : RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, 10);
      float var8 = Math.max(TEXT_42, var5 - this.value - (var6 == null ? 0.0F : var7 + TEXT_52) - TEXT_6);
      String var9 = this.truncateText(Translator.translate(this.t3.getName()), var8, TEXT_7);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var9, this.value, this.value2 + TEXT_8, 13, var4);
      if (var6 != null) {
         int var10 = BindManager.getBindColor(
            this.t3.getKeyBind().getKey(),
            this.enabled,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), TEXT_9),
            ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
            this.t3
         );
         RenderContext.drawText(Fonts.getMediumFontPacket(), var6, var5 - var7 - TEXT_10, this.value2 + TEXT_11, 10, var10);
      }

      int var13 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_STATE),
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_STATE),
         this.animation2.getValue6()
      );
      int var11 = ColorHelper.lerpColor(
         ColorHelper.packArgb(125, 135, 145, TEXT_12), ColorHelper.packArgb(255, 255, 255, TEXT_13), this.animation2.getValue6()
      );
      float var12 = TEXT_14 * this.animation2.getValue6();
      RenderContext.drawRoundedRect(var5, this.value2 + TEXT_15, TEXT_16, TEXT_17, TEXT_18, var13);
      RenderContext.drawRoundedRect(this.value + this.value3 - TEXT_19 + var12, this.value2 + TEXT_20, TEXT_21, TEXT_22, TEXT_23, var11);
      this.value4 = TEXT_24;
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   private String getKeyName(int var1) {
      if (var1 < 0) {
         return TEXT_33;
      }

      if (var1 >= 0 && var1 <= 7) {
         return var1 + 1 + "";
      }

      return switch (var1) {
         case 32 -> SPC;
         case 257 -> ENT;
         case 258 -> TAB;
         case 259 -> BS;
         case 261 -> DEL;
         case 262 -> RT;
         case 263 -> LT;
         case 264 -> DN;
         case 265 -> UP;
         case 280 -> CAP;
         case 340 -> LSH;
         case 341 -> LCT;
         case 342 -> LAL;
         case 344 -> RSH;
         case 345 -> RCT;
         case 346 -> RAL;
         default -> {
            String var2 = KeyNames.getKeyName(var1);
            yield var2.isEmpty() ? var1 + "" : var2.toUpperCase(Locale.ROOT);
         }
      };
   }

   public CheckboxComponent(CheckboxSetting var1) {
      super(var1, TEXT_110);
   }

   private String getKeyName() {
      if (this.enabled) {
         return this.getCaret();
      }

      int var1 = this.t3.getKeyBind().getKey();
      return var1 < 0 ? null : this.getKeyName(var1);
   }

   @Override
   public void setEnabled() {
      this.enabled = false;
   }

   @Override
   public void onValueChanged2() {
      this.animation2.update(this.t3.getValue());
   }

   private String getCaret() {
      int var1 = (int)(System.currentTimeMillis() / TEXT_29 % TEXT_30) + 1;
      return TEXT_31.repeat(var1);
   }
}
