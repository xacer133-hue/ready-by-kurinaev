package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.system.ModuleOption;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class MultiChoiceSetting extends Setting<List<ModuleOption>> {
   private ModuleOption moduleOption = null;
   private String text3;
   private final String text2;

   public void setSelectedOptions(List<ModuleOption> var1) {
      String var2 = this.text3 != null ? this.text3 : (this.moduleOption != null ? this.moduleOption.getText() : null);
      this.setValue(new ArrayList<>(var1));
      if (var2 != null) {
         this.handleMessage(var2);
      } else if (!this.getValue().isEmpty()) {
         this.moduleOption = this.getValue().getFirst();
      } else {
         this.moduleOption = null;
      }
   }

   @Generated
   public ModuleOption getModuleOption() {
      return this.moduleOption;
   }

   @Generated
   public void setText3(String var1) {
      this.text3 = var1;
   }

   public void update() {
      this.text3 = null;
      this.moduleOption = null;

      for (ModuleOption var2 : this.getValue()) {
         var2.getKeyBind().setKey(-1);
         if (this.text2 != null && var2.getText().equals(this.text2)) {
            this.moduleOption = var2;
         }
      }

      if (this.moduleOption == null && !this.getValue().isEmpty()) {
         this.moduleOption = this.getValue().getFirst();
      }
   }

   public MultiChoiceSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   @Generated
   public void onOptionChanged(ModuleOption var1) {
      this.moduleOption = var1;
   }

   public void handleMessage(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (ModuleOption var3 : this.getValue()) {
            if (var3.getText().equals(var1)) {
               this.moduleOption = var3;
               this.text3 = null;
               return;
            }
         }

         this.text3 = var1;
      }
   }

   @Generated
   public String getText3() {
      return this.text3;
   }

   public MultiChoiceSetting(String var1, int var2, ModuleOption... var3) {
      super(var1, new ArrayList<>(List.of(var3)));
      if (!this.getValue().isEmpty()) {
         this.moduleOption = this.getValue().get(Math.min(var2, this.getValue().size() - 1));
      }

      this.text2 = this.moduleOption == null ? null : this.moduleOption.getText();
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   public boolean matchesOption(String var1) {
      return this.moduleOption != null && this.moduleOption.getText().equals(var1);
   }

   public MultiChoiceSetting(String var1, ModuleOption... var2) {
      this(var1, 0, var2);
   }
}
