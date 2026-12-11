package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;

public final class BindManager {
   private static final double TEXT_1 = 220.0;
   private static final String TEXT_2 = ", ";
   private static final String I = "I";
   private static final String BIND = "Бинд ";
   private static final String BIND2 = "Bind ";
   private static final String UZHE_ZANYAT = " уже занят: ";
   private static final String ALREADY_USED = " is already used by: ";

   public static int bind(int var0, boolean var1, int var2, int var3) {
      return getBindColor(var0, var1, var2, var3, (Setting<?>)null);
   }

   public static boolean isBound(int var0, Setting<?> var1) {
      Module var2 = findModuleBySetting(var1);
      return isModuleBound(var0, var2);
   }

   private static boolean isKeyBound(Setting<?> var0, int var1) {
      if (var0 instanceof IntegerSetting var7) {
         return var7.getValue() == var1;
      } else if (var0 instanceof CheckboxSetting var6) {
         return var6.getKeyBind().getKey() == var1;
      } else if (var0 instanceof MultiChoiceSetting var5) {
         for (ModuleOption var9 : var5.getValue()) {
            if (var9.getKeyBind().getKey() == var1) {
               return true;
            }
         }

         return false;
      } else {
         if (var0 instanceof ItemListSetting var2) {
            for (ModuleOption var4 : var2.getValue()) {
               if (var4.getKeyBind().getKey() == var1) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static void notifyConflict(int var0) {
      if (hasBindFor(var0)) {
         List var1 = getBoundModules(var0);
         if (!var1.isEmpty()) {
            String var2 = String.join(TEXT_2, var1);
            NotificationManager.addEntry(
               I,
               Component.literal(
                  Translator.translateOrFallback(BIND, BIND2) + KeyNames.getKeyName(var0) + Translator.translateOrFallback(UZHE_ZANYAT, ALREADY_USED) + var2
               ),
               -1
            );
         }
      }
   }

   private static Module findModuleBySetting(Setting<?> var0) {
      if (var0 != null && DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null) {
         for (Module var2 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
            if (var2.getSettingList().contains(var0)) {
               return var2;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static boolean hasBind(Module var0, int var1) {
      if (var0.getKeyBind().getKey() == var1) {
         return true;
      }

      for (Setting var3 : var0.getSettingList()) {
         if (isKeyBound(var3, var1)) {
            return true;
         }
      }

      return false;
   }

   public static boolean hasBindFor(int var0) {
      if (var0 >= 0 && DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null) {
         int var1 = 0;

         for (Module var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
            if (var3.isEnabled() && hasBind(var3, var0)) {
               if (++var1 > 1) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private BindManager() {
   }

   private static boolean getKey(Setting<?> var0) {
      if (var0 instanceof IntegerSetting var6) {
         return hasBindFor(var6.getValue());
      } else if (var0 instanceof CheckboxSetting var5) {
         return hasBindFor(var5.getKeyBind().getKey());
      } else if (var0 instanceof MultiChoiceSetting var4) {
         for (ModuleOption var8 : var4.getValue()) {
            if (hasBindFor(var8.getKeyBind().getKey())) {
               return true;
            }
         }

         return false;
      } else {
         if (var0 instanceof ItemListSetting var1) {
            for (ModuleOption var3 : var1.getValue()) {
               if (hasBindFor(var3.getKeyBind().getKey())) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static boolean isModuleBound(int var0, Module var1) {
      return var1 != null && var1.isEnabled() && hasBindFor(var0);
   }

   public static int getBindColor(int var0, boolean var1, int var2, int var3, Setting<?> var4) {
      if (var1) {
         return var3;
      }

      boolean var5 = var4 == null ? hasBindFor(var0) : isBound(var0, var4);
      return var5 ? ColorHelper.packArgb(255, 92, 92, TEXT_1) : var2;
   }

   public static List<String> getBoundModules(int var0) {
      ArrayList var1 = new ArrayList();
      if (var0 >= 0 && DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null) {
         for (Module var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
            if (var3.isEnabled()) {
               if (var3.getKeyBind().getKey() == var0) {
                  var1.add(var3.getName());
               }

               for (Setting var5 : var3.getSettingList()) {
                  if (var5 instanceof IntegerSetting var6 && var6.getValue() == var0) {
                     var1.add(var3.getName() + var5.getName());
                  } else if (var5 instanceof CheckboxSetting var7 && var7.getKeyBind().getKey() == var0) {
                     var1.add(var3.getName() + var5.getName());
                  } else if (var5 instanceof MultiChoiceSetting var8) {
                     for (ModuleOption var13 : var8.getValue()) {
                        if (var13.getKeyBind().getKey() == var0) {
                           var1.add(var3.getName() + var13.getText());
                        }
                     }
                  } else if (var5 instanceof ItemListSetting var9) {
                     for (ModuleOption var11 : var9.getValue()) {
                        if (var11.getKeyBind().getKey() == var0) {
                           var1.add(var3.getName() + var11.getText());
                        }
                     }
                  }
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public static boolean isModuleBound(Module var0) {
      if (var0 != null && var0.isEnabled()) {
         if (hasBindFor(var0.getKeyBind().getKey())) {
            return true;
         }

         for (Setting var2 : var0.getSettingList()) {
            if (getKey(var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
