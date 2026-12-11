package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.system.TextInputType;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class ModeSetting extends Setting<String> {
   private TextInputType textInputType;

   @Generated
   public TextInputType getTextInputType() {
      return this.textInputType;
   }

   public ModeSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   public ModeSetting(String var1, String var2) {
      super(var1, var2);
   }

   public ModeSetting setTextInputType(TextInputType var1) {
      this.textInputType = var1;
      return this;
   }
}
