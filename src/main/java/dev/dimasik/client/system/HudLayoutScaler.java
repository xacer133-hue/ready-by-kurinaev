package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.mixin.BossHealthOverlayMixin_2;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;

public final class HudLayoutScaler {
   private static final float TEXT_1 = 8.0F;
   private static final float TEXT_2 = 0.58F;
   private static final int TEXT_3 = 12;
   private static final int TEXT_4 = 5;
   private static final CategoryAnimation animation = new CategoryAnimation(0.0F, HudLayoutScaler.TEXT_28, EasingCurves.doubleTransform6);
   private static final CategoryAnimation animation2 = new CategoryAnimation(0.0F, HudLayoutScaler.TEXT_29, EasingCurves.doubleTransform6);
   private static final Map<HudElementBase, Float> map = new IdentityHashMap<>();
   private static float value;
   private static float value2;
   private static float value3;
   private static float value4;
   private static boolean enabled;
   private static float value5;
   private static float value6;
   private static float value7;
   private static float value8;
   private static float value9;
   private static boolean enabled2;
   private static boolean enabled3;
   private static boolean enabled4;
   private static float value10 = Float.POSITIVE_INFINITY;
   private static float value11 = Float.POSITIVE_INFINITY;
   private static float value12 = Float.NEGATIVE_INFINITY;
   private static float value13 = Float.NEGATIVE_INFINITY;
   private static final float TEXT_5 = 0.001F;
   private static final float TEXT_6 = 0.001F;
   private static final float TEXT_7 = 0.001F;
   private static final float TEXT_8 = 0.001F;
   private static final float TEXT_9 = 0.001F;
   private static final float TEXT_10 = 8.0F;
   private static final float TEXT_11 = 8.0F;
   private static final float TEXT_12 = 8.0F;
   private static final float TEXT_13 = 4.0F;
   private static final float TEXT_14 = 3.0F;
   private static final float TEXT_15 = 19.0F;
   private static final float TEXT_16 = 91.0F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 12.0F;
   private static final String HUD_WITHOUT_CONFIG = "hud_without_config";
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.58F;
   private static final float TEXT_21 = 8.0F;
   private static final float TEXT_22 = 8.0F;
   private static final float TEXT_23 = 0.01F;
   private static final float TEXT_24 = 8.0F;
   private static final float TEXT_25 = 8.0F;
   private static final float TEXT_26 = 0.001F;
   private static final float TEXT_27 = 8.0F;
   private static final float TEXT_28 = 14.0F;
   private static final float TEXT_29 = 14.0F;

   private static boolean isInsideScaled(float var0, float var1, float var2, float var3) {
      return enabled2 && !(value9 <= 1.0F) ? isInside(var0, var1, var2, var3, value6, value7, value8, value9) : false;
   }

   private static float computeOffset(float var0, float var1, float var2, float var3, float var4) {
      if (!isHovered2(var0, var1, var2, var3)) {
         return 0.0F;
      }

      float var5 = 0.0F;
      if (isHovered(var0, var1, var2, var3)) {
         var5 = Math.max(var5, value4);
      }

      if (isInsideScaled(var0, var1, var2, var3)) {
         var5 = Math.max(var5, value9);
      }

      float var6 = Math.max(0.0F, Math.min(value5, var5) + TEXT_24 - var1);
      float var7 = Math.max(0.0F, var4 - TEXT_25 - (var1 + var3));
      return Math.min(var6, var7);
   }

   public static float scaleRect(float var0, float var1, float var2, float var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var4.getWindow() == null) {
         return 0.0F;
      }

