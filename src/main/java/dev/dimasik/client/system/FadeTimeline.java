package dev.dimasik.client.system;

public final class FadeTimeline {
   public long time;
   public long time2;
   private static final long TEXT_1 = 1000000L;
   private static final long TEXT_2 = 1000000L;
   private static final long TEXT_3 = -10000000L;
   private static final long TEXT_4 = 10000000L;
   private static final long TEXT_5 = 1000000L;
   private static final long TEXT_6 = 180000000L;
   private static final float value = 1.0E9F;
   private static final float TEXT_7 = 0.18F;
   private static final float value2 = 1.8E8F;
   private static final float TEXT_8 = 3.0F;
   private static final float TEXT_9 = 3.0F;

   public FadeTimeline(long var1, long var3) {
      this.time = var1 - var3 * TEXT_1;
   }

   public float getFadeProgress(long var1) {
      float var3 = (float)(var1 - this.time) / value;
      float var4 = Math.clamp(var3 / TEXT_7, 0.0F, 1.0F);
      float var5 = this.time2 == 0L ? 1.0F : 1.0F - Math.clamp((float)(var1 - this.time2) / value2, 0.0F, 1.0F);
      return var4 * var4 * (TEXT_8 - 2.0F * var4) * (var5 * var5 * (TEXT_9 - 2.0F * var5));
   }

   public void start(long var1) {
      if (this.time2 == 0L) {
         this.time2 = var1;
      }
   }

   public void update(long var1, long var3, boolean var5, long var6) {
      long var8 = var1 - var3 * TEXT_2;
      this.time = this.time + Math.clamp(var8 - this.time, TEXT_3, TEXT_4);
      if (var5) {
         long var10 = var1 - var6 * TEXT_5;
         this.time2 = this.time2 == 0L ? var10 : Math.min(this.time2, var10);
      }
   }

   public boolean isFadeComplete(long var1) {
      return this.time2 != 0L && var1 - this.time2 >= TEXT_6;
   }
}
