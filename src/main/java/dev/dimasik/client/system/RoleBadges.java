package dev.dimasik.client.system;

import java.util.Locale;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;

public final class RoleBadges {
   private static final String TEXT_1 = "ꔂ";
   private static final String TEXT_2 = "ꔃ";
   private static final String TEXT_3 = "ꔆ";
   private static final String TEXT_4 = "ꔇ";
   private static final Set<String> textSet = Set.of(
      RoleBadges.ADMIN6, RoleBadges.BETA6, RoleBadges.YOUTUBE5, RoleBadges.DEFAULT4
   );
   private static final FontDescription fontDescription = new Resource(Identifier.fromNamespaceAndPath(RoleBadges.DIMASIK, RoleBadges.ROLES));
   private static final Style style = Style.EMPTY.withFont(fontDescription).withColor(RoleBadges.TEXT_22).withBold(false);
   private static final Style style2 = Style.EMPTY.withColor(RoleBadges.TEXT_23).withBold(false);
   private static final String ADMIN = "ADMIN";
   private static final String BETA = "BETA";
   private static final String YOUTUBE = "YOUTUBE";
   private static final String ADMIN2 = "ADMIN";
   private static final String BETA2 = "BETA";
   private static final String MEDIA = "MEDIA";
   private static final String USER = "USER";
   private static final String DEFAULT = "DEFAULT";
   private static final String ADMIN3 = "ADMIN";
   private static final String BETA3 = "BETA";
   private static final String YOUTUBE2 = "YOUTUBE";
   private static final String TEXT_5 = "ꔂ";
   private static final String TEXT_6 = "ꔃ";
   private static final String TEXT_7 = "ꔆ";
   private static final String TEXT_8 = "ꔇ";
   private static final String TEXT_9 = "ꔂ";
   private static final String TEXT_10 = "ꔃ";
   private static final String TEXT_11 = "ꔆ";
   private static final String TEXT_12 = "ꔇ";
   private static final String TEXT_13 = " ";
   private static final String TEXT_14 = "ꔂ";
   private static final String TEXT_15 = "ꔂ";
   private static final String TEXT_16 = "ꔃ";
   private static final String TEXT_17 = "ꔃ";
   private static final String TEXT_18 = "ꔆ";
   private static final String TEXT_19 = "ꔆ";
   private static final String TEXT_20 = "ꔇ";
   private static final String TEXT_21 = "ꔇ";
   private static final String DEFAULT2 = "DEFAULT";
   private static final String ADMIN4 = "ADMIN";
   private static final String ADMINISTRATOR = "ADMINISTRATOR";
   private static final String BETA4 = "BETA";
   private static final String YOUTUBE3 = "YOUTUBE";
   private static final String MEDIA2 = "MEDIA";
   private static final String YOUTUBER = "YOUTUBER";
   private static final String ADMIN5 = "ADMIN";
   private static final String BETA5 = "BETA";
   private static final String YOUTUBE4 = "YOUTUBE";
   private static final String DEFAULT3 = "DEFAULT";
   private static final String ADMIN6 = "ADMIN";
   private static final String BETA6 = "BETA";
   private static final String YOUTUBE5 = "YOUTUBE";
   private static final String DEFAULT4 = "DEFAULT";
   private static final String DIMASIK = "dimasik";
   private static final String ROLES = "roles";
   private static final int TEXT_22 = 16777215;
   private static final int TEXT_23 = 13158600;

   private RoleBadges() {
   }

   public static String getCredits() {
      return "ready by kurinaev";
   }

   private static Component buildBadge(String var0, String var1) {
      MutableComponent var2 = Component.empty();
      if (!var0.isEmpty()) {
         var2.append(Component.literal(var0).setStyle(style));
         var2.append(TEXT_13);
      }

      return var2.append(Component.literal(var1).setStyle(style2));
   }

   private static String getBadge(String var0) {
      if (var0.startsWith(TEXT_14)) {
         return TEXT_15;
      } else if (var0.startsWith(TEXT_16)) {
         return TEXT_17;
      } else if (var0.startsWith(TEXT_18)) {
         return TEXT_19;
      } else {
         return var0.startsWith(TEXT_20) ? TEXT_21 : "";
      }
   }

   public static boolean hasBadge(String var0) {
      return var0 == null || textSet.contains(var0.trim().toUpperCase(Locale.ROOT));
   }

   public static Component formatMessage2(PartyMessage var0) {
      return buildBadge(getBadgeText(var0.role()), var0.member() + var0.text());
   }

   public static boolean isEnabled() {
      return false;
   }

   public static String getBadgeText(String var0) {
      if (var0 != null && !var0.isBlank()) {
         return switch (normalizeRole(var0)) {
            case ADMIN3 -> TEXT_5;
            case BETA3 -> TEXT_6;
            case YOUTUBE2 -> TEXT_7;
            default -> TEXT_8;
         };
      } else {
         return "";
      }
   }

   public static String formatMessage(PartyMessage var0) {
      String var1 = getBadgeText(var0.role());
      return (var1.isEmpty() ? "" : var1 + "") + var0.member() + var0.text();
   }

   public static Component formatWithBadge(String var0, String var1) {
      String var2 = var1 == null ? "" : var1;
      String var3 = getBadge(var2);
      if (!var3.isEmpty()) {
         var2 = var2.substring(var3.length()).stripLeading();
      }

      return buildBadge(var3, var0 + var2);
   }

   public static String applyPrefix(String var0) {
      String var1 = var0 == null ? "" : var0;
      return !var1.startsWith(TEXT_9) && !var1.startsWith(TEXT_10) && !var1.startsWith(TEXT_11) && !var1.startsWith(TEXT_12) ? getBadgeText(getCredits()) + var1 : var1;
   }

   public static String formatName(String var0, String var1) {
      String var2 = var1 == null ? "" : var1;
      String var3 = getBadge(var2);
      if (!var3.isEmpty()) {
         var2 = var2.substring(var3.length()).stripLeading();
      }

      return (var3.isEmpty() ? "" : var3 + "") + var0 + var2;
   }

   public static String getRoleName(String var0) {
      return switch (normalizeRole(var0)) {
         case ADMIN -> ADMIN2;
         case BETA -> BETA2;
         case YOUTUBE -> MEDIA;
         default -> USER;
      };
   }

   private static String normalizeRole(String var0) {
      String var1 = var0 == null ? DEFAULT2 : var0.trim().toUpperCase(Locale.ROOT);

      return switch (var1) {
         case ADMIN4, ADMINISTRATOR -> ADMIN5;
         case BETA4 -> BETA5;
         case YOUTUBE3, MEDIA2, YOUTUBER -> YOUTUBE4;
         default -> DEFAULT3;
      };
   }
}
