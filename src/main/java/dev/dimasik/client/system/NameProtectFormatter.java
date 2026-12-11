package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.NameProtect;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Player;

public final class NameProtectFormatter {
   private static final String PROTECTED = "Protected";
   private static final Pattern pattern = Pattern.compile(NameProtectFormatter.IU_GRIF_S);
   private static final Pattern pattern2 = Pattern.compile(NameProtectFormatter.IU_KLAN_S);
   private static final String MC_REALLYWORLD_ME = "mc.ReallyWorld.me";
   private static final String DIMASCLIENT_FUN = "dimasclient.fun";
   private static final String REALLYWORLD_RU = "ReallyWorld.ru";
   private static final String DIMASCLIENT_FUN2 = "dimasclient.fun";
   private static final String VK_COM_REALLYWORLDS = "vk.com/reallyworlds";
   private static final String T_ME_DIMASIKDLC = "t.me/dimasikdlc";
   private static final Object object3 = new Object();
   private static final ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);
   private static final ThreadLocal<Integer> threadLocal2 = ThreadLocal.withInitial(() -> 0);
   private static final ThreadLocal<Integer> threadLocal3 = ThreadLocal.withInitial(() -> 0);
   private static final ThreadLocal<Integer> threadLocal4 = ThreadLocal.withInitial(() -> 0);
   private static int count2;
   private static volatile String text3 = "";
   private static volatile String text4 = "";
   private static volatile int count3 = NameProtectFormatter.count5;
   private static volatile NameProtectFormatter.NameReplacementRule nameReplacementRule2 = NameProtectFormatter.NameReplacementRule.empty();
   private static final ThreadLocal<NameProtectFormatter.NameProtectState> threadLocal5 = ThreadLocal.withInitial(NameProtectFormatter.NameProtectState::new);
   private static final String TEXT_1 = "???";
   private static final String MC_REALLYWORLD_ME2 = "mc.ReallyWorld.me";
   private static final String DIMASCLIENT_FUN3 = "dimasclient.fun";
   private static final String REALLYWORLD_RU2 = "ReallyWorld.ru";
   private static final String DIMASCLIENT_FUN4 = "dimasclient.fun";
   private static final String VK_COM_REALLYWORLDS2 = "vk.com/reallyworlds";
   private static final String T_ME_DIMASIKDLC2 = "t.me/dimasikdlc";
   private static final int count4 = Integer.MIN_VALUE;
   private static final String PROTECTED2 = "Protected";
   private static final String PROTECTED3 = "Protected";
   private static final long time3 = Long.MIN_VALUE;
   private static final String PROTECTED4 = "Protected";
   private static final String IU_GRIF_S = "(?iu)ГРИФ\\s*#\\s*(\\d+)";
   private static final String IU_KLAN_S = "(?iu)Клан\\s*:\\s*(.+)";
   private static final int count5 = Integer.MIN_VALUE;

   private static Component applySpans(Component var0, String var1, List<NameProtectFormatter.NameProtectSpan> var2) {
      if (var2.isEmpty()) {
         return var0;
      }

      ArrayList var3 = new ArrayList(var1.length());
      var0.visit((var1x, var2x) -> {
         for (int var3x = 0; var3x < var2x.length(); var3x++) {
            var3.add(var1x);
         }

         return Optional.empty();
      }, Style.EMPTY);
      if (var3.size() != var1.length()) {
         return var0;
      }

      MutableComponent var4 = Component.empty();
      int var5 = 0;

      for (NameProtectFormatter.NameProtectSpan var7 : var2) {
         if (var7.start() >= var5 && var7.end() <= var1.length()) {
            appendStyled(var4, var1, var3, var5, var7.start());
            appendText(var4, var7.value(), var3, var7.start(), var7.end());
            var5 = var7.end();
         }
      }

      appendStyled(var4, var1, var3, var5, var1.length());
      return var4;
   }

   public static Component formatComponent(Component var0) {
      if (var0 != null && isAvailable()) {
         Component var1 = protectComponent(var0);
         return protectComponent(var1, false);
      } else {
         return var0;
      }
   }

   public static boolean hasReplacements() {
      return count2 > 0;
   }

   public static Component formatComponent4(Component var0) {
      return protectComponent(var0, true);
   }

   public static void popDepth2() {
      int var0 = threadLocal4.get() - 1;
      if (var0 <= 0) {
         threadLocal4.remove();
      } else {
         threadLocal4.set(var0);
      }
   }

   private static NameProtectFormatter.NameProtectState resolveState(NameProtectFormatter.NameReplacementRule var0) {
      NameProtectFormatter.NameProtectState var1 = threadLocal5.get();
      Minecraft var2 = Minecraft.getInstance();
      NameProtect var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect();
      char var4 = var3.isActive() ? var3.getRankChar() : '\u0000';
      String var5 = var3.shouldReplaceClan() ? var3.getClanName() : null;
      boolean var6 = var3.isHidingName();
      boolean var7 = var3.isHideLinks();
      Language var8 = Language.getInstance();
      String var9 = var1.text;
      long var10 = var2.level == null ? time3 : var2.level.getGameTime();
      if (var4 != 0 && (var10 != var1.time || var1.object != var2.level || var1.nameReplacementRule != var0 || var1.count != var4)) {
         var9 = getPlayerName();
         var1.time = var10;
      }

      if (var1.nameReplacementRule != var0
         || var1.object != var2.level
         || var1.object2 != var8
         || var1.count != var4
         || !Objects.equals(var1.text, var9)
         || !Objects.equals(var1.text2, var5)
         || var1.enabled != var6
         || var1.enabled2 != var7) {
         var1.map.clear();
         var1.textWidthCache.clear();
         var1.textWidthCache2.clear();
         var1.textWidthCache3.clear();
         var1.nameReplacementRule = var0;
         var1.object = var2.level;
         var1.object2 = var8;
         var1.count = var4;
         var1.text = var9;
         var1.text2 = var5;
         var1.enabled = var6;
         var1.enabled2 = var7;
      }

      return var1;
   }

   private static Component format(Component var0, Pattern var1, int var2, String var3) {
      if (var0 != null && var1 != null) {
         String var4 = formatComponent3(var0);
         Matcher var5 = var1.matcher(var4);
         ArrayList var6 = new ArrayList();

         while (var5.find()) {
            var6.add(new NameProtectFormatter.NameProtectSpan(var5.start(var2), var5.end(var2), var3));
         }

         return applySpans(var0, var4, var6);
      } else {
         return var0;
      }
   }

   private static String replaceRanks(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         boolean var1 = false;

         for (int var2 = 0; var2 < var0.length(); var2++) {
            if (RankRegistry.isValidRankId(var0.charAt(var2))) {
               var1 = true;
               break;
            }
         }

         if (!var1) {
            return var0;
         }

         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().isActive()) {
            return var0;
         }

         boolean[] var7 = computeMask(var0);
         if (var7 == null) {
            return var0;
         }

         char var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().getRankChar();
         char[] var4 = var0.toCharArray();
         boolean var5 = false;

         for (int var6 = 0; var6 < var4.length; var6++) {
            if (var7[var6] && RankRegistry.isValidRankId(var4[var6])) {
               var4[var6] = var3;
               var5 = true;
            }
         }

         return var5 ? new String(var4) : var0;
      } else {
         return var0;
      }
   }

   private static boolean matchesName(String var0, String var1) {
      String var2 = var0.toLowerCase(Locale.ROOT);
      if (var2.equals(var1)) {
         return true;
      }

      if (!var2.startsWith(var1 + "")) {
         return false;
      }

      for (int var3 = var1.length() + 1; var3 < var2.length(); var3++) {
         if (!Character.isDigit(var2.charAt(var3))) {
            return false;
         }
      }

      return true;
   }

   public static Component applyProtection(Component var0) {
      return protectComponent(var0, false);
   }

   public static void reset() {
      text3 = "";
      text4 = "";
      count3 = count4;
      nameReplacementRule2 = NameProtectFormatter.NameReplacementRule.empty();
   }

   private static void appendText(MutableComponent var0, String var1, List<Style> var2, int var3, int var4, Style var5) {
      if (var1 != null && !var1.isEmpty()) {
         int var6 = Math.max(1, var4 - var3);
         int var7 = var1.length();
         int var8 = 0;
         Style var9 = null;

         for (int var10 = 0; var10 < var7; var10++) {
            Style var11 = var5;
            if (var11 == null) {
               int var12 = Math.min(var6 - 1, (int)((long)var10 * var6 / var7));
               int var13 = Math.min(var2.size() - 1, var3 + var12);
               var11 = var13 >= 0 ? (Style)var2.get(var13) : Style.EMPTY;
            }

            if (var10 > 0 && !Objects.equals(var9, var11)) {
               var0.append(Component.literal(var1.substring(var8, var10)).setStyle(var9));
               var8 = var10;
            }

            var9 = var11;
         }

         var0.append(Component.literal(var1.substring(var8)).setStyle(var9));
      }
   }

   public static void popDepth() {
      int var0 = threadLocal3.get() - 1;
      if (var0 <= 0) {
         threadLocal3.remove();
      } else {
         threadLocal3.set(var0);
      }
   }

   private static String getPlayerName2() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null && var0.player != null ? var0.player.getGameProfile().name() : null;
   }

   public static String format(String var0) {
      return applyNameProtection(var0);
   }

   public static FormattedCharSequence formatName(FormattedCharSequence var0) {
      if (var0 == null || !isAvailable()) {
         return var0;
      }

      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().isActive()) {
         return var0;
      }

      boolean[] var1 = detectPattern(var0);
      if (var1 == null) {
         return var0;
      }

      char var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().getRankChar();
      return var3 -> var0.accept((var3x, var4, var5) -> {
         if (var3x >= 0 && var3x < var1.length && var1[var3x] && RankRegistry.isValidRankId(var5)) {
            var5 = var2;
         }

         return var3.accept(var3x, var4, var5);
      });
   }

   private static NameProtectFormatter.NameReplacementRule buildRules() {
      LinkedHashMap var0 = new LinkedHashMap();
      Minecraft var1 = Minecraft.getInstance();
      if (var1 != null && var1.player != null) {
         addReplacement(var0, var1.player.getGameProfile().name(), DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().getProtectedName());

         for (NameAlias var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList()) {
            String var4 = var3.hasAlias() ? var3.getText2() : PROTECTED2;
            addReplacement(var0, var3.getText(), var4);
         }

         if (var0.isEmpty()) {
            return NameProtectFormatter.NameReplacementRule.empty();
         }

         ArrayList<String> var5 = new ArrayList<>(var0.keySet());
         var5.sort(Comparator.comparingInt(String::length).reversed());
         String var6 = var5.stream().map(Pattern::quote).reduce((var0x, var1x) -> var0x + var1x).orElse("");
         Pattern var7 = Pattern.compile(var6 + "");
         return new NameProtectFormatter.NameReplacementRule(var7, Map.copyOf(var0));
      } else {
         return NameProtectFormatter.NameReplacementRule.empty();
      }
   }

   private static Component replacePattern(Component var0, String var1) {
      String var2 = formatComponent3(var0);
      Matcher var3 = pattern2.matcher(var2);
      return !var3.find() ? var0 : highlight(var0, var3.start(1), var3.end(1), var1, Style.EMPTY.withColor(ChatFormatting.DARK_GRAY));
   }

   private static void appendStyled(MutableComponent var0, String var1, List<Style> var2, int var3, int var4) {
      int var5 = var3;

      while (var5 < var4) {
         Style var6 = (Style)var2.get(var5);
         int var7 = var5 + 1;

         while (var7 < var4 && Objects.equals(var2.get(var7), var6)) {
            var7++;
         }

         var0.append(Component.literal(var1.substring(var5, var7)).setStyle(var6));
         var5 = var7;
      }
   }

   public static boolean isProtected() {
      return threadLocal2.get() > 0;
   }

   public static void incrementDepth2() {
      threadLocal4.set(threadLocal4.get() + 1);
   }

   private static Style getStyleAt(List<NameProtectFormatter.ProtectedNameSpan> var0, int var1) {
      for (NameProtectFormatter.ProtectedNameSpan var3 : var0) {
         if (var1 >= var3.start() && var1 < var3.end()) {
            return var3.style();
         }
      }

      return Style.EMPTY;
   }

   public static Component replaceComponent(Component var0) {
      if (var0 != null && isAvailable()) {
         NameProtect var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect();
         if (!var1.isHideLinks()) {
            return var0;
         }

         Component var2 = replaceText(var0, REALLYWORLD_RU2, DIMASCLIENT_FUN4);
         return replaceText(var2, VK_COM_REALLYWORLDS2, T_ME_DIMASIKDLC2);
      } else {
         return var0;
      }
   }

   public static void decrementCount() {
      if (count2 > 0) {
         count2--;
      }
   }

   public static void incrementDepth() {
      threadLocal2.set(threadLocal2.get() + 1);
   }

   private static boolean[] computeMask(String var0) {
      String var1 = getPlayerName2();
      if (var1 != null && !var1.isBlank()) {
         NameProtectFormatter.NameReplacementRule var2 = buildRule();
         if (var2.isEmpty()) {
            return null;
         }

         boolean[] var3 = null;
         String var4 = getPlayerName();
         if (var4 != null && !var4.isBlank()) {
            int var5 = 0;

            while (var5 <= var0.length() - var4.length()) {
               int var6 = indexOfIgnoreCase(var0, var4, var5);
               if (var6 < 0) {
                  break;
               }

               int var7 = var6 + var4.length();

               for (int var8 = var6; var8 < var7; var8++) {
                  if (RankRegistry.isValidRankId(var0.charAt(var8))) {
                     if (var3 == null) {
                        var3 = new boolean[var0.length()];
                     }

                     var3[var8] = true;
                  }
               }

               var5 = var7;
            }
         }

         String var10 = var1.toLowerCase(Locale.ROOT);
         Matcher var11 = var2.pattern().matcher(var0);

         while (var11.find()) {
            if (matchesName(var11.group(), var10)) {
               int var12 = Math.max(0, var11.start() - 48);

               for (int var13 = var11.start() - 1; var13 >= var12; var13--) {
                  char var9 = var0.charAt(var13);
                  if (var9 == 187 || var9 == '\n' || var9 == '\r') {
                     break;
                  }

                  if (RankRegistry.isValidRankId(var9)) {
                     if (var3 == null) {
                        var3 = new boolean[var0.length()];
                     }

                     var3[var13] = true;
                     break;
                  }
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   private static Component protectComponent(Component var0) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().isActive()) {
         return var0;
      }

      MutableComponent var1 = Component.empty();
      boolean[] var2 = new boolean[]{false};
      var0.visit((var2x, var3) -> {
         if (!var3.isEmpty()) {
            String var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().replaceRanks(var3);
            if (!var4.equals(var3)) {
               var2[0] = true;
            }

            var1.append(Component.literal(var4).setStyle(var2x));
         }

         return Optional.empty();
      }, Style.EMPTY);
      return (Component)(var2[0] ? var1 : var0);
   }

   private static Component formatComponent2(Component var0) {
      Component var1 = formatComponent4(var0);
      NameProtect var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect();
      if (var2.shouldReplaceClan()) {
         var1 = replacePattern(var1, var2.getClanName());
      }

      if (var2.isHidingName()) {
         var1 = format(var1, pattern, 1, TEXT_1);
      }

      if (var2.isHideLinks()) {
         var1 = replaceText(var1, MC_REALLYWORLD_ME2, DIMASCLIENT_FUN3);
      }

      return var1;
   }

   public static void pushDepth2() {
      threadLocal3.set(threadLocal3.get() + 1);
   }

   private static Component replaceText(Component var0, String var1, String var2) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         String var3 = formatComponent3(var0);
         ArrayList var4 = new ArrayList();
         int var5 = 0;

         while (var5 <= var3.length() - var1.length()) {
            int var6 = indexOfIgnoreCase(var3, var1, var5);
            if (var6 < 0) {
               break;
            }

            var4.add(new NameProtectFormatter.NameProtectSpan(var6, var6 + var1.length(), var2));
            var5 = var6 + var1.length();
         }

         return applySpans(var0, var3, var4);
      } else {
         return var0;
      }
   }

   private static String replaceNames(String var0, NameProtectFormatter.NameReplacementRule var1) {
      if (var1.isEmpty()) {
         return var0;
      }

      NameProtectFormatter.NameProtectState var2 = resolveState(var1);
      String var3 = var2.map.get(var0);
      if (var3 != null) {
         return var3;
      }

      String var4 = applyRule(replaceRanks(var0), var1);
      if (var0.length() <= 4096) {
         if (var2.map.size() >= 512) {
            var2.map.clear();
         }

         var2.map.put(var0, var4);
      }

      return var4;
   }

   private static String applyRule(String var0, NameProtectFormatter.NameReplacementRule var1) {
      Matcher var2 = var1.pattern().matcher(var0);
      if (!var2.find()) {
         return var0;
      }

      StringBuffer var3 = new StringBuffer(var0.length());

      do {
         String var4 = replaceName(var2.group(), var1);
         var2.appendReplacement(var3, Matcher.quoteReplacement(var4));
      } while (var2.find());

      var2.appendTail(var3);
      return var3.toString();
   }

   private static void appendText(MutableComponent var0, String var1, List<Style> var2, int var3, int var4) {
      appendText(var0, var1, var2, var3, var4, null);
   }

   public static void releaseScope() {
      int var0 = threadLocal2.get() - 1;
      if (var0 <= 0) {
         threadLocal2.remove();
      } else {
         threadLocal2.set(var0);
      }
   }

   private static void addReplacement(Map<String, String> var0, String var1, String var2) {
      if (var1 != null && !var1.isBlank()) {
         var0.putIfAbsent(var1.toLowerCase(Locale.ROOT), var2 != null && !var2.isBlank() ? var2 : PROTECTED3);
      }
   }

   private static void appendProtected(MutableComponent var0, List<NameProtectFormatter.ProtectedNameSpan> var1, int var2, int var3, String var4) {
      if (var2 < var3) {
         for (NameProtectFormatter.ProtectedNameSpan var6 : var1) {
            int var7 = Math.max(var2, var6.start());
            int var8 = Math.min(var3, var6.end());
            if (var7 < var8) {
               var0.append(Component.literal(var4.substring(var7, var8)).setStyle(var6.style()));
            }
         }
      }
   }

   public static Component protectComponent2(Component var0) {
      if (var0 != null && isAvailable()) {
         NameProtectFormatter.NameProtectState var1 = resolveState(buildRule());
         NameProtectFormatter.ComponentHolder var2 = var1.textWidthCache3.getCached(var0, var0x -> {
            Component var1x = formatComponent2(var0x);
            return new NameProtectFormatter.ComponentHolder(var1x == var0x ? null : var1x);
         });
         return var2.value == null ? var0 : var2.value;
      } else {
         return var0;
      }
   }

   public static int getHash() {
      if (!isAvailable()) {
         return 0;
      }

      Minecraft var0 = Minecraft.getInstance();
      NameProtect var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect();
      int var2 = 1;
      var2 = 31 * var2 + var0.player.getGameProfile().name().hashCode();
      var2 = 31 * var2 + var1.getProtectedName().hashCode();
      var2 = 31 * var2 + DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().getCount();
      var2 = 31 * var2 + (var1.isActive() ? var1.getRankChar() : '\u0000');
      return 31 * var2 + (var1.isHideLinks() ? 1 : 0);
   }

   public static boolean isFormatting() {
      return threadLocal3.get() > 0;
   }

   public static boolean isFormatting2() {
      return threadLocal4.get() > 0;
   }

   public static boolean isFormatting3() {
      return threadLocal.get() > 0;
   }

   public static void decrementDepth() {
      int var0 = threadLocal.get() - 1;
      if (var0 <= 0) {
         threadLocal.remove();
      } else {
         threadLocal.set(var0);
      }
   }

   private static NameProtectFormatter.NameReplacementRule buildRule() {
      if (!isAvailable()) {
         return NameProtectFormatter.NameReplacementRule.empty();
      }

      Minecraft var0 = Minecraft.getInstance();
      if (var0 != null && var0.player != null) {
         String var1 = var0.player.getGameProfile().name();
         String var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().getProtectedName();
         int var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().getCount();
         if (var1.equalsIgnoreCase(text3) && var2.equals(text4) && var3 == count3) {
            return nameReplacementRule2;
         }

         synchronized (object3) {
            if (var1.equalsIgnoreCase(text3) && var2.equals(text4) && var3 == count3) {
               return nameReplacementRule2;
            }

            nameReplacementRule2 = buildRules();
            text3 = var1;
            text4 = var2;
            count3 = var3;
            return nameReplacementRule2;
         }
      } else {
         return NameProtectFormatter.NameReplacementRule.empty();
      }
   }

   private static int indexOfIgnoreCase(String var0, String var1, int var2) {
      int var3 = var0.length() - var1.length();

      for (int var4 = Math.max(0, var2); var4 <= var3; var4++) {
         if (var0.regionMatches(true, var4, var1, 0, var1.length())) {
            return var4;
         }
      }

      return -1;
   }

   private static String formatComponent3(Component var0) {
      pushDepth();

      try {
         return var0.getString();
      } finally {
         decrementDepth();
      }
   }

   public static Component replaceName(Component var0, String var1) {
      if (var0 == null) {
         return Component.literal(replaceName(var1));
      }

      if (!isAvailable()) {
         return var0;
      }

      String var2 = replaceName(var1);
      return (Component)(var2 != null && !var2.equals(var1) ? Component.literal(var2).setStyle(var0.getStyle()) : var0);
   }

   public static void pushDepth() {
      threadLocal.set(threadLocal.get() + 1);
   }

   public static String obfuscateName(String var0) {
      return applyNameProtection(var0);
   }

   private static boolean[] detectPattern(FormattedCharSequence var0) {
      StringBuilder var1 = new StringBuilder();
      var0.accept((var1x, var2, var3) -> {
         var1.appendCodePoint(var3);
         return true;
      });
      return computeMask(var1.toString());
   }

   private static String getPlayerName() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null && var0.player != null ? formatComponent3(var0.player.getDisplayName()) : null;
   }

   private NameProtectFormatter() {
   }

   public static String applyNameProtection(String var0) {
      return var0 != null && !var0.isEmpty() && isAvailable() ? replaceNames(var0, buildRule()) : var0;
   }

   public static Component formatName(Component var0) {
      return protectComponent(var0, true);
   }

   private static String replaceName(String var0, NameProtectFormatter.NameReplacementRule var1) {
      String var2 = var0.toLowerCase(Locale.ROOT);
      String var3 = var1.replacements().get(var2);
      if (var3 != null) {
         return var3;
      }

      int var4 = var2.lastIndexOf(95);
      if (var4 > 0 && var4 + 1 < var2.length()) {
         boolean var5 = true;

         for (int var6 = var4 + 1; var6 < var2.length(); var6++) {
            if (!Character.isDigit(var2.charAt(var6))) {
               var5 = false;
               break;
            }
         }

         if (var5) {
            var3 = var1.replacements().get(var2.substring(0, var4));
            if (var3 != null) {
               return var3;
            }
         }
      }

      return PROTECTED4;
   }

   public static boolean isAvailable() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null
         && var0.player != null
         && DimasikClient.getDimasikClient() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect().isEnabled();
   }

   private static Component applyRule(Component var0, boolean var1) {
      NameProtectFormatter.NameReplacementRule var2 = buildRule();
      if (var2.isEmpty()) {
         return var0;
      }

      String var3 = var0.getString();
      String var4 = var1 ? replaceRanks(var3) : var3;
      Matcher var5 = var2.pattern().matcher(var4);
      if (!var5.find()) {
         return var0;
      }

      ArrayList var6 = new ArrayList();
      int[] var7 = new int[]{0};
      var0.visit((var2x, var3x) -> {
         if (!var3x.isEmpty()) {
            int var4x = var7[0];
            var7[0] += var3x.length();
            var6.add(new NameProtectFormatter.ProtectedNameSpan(var4x, var7[0], var3x, var2x));
         }

         return Optional.empty();
      }, Style.EMPTY);
      MutableComponent var8 = Component.empty();
      int var9 = 0;

      do {
         appendProtected(var8, var6, var9, var5.start(), var4);
         String var10 = replaceName(var5.group(), var2);
         var8.append(Component.literal(var10).setStyle(getStyleAt(var6, var5.start())));
         var9 = var5.end();
      } while (var5.find());

      appendProtected(var8, var6, var9, var4.length(), var4);
      return var8;
   }

   public static String getDisplayName(Player var0) {
      return var0 == null ? "" : replaceName(var0.getGameProfile().name());
   }

   public static void increment() {
      count2++;
   }

   private static Component protectComponent(Component var0, boolean var1) {
      if (var0 != null && isAvailable()) {
         NameProtectFormatter.NameProtectState var2 = resolveState(buildRule());
         TextWidthCache var3 = var1 ? var2.textWidthCache : var2.textWidthCache2;
         NameProtectFormatter.ComponentHolder var4 = (NameProtectFormatter.ComponentHolder) var3.getCached(var0, var1x -> {
            Component var2x = applyRule((Component) var1x, var1);
            return new NameProtectFormatter.ComponentHolder(var2x == var1x ? null : var2x);
         });
         return var4.value == null ? var0 : var4.value;
      } else {
         return var0;
      }
   }

   private static Component highlight(Component var0, int var1, int var2, String var3, Style var4) {
      String var5 = formatComponent3(var0);
      if (var1 >= 0 && var2 >= var1 && var2 <= var5.length()) {
         ArrayList var6 = new ArrayList(var5.length());
         var0.visit((var1x, var2x) -> {
            for (int var3x = 0; var3x < var2x.length(); var3x++) {
               var6.add(var1x);
            }

            return Optional.empty();
         }, Style.EMPTY);
         if (var6.size() != var5.length()) {
            return var0;
         }

         MutableComponent var7 = Component.empty();
         appendStyled(var7, var5, var6, 0, var1);
         appendText(var7, var3, var6, var1, var2, var4);
         appendStyled(var7, var5, var6, var2, var5.length());
         return var7;
      } else {
         return var0;
      }
   }

   public static String replaceName(String var0) {
      if (var0 != null && !var0.isBlank() && isAvailable()) {
         String var1 = buildRule().replacements().get(var0.toLowerCase(Locale.ROOT));
         return var1 == null ? var0 : var1;
      } else {
         return var0;
      }
   }

   private static final class NameProtectState {
      public NameProtectFormatter.NameReplacementRule nameReplacementRule;
      public Object object;
      public Object object2;
      public int count;
      public String text = "";
      public long time;
      public String text2;
      public boolean enabled;
      public boolean enabled2;
      public final Map<String, String> map;
      public final TextWidthCache<NameProtectFormatter.ComponentHolder> textWidthCache;
      public final TextWidthCache<NameProtectFormatter.ComponentHolder> textWidthCache2;
      public final TextWidthCache<NameProtectFormatter.ComponentHolder> textWidthCache3;
      public static final long time2 = Long.MIN_VALUE;

      public NameProtectState() {
         this.time = time2;
         this.map = new HashMap<>();
         this.textWidthCache = new TextWidthCache<>(256);
         this.textWidthCache2 = new TextWidthCache<>(256);
         this.textWidthCache3 = new TextWidthCache<>(128);
      }
   }

   private record NameReplacementRule(Pattern pattern, Map<String, String> replacements) {
      public boolean isEmpty() {
         return this.pattern == null || this.replacements.isEmpty();
      }

      public static NameProtectFormatter.NameReplacementRule empty() {
         return new NameProtectFormatter.NameReplacementRule(null, Map.of());
      }
   }

   private record ProtectedNameSpan(int start, int end, String value, Style style) {
   }

   private record NameProtectSpan(int start, int end, String value) {
   }

   private record ComponentHolder(Component value) {
   }
}
