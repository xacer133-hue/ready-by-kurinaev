package dev.dimasik.client.system;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilUserApiService;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.util.Util;

public final class BlockListCache {
   private static final long time = TimeUnit.MINUTES.toNanos(BlockListCache.TEXT_1);
   private static final Field field = findBlockListField();
   private final UserApiService userApiService;
   private volatile Set<?> itemSet = Set.of();
   private long time2;
   private static final String CANNOT_READ_CACHED = "Cannot read the cached player block list";
   private static final String BLOCKLIST = "blockList";
   private static final long TEXT_1 = 2L;

   public static boolean isYggdrasil(UserApiService var0) {
      return field != null && var0 instanceof YggdrasilUserApiService;
   }

   private static Field findBlockListField() {
      try {
         Field var0 = YggdrasilUserApiService.class.getDeclaredField(BLOCKLIST);
         return var0.trySetAccessible() ? var0 : null;
      } catch (NoSuchFieldException | SecurityException var1) {
         return null;
      }
   }

   public boolean contains(UUID var1) {
      return var1 != null && (var1.getMostSignificantBits() != 0L || var1.getLeastSignificantBits() != 0L) && this.itemSet.contains(var1);
   }

   public CompletableFuture<?> thenRefresh(CompletableFuture<?> var1) {
      this.time2 = System.nanoTime() + time;
      return var1.handleAsync((var1x, var2) -> {
         this.refresh();
         return null;
      }, Util.nonCriticalIoPool());
   }

   private void refresh() {
      try {
         if (field.get(this.userApiService) instanceof Set var2) {
            this.itemSet = Set.copyOf(var2);
         }
      } catch (IllegalAccessException var3) {
         throw new IllegalStateException(CANNOT_READ_CACHED, var3);
      }
   }

   public CompletableFuture<?> refreshAsync(CompletableFuture<?> var1) {
      if (var1.isDone() && System.nanoTime() - this.time2 >= 0L) {
         this.time2 = System.nanoTime() + time;
         return var1.handleAsync((var1x, var2) -> {
            this.userApiService.refreshBlockList();
            this.refresh();
            return null;
         }, Util.nonCriticalIoPool());
      } else {
         return var1;
      }
   }

   public BlockListCache(UserApiService var1) {
      this.userApiService = var1;
   }
}
