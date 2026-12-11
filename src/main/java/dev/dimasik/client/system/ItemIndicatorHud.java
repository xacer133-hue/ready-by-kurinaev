package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.FuntimeHelper;
import dev.dimasik.client.module.misc.HolyWorldHelper;
import dev.dimasik.client.module.misc.RwHelper;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.Generated;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class ItemIndicatorHud extends HudElementBase implements HudElement {
   private static final float TEXT_1 = 28.0F;
   private static final float TEXT_2 = 4.0F;
   private static final float TEXT_3 = 8.0F;
   private static final int TEXT_4 = 7;
   private final Matrix4f matrix = new Matrix4f();
   private final Vector4f color = new Vector4f();
   private final Vector4i vector4i = new Vector4i(-1);
   private final List<BatchedItemAtlas.BatchedItemEntry> batchedItemEntryList = new ArrayList<>();
   private final SliderSetting sliderSetting;
   private final SettingsPopup itemindicator;
   private final EventListener<Render2DEvent> eventListener = this::render;
   private static final String ITEMINDICATOR = "ItemIndicator";
   private static final float TEXT_5 = 1226.0F;
   private static final float TEXT_6 = 1029.0F;
   private static final String ITEMINDICATOR2 = "ItemIndicator";
   private static final String SIZE = "Размер";
   private static final String INDIKATOR_PREDMETOV = "Индикатор предметов";
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 28.0F;
   private static final float TEXT_9 = 4.0F;
   private static final float TEXT_10 = 8.0F;
   private static final float TEXT_11 = 7.0F;
   private static final float TEXT_12 = 16.0F;
   private static final float TEXT_13 = 0.5F;
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 0.5F;
   private static final String SHIFT = "SHIFT";
   private static final String CTRL = "CTRL";
   private static final String ALT = "ALT";
   private static final String SPACE = "SPACE";
   private static final String TAB = "TAB";
   private static final String CAPS = "CAPS";
   private static final String KEY = "KEY";
   private static final String TEXT_16 = "%.2fx";

   private void render(Render2DEvent var1) {
      if (mc.player != null && var1.getGraphics() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(INDIKATOR_PREDMETOV)) {
         List var2 = this.collectIcons();
         if (var2.isEmpty()) {
            this.setValue3(0.0F);
            this.setValue4(0.0F);
            this.itemindicator.resetToggles();
         } else {
            float var3 = Math.max(TEXT_7, this.sliderSetting.getValue());
            float var4 = TEXT_8 * var3;
            float var5 = TEXT_9 * var3;
            float var6 = TEXT_10 * var3;
            int var7 = Math.max(6, Math.round(TEXT_11 * var3));
            float var8 = TEXT_12 * var3;
            RenderContext.setMatrix(this.matrix.identity());

            while (this.batchedItemEntryList.size() < var2.size()) {
               this.batchedItemEntryList.add(new BatchedItemAtlas.BatchedItemEntry());
            }

            float var9 = var2.size() * var4 + Math.max(0, var2.size() - 1) * var5;
            float var10 = var4;
            float var11 = Math.round(this.getValue());
            float var12 = Math.round(this.getLayoutY());
            this.drawBackground();
            Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

            try {
               for (int var13 = 0; var13 < var2.size(); var13++) {
                  float var14 = var11 + var13 * (var4 + var5);
                  Render2D.drawRect(var14, var12, var4, var4, var6);
               }

               for (int var25 = 0; var25 < var2.size(); var25++) {
                  ItemIconEntry var27 = (ItemIconEntry)var2.get(var25);
                  float var15 = var11 + var25 * (var4 + var5);
                  float var16 = (var4 - var8) * TEXT_13;
                  float var17 = Math.round(var15 + var16);
                  float var18 = Math.round(var12 + var16);
                  if (var27.hasCustomIcon()) {
                     Render2D.drawTextureRect(var17, var18, var8, var8, this.color, this.vector4i, var27.icon());
                  } else {
                     Render2D.drawItem(var17, var18, var8, var8, var27.stack(), false, this.batchedItemEntryList.get(var25));
                  }
               }

               for (int var26 = 0; var26 < var2.size(); var26++) {
                  ItemIconEntry var28 = (ItemIconEntry)var2.get(var26);
                  float var29 = var11 + var26 * (var4 + var5);
                  String var30 = this.getKeyName(var28.key());
                  float var31 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var30, var7, 0.0F);
                  int var32 = GuiShapeBatcher.getMainColor(var26 * 5 + 2);
                  float var19 = var29 + (var4 - var31) * TEXT_14;
                  float var20 = var12 + var4 - var7 * TEXT_15 + 2.0F * var3;
                  float var21 = RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), var30, var20, var7);
                  Render2D.drawText(Fonts.getMediumFontPacket(), var30, var19, var21, var7, var32);
               }
            } finally {
               Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
               this.endBatch();
            }

            this.setValue3(var9);
            this.setValue4(var10);
         }
      } else {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
         this.itemindicator.resetToggles();
      }
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!(this.getScaledWidth() <= 0.0F) && !(this.getScaledValue() <= 0.0F)) {
         if (var3 == 1 && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
            this.itemindicator.updatePosition(var1, var2, this.getScaledWidth());
            return true;
         } else {
            return this.itemindicator.onMouseClicked(var1, var2, var3);
         }
      } else {
         return false;
      }
   }

   @Override
   public void render() {
      this.itemindicator.resetToggles();
   }

   @Generated
   public SettingsPopup getItemindicator() {
      return this.itemindicator;
   }

   private List<ItemIconEntry> collectIcons() {
      FuntimeHelper var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFuntimeHelper();
      HolyWorldHelper var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHolyWorldHelper();
      RwHelper var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getRwHelper();
      ArrayList var4 = new ArrayList();
      this.appendValidEntries(var4, var1 != null && var1.isEnabled() ? var1.getIconEntries() : null);
      this.appendValidEntries(var4, var2 != null && var2.isEnabled() ? var2.getIconEntries() : null);
      this.appendValidEntries(var4, var3 != null && var3.isEnabled() ? var3.getIconEntries() : null);
      return var4;
   }

   private void appendValidEntries(List<ItemIconEntry> var1, List<ItemIconEntry> var2) {
      if (var2 != null) {
         for (ItemIconEntry var4 : var2) {
            if (var4.key() >= 0) {
               var1.add(var4);
            }
         }
      }
   }

   public ItemIndicatorHud(SliderSetting var1) {
      super(ITEMINDICATOR, TEXT_5, TEXT_6, 0.0F, 0.0F);
      this.sliderSetting = var1;
      this.itemindicator = new SettingsPopup(ITEMINDICATOR2, SIZE, var1, var0 -> String.format(Locale.US, TEXT_16, var0));
   }

   private String getKeyName(int var1) {
      String var2 = KeyNameMapper.map2.get(var1);
      if (var2 != null) {
         return var2.toUpperCase(Locale.ROOT);
      }

      String var3 = KeyNames.getKeyName(var1);
      if (!var3.isBlank()) {
         return var3.toUpperCase(Locale.ROOT);
      }

      return switch (var1) {
         case 32 -> SPACE;
         case 258 -> TAB;
         case 280 -> CAPS;
         case 340, 344 -> SHIFT;
         case 341, 345 -> CTRL;
         case 342, 346 -> ALT;
         default -> KEY;
      };
   }

   @Generated
   public SliderSetting getSliderSetting() {
      return this.sliderSetting;
   }

   @Override
   public void render20() {
      this.itemindicator.reset();
   }
}
