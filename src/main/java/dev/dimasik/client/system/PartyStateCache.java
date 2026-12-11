package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class PartyStateCache {
   public static final long TEXT_1 = 3500000000L;
   private final Map<UUID, PartyStateCache.CachedPartyMessage> map = new HashMap<>();
   private final Map<UUID, Long> map2 = new HashMap<>();
   private static final long TEXT_2 = 30000000000L;
   private static final long TEXT_3 = 3500000000L;
   private static final long TEXT_4 = 30000000000L;

   public boolean acceptMessage(UUID var1, EmoteData var2, long var3) {
      if (var2.valid() && !this.map2.containsKey(var2.session())) {
         PartyStateCache.CachedPartyMessage var5 = this.map.get(var1);
         if (var5 != null) {
            if (var5.message.session().equals(var2.session())) {
               if (var2.sequence() <= var5.message.sequence()) {
                  return false;
               }
            } else {
               if (this.map2.size() >= 512) {
                  return false;
               }

               this.map2.put(var5.message.session(), var3 + TEXT_2);
            }
         } else if (this.map.size() >= 256) {
            return false;
         }

         this.map.put(var1, new PartyStateCache.CachedPartyMessage(var2, var3));
         return true;
      } else {
         return false;
      }
   }

   public EmoteData getRecentMessage(UUID var1, long var2) {
      PartyStateCache.CachedPartyMessage var4 = this.map.get(var1);
      return var4 != null && var2 - var4.received < TEXT_3 && var4.message.state() != EmoteData.EmoteCommand.CLEAR ? var4.message : null;
   }

   public void clear() {
      this.map.clear();
      this.map2.clear();
   }

   public void prune(long var1) {
      this.map.values().removeIf(var2 -> var1 - var2.received >= TEXT_4);
      this.map2.values().removeIf(var2 -> var1 >= var2);
   }

   private record CachedPartyMessage(EmoteData message, long received) {
   }
}
