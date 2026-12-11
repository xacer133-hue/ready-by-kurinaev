package dev.dimasik.client.system;

import lombok.Generated;

public class RotationRequest extends CancellableEvent implements EventMarker {
   private float value;
   private float value2;
   private boolean enabled8;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private boolean enabled5;
   private boolean enabled6;
   private boolean enabled7;

   @Generated
   public RotationRequest(float var1, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      this.value = var1;
      this.value2 = var2;
      this.enabled8 = var3;
      this.enabled2 = var4;
      this.enabled3 = var5;
      this.enabled4 = var6;
      this.enabled5 = var7;
      this.enabled6 = var8;
      this.enabled7 = var9;
   }

   @Generated
   public void setEnabled8(boolean var1) {
      this.enabled8 = var1;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   @Generated
   public boolean getEnabled7() {
      return this.enabled7;
   }

   @Generated
   public void setEnabled6(boolean var1) {
      this.enabled6 = var1;
   }

   @Generated
   public void setEnabled7(boolean var1) {
      this.enabled7 = var1;
   }

   @Generated
   public void setEnabled4(boolean var1) {
      this.enabled4 = var1;
   }

   @Generated
   public boolean getEnabled8() {
      return this.enabled8;
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   @Generated
   public void setEnabled2(boolean var1) {
      this.enabled2 = var1;
   }

   @Generated
   public boolean getEnabled5() {
      return this.enabled5;
   }

   @Generated
   public void setEnabled3(boolean var1) {
      this.enabled3 = var1;
   }

   @Generated
   public boolean getEnabled4() {
      return this.enabled4;
   }

   @Generated
   public boolean getEnabled6() {
      return this.enabled6;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public void setEnabled5(boolean var1) {
      this.enabled5 = var1;
   }
}
