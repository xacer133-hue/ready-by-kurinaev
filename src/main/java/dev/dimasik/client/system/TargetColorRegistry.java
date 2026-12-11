package dev.dimasik.client.system;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.resources.Identifier;

public final class TargetColorRegistry {
   private final CopyOnWriteArrayList<TargetColorRegistry.TargetColor> targetColorList = new CopyOnWriteArrayList<>();
   private final AtomicInteger atomicInteger = new AtomicInteger();
   private static final int TEXT_1 = 16777215;
   private static final int TEXT_2 = 16777215;
   private static final String TEXT_3 = ":";

   public void setColors(Collection<TargetColorRegistry.TargetColor> var1) {
      this.targetColorList.clear();
      if (var1 != null) {
         for (TargetColorRegistry.TargetColor var3 : var1) {
            if (var3 != null) {
               String var4 = normalizeIdentifier(var3.target());
               if (var4 != null) {
                  this.targetColorList.removeIf(var1x -> var1x.target().equalsIgnoreCase(var4));
                  this.targetColorList.add(new TargetColorRegistry.TargetColor(var4, var3.color() & TEXT_2));
               }
            }
         }
      }

      this.atomicInteger.incrementAndGet();
   }

   public boolean addTargetColor(String var1, int var2) {
      String var3 = normalizeIdentifier(var1);
      if (var3 == null) {
         return false;
      }

      this.targetColorList.removeIf(var1x -> var1x.target().equalsIgnoreCase(var3));
      this.targetColorList.add(new TargetColorRegistry.TargetColor(var3, var2 & TEXT_1));
      this.atomicInteger.incrementAndGet();
      return true;
   }

   public int getIndex() {
      return this.atomicInteger.get();
   }

   public List<TargetColorRegistry.TargetColor> getColors() {
      return List.copyOf(this.targetColorList);
   }

   public int clearColors() {
      int var1 = this.targetColorList.size();
      if (var1 == 0) {
         return 0;
      }

      this.targetColorList.clear();
      this.atomicInteger.incrementAndGet();
      return var1;
   }

   public boolean removeTarget(String var1) {
      String var2 = normalizeIdentifier(var1);
      if (var2 == null) {
         return false;
      }

      boolean var3 = this.targetColorList.removeIf(var1x -> var1x.target().equalsIgnoreCase(var2));
      if (var3) {
         this.atomicInteger.incrementAndGet();
      }

      return var3;
   }

   public static String normalizeIdentifier(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         if (!var1.contains(TEXT_3)) {
            var1 = var1 + "";
         }

         Identifier var2 = Identifier.tryParse(var1);
         return var2 == null ? null : var2.toString();
      } else {
         return null;
      }
   }

   public record TargetColor(String target, int color) {
   }
}
