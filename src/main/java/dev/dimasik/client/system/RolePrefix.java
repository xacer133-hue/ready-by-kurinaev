package dev.dimasik.client.system;

import java.util.Locale;

public class RolePrefix {
   private static final String OWNER = "owner";
   private static final String ADMIN = "admin";
   private static final String ADMIN2 = "админ";
   private static final String CURATOR = "curator";
   private static final String KURATOR = "куратор";
   private static final String MODER = "moder";
   private static final String MODER2 = "модер";
   private static final String HELPER = "helper";
   private static final String KHELPER = "хелпер";
   private static final String SUPPORT = "support";
   private static final String PODDERZHKA = "поддержка";
   private static final String STAFF = "staff";
   private static final String SOTRUDNIK = "сотрудник";
   private static final String STAZHER = "стажер";
   private static final String STAZHER2 = "стажёр";

   public static int getRoleLevel(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         String var1 = var0.toLowerCase(Locale.ROOT);
         if (var1.contains(OWNER)) {
            return 10;
         } else if (var1.contains(ADMIN) || var1.contains(ADMIN2)) {
            return 9;
         } else if (var1.contains(CURATOR) || var1.contains(KURATOR)) {
            return 8;
         } else if (var1.contains(MODER) || var1.contains(MODER2)) {
            return 7;
         } else if (var1.contains(HELPER) || var1.contains(KHELPER)) {
            return 6;
         } else if (var1.contains(SUPPORT) || var1.contains(PODDERZHKA)) {
            return 5;
         } else if (var1.contains(STAFF) || var1.contains(SOTRUDNIK)) {
            return 4;
         } else {
            return !var1.contains(STAZHER) && !var1.contains(STAZHER2) ? 0 : 3;
         }
      }
   }

   public static String trimToWidth(OutgoingPacket var0, String var1, float var2, int var3) {
      int var4 = 0;

      while (var4 < var1.length()) {
         int var5 = var1.offsetByCodePoints(var4, 1);
         if (var0.getBitmapFont().getTextWidth(var1.substring(0, var5), var3, 0.0F) > var2) {
            break;
         }

         var4 = var5;
      }

      return var1.substring(0, var4);
   }

   public static boolean isValidName(String var0) {
      return var0 != null && NameValidator.getPattern2().matcher(var0.toLowerCase(Locale.ROOT)).matches();
   }
}
