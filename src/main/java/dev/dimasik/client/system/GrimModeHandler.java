package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.KeybindMode;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import net.minecraft.client.KeyMapping;

public class GrimModeHandler extends ClientListener {
   private String text = null;
   private int count = 0;
   private final EventListener<KeyInputEvent> eventListener = this::handleKey;
   private final EventListener<PlayerTickEvent> eventListener2 = this::onTick;
   private static final String NIKAKOY = "Никакой";
   private static final String GRIM = "Grim";

   public void onTick(PlayerTickEvent var1) {
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().getEnabled2()) {
         this.text = null;
         this.count = 0;
      } else {
         if (this.text != null && !this.text.isEmpty() && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getObkhod().matchesOption(GRIM)) {
            KeyMapping[] var2 = new KeyMapping[]{
               mc.options.keyUp,
               mc.options.keyDown,
               mc.options.keyLeft,
               mc.options.keyRight,
               mc.options.keyJump,
               mc.options.keySprint
            };

            for (KeyMapping var6 : var2) {
               var6.setDown(false);
            }

            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(true);
            if (!RotationUtil.hasMovementInput()) {
               if (this.count > 0) {
                  this.count--;
                  return;
               }

               ChatUtil.sendClientMessage(this.text);
               this.text = null;
               DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(false);
               if (mc.gui.screen() == null) {
                  for (KeyMapping var10 : var2) {
                     var10.setDown(InputConstants.isKeyDown(mc.getWindow(), var10.key.getValue()));
                  }
               }
            }
         }
      }
   }

   private void releaseHeldModules(int var1) {
      for (Module var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
         if (var3.getKeyBind().getKey() == var1 && var3.getKeyBind().getMode() == KeybindMode.HOLD && var3.isEnabled()) {
            var3.disable();
         }
      }
   }

   public void handleKey(KeyInputEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().getEnabled2()) {
         if (var1.getCount() >= 0) {
            int var2 = var1.getCount2();
            if (var2 == 1 || var2 == 0) {
               if (var2 == 0) {
                  this.releaseHeldModules(var1.getCount());
               } else if (mc.gui.screen() == null) {
                  DimasikClient.getDimasikClient().getClientManagerRegistry().getManager7().playByKey(var1.getCount());

                  for (Module var4 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
                     if (var4.getKeyBind().getKey() == var1.getCount()) {
                        if (var4.getKeyBind().getMode() == KeybindMode.HOLD) {
                           if (!var4.isEnabled()) {
                              var4.enable();
                           }
                        } else {
                           var4.toggle();
                        }
                     }

                     for (Setting var6 : var4.getSettingList()) {
                        if (var6 instanceof ItemListSetting var7) {
                           for (ModuleOption var17 : var7.getValue()) {
                              int var18 = var17.getKeyBind().getKey();
                              if (var18 >= 0 && var18 == var1.getCount()) {
                                 var17.setEnabled(!var17.getEnabled());
                              }
                           }
                        } else if (var6 instanceof MultiChoiceSetting var8) {
                           for (ModuleOption var11 : var8.getValue()) {
                              int var12 = var11.getKeyBind().getKey();
                              if (var12 >= 0 && var12 == var1.getCount()) {
                                 var8.onOptionChanged(var11);
                                 break;
                              }
                           }
                        } else if (var6 instanceof CheckboxSetting var9) {
                           int var10 = var9.getKeyBind().getKey();
                           if (var10 >= 0 && var10 == var1.getCount()) {
                              var9.setValue(!var9.getValue());
                           }
                        }
                     }
                  }

                  for (NamedCounter var14 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList()) {
                     if (var14.getCount() == var1.getCount()) {
                        if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getObkhod().matchesOption(NIKAKOY)) {
                           ChatUtil.sendClientMessage(var14.getText());
                        } else {
                           this.text = var14.getText();
                           this.count = 2;
                        }
                     }
                  }

                  if (var1.getCount() == 344) {
                     mc.gui.setScreen(DimasikClient.getDimasikClient().getManager().getClickGuiScreen());
                  }
               }
            }
         }
      }
   }
}
