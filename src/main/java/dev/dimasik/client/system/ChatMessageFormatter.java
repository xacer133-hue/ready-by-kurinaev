package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.Comparator;
import java.util.Locale;
import lombok.Generated;

public final class ChatMessageFormatter {
   private static final String TEXT_1 = "/";
   private static final String TP = "tp";
   private static final String TPA = "tpa";
   private static final String TPAHERE = "tpahere";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private ChatMessageFormatter() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static String formatCommand(String var0) {
      if (var0 != null && var0.startsWith(TEXT_1)) {
         int var1 = var0.indexOf(32);
         String var2 = (var1 < 0 ? var0.substring(1) : var0.substring(1, var1)).toLowerCase(Locale.ROOT);
         if (!var2.equals(TP) && !var2.equals(TPA) && !var2.equals(TPAHERE)) {
            return var0;
         }

         int var3 = var1;

         while (var3 >= 0 && var3 < var0.length() && Character.isWhitespace(var0.charAt(var3))) {
            var3++;
         }

         if (var3 >= 0 && var3 < var0.length()) {
            String var4 = var0.substring(var3);
            NameAlias var5 = DimasikClient.getDimasikClient()
               .getClientManagerRegistry()
               .getFriendList()
               .stream()
               .filter(NameAlias::hasAlias)
               .filter(var1x -> startsWithCommand(var4, var1x.getText2()))
               .max(Comparator.comparingInt(var0x -> var0x.getText2().length()))
               .orElse(null);
            if (var5 == null) {
               return var0;
            }

            String var6 = var5.getText2();
            return var0.substring(0, var3) + var5.getText() + var4.substring(var6.length());
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static boolean startsWithCommand(String var0, String var1) {
      return !var0.regionMatches(true, 0, var1, 0, var1.length())
         ? false
         : var0.length() == var1.length() || Character.isWhitespace(var0.charAt(var1.length()));
   }
}
