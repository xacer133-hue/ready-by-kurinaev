package dev.dimasik.client.system;

import net.minecraft.world.phys.Vec3;

public final class CosmeticBobbing implements WingAnimator {
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private static final float TEXT_1 = 0.05F;
   private static final float TEXT_2 = 0.05F;
   private static final float TEXT_3 = 1.2F;
   private static final double TEXT_4 = 35.0;
   private static final double TEXT_5 = 42.0;
   private static final float TEXT_6 = 0.4F;

   public Vec3 getBobOffset(float var1) {
      return new Vec3(0.0, Math.sin(MathUtil.lerp(this.value3, this.value4, var1)) * TEXT_4 - TEXT_5, 0.0);
   }

   @Override
   public void setValue10() {
      this.value = TEXT_3;
   }

   public CosmeticBobbing() {
      this.value = TEXT_1;
   }

   @Override
   public void setValue12() {
      this.value = TEXT_2;
   }

   @Override
   public void reset23() {
      this.setValue10();
   }

   @Override
   public void update5() {
      this.setValue10();
   }

   @Override
   public void update() {
      this.value3 = this.value4;
      this.value4 = this.value4 + this.value2;
      this.value2 = this.value2 + (this.value - this.value2) * TEXT_6;
   }

   @Override
   public void applyBobbing() {
      this.setValue12();
   }
}
