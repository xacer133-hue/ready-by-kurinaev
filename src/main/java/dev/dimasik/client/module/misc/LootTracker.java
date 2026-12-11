package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.LootTrackerComponent;
import dev.dimasik.client.system.GuiShapeBatcher;
import dev.dimasik.client.system.GuiScaleUtil;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.joml.Matrix4f;
import org.joml.Vector4i;

public class LootTracker extends Module {
   private static final int TEXT_310 = 5;
   private static final float TEXT_410 = 12.0F;
   private static final float TEXT_5 = 10.0F;
   private static final float TEXT_6 = 18.0F;
   private static final float TEXT_7 = 8.0F;
   private static final float TEXT_8 = 34.0F;
   private static final float TEXT_9 = 12.0F;
   private static final float TEXT_10 = 13.0F;
   private static final float TEXT_11 = 8.0F;
   private static final float TEXT_12 = 14.0F;
   private static final int count = ColorHelper.packRgb(255, 40, 200);
   private static final int count2 = ColorHelper.packRgb(40, 230, 255);
   private final SliderSetting dlitelnost;
   private final SliderSetting size;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private final Map<String, Integer> map;
   private final List<LootTracker.LootTrackerItem> lootTrackerItemList;
   private final Map<String, ItemStack> map2;
   private boolean enabled3;
   private static final String LOOTTRACKER = "LootTracker";
   private static final String PLASHKA_PRI_PODBORE = "Плашка при подборе донатных предметов на ReallyWorld";
   private static final String DLITELNOST = "Длительность";
   private static final float TEXT_13 = 3.5F;
   private static final float TEXT_14 = 1.5F;
   private static final float TEXT_15 = 8.0F;
   private static final float TEXT_16 = 0.5F;
   private static final String SIZE = "Размер";
   private static final float TEXT_17 = 0.6F;
   private static final float TEXT_18 = 0.05F;
   private static final float TEXT_19 = 1000.0F;
   private static final float TEXT_20 = -1.0F;
   private static final float TEXT_21 = 14.0F;
   private static final float TEXT_22 = 0.01F;
   private static final float TEXT_23 = 0.01F;
   private static final float TEXT_24 = 34.0F;
   private static final float TEXT_25 = 14.0F;
   private static final float TEXT_26 = 24.0F;
   private static final float TEXT_27 = 8.0F;
   private static final String DONAT = "Донат";
   private static final float TEXT_28 = 34.0F;
   private static final float TEXT_29 = 14.0F;
   private static final float TEXT_30 = 34.0F;
   private static final float TEXT_31 = 220.0F;
   private static final float TEXT_32 = 14.0F;
   private static final float TEXT_33 = 255.0F;
   private static final float TEXT_34 = 18.0F;
   private static final float TEXT_35 = 12.0F;
   private static final float TEXT_36 = 8.0F;
   private static final float TEXT_37 = 13.0F;
   private static final float TEXT_38 = 0.5F;
   private static final float TEXT_39 = 16.0F;
   private static final float TEXT_40 = 0.5F;
   private static final String VY_PODOBRALI = "Вы подобрали ";
   private static final float TEXT_41 = 12.0F;
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_43 = 14.0F;
   private static final float TEXT_44 = 1.6F;
   private static final float TEXT_45 = 22.0F;
   private static final double TEXT_46 = 255.0;
   private static final double TEXT_47 = 145.0;
   private static final double TEXT_48 = 125.0;
   private static final float TEXT_49 = 13.0F;
   private static final String VY_PODOBRALI2 = "Вы подобрали ";
   private static final float TEXT_50 = 50.0F;
   private static final float TEXT_51 = 10.0F;

   private static String getItemKey(ItemStack var0) {
      return var0.getItem().toString() + StringUtil.stripColor(var0.getHoverName().getString());
   }

