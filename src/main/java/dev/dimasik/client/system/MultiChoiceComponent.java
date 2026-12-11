package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class MultiChoiceComponent extends SettingComponent<MultiChoiceSetting> {
   private static final int TEXT_114 = 5;
   private static final float TEXT_210 = 26.0F;
   private static final float TEXT_310 = 22.0F;
   private static final float TEXT_410 = 4.0F;
   private static final float TEXT_510 = 42.0F;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation2;
   private boolean enabled;
   private ModuleOption moduleOption;
   private float value5;
   private float value22;
   private boolean enabled2;
   private float value32;
   private static final float TEXT_6 = 24.0F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 14.0F;
   private static final float TEXT_9 = 24.0F;
   private static final float TEXT_10 = 5.0F;
   private static final float TEXT_11 = 100.0F;
   private static final float TEXT_12 = 100.0F;
   private static final float TEXT_13 = 6.0F;
   private static final float TEXT_14 = 96.0F;
   private static final float TEXT_15 = 72.0F;
   private static final float TEXT_16 = 4.0F;
   private static final float TEXT_17 = 92.0F;
   private static final float TEXT_18 = 6.0F;
   private static final float TEXT_19 = 16.0F;
   private static final String NE_VYBRANO = "Не выбрано";
   private static final float TEXT_20 = 60.0F;
   private static final float TEXT_21 = 12.0F;
   private static final float TEXT_22 = 92.0F;
   private static final float TEXT_23 = 4.5F;
   private static final float TEXT_24 = 22.0F;
   private static final float TEXT_25 = 5.0F;
   private static final float TEXT_26 = 16.0F;
   private static final float TEXT_27 = 16.0F;
   private static final String GUI_ARROW = "gui/arrow";
   private static final String TEXT_28 = "...";
   private static final float TEXT_29 = 26.0F;
   private static final float TEXT_30 = 26.0F;
   private static final float TEXT_31 = 50.0F;
   private static final float TEXT_32 = 5.0F;
   private static final float TEXT_33 = 4.0F;
   private static final float TEXT_34 = 26.0F;
   private static final float TEXT_35 = 4.0F;
   private static final float TEXT_36 = 4.0F;
   private static final float TEXT_37 = 1.25F;
   private static final float TEXT_38 = 4.0F;
   private static final float TEXT_39 = 24.0F;
   private static final float TEXT_40 = 22.0F;
   private static final float TEXT_41 = 14.0F;
   private static final float TEXT_42 = 255.0F;
   private static final float TEXT_43 = 14.0F;
   private static final float TEXT_44 = 14.0F;
   private static final float TEXT_45 = 8.0F;
   private static final float TEXT_46 = 4.0F;
   private static final float TEXT_47 = 26.0F;
   private static final float TEXT_48 = 26.0F;
   private static final float TEXT_49 = 12.0F;
   private static final float TEXT_50 = 3.0F;
   private static final float TEXT_51 = 16.0F;
   private static final float TEXT_52 = 12.0F;
   private static final float TEXT_53 = 4.0F;
   private static final float TEXT_54 = 0.85F;
   private static final float TEXT_55 = 4.0F;
   private static final float TEXT_56 = 4.0F;
   private static final float TEXT_57 = 5.0F;
   private static final float TEXT_58 = 100.0F;
   private static final double TEXT_59 = 100.0;
   private static final float TEXT_60 = 4.0F;
   private static final float TEXT_61 = 26.0F;
   private static final float TEXT_62 = 50.0F;
   private static final float TEXT_63 = 5.0F;
   private static final float TEXT_64 = 4.0F;
   private static final float TEXT_65 = 26.0F;
   private static final float TEXT_66 = 26.0F;
   private static final float TEXT_67 = 26.0F;
   private static final float TEXT_68 = 50.0F;
   private static final float TEXT_69 = 5.0F;
   private static final float TEXT_70 = 4.0F;
   private static final float TEXT_71 = 26.0F;
   private static final float TEXT_72 = 4.0F;
   private static final float TEXT_73 = 4.0F;
   private static final float TEXT_74 = 8.0F;
   private static final float TEXT_75 = 15.0F;
   private static final float TEXT_76 = 4.0F;
   private static final double TEXT_77 = 10.0;
   private static final float TEXT_78 = 4.0F;
   private static final float TEXT_79 = 26.0F;
   private static final float TEXT_80 = 26.0F;
   private static final float TEXT_81 = 22.0F;
   private static final float TEXT_82 = 1.25F;
   private static final float TEXT_83 = 4.0F;
   private static final float TEXT_84 = 26.0F;
   private static final float TEXT_85 = 26.0F;
   private static final float TEXT_86 = 50.0F;
   private static final float TEXT_87 = 5.0F;
   private static final float TEXT_88 = 4.0F;
   private static final float TEXT_89 = 26.0F;
   private static final float TEXT_90 = 4.0F;
   private static final float TEXT_91 = 26.0F;
   private static final float TEXT_92 = 159.0F;
   private static final String TEXT_93 = "...";
   private static final float TEXT_94 = 16.0F;
   private static final String DONAT = "Донат";
   private static final String DEFAULT = "Default";
   private static final float TEXT_95 = 255.0F;
   private static final int TEXT_96 = 16777215;
   private static final float TEXT_97 = 10.0F;
   private static final float TEXT_98 = -1.0F;
   private static final float TEXT_99 = -1.0F;
   private static final float TEXT_100 = 0.5F;
   private static final float TEXT_101 = 0.5F;
   private static final float TEXT_102 = 0.5F;
   private static final float TEXT_103 = 0.5F;
   private static final long TEXT_104 = 280L;
   private static final long TEXT_105 = 3L;
   private static final String TEXT_106 = ".";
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
   private static final float TEXT_107 = 15.0F;
   private static final float TEXT_108 = 3.5F;
   private static final float TEXT_109 = 3.5F;
   private static final float TEXT_110 = 255.0F;
   private static final float TEXT_111 = 0.9F;
   private static final float TEXT_112 = 0.7F;
   private static final float TEXT_113 = 22.0F;

   @Override
   public void onValueChanged2() {
      for (ModuleOption var2 : this.t3.getValue()) {
         var2.getAnimation2().update(var2.getBooleanSupplier().getAsBoolean());
         var2.getAnimation().setTargetValue(var2 == this.t3.getModuleOption() ? 1.0F : 0.0F);
      }
   }

   private String getKeyName(int var1) {
      if (var1 < 0) {
         return "";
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

   @Override
   public void handleKeyInput(int var1) {
      if (this.moduleOption != null) {
         if (var1 == 256) {
            this.moduleOption = null;
         } else if (var1 != 261 && var1 != 259) {
            this.moduleOption.getKeyBind().setKey(var1);
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_SET);
            BindManager.notifyConflict(var1);
            this.moduleOption = null;
            this.saveConfig();
         } else {
            this.moduleOption.getKeyBind().setKey(-1);
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_RESET);
            this.moduleOption = null;
            this.saveConfig();
         }
      }
   }

   @Override
   public boolean getEnabled() {
      return this.moduleOption != null;
   }

   private float interpolate(float var1, float var2, float var3, float var4) {
      float var5 = var2 + var3 / 2.0F;
      return var5 + (var1 - var5) / var4;
   }

   @Override
   public boolean mouseClicked3(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      List var4 = this.getEnabledOptions();
      if (var4.isEmpty()) {
         return false;
      }

      float var5 = this.getHeight(var4);
      float var6 = Math.min(5, var4.size()) * TEXT_66;
      float var7 = var4.size() * TEXT_67;
      float var8 = Math.max(0.0F, var7 - var6);
      this.value5 = Math.clamp(this.value5, 0.0F, var8);
      float var9 = this.clampToViewport(this.value + this.value3 - TEXT_68, var5);
      float var10 = this.clampScroll(this.value2 + this.value4 + TEXT_69, TEXT_70 + Math.min(5, var4.size()) * TEXT_71);
      float var11 = var10 + TEXT_72;
      float var12 = TEXT_73 + var6;
      float var13 = this.getHeight();
      float var14 = this.interpolate(var1, var9, var5, var13);
      float var15 = this.interpolate(var2, var10, var12, var13);
      if (!WorldToScreen.isPointInRect(var14, var15, var9, var10, var5, var12) && this.moduleOption == null) {
         return false;
      }

      if (this.moduleOption != null) {
         if (var3 != 0) {
            this.moduleOption.getKeyBind().setKey(var3);
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_SET);
            BindManager.notifyConflict(var3);
            this.moduleOption = null;
            this.saveConfig();
         }

         return true;
      } else {
         boolean var16 = var8 > 0.0F;
         float var17 = var5 - TEXT_74 - (var16 ? 8 : 0);
         if (var3 == 0 && var16) {
            float var18 = var9 + var5 - TEXT_75;
            if (WorldToScreen.isPointInRect(var14, var15, var18 - TEXT_76, var11, TEXT_77, var6)) {
               this.handleDrag(var15, var11, var6, var7, var8);
               return true;
            }
         }

         if (WorldToScreen.isPointInRect(var14, var15, var9 + TEXT_78, var11, var17, var6)) {
            float var22 = var15 - var11 + this.value5;
            int var19 = (int)(var22 / TEXT_79);
            float var20 = var22 - var19 * TEXT_80;
            if (var19 >= 0 && var19 < var4.size() && var20 <= TEXT_81) {
               ModuleOption var21 = (ModuleOption)var4.get(var19);
               if (var3 == 1) {
                  this.moduleOption = var21;
                  ClientSounds.playSound(ClientSounds.ClientSoundEntry.BIND_START);
               } else if (var3 == 0 && this.t3.getModuleOption() != var21) {
                  this.t3.onOptionChanged(var21);
                  ClientSounds.playEntry(ClientSounds.ClientSoundEntry.MODE, (float)var19 / Math.max(1, var4.size() - 1));
               }
            }

            return true;
         } else {
            return var3 == 0;
         }
      }
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   @Override
   public void setEnabled() {
      this.enabled = false;
      this.moduleOption = null;
      this.enabled2 = false;
   }

   private String trimToWidth(String var1, float var2, float var3) {
      if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, (int)var3) <= var2) {
         return var1;
      }

      String var4 = TEXT_28;
      int var5 = var1.length();

      while (var5 > 0) {
         var5 = var1.offsetByCodePoints(var5, -1);
         String var6 = var1.substring(0, var5) + var4;
         if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, (int)var3) <= var2) {
            return var6;
         }
      }

      return var4;
   }

   private void updateDrag(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.easeOutQuad(var3, var4);
      float var7 = var3 - var6;
      if (!(var7 <= 0.0F) && !(var5 <= 0.0F)) {
         float var8 = Math.clamp((var1 - this.value32 - var2) / var7, 0.0F, 1.0F);
         this.value5 = var8 * var5;
         this.value22 = this.value5;
         this.animation2.snapTo(this.value5);
      } else {
         this.reset();
      }
   }

   @Override
   public void render4(float var1, float var2, float var3) {
      this.value4 = TEXT_9;
      this.animation3.setTargetValue(this.enabled ? 1.0F : 0.0F);
      int var4 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.OPEN_SETTING_TEXT),
         ThemeManager.getThemeColor2(ThemeColor.DEOPEN_SETTING_TEXT),
         this.animation3.getValue()
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(this.t3.getName()),
         this.value,
         this.value2 + TEXT_10,
         13,
         ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT)
      );
      RenderContext.drawRoundedRect(
         this.value + this.value3 - TEXT_11,
         this.value2,
         TEXT_12,
         this.value4,
         1.0F,
         TEXT_13,
         ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      ModuleOption var5 = this.t3.getModuleOption();
      if (this.isDonatOption(var5)) {
         RenderContext.pushClipRect(this.value + this.value3 - TEXT_14, this.value2 + 2.0F, TEXT_15, this.value4 - TEXT_16);
         this.drawOption(var5, this.value + this.value3 - TEXT_17, this.value2 + TEXT_18, TEXT_19, var4);
         RenderContext.popState();
      } else {
         String var6 = var5 == null ? Translator.translate(NE_VYBRANO) : Translator.translate(var5.getText());
         RenderContext.drawText(
            Fonts.getMediumFontPacket(), this.trimToWidth(var6, TEXT_20, TEXT_21), this.value + this.value3 - TEXT_22, this.value2 + TEXT_23, 12, var4
         );
      }

      RenderContext.drawTexturedRect(
         this.value + this.value3 - TEXT_24, this.value2 + TEXT_25, TEXT_26, TEXT_27, 0.0F, var4, IdentifierFactory.getImageIdentifier(GUI_ARROW)
      );
   }

   private void handleDrag(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.easeOutQuad(var3, var4);
      float var7 = var3 - var6;
      float var8 = var2 + var7 * (var5 <= 0.0F ? 0.0F : this.value5 / var5);
      this.value32 = var1 >= var8 && var1 <= var8 + var6 ? var1 - var8 : var6 / 2.0F;
      this.enabled2 = true;
      this.updateDrag(var1, var2, var3, var4, var5);
   }

   private String getCaret() {
      int var1 = (int)(System.currentTimeMillis() / TEXT_104 % TEXT_105) + 1;
      return TEXT_106.repeat(var1);
   }

   private float getHeight() {
      return Math.max(1.0F, TEXT_82 * (1.0F - this.animation3.getValue() / TEXT_83));
   }

   private void drawOption(ModuleOption var1, float var2, float var3, float var4, int var5) {
      char var6 = RankRegistry.getSymbol(var1.getText());
      int var7 = Math.clamp(Math.round((var5 >>> 24) * RenderContext.getValue() / TEXT_95), 0, 255);
      if (var7 != 0) {
         int var8 = var7 << 24 | TEXT_96;
         Minecraft var9 = Minecraft.getInstance();
         if (var9.gui.screen() instanceof ClickGuiScreen var10) {
            GuiGraphicsExtractor var29 = var10.getFrameContext();
            if (var29 != null) {
               float var12 = var9.getWindow().getGuiScale();
               Vector4f var13 = this.toScreenRect(var2, var3, var4, var4);
               boolean var14 = RenderContext.getEnabled();
               if (var14) {
                  Vector4f var15 = RenderContext.getColor();
                  Vector4f var16 = this.toScreenRect(var15.x, var15.y, var15.z, var15.w);
                  int var17 = (int)Math.floor(var16.x / var12);
                  int var18 = (int)Math.floor(var16.y / var12);
                  int var19 = (int)Math.ceil((var16.x + var16.z) / var12);
                  int var20 = (int)Math.ceil((var16.y + var16.w) / var12);
                  if (var19 <= var17 || var20 <= var18) {
                     return;
                  }

                  var29.enableScissor(var17, var18, var19, var20);
               }

               var29.pose().pushMatrix();

               try {
                  float var30 = var13.w / (TEXT_97 * var12);
                  var29.pose().translate(var13.x / var12, var13.y / var12);
                  var29.pose().scale(var30, var30);
                  NameProtectFormatter.incrementDepth();

                  try {
                     var29.text(var9.font, String.valueOf(var6), 0, 0, var8, false);
                  } finally {
                     NameProtectFormatter.releaseScope();
                  }
               } finally {
                  var29.pose().popMatrix();
                  if (var14) {
                     var29.disableScissor();
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean mouseClicked2(float var1, float var2, double var3) {
      if (!this.enabled) {
         return false;
      }

      List var5 = this.getEnabledOptions();
      float var6 = this.getHeight(var5);
      float var7 = Math.min(5, var5.size()) * TEXT_84;
      float var8 = var5.size() * TEXT_85;
      float var9 = Math.max(0.0F, var8 - var7);
      float var10 = this.clampToViewport(this.value + this.value3 - TEXT_86, var6);
      float var11 = this.clampScroll(this.value2 + this.value4 + TEXT_87, TEXT_88 + Math.min(5, var5.size()) * TEXT_89);
      float var12 = TEXT_90 + var7;
      float var13 = this.getHeight();
      float var14 = this.interpolate(var1, var10, var6, var13);
      float var15 = this.interpolate(var2, var11, var12, var13);
      if (!WorldToScreen.isPointInRect(var14, var15, var10, var11, var6, var12)) {
         return false;
      }

      float var16 = this.value22;
      this.value22 = this.value22 - (float)var3 * TEXT_91;
      this.value22 = Math.clamp(this.value22, 0.0F, var9);
      if (var16 != this.value22) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
      }

      return true;
   }

   public MultiChoiceComponent(MultiChoiceSetting var1) {
      super(var1, TEXT_6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_7);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_8, EasingCurves.doubleTransform6);
   }

   @Override
   public void onMouseClick(float var1, float var2, int var3) {
      if (var3 == 0 && WorldToScreen.isPointInRect(var1, var2, this.value + this.value3 - TEXT_58, this.value2, TEXT_59, this.value4)) {
         this.enabled = !this.enabled;
         ClientSounds.playSound(this.enabled ? ClientSounds.ClientSoundEntry.PICKER_OPEN : ClientSounds.ClientSoundEntry.PICKER_CLOSE);
         if (!this.enabled) {
            this.enabled2 = false;
         }
      } else if (this.enabled) {
         List var4 = this.getEnabledOptions();
         if (var4.isEmpty()) {
            this.enabled = false;
         } else {
            float var5 = this.getHeight(var4);
            float var6 = TEXT_60 + Math.min(5, var4.size()) * TEXT_61;
            float var7 = this.clampToViewport(this.value + this.value3 - TEXT_62, var5);
            float var8 = this.clampScroll(this.value2 + this.value4 + TEXT_63, TEXT_64 + Math.min(5, var4.size()) * TEXT_65);
            float var9 = this.getHeight();
            float var10 = this.interpolate(var1, var7, var5, var9);
            float var11 = this.interpolate(var2, var8, var6, var9);
            if (!WorldToScreen.isPointInRect(var10, var11, var7, var8, var5, var6)) {
               this.enabled = false;
               this.moduleOption = null;
               this.enabled2 = false;
            }
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   private void reset() {
      this.value5 = 0.0F;
      this.value22 = 0.0F;
      this.animation2.snapTo(0.0F);
      this.enabled2 = false;
   }

   private List<ModuleOption> getEnabledOptions() {
      return this.t3.getValue().stream().filter(var0 -> var0.getBooleanSupplier().getAsBoolean()).toList();
   }

   private boolean isDonatOption(ModuleOption var1) {
      return var1 != null && DONAT.equals(this.t3.getName()) && !DEFAULT.equals(var1.getText());
   }

   private float easeOutQuad(float var1, float var2) {
      return Math.max(TEXT_113, var1 * var1 / var2);
   }

   private Vector4f toScreenRect(float var1, float var2, float var3, float var4) {
      Minecraft var5 = Minecraft.getInstance();
      float var6 = var5.getWindow().getScreenWidth();
      float var7 = var5.getWindow().getScreenHeight();
      float var8 = TEXT_98 + var1 * 2.0F / var6;
      float var9 = 1.0F - var2 * 2.0F / var7;
      float var10 = TEXT_99 + (var1 + var3) * 2.0F / var6;
      float var11 = 1.0F - (var2 + var4) * 2.0F / var7;
      Vector3f var12 = RenderContext.getMatrix().transformPosition(var8, var9, 0.0F, new Vector3f());
      Vector3f var13 = RenderContext.getMatrix().transformPosition(var10, var11, 0.0F, new Vector3f());
      float var14 = (Math.min(var12.x, var13.x) + 1.0F) * var6 * TEXT_100;
      float var15 = (1.0F - Math.max(var12.y, var13.y)) * var7 * TEXT_101;
      float var16 = (Math.max(var12.x, var13.x) + 1.0F) * var6 * TEXT_102;
      float var17 = (1.0F - Math.min(var12.y, var13.y)) * var7 * TEXT_103;
      return new Vector4f(var14, var15, var16 - var14, var17 - var15);
   }

   private void renderSlider(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 + var2 - TEXT_107;
      float var8 = this.easeOutQuad(var4, var5);
      float var9 = var4 - var8;
      float var10 = var3 + var9 * (this.value5 / var6) - 1.0F;
      RenderContext.drawRoundedRect(var7, var3, TEXT_108, var4, 1.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      RenderContext.drawRoundedRect(
         var7,
         var10,
         TEXT_109,
         var8,
         1.0F,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.SCROLL),
            ThemeManager.getAlpha(ThemeColor.SCROLL) / TEXT_110 * (this.enabled2 ? TEXT_111 : TEXT_112)
         )
      );
   }

   @Override
   public void onMouseReleased(float var1, float var2, int var3) {
      if (var3 == 0) {
         this.enabled2 = false;
      }
   }

   private float getHeight(List<ModuleOption> var1) {
      boolean var2 = var1.size() > 5;
      float var3 = TEXT_92;

      for (ModuleOption var5 : var1) {
         String var6 = var5 == this.moduleOption ? TEXT_93 : this.getKeyName(var5.getKeyBind().getKey());
         float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, 10);
         float var8 = this.isDonatOption(var5)
            ? RankIconProvider.scaleWidth(RankRegistry.getSymbol(var5.getText()), TEXT_94)
            : RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), Translator.translate(var5.getText()), 11);
         var3 = Math.max(var3, var8 + var7 + (var2 ? 56 : 48));
      }

      return var3;
   }

   @Override
   public void render(float var1, float var2, float var3) {
      List var4 = this.getEnabledOptions();
      if (var4.isEmpty()) {
         this.reset();
      } else {
         float var5 = this.getHeight(var4);
         int var6 = Math.min(5, var4.size());
         float var7 = var6 * TEXT_29;
         float var8 = var4.size() * TEXT_30;
         float var9 = Math.max(0.0F, var8 - var7);
         this.value22 = Math.clamp(this.value22, 0.0F, var9);
         this.animation2.setTargetValue(this.value22);
         this.value5 = this.animation2.getValue();
         float var10 = this.clampToViewport(this.value + this.value3 - TEXT_31, var5);
         float var11 = this.clampScroll(this.value2 + this.value4 + TEXT_32, TEXT_33 + Math.min(5, var4.size()) * TEXT_34);
         float var12 = var11 + TEXT_35;
         float var13 = TEXT_36 + var7;
         if (this.enabled2 && var9 > 0.0F) {
            this.updateDrag(var2, var12, var7, var8, var9);
         }

         if (var9 <= 0.0F) {
            this.reset();
         }

         float var14 = Math.max(1.0F, TEXT_37 * (1.0F - this.animation3.getValue() / TEXT_38));
         float var15 = RenderContext.getValue();
         WorldToScreen.renderQuad(var10, var11, var5, var13, var14);
         RenderContext.setValue(var15 * this.animation3.getValue());
         RenderContext.drawRoundedRect5(var10, var11, var5, var13, TEXT_39, ThemeManager.getThemeColor2(ThemeColor.SHADOW));
         RenderContext.drawRoundedRectColored(
            var10, var11, var5, var13, TEXT_40, TEXT_41, ColorHelper.packArgb(255, 255, 255, TEXT_42 * this.animation3.getValue())
         );
         RenderContext.drawRoundedRect(var10, var11, var5, var13, TEXT_43, ThemeManager.getThemeColor2(ThemeColor.BACKGROUND));
         RenderContext.drawRoundedRect(var10, var11, var5, var13, 1.0F, TEXT_44, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
         boolean var16 = var9 > 0.0F;
         float var17 = var5 - TEXT_45 - (var16 ? 8 : 0);
         RenderContext.pushClipRect(var10 + TEXT_46, var12, var17, var7);

         for (int var18 = 0; var18 < var4.size(); var18++) {
            ModuleOption var19 = (ModuleOption)var4.get(var18);
            float var20 = var12 + var18 * TEXT_47 - this.value5;
            if (!(var20 + TEXT_48 < var12) && !(var20 > var12 + var7)) {
               float var21 = var19.getAnimation().getValue();
               int var22 = ColorHelper.lerpColor(
                  ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var21
               );
               if (this.isDonatOption(var19)) {
                  this.drawOption(var19, var10 + TEXT_49, var20 + TEXT_50, TEXT_51, var22);
               } else {
                  RenderContext.drawText(
                     Fonts.getMediumFontPacket(), Translator.translate(var19.getText()), var10 + TEXT_52, var20 + TEXT_53, 11, var22
                  );
               }

               String var23 = var19 == this.moduleOption ? this.getCaret() : this.getKeyName(var19.getKeyBind().getKey());
               float var24 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var23, 10);
               int var25 = BindManager.getBindColor(
                  var19.getKeyBind().getKey(),
                  var19 == this.moduleOption,
                  ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), TEXT_54),
                  ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
                  this.t3
               );
               RenderContext.drawText(Fonts.getMediumFontPacket(), var23, var10 + TEXT_55 + var17 - var24 - TEXT_56, var20 + TEXT_57, 10, var25);
            }
         }

         RenderContext.popState();
         if (var16) {
            this.renderSlider(var10, var5, var12, var7, var8, var9);
         }

         RenderContext.setValue(var15);
         WorldToScreen.project(var10, var11, var5, var13, var14);
      }
   }
}
