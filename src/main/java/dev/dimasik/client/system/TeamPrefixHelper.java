package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.PlayerTeam;

public final class TeamPrefixHelper {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static Component getTeamPrefix(Player var0) {
      PlayerTeam var1 = var0.getTeam();
      return (Component)(var1 != null ? var1.getPlayerPrefix() : Component.empty());
   }

   @Generated
   private TeamPrefixHelper() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }
}
