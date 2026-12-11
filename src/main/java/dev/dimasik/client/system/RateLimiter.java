package dev.dimasik.client.system;

public final class RateLimiter {
   private static final long TEXT_1 = 1000000000L;
   private long time;
   private int count;
   private int count2;
   private boolean enabled = true;
   private static final long TEXT_2 = 1000000000L;
   private static final double amount = 1.0E9;

   public int getCount2() {
      return this.count2;
   }

   public boolean check(long var1, int var3) {
      if (this.time == 0L) {
         this.time = var1;
      }

      this.count++;
      long var4 = var1 - this.time;
      if (var4 >= TEXT_2) {
         this.count2 = (int)Math.round(this.count * amount / var4);
         this.enabled = this.count2 >= var3;
         this.time = var1;
         this.count = 0;
      }

      return this.enabled;
   }

   public void reset() {
      this.time = 0L;
      this.count = this.count2 = 0;
      this.enabled = true;
   }
}
