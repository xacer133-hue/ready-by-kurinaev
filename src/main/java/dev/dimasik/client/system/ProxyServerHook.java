package dev.dimasik.client.system;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import dev.dimasik.client.DimasikClient;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;

public final class ProxyServerHook {
   private static final String RU_FIW_PROXYSERVER = "ru.fiw.proxyserver.ProxyServer";
   private static final String RU_FIW_PROXYSERVER2 = "ru.fiw.proxyserver.GuiProxy";
   private static final String COM_VIAVERSION_VIAFABRICPLUS = "com.viaversion.viafabricplus.screen.impl.ProtocolSelectionScreen";
   private static Field field;
   private static Field field2;
   private static Method method;
   private static boolean enabled;
   private static final String RU_FIW_PROXYSERVER3 = "ru.fiw.proxyserver.ProxyServer";
   private static final String PROXYMENUBUTTON = "proxyMenuButton";
   private static final String PROXYENABLED = "proxyEnabled";
   private static final String GETLASTUSEDPROXYIP = "getLastUsedProxyIp";
   private static final String PROXY_NONE = "Proxy: none";
   private static final String VIA = "Via";
   private static final String PROKSI = "Прокси";
   private static final String NONE = "none";
   private static final String NULL = "null";
   private static final String PROKSI_OFF = "Прокси: выкл";
   private static final String PROKSI2 = "Прокси";
   private static final String COM_VIAVERSION_VIAFABRICPLUS2 = "com.viaversion.viafabricplus.screen.impl.ProtocolSelectionScreen";
   private static final String INSTANCE = "INSTANCE";
   private static final String OPEN = "open";
   private static final String PREVSCREEN = "prevScreen";
   private static final String RU_FIW_PROXYSERVER4 = "ru.fiw.proxyserver.GuiProxy";

   public static boolean getEnabled() {
      return enabled;
   }

   public static void updateState() {
      try {
         if (field == null) {
            Class var0 = Class.forName(RU_FIW_PROXYSERVER3);
            field = var0.getField(PROXYMENUBUTTON);
            field2 = var0.getField(PROXYENABLED);
            method = var0.getMethod(GETLASTUSEDPROXYIP);
            enabled = true;
         }

         if (field.get(null) == null) {
            field.set(null, Button.builder(Component.literal(PROXY_NONE), var0x -> {}).bounds(0, 0, 120, 20).build());
         }
      } catch (Throwable var1) {
         enabled = false;
      }
   }

   public static String getProxy() {
      updateState();
      if (!enabled) {
         return PROKSI;
      }

      try {
         boolean var0 = field2.getBoolean(null);
         String var1 = String.valueOf(method.invoke(null));
         return var0 && !var1.isBlank() && !NONE.equalsIgnoreCase(var1) && !NULL.equalsIgnoreCase(var1) ? var1 + "" : PROKSI_OFF;
      } catch (Throwable var2) {
         return PROKSI2;
      }
   }

   private ProxyServerHook() {
   }

   public static String getProtocolName() {
      try {
         ProtocolVersion var0 = ProtocolVersionResolver.getTargetVersion();
         if (var0 != null && var0.getName() != null && !var0.getName().isBlank()) {
            return var0.getName();
         }
      } catch (Throwable var1) {
      }

      return VIA;
   }

   public static boolean isProxyScreen(Screen var0) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getViaFabricPlusDetector().getEnabled()) {
         try {
            Class var1 = Class.forName(COM_VIAVERSION_VIAFABRICPLUS2);
            Object var2 = var1.getField(INSTANCE).get(null);
            Method var3 = findMethod(var1, OPEN, Screen.class);
            if (var3 != null) {
               var3.setAccessible(true);
               var3.invoke(var2, var0);
               return true;
            }

            Field var4 = findField(var1, PREVSCREEN);
            if (var4 != null) {
               var4.setAccessible(true);
               var4.set(var2, var0);
            }

            Minecraft.getInstance().gui.setScreen((Screen)var2);
            return true;
         } catch (Throwable var5) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static Screen createScreen(Class<?> var0, Screen var1) {
      try {
         Constructor var5 = var0.getConstructor(Screen.class);
         return (Screen)var5.newInstance(var1);
      } catch (Throwable var4) {
         try {
            Constructor var2 = var0.getConstructor(JoinMultiplayerScreen.class);
            return (Screen)var2.newInstance(new JoinMultiplayerScreen(var1));
         } catch (Throwable var3) {
            return null;
         }
      }
   }

   private static Method findMethod(Class<?> var0, String var1, Class<?>... var2) {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         try {
            return var3.getDeclaredMethod(var1, var2);
         } catch (NoSuchMethodException var5) {
         }
      }

      return null;
   }

   public static void install() {
      updateState();
   }

   public static boolean openProxyScreen(Screen var0) {
      updateState();

      try {
         Class var1 = Class.forName(RU_FIW_PROXYSERVER4);
         Screen var2 = createScreen(var1, var0);
         if (var2 == null) {
            return false;
         }

         Minecraft.getInstance().gui.setScreen(var2);
         return true;
      } catch (Throwable var3) {
         return false;
      }
   }

   private static Field findField(Class<?> var0, String var1) {
      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            return var2.getDeclaredField(var1);
         } catch (NoSuchFieldException var4) {
         }
      }

      return null;
   }
}
