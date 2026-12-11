package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.IntegerSetting;
import java.util.Locale;

public class IntegerSettingComponent extends SettingComponent<IntegerSetting> {
   private boolean enabled;
   private final CategoryAnimation animation6;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private static final float TEXT_110 = 22.0F;
   private static final float TEXT_210 = 6.0F;
   private static final float TEXT_310 = 10.0F;
   private static final float TEXT_410 = 4.0F;
   private static final float TEXT_510 = 3.0F;
   private static final float TEXT_6 = 2.5F;
   private static final double TEXT_7 = 240.0;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 0.5;
   private static final String TEXT_10 = "...";
   private static final float TEXT_11 = 28.0F;
   private static final float TEXT_12 = 12.0F;
   private static final float TEXT_13 = 10.0F;
   private static final float TEXT_14 = 6.0F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 0.6F;
   private static final float TEXT_17 = 19.0F;
   private static final float TEXT_18 = 1.2F;
   private static final float TEXT_19 = 4.0F;
   private static final float TEXT_20 = 0.4F;
   private static final float TEXT_21 = 24.0F;
   private static final float TEXT_22 = 10.0F;
   private static final float TEXT_23 = 13.0F;
   private static final float TEXT_24 = 4.0F;
   private static final float TEXT_25 = 0.35F;
   private static final float TEXT_26 = 0.4F;
   private static final float TEXT_27 = 0.7F;
   private static final float TEXT_28 = 0.01F;
   private static final float TEXT_29 = 10.0F;
   private static final double TEXT_30 = 255.0;
   private static final float TEXT_31 = 0.45F;
   private static final float TEXT_32 = 0.01F;
   private static final float TEXT_33 = 0.25F;
   private static final float TEXT_34 = 0.45F;
   private static final float TEXT_35 = 5.0F;
   private static final float TEXT_36 = 1.5F;
   private static final float TEXT_37 = 0.7F;
   private static final float TEXT_38 = 0.01F;
   private static final double TEXT_39 = 255.0;
   private static final float TEXT_40 = 0.6F;
   private static final float TEXT_41 = 10.0F;
   private static final float TEXT_42 = 4.0F;
   private static final float TEXT_43 = 180.0F;
   private static final float TEXT_44 = 75.0F;
   private static final float TEXT_45 = 255.0F;
   private static final float TEXT_46 = 0.8F;
   private static final float TEXT_47 = 4.0F;
   private static final float TEXT_48 = 22.0F;
   private static final String TEXT_49 = "...";
   private static final float TEXT_50 = 28.0F;
   private static final float TEXT_51 = 12.0F;
   private static final double TEXT_52 = 19.0;
   private static final float TEXT_53 = 0.72F;
   private static final float TEXT_54 = 0.9F;
   private static final float TEXT_55 = 0.7F;
   private static final long TEXT_56 = 280L;
   private static final long TEXT_57 = 3L;
   private static final String TEXT_58 = ".";
   private static final String TEXT_59 = "...";
   private static final String NONE = "None";
   private static final String SPACE = "SPACE";
   private static final String L_SHIFT = "L-SHIFT";
   private static final String R_SHIFT = "R-SHIFT";
   private static final String L_CTRL = "L-CTRL";
   private static final String R_CTRL = "R-CTRL";
   private static final String L_ALT = "L-ALT";
   private static final String R_ALT = "R-ALT";
   private static final String ENTER = "ENTER";
   private static final String TAB = "TAB";
   private static final String CAPS = "CAPS";
   private static final String UP = "UP";
   private static final String DOWN = "DOWN";
   private static final String LEFT = "LEFT";
   private static final String RIGHT = "RIGHT";
   private static final String HOME = "HOME";
   private static final String END = "END";
   private static final String INSERT = "INSERT";
   private static final String PAGE_UP = "PAGE UP";
   private static final String PAGE_DOWN = "PAGE DOWN";

   @Override
   public void onValueChanged2() {
   }

