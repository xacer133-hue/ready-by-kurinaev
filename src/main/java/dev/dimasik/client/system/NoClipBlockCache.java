package dev.dimasik.client.system;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;

public final class NoClipBlockCache {
   public static final Set<BlockPos> blockPosSet = ConcurrentHashMap.newKeySet();

   public static boolean contains(BlockPos var0) {
      return var0 != null && blockPosSet.contains(var0);
   }

   private NoClipBlockCache() {
   }
}
