package dev.dimasik.client.system;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public final class VoiceChatPlayerResolver {
   private static Method method;
   private static Method method2;
   private static Method method3;
   private static Method method4;
   private static boolean enabled;
   private static final String DE_MAXHENKEL_VOICECHAT = "de.maxhenkel.voicechat.voice.client.ClientManager";
   private static final String DE_MAXHENKEL_VOICECHAT2 = "de.maxhenkel.voicechat.voice.common.PlayerState";
   private static final String GETPLAYERSTATEMANAGER = "getPlayerStateManager";
   private static final String GETPLAYERSTATES = "getPlayerStates";
   private static final String GETUUID = "getUuid";
   private static final String GETNAME = "getName";

   public static List<VoiceChatPlayerResolver.VoicePlayerInfo> getPlayers() {
      if (!init()) {
         return List.of();
      }

      try {
         Object var0 = method.invoke(null);
         if (var0 == null) {
            return List.of();
         }

         if (method2.invoke(var0, false) instanceof Collection var2) {
            ArrayList var3 = new ArrayList(var2.size());

            for (Object var5 : var2) {
               UUID var6 = (UUID)method3.invoke(var5);
               String var7 = (String)method4.invoke(var5);
               if (var6 != null && var7 != null && !var7.isBlank()) {
                  var3.add(new VoiceChatPlayerResolver.VoicePlayerInfo(var6, var7));
               }
            }

            return var3;
         } else {
            return List.of();
         }
      } catch (ReflectiveOperationException | LinkageError var8) {
         return List.of();
      }
   }

   private VoiceChatPlayerResolver() {
   }

   private static boolean init() {
      if (enabled) {
         return method != null;
      }

      enabled = true;

      try {
         Class var0 = Class.forName(DE_MAXHENKEL_VOICECHAT);
         Class var1 = Class.forName(DE_MAXHENKEL_VOICECHAT2);
         method = var0.getMethod(GETPLAYERSTATEMANAGER);
         method2 = method.getReturnType().getMethod(GETPLAYERSTATES, boolean.class);
         method3 = var1.getMethod(GETUUID);
         method4 = var1.getMethod(GETNAME);
         return true;
      } catch (ReflectiveOperationException | LinkageError var2) {
         method = null;
         return false;
      }
   }

   public record VoicePlayerInfo(UUID uuid, String name) {
   }
}
