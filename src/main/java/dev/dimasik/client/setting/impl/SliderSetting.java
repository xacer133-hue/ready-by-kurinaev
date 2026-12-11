package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.NumberType;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import lombok.Generated;
import org.joml.Vector2f;

public class SliderSetting extends Setting<Float> {
   private final Vector2f offset = new Vector2f();
   private float value = 0.0F;
   private NumberType numberType;
   private Supplier<Float> supplier;
   private Supplier<Float> supplier2;

   public float getSliderValue() {
      return this.supplier2 == null ? this.offset.y : this.supplier2.get();
   }

   public SliderSetting setValueSupplier(Supplier<Float> var1) {
      this.supplier2 = var1;
      this.setValue(this.getValue());
      return this;
   }

   public SliderSetting setNumberType(NumberType var1) {
      this.numberType = var1;
      return this;
   }

   @Generated
   public Vector2f getOffset() {
      return this.offset;
   }

   @Generated
   public float getValue4() {
      return this.value;
   }

   public void setValue2(float var1) {
      super.setValue(Math.clamp(var1, this.getOffsetX(), this.getSliderValue()));
   }

   @Generated
   public NumberType getNumberType() {
      return this.numberType;
   }

   public SliderSetting copy(SliderSetting var1) {
      return this.setSupplier(var1::getValue);
   }

   public SliderSetting setSupplier(Supplier<Float> var1) {
      this.supplier = var1;
      this.setValue(this.getValue());
      return this;
   }

   public SliderSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   public float getOffsetX() {
      return this.supplier == null ? this.offset.x : this.supplier.get();
   }

   public SliderSetting(String var1, float var2, float var3, float var4) {
      super(var1, var2);
      this.offset.set(var3, var4);
   }

   @Generated
   public Supplier<Float> getSupplier() {
      return this.supplier;
   }

   public SliderSetting linkTo(SliderSetting var1) {
      this.supplier2 = var1::getValue;
      var1.copy(this);
      this.setValue(this.getValue());
      return this;
   }

   public void setValue(Float var1) {
      float var2 = this.getOffsetX();
      float var3 = this.getSliderValue();
      float var4 = this.value > 0.0F ? (float)RotationMath.roundToStep(var1.floatValue(), this.value) : var1;
      super.setValue(Math.clamp(var4, var2, var3));
   }

   @Generated
   public Supplier<Float> getSupplier2() {
      return this.supplier2;
   }

   public SliderSetting setValue4(float var1) {
      this.value = var1;
      return this;
   }

   public void setValue3(float var1) {
      super.setValue(var1);
   }
}
