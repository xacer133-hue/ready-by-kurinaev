package dev.dimasik.client.system;

public final class CameraAnimator {
   private boolean enabled;
   private long time;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private float value10;
   private float value11;
   private float value12 = 1.0F;
   private static final float TEXT_1 = 100.0F;
   private static final float value13 = 7.2E8F;
   private static final float TEXT_2 = 0.82F;
   private static final float TEXT_3 = 0.68F;
   private static final float TEXT_4 = 62.0F;
   private static final float TEXT_5 = 100.0F;
   private static final float TEXT_6 = 0.3F;
   private static final float TEXT_7 = 0.2F;
   private static final float TEXT_8 = 0.6F;
   private static final float TEXT_9 = 3.0F;
   private static final float TEXT_10 = 9.0F;
   private static final float TEXT_11 = 0.72F;
   private static final float TEXT_12 = 0.028F;
   private static final float TEXT_13 = 0.42F;

   public float getValue12() {
      return this.value12;
   }

   public float getValue3() {
      return this.value3;
   }

   public void animate(float var1, float var2, float var3) {
      long var4 = System.nanoTime();
      if (!this.enabled) {
         this.enabled = true;
         this.value = this.value9 = var1;
         this.value2 = this.value10 = var2;
         this.value3 = this.value11 = var3;
         this.value4 = var3 < TEXT_1 ? 0.0F : 1.0F;
      } else {
         this.update(var4);
         if (var1 != this.value9 || var2 != this.value10 || var3 != this.value11) {
            this.value5 = this.value;
            this.value6 = this.value2;
            this.value7 = this.value3;
            this.value8 = this.value4;
            this.value9 = var1;
            this.value10 = var2;
            this.value11 = var3;
            this.time = var4;
            this.value12 = 0.0F;
         }
      }
   }

   public float getValue2() {
      return this.value2;
   }

   public float getValue() {
      return this.value;
   }

   public float getValue4() {
      return this.value4;
   }

   private float easeOut(float var1) {
      if (var1 >= 1.0F) {
         return 1.0F;
      }

      double var2 = var1 * TEXT_10;
      return (float)(1.0 - Math.exp(-var2) * (Math.cos(var2) + Math.sin(var2)));
   }

   private void update(long var1) {
      if (!(this.value12 >= 1.0F)) {
         this.value12 = Math.clamp((float)(var1 - this.time) / value13, 0.0F, 1.0F);
         float var3 = this.easeOut(Math.clamp(this.value12 / TEXT_2, 0.0F, 1.0F));
         float var4 = this.easeOut(Math.clamp(this.value12 / TEXT_3, 0.0F, 1.0F));
         this.value = this.value5 + (this.value9 - this.value5) * var3;
         this.value2 = this.value6 + (this.value10 - this.value6) * var3;
         this.value3 = Math.max(TEXT_4, this.value7 + (this.value11 - this.value7) * var4);
         float var5 = this.value11 < TEXT_5 ? 0.0F : 1.0F;
         float var6 = var5 == 0.0F ? Math.clamp(this.value12 / TEXT_6, 0.0F, 1.0F) : Math.clamp((this.value12 - TEXT_7) / TEXT_8, 0.0F, 1.0F);
         var6 = var6 * var6 * (TEXT_9 - 2.0F * var6);
         this.value4 = this.value8 + (var5 - this.value8) * var6;
      }
   }

   public float getZoomProgress(int var1) {
      return this.value12 >= 1.0F ? 1.0F : Math.clamp((this.value12 * TEXT_11 - Math.min(var1, 8) * TEXT_12) / TEXT_13, 0.0F, 1.0F);
   }
}
