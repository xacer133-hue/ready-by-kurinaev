package dev.dimasik.client.system;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface Configurable {
   Map<Class<? extends ClientPacket>, EventMessageHandler> map = new ConcurrentHashMap<>();

   default void dispatchEvent(String... var1) {
      EventMessageHandler var2 = map.get(this.getClass());
      if (var2 != null) {
         var2.handle(var1);
      }
   }

   static <T extends ClientPacket> void registerHandler(Class<T> var0, EventMessageHandler var1) {
      map.put(var0, var1);
   }
}
