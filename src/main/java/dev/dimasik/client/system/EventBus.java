package dev.dimasik.client.system;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class EventBus {
   private final ConcurrentHashMap<Type, CopyOnWriteArrayList<EventListener<?>>> map = new ConcurrentHashMap<>();
   private final Map<Class<?>, Field[]> map2 = new HashMap<>();
   private final Comparator<EventListener<?>> comparator = Comparator.<EventListener<?>>comparingInt(var0 -> var0.getDefaultPitch()).reversed();
   private final BiConsumer<List<EventListener<?>>, Comparator<EventListener<?>>> consumer = List::sort;
   private final Consumer<Throwable> consumer2 = Throwable::printStackTrace;

   public <T extends EventMarker> void post(T var1) {
      Class var2 = var1.getClass();
      CopyOnWriteArrayList var3 = this.map.get(var2);
      if (var3 != null) {
         for (EventListener var5 : (Iterable<EventListener>) (Iterable) var3) {
            try {
               EventListener var6 = var5;
               var6.onAimTarget(var1);
            } catch (Throwable var7) {
               this.consumer2.accept(var7);
            }
         }
      }
   }

   private Field[] getDeclaredFields(Class<?> var1) {
      return this.map2.computeIfAbsent(var1, Class::getDeclaredFields);
   }

   private void register(Object var1, BiConsumer<Type, EventListener<?>> var2) {
      Class var3 = var1.getClass();

      for (Field var7 : this.getDeclaredFields(var3)) {
         if (var7.getType() == EventListener.class) {
            EventListener var8 = this.getListener(var1, var7);
            Type var9 = ((ParameterizedType)var7.getGenericType()).getActualTypeArguments()[0];
            var2.accept(var9, var8);
         }
      }
   }

   private EventListener<?> getListener(Object var1, Field var2) {
      boolean var3 = var2.canAccess(var1);
      var2.setAccessible(true);
      EventListener var4 = null;

      try {
         var4 = (EventListener)var2.get(var1);
      } catch (IllegalAccessException var9) {
         var9.printStackTrace();
      } finally {
         var2.setAccessible(var3);
      }

      return var4;
   }

   public void registerListener(Object var1) {
      this.register(var1, (var1x, var2) -> {
         this.map.computeIfAbsent(var1x, var0 -> new CopyOnWriteArrayList<>()).add(var2);
         this.consumer.accept(this.map.get(var1x), this.comparator);
      });
   }

   public void unregister(Object var1) {
      this.register(var1, (var1x, var2) -> {
         CopyOnWriteArrayList var3 = this.map.get(var1x);
         if (var3 != null) {
            var3.remove(var2);
            if (var3.isEmpty()) {
               this.map.remove(var1x);
            }
         }
      });
   }
}