   public static boolean isLootItem(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Component var1 = (Component)var0.get(DataComponents.CUSTOM_NAME);
         String var2 = StringUtil.stripColor(var0.getHoverName().getString()).trim();
         String var3 = StringUtil.stripColor(Component.translatable(var0.getItem().getDescriptionId()).getString()).trim();
         boolean var4 = var1 != null || !var2.isEmpty() && !var2.equalsIgnoreCase(var3);
         if (!var4) {
            return false;
         } else if (var1 != null && hasColoredText(var1)) {
            return true;
         } else if (hasColoredText(var0.getHoverName())) {
            return true;
         } else if (var0.has(DataComponents.CUSTOM_DATA)) {
            return true;
         } else if (var0.has(DataComponents.ATTRIBUTE_MODIFIERS)) {
            return true;
         } else {
            ItemLore var5 = (ItemLore)var0.get(DataComponents.LORE);
            if (var5 != null && !var5.lines().isEmpty()) {
               return true;
            } else {
               return hasValuableEnchant(var0) ? true : var1 != null;
            }
         }
      } else {
         return false;
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         HashMap var2 = new HashMap();
         this.map2.clear();
         this.collectInventory(var2);
         if (this.enabled3) {
            for (Object var4_o : var2.entrySet()) {
            Entry var4 = (Entry) var4_o;
               int var5 = (Integer)var4.getValue() - this.map.getOrDefault(var4.getKey(), 0);
               if (var5 > 0) {
                  ItemStack var6 = this.map2.get(var4.getKey());
                  if (var6 != null) {
                     this.addItem(var6.copyWithCount(Math.min(var5, var6.getMaxStackSize())));
                  }
               }
            }
         }

         this.map.clear();
         this.map.putAll(var2);
         this.enabled3 = true;
      } else {
         this.clear();
      }
   }

   @Generated
   public SliderSetting getSize() {
      return this.size;
   }

   @Override
   public void onDisable() {
      this.map.clear();
      this.map2.clear();
      this.lootTrackerItemList.clear();
      this.enabled3 = false;
   }

   private void renderEntry(ItemStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      RenderContext.setValue(TEXT_33 * var8);
      this.drawBackground(var3, var4, var5, var6, var7);
      float var9 = TEXT_34 * var7;
      float var10 = TEXT_35 * var7;
      float var11 = TEXT_36 * var7;
      int var12 = Math.max(1, Math.round(TEXT_37 * var7));
      float var13 = var3 + var10;
      float var14 = var4 + (var6 - var9) * TEXT_38;
      RenderContext.drawItem(var1, var13, var14, var9 / TEXT_39, false);
      float var15 = var13 + var9 + var11;
      float var16 = var4 + (var6 - var12) * TEXT_40 - 1.0F;
      String var17 = VY_PODOBRALI;
      int var18 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), var8);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var17, var15, var16, var12, var18);
      float var19 = var15 + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var17, var12);
      RenderContext.drawTooltip(Fonts.getMediumFontPacket(), createGradientText(var2), var19, var16, var12, -1);
      RenderContext.resetValue();
   }

   @Generated
   public List<LootTracker.LootTrackerItem> getLootTrackerItemList() {
      return this.lootTrackerItemList;
   }

   private void trackItem(Map<String, Integer> var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty() && isLootItem(var2)) {
         String var3 = getItemKey(var2);
         var1.merge(var3, var2.getCount(), Integer::sum);
         if (!this.map2.containsKey(var3)) {
            this.map2.put(var3, var2.copy());
         }
      }
   }

   @Generated
   public SliderSetting getDlitelnost() {
      return this.dlitelnost;
   }

   private LootTrackerComponent getComponent() {
      try {
         if (DimasikClient.getDimasikClient() == null || DimasikClient.getDimasikClient().getClientManagerRegistry() == null) {
            return null;
         } else {
            return !DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor().getEnabled() ? null : DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor().getLootTrackerComponent();
         }
      } catch (Throwable var2) {
         return null;
      }
   }

   private float getTextWidth(String var1, float var2) {
      int var3 = Math.max(1, Math.round(TEXT_49 * var2));
      String var4 = VY_PODOBRALI2;
      return TEXT_50 * var2
         + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, var3)
         + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var3)
         + TEXT_51 * var2;
   }

   private Vector4i getBackgroundColor() {
      int var1 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND);
      int var2 = ColorHelper.getRed(var1);
      int var3 = ColorHelper.getGreen(var1);
      int var4 = ColorHelper.getBlue(var1);
      int var5 = ColorHelper.packArgb(Math.min(255, var2 + 12), Math.min(255, var3 + 12), Math.min(255, var4 + 12), TEXT_47);
      int var6 = ColorHelper.packArgb(var2, var3, var4, TEXT_48);
      return new Vector4i(var5, var5, var6, var6);
   }

   private static boolean hasColoredText(Component var0) {
      AtomicBoolean var1 = new AtomicBoolean(false);
      var0.visit((var1x, var2) -> {
         TextColor var3 = var1x.getColor();
         if (var3 != null) {
            var1.set(true);
         }

         return Optional.empty();
      }, Style.EMPTY);
      return var1.get();
   }

   private float getSize2() {
      LootTrackerComponent var1 = this.getComponent();
      return var1 != null && var1.getSliderSetting() != null
         ? var1.getSliderSetting().getValue() * GuiScaleUtil.getGuiScale()
         : this.size.getValue() * GuiScaleUtil.getGuiScale();
   }

   @Generated
   public Map<String, ItemStack> getMap2() {
      return this.map2;
   }

   public void addItem(ItemStack var1) {
      String var2 = StringUtil.stripColor(var1.getHoverName().getString()).trim();
      if (!var2.isEmpty()) {
         LootTracker.LootTrackerItem var3 = new LootTracker.LootTrackerItem(var1, var2);
         var3.animation.snapTo(0.0F);
         var3.animation2.snapTo(1.0F);
         this.lootTrackerItemList.add(0, var3);

         while (this.lootTrackerItemList.size() > 5) {
            this.lootTrackerItemList.remove(this.lootTrackerItemList.size() - 1);
         }
      }
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener() {
      return this.eventListener;
   }

   @Override
   public void onEnable() {
      this.clear();
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   public LootTracker() {
      super(LOOTTRACKER, PLASHKA_PRI_PODBORE, Category.MISC);
      this.dlitelnost = new SliderSetting(DLITELNOST, TEXT_13, TEXT_14, TEXT_15).setValue4(TEXT_16);
      this.size = new SliderSetting(SIZE, 1.0F, TEXT_17, 2.0F).setValue4(TEXT_18);
      this.eventListener = this::onTick;
      this.eventListener2 = this::render;
      this.map = new HashMap<>();
      this.lootTrackerItemList = new ArrayList<>();
      this.map2 = new HashMap<>();
      this.addSettings(this.dlitelnost, this.size);
   }

   private void collectInventory(Map<String, Integer> var1) {
      int var2 = mc.player.getInventory().getContainerSize();

      for (int var3 = 0; var3 < var2; var3++) {
         this.trackItem(var1, mc.player.getInventory().getItem(var3));
      }

      this.trackItem(var1, mc.player.getOffhandItem());
   }

   @Generated
   public EventListener<Render2DEvent> getEventListener2() {
      return this.eventListener2;
   }

   private static boolean hasValuableEnchant(ItemStack var0) {
      ItemEnchantments var1 = (ItemEnchantments)var0.get(DataComponents.ENCHANTMENTS);
      if (var1 == null || var1.isEmpty()) {
         var1 = (ItemEnchantments)var0.get(DataComponents.STORED_ENCHANTMENTS);
      }

      if (var1 != null && !var1.isEmpty()) {
         for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry var3 : var1.entrySet()) {
            if (var3.getIntValue() > ((Enchantment)((Holder)var3.getKey()).value()).getMaxLevel()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static Component createGradientText(String var0) {
      MutableComponent var1 = Component.empty();
      int var2 = var0.length();

      for (int var3 = 0; var3 < var2; var3++) {
         float var4 = var2 == 1 ? 0.0F : (float)var3 / (var2 - 1);
         int var5 = ColorHelper.lerpColor(count, count2, var4);
         var1.append(Component.literal(String.valueOf(var0.charAt(var3))).setStyle(Style.EMPTY.withColor(var5)));
      }

      return var1;
   }

   private void render(Render2DEvent var1) {
      if (mc.player != null && mc.getWindow() != null) {
         float var2 = this.getSize2();
         long var3 = (long)(this.dlitelnost.getValue() * TEXT_19);
         boolean var5 = mc.gui.screen() instanceof ChatScreen;
         RenderContext.setMatrix(new Matrix4f());
         float var6 = mc.getWindow().getScreenWidth();
         LootTrackerComponent var7 = this.getComponent();
         boolean var8 = var7 != null && var7.isVisible3();
         float var9 = var8 ? var7.getValue() : TEXT_20;
         float var10 = var8 ? var7.getLayoutY() : TEXT_21;
         float var11 = var10;
         float var12 = var11;
         float var13 = 0.0F;
         float var14 = var9;
         int var15 = 0;
         Iterator var16 = this.lootTrackerItemList.iterator();

         while (var16.hasNext()) {
            LootTracker.LootTrackerItem var17 = (LootTracker.LootTrackerItem)var16.next();
            boolean var18 = var17.stopwatch.hasElapsed(var3);
            var17.animation.setTargetValue(var18 ? 0.0F : 1.0F);
            var17.animation2.setTargetValue(var18 ? 1.0F : 0.0F);
            if (var18 && var17.animation.isFinished() && var17.animation.getValue() < TEXT_22) {
               var16.remove();
            } else {
               float var19 = var17.animation.getValue();
               if (!(var19 < TEXT_23)) {
                  float var20 = this.getTextWidth(var17.text, var2);
                  float var21 = TEXT_24 * var2;
                  float var22 = var8 ? var9 : Math.max(0.0F, var6 - var20 - TEXT_25);
                  float var23 = var22 + var17.animation2.getValue() * (var20 + TEXT_26);
                  if (var15 == 0) {
                     var14 = var22;
                  }

                  this.renderEntry(var17.itemStack, var17.text, var23, var12, var20, var21, var2, var19);
                  var13 = Math.max(var13, var20);
                  var12 += var21 + TEXT_27 * var2;
                  var15++;
               }
            }
         }

         if (var15 == 0 && var5) {
            ItemStack var24 = mc.player.getMainHandItem();
            if (var24.isEmpty()) {
               var24 = Items.NETHERITE_SWORD.getDefaultInstance();
            }

            String var25 = StringUtil.stripColor(var24.getHoverName().getString()).trim();
            if (var25.isEmpty()) {
               var25 = DONAT;
            }

            float var26 = this.getTextWidth(var25, var2);
            float var27 = TEXT_28 * var2;
            float var28 = var8 ? var9 : Math.max(0.0F, var6 - var26 - TEXT_29);
            var14 = var28;
            this.renderEntry(var24, var25, var28, var11, var26, var27, var2, 1.0F);
            var13 = var26;
            var12 = var11 + var27;
            var15 = 1;
         }

         if (var7 != null) {
            if (var15 > 0) {
               var7.updateBounds(var14, var10, var13, Math.max(TEXT_30 * var2, var12 - var11));
            } else {
               var7.updateBounds(var8 ? var9 : Math.max(0.0F, var6 - TEXT_31 * var2 - TEXT_32), var10, 0.0F, 0.0F);
            }
         }
      }
   }

   @Generated
   public Map<String, Integer> getMap() {
      return this.map;
   }

   private void drawBackground(float var1, float var2, float var3, float var4, float var5) {
      float var6 = TEXT_41 * var5;
      if (GuiShapeBatcher.isGlassEnabled()) {
         int var7 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW), TEXT_42);
         RenderContext.drawRoundedRect5(var1, var2, var3, var4, Math.max(TEXT_43, var6 * TEXT_44), var7);
         RenderContext.drawRoundedRectColored(var1, var2, var3, var4, TEXT_45, var6, ColorHelper.packArgb(255, 255, 255, TEXT_46));
         RenderContext.drawRect(var1, var2, var3, var4, var6, this.getBackgroundColor());
         RenderContext.drawRoundedRect(var1, var2, var3, var4, 1.0F, var6, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      } else {
         RenderContext.drawRoundedRect(var1, var2, var3, var4, var6, ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND));
      }
   }

   private void clear() {
      this.map.clear();
      this.map2.clear();
      this.enabled3 = false;
   }

   public static final class LootTrackerItem {
      public final ItemStack itemStack;
      public final String text;
      public final Stopwatch stopwatch = new Stopwatch();
      public final CategoryAnimation animation;
      public final CategoryAnimation animation2;
      public static final float TEXT_1 = 10.0F;
      public static final float TEXT_2 = 10.0F;

      public LootTrackerItem(ItemStack var1, String var2) {
         this.animation = new CategoryAnimation(0.0F, TEXT_1, EasingCurves.doubleTransform6);
         this.animation2 = new CategoryAnimation(1.0F, TEXT_2, EasingCurves.doubleTransform6);
         this.itemStack = var1;
         this.text = var2;
      }
   }
}
