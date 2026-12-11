package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.KeybindMode;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.misc.ClientSounds;
import java.util.Locale;
import lombok.Generated;

public class BindButton extends GuiPanel {
   private final Module module;
   private final Animation animation = new Animation();
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation6;
   private boolean enabled;
   private boolean enabled2;
   private static final float TEXT_1 = 6.0F;
   private static final float TEXT_2 = 10.0F;
   private static final float TEXT_3 = 4.0F;
   private static final float TEXT_4 = 3.0F;
   private static final float TEXT_5 = 2.5F;
   private static final float TEXT_6 = 0.3F;
   private static final float TEXT_7 = 1.25F;
   private static final float TEXT_8 = 4.0F;
   private static final float TEXT_9 = 12.0F;
   private static final float TEXT_10 = 16.0F;
   private static final float TEXT_11 = 10.0F;
   private static final double TEXT_12 = 255.0;
   private static final float TEXT_13 = 10.0F;
   private static final float TEXT_14 = 10.0F;
   private static final float TEXT_15 = 12.0F;
   private static final float TEXT_16 = 9.0F;
   private static final String BUTTON = "Кнопка";
   private static final float TEXT_17 = 12.0F;
   private static final float TEXT_18 = 35.0F;
   private static final String MOD_BINDA = "Мод бинда";
   private static final float TEXT_19 = 12.0F;
   private static final float TEXT_20 = 59.0F;
   private static final double TEXT_21 = 240.0;
   private static final double TEXT_22 = 0.5;
   private static final double TEXT_23 = 0.5;
   private static final String TEXT_24 = "...";
   private static final float TEXT_25 = 28.0F;
   private static final float TEXT_26 = 12.0F;
   private static final float TEXT_27 = 10.0F;
   private static final float TEXT_28 = 40.0F;
   private static final float TEXT_29 = 14.0F;
   private static final float TEXT_30 = 12.0F;
   private static final float TEXT_31 = 12.0F;
   private static final float TEXT_32 = 6.0F;
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 30.0F;
   private static final float TEXT_35 = 0.6F;
   private static final float TEXT_36 = 19.0F;
   private static final float TEXT_37 = 1.2F;
   private static final float TEXT_38 = 4.0F;
   private static final float TEXT_39 = 0.4F;
   private static final float TEXT_40 = 0.35F;
   private static final float TEXT_41 = 0.4F;
   private static final float TEXT_42 = 0.7F;
   private static final float TEXT_43 = 0.01F;
   private static final float TEXT_44 = 10.0F;
   private static final double TEXT_45 = 255.0;
   private static final float TEXT_46 = 0.45F;
   private static final float TEXT_47 = 0.01F;
   private static final float TEXT_48 = 0.25F;
   private static final float TEXT_49 = 0.45F;
   private static final float TEXT_50 = 5.0F;
   private static final float TEXT_51 = 1.5F;
   private static final float TEXT_52 = 0.7F;
   private static final float TEXT_53 = 0.01F;
   private static final double TEXT_54 = 255.0;
   private static final float TEXT_55 = 0.6F;
   private static final float TEXT_56 = 10.0F;
   private static final float TEXT_57 = 16.0F;
   private static final float TEXT_58 = 180.0F;
   private static final float TEXT_59 = 75.0F;
   private static final float TEXT_60 = 255.0F;
   private static final float TEXT_61 = 0.8F;
   private static final float TEXT_62 = 33.0F;
   private static final float TEXT_63 = 54.0F;
   private static final float TEXT_64 = 20.0F;
   private static final float TEXT_65 = 5.0F;
   private static final float TEXT_66 = 0.5F;
   private static final float TEXT_67 = 57.0F;
   private static final String TEXT_68 = "...";
   private static final float TEXT_69 = 28.0F;
   private static final float TEXT_70 = 12.0F;
   private static final float TEXT_71 = 12.0F;
   private static final float TEXT_72 = 40.0F;
   private static final float TEXT_73 = 14.0F;
   private static final float TEXT_74 = 30.0F;
   private static final double TEXT_75 = 19.0;
   private static final float TEXT_76 = 0.72F;
   private static final float TEXT_77 = 12.0F;
   private static final float TEXT_78 = 54.0F;
   private static final double TEXT_79 = 20.0;
   private static final float TEXT_80 = 0.9F;
   private static final float TEXT_81 = 0.7F;
   private static final long TEXT_82 = 280L;
   private static final long TEXT_83 = 3L;
   private static final String TEXT_84 = ".";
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
   public void update() {
      this.animation.update(this.enabled);
      if (!this.animation.isMoving() && !this.enabled) {
         this.clickGuiScreen.getBinds().remove(this);
      }
   }

   @Generated
   public Module getModule() {
      return this.module;
   }

