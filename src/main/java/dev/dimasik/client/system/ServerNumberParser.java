package dev.dimasik.client.system;

import dev.dimasik.mixin.BossHealthOverlayMixin_2;
import dev.dimasik.mixin.PlayerTabOverlayMixin;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;

public final class ServerNumberParser implements MinecraftAccess {
   private static final Pattern pattern = Pattern.compile(ServerNumberParser.ANARKHIYA_S_D);
   private static final Pattern pattern2 = Pattern.compile(ServerNumberParser.D);
   private static final Pattern pattern3 = Pattern.compile(ServerNumberParser.D_D);
   private static final Pattern pattern4 = Pattern.compile(ServerNumberParser.D2);
   private static final String PVP = "pvp";
   private static final String PVP2 = "пвп";
   private static final String DUEL = "дуэль";
   private static final String ANARKHIYA_S_D = "Анархия-\\s*(\\d+)";
   private static final String D = "(?:-|#)(\\d+)";
   private static final String D_D = "(\\d+):(\\d+)";
   private static final String D2 = "(\\d+)";

   public static boolean hasNumber() {
      return parseServerNumber2() >= 0;
   }

   public static int parseServerNumber() {
      if (mc.player != null && mc.gui.hud != null) {
         Component var0 = ((PlayerTabOverlayMixin)mc.gui.hud.getTabList()).getHeader();
         if (var0 != null) {
            Matcher var1 = pattern.matcher(var0.getString());
            if (var1.find()) {
               return Integer.parseInt(var1.group(1));
            }
         }

         if (mc.level == null) {
            return -1;
         }

         Objective var3 = mc.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
         if (var3 == null) {
            return -1;
         }

         Matcher var2 = pattern2.matcher(var3.getDisplayName().getString());
         return var2.find() ? Integer.parseInt(var2.group(1)) : -1;
      } else {
         return -1;
      }
   }

   public static int parseServerNumber2() {
      if (mc.player != null && mc.gui.hud != null) {
         Map var0 = ((BossHealthOverlayMixin_2)mc.gui.hud.getBossOverlay()).getBossBars();
         if (var0 != null && !var0.isEmpty()) {
            for (Object var2_obj : var0.values()) {
               LerpingBossEvent var2 = (LerpingBossEvent)var2_obj;
               String var3 = var2.getName().getString().toLowerCase(Locale.ROOT);
               if (var3.contains(PVP) || var3.contains(PVP2) || var3.contains(DUEL)) {
                  Matcher var4 = pattern3.matcher(var3);
                  if (var4.find()) {
                     return Integer.parseInt(var4.group(1)) * 60 + Integer.parseInt(var4.group(2));
                  }

                  Matcher var5 = pattern4.matcher(var3);
                  return var5.find() ? Integer.parseInt(var5.group(1)) : 0;
               }
            }

            return -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private ServerNumberParser() {
   }
}