      float var5 = Math.max(1.0F, var4.getWindow().getGuiScale());
      return scaleHeight(var0 * var5, var1 * var5, var2 * var5, var3 * var5) / var5;
   }

   private static boolean isHovered2(float var0, float var1, float var2, float var3) {
      return isHovered(var0, var1, var2, var3) || isInsideScaled(var0, var1, var2, var3);
   }

   public static void update() {
      enabled4 = false;
      if (value12 > value10 && value13 > value11) {
         Minecraft var0 = Minecraft.getInstance();
         if (var0.getWindow() != null) {
            float var1 = var0.getWindow().getGuiScale();
            value = value10 * var1;
            value2 = value11 * var1;
            value3 = value12 * var1;
            value4 = value13 * var1;
            enabled = true;
         }
      }
   }

   public static void updateBounds() {
      if (!enabled3) {
         enabled4 = false;
      } else {
         enabled4 = true;
         value10 = Float.POSITIVE_INFINITY;
         value11 = Float.POSITIVE_INFINITY;
         value12 = Float.NEGATIVE_INFINITY;
         value13 = Float.NEGATIVE_INFINITY;
      }
   }

   public static float scaleHeight(float var0, float var1, float var2, float var3) {
      if (getEnabled3() && !(value5 <= 1.0F) && !(var2 <= 1.0F) && !(var3 <= 1.0F)) {
         Minecraft var4 = Minecraft.getInstance();
         return var4.getWindow() == null ? 0.0F : computeOffset(var0, var1, var2, var3, var4.getWindow().getScreenHeight());
      } else {
         return 0.0F;
      }
   }

   public static float getOffset(HudElementBase var0) {
      if (getEnabled3() && var0 != null) {
         Float var1 = map.get(var0);
         return var1 == null ? 0.0F : var1;
      } else {
         return 0.0F;
      }
   }

   private static void apply(Minecraft var0) {
      HudEditor var1;
      try {
         var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor();
      } catch (Throwable var14) {
         return;
      }

      if (var1 != null) {
         float var2 = var0.getWindow().getScreenHeight();
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();

         for (HudElementBase var7 : var1) {
            if (!HUD_WITHOUT_CONFIG.equals(var7.getText()) && !(var7 instanceof ScoreboardHud)) {
               float var8 = var7.getScaledWidth();
               float var9 = var7.getScaledValue();
               if (!(var8 <= 1.0F) && !(var9 <= 1.0F)) {
                  float var10 = var7.getValue2();
                  float var11 = var7.getValue();
                  boolean var12 = isHovered(var11, var10, var8, var9);
                  boolean var13 = isInsideScaled(var11, var10, var8, var9);
                  if (var12 || var13) {
                     if (var12) {
                        if (var10 + var9 * TEXT_19 > var2 * TEXT_20) {
                           var4.add(var7);
                        } else {
                           var3.add(var7);
                        }
                     } else {
                        var5.add(var7);
                     }
                  }
               }
            }
         }

         clampElements(var3, var2);
         clampElements(var4, var2);
         clampElements(var5, var2);
      }
   }

   public static boolean getEnabled3() {
      return enabled3;
   }

   private static float getBossBarOffset(Minecraft var0) {
      if (var0.gui.hud != null && var0.getWindow() != null) {
         int var1;
         try {
            var1 = ((BossHealthOverlayMixin_2)var0.gui.hud.getBossOverlay()).getBossBars().size();
         } catch (Throwable var8) {
            return 0.0F;
         }

         if (var1 <= 0) {
            return 0.0F;
         }

         float var2 = var0.getWindow().getGuiScale();
         int var3 = 10 + Math.max(1, 9);
         int var4 = Math.max(var3, var0.getWindow().getGuiScaledHeight() / 3);
         int var5 = 0;
         int var6 = 12;

         for (int var7 = 0; var7 < var1; var7++) {
            var5++;
            var6 += var3;
            if (var6 >= var4) {
               break;
            }
         }

         return (12 + (var5 - 1) * var3 + 5) * var2;
      } else {
         return 0.0F;
      }
   }

   public static boolean isActive() {
      return enabled3 && animation.getValue() > TEXT_8 && enabled;
   }

   public static void update18() {
      Minecraft var0 = Minecraft.getInstance();
      enabled3 = isBetterMinecraftEnabled();
      if (!enabled3) {
         animation.snapTo(0.0F);
         animation2.snapTo(0.0F);
         map.clear();
         enabled = false;
         enabled2 = false;
         value5 = 0.0F;
         enabled4 = false;
      } else {
         boolean var1 = shouldShowPlayerList(var0);
         animation.setTargetValue(var1 && enabled ? 1.0F : 0.0F);
         if (!var1 && animation.getValue() <= TEXT_5) {
            enabled = false;
         }

         boolean var2 = var1 || animation.getValue() > TEXT_6;
         updateLayout(var0, var2);
         float var3 = 0.0F;
         if (enabled && animation.getValue() > TEXT_7) {
            var3 = Math.max(var3, value4);
         }

         if (enabled2) {
            var3 = Math.max(var3, value9);
         }

         animation2.setTargetValue(var3);
         value5 = animation2.getValue();
         map.clear();
         if (enabled3 && !(value5 <= 1.0F) && var0.getWindow() != null) {
            apply(var0);
         }
      }
   }

   private HudLayoutScaler() {
   }

   private static boolean isHovered(float var0, float var1, float var2, float var3) {
      return enabled && !(animation.getValue() <= TEXT_26) ? isInside(var0, var1, var2, var3, value, value2, value3, value4) : false;
   }

   private static boolean isInside(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      return var0 < var6 && var0 + var2 > var4 && var1 < var7 + TEXT_27 && var1 + var3 > var5;
   }

   public static float getOffset(float var0, float var1) {
      if (!enabled3) {
         return 0.0F;
      }

      float var2 = animation.getValue();
      if (!(var2 <= TEXT_9) && enabled) {
         Minecraft var3 = Minecraft.getInstance();
         if (var3.getWindow() == null) {
            return 0.0F;
         }

         float var4 = Math.max(1.0F, var3.getWindow().getGuiScale());
         float var5 = value4 / var4 + TEXT_10 / var4;
         float var6 = var5 - var0;
         if (var6 <= 0.0F) {
            return 0.0F;
         }

         float var7 = var3.getWindow().getGuiScaledHeight() - TEXT_11 / var4 - (var0 + var1);
         return Math.min(var6, Math.max(0.0F, var7)) * var2;
      } else {
         return 0.0F;
      }
   }

   private static void clampElements(List<HudElementBase> var0, float var1) {
      if (!var0.isEmpty()) {
         float var2 = Float.POSITIVE_INFINITY;
         float var3 = Float.NEGATIVE_INFINITY;
         float var4 = 0.0F;

         for (HudElementBase var6 : var0) {
            float var7 = var6.getValue();
            float var8 = var6.getValue2();
            float var9 = var6.getScaledWidth();
            float var10 = var6.getScaledValue();
            var2 = Math.min(var2, var8);
            var3 = Math.max(var3, var8 + var10);
            if (isHovered(var7, var8, var9, var10)) {
               var4 = Math.max(var4, value4);
            }

            if (isInsideScaled(var7, var8, var9, var10)) {
               var4 = Math.max(var4, value9);
            }
         }

         float var11 = Math.max(0.0F, Math.min(value5, var4) + TEXT_21 - var2);
         float var13 = Math.max(0.0F, var1 - TEXT_22 - var3);
         var11 = Math.min(var11, var13);
         if (!(var11 <= TEXT_23)) {
            for (HudElementBase var15 : var0) {
               map.put(var15, var11);
            }
         }
      }
   }

   public static void updateScale(int var0, int var1, int var2, int var3) {
      if (enabled4) {
         float var4 = Math.min(var0, var2);
         float var5 = Math.max(var0, var2);
         float var6 = Math.min(var1, var3);
         float var7 = Math.max(var1, var3);
         if (!(var5 - var4 < TEXT_12) && !(var7 - var6 < TEXT_13)) {
            value10 = Math.min(value10, var4);
            value11 = Math.min(value11, var6);
            value12 = Math.max(value12, var5);
            value13 = Math.max(value13, var7);
         }
      }
   }

   private static boolean isBetterMinecraftEnabled() {
      try {
         GameEvents.BetterMinecraftToggleEvent var0 = new GameEvents.BetterMinecraftToggleEvent();
         DimasikClient.getDimasikClient().getEventBus().post(var0);
         return var0.getEnabled();
      } catch (Throwable var1) {
         return false;
      }
   }

   private static void updateLayout(Minecraft var0, boolean var1) {
      enabled2 = false;
      value6 = 0.0F;
      value7 = 0.0F;
      value8 = 0.0F;
      value9 = 0.0F;
      if (var0.getWindow() != null) {
         int var2;
         try {
            if (var0.gui.hud == null) {
               return;
            }

            var2 = ((BossHealthOverlayMixin_2)var0.gui.hud.getBossOverlay()).getBossBars().size();
         } catch (Throwable var8) {
            return;
         }

         if (var2 > 0) {
            float var3 = getBossBarOffset(var0);
            if (!(var3 <= 0.0F)) {
               float var4 = var0.getWindow().getGuiScale();
               float var5 = 0.0F;
               if (var1 && enabled) {
                  var5 = getOffset(TEXT_14, var2 * TEXT_15) * var4;
               }

               float var6 = TEXT_16 * var4;
               float var7 = var0.getWindow().getScreenWidth() * TEXT_17;
               value6 = var7 - var6;
               value8 = var7 + var6;
               value7 = TEXT_18 * var4 + var5;
               value9 = var3 + var5;
               enabled2 = value8 > value6 && value9 > value7;
            }
         }
      }
   }

   private static boolean shouldShowPlayerList(Minecraft var0) {
      if (var0.player == null || var0.options == null || var0.getConnection() == null || var0.level == null) {
         return false;
      }

      if (!var0.options.keyPlayerList.isDown()) {
         return false;
      }

      if (!var0.isLocalServer()) {
         return true;
      }

      int var1 = var0.getConnection().getListedOnlinePlayers().size();
      Objective var2 = var0.level.getScoreboard().getDisplayObjective(DisplaySlot.LIST);
      return var1 > 1 || var2 != null;
   }
}
