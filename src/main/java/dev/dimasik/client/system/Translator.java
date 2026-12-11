package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.ClickGui;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Translator {
   public static final String RUSSKIY = "Русский";
   public static final String ENGLISH = "English";
   private static final Map<String, String> map = new ConcurrentHashMap<>();
   private static volatile boolean enabled;

   public static void setTranslations(Map<String, String> var0) {
      map.clear();
      if (var0 != null) {
         map.putAll(var0);
      }
   }

   public static boolean getEnabled() {
      return enabled;
   }

   public static boolean equals(String var0, String var1) {
      return StringCaseUtil.containsIgnoreCase(var0, var1);
   }

   public static boolean isDisabled() {
      return !enabled;
   }

   public static void refresh() {
      try {
         ClickGui var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui();
         enabled = var0 != null && var0.isConfigEnabled();
      } catch (Throwable var1) {
         enabled = false;
      }
   }

   public static String translate(String var0) {
      if (var0 != null && !var0.isEmpty() && enabled) {
         String var1 = map.get(var0);
         return var1 != null ? var1 : var0;
      } else {
         return var0;
      }
   }

   public static int getSimilarity(String var0, String... var1) {
      int var2 = StringCaseUtil.findBestMatch(var0, var1);
      if (var2 < 0) {
         return 0;
      } else if (var2 >= 1000) {
         return 100;
      } else if (var2 >= 800) {
         return 80;
      } else {
         return var2 >= 600 ? 60 : 40;
      }
   }

   public static void setEnabled(boolean var0) {
      enabled = var0;
   }

   private Translator() {
   }

   public static String translateOrFallback(String var0, String var1) {
      return enabled ? var1 : var0;
   }
}
