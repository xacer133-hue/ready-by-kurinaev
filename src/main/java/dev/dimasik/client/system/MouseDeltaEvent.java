package dev.dimasik.client.system;

import lombok.Generated;

public class MouseDeltaEvent implements EventMarker {
   private final double amount;
   private final double amount2;

   @Generated
   public double getAmount() {
      return this.amount;
   }

   @Generated
   public double getAmount2() {
      return this.amount2;
   }

   @Generated
   public MouseDeltaEvent(double var1, double var3) {
      this.amount = var1;
      this.amount2 = var3;
   }
}
