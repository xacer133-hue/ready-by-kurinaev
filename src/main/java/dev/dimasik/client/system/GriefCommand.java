package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.AutoJoiner;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class GriefCommand extends CommandBase {
   private static final String RCT = "rct";
   private static final String GRIEF = "grief";
   private static final String GRIEF2 = "grief";
   private static final String GRIF_NE_NAYDEN = "Гриф не найден!";

   public GriefCommand() {
      super(RCT);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var0 -> {
         AutoJoiner var1x = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoJoiner();
         AutoJoiner.AutoJoinTarget var2 = AutoJoiner.findTarget();
         if (var2 != null) {
            if (!var1x.joinServer(var2)) {
               ChatUtil.sendChatMessage(var2.number() + "");
               return 1;
            } else {
               ChatUtil.sendChatMessage(var2.category().name() + var2.number());
               return 1;
            }
         } else {
            int var3 = AutoJoiner.parseObjective();
            if (var3 == -1) {
               ChatUtil.sendChatMessage(GRIF_NE_NAYDEN);
               return 1;
            } else if (!var1x.joinHub(var3)) {
               ChatUtil.sendChatMessage(var3 + "");
               return 1;
            } else {
               ChatUtil.sendChatMessage(var3 + "");
               return 1;
            }
         }
      });
      var1.then(this.requiredArgument(GRIEF, IntegerArgumentType.integer(1, 96)).executes(var0 -> {
         int var1x = IntegerArgumentType.getInteger(var0, GRIEF2);
         AutoJoiner var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoJoiner();
         if (!var2.joinHub(var1x)) {
            ChatUtil.sendChatMessage(var1x + "");
            return 1;
         } else {
            ChatUtil.sendChatMessage(var1x + "");
            return 1;
         }
      }));
   }
}
