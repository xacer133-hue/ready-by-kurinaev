package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public class FriendList extends CopyOnWriteArrayList<NameAlias> {
   private final AtomicInteger atomicInteger = new AtomicInteger();

   @Override
   public boolean removeIf(Predicate<? super NameAlias> var1) {
      boolean var2 = super.removeIf(var1);
      if (var2) {
         this.atomicInteger.incrementAndGet();
      }

      return var2;
   }

   public Optional<NameAlias> findByName(String var1) {
      return this.stream().filter(var1x -> var1x.getText().equalsIgnoreCase(var1)).findFirst();
   }

   public boolean addFriend(NameAlias var1) {
      boolean var2 = super.add(var1);
      if (var2) {
         this.atomicInteger.incrementAndGet();
      }

      return var2;
   }

   public int getCount() {
      return this.atomicInteger.get();
   }

   public void addAlias(String var1, String var2) {
      this.removeIf(var1x -> var1x.getText().equalsIgnoreCase(var1));
      this.addFriend(new NameAlias(var1, var2));
   }

   @Override
   public boolean remove(Object var1) {
      boolean var2 = super.remove(var1);
      if (var2) {
         this.atomicInteger.incrementAndGet();
      }

      return var2;
   }

   @Override
   public boolean addAll(Collection<? extends NameAlias> var1) {
      boolean var2 = super.addAll(var1);
      if (var2) {
         this.atomicInteger.incrementAndGet();
      }

      return var2;
   }

   public List<String> getNames() {
      ArrayList var1 = new ArrayList();

      for (NameAlias var3 : this) {
         var1.add(var3.getText());
      }

      return var1;
   }

   @Override
   public void clear() {
      if (!this.isEmpty()) {
         super.clear();
         this.atomicInteger.incrementAndGet();
      }
   }

   public boolean isFriend(String var1) {
      return this.findByName(var1).isPresent();
   }
}
