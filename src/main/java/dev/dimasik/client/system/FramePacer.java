package dev.dimasik.client.system;

public final class FramePacer {
   private static final long TEXT_1 = 500000L;
   private static final long TEXT_2 = 100000000L;
   private long time;
   private static final long TEXT_3 = 100000000L;
   private static final long TEXT_4 = 16666666L;
   private static final long TEXT_5 = 500000L;
   private static final long TEXT_6 = 16666666L;
   private static final long TEXT_7 = 16666666L;
   private static final long TEXT_8 = 16666666L;

   public boolean shouldRender(long var1) {
      if (this.time == 0L || var1 - this.time > TEXT_3) {
         this.time = var1 + TEXT_4;
         return true;
      }

      if (var1 + TEXT_5 < this.time) {
         return false;
      }

      this.time = this.time + TEXT_6;
      if (this.time <= var1) {
         this.time = this.time + ((var1 - this.time) / TEXT_7 + 1L) * TEXT_8;
      }

      return true;
   }

   public void reset() {
      this.time = 0L;
   }
}
