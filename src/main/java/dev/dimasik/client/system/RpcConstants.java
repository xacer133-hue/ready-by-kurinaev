package dev.dimasik.client.system;

import java.util.List;

public final class RpcConstants {
   public static int count = -1;
   public static String text = "ready by kurinaev";
   public static String text2 = "ready by kurinaev";
   public static final long TEXT_1 = 1521827847151554590L;
   public static final String text3 = text2 + "";
   public static final String BUILD_FABRIC_26 = "Build: Fabric 26.2";
   public static final String HTTPS_S13_GIFYU = "https://s13.gifyu.com/images/b7MT8.gif";
   public static final String text4 = text + count;
   public static final String TEXT_2 = "";
   public static final String TEXT_3 = "";
   public static final boolean TRUE = true;
   public static final boolean TRUE2 = true;
   public static final long TEXT_4 = 15000L;
   public static final long TEXT_5 = 10000L;
   public static final List<LinkEntry> linkEntryList = List.of(
      new LinkEntry(RpcConstants.DISCORD, RpcConstants.HTTPS_DISCORD_GG),
      new LinkEntry(RpcConstants.WEBSITE, RpcConstants.HTTPS_DIMASCLIENT_FUN)
   );
   public static final ServerProfile serverProfile = new ServerProfile(
      RpcConstants.TEXT_6,
      text3,
      RpcConstants.BUILD_FABRIC_262,
      RpcConstants.HTTPS_S13_GIFYU2,
      text4,
      "",
      "",
      true,
      true,
      RpcConstants.TEXT_7,
      RpcConstants.TEXT_8,
      linkEntryList
   );
   private static final String DISCORD = "Discord";
   private static final String HTTPS_DISCORD_GG = "https://discord.gg/dimasikclient";
   private static final String WEBSITE = "Website";
   private static final String HTTPS_DIMASCLIENT_FUN = "https://dimasclient.fun";
   private static final long TEXT_6 = 1521827847151554590L;
   private static final String BUILD_FABRIC_262 = "Build: Fabric 26.2";
   private static final String HTTPS_S13_GIFYU2 = "https://s13.gifyu.com/images/b7MT8.gif";
   private static final long TEXT_7 = 15000L;
   private static final long TEXT_8 = 10000L;

   private RpcConstants() {
   }

   static {
      Object var10000 = null;
      var10000 = null;
      var10000 = null;
      var10000 = null;
      var10000 = null;
      var10000 = null;
   }
}
