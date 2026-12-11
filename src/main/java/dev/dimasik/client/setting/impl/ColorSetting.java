package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class ColorSetting extends Setting<Integer> {
   private final int count;
   private final boolean enabled;

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   public ColorSetting(String var1, boolean var2, int var3) {
      super(var1, var3);
      this.count = var3;
      this.enabled = var2;
   }

   public ColorSetting(String var1, int var2) {
      this(var1, true, var2);
   }

   public ColorSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   public float getAlpha() {
      return this.getValue() >>> 24 & 0xFF;
   }
}
