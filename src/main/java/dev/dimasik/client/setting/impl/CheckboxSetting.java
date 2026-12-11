package dev.dimasik.client.setting.impl;

import dev.dimasik.client.module.KeyBind;
import dev.dimasik.client.module.KeybindMode;
import dev.dimasik.client.setting.Setting;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class CheckboxSetting extends Setting<Boolean> {
   private final KeyBind keyBind = new KeyBind(KeybindMode.TOGGLE, -1);

   @Generated
   public KeyBind getKeyBind() {
      return this.keyBind;
   }

   public CheckboxSetting(String var1, boolean var2) {
      super(var1, var2);
   }

   public CheckboxSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }
}
