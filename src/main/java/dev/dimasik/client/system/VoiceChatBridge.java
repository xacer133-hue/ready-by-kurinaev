package dev.dimasik.client.system;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class VoiceChatBridge {
   private static boolean enabled;
   private static boolean enabled2;
   private static Method method;
   private static Method method2;
   private static Method method3;
   private static Method method4;
   private static Method method5;
   private static Method method6;
   private static Method method7;
   private static Field field;
   private static Boolean booleanValue;
   private static Boolean booleanValue2;
   private static boolean enabled3;
   private static final String DE_MAXHENKEL_VOICECHAT = "de.maxhenkel.voicechat.voice.client.ClientManager";
   private static final String GETPLAYERSTATEMANAGER = "getPlayerStateManager";
   private static final String ISMUTED = "isMuted";
   private static final String SETMUTED = "setMuted";
   private static final String ISDISABLED = "isDisabled";
   private static final String SETDISABLED = "setDisabled";
   private static final String CANENABLE = "canEnable";
   private static final String GETPTTKEYHANDLER = "getPttKeyHandler";
   private static final String PTTKEYDOWN = "pttKeyDown";

   public static boolean isMuted() {
      return init() && enabled2;
   }

   private VoiceChatBridge() {
   }

   private static boolean init() {
      if (enabled) {
         return enabled2;
      }

      enabled = true;

      try {
         Class var0 = Class.forName(DE_MAXHENKEL_VOICECHAT);
         method = var0.getMethod(GETPLAYERSTATEMANAGER);
         Class var1 = method.getReturnType();
         method2 = var1.getMethod(ISMUTED);
         method3 = var1.getMethod(SETMUTED, boolean.class);
         method4 = var1.getMethod(ISDISABLED);
         method5 = var1.getMethod(SETDISABLED, boolean.class);

         try {
            method6 = var1.getMethod(CANENABLE);
         } catch (NoSuchMethodException var3) {
            method6 = null;
         }

         method7 = var0.getMethod(GETPTTKEYHANDLER);
         Class var2 = method7.getReturnType();
         field = var2.getDeclaredField(PTTKEYDOWN);
         field.setAccessible(true);
         enabled2 = true;
         return true;
      } catch (ReflectiveOperationException | LinkageError var4) {
         enabled2 = false;
         return false;
      }
   }

   private static void setEnabled(boolean var0) {
      if (field != null && method7 != null) {
         try {
            Object var1 = method7.invoke(null);
            if (var1 != null) {
               field.setBoolean(var1, var0);
            }
         } catch (ReflectiveOperationException | LinkageError var2) {
         }
      }
   }

   public static synchronized void applyState() {
      if (enabled3) {
         setEnabled(true);
      }
   }

   public static synchronized void disable() {
      enabled3 = false;
      setEnabled(false);
      if (enabled2 && booleanValue != null) {
         try {
            Object var0 = method.invoke(null);
            if (var0 != null) {
               method3.invoke(var0, booleanValue);
               if (booleanValue2 != null) {
                  method5.invoke(var0, booleanValue2);
               }
            }
         } catch (ReflectiveOperationException | LinkageError var1) {
         }

         booleanValue = null;
         booleanValue2 = null;
      } else {
         booleanValue = null;
         booleanValue2 = null;
      }
   }

   public static synchronized void update() {
      if (init() && enabled2) {
         try {
            Object var0 = method.invoke(null);
            if (var0 != null) {
               if (booleanValue == null) {
                  booleanValue = (Boolean)method2.invoke(var0);
                  booleanValue2 = (Boolean)method4.invoke(var0);
               }

               Boolean var1 = (Boolean)method4.invoke(var0);
               if (Boolean.TRUE.equals(var1)) {
                  Boolean var2 = method6 != null ? (Boolean)method6.invoke(var0) : Boolean.TRUE;
                  if (Boolean.TRUE.equals(var2)) {
                     method5.invoke(var0, false);
                  }
               }

               method3.invoke(var0, false);
            }
         } catch (ReflectiveOperationException | LinkageError var3) {
         }

         enabled3 = true;
         setEnabled(true);
      }
   }

   public static boolean getEnabled3() {
      return enabled3;
   }
}
