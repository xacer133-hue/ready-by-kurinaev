package dev.dimasik.client.system;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.Player;

public class PlayerArgumentType implements MinecraftAccess, ArgumentType<String> {
   private final PlayerArgumentType.PlayerSelectorScope playerSelectorScope;

   public String parse(StringReader var1) throws CommandSyntaxException {
      return var1.readUnquotedString();
   }

   public static PlayerArgumentType players(PlayerArgumentType.PlayerSelectorScope var0) {
      return new PlayerArgumentType(var0);
   }

   public PlayerArgumentType(PlayerArgumentType.PlayerSelectorScope var1) {
      this.playerSelectorScope = var1;
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      StringReader var3 = new StringReader(var2.getRemaining());
      if (this.playerSelectorScope == PlayerArgumentType.PlayerSelectorScope.ALL) {
         for (PlayerInfo var5 : mc.player.connection.getListedOnlinePlayers()) {
            if (NameValidator.getPattern().matcher(var5.getProfile().name()).matches()
               && var5.getProfile().name().toLowerCase().startsWith(var3.getString().toLowerCase())) {
               var2.suggest(var5.getProfile().name());
            }
         }
      } else {
         for (Player var7 : mc.level.players()) {
            if (var7.getGameProfile().name().toLowerCase().startsWith(var3.getString().toLowerCase())) {
               var2.suggest(var7.getGameProfile().name());
            }
         }
      }

      return var2.buildFuture();
   }

   public enum PlayerSelectorScope {
      ALL,
      NEARBY;
   }
}
