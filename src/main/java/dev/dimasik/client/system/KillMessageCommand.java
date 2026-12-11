package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.KillMessage;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class KillMessageCommand extends CommandBase {
   private static final String KILL = "kill";
   private static final String ADD = "add";
   private static final String TEXT = "text";
   private static final String REMOVE = "remove";
   private static final String INDEX = "index";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String MESSAGE_UZHE_EST = "Сообщение уже есть или пустое.";
   private static final String LIST_KILL_SOOBSCHENIY = "Список kill-сообщений пуст. Добавь: .kill add <текст>";
   private static final String KILL_SOOBSCHENIYA_NIK = "Kill-сообщения (ник + текст):";
   private static final String N = "\n";
   private static final String TEXT_12 = ". ";
   private static final String INDEX2 = "index";
   private static final String TEXT2 = "text";

   private int addMessage(String var1) {
      KillMessage var2 = this.getKillMessage();
      if (!var2.addMessage(var1)) {
         ChatUtil.sendChatMessage(MESSAGE_UZHE_EST);
         return 1;
      } else {
         this.saveConfig();
         ChatUtil.sendChatMessage(var1.trim() + "");
         return 1;
      }
   }

   private int removeEntry(int var1) {
      KillMessage var2 = this.getKillMessage();
      if (!var2.removeMessage2(var1 - 1)) {
         ChatUtil.sendChatMessage("" + var1 + var2.getTextList().size());
         return 1;
      } else {
         this.saveConfig();
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(var1x -> this.listMessages()))
                  .then(
                     this.literal(ADD)
                        .then(
                           this.requiredArgument(TEXT, StringArgumentType.greedyString()).executes(var1x -> this.addMessage(StringArgumentType.getString(var1x, TEXT2)))
                        )
                  ))
               .then(
                  this.literal(REMOVE)
                     .then(this.requiredArgument(INDEX, IntegerArgumentType.integer(1)).executes(var1x -> this.removeEntry(IntegerArgumentType.getInteger(var1x, INDEX2))))
               ))
            .then(this.literal(LIST).executes(var1x -> this.listMessages())))
         .then(this.literal(CLEAR).executes(var1x -> this.clear()));
   }

   private int listMessages() {
      KillMessage var1 = this.getKillMessage();
      if (var1.getTextList().isEmpty()) {
         ChatUtil.sendChatMessage(LIST_KILL_SOOBSCHENIY);
         return 1;
      }

      StringBuilder var2 = new StringBuilder(KILL_SOOBSCHENIYA_NIK);
      int var3 = 1;

      for (String var5 : var1.getTextList()) {
         var2.append(N).append(var3++).append(TEXT_12).append(var5);
      }

      ChatUtil.sendChatMessage(var2.toString());
      return 1;
   }

   private int clear() {
      int var1 = this.getKillMessage().getTextList().size();
      this.getKillMessage().clear();
      this.saveConfig();
      ChatUtil.sendChatMessage(var1 + "");
      return 1;
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   private KillMessage getKillMessage() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getKillMessage();
   }

   public KillMessageCommand() {
      super(KILL);
   }
}
