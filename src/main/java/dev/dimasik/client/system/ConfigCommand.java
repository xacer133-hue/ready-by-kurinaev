package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import java.io.File;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.util.Util;

public class ConfigCommand extends CommandBase {
   private final ListArgumentType listArgumentType = new ListArgumentType();
   private final EventListener<ChatScreenInitEvent> eventListener = this::onChatInit;
   private static final String CONFIG = "config";
   private static final String CFG = "cfg";
   private static final String SAVEALL = "saveall";
   private static final String LOADALL = "loadall";
   private static final String SAVE = "save";
   private static final String NAME = "name";
   private static final String LOAD = "load";
   private static final String NAME2 = "name";
   private static final String MODULE = "module";
   private static final String DIR = "dir";
   private static final String LIST = "list";
   private static final String REMOVE = "remove";
   private static final String CONFIG2 = "config";
   private static final String RESET = "reset";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String TEXT_12 = "[+]";
   private static final String TEXT_2 = " ";
   private static final String X = "[x]";
   private static final String TEXT_3 = " ";
   private static final String CONFIG3 = "config";
   private static final String NE_UDALOS_UDALIT = "Не удалось удалить конфиг!";
   private static final String DANNOGO_FAYLA_NE = "Данного файла не существует!";
   private static final String U_VAS_OTSUTSTVUYUT = "У вас отсутствуют конфиги!";
   private static final String SYSTEMDRIVE2 = "SystemDrive";
   private static final String SYSTEMDRIVE3 = "SystemDrive";
   private static final String DIMAS_DIMASIK_CONFIGS = "/Dimas/dimasik/configs/custom/";
   private static final String USPESHNO_OTKRYL_PAPKU = "Успешно открыл папку с конфигами.";
   private static final String MODULE2 = "module";
   private static final String NAME3 = "name";
   private static final String DIMASIK_CONFIGS_CUSTOM = "dimasik/configs/custom";
   private static final String MODULE_NE_NAYDEN = "Модуль не найден!";
   private static final String NAME4 = "name";
   private static final String DIMASIK_CONFIGS_CUSTOM2 = "dimasik/configs/custom";
   private static final String NAME5 = "name";
   private static final String DIMASIK_CONFIGS_CUSTOM3 = "dimasik/configs/custom";
   private static final String USPESHNO_ZAGRUZIL_ALL = "Успешно загрузил все настройки.";
   private static final String USPESHNO_SOKHRANIL_ALL = "Успешно сохранил все настройки.";

