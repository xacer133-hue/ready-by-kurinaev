package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.system.NumberType;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.joml.Vector2f;

public class PositionSetting extends Setting<Vector2f> {
   private final Vector2f offset = new Vector2f();
   private float value = 0.0F;
   private float value2 = 0.0F;
   private NumberType numberType;

   @Generated
   public float getValue2() {
      return this.value2;
   }

   public PositionSetting withNumberType(NumberType var1) {
      this.numberType = var1;
      return this;
   }

   public PositionSetting setValue5(float var1) {
      this.value = var1;
      return this;
   }

   public PositionSetting(String var1, Vector2f var2, float var3, float var4) {
      super(var1, var2);
      this.offset.set(var3, var4);
   }

   @Generated
   public Vector2f getOffset() {
      return this.offset;
   }

   public PositionSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   @Generated
   public NumberType getNumberType() {
      return this.numberType;
   }

   public PositionSetting setX(float var1) {
      this.value2 = var1;
      return this;
   }

   @Generated
   public float getValue3() {
      return this.value;
   }
}
