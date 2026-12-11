package dev.dimasik.client.system;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class UnhookCommand extends CommandBase {
   private static final String UNHOOK = "unhook";

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var0 -> {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().buildReport();
         return 1;
      });
   }

   public UnhookCommand() {
      super(UNHOOK);
   }
}
