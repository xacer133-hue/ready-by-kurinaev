package dev.dimasik.client.system;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;

public class CoordinateArgument implements MinecraftAccess, ArgumentType<Integer> {
   private final CoordinateArgument.CoordinateAxis coordinateAxis;

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      if (this.coordinateAxis == CoordinateArgument.CoordinateAxis.X) {
         var2.suggest((int)Math.round(mc.player.getX()));
      } else if (this.coordinateAxis == CoordinateArgument.CoordinateAxis.Y) {
         var2.suggest((int)Math.round(mc.player.getY()));
      } else {
         var2.suggest((int)Math.round(mc.player.getZ()));
      }

      return var2.buildFuture();
   }

   public CoordinateArgument(CoordinateArgument.CoordinateAxis var1) {
      this.coordinateAxis = var1;
   }

   public Integer parse(StringReader var1) throws CommandSyntaxException {
      return var1.readInt();
   }

   public static CoordinateArgument coordinate(CoordinateArgument.CoordinateAxis var0) {
      return new CoordinateArgument(var0);
   }

   public enum CoordinateAxis {
      X,
      Y,
      Z;
   }
}
