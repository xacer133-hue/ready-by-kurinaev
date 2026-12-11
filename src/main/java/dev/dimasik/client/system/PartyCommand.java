package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class PartyCommand extends CommandBase {
   private static final String PARTY = "party";
   private static final String TRACE = "trace";
   private static final String CREATE = "create";
   private static final String JOIN = "join";
   private static final String LEAVE = "leave";
   private static final String DISBAND = "disband";
   private static final String MESSAGE = "message";
   private static final String NAME = "name";
   private static final String PASSWORD = "password";
   private static final String NAME2 = "name";
   private static final String PASSWORD2 = "password";
   private static final String NAME3 = "name";
   private static final String MESSAGE2 = "message";
   private static final String MANUAL_STATUS = "MANUAL_STATUS";
   private static final String ENABLED = "включён. ";
   private static final String DISABLED = "выключен. ";

   public PartyCommand() {
      super(PARTY);
   }

   private LiteralArgumentBuilder<ClientSuggestionProvider> buildSubcommand(String var1, boolean var2) {
      return (LiteralArgumentBuilder<ClientSuggestionProvider>)this.literal(var1)
         .then(
            ((RequiredArgumentBuilder)this.requiredArgument(NAME, StringArgumentType.word())
                  .executes(var1x -> IrcPartyManager.getManager().createOrJoin((String)var1x.getArgument(NAME3, String.class), "", var2) ? 1 : 0))
               .then(
                  this.requiredArgument(PASSWORD, StringArgumentType.word())
                     .executes(
                        var1x -> IrcPartyManager.getManager()
                              .createOrJoin((String)var1x.getArgument(NAME2, String.class), (String)var1x.getArgument(PASSWORD2, String.class), var2)
                           ? 1
                           : 0
                     )
               )
         );
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.literal(TRACE).executes(var0 -> {
         PartyTraceLogger.log(MANUAL_STATUS, IrcPartyManager.getManager().buildStateKey());
         ChatUtil.sendChatMessage((PartyTraceLogger.getEnabled() ? ENABLED : DISABLED) + IrcPartyManager.getManager().buildStateKey());
         return 1;
      }));
      var1.then(this.buildSubcommand(CREATE, true));
      var1.then(this.buildSubcommand(JOIN, false));
      var1.then(this.literal(LEAVE).executes(var0 -> IrcPartyManager.getManager().leaveParty() ? 1 : 0));
      var1.then(this.literal(DISBAND).executes(var0 -> IrcPartyManager.getManager().disband() ? 1 : 0));
      var1.then(
         this.requiredArgument(MESSAGE, StringArgumentType.greedyString())
            .executes(var0 -> IrcPartyManager.getManager().inviteMember((String)var0.getArgument(MESSAGE2, String.class)) ? 1 : 0)
      );
   }
}
