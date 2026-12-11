package dev.dimasik.client.system;

public final class Fonts {
   public static OutgoingPacket getIconFont2() {
      return Fonts.IconFontFace.outgoingPacket5;
   }

   public static OutgoingPacket getMediumFontPacket() {
      return Fonts.MediumFontEntry.outgoingPacket2;
   }

   public static OutgoingPacket getMainMenuFontPacket() {
      return Fonts.MainMenuFontHolder.outgoingPacket3;
   }

   public static OutgoingPacket getRegularFont() {
      return Fonts.RegularFontEntry.outgoingPacket;
   }

   public static OutgoingPacket getIconFontPacket() {
      return Fonts.IconFont.outgoingPacket4;
   }

   private Fonts() {
   }

   public static OutgoingPacket getIconFont() {
      return Fonts.MessengerIconFont.outgoingPacket6;
   }

   private static final class MainMenuFontHolder {
      public static final OutgoingPacket outgoingPacket3 = new OutgoingPacket(Fonts.MainMenuFontHolder.MAINMENU_INTER);
      public static final String MAINMENU_INTER = "mainmenu_inter";

      public MainMenuFontHolder() {
      }
   }

   private static final class RegularFontEntry {
      public static final OutgoingPacket outgoingPacket = new OutgoingPacket(Fonts.RegularFontEntry.REGULAR);
      public static final String REGULAR = "regular";

      public RegularFontEntry() {
      }
   }

   private static final class MediumFontEntry {
      public static final OutgoingPacket outgoingPacket2 = new OutgoingPacket(Fonts.MediumFontEntry.MEDIUM);
      public static final String MEDIUM = "medium";

      public MediumFontEntry() {
      }
   }

   private static final class IconFont {
      public static final OutgoingPacket outgoingPacket4 = new OutgoingPacket(Fonts.IconFont.ICONS);
      public static final String ICONS = "icons";

      public IconFont() {
      }
   }

   private static final class IconFontFace {
      public static final OutgoingPacket outgoingPacket5 = new OutgoingPacket(Fonts.IconFontFace.MAINMENU_ICONS);
      public static final String MAINMENU_ICONS = "mainmenu_icons";

      public IconFontFace() {
      }
   }

   private static final class MessengerIconFont {
      public static final OutgoingPacket outgoingPacket6 = new OutgoingPacket(Fonts.MessengerIconFont.MESSENGER_ICONS);
      public static final String MESSENGER_ICONS = "messenger_icons";

      public MessengerIconFont() {
      }
   }
}
