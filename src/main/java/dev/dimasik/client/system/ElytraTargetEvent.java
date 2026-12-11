package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.LivingEntity;

public class ElytraTargetEvent implements EventMarker {
   private LivingEntity entity;
   private float value;
   private float value2;
   private float value3;

   @Generated
   public float getValue3() {
      return this.value3;
   }

   @Generated
   public LivingEntity getEntity() {
      return this.entity;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   public ElytraTargetEvent(float var1, float var2, float var3) {
      this(null, var1, var2, var3);
   }

   public ElytraTargetEvent(LivingEntity var1, float var2, float var3, float var4) {
      this.entity = var1;
      this.value = var2;
      this.value2 = var3;
      this.value3 = var4;
   }

   @Generated
   public void setEntity(LivingEntity var1) {
      this.entity = var1;
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   @Generated
   public void setValue3(float var1) {
      this.value3 = var1;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public float getValue() {
      return this.value;
   }
}
