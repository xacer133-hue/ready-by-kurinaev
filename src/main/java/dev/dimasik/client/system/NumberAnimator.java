package dev.dimasik.client.system;

public final class NumberAnimator {
   private int count;
   private int count2;
   private float value = 1.0F;
   private String text;
   private String text2;
   private static final String TEXT_1 = "0";
   private static final String TEXT_2 = "0";
   private static final float TEXT_3 = 0.14F;
   private static final float TEXT_4 = 0.22F;
   private static final float TEXT_5 = 3.0F;

   public NumberAnimator() {
      this.text = TEXT_1;
      this.text2 = TEXT_2;
   }

   public boolean isAnimating() {
      return this.value < 1.0F;
   }

   public void setValue(int var1, float var2) {
      int var3 = Math.max(0, var1);
      if (this.value >= 1.0F && var3 != this.count2) {
         this.count = this.count2;
         this.count2 = var3;
         this.text = this.text2;
         this.text2 = Integer.toString(this.count2);
         this.value = 0.0F;
      }

      float var4 = var3 != this.count2 ? TEXT_3 : TEXT_4;
      this.value = Math.min(1.0F, this.value + Math.max(0.0F, var2) / var4);
   }

   public String getText() {
      return this.text;
   }

   public float getEased() {
      return this.value * this.value * (TEXT_5 - 2.0F * this.value);
   }

   public void reset(int var1) {
      this.count = this.count2 = Math.max(0, var1);
      this.text = this.text2 = Integer.toString(this.count2);
      this.value = 1.0F;
   }

   public int compareTo() {
      return Integer.compare(this.count, this.count2);
   }

   public String getText2() {
      return this.text2;
   }
}
