package dev.dimasik.client.system;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import lombok.Generated;

public class RandomDelay {
   private final Set<Float> floatSet;
   private final float value;
   private final float value2;
   private final float value3;
   private float value4 = 1.0F;
   private final int count;
   private static final float TEXT_1 = 0.01F;

   public RandomDelay(float var1, float var2, float var3) {
      this.floatSet = new HashSet<>();
      this.value = var3;
      this.value2 = var1;
      this.value3 = var2;
      this.count = (int)((var2 - var1) / var3);
   }

   @Generated
   public float getValue4() {
      return this.value4;
   }

   public void generateDelays() {
      Random var1 = new Random();
      if (this.floatSet.size() >= this.count) {
         this.floatSet.clear();
      }

      float var2;
      do {
         var2 = this.value2 + var1.nextFloat() * (this.value3 - this.value2);
      } while (!this.isUniqueDelay(var2));

      for (float var3 = var2 - this.value; var3 <= var2 + this.value; var3 += TEXT_1) {
         this.floatSet.add(var3);
      }

      this.value4 = var2;
   }

   private boolean isUniqueDelay(float var1) {
      return this.floatSet.stream().noneMatch(var2 -> Math.abs(var2 - var1) < this.value);
   }
}
