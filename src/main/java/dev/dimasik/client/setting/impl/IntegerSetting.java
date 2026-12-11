package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import java.util.function.BooleanSupplier;

public class IntegerSetting extends Setting<Integer> {
   public IntegerSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   public IntegerSetting(String var1, int var2) {
      super(var1, var2);
   }

   public IntegerSetting(String var1, BooleanSupplier var2) {
      super(var1, -1);
      this.visibleWhen(var2);
   }

   public IntegerSetting(String var1, int var2, BooleanSupplier var3) {
      super(var1, var2);
      this.visibleWhen(var3);
   }

   public IntegerSetting(String var1) {
      super(var1, -1);
   }
}
