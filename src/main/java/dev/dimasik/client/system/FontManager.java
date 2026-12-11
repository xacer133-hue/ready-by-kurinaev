package dev.dimasik.client.system;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class FontManager {
   private static final FontManager manager = new FontManager();
   private static final int TEXT_1 = 4;
   private final Map<String, SoundClip> map = new ConcurrentHashMap<>();
   private final AtomicInteger atomicInteger2 = new AtomicInteger();
   private final ExecutorService executorService = Executors.newCachedThreadPool(new FontManager.FontThreadFactory());

   private FontManager() {
   }

   public void playSound(String var1, float var2) {
      if (!(var2 <= 0.0F)) {
         SoundClip var3 = this.map.computeIfAbsent(var1, SoundClip::new);
         if (!var3.getEnabled()) {
            if (this.atomicInteger2.get() < 4) {
               this.atomicInteger2.incrementAndGet();
               this.executorService.execute(() -> {
                  try {
                     var3.play(var2);
                  } finally {
                     this.atomicInteger2.decrementAndGet();
                  }
               });
            }
         }
      }
   }

   public static FontManager getManager() {
      return manager;
   }

   private static final class FontThreadFactory implements ThreadFactory {
      public final AtomicInteger atomicInteger = new AtomicInteger();

      public FontThreadFactory() {
      }

      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, this.atomicInteger.incrementAndGet() + "");
         var2.setDaemon(true);
         var2.setPriority(1);
         return var2;
      }
   }
}
