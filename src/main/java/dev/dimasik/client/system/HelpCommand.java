package dev.dimasik.client.system;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import java.util.Arrays;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class HelpCommand extends CommandBase {
   private static final String HELP2 = "help";
   private static final String KOMANDY_KLIENTA = "Команды клиента:";
   private static final String TEXT_12 = ", ";
   private static final String DESCRIPTION_OTSUTSTVUET2 = "Описание отсутствует";

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var0 -> {
         CommandManager var1x = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2();
         String var2 = var1x.getCharacter().toString();
         ChatUtil.sendChatMessage(KOMANDY_KLIENTA);
         ChatUtil.sendChatMessage(var2 + "");

         for (CommandBase var4 : var1x) {
            String var5 = var4.getTexts().length == 0 ? "" : String.join(TEXT_12, Arrays.stream(var4.getTexts()).map(var1xx -> var2 + var1xx).toList()) + "";
            String var6 = var4.getText2() != null && !var4.getText2().isBlank() ? var4.getText2() : DESCRIPTION_OTSUTSTVUET2;
            ChatUtil.sendChatMessage(var2 + var4.getText() + var5 + var6);
         }

         return 1;
      });
   }

   public HelpCommand() {
      super(HELP2);
   }
}
