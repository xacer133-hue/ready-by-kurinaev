package dev.dimasik.client.system;

import java.util.List;
import java.util.Locale;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData.Type;

public final class ServerListInjector {
   private static final List<ServerListInjector.ServerEntryInfo> serverEntryInfoList = List.of(
      new ServerListInjector.ServerEntryInfo(ServerListInjector.BRAVOKHVKH, ServerListInjector.MC_BRAVOHVH_RU, ServerListInjector.TEXT_2)
   );
   private static final String TEXT_1 = ":25565";
   private static final String BRAVOKHVKH = "БравоХвХ";
   private static final String MC_BRAVOHVH_RU = "mc.bravohvh.ru";
   private static final int TEXT_2 = 1726298421;

   private static boolean matchesEntries(List<ServerData> var0) {
      if (var0.size() < serverEntryInfoList.size()) {
         return false;
      }

      for (int var1 = 0; var1 < serverEntryInfoList.size(); var1++) {
         ServerListInjector.ServerEntryInfo var2 = serverEntryInfoList.get(var1);
         ServerData var3 = (ServerData)var0.get(var1);
         if (!isSameAddress(var3.ip, var2.address()) || !var2.name().equals(var3.name)) {
            return false;
         }
      }

      return true;
   }

   public static boolean injectServers(List<ServerData> var0) {
      if (var0 != null && !matchesEntries(var0)) {
         ServerData[] var1 = new ServerData[serverEntryInfoList.size()];

         for (int var2 = 0; var2 < serverEntryInfoList.size(); var2++) {
            ServerListInjector.ServerEntryInfo var3 = serverEntryInfoList.get(var2);
            ServerData var4 = replaceServer(var0, var3.address());
            if (var4 != null) {
               var4.name = var3.name();
               var1[var2] = var4;
            } else {
               var1[var2] = new ServerData(var3.name(), var3.address(), Type.OTHER);
            }
         }

         for (int var5 = var1.length - 1; var5 >= 0; var5--) {
            var0.add(0, var1[var5]);
         }

         return true;
      } else {
         return false;
      }
   }

   private static ServerData replaceServer(List<ServerData> var0, String var1) {
      ServerData var2 = null;
      int var3 = 0;

      while (var3 < var0.size()) {
         ServerData var4 = (ServerData)var0.get(var3);
         if (!isSameAddress(var4.ip, var1)) {
            var3++;
         } else {
            ServerData var5 = (ServerData)var0.remove(var3);
            if (var2 == null) {
               var2 = var5;
            }
         }
      }

      return var2;
   }

   public static ServerListInjector.ServerRowFill getRowFill(ServerData var0) {
      if (var0 == null) {
         return null;
      }

      for (ServerListInjector.ServerEntryInfo var2 : serverEntryInfoList) {
         if (isSameAddress(var0.ip, var2.address())) {
            return new ServerListInjector.ServerRowFill(var2.fill());
         }
      }

      return null;
   }

   public static boolean isTarget(ServerData var0) {
      return var0 != null && hasEntry(var0.ip);
   }

   private ServerListInjector() {
   }

   private static boolean isSameAddress(String var0, String var1) {
      return normalizeAddress(var0).equals(normalizeAddress(var1));
   }

   private static boolean hasEntry(String var0) {
      for (ServerListInjector.ServerEntryInfo var2 : serverEntryInfoList) {
         if (isSameAddress(var0, var2.address())) {
            return true;
         }
      }

      return false;
   }

   private static String normalizeAddress(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      return var1.endsWith(TEXT_1) ? var1.substring(0, var1.length() - 6) : var1;
   }

   public record ServerRowFill(int fill) {
      public int fill(boolean var1) {
         if (!var1) {
            return this.fill;
         }

         int var2 = Math.min(255, (this.fill >>> 24 & 0xFF) + 34);
         return var2 << 24 | this.fill & 16777215;
      }
   }

   private record ServerEntryInfo(String name, String address, int fill) {
   }
}
