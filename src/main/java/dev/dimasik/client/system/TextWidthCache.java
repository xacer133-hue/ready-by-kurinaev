package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public final class TextWidthCache<T> {
   private static volatile int count;
   private final int count2;
   private final LinkedHashMap<List<TextWidthCache.TextWidthKey>, T> map;
   private int count3;
   private static final float TEXT_1 = 0.75F;

   public void clear() {
      this.map.clear();
   }

   public static void increment() {
      count++;
   }

   public T getCached(Component var1, Function<Component, T> var2) {
      if (this.count3 != count) {
         this.clear();
         this.count3 = count;
      }

      ArrayList var3 = new ArrayList();
      var1.visit((var1x, var2x) -> {
         if (!var2x.isEmpty()) {
            var3.add(new TextWidthCache.TextWidthKey(var2x, var1x));
         }

         return Optional.empty();
      }, Style.EMPTY);
      if (var3.size() > 128) {
         return (T)var2.apply(var1);
      }

      List var4 = List.copyOf(var3);
      Object var5 = this.map.get(var4);
      if (var5 != null) {
         return (T)var5;
      }

      Object var6 = var2.apply(var1);
      if (this.map.size() >= this.count2) {
         this.map.remove(this.map.keySet().iterator().next());
      }

      this.map.put(var4, (T)var6);
      return (T)var6;
   }

   public TextWidthCache(int var1) {
      this.map = new LinkedHashMap<>(64, TEXT_1, true);
      this.count3 = count;
      this.count2 = Math.max(1, var1);
   }

   private record TextWidthKey(String text, Style style) {
   }
}
