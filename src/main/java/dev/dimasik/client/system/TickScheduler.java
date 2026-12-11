package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;

public class TickScheduler {
   private long time;
   private int count;
   private final boolean enabled;
   private int count2 = 0;
   private long time2 = 0L;
   private static final long TEXT_1 = 1000000000L;

   public void schedule(int var1, ActionCallback... var2) {
      if (this.count2 != var1) {
         this.time2 = TEXT_1 / var1;
         this.count2 = var1;
      }

      long var3 = Util.getNanos();
      long var5 = var3 - this.time;
      this.count = this.count + (int)(var5 / this.time2);
      this.time = this.time + this.count * this.time2;

      for (this.count = Math.min(this.count, this.enabled ? Math.min(this.count2, Minecraft.getInstance().getFps()) : this.count2);
         this.count > 0;
         this.count--
      ) {
         for (ActionCallback var10 : var2) {
            var10.run();
         }
      }
   }

   public TickScheduler(boolean var1) {
      this.time = Util.getNanos();
      this.enabled = var1;
      this.count = 0;
   }
}
