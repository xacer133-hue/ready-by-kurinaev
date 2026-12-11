package dev.dimasik.client.system;

import java.util.Locale;
import java.util.Set;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public final class ServerRedirector {
   private static final String REDIRECT_BRAVOHVH_FUN = "redirect.bravohvh.fun";
   private static final Set<String> textSet = Set.of(ServerRedirector.MC_SVINWORLD_SPACE, ServerRedirector.MC_SVINWORLD_FUN, ServerRedirector.TEXT_3);
   private static final String REDIRECT_BRAVOHVH_FUN2 = "redirect.bravohvh.fun";
   private static final String REDIRECT_BRAVOHVH_FUN3 = "redirect.bravohvh.fun";
   private static final String TEXT_1 = ".";
   private static final String TEXT_2 = "[";
   private static final String MC_SVINWORLD_SPACE = "mc.svinworld.space";
   private static final String MC_SVINWORLD_FUN = "mc.svinworld.fun";
   private static final String TEXT_3 = "46.174.48.116";

   private static String normalizeHost(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      return var1.endsWith(TEXT_1) ? var1.substring(0, var1.length() - 1) : var1;
   }

   private ServerRedirector() {
   }

   public static String redirect(String var0) {
      if (var0 != null && !var0.isBlank()) {
         ServerRedirector.RedirectTarget var1 = parseTarget(var0.trim());
         if (!textSet.contains(var1.host())) {
            return var0;
         } else {
            return var1.port() != null ? var1.port() + "" : REDIRECT_BRAVOHVH_FUN2;
         }
      } else {
         return var0;
      }
   }

   private static ServerRedirector.RedirectTarget parseTarget(String var0) {
      String var1 = var0;
      String var2 = null;
      if (var0.startsWith(TEXT_2)) {
         int var3 = var0.indexOf(93);
         if (var3 != -1) {
            var1 = var0.substring(1, var3);
            if (var3 + 1 < var0.length() && var0.charAt(var3 + 1) == ':') {
               var2 = var0.substring(var3 + 2);
            }
         }
      } else {
         int var4 = var0.lastIndexOf(58);
         if (var4 != -1 && var0.indexOf(58) == var4) {
            var1 = var0.substring(0, var4);
            var2 = var0.substring(var4 + 1);
         }
      }

      if (var2 != null && var2.isBlank()) {
         var2 = null;
      }

      return new ServerRedirector.RedirectTarget(normalizeHost(var1), var2);
   }

   public static ServerAddress redirect(ServerAddress var0) {
      if (var0 == null) {
         return null;
      } else if (!textSet.contains(normalizeHost(var0.getHost()))) {
         return var0;
      } else {
         return var0.getPort() == 25565 ? ServerAddress.parseString(REDIRECT_BRAVOHVH_FUN3) : ServerAddress.parseString(var0.getPort() + "");
      }
   }

   private record RedirectTarget(String host, String port) {
   }
}
