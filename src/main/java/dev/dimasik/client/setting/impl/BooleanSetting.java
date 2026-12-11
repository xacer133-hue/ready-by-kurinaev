package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import java.util.function.BooleanSupplier;

public class BooleanSetting extends Setting<Boolean> {
   private Runnable runnable;
   private boolean enabled = true;

   public Runnable getRunnable() {
      return this.runnable;
   }

   public BooleanSetting disable() {
      this.enabled = false;
      return this;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public BooleanSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   public BooleanSetting setRunnable(Runnable var1) {
      this.runnable = var1;
      return this;
   }

   public BooleanSetting(String var1) {
      super(var1, false);
   }
}
