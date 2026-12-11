package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.NameProtect;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public final class NameObfuscator {
   private static final Pattern pattern = Pattern.compile(NameObfuscator.D_D);
   private static final int TEXT_1 = 32;
   private static final int TEXT_2 = 9;
   private static final Map<String, String> map = new ConcurrentHashMap<>();
   private static final ThreadLocal<Boolean> threadLocal = ThreadLocal.withInitial(() -> false);
   private static final Map<String, Optional<NameObfuscator.ObfuscationResult>> map2 = new LinkedHashMap<>(
      64, NameObfuscator.TEXT_9, true
   );
   private static final TextWidthCache<NameObfuscator.ObfuscatedText> textWidthCache = new TextWidthCache<>(128);
   private static boolean enabled;
   private static final List<NameObfuscator.ObfuscatedNameRegion> obfuscatedNameRegionList = new ArrayList<>();
   private static volatile List<NameObfuscator.ObfuscatedNameRegion> obfuscatedNameRegionList2 = List.of();
   private static String text2;
   private static String text3 = "";
   private static String text4 = "";
   private static boolean enabled2;
   private static final long TEXT_3 = 400L;
   private static final String TEXT_4 = "0";
   private static final double TEXT_5 = 11.0;
   private static final int TEXT_6 = -670398;
   private static final int TEXT_7 = 1728053247;
   private static final long TEXT_8 = 2L;
   private static final String D_D = "\\d+(?:[.,]\\d+)*";
   private static final float TEXT_9 = 0.75F;

   private static void clearCache() {
      map2.clear();
      textWidthCache.clear();
   }

   private static void reset() {
      text2 = null;
      text4 = "";
      enabled2 = false;
      clearCache();
   }

   private static NameObfuscator.ObfuscationResult obfuscate(String var0, NameObfuscator.NameObfuscationMode var1) {
      Matcher var2 = pattern.matcher(var0);
      if (!var2.find()) {
         return null;
      }

      String var3 = var2.group();
      String var4 = obfuscateName(var1.name(), var3);
      String var5 = var0.substring(0, var2.start()) + var4 + var0.substring(var2.end());
      return new NameObfuscator.ObfuscationResult(
         var5, List.of(new NameObfuscator.NameObfuscationSpan(var1.name(), var3, var2.start(), var2.end(), var2.start(), var2.start() + var4.length()))
      );
   }

   public static boolean processName(String var0) {
      if (!isNameProtectActive() || text2 == null || var0 == null || var0.isEmpty()) {
         return false;
      }

      if (Character.isISOControl(var0.charAt(0))) {
         return false;
      }

      if (enabled2) {
         text4 = "";
         enabled2 = false;
      }

      if (text4.codePointCount(0, text4.length()) >= 32) {
         return true;
      }

      text4 = text4 + var0;
      clearCache();
      return true;
   }

   public static boolean handleClick(float var0, float var1, int var2) {
      if (isNameProtectActive() && var2 == 0) {
         for (int var3 = obfuscatedNameRegionList2.size() - 1; var3 >= 0; var3--) {
            NameObfuscator.ObfuscatedNameRegion var4 = obfuscatedNameRegionList2.get(var3);
            if (!(var0 < var4.x) && !(var1 < var4.y) && !(var0 > var4.x + var4.width) && !(var1 > var4.y + var4.height)) {
               commitRename();
               setName(var4.key(), obfuscateName(var4.key(), var4.original()));
               return true;
            }
         }

         if (text2 != null) {
            commitRename();
         }

         return false;
      } else {
         return false;
      }
   }

   private static void commitRename() {
      if (text2 != null) {
         String var0 = text4 == null ? "" : text4;
         if (!var0.isEmpty() && !var0.equals(text3)) {
            map.put(text2, var0);
         } else {
            map.remove(text2);
         }

         text2 = null;
         text4 = "";
         enabled2 = false;
         clearCache();
      }
   }

   public static void drawObfuscatedText(GuiGraphicsExtractor var0, Font var1, Component var2, int var3, int var4) {
      if (isActive() && var2 != null && var1 != null) {
         Minecraft var5 = Minecraft.getInstance();
         if (var5.gui.screen() instanceof ChatScreen) {
            NameObfuscator.ObfuscationResult var6 = obfuscate(var2.getString());
            if (var6 != null) {
               double var7 = var5.getWindow().getGuiScale();
               long var9 = System.currentTimeMillis() / TEXT_3;

               for (NameObfuscator.NameObfuscationSpan var12 : var6.spans) {
                  String var13 = var6.output.substring(0, var12.start);
                  String var14 = var6.output.substring(var12.start, var12.end);
                  int var15 = var1.width(var13);
                  int var16 = Math.max(4, var1.width(var14.isEmpty() ? TEXT_4 : var14));
                  int var17 = var3 + var15;
                  float var18 = ScoreboardHud.getHudHeight();
                  float var19 = ScoreboardHud.getHeight();
                  obfuscatedNameRegionList.add(
                     new NameObfuscator.ObfuscatedNameRegion(
                        var12.key, var12.original, (var17 - 1 + var18) * var7, (var4 - 1 + var19) * var7, (var16 + 2) * var7, TEXT_5 * var7
                     )
                  );
                  boolean var20 = var12.key.equals(text2);
                  int var21 = var20 ? TEXT_6 : TEXT_7;
                  var0.fill(var17, var4 + 9 - 1, var17 + var16, var4 + 9, var21);
                  if (var20 && var9 % TEXT_8 == 0L) {
                     int var22 = var17 + var1.width(text4);
                     var0.fill(var22, var4, var22 + 1, var4 + 9 - 1, -1);
                  }
               }
            }
         }
      }
   }

   public static boolean handleKey(int var0) {
      if (isNameProtectActive() && text2 != null) {
         switch (var0) {
            case 256:
               reset();
               return true;
            case 257:
            case 335:
               commitRename();
               return true;
            case 259:
            case 261:
               if (enabled2) {
                  text4 = "";
                  enabled2 = false;
               } else if (!text4.isEmpty()) {
                  text4 = text4.substring(0, text4.offsetByCodePoints(text4.length(), -1));
               }

               clearCache();
               return true;
            default:
               return false;
         }
      } else {
         return false;
      }
   }

   private static Component applyObfuscation(Component var0, NameObfuscator.ObfuscationResult var1) {
      String var2 = var0.getString();
      ArrayList var3 = new ArrayList(var2.length());
      var0.visit((var1x, var2x) -> {
         for (int var3x = 0; var3x < var2x.length(); var3x++) {
            var3.add(var1x);
         }

         return Optional.empty();
      }, Style.EMPTY);
      if (var3.size() != var2.length()) {
         return Component.literal(var1.output).setStyle(var0.getStyle());
      }

      MutableComponent var4 = Component.empty();
      int var5 = 0;
      int var6 = 0;

      while (var5 < var2.length()) {
         if (var6 < var1.spans.size() && var5 == var1.spans.get(var6).origStart) {
            NameObfuscator.NameObfuscationSpan var10 = var1.spans.get(var6++);
            Style var11 = (Style)var3.get(Math.min(var10.origStart, var3.size() - 1));
            var4.append(Component.literal(var1.output.substring(var10.start, var10.end)).setStyle(var11));
            var5 = var10.origEnd;
         } else {
            int var7 = var6 < var1.spans.size() ? var1.spans.get(var6).origStart : var2.length();
            int var8 = var5;
            Style var9 = (Style)var3.get(var8);
            var5++;

            while (var5 < var7 && Objects.equals(var3.get(var5), var9)) {
               var5++;
            }

            var4.append(Component.literal(var2.substring(var8, var5)).setStyle(var9));
         }
      }

      return var4;
   }

   public static void refresh() {
      obfuscatedNameRegionList.clear();
      boolean var0 = isNameProtectActive();
      threadLocal.set(var0);
      if (enabled != var0) {
         clearCache();
         enabled = var0;
      }

      if (!var0) {
         text2 = null;
         enabled2 = false;
      }
   }

   public static Component obfuscate(Component var0) {
      if (isActive() && var0 != null) {
         NameObfuscator.ObfuscatedText var1 = textWidthCache.getCached(var0, var0x -> {
            String var1x = var0x.getString();
            NameObfuscator.ObfuscationResult var2 = obfuscate(var1x);
            return new NameObfuscator.ObfuscatedText(var2 != null && !var2.output.equals(var1x) ? applyObfuscation(var0x, var2) : null);
         });
         return var1.value == null ? var0 : var1.value;
      } else {
         return var0;
      }
   }

   private static void setName(String var0, String var1) {
      text2 = var0;
      text3 = restoreName(var0, var1);
      text4 = var1 == null ? "" : var1;
      enabled2 = true;
      clearCache();
   }

   private NameObfuscator() {
   }

   private static String restoreName(String var0, String var1) {
      for (NameObfuscator.ObfuscatedNameRegion var3 : obfuscatedNameRegionList2) {
         if (var3.key().equals(var0)) {
            return var3.original();
         }
      }

      return var1;
   }

   private static NameObfuscator.NameObfuscationMode detectMode(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);

      for (NameObfuscator.NameObfuscationMode var5 : NameObfuscator.NameObfuscationMode.values()) {
         if (var1.contains(var5.text)) {
            return var5;
         }
      }

      return null;
   }

   public static void reset16() {
      obfuscatedNameRegionList2 = List.copyOf(obfuscatedNameRegionList);
      obfuscatedNameRegionList.clear();
      threadLocal.set(false);
   }

   private static NameObfuscator.ObfuscationResult obfuscate(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         Optional var1 = map2.get(var0);
         if (var1 != null) {
            return (NameObfuscator.ObfuscationResult)var1.orElse(null);
         }

         NameObfuscator.NameObfuscationMode var2 = detectMode(var0);
         NameObfuscator.ObfuscationResult var3 = var2 == null ? null : obfuscate(var0, var2);
         if (map2.size() >= 128) {
            map2.remove(map2.keySet().iterator().next());
         }

         map2.put(var0, Optional.ofNullable(var3));
         return var3;
      } else {
         return null;
      }
   }

   public static boolean isActive() {
      return Boolean.TRUE.equals(threadLocal.get());
   }

   private static String obfuscateName(String var0, String var1) {
      return var0.equals(text2) ? text4 : map.getOrDefault(var0, var1);
   }

   public static String obfuscate2(String var0) {
      if (isActive() && var0 != null && !var0.isEmpty()) {
         NameObfuscator.ObfuscationResult var1 = obfuscate(var0);
         return var1 == null ? var0 : var1.output;
      } else {
         return var0;
      }
   }

   public static void refresh2() {
      commitRename();
   }

   public static boolean isNameProtectActive() {
      if (!NameProtectFormatter.isAvailable()) {
         return false;
      }

      NameProtect var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect();
      return var0 != null && var0.isFullCustom();
   }

   private record ObfuscatedText(Component value) {
   }

   private record ObfuscationResult(String output, List<NameObfuscator.NameObfuscationSpan> spans) {
   }

   private enum NameObfuscationMode {
      RILLIKI("риллик"),
      ROMASHKI("ромашк"),
      BALANCE("баланс"),
      ELO("elo");

      public final String text;

      NameObfuscationMode(String var3) {
         this.text = var3;
      }
   }

   private record ObfuscatedNameRegion(String key, String original, double x, double y, double width, double height) {
   }

   private record NameObfuscationSpan(String key, String original, int origStart, int origEnd, int start, int end) {
   }
}
