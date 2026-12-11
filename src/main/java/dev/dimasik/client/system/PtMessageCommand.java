package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.KillMessage;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class PtMessageCommand extends CommandBase {
   private static final String PT = "pt";
   private static final String ADD = "add";
   private static final String TEXT = "text";
   private static final String REMOVE = "remove";
   private static final String INDEX = "index";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String MESSAGE_UZHE_EST = "Сообщение уже есть или пустое.";
   private static final String LIST_PT_SOOBSCHENIY = "Список pt-сообщений пуст. Добавь: .pt add <текст>";
   private static final String PT_SOOBSCHENIYA_NIK = "Pt-сообщения (ник + текст):";
   private static final String N = "\n";
   private static final String TEXT_12 = ". ";
   private static final String INDEX2 = "index";
   private static final String TEXT2 = "text";

   private int listMessages() {
      KillMessage var1 = this.getKillMessage();
      if (var1.getTextList2().isEmpty()) {
         ChatUtil.sendChatMessage(LIST_PT_SOOBSCHENIY);
         return 1;
      }

      StringBuilder var2 = new StringBuilder(PT_SOOBSCHENIYA_NIK);
      int var3 = 1;

      for (String var5 : var1.getTextList2()) {
         var2.append(N).append(var3++).append(TEXT_12).append(var5);
      }

      ChatUtil.sendChatMessage(var2.toString());
      return 1;
   }

   private int removeMessage(int var1) {
      KillMessage var2 = this.getKillMessage();
      if (!var2.removeMessage(var1 - 1)) {
         ChatUtil.sendChatMessage("" + var1 + var2.getTextList2().size());
         return 1;
      } else {
         this.saveConfig();
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private KillMessage getKillMessage() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getKillMessage();
   }

   public PtMessageCommand() {
      super(PT);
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
                     .then(this.requiredArgument(INDEX, IntegerArgumentType.integer(1)).executes(var1x -> this.removeMessage(IntegerArgumentType.getInteger(var1x, INDEX2))))
               ))
            .then(this.literal(LIST).executes(var1x -> this.listMessages())))
         .then(this.literal(CLEAR).executes(var1x -> this.clearMessages()));
   }

   private int addMessage(String var1) {
      KillMessage var2 = this.getKillMessage();
      if (!var2.addPattern(var1)) {
         ChatUtil.sendChatMessage(MESSAGE_UZHE_EST);
         return 1;
      } else {
         this.saveConfig();
         ChatUtil.sendChatMessage(var1.trim() + "");
         return 1;
      }
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   private int clearMessages() {
      int var1 = this.getKillMessage().getTextList2().size();
      this.getKillMessage().clear2();
      this.saveConfig();
      ChatUtil.sendChatMessage(var1 + "");
      return 1;
   }
}
