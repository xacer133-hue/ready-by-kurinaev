package dev.dimasik.client.system;

import dev.dimasik.client.module.KeyBind;
import dev.dimasik.client.module.KeybindMode;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class ModuleOption {
   private final CategoryAnimation animation;
   private final Animation animation2;
   private final KeyBind keyBind;
   private final String text;
   private boolean enabled;
   private BooleanSupplier booleanSupplier;
   private static final float TEXT_1 = 10.0F;
   private static final float TEXT_2 = 10.0F;

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public Animation getAnimation2() {
      return this.animation2;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   @Generated
   public void setBooleanSupplier(BooleanSupplier var1) {
      this.booleanSupplier = var1;
   }

   public ModuleOption setVisibleSupplier(BooleanSupplier var1) {
      this.booleanSupplier = var1;
      return this;
   }

   @Generated
   public CategoryAnimation getAnimation() {
      return this.animation;
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   @Generated
   public ModuleOption(String var1) {
      this.animation = new CategoryAnimation(0.0F, TEXT_2);
      this.animation2 = new Animation();
      this.keyBind = new KeyBind(KeybindMode.TOGGLE, -1);
      this.booleanSupplier = () -> true;
      this.text = var1;
   }

   @Generated
   public BooleanSupplier getBooleanSupplier() {
      return this.booleanSupplier;
   }

   public ModuleOption(String var1, boolean var2) {
      this.animation = new CategoryAnimation(0.0F, TEXT_1);
      this.animation2 = new Animation();
      this.keyBind = new KeyBind(KeybindMode.TOGGLE, -1);
      this.booleanSupplier = () -> true;
      this.text = var1;
      this.enabled = var2;
   }

   @Generated
   public KeyBind getKeyBind() {
      return this.keyBind;
   }
}