   private static File resolveFile(String var0) {
      return new File(System.getenv(SYSTEMDRIVE) + "", var0 + "");
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                              this.literal(SAVEALL).executes(var0 -> {
                                 DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().loadConfig();
                                 ChatUtil.sendChatMessage(USPESHNO_SOKHRANIL_ALL);
                                 return 1;
                              })
                           ))
                           .then(this.literal(LOADALL).executes(var0 -> {
                              DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().saveAll();
                              ChatUtil.sendChatMessage(USPESHNO_ZAGRUZIL_ALL);
                              return 1;
                           })))
                        .then(this.literal(SAVE).then(this.requiredArgument(NAME, StringArgumentType.word()).executes(var0 -> {
                           String var1x = (String)var0.getArgument(NAME5, String.class);
                           new ModuleConfig(DIMASIK_CONFIGS_CUSTOM3, var1x).save();
                           ChatUtil.sendChatMessage(var1x + "");
                           return 1;
                        }))))
                     .then(this.literal(LOAD).then(((RequiredArgumentBuilder)this.requiredArgument(NAME2, this.listArgumentType).executes(var0 -> {
                        String var1x = (String)var0.getArgument(NAME4, String.class);
                        new ModuleConfig(DIMASIK_CONFIGS_CUSTOM2, var1x).load();
                        ChatUtil.sendChatMessage(var1x + "");
                        return 1;
                     })).then(this.requiredArgument(MODULE, ModuleArgumentType.modules()).executes(var0 -> {
                        String var1x = (String)var0.getArgument(MODULE2, String.class);
                        String var2 = (String)var0.getArgument(NAME3, String.class);
                        Module var3 = null;

                        for (Module var5 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
                           if (var5.getName().equalsIgnoreCase(var1x)) {
                              var3 = var5;
                              break;
                           }
                        }

                        if (var3 != null) {
                           new ModuleConfig(DIMASIK_CONFIGS_CUSTOM, var2).loadModule(var3);
                           ChatUtil.sendChatMessage(var1x + var2);
                        } else {
                           ChatUtil.sendChatMessage(MODULE_NE_NAYDEN);
                        }

                        return 1;
                     })))))
                  .then(this.literal(DIR).executes(var0 -> {
                     String var1x = System.getenv(SYSTEMDRIVE2) == null ? Minecraft.getInstance().gameDirectory.toString() : System.getenv(SYSTEMDRIVE3);
                     File var2 = new File(var1x, DIMAS_DIMASIK_CONFIGS);
                     Util.getPlatform().openPath(var2.toPath());
                     ChatUtil.sendChatMessage(USPESHNO_OTKRYL_PAPKU);
                     return 1;
                  })))
               .then(this.literal(LIST).executes(var1x -> {
                  List<String> var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().listConfigs();
                  this.listArgumentType.setList(var2);
                  if (var2.isEmpty()) {
                     ChatUtil.sendChatMessage(U_VAS_OTSUTSTVUYUT);
                     return 1;
                  }

                  String var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().getCharacter().toString();

                  for (String var5 : var2) {
                     ChatUtil.sendChatMessage(formatEntry(var3, var5));
                  }

                  return 1;
               })))
            .then(this.literal(REMOVE).then(this.requiredArgument(CONFIG2, this.listArgumentType).executes(var1x -> {
               String var2 = (String)var1x.getArgument(CONFIG3, String.class);
               File var3 = resolveFile(var2);
               if (var3.exists()) {
                  if (var3.delete()) {
                     this.listArgumentType.setList(DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().listConfigs());
                     ChatUtil.sendChatMessage(var2 + "");
                  } else {
                     ChatUtil.sendChatMessage(NE_UDALOS_UDALIT);
                  }
               } else {
                  ChatUtil.sendChatMessage(DANNOGO_FAYLA_NE);
               }

               return 1;
            }))))
         .then(this.literal(RESET).executes(var0 -> {
            for (Module var2 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
               for (Setting var4 : var2.getSettingList()) {
                  if (var4 instanceof MultiChoiceSetting var5) {
                     var5.update();
                  } else if (var4 instanceof ItemListSetting var6) {
                     var6.applyValues();
                  } else {
                     resetSetting(var4);
                     if (var4 instanceof CheckboxSetting var7) {
                        var7.getKeyBind().setKey(-1);
                     }
                  }
               }

               if (var2.isEnabled()) {
                  var2.toggle();
               }

               var2.getKeyBind().setKey(-1);
            }

            return 1;
         }));
   }

   private static Component buildCommandComponent(String var0, int var1, String var2, String var3) {
      return Component.literal(var0)
         .setStyle(Style.EMPTY.withColor(var1).withBold(true).withClickEvent(new RunCommand(var2)).withHoverEvent(new ShowText(Component.literal(var3))));
   }

   public ConfigCommand() {
      super(CONFIG, CFG);
   }

   private static <T> void resetSetting(Setting<T> var0) {
      var0.setValue(var0.getDefaultValue());
   }

   private static Component formatEntry(String var0, String var1) {
      return Component.empty()
         .append(buildCommandComponent(TEXT_12, ColorHelper.packRgb(22, 251, 27), var0 + var1, var1 + ""))
         .append(Component.literal(TEXT_2))
         .append(buildCommandComponent(X, ColorHelper.packRgb(251, 22, 22), var0 + var1, var1 + ""))
         .append(Component.literal(TEXT_3))
         .append(Component.literal(var1));
   }

   public void onChatInit(ChatScreenInitEvent var1) {
      this.listArgumentType.setList(DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().listConfigs());
   }
}
