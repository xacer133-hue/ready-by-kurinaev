package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.dimasik.client.DimasikClient;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class FriendCommand extends CommandBase {
   private final ListArgumentType listArgumentType = new ListArgumentType();
   private final EventListener<ChatScreenInitEvent> eventListener = this::updateSuggestions;
   private static final String FRIEND = "friend";
   private static final String ADD = "add";
   private static final String NAME = "name";
   private static final String FAKENAME = "fakeName";
   private static final String REMOVE = "remove";
   private static final String NAME2 = "name";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String NAME3 = "name";
   private static final String OCHISTIL_LIST_FRIENDS = "Очистил список друзей.";
   private static final String TEXT_12 = " -> ";
   private static final String PROTECTED = "Protected";
   private static final String TEXT_2 = ", ";
   private static final String LIST_FRIENDS_PUST = "Список друзей пуст.";
   private static final String NAME4 = "name";
   private static final String FAKENAME2 = "fakeName";

   private void saveFriends() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getFriendConfig().save();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                  this.literal(ADD)
                     .then(
                        ((RequiredArgumentBuilder)this.requiredArgument(NAME, PlayerArgumentType.players(PlayerArgumentType.PlayerSelectorScope.ALL))
                              .executes(var1x -> this.addFriend(var1x, null)))
                           .then(
                              this.requiredArgument(FAKENAME, StringArgumentType.greedyString())
                                 .executes(var1x -> this.addFriend(var1x, StringArgumentType.getString(var1x, FAKENAME2)))
                           )
                     )
               ))
               .then(this.literal(REMOVE).then(this.requiredArgument(NAME2, this.listArgumentType).executes(var1x -> {
                  String var2 = (String)var1x.getArgument(NAME4, String.class);
                  DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().removeIf(var1xx -> var1xx.getText().equalsIgnoreCase(var2));
                  this.saveFriends();
                  ChatUtil.sendChatMessage(var2 + "");
                  return 1;
               }))))
            .then(this.literal(LIST).executes(var0 -> {
               StringBuilder var1x = new StringBuilder();

               for (NameAlias var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList()) {
                  var1x.append(var3.getText()).append(TEXT_12).append(var3.hasAlias() ? var3.getText2() : PROTECTED);
                  if (var3 != DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().getLast()) {
                     var1x.append(TEXT_2);
                  }
               }

               if (var1x.isEmpty()) {
                  ChatUtil.sendChatMessage(LIST_FRIENDS_PUST);
               } else {
                  ChatUtil.sendChatMessage(var1x.toString());
               }

               return 1;
            })))
         .then(this.literal(CLEAR).executes(var1x -> {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().clear();
            this.saveFriends();
            ChatUtil.sendChatMessage(OCHISTIL_LIST_FRIENDS);
            return 1;
         }));
   }

   public FriendCommand() {
      super(FRIEND);
   }

   public void updateSuggestions(ChatScreenInitEvent var1) {
      this.listArgumentType.setList(DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().getNames());
   }

   private int addFriend(CommandContext<ClientSuggestionProvider> var1, String var2) {
      String var3 = (String)var1.getArgument(NAME3, String.class);
      DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().addAlias(var3, var2);
      this.saveFriends();
      if (var2 != null && !var2.isBlank()) {
         ChatUtil.sendChatMessage(var3 + var2);
      } else {
         ChatUtil.sendChatMessage(var3 + "");
      }

      return 1;
   }
}
