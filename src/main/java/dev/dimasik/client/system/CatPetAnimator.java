package dev.dimasik.client.system;

import java.util.Random;
import net.minecraft.util.Mth;

public final class CatPetAnimator {
   private static final float value = (float) (Math.PI * 2);
   private static final int TEXT_1 = 2;
   private static final int TEXT_2 = 3;
   private static final int TEXT_3 = 6;
   private static final int TEXT_4 = 60;
   private static final int TEXT_5 = 8;
   private static final int TEXT_6 = 100;
   private static final float TEXT_7 = 0.26F;
   private static final float TEXT_8 = 0.2F;
   private static final float TEXT_9 = 3.2F;
   private static final float TEXT_10 = 24.0F;
   private final Random random = new Random();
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
   private float value12;
   private float value13;
   private float value14;
   private float value15;
   private float value16;
   private float value17;
   private int count = 60;
   private int count2 = -1;
   private int count3 = 100;
   private int count4 = -1;
   private static final float TEXT_11 = 0.8F;
   private static final float TEXT_12 = 0.012F;
   private static final double TEXT_13 = 0.003;
   private static final float TEXT_14 = 0.01F;
   private static final float TEXT_15 = 0.22F;
   private static final float TEXT_16 = 0.3F;
   private static final double TEXT_17 = 9.0;
   private static final float value18 = (float) (Math.PI * 2);
   private static final float value19 = (float) (Math.PI * 2);
   private static final float value20 = (float) (Math.PI * 2);
   private static final float TEXT_18 = 0.085F;
   private static final float TEXT_19 = 0.13F;
   private static final float TEXT_20 = 0.22F;
   private static final float value21 = (float) (Math.PI * 2);
   private static final float value22 = (float) (Math.PI * 2);
   private static final float value23 = (float) (Math.PI * 2);
   private static final float TEXT_21 = 6.0F;
   private static final float TEXT_22 = 4.4F;
   private static final float TEXT_23 = 0.42F;
   private static final float TEXT_24 = 0.26F;
   private static final float TEXT_25 = 0.2F;
   private static final float TEXT_26 = 3.2F;
   private static final float TEXT_27 = -24.0F;
   private static final float TEXT_28 = 24.0F;
   private static final float TEXT_29 = 3.0F;
   private static final float TEXT_30 = 8.0F;
   private static final float value24 = (float) (Math.PI * 2);

   public float getLerp(float var1) {
      return Mth.lerp(var1, this.value15, this.value14);
   }

   public float lerpValue(float var1) {
      return Mth.lerp(var1, this.value3, this.value2);
   }

   public void resetValues() {
      this.value2 = 0.0F;
      this.value3 = 0.0F;
      this.value4 = 0.0F;
      this.value5 = 0.0F;
      this.value6 = 0.0F;
      this.value7 = 0.0F;
      this.value8 = 0.0F;
      this.value9 = 0.0F;
      this.value10 = 0.0F;
      this.value11 = 0.0F;
      this.value12 = 0.0F;
      this.value13 = 0.0F;
      this.value14 = 0.0F;
      this.value15 = 0.0F;
      this.value16 = 0.0F;
      this.value17 = 0.0F;
      this.count = 60;
      this.count2 = -1;
      this.count3 = 100;
      this.count4 = -1;
   }

   private void update() {
      float var1 = this.value6 * this.value6 * TEXT_22 + Mth.sin(this.value2 * 2.0F) * this.value4 * TEXT_23;
      float var2 = var1 - this.value17;
      this.value17 = var1;
      this.value16 = this.value16 + (-this.value12 * TEXT_24 - this.value16 * TEXT_25 - var2 * TEXT_26);
      this.value12 = Mth.clamp(this.value12 + this.value16, TEXT_27, TEXT_28);
   }

   private void update16() {
      if (this.count2 < 0) {
         if (--this.count <= 0) {
            this.count2 = 0;
         }
      } else {
         this.count2++;
         if (this.count2 <= 2) {
            this.value8 = this.count2 / 2.0F;
         } else if (this.count2 <= 3) {
            this.value8 = 1.0F;
         } else {
            this.value8 = Math.max(0.0F, 1.0F - (this.count2 - 3) / TEXT_29);
         }

         if (this.count2 >= 6) {
            this.count2 = -1;
            this.value8 = 0.0F;
            this.count = 60 + this.random.nextInt(140);
         }
      }
   }

   private void update6() {
      if (this.count4 < 0) {
         if (--this.count3 <= 0) {
            this.count4 = 0;
         }
      } else {
         this.count4++;
         this.value10 = Mth.sin(this.count4 / TEXT_30 * value24);
         if (this.count4 >= 8) {
            this.count4 = -1;
            this.value10 = 0.0F;
            this.count3 = 100 + this.random.nextInt(180);
         }
      }
   }

   public void pushHistory() {
      this.value3 = this.value2;
      this.value5 = this.value4;
      this.value7 = this.value6;
      this.value9 = this.value8;
      this.value11 = this.value10;
      this.value13 = this.value12;
      this.value15 = this.value14;
   }

   public float lerpPose(float var1) {
      return Mth.lerp(var1, this.value9, this.value8);
   }

   public float lerp(float var1) {
      return Mth.lerp(var1, this.value11, this.value10);
   }

   public float lerp2(float var1) {
      return Mth.lerp(var1, this.value7, this.value6);
   }

   public float getLerpedValue(float var1) {
      return Mth.lerp(var1, this.value13, this.value12);
   }

   public float lerp3(float var1) {
      return Mth.lerp(var1, this.value5, this.value4);
   }

   public void jump() {
      this.value6 = 1.0F;
      this.value16 = this.value16 - TEXT_21;
   }

   public void update(double var1, float var3) {
      this.value6 = this.value6 * TEXT_11;
      if (this.value6 < TEXT_12) {
         this.value6 = 0.0F;
      }

      float var4 = var1 > TEXT_13 ? Mth.clamp((float)(var1 / Math.max(TEXT_14, var3)), TEXT_15, 1.0F) : 0.0F;
      this.value4 = this.value4 + (var4 - this.value4) * TEXT_16;
      this.value2 = this.value2 + (float)(var1 * TEXT_17);
      if (this.value2 > value18) {
         this.value2 = this.value2 - value19;
         this.value3 = this.value3 - value20;
      }

      this.value14 = this.value14 + (TEXT_18 + this.value4 * TEXT_19 + this.value6 * TEXT_20);
      if (this.value14 > value21) {
         this.value14 = this.value14 - value22;
         this.value15 = this.value15 - value23;
      }

      this.update();
      this.update16();
      this.update6();
   }
}
