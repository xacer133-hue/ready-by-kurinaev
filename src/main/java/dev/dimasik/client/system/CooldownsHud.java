package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class CooldownsHud extends HudElementBase {
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final Map<CooldownsHud.CooldownHudEntry, CategoryAnimation[]> map;
   private final Set<Item> itemSet;
   private final Map<Integer, String> map2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<ExplosionEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String COOLDOWNS = "Cooldowns";
   private static final float TEXT_1 = 192.0F;
   private static final float TEXT_2 = 425.0F;
   private static final float TEXT_3 = 120.0F;
   private static final float TEXT_4 = 35.0F;
   private static final float TEXT_5 = 15.0F;
   private static final float TEXT_6 = 15.0F;
   private static final float TEXT_7 = 10.0F;
   private static final String ZADERZHKI = "Задержки";
   private static final float TEXT_8 = 0.001F;
   private static final float TEXT_9 = 13.0F;
   private static final float TEXT_10 = 13.0F;
   private static final float TEXT_11 = 120.0F;
   private static final float TEXT_12 = 50.0F;
   private static final float TEXT_13 = 255.0F;
   private static final float TEXT_14 = 12.0F;
   private static final float TEXT_15 = 33.0F;
   private static final float TEXT_16 = 10.0F;
   private static final float TEXT_17 = 0.01F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = 0.5F;
   private static final double TEXT_20 = 700.0;
   private static final float TEXT_21 = 0.55F;
   private static final float TEXT_22 = 10.0F;
   private static final float TEXT_23 = 33.0F;
   private static final float TEXT_24 = 20.0F;
   private static final float TEXT_25 = 1.4F;
   private static final String O = "O";
   private static final float TEXT_26 = 10.0F;
   private static final float TEXT_27 = 8.0F;
   private static final String COOLDOWNS2 = "Cooldowns";
   private static final float TEXT_28 = 32.0F;
   private static final float TEXT_29 = 9.0F;
   private static final float TEXT_30 = 15.0F;
   private static final float TEXT_31 = -10.0F;
   private static final float TEXT_32 = 15.0F;
   private static final float TEXT_33 = 20.0F;
   private static final float TEXT_34 = 15.0F;
   private static final float TEXT_35 = 20.0F;
   private static final float TEXT_36 = -10.0F;
   private static final float TEXT_37 = 36.0F;
   private static final float TEXT_38 = 255.0F;
   private static final String ENCHANTED_GOLDEN_APPLE = "enchanted_golden_apple";
   private static final String CROSSBOW = "crossbow";
   private static final String GOLDEN_APPLE = "golden_apple";
   private static final String CROSSBOW_ARROW = "crossbow_arrow";
   private static final float TEXT_39 = 10.0F;
   private static final float TEXT_40 = 2.5F;
   private static final float TEXT_41 = 16.0F;
   private static final float TEXT_42 = 16.0F;
   private static final float TEXT_43 = 30.0F;
   private static final float TEXT_44 = 2.5F;
   private static final float TEXT_45 = 13.0F;
   private static final float TEXT_46 = 10.0F;
   private static final float TEXT_47 = 2.5F;
   private static final float TEXT_48 = 36.0F;
   private static final float TEXT_49 = 36.0F;
   private static final float TEXT_50 = 20.0F;
   private static final float TEXT_51 = 7.0F;
   private static final String D_02D = "%d:%02d";

   private List<CooldownsHud.CooldownHudEntry> collectEntries() {
      ArrayList var1 = new ArrayList();
      if (mc.player == null) {
         return var1;
      }

      TrapRegistry var2 = TrapRegistry.getInstance();
      float var3 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      this.itemSet.clear();

      for (TrapRegistry.TrapEntry var5 : var2.getActiveTraps()) {
         ItemStack var6 = var5.icon().getDefaultInstance();
         if (this.itemSet.add(var6.getItem())) {
            var1.add(new CooldownsHud.CooldownHudEntry(var5.item().name() + "", var6, this.formatTime(var5.remaining())));
         }
      }

      for (int var8 = 0; var8 < mc.player.getInventory().getContainerSize(); var8++) {
         ItemStack var9 = mc.player.getInventory().getItem(var8);
         if (!var9.isEmpty()) {
            Item var10 = var9.getItem();
            if (this.itemSet.add(var10) && !var2.isTrapActive(var10)) {
               float var7 = CooldownUtil.getCooldown(var9, var3);
               if (!(var7 <= 0.0F)) {
                  var1.add(new CooldownsHud.CooldownHudEntry(var10.getDescriptionId(), var9.copy(), this.formatTime(var7)));
               }
            }
         }
      }

      return var1;
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(ZADERZHKI)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         List var2 = this.collectEntries();
         boolean var3 = mc.gui.screen() instanceof ChatScreen || !var2.isEmpty();
         this.animation3.setTargetValue(var3 ? 1.0F : 0.0F);
         if (!var3 && this.animation3.getValue() <= TEXT_8) {
            this.map.clear();
            this.setValue3(0.0F);
            this.setValue4(0.0F);
         } else {
            float var4 = this.getValue();
            float var5 = this.getLayoutY();
            float var6 = 0.0F;
            float var7 = 0.0F;

            for (Object var9_obj : var2) {
            CooldownsHud.CooldownHudEntry var9 = (CooldownsHud.CooldownHudEntry)var9_obj;
               var6 = Math.max(var6, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var9.getItemName().getString(), TEXT_9, 0.0F));
               var7 = Math.max(var7, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var9.getText2(), TEXT_10, 0.0F));
            }

            float var29 = Math.max(TEXT_11, var6 + var7 + TEXT_12);
            this.animation.setTargetValue(var29);
            RenderContext.setValue(TEXT_13 * this.animation3.getValue());
            this.drawBackground();
            Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

            try {
               Render2D.drawRect(var4, var5, this.animation.getValue(), this.animation2.getValue(), TEXT_14);
               float var30 = Math.clamp((this.animation2.getValue() - TEXT_15) / TEXT_16, 0.0F, 1.0F);
               if (var30 > TEXT_17) {
                  int var10 = ColorHelper.withAlpha(
                     ColorHelper.mixColors(
                        ThemeManager.getThemeColor2(ThemeColor.MAIN),
                        ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO),
                        TEXT_18 + TEXT_19 * (float)Math.sin(System.currentTimeMillis() / TEXT_20)
                     ),
                     TEXT_21 * var30
                  );
                  int var11 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), 0.0F);
                  Render2D.drawRoundedRectInternal(
                     var4 + TEXT_22, var5 + TEXT_23, this.animation.getValue() - TEXT_24, TEXT_25, new Vector4f(0.0F), new Vector4i(var11, var10, var10, var11)
                  );
               }

               Render2D.drawText(
                  Fonts.getIconFontPacket(), O, var4 + TEXT_26, var5 + TEXT_27, 16, ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
               Render2D.drawText(
                  Fonts.getMediumFontPacket(),
                  COOLDOWNS2,
                  var4 + TEXT_28,
                  var5 + TEXT_29,
                  14,
                  ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
               );
               ArrayList var31 = new ArrayList();

               for (int var32 = 0; var32 < var2.size(); var32++) {
                  CooldownsHud.CooldownHudEntry var12 = (CooldownsHud.CooldownHudEntry)var2.get(var32);
                  CategoryAnimation[] var13 = this.map.remove(var12);
                  if (var13 == null) {
                     var13 = new CategoryAnimation[]{
                        new CategoryAnimation(0.0F, TEXT_30),
                        new CategoryAnimation(TEXT_31, TEXT_32),
                        new CategoryAnimation(var32 * TEXT_33, TEXT_34)
                     };
                  }

                  this.map.put(var12, var13);
                  var13[0].setTargetValue(1.0F);
                  var13[1].setTargetValue(0.0F);
                  var13[2].setTargetValue(var32 * TEXT_35);
               }

               for (Entry var35 : this.map.entrySet()) {
                  if (!var2.contains(var35.getKey())) {
                     CategoryAnimation[] var37 = (CategoryAnimation[])var35.getValue();
                     var37[0].setTargetValue(0.0F);
                     var37[1].setTargetValue(TEXT_36);
                     if (var37[0].isFinished() && var37[1].isFinished()) {
                        var31.add((CooldownsHud.CooldownHudEntry)var35.getKey());
                     }
                  }
               }

               var31.forEach(this.map::remove);

               for (Entry var36 : this.map.entrySet()) {
                  CooldownsHud.CooldownHudEntry var38 = (CooldownsHud.CooldownHudEntry)var36.getKey();
                  CategoryAnimation[] var14 = (CategoryAnimation[])var36.getValue();
                  float var15 = var14[0].getValue();
                  if (!(var15 <= 0.0F) || !var14[0].isFinished()) {
                     float var16 = var5 + TEXT_37 + var14[2].getValue();
                     float var17 = var14[1].getValue();
                     String var18 = var38.getText2();
                     RenderContext.setValue(var15 * TEXT_38);

                     ChatFormatting var19 = switch (var38.getItemStack().getRarity().ordinal()) {
                        case 1 -> ChatFormatting.YELLOW;
                        case 2 -> ChatFormatting.AQUA;
                        case 3 -> ChatFormatting.LIGHT_PURPLE;
                        default -> null;
                     };
                     Object var20 = var19 == null ? var38.getItemName() : var38.getItemName().copy().setStyle(Style.EMPTY.withColor(var19));
                     Identifier var21 = BuiltInRegistries.ITEM.getKey(var38.getItemStack().getItem());
                     String var22 = var21.getPath();

                     String var23 = switch (var22) {
                        case ENCHANTED_GOLDEN_APPLE -> GOLDEN_APPLE;
                        case CROSSBOW -> CROSSBOW_ARROW;
                        default -> var22;
                     };
                     Identifier var39 = Identifier.fromNamespaceAndPath(var21.getNamespace(), var23 + "");
                     Render2D.drawTexture(
                        var4 + TEXT_39,
                        var16 + TEXT_40 + var17,
                        TEXT_41,
                        TEXT_42,
                        new Vector4f(0.0F),
                        new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
                        new Vector4i(-1),
                        var39
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        (Component)var20,
                        var4 + TEXT_43,
                        var16 + TEXT_44 + var17,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     float var40 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var18, TEXT_45, 0.0F);
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var18,
                        var4 + this.animation.getValue() - TEXT_46 - var40,
                        var16 + TEXT_47 + var17,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
                     );
                     RenderContext.resetValue();
                  }
               }
            } finally {
               Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
               RenderContext.resetValue();
               this.endBatch();
            }

            this.animation2.setTargetValue(var2.isEmpty() ? TEXT_48 : TEXT_49 + var2.size() * TEXT_50 + TEXT_51);
            this.setValue3(this.animation.getValue());
            this.setValue4(this.animation2.getValue());
         }
      }
   }

   public CooldownsHud() {
      super(COOLDOWNS, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
      this.animation = new CategoryAnimation(0.0F, TEXT_5);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_7);
      this.map = new HashMap<>();
      this.itemSet = new HashSet<>();
      this.map2 = new HashMap<>();
      this.eventListener = var0 -> TrapRegistry.getInstance().update();
      this.eventListener2 = var0 -> TrapRegistry.getInstance().tick();
      this.eventListener3 = this::render;
   }

   private String formatTime(float var1) {
      return this.map2.computeIfAbsent((int)Math.ceil(var1), var0 -> {
         int var1x = var0 / 60;
         int var2 = var0 % 60;
         return String.format(D_02D, var1x, var2);
      });
   }

   private static class CooldownHudEntry {
      public final String text;
      public final ItemStack itemStack;
      public final String text2;

      @Override
      public int hashCode() {
         return Objects.hash(this.text);
      }

      @Generated
      public String getText() {
         return this.text;
      }

      public CooldownHudEntry(String var1, ItemStack var2, String var3) {
         this.text = var1;
         this.itemStack = var2;
         this.text2 = var3;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return var1 instanceof CooldownsHud.CooldownHudEntry var2 ? this.text.equals(var2.text) : false;
         }
      }

      public Component getItemName() {
         return this.itemStack.getHoverName();
      }

      @Generated
      public String getText2() {
         return this.text2;
      }

      @Generated
      public ItemStack getItemStack() {
         return this.itemStack;
      }
   }
}
