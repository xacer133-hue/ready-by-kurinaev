package dev.dimasik.client.system;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Module;
import java.util.concurrent.CompletableFuture;

public class ModuleArgumentType implements ArgumentType<String> {
   private static final String TEXT_1 = "\"";

   public String parse(StringReader var1) throws CommandSyntaxException {
      String var2 = var1.readString();
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().stream().filter(var1x -> var1x.getName().equals(var2.replace(TEXT_1, ""))).findFirst().get().getName();
   }

   public static ModuleArgumentType modules() {
      return new ModuleArgumentType();
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      for (Module var4 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
         if (var4.getName().toLowerCase().startsWith(var2.getRemaining().toLowerCase())) {
            var2.suggest(var4.getName() + "");
         }
      }

      return var2.buildFuture();
   }
}
