package dev.dimasik.client.setting.impl;

import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.system.ModuleOption;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class ItemListSetting extends Setting<List<ModuleOption>> {
   private final Map<String, Boolean> map = new LinkedHashMap<>();
   private final Map<String, ModuleOption> map2 = new HashMap<>();
   private boolean enabled;

   public ItemListSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   public boolean isOptionEnabled(String var1) {
      List var2 = this.getValue();
      if (var2 == this.getDefaultValue() && !this.enabled) {
         ModuleOption var5 = this.map2.get(var1);
         return var5 != null && var5.getEnabled();
      }

      for (int var3 = 0; var3 < var2.size(); var3++) {
         ModuleOption var4 = (ModuleOption)var2.get(var3);
         if (var4.getText().equals(var1) && var4.getEnabled()) {
            return true;
         }
      }

      return false;
   }

   public ItemListSetting(String var1, ModuleOption... var2) {
      super(var1, List.of(var2));

      for (ModuleOption var6 : var2) {
         this.map.put(var6.getText(), var6.getEnabled());
         this.enabled = this.enabled | this.map2.putIfAbsent(var6.getText(), var6) != null;
      }
   }

   public void applyValues() {
      for (ModuleOption var2 : this.getValue()) {
         var2.setEnabled(this.map.getOrDefault(var2.getText(), false));
         var2.getKeyBind().setKey(-1);
      }
   }
}
