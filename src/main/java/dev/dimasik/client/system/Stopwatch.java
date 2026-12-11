package dev.dimasik.client.system;

import lombok.Generated;

public class Stopwatch {
   private long time = System.currentTimeMillis();
   private long time2;

   public boolean hasElapsed(float var1) {
      return (float)System.currentTimeMillis() - var1 >= (float)this.time2;
   }

   public boolean hasElapsed(double var1) {
      return System.currentTimeMillis() - this.time >= var1;
   }

   public void reset() {
      this.time = System.currentTimeMillis();
   }

   public long getElapsedMs() {
      return System.currentTimeMillis() - this.time;
   }

   public boolean hasElapsed(long var1, boolean var3) {
      boolean var4 = this.getElapsed() >= var1;
      if (var4 && var3) {
         this.reset();
      }

      return var4;
   }

   public long getElapsed() {
      return System.currentTimeMillis() - this.time;
   }

   public boolean hasElapsed(long var1) {
      return this.getElapsed() >= var1;
   }

   public boolean hasElapsed2(long var1) {
      return System.currentTimeMillis() - this.time > var1;
   }

   @Generated
   public void setTime(long var1) {
      this.time = var1;
   }

   public boolean isExpired() {
      return this.time < System.currentTimeMillis();
   }
}
