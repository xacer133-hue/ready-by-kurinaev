package dev.dimasik.client.ui.screen;

import dev.dimasik.client.module.misc.AutoInventory;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.OutgoingPacket;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class Screen_3 extends Screen {
   private static final float TEXT_1 = 425.0F;
   private static final float TEXT_2 = 800.0F;
   private static final float TEXT_3 = 504.0F;
   private static final float TEXT_4 = 1.882353F;
   private static final float TEXT_5 = 267.75F;
   private static final float TEXT_6 = 20.0F;
   private static final float TEXT_7 = 4.0F;
   private static final int TEXT_8 = 10;
   private final AutoInventory autoInventory;
   private final CategoryAnimation animation;
   private final List<Screen_3.InventorySlotEntry> inventorySlotEntryList;
   private AutoInventory.AutoInventoryEntry autoInventoryEntry;
   private AutoInventory.AutoInventoryEntry autoInventoryEntry2;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private Screen_3.Screen3Rect screen3Rect;
   private Screen_3.Screen3Rect screen3Rect2;
   private Screen_3.Screen3Rect screen3Rect3;
   private static final String COLLECTOR = "Collector";
   private static final float TEXT_9 = 7.0F;
   private static final float TEXT_10 = 255.0F;
   private static final float TEXT_11 = 800.0F;
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_13 = 504.0F;
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 425.0F;
   private static final float TEXT_16 = 0.5F;
   private static final float TEXT_17 = 267.75F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = 1.882353F;
   private static final float TEXT_20 = 0.85F;
   private static final float TEXT_21 = 0.15F;
   private static final float TEXT_22 = 14.0F;
   private static final float TEXT_23 = 133.875F;
   private static final float TEXT_24 = 0.22F;
   private static final float TEXT_25 = 800.0F;
   private static final float TEXT_26 = 504.0F;
   private static final float TEXT_27 = 20.0F;
   private static final float TEXT_28 = 425.0F;
   private static final float TEXT_29 = 267.75F;
   private static final float TEXT_30 = 425.0F;
   private static final float TEXT_31 = 267.75F;
   private static final float TEXT_32 = 8.0F;
   private static final String S = "S";
   private static final float TEXT_33 = 8.5F;
   private static final String F = "F";
   private static final float TEXT_34 = 8.5F;
   private static final float TEXT_35 = 36.0F;
   private static final float TEXT_36 = 425.0F;
   private static final float TEXT_37 = 0.5F;
   private static final String P = "P";
   private static final float TEXT_38 = 10.0F;
   private static final float TEXT_39 = 14.0F;
   private static final float TEXT_40 = 27.0F;
   private static final float TEXT_41 = 4.0F;
   private static final float TEXT_42 = 0.75F;
   private static final float TEXT_43 = 8.0F;
   private static final double TEXT_44 = 25.0;
   private static final String DIMASIK_CLIENT = "dimasik client";
   private static final float TEXT_45 = 35.0F;
   private static final float TEXT_46 = 3.5F;
   private static final float TEXT_47 = 8.75F;
   private static final float TEXT_48 = 12.0F;
   private static final float TEXT_49 = 0.5F;
   private static final float TEXT_50 = 3.0F;
   private static final float TEXT_51 = 16.0F;
   private static final float TEXT_52 = 6.0F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 425.0F;
   private static final float TEXT_55 = 20.0F;
   private static final String COLLECTOR_SECTION = "collector section";
   private static final float TEXT_56 = 16.0F;
   private static final float TEXT_57 = 6.75F;
   private static final float TEXT_58 = 4.5F;
   private static final float TEXT_59 = 6.75F;
   private static final float TEXT_60 = 32.0F;
   private static final float TEXT_61 = 223.75F;
   private static final float TEXT_62 = 8.0F;
   private static final double TEXT_63 = 10.0;
   private static final float TEXT_64 = 24.0F;
   private static final float TEXT_65 = 4.0F;
   private static final float TEXT_66 = 212.5F;
   private static final float TEXT_67 = 425.0F;
   private static final float TEXT_68 = 24.0F;
   private static final float TEXT_69 = 24.0F;
   private static final float TEXT_70 = 20.0F;
   private static final double TEXT_71 = 20.0;
   private static final double TEXT_72 = 20.0;
   private static final float TEXT_73 = 0.024F;
   private static final float TEXT_74 = 0.012F;
   private static final float TEXT_75 = 20.0F;
   private static final float TEXT_76 = 20.0F;
   private static final float TEXT_77 = 4.0F;
   private static final float TEXT_78 = 2.5F;
   private static final float TEXT_79 = 2.5F;
   private static final float TEXT_80 = 15.0F;
   private static final float TEXT_81 = 15.0F;
   private static final float TEXT_82 = 20.0F;
   private static final float TEXT_83 = 6.5F;
   private static final float TEXT_84 = 20.0F;
   private static final float TEXT_85 = 8.0F;
   private static final float TEXT_86 = 6.5F;
   private static final float TEXT_87 = 0.35F;
   private static final float TEXT_88 = 20.0F;
   private static final float TEXT_89 = 20.0F;
   private static final float TEXT_90 = 260.0F;
   private static final float TEXT_91 = 42.0F;
   private static final float TEXT_92 = 8.0F;
   private static final float TEXT_93 = 12.0F;
   private static final float TEXT_94 = 12.0F;
   private static final float TEXT_95 = 129.0F;
   private static final float TEXT_96 = 38.0F;
   private static final float TEXT_97 = 6.0F;
   private static final float TEXT_98 = 20.0F;
   private static final float TEXT_99 = 7.5F;
   private static final float TEXT_100 = 20.0F;
   private static final float TEXT_101 = 5.5F;
   private static final float TEXT_102 = 7.5F;
   private static final float TEXT_103 = 4.25F;
   private static final float TEXT_104 = 4.25F;
   private static final float TEXT_105 = 14.0F;
   private static final float TEXT_106 = 8.5F;
   private static final float TEXT_107 = 5.0F;
   private static final float TEXT_108 = 16.0F;
   private static final float TEXT_109 = 10.0F;
   private static final float TEXT_110 = 16.0F;
   private static final float TEXT_111 = 5.0F;
   private static final float TEXT_112 = 16.0F;
   private static final float TEXT_113 = 10.0F;
   private static final String TEXT_114 = "−";
   private static final float TEXT_115 = 4.0F;
   private static final float TEXT_116 = 5.5F;
   private static final float TEXT_117 = 11.0F;
   private static final float TEXT_118 = 16.0F;
   private static final float TEXT_119 = 6.75F;
   private static final float TEXT_120 = 0.5F;
   private static final float TEXT_121 = 3.4F;
   private static final float TEXT_122 = 6.75F;
   private static final String TEXT_123 = "+";
   private static final float TEXT_124 = 26.0F;
   private static final float TEXT_125 = 7.5F;
   private static final float TEXT_126 = 11.0F;
   private static final float TEXT_127 = 0.18F;
   private static final float TEXT_128 = 14.0F;
   private static final float TEXT_129 = 8.5F;
   private static final float TEXT_130 = 3.25F;
   private static final float TEXT_131 = 14.0F;
   private static final float TEXT_132 = 8.5F;
   private static final float TEXT_133 = 0.3F;
   private static final float TEXT_134 = 3.25F;
   private static final float TEXT_135 = 0.22F;
   private static final float TEXT_136 = 1.5F;
   private static final float TEXT_137 = 5.5F;
   private static final float TEXT_138 = 1.5F;
   private static final float TEXT_139 = 5.5F;
   private static final float TEXT_140 = 5.5F;
   private static final float TEXT_141 = 1.75F;
   private static final float TEXT_142 = 8.0F;
   private static final float TEXT_143 = 32.0F;
   private static final double TEXT_144 = 236.0;
   private static final double TEXT_145 = 223.75;
   private static final float TEXT_146 = 15.0F;
   private static final float TEXT_147 = 212.5F;

   private boolean contains(Screen_3.Screen3Rect var1, Vector2f var2) {
      return var1 != null && var1.contains(var2.x, var2.y);
   }

   public boolean isPauseScreen() {
      return false;
   }

   private void icon(String var1, float var2, float var3, float var4, int var5) {
      Render2D.drawText(Fonts.getIconFontPacket(), var1, var2, var3, (int)var4, var5);
   }

   private String fit(String var1, float var2, float var3) {
      if (this.width(Fonts.getRegularFont(), var1, var3) <= var2) {
         return var1;
      }

      String var4 = var1;

      while (var4.length() > 1 && this.width(Fonts.getRegularFont(), var4 + "", var3) > var2) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4 + "";
   }

   private boolean inside(double var1, double var3, double var5, double var7, double var9, double var11) {
      return var1 >= var5 && var1 <= var5 + var9 && var3 >= var7 && var3 <= var7 + var11;
   }

   public Screen_3(AutoInventory var1) {
      super(Component.literal(COLLECTOR));
      this.animation = new CategoryAnimation(0.0F, TEXT_9, EasingCurves.doubleTransform6);
      this.inventorySlotEntryList = new ArrayList<>();
      this.value5 = 1.0F;
      this.autoInventory = var1;
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   public void clearFocus() {
   }

   private Vector2f logicalMouse(float var1, float var2) {
      float var3 = this.value + TEXT_147;
      return new Vector2f(var3 + (var1 - var3) / this.value5, this.value6 + (var2 - this.value6) / this.value5);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      Vector2f var9 = WorldToScreen.toGuiCoords(var1, var3);
      Vector2f var10 = this.logicalMouse(var9.x, var9.y);
      if (this.inside(var10.x, var10.y, this.value + TEXT_142, this.value2 + TEXT_143, TEXT_144, TEXT_145)) {
         this.value8 = Math.clamp(this.value8 + (float)var7 * TEXT_146, this.value9, 0.0F);
      }

      return true;
   }

   private void drawHeader() {
      float var1 = this.value2 + TEXT_32;
      float var2 = this.iconWidth(S, TEXT_33);
      float var3 = this.iconWidth(F, TEXT_34);
      float var4 = var2 + var3 + TEXT_35;
      float var5 = this.value + (TEXT_36 - var4) * TEXT_37;
      this.icon(P, this.value + TEXT_38, var1, TEXT_39, ThemeManager.getThemeColor2(ThemeColor.MAIN));
      Render2D.drawRoundedRect4(this.value + TEXT_40, var1 + TEXT_41, TEXT_42, TEXT_43, 0.0F, ColorHelper.packArgb(255, 255, 255, TEXT_44));
      this.text(
         Fonts.getRegularFont(),
         DIMASIK_CLIENT,
         this.value + TEXT_45,
         var1 + TEXT_46,
         TEXT_47,
         ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
      );
      float var6 = var5 + TEXT_48;
      float var7 = var6 + var2 * TEXT_49;
      Render2D.drawRoundedRect4(var7 - TEXT_50, var1 + TEXT_51, TEXT_52, TEXT_53, 0.0F, ThemeManager.getThemeColor2(ThemeColor.MAIN));
      float var8 = this.value + TEXT_54 - TEXT_55;
      String var9 = COLLECTOR_SECTION;
      this.text(
         Fonts.getRegularFont(),
         var9,
         var8 + TEXT_56 - this.width(Fonts.getRegularFont(), var9, TEXT_57),
         var1 + TEXT_58,
         TEXT_59,
         ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
      );
   }

   private void toggle(float var1, float var2, boolean var3) {
      int var4 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT), TEXT_127);
      Render2D.drawRoundedRect4(var1, var2, TEXT_128, TEXT_129, TEXT_130, var3 ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : var4);
      Render2D.drawRoundedRect2(
         var1,
         var2,
         TEXT_131,
         TEXT_132,
         TEXT_133,
         TEXT_134,
         ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT), TEXT_135)
      );
      Render2D.drawRoundedRect4(
         var1 + TEXT_136 + (var3 ? TEXT_137 : 0.0F),
         var2 + TEXT_138,
         TEXT_139,
         TEXT_140,
         TEXT_141,
         var3 ? ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT) : ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
      );
   }

   private void drawSettings() {
      this.screen3Rect = this.screen3Rect2 = this.screen3Rect3 = null;
      if (this.autoInventoryEntry != null) {
         float var1 = this.value + TEXT_90;
         float var2 = this.value2 + TEXT_91;
         Render2D.drawItem5(var1, var2 - TEXT_92, TEXT_93, TEXT_94, this.autoInventoryEntry.getTargetStack(), false);
         float var3 = var1 + TEXT_95;
         float var4 = var3 - TEXT_96;
         String var5 = this.fit(this.autoInventoryEntry.getEntryName(), var4 - TEXT_97 - (var1 + TEXT_98), TEXT_99);
         this.text(
            Fonts.getRegularFont(),
            var5,
            var1 + TEXT_100,
            var2 - TEXT_101,
            TEXT_102,
            this.autoInventoryEntry.getEnabled()
               ? ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
               : ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
         );
         this.toggle(var3, var2 - TEXT_103, this.autoInventoryEntry.getEnabled());
         this.screen3Rect = new Screen_3.Screen3Rect(var3, var2 - TEXT_104, TEXT_105, TEXT_106);
         this.screen3Rect2 = new Screen_3.Screen3Rect(var4, var2 - TEXT_107, TEXT_108, TEXT_109);
         this.screen3Rect3 = new Screen_3.Screen3Rect(var4 + TEXT_110, var2 - TEXT_111, TEXT_112, TEXT_113);
         this.text(
            Fonts.getRegularFont(),
            TEXT_114,
            var4 + TEXT_115,
            var2 - TEXT_116,
            TEXT_117,
            ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
         );
         String var6 = String.valueOf(this.autoInventoryEntry.getCount());
         this.text(
            Fonts.getRegularFont(),
            var6,
            var4 + TEXT_118 - this.width(Fonts.getRegularFont(), var6, TEXT_119) * TEXT_120,
            var2 - TEXT_121,
            TEXT_122,
            this.autoInventoryEntry.getEnabled()
               ? ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
               : ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
         );
         this.text(
            Fonts.getRegularFont(),
            TEXT_123,
            var4 + TEXT_124,
            var2 - TEXT_125,
            TEXT_126,
            ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
         );
      }
   }

   public void onClose() {
      if (this.autoInventory.countEnabled() > 0 && !this.autoInventory.getEnabled4()) {
         this.autoInventory.rebuild();
      }

      super.onClose();
   }

   private float iconWidth(String var1, float var2) {
      return Fonts.getIconFontPacket().getBitmapFont().getTextWidth(var1, var2, 0.0F);
   }

   private float width(OutgoingPacket var1, String var2, float var3) {
      return var1.getBitmapFont().getTextWidth(var2, var3, 0.0F);
   }

   private void drawGrid(List<AutoInventory.AutoInventoryEntry> var1, float var2, float var3) {
      float var4 = this.value2 + TEXT_60;
      float var5 = TEXT_61;
      float var6 = this.value + TEXT_62;
      float var7 = (float)Math.ceil(var1.size() / TEXT_63);
      float var8 = Math.max(0.0F, var7 * TEXT_64 - TEXT_65);
      this.value9 = Math.min(0.0F, var5 - var8);
      this.value8 = Math.clamp(this.value8, this.value9, 0.0F);
      this.value7 = Math.clamp(this.value7, this.value9, 0.0F);
      this.autoInventoryEntry2 = null;
      this.inventorySlotEntryList.clear();
      float var9 = this.value + TEXT_66;
      RenderContext.pushClipRect(
         var9 + (this.value - var9) * this.value5, this.value6 + (var4 - this.value6) * this.value5, TEXT_67 * this.value5, var5 * this.value5
      );

      for (int var10 = 0; var10 < var1.size(); var10++) {
         AutoInventory.AutoInventoryEntry var11 = (AutoInventory.AutoInventoryEntry)var1.get(var10);
         float var12 = var6 + var10 % 10 * TEXT_68;
         float var13 = var4 + var10 / 10 * TEXT_69 + this.value7;
         if (!(var13 + TEXT_70 < var4) && !(var13 > var4 + var5)) {
            boolean var14 = this.inside(var2, var3, var12, var13, TEXT_71, TEXT_72);
            if (var14) {
               this.autoInventoryEntry2 = var11;
            }

            float var15 = var11 == this.autoInventoryEntry ? TEXT_73 : (var14 ? TEXT_74 : 0.0F);
            if (var15 > 0.0F) {
               Render2D.drawRoundedRect4(
                  var12, var13, TEXT_75, TEXT_76, TEXT_77, ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), var15)
               );
            }

            Render2D.drawItem5(var12 + TEXT_78, var13 + TEXT_79, TEXT_80, TEXT_81, var11.getTargetStack(), false);
            if (var11.getCount() > 1) {
               String var16 = String.valueOf(var11.getCount());
               this.text(
                  Fonts.getRegularFont(),
                  var16,
                  var12 + TEXT_82 - 2.0F - this.width(Fonts.getRegularFont(), var16, TEXT_83),
                  var13 + TEXT_84 - TEXT_85,
                  TEXT_86,
                  var11.getEnabled()
                     ? ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     : ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), TEXT_87)
               );
            }

            this.inventorySlotEntryList.add(new Screen_3.InventorySlotEntry(new Screen_3.Screen3Rect(var12, var13, TEXT_88, TEXT_89), var11));
         }
      }

      RenderContext.popState();
   }

   private void text(OutgoingPacket var1, String var2, float var3, float var4, float var5, int var6) {
      Render2D.drawText(var1, var2, var3, var4, (int)var5, var6);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      this.animation.setTargetValue(1.0F);
      float var5 = Math.clamp(this.animation.getValue(), 0.0F, 1.0F);
      RenderContext.setValue(TEXT_10 * var5);
      this.value3 = (this.minecraft.getWindow().getScreenWidth() - TEXT_11) * TEXT_12;
      this.value4 = (this.minecraft.getWindow().getScreenHeight() - TEXT_13) * TEXT_14;
      this.value = (this.minecraft.getWindow().getScreenWidth() - TEXT_15) * TEXT_16;
      this.value2 = (this.minecraft.getWindow().getScreenHeight() - TEXT_17) * TEXT_18;
      this.value5 = TEXT_19 * (TEXT_20 + var5 * TEXT_21);
      float var6 = this.value2 + (1.0F - var5) * TEXT_22;
      this.value6 = var6 + TEXT_23;
      Vector2f var7 = WorldToScreen.toGuiCoords(var2, var3);
      Vector2f var8 = this.logicalMouse(var7.x, var7.y);
      List var9 = this.autoInventory.syncEntries();
      if (this.autoInventoryEntry == null && !var9.isEmpty()) {
         this.autoInventoryEntry = (AutoInventory.AutoInventoryEntry)var9.getFirst();
      }

      this.value7 = this.value7 + (this.value8 - this.value7) * TEXT_24;
      Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getRegularFont(), Fonts.getIconFontPacket());
      Render2D.drawRect(this.value3, this.value4, TEXT_25, TEXT_26, TEXT_27);
      WorldToScreen.renderQuad(this.value, var6, TEXT_28, TEXT_29, this.value5);
      this.drawHeader();
      this.drawGrid(var9, var8.x, var8.y);
      this.drawSettings();
      WorldToScreen.project(this.value, var6, TEXT_30, TEXT_31, this.value5);
      Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getRegularFont(), Fonts.getIconFontPacket());
      RenderContext.resetValue();
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
      Vector2f var4 = this.logicalMouse(var3.x, var3.y);
      if (var1.button() == 0) {
         if (this.contains(this.screen3Rect, var4)) {
            this.autoInventoryEntry.setEnabled3(!this.autoInventoryEntry.getEnabled());
            return true;
         }

         if (this.contains(this.screen3Rect2, var4)) {
            this.autoInventoryEntry.setCount(this.autoInventoryEntry.getCount() - 1);
            return true;
         }

         if (this.contains(this.screen3Rect3, var4)) {
            this.autoInventoryEntry.setCount(this.autoInventoryEntry.getCount() + 1);
            return true;
         }

         for (Screen_3.InventorySlotEntry var6 : this.inventorySlotEntryList) {
            if (var6.bounds.contains(var4.x, var4.y)) {
               this.autoInventoryEntry = var6.entry;
               return true;
            }
         }
      }

      if (var1.button() == 1 && this.autoInventoryEntry2 != null) {
         this.autoInventoryEntry2.setEnabled3(!this.autoInventoryEntry2.getEnabled());
         return true;
      } else {
         return true;
      }
   }

   private record InventorySlotEntry(Screen_3.Screen3Rect bounds, AutoInventory.AutoInventoryEntry entry) {
   }

   private record Screen3Rect(float x, float y, float width, float height) {
      public boolean contains(float var1, float var2) {
         return var1 >= this.x && var1 <= this.x + this.width && var2 >= this.y && var2 <= this.y + this.height;
      }
   }
}
