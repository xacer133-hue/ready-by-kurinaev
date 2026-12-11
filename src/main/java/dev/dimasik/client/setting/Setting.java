package dev.dimasik.client.setting;

import java.util.function.BooleanSupplier;
import lombok.Generated;

public abstract class Setting<T> {
   private final String text;
   private T t;
   private final T t2;
   private BooleanSupplier booleanSupplier = () -> true;

   @Generated
   public void setValue(T var1) {
      this.t = (T)var1;
   }

   @Generated
   public void setVisiblePredicate(BooleanSupplier var1) {
      this.booleanSupplier = var1;
   }

   @Generated
   public String getName() {
      return this.text;
   }

   public Setting(String var1, T var2) {
      this.text = var1;
      this.t = (T)var2;
      this.t2 = (T)var2;
   }

   @Generated
   public T getDefaultValue() {
      return this.t2;
   }

   @Generated
   public BooleanSupplier getVisiblePredicate() {
      return this.booleanSupplier;
   }

   @Generated
   public T getValue() {
      return this.t;
   }

   public abstract Setting<T> visibleWhen(BooleanSupplier var1);
}
