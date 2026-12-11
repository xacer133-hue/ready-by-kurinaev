package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class MacroCommand extends CommandBase {
   private final ListArgumentType listArgumentType = new ListArgumentType();
   private final ListArgumentType listArgumentType2 = new ListArgumentType();
   private final EventListener<ChatScreenInitEvent> eventListener = this::onChatInit;
   private static final String MACRO = "macro";
   private static final String ADD = "add";
   private static final String KEY = "key";
   private static final String COMMAND = "command";
   private static final String REMOVE = "remove";
   private static final String KEY2 = "key";
   private static final String CLEAR = "clear";
   private static final String OCHISTIL_LIST_MAKROSOV = "Очистил список макросов.";
   private static final String KEY3 = "key";
   private static final String KEY4 = "key";
   private static final String COMMAND2 = "command";

   public MacroCommand() {
      super(MACRO);
   }

   public void onChatInit(ChatScreenInitEvent var1) {
      this.listArgumentType.setList(KeyNameMapper.map.keySet().stream().toList());
      this.listArgumentType2.setList(DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList().getKeyNames());
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
               this.literal(ADD).then(this.requiredArgument(KEY, this.listArgumentType).then(this.requiredArgument(COMMAND, StringArgumentType.greedyString()).executes(var0 -> {
                  String var1x = (String)var0.getArgument(KEY4, String.class);
                  String var2 = (String)var0.getArgument(COMMAND2, String.class);
                  int var3 = KeyNameMapper.map.get(var1x);
                  DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList().add(new NamedCounter(var2, var3));
                  ChatUtil.sendChatMessage(var1x + var2);
                  return 1;
               })))
            ))
            .then(this.literal(REMOVE).then(this.requiredArgument(KEY2, this.listArgumentType2).executes(var0 -> {
               String var1x = (String)var0.getArgument(KEY3, String.class);
               int var2 = KeyNameMapper.map.get(var1x);
               DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList().removeIf(var1xx -> var1xx.getCount() == var2);
               ChatUtil.sendChatMessage(var1x + "");
               return 1;
            }))))
         .then(this.literal(CLEAR).executes(var0 -> {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList().clear();
            ChatUtil.sendChatMessage(OCHISTIL_LIST_MAKROSOV);
            return 1;
         }));
   }
}
