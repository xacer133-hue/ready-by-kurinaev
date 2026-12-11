package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.Module;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class BindCommand extends CommandBase {
   private static final String BIND = "bind";
   private static final String B = "b";
   private static final String ADD = "add";
   private static final String MODULE = "module";
   private static final String KEY = "key";
   private static final String REMOVE = "remove";
   private static final String TARGET = "target";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String NELZYA_UDALIT_BIND = "Нельзя удалить бинд модуля ClickGui.";
   private static final String TEXT_16 = ", ";
   private static final String U_VAS_OTSUTSTVUYUT = "У вас отсутствуют установленные бинды.";
   private static final String LIST_BINDOV = "Список биндов:";
   private static final String NO_BINDOV_DLYA = "Нет биндов для удаления. Бинд ClickGui сохранён.";
   private static final String TEXT_2 = "\"";
   private static final String TEXT_3 = " ";
   private static final String TEXT_4 = "_";
   private static final String TEXT_5 = "-";
   private static final String TEXT_6 = "\"";
   private static final String TEXT_7 = " ";
   private static final String TEXT_8 = "_";
   private static final String TEXT_9 = "-";
   private static final String TEXT_10 = "_";
   private static final String CTRL = "CTRL";
   private static final String CONTROL = "CONTROL";
   private static final String RCTRL = "RCTRL";
   private static final String RIGHTCTRL = "RIGHTCTRL";
   private static final String RIGHT_CTRL = "RIGHT_CTRL";
   private static final String SHIFT = "SHIFT";
   private static final String LSHIFT = "LSHIFT";
   private static final String RSHIFT = "RSHIFT";
   private static final String RIGHTSHIFT = "RIGHTSHIFT";
   private static final String ALT = "ALT";
   private static final String LALT = "LALT";
   private static final String RALT = "RALT";
   private static final String RIGHTALT = "RIGHTALT";
   private static final String WIN = "WIN";
   private static final String WINDOWS = "WINDOWS";
   private static final String SUPER = "SUPER";
   private static final String ESC = "ESC";
   private static final String DEL = "DEL";
   private static final String INS = "INS";
   private static final String RETURN = "RETURN";
   private static final String PGUP = "PGUP";
   private static final String PGDOWN = "PGDOWN";
   private static final String PGDN = "PGDN";
   private static final String CAPS = "CAPS";
   private static final String NUMLOCK = "NUMLOCK";
   private static final String SCROLLLOCK = "SCROLLLOCK";
   private static final String PRINTSCREEN = "PRINTSCREEN";
   private static final String PRTSC = "PRTSC";
   private static final String ARROW_UP = "ARROW_UP";
   private static final String ARROW_DOWN = "ARROW_DOWN";
   private static final String ARROW_LEFT = "ARROW_LEFT";
   private static final String ARROW_RIGHT = "ARROW_RIGHT";
   private static final String LEFT_CONTROL = "LEFT_CONTROL";
   private static final String RIGHT_CONTROL = "RIGHT_CONTROL";
   private static final String LEFT_SHIFT = "LEFT_SHIFT";
   private static final String RIGHT_SHIFT = "RIGHT_SHIFT";
   private static final String LEFT_ALT = "LEFT_ALT";
   private static final String RIGHT_ALT = "RIGHT_ALT";
   private static final String LEFT_SUPER = "LEFT_SUPER";
   private static final String ESCAPE = "ESCAPE";
   private static final String DELETE = "DELETE";
   private static final String INSERT = "INSERT";
   private static final String ENTER = "ENTER";
   private static final String PAGE_UP = "PAGE_UP";
   private static final String PAGE_DOWN = "PAGE_DOWN";
   private static final String CAPS_LOCK = "CAPS_LOCK";
   private static final String NUM_LOCK = "NUM_LOCK";
   private static final String SCROLL_LOCK = "SCROLL_LOCK";
   private static final String PRINT_SCREEN = "PRINT_SCREEN";
   private static final String UP = "UP";
   private static final String DOWN = "DOWN";
   private static final String LEFT = "LEFT";
   private static final String RIGHT = "RIGHT";
   private static final String NONE = "NONE";
   private static final String GLFW_KEY = "GLFW_KEY_";
   private static final String GLFW_KEY2 = "GLFW_KEY_";
   private static final String GLFW_KEY3 = "GLFW_KEY_";
   private static final String GLFW_KEY4 = "GLFW_KEY_";
   private static final String TEXT_11 = " ";
   private static final String TEXT_12 = "\"";
   private static final String TEXT_13 = " ";
   private static final String TEXT_14 = "_";
   private static final String TEXT_15 = "-";
   private static final String CLICKGUI = "ClickGui";
   private static final String TARGET2 = "target";
   private static final String MODULE2 = "module";
   private static final String KEY2 = "key";

   private void suggest(SuggestionsBuilder var1, String var2, String var3, boolean var4) {
      if (this.normalizeName(var3).startsWith(var2)) {
         String var5 = var3.contains(TEXT_11) ? var3 + "" : var3;
         if (var4) {
            var5 = var5 + "";
         }

         var1.suggest(var5);
      }
   }

   private CompletableFuture<Suggestions> suggest2(SuggestionsBuilder var1) {
      String var2 = this.normalizeName(var1.getRemaining());

      for (Module var4 : this.getModuleManager()) {
         this.suggest(var1, var2, var4.getName(), true);
         String var5 = var4.getClass().getSimpleName();
         if (!var5.equalsIgnoreCase(var4.getName())) {
            this.suggest(var1, var2, var5, true);
         }
      }

      return var1.buildFuture();
   }

   private int removeBind(String var1) {
      Module var2 = this.findModule(var1);
      if (var2 != null) {
         if (this.isClickGuiModule(var2)) {
            ChatUtil.sendChatMessage(NELZYA_UDALIT_BIND);
            return 1;
         } else if (var2.getKeyBind().getKey() == -1) {
            ChatUtil.sendChatMessage(var2.getName() + "");
            return 1;
         } else {
            String var8 = this.getKeyName(var2.getKeyBind().getKey());
            var2.getKeyBind().setKey(-1);
            this.saveConfigs();
            ChatUtil.sendChatMessage(var2.getName() + var8);
            return 1;
         }
      } else {
         int var3 = this.parseKey(var1);
         if (var3 == -1) {
            ChatUtil.sendChatMessage(var1 + "");
            return 1;
         }

         ArrayList var4 = new ArrayList();
         boolean var5 = false;

         for (Module var7 : this.getModuleManager()) {
            if (var7.getKeyBind().getKey() == var3) {
               if (this.isClickGuiModule(var7)) {
                  var5 = true;
               } else {
                  var7.getKeyBind().setKey(-1);
                  var4.add(var7.getName());
               }
            }
         }

         if (var4.isEmpty()) {
            if (var5) {
               ChatUtil.sendChatMessage(this.getKeyName(var3) + "");
            } else {
               ChatUtil.sendChatMessage(this.getKeyName(var3) + "");
            }

            return 1;
         } else {
            this.saveConfigs();
            ChatUtil.sendChatMessage(this.getKeyName(var3) + String.join(TEXT_16, var4));
            return 1;
         }
      }
   }

   private String normalizeKeyName(String var1) {
      return var1.trim().replace(TEXT_2, "").replace(TEXT_3, "").replace(TEXT_4, "").replace(TEXT_5, "").toLowerCase(Locale.ROOT);
   }

   private String normalizeName(String var1) {
      return var1.trim().toLowerCase(Locale.ROOT).replace(TEXT_12, "").replace(TEXT_13, "").replace(TEXT_14, "").replace(TEXT_15, "");
   }

   private int clearBinds() {
      int var1 = 0;

      for (Module var3 : this.getModuleManager()) {
         if (!this.isClickGuiModule(var3) && var3.getKeyBind().getKey() != -1) {
            var3.getKeyBind().setKey(-1);
            var1++;
         }
      }

      if (var1 == 0) {
         ChatUtil.sendChatMessage(NO_BINDOV_DLYA);
         return 1;
      } else {
         this.saveConfigs();
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private boolean isClickGuiModule(Module var1) {
      return var1 == this.getModuleManager().getClickGui() || var1.getName().equalsIgnoreCase(CLICKGUI);
   }

   private String getKeyName(int var1) {
      if (var1 == -1) {
         return NONE;
      }

      for (Field var5 : InputConstants.class.getFields()) {
         if (var5.getName().startsWith(GLFW_KEY) && var5.getType() == int.class && Modifier.isStatic(var5.getModifiers())) {
            try {
               if (var5.getInt(null) == var1) {
                  return var5.getName().substring(GLFW_KEY2.length());
               }
            } catch (IllegalAccessException var7) {
            }
         }
      }

      return String.valueOf(var1);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(
         this.literal(ADD)
            .then(
               this.requiredArgument(MODULE, StringArgumentType.string())
                  .suggests((var1x, var2) -> this.suggest2(var2))
                  .then(this.requiredArgument(KEY, StringArgumentType.word()).suggests((var1x, var2) -> this.suggestKeys(var2)).executes(var1x -> {
                     String var2 = StringArgumentType.getString(var1x, MODULE2);
                     String var3 = StringArgumentType.getString(var1x, KEY2);
                     return this.bindKey(var2, var3);
                  }))
            )
      );
      var1.then(this.literal(REMOVE).then(this.requiredArgument(TARGET, StringArgumentType.string()).suggests((var1x, var2) -> this.suggest(var2)).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, TARGET2);
         return this.removeBind(var2);
      })));
      var1.then(this.literal(LIST).executes(var1x -> this.listBinds()));
      var1.then(this.literal(CLEAR).executes(var1x -> this.clearBinds()));
   }

   public BindCommand() {
      super(BIND, B);
   }

   private ModuleManager getModuleManager() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
   }

   private int bindKey(String var1, String var2) {
      Module var3 = this.findModule(var1);
      if (var3 == null) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      } else {
         int var4 = this.parseKey(var2);
         if (var4 == -1) {
            ChatUtil.sendChatMessage(var2 + "");
            return 1;
         } else {
            var3.getKeyBind().setKey(var4);
            this.saveConfigs();
            ChatUtil.sendChatMessage(var3.getName() + this.getKeyName(var4));
            return 1;
         }
      }
   }

   private int listBinds() {
      List var1 = this.getModuleManager()
         .stream()
         .filter(var0 -> var0.getKeyBind().getKey() != -1)
         .sorted(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER))
         .toList();
      if (var1.isEmpty()) {
         ChatUtil.sendChatMessage(U_VAS_OTSUTSTVUYUT);
         return 1;
      }

      ChatUtil.sendChatMessage(LIST_BINDOV);

      for (Module var3 : (Iterable<Module>) (Iterable) var1) {
         ChatUtil.sendChatMessage(var3.getName() + KeyNames.getKeyName(var3.getKeyBind().getKey()));
      }

      return 1;
   }

   private void saveConfigs() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().loadConfig();
   }

   private int parseKey(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toUpperCase(Locale.ROOT).replace(TEXT_6, "").replace(TEXT_7, TEXT_8).replace(TEXT_9, TEXT_10);

         var2 = switch (var2) {
            case CTRL, CONTROL -> LEFT_CONTROL;
            case RCTRL, RIGHTCTRL, RIGHT_CTRL -> RIGHT_CONTROL;
            case SHIFT, LSHIFT -> LEFT_SHIFT;
            case RSHIFT, RIGHTSHIFT -> RIGHT_SHIFT;
            case ALT, LALT -> LEFT_ALT;
            case RALT, RIGHTALT -> RIGHT_ALT;
            case WIN, WINDOWS, SUPER -> LEFT_SUPER;
            case ESC -> ESCAPE;
            case DEL -> DELETE;
            case INS -> INSERT;
            case RETURN -> ENTER;
            case PGUP -> PAGE_UP;
            case PGDOWN, PGDN -> PAGE_DOWN;
            case CAPS -> CAPS_LOCK;
            case NUMLOCK -> NUM_LOCK;
            case SCROLLLOCK -> SCROLL_LOCK;
            case PRINTSCREEN, PRTSC -> PRINT_SCREEN;
            case ARROW_UP -> UP;
            case ARROW_DOWN -> DOWN;
            case ARROW_LEFT -> LEFT;
            case ARROW_RIGHT -> RIGHT;
            default -> var2;
         };

         try {
            Field var7 = InputConstants.class.getField(var2 + "");
            return var7.getType() == int.class && Modifier.isStatic(var7.getModifiers()) ? var7.getInt(null) : -1;
         } catch (ReflectiveOperationException var5) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private CompletableFuture<Suggestions> suggest(SuggestionsBuilder var1) {
      String var2 = this.normalizeName(var1.getRemaining());

      for (Module var4 : this.getModuleManager()) {
         if (var4.getKeyBind().getKey() != -1) {
            this.suggest(var1, var2, var4.getName(), false);
            String var5 = var4.getClass().getSimpleName();
            if (!var5.equalsIgnoreCase(var4.getName())) {
               this.suggest(var1, var2, var5, false);
            }

            String var6 = this.getKeyName(var4.getKeyBind().getKey());
            if (this.normalizeName(var6).startsWith(var2)) {
               var1.suggest(var6);
            }
         }
      }

      return var1.buildFuture();
   }

   private CompletableFuture<Suggestions> suggestKeys(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toUpperCase(Locale.ROOT);

      for (Field var6 : InputConstants.class.getFields()) {
         if (var6.getName().startsWith(GLFW_KEY3) && var6.getType() == int.class && Modifier.isStatic(var6.getModifiers())) {
            String var7 = var6.getName().substring(GLFW_KEY4.length());
            if (var7.startsWith(var2)) {
               var1.suggest(var7);
            }
         }
      }

      return var1.buildFuture();
   }

   private Module findModule(String var1) {
      String var2 = this.normalizeKeyName(var1);

      for (Module var4 : this.getModuleManager()) {
         String var5 = this.normalizeKeyName(var4.getName());
         String var6 = this.normalizeKeyName(var4.getClass().getSimpleName());
         if (var5.equals(var2) || var6.equals(var2)) {
            return var4;
         }
      }

      return null;
   }
}
