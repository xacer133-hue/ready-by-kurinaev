package dev.dimasik.client.system;

import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public enum ServerType {
   FUNTIME("FunTime", "FT", "play.funtime.su", List.of("play.funtime.su", "mc.funtime.su", "funtime.su")),
   HOLY_WORLD("HolyWorld", "HW", "mc.holyworld.ru", List.of("mc.holyworld.ru", "play.holyworld.ru", "holyworld.ru")),
   REALLY_WORLD("ReallyWorld", "RW", "mc.reallyworld.ru", List.of("mc.reallyworld.ru", "play.reallyworld.ru", "reallyworld.ru"));

   private final String text;
   private final String text2;
   private final String text3;
   private final List<String> textList;

   ServerType(String var3, String var4, String var5, List<String> var6) {
      this.text = var3;
      this.text2 = var4;
      this.text3 = var5;
      this.textList = var6;
   }

   public String getText() {
      return this.text;
   }

   public String getText2() {
      return this.text2;
   }

   public String getText3() {
      return this.text3;
   }

   public boolean matches(String var1) {
      String var2 = normalizeHost(var1);
      if (var2.isEmpty()) {
         return false;
      }

      for (String var4 : this.textList) {
         if (var2.equals(var4)) {
            return true;
         }
      }

      return false;
   }

   public boolean matches2(String var1) {
      String var2 = normalizeHost(var1);
      if (var2.isEmpty()) {
         return false;
      }

      String var3 = this.textList.get(this.textList.size() - 1);
      return var2.equals(var3) || var2.endsWith("." + var3);
   }

   public static ServerType fromName(String var0) {
      for (ServerType var4 : values()) {
         if (var4.matches(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static ServerType detect() {
      Minecraft var0 = Minecraft.getInstance();
      ServerData var1 = var0.getCurrentServer();
      if (var1 == null && var0.getConnection() != null) {
         var1 = var0.getConnection().getServerData();
      }

      if (var1 == null) {
         return null;
      }

      for (ServerType var5 : values()) {
         if (var5.matches2(var1.ip)) {
            return var5;
         }
      }

      return null;
   }

   private static String normalizeHost(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         if (var1.startsWith("[")) {
            int var2 = var1.indexOf(93);
            if (var2 != -1) {
               var1 = var1.substring(1, var2);
            }
         } else {
            int var3 = var1.lastIndexOf(58);
            if (var3 != -1 && var1.indexOf(58) == var3) {
               var1 = var1.substring(0, var3);
            }
         }

         if (var1.endsWith(".")) {
            var1 = var1.substring(0, var1.length() - 1);
         }

         return var1;
      } else {
         return "";
      }
   }
}
