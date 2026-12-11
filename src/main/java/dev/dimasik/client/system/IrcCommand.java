package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class IrcCommand extends CommandBase {
   private static final long TEXT_12 = 2000000000L;
   private long time;
   private static final String IRC = "irc";
   private static final String STRING = "string";
   private static final String STRING2 = "string";
   private static final String MODULE_IRC_DISABLED = "Модуль IRC выключен.";
   private static final long TEXT_2 = 2000000000L;
   private static final long TEXT_3 = 999999L;
   private static final long TEXT_4 = 1000000L;

   public IrcCommand() {
      super(IRC);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.requiredArgument(STRING, StringArgumentType.greedyString()).executes(var1x -> {
         String var2 = (String)var1x.getArgument(STRING2, String.class);
         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getIRC().isEnabled()) {
            ChatUtil.sendChatMessage(MODULE_IRC_DISABLED);
            return 0;
         }

         long var3 = System.nanoTime();
         if (!RoleBadges.isEnabled() && this.time != 0L) {
            long var5 = TEXT_2 - (var3 - this.time);
            if (var5 > 0L) {
               long var7 = (var5 + TEXT_3) / TEXT_4;
               ChatUtil.sendChatMessage(var7 + "");
               return 0;
            }
         }

         if (!IrcPartyManager.getManager().sendMessage(var2)) {
            return 0;
         }

         if (!RoleBadges.isEnabled()) {
            this.time = var3;
         }

         return 1;
      }));
   }
}
