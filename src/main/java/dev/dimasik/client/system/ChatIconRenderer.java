package dev.dimasik.client.system;

public final class ChatIconRenderer {
   private static final String PEOPLE = "people";
   private static final String CHAT = "chat";
   private static final String COPY = "copy";
   private static final String BACK = "back";
   private static final String PERSON = "person";
   private static final String UE110 = "\ue110";
   private static final String UE111 = "\ue111";
   private static final String UE112 = "\ue112";
   private static final String UE113 = "\ue113";
   private static final String W = "W";
   private static final String PERSON2 = "person";
   private static final float TEXT_1 = -0.03076172F;
   private static final float TEXT_2 = -0.15625F;
   private static final float TEXT_3 = 0.5F;
   private static final String REPLY = "reply";
   private static final String FORWARD = "forward";
   private static final String PIN = "pin";
   private static final String EDIT = "edit";
   private static final String DELETE = "delete";
   private static final String SELECT = "select";
   private static final String CHECK = "check";
   private static final String CHECKS = "checks";
   private static final String MORE = "more";
   private static final String COMPOSE = "compose";
   private static final String SEARCH = "search";
   private static final String SEND = "send";
   private static final String DOWN = "down";
   private static final String SMILE = "smile";
   private static final String GLOBE = "globe";
   private static final String CLOSE = "close";
   private static final String UE001 = "\ue001";
   private static final float TEXT_4 = 0.06003662F;
   private static final String UE002 = "\ue002";
   private static final float TEXT_5 = 0.11183838F;
   private static final String UE003 = "\ue003";
   private static final float TEXT_6 = 0.17985685F;
   private static final String UE005 = "\ue005";
   private static final float TEXT_7 = 0.13225F;
   private static final String UE006 = "\ue006";
   private static final float TEXT_8 = 0.109375F;
   private static final String UE007 = "\ue007";
   private static final float TEXT_9 = 0.0859375F;
   private static final String UE008 = "\ue008";
   private static final float TEXT_10 = 0.17206806F;
   private static final String UE009 = "\ue009";
   private static final float TEXT_11 = -0.00771308F;
   private static final String UE00B = "\ue00b";
   private static final float TEXT_12 = 0.0859375F;
   private static final String UE00C = "\ue00c";
   private static final float TEXT_13 = 0.15971227F;
   private static final String UE00E = "\ue00e";
   private static final float TEXT_14 = 0.0850625F;
   private static final String UE00F = "\ue00f";
   private static final float TEXT_15 = 0.08376926F;
   private static final String UE010 = "\ue010";
   private static final float TEXT_16 = 0.15625F;
   private static final String UE013 = "\ue013";
   private static final float TEXT_17 = 0.046875F;
   private static final String UE014 = "\ue014";
   private static final float TEXT_18 = 0.0859375F;
   private static final String UE015 = "\ue015";
   private static final float TEXT_19 = 0.1640625F;
   private static final float TEXT_20 = 0.5F;

   private ChatIconRenderer() {
   }

   public static void drawIcon(String var0, float var1, float var2, float var3, int var4) {
      String var5 = switch (var0) {
         case PEOPLE -> UE110;
         case CHAT -> UE111;
         case COPY -> UE112;
         case BACK -> UE113;
         case PERSON -> W;
         default -> null;
      };
      if (var5 != null) {
         float var10 = var0.equals(PERSON2) ? TEXT_1 : TEXT_2;
         RenderContext.drawGradientText(Fonts.getIconFontPacket(), var5, var1 + var10 * var3, var2, var3, var4, 0.0F, TEXT_3, 1.0F);
      } else {
         ChatIconRenderer.ChatIconSpan var9 = switch (var0) {
            case REPLY -> new ChatIconRenderer.ChatIconSpan(UE001, TEXT_4);
            case FORWARD -> new ChatIconRenderer.ChatIconSpan(UE002, TEXT_5);
            case PIN -> new ChatIconRenderer.ChatIconSpan(UE003, TEXT_6);
            case EDIT -> new ChatIconRenderer.ChatIconSpan(UE005, TEXT_7);
            case DELETE -> new ChatIconRenderer.ChatIconSpan(UE006, TEXT_8);
            case SELECT -> new ChatIconRenderer.ChatIconSpan(UE007, TEXT_9);
            case CHECK -> new ChatIconRenderer.ChatIconSpan(UE008, TEXT_10);
            case CHECKS -> new ChatIconRenderer.ChatIconSpan(UE009, TEXT_11);
            case MORE -> new ChatIconRenderer.ChatIconSpan(UE00B, TEXT_12);
            case COMPOSE -> new ChatIconRenderer.ChatIconSpan(UE00C, TEXT_13);
            case SEARCH -> new ChatIconRenderer.ChatIconSpan(UE00E, TEXT_14);
            case SEND -> new ChatIconRenderer.ChatIconSpan(UE00F, TEXT_15);
            case DOWN -> new ChatIconRenderer.ChatIconSpan(UE010, TEXT_16);
            case SMILE -> new ChatIconRenderer.ChatIconSpan(UE013, TEXT_17);
            case GLOBE -> new ChatIconRenderer.ChatIconSpan(UE014, TEXT_18);
            case CLOSE -> new ChatIconRenderer.ChatIconSpan(UE015, TEXT_19);
            default -> throw new IllegalArgumentException(var0 + "");
         };
         RenderContext.drawGradientText(Fonts.getIconFont(), var9.text, var1 + var9.left * var3, var2, var3, var4, 0.0F, TEXT_20, 1.0F);
      }
   }

   private record ChatIconSpan(String text, float left) {
   }
}
