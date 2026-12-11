package dev.dimasik.client.system;

import net.fabricmc.loader.api.FabricLoader;

public final class VoiceChatState {
   private static volatile boolean enabled;
   private static volatile boolean enabled2;
   private static volatile boolean enabled3;
   private static final String VOICECHAT = "voicechat";
   private static final String VOICECHAT_API = "voicechat_api";

   public static boolean getEnabled3() {
      return enabled3;
   }

   private VoiceChatState() {
   }

   public static boolean getEnabled2() {
      return enabled2;
   }

   public static void setEnabled9(boolean var0) {
      enabled = var0;
      if (!var0) {
         enabled2 = false;
         enabled3 = false;
      }
   }

   public static void setEnabled(boolean var0) {
      enabled3 = var0;
   }

   public static boolean isVoiceChatLoaded() {
      FabricLoader var0 = FabricLoader.getInstance();
      return var0.isModLoaded(VOICECHAT) && var0.isModLoaded(VOICECHAT_API);
   }

   public static boolean isSpeaking() {
      return isVoiceChatLoaded() && enabled && enabled2 && !enabled3;
   }

   public static boolean getEnabled() {
      return enabled;
   }

   public static void setEnabled8(boolean var0) {
      enabled2 = var0;
      if (!var0) {
         enabled3 = false;
      }
   }
}