   @Override
   public void updateAnimation(float var1, float var2, float var3) {
      this.animation.setup(0.0F, 1.0F, TEXT_6, EasingFunctions.easingFunction15, var3);
      this.animation2.setTargetValue(this.enabled2 ? 1.0F : 0.0F);
      this.animation4.setTargetValue(1.0F);
      this.animation5.setTargetValue(0.0F);
      this.animation6.setTargetValue(1.0F);
      float var4 = Math.max(1.0F, TEXT_7 * (1.0F - this.animation.getValue6() / TEXT_8));
      float var5 = RenderContext.getValue();
      RenderContext.setValue(var5 * this.animation.getValue6());
      WorldToScreen.renderQuad(this.value, this.value2, this.value3, this.value4, var4);
      RenderContext.drawRoundedRect5(this.value, this.value2, this.value3, this.value4, TEXT_9, ThemeManager.getThemeColor2(ThemeColor.SHADOW));
      RenderContext.drawRoundedRectColored(this.value, this.value2, this.value3, this.value4, TEXT_10, TEXT_11, ColorHelper.packArgb(255, 255, 255, TEXT_12));
      RenderContext.drawRoundedRect(
         this.value, this.value2, this.value3, this.value4, TEXT_13, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND)
      );
      RenderContext.drawRoundedRect(
         this.value, this.value2, this.value3, this.value4, 1.0F, TEXT_14, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.module.getName()),
         this.value + TEXT_15,
         this.value2 + TEXT_16,
         13,
         ThemeManager.getThemeColor2(ThemeColor.TEXT)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(BUTTON),
         this.value + TEXT_17,
         this.value2 + TEXT_18,
         12,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(MOD_BINDA),
         this.value + TEXT_19,
         this.value2 + TEXT_20,
         12,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      float var6 = this.animation2.getValue();
      float var7 = (float)(Math.sin(System.currentTimeMillis() / TEXT_21) * TEXT_22 + TEXT_23);
      String var8 = this.enabled2 ? this.getLoadingDots() : this.getKeyName();
      String var9 = this.module.getKeyBind().getMode().getName();
      float var10 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.enabled2 ? TEXT_24 : var8, 12);
      float var11 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, 12);
      float var12 = Math.max(TEXT_25, var10 + TEXT_26) + var6 * TEXT_27;
      if (this.animation3.getValue() <= 0.0F) {
         this.animation3.snapTo(var12);
      }

      this.animation3.setTargetValue(var12);
      float var13 = this.animation3.getValue();
      float var14 = Math.max(TEXT_28, var11 + TEXT_29);
      float var15 = this.value + this.value3 - TEXT_30 - var13;
      float var16 = this.value + this.value3 - var14 - TEXT_31;
      float var17 = (this.animation4.getValue() - 1.0F) * TEXT_32 + var6 * (TEXT_33 + var7);
      float var18 = var15 - var17 * 2.0F;
      float var19 = this.value2 + TEXT_34 - var17 * TEXT_35;
      float var20 = var13 + var17 * 2.0F;
      float var21 = TEXT_36 + var17 * TEXT_37;
      float var22 = TEXT_38 + var17 * TEXT_39;
      int var23 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var24 = ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
      float var25 = Math.max(var6 * (TEXT_40 + TEXT_41 * var7), this.animation5.getValue() * TEXT_42);
      if (var25 > TEXT_43) {
         RenderContext.drawRoundedRect5(var18, var19, var20, var21, TEXT_44, ColorHelper.withAlpha(var23, var25));
      }

      int var26 = ColorHelper.lerpColor(ThemeManager.getThemeColor2(ThemeColor.BACKGROUND), var23, var6);
      if (!this.enabled2 && BindManager.isModuleBound(this.module.getKeyBind().getKey(), this.module)) {
         var26 = ColorHelper.lerpColor(var26, ColorHelper.packArgb(255, 78, 78, TEXT_45), TEXT_46);
      }

      RenderContext.drawRoundedRect(var18, var19, var20, var21, var22, var26);
      if (var6 > TEXT_47) {
         RenderContext.drawRoundedRect(var18, var19, var20, var21, 1.0F, var22, ColorHelper.withAlpha(var24, (TEXT_48 + TEXT_49 * var7) * var6));
      }

      float var27 = this.animation6.getValue();
      if (var27 < 1.0F) {
         float var28 = 2.0F + var27 * TEXT_50;
         RenderContext.drawRoundedRect(
            var18 - var28,
            var19 - var28,
            var20 + var28 * 2.0F,
            var21 + var28 * 2.0F,
            TEXT_51,
            var22 + var28,
            ColorHelper.withAlpha(var23, (1.0F - var27) * TEXT_52)
         );
      }

      float var32 = this.animation5.getValue();
      if (var32 > TEXT_53) {
         RenderContext.drawRoundedRect(
            var18, var19, var20, var21, var22, ColorHelper.withAlpha(ColorHelper.packArgb(255, 255, 255, TEXT_54), var32 * TEXT_55)
         );
      }

      float var29 = Math.clamp((var13 - var10) / TEXT_56, 0.0F, 1.0F);
      float var30 = Math.min(var15 + var13 / 2.0F - var10 / 2.0F, this.value + this.value3 - TEXT_57 - var10);
      int var31 = this.enabled2
         ? ColorHelper.packArgb(255, 255, 255, (int)((TEXT_58 + TEXT_59 * var7) * var29))
         : ColorHelper.withAlpha(var24, ThemeManager.getAlpha(ThemeColor.ACTIVE_TEXT) / TEXT_60 * TEXT_61 * var29);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var8, var30, this.value2 + TEXT_62, 12, var31);
      RenderContext.drawRoundedRect(var16, this.value2 + TEXT_63, var14, TEXT_64, TEXT_65, ThemeManager.getThemeColor2(ThemeColor.SELECTED));
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var9,
         var16 + (var14 - var11) * TEXT_66,
         this.value2 + TEXT_67,
         12,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      WorldToScreen.project(this.value, this.value2, this.value3, this.value4, var4);
      RenderContext.setValue(var5);
   }

   private String getLoadingDots() {
      int var1 = (int)(System.currentTimeMillis() / TEXT_82 % TEXT_83) + 1;
      return TEXT_84.repeat(var1);
   }

   private String getKeyName() {
      int var1 = this.module.getKeyBind().getKey();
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

   @Override
   public void render5(float var1, float var2, int var3) {
      String var4 = this.enabled2 ? TEXT_68 : this.getKeyName();
      float var5 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 12);
      float var6 = Math.max(this.animation3.getValue(), Math.max(TEXT_69, var5 + TEXT_70));
      float var7 = this.value + this.value3 - TEXT_71 - var6;
      if (this.enabled2) {
         if (var3 != 0) {
            this.module.getKeyBind().setKey(var3);
            this.enabled2 = false;
            this.onClick();
            BindManager.notifyConflict(var3);
            this.saveConfig();
         }
      } else {
         String var8 = this.module.getKeyBind().getMode().getName();
         float var9 = Math.max(TEXT_72, RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var8, 12) + TEXT_73);
         if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, var7, this.value2 + TEXT_74, var6, TEXT_75)) {
            this.enabled2 = true;
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_START);
            this.animation4.snapTo(TEXT_76);
         } else {
            if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - var9 - TEXT_77, this.value2 + TEXT_78, var9, TEXT_79)) {
               KeybindMode var10 = this.module.getKeyBind().getMode() == KeybindMode.TOGGLE ? KeybindMode.HOLD : KeybindMode.TOGGLE;
               this.module.getKeyBind().setMode(var10);
               ClientSounds.playSound(ClientSounds.ClientSoundEntry.MODE);
               this.saveConfig();
            }
         }
      }
   }

   @Override
   public void handleKeyPress3(int var1) {
      if (this.enabled2) {
         if (var1 == 256) {
            this.enabled2 = false;
            this.animation4.snapTo(TEXT_80);
            return;
         }

         if (var1 == 261 || var1 == 259) {
            this.module.getKeyBind().setKey(-1);
            this.enabled2 = false;
            this.onClick();
            this.saveConfig();
            return;
         }

         this.module.getKeyBind().setKey(var1);
         this.enabled2 = false;
         this.onClick();
         BindManager.notifyConflict(var1);
         this.saveConfig();
      }
   }

   public void setEnabled() {
      this.enabled = false;
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   public BindButton(Module var1, float var2, float var3, float var4, float var5) {
      super(DimasikClient.getDimasikClient().getManager().getClickGuiScreen());
      this.animation2 = new CategoryAnimation(0.0F, TEXT_1, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_2, EasingCurves.doubleTransform6);
      this.animation4 = new CategoryAnimation(1.0F, TEXT_3, EasingCurves.doubleTransform21);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_4, EasingCurves.doubleTransform6);
      this.animation6 = new CategoryAnimation(1.0F, TEXT_5, EasingCurves.doubleTransform6);
      this.enabled = true;
      this.enabled2 = false;
      this.module = var1;
      this.value = var2;
      this.value2 = var3;
      this.value3 = var4;
      this.value4 = var5;
   }

   private void onClick() {
      ClientSounds.playSound(this.module.getKeyBind().getKey() < 0 ? ClientSounds.ClientSoundEntry.BIND_RESET : ClientSounds.ClientSoundEntry.BIND_SET);
      this.animation5.snapTo(1.0F);
      this.animation6.snapTo(0.0F);
      this.animation4.snapTo(TEXT_81);
   }
}
