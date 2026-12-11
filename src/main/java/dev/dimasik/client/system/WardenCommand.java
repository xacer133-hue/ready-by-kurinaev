package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.AutoWarden;
import java.util.List;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class WardenCommand extends CommandBase {
   private static final String WARDEN = "warden";
   private static final String ADD = "add";
   private static final String ANARKHIYA = "анархия";
   private static final String REMOVE = "remove";
   private static final String ANARKHIYA2 = "анархия";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String MOZHNO_DOBAVIT_MAX = "Можно добавить максимум 10 анархий.";
   private static final String LIST_ANARKHIY_PUST = "Список анархий пуст.";
   private static final String LIST_ANARKHIY_OCHISCHEN = "Список анархий очищен.";
   private static final String ANARKHIYA3 = "анархия";
   private static final String ANARKHIYA4 = "анархия";

   private AutoWarden getAutoWarden() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoWarden();
   }

   private int clearList() {
      this.getAutoWarden().getIntegerList().clear();
      this.saveConfig();
      ChatUtil.sendChatMessage(LIST_ANARKHIY_OCHISCHEN);
      return 1;
   }

   private int removeBlock(int var1) {
      if (!this.getAutoWarden().getIntegerList().remove(Integer.valueOf(var1))) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      } else {
         this.saveConfig();
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private int listAnarchy() {
      List var1 = this.getAutoWarden().getIntegerList();
      if (var1.isEmpty()) {
         ChatUtil.sendChatMessage(LIST_ANARKHIY_PUST);
         return 1;
      } else {
         ChatUtil.sendChatMessage("" + var1.size() + var1);
         return 1;
      }
   }

   public WardenCommand() {
      super(WARDEN);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                  this.literal(ADD)
                     .then(
                        this.requiredArgument(ANARKHIYA, IntegerArgumentType.integer(1, 999)).executes(var1x -> this.add(IntegerArgumentType.getInteger(var1x, ANARKHIYA4)))
                     )
               ))
               .then(
                  this.literal(REMOVE)
                     .then(
                        this.requiredArgument(ANARKHIYA2, IntegerArgumentType.integer(1, 999)).executes(var1x -> this.removeBlock(IntegerArgumentType.getInteger(var1x, ANARKHIYA3)))
                     )
               ))
            .then(this.literal(LIST).executes(var1x -> this.listAnarchy())))
         .then(this.literal(CLEAR).executes(var1x -> this.clearList()));
   }

   private int add(int var1) {
      List var2 = this.getAutoWarden().getIntegerList();
      if (var2.contains(var1)) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      } else if (var2.size() >= 10) {
         ChatUtil.sendChatMessage(MOZHNO_DOBAVIT_MAX);
         return 1;
      } else {
         var2.add(var1);
         this.saveConfig();
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }
}
