package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import java.util.function.BooleanSupplier;

public class StringSetting extends Setting<String> {
   public StringSetting(String var1) {
      super(var1, "");
   }

   public StringSetting(String var1, BooleanSupplier var2) {
      this(var1);
      this.visibleWhen(var2);
   }

   public StringSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }
}