   private String getCaret() {
      int var1 = (int)(System.currentTimeMillis() / TEXT_56 % TEXT_57) + 1;
      return TEXT_58.repeat(var1);
   }

   private String truncateText(String var1, float var2, float var3) {
      if (var1 != null && !var1.isEmpty()) {
         if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, (int)var3) <= var2) {
            return var1;
         }

         String var4 = TEXT_59;
         float var5 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, (int)var3);
         if (var5 >= var2) {
            return var4;
         }

         int var6 = var1.length();

         while (var6 > 0) {
            var6 = var1.offsetByCodePoints(var6, -1);
            String var7 = var1.substring(0, var6) + var4;
            if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var7, (int)var3) <= var2) {
               return var7;
            }
         }

         return var4;
      } else {
         return "";
      }
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   @Override
   public void handleKeyInput(int var1) {
      if (this.enabled) {
         if (var1 == 256) {
            this.enabled = false;
            this.animation3.snapTo(TEXT_54);
         } else if (var1 != 261 && var1 != 259) {
            this.t3.setValue(var1);
            this.enabled = false;
            this.onValueChanged();
            BindManager.notifyConflict(var1);
            this.saveConfig();
         } else {
            this.t3.setValue(-1);
            this.enabled = false;
            this.onValueChanged();
            this.saveConfig();
         }
      }
   }

   public IntegerSettingComponent(IntegerSetting var1) {
      super(var1, TEXT_110);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_210, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_310, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(1.0F, TEXT_410, EasingCurves.doubleTransform21);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_510, EasingCurves.doubleTransform6);
      this.animation5 = new CategoryAnimation(1.0F, TEXT_6, EasingCurves.doubleTransform6);
   }

   private void onValueChanged() {
      ClientSounds.playSound(this.t3.getValue() < 0 ? ClientSounds.ClientSoundEntry.BIND_RESET : ClientSounds.ClientSoundEntry.BIND_SET);
      this.animation4.snapTo(1.0F);
      this.animation5.snapTo(0.0F);
      this.animation3.snapTo(TEXT_55);
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      String var4 = this.enabled ? TEXT_49 : this.getKeyName(this.t3.getValue());
      float var5 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 12);
      float var6 = Math.max(this.animation2.getValue(), Math.max(TEXT_50, var5 + TEXT_51));
      float var7 = this.value + this.value3 - var6;
      if (this.enabled) {
         if (var3 != 0) {
            this.t3.setValue(var3);
            this.enabled = false;
            this.onValueChanged();
            BindManager.notifyConflict(var3);
            this.saveConfig();
         }
      } else {
         if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, var7, this.value2 + 1.0F, var6, TEXT_52)) {
            this.enabled = true;
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_START);
            this.animation3.snapTo(TEXT_53);
         }
      }
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.animation6.setTargetValue(this.enabled ? 1.0F : 0.0F);
      this.animation3.setTargetValue(1.0F);
      this.animation4.setTargetValue(0.0F);
      this.animation5.setTargetValue(1.0F);
      float var4 = this.animation6.getValue();
      float var5 = (float)(Math.sin(System.currentTimeMillis() / TEXT_7) * TEXT_8 + TEXT_9);
      String var6 = this.enabled ? this.getCaret() : this.getKeyName(this.t3.getValue());
      float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.enabled ? TEXT_10 : var6, 12);
      float var8 = Math.max(TEXT_11, var7 + TEXT_12) + var4 * TEXT_13;
      if (this.animation2.getValue() <= 0.0F) {
         this.animation2.snapTo(var8);
      }

      this.animation2.setTargetValue(var8);
      float var9 = this.animation2.getValue();
      float var10 = (this.animation3.getValue() - 1.0F) * TEXT_14 + var4 * (TEXT_15 + var5);
      float var11 = this.value + this.value3 - var9;
      float var12 = var11 - var10 * 2.0F;
      float var13 = this.value2 + 1.0F - var10 * TEXT_16;
      float var14 = var9 + var10 * 2.0F;
      float var15 = TEXT_17 + var10 * TEXT_18;
      float var16 = TEXT_19 + var10 * TEXT_20;
      int var17 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var18 = ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
      float var19 = Math.max(TEXT_21, var11 - this.value - TEXT_22);
      String var20 = this.truncateText(Translator.translate(this.t3.getName()), var19, TEXT_23);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var20, this.value, this.value2 + TEXT_24, 13, var18);
      float var21 = Math.max(var4 * (TEXT_25 + TEXT_26 * var5), this.animation4.getValue() * TEXT_27);
      if (var21 > TEXT_28) {
         RenderContext.drawRoundedRect5(var12, var13, var14, var15, TEXT_29, ColorHelper.withAlpha(var17, var21));
      }

      int var22 = ColorHelper.lerpColor(ThemeManager.getThemeColor2(ThemeColor.BACKGROUND), var17, var4);
      if (!this.enabled && BindManager.isBound(this.t3.getValue(), this.t3)) {
         var22 = ColorHelper.lerpColor(var22, ColorHelper.packArgb(255, 78, 78, TEXT_30), TEXT_31);
      }

      RenderContext.drawRoundedRect(var12, var13, var14, var15, var16, var22);
      if (var4 > TEXT_32) {
         RenderContext.drawRoundedRect(var12, var13, var14, var15, 1.0F, var16, ColorHelper.withAlpha(var18, (TEXT_33 + TEXT_34 * var5) * var4));
      }

      float var23 = this.animation5.getValue();
      if (var23 < 1.0F) {
         float var24 = 2.0F + var23 * TEXT_35;
         RenderContext.drawRoundedRect(
            var12 - var24,
            var13 - var24,
            var14 + var24 * 2.0F,
            var15 + var24 * 2.0F,
            TEXT_36,
            var16 + var24,
            ColorHelper.withAlpha(var17, (1.0F - var23) * TEXT_37)
         );
      }

      float var28 = this.animation4.getValue();
      if (var28 > TEXT_38) {
         RenderContext.drawRoundedRect(
            var12, var13, var14, var15, var16, ColorHelper.withAlpha(ColorHelper.packArgb(255, 255, 255, TEXT_39), var28 * TEXT_40)
         );
      }

      float var25 = Math.clamp((var9 - var7) / TEXT_41, 0.0F, 1.0F);
      float var26 = Math.min(var11 + var9 / 2.0F - var7 / 2.0F, this.value + this.value3 - var7 - TEXT_42);
      int var27 = this.enabled
         ? ColorHelper.packArgb(255, 255, 255, (int)((TEXT_43 + TEXT_44 * var5) * var25))
         : ColorHelper.withAlpha(var18, ThemeManager.getAlpha(ThemeColor.ACTIVE_TEXT) / TEXT_45 * TEXT_46 * var25);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var6, var26, this.value2 + TEXT_47, 12, var27);
      this.value4 = TEXT_48;
   }

   @Override
   public boolean getEnabled() {
      return this.enabled;
   }

   private String getKeyName(int var1) {
      if (var1 == -1) {
         return NONE;
      }

      if (var1 >= 0 && var1 <= 7) {
         return var1 + 1 + "";
      }

      return switch (var1) {
         case 32 -> SPACE;
         case 257 -> ENTER;
         case 258 -> TAB;
         case 260 -> INSERT;
         case 262 -> RIGHT;
         case 263 -> LEFT;
         case 264 -> DOWN;
         case 265 -> UP;
         case 266 -> PAGE_UP;
         case 267 -> PAGE_DOWN;
         case 268 -> HOME;
         case 269 -> END;
         case 280 -> CAPS;
         case 340 -> L_SHIFT;
         case 341 -> L_CTRL;
         case 342 -> L_ALT;
         case 344 -> R_SHIFT;
         case 345 -> R_CTRL;
         case 346 -> R_ALT;
         default -> {
            String var2 = KeyNames.getKeyName(var1);
            yield !var2.isEmpty() ? var2.toUpperCase(Locale.ROOT) : var1 + "";
         }
      };
   }
}
