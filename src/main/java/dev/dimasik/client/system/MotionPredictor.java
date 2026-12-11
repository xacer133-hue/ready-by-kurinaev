package dev.dimasik.client.system;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class MotionPredictor {
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private Vec3 position;
   private Vec3 position2;
   private Vec3 position3;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private static final int count5 = Integer.MIN_VALUE;
   private static final double TEXT_1 = 256.0;
   private static final double TEXT_2 = 8.0;
   private static final double amount = 1.0E-8;
   private static final double TEXT_3 = 8.0;
   private static final double TEXT_4 = 0.6;
   private static final double amount2 = 1.0E-8;
   private static final double amount3 = 1.0E-4;
   private static final double amount4 = 1.0E-4;
   private static final float TEXT_5 = -15.0F;
   private static final float TEXT_6 = 15.0F;
   private static final float TEXT_7 = -10.0F;
   private static final float TEXT_8 = 10.0F;
   private static final double amount5 = 1.0E-8;
   private static final int count6 = Integer.MIN_VALUE;

   private static Vec3 clampLength(Vec3 var0, double var1) {
      double var3 = var0.length();
      if (!Double.isFinite(var3)) {
         return Vec3.ZERO;
      } else {
         return var3 > var1 ? var0.scale(var1 / var3) : var0;
      }
   }

   public MotionPredictor() {
      this.count = count5;
      this.count2 = -1;
      this.count3 = -1;
      this.count4 = -1;
      this.position2 = Vec3.ZERO;
      this.position3 = Vec3.ZERO;
   }

   private MotionPredictor.MotionState createState(int var1) {
      return new MotionPredictor.MotionState(
         this.position, this.position2, this.position3, this.value3, this.value4, this.position2.lengthSqr() < amount5 ? 0 : Math.clamp(var1 - this.count3, 0, 2)
      );
   }

   public MotionPredictor.MotionState update(int var1, int var2, Vec3 var3, Vec3 var4, float var5, float var6) {
      if (var1 != this.count || this.position == null || var2 < this.count2 || var2 - this.count2 > 10 || var3.distanceToSqr(this.position) > TEXT_1) {
         this.reset();
         this.count = var1;
         this.position = var3;
         this.position2 = clampLength(var4, TEXT_2);
         this.count3 = this.count4 = this.count2 = var2;
         this.value = var5;
         this.value2 = var6;
         return this.createState(var2);
      }

      if (var2 == this.count2) {
         return this.createState(var2);
      }

      Vec3 var7 = var3.subtract(this.position);
      if (var7.lengthSqr() > amount) {
         int var8 = Math.max(1, var2 - this.count3);
         Vec3 var9 = clampLength(var7.scale(1.0 / var8), TEXT_3);
         Vec3 var10 = var9.subtract(this.position2).scale(1.0 / var8);
         this.position3 = clampLength(var10, TEXT_4);
         this.position2 = var9;
         this.position = var3;
         this.count3 = var2;
      } else {
         this.position3 = Vec3.ZERO;
         if (var2 - this.count3 >= 3) {
            this.position2 = Vec3.ZERO;
         }

         if (this.position2.lengthSqr() < amount2) {
            this.count3 = var2;
         }
      }

      float var11 = Mth.wrapDegrees(var5 - this.value);
      float var12 = var6 - this.value2;
      if (!(Math.abs(var11) > amount3) && !(Math.abs(var12) > amount4)) {
         if (var2 - this.count4 >= 3) {
            this.value3 = this.value4 = 0.0F;
         }

         if (this.value3 == 0.0F && this.value4 == 0.0F) {
            this.count4 = var2;
         }
      } else {
         int var13 = Math.max(1, var2 - this.count4);
         this.value3 = Mth.clamp(var11 / var13, TEXT_5, TEXT_6);
         this.value4 = Mth.clamp(var12 / var13, TEXT_7, TEXT_8);
         this.value = var5;
         this.value2 = var6;
         this.count4 = var2;
      }

      this.count2 = var2;
      return this.createState(var2);
   }

   public void reset() {
      this.count = count6;
      this.count2 = this.count3 = this.count4 = -1;
      this.position = null;
      this.position2 = this.position3 = Vec3.ZERO;
      this.value3 = this.value4 = 0.0F;
   }

   public record MotionState(Vec3 position, Vec3 velocity, Vec3 acceleration, float yawRate, float pitchRate, int age) {
   }
}
