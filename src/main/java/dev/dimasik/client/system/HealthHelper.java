package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import lombok.Generated;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.ScoreHolder;

public final class HealthHelper implements MinecraftAccess {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private HealthHelper() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static float getEntityHealth(LivingEntity var0) {
      float var1 = var0.getHealth();
      ScoreHolder var2 = ScoreHolder.forNameOnly(var0.getScoreboardName());
      if (mc.level.getScoreboard().getDisplayObjective(DisplaySlot.BELOW_NAME) != null && var0 instanceof Player var3) {
         ScoreAccess var4 = mc.level
            .getScoreboard()
            .getOrCreatePlayerScore(var2, mc.level.getScoreboard().getDisplayObjective(DisplaySlot.BELOW_NAME));
         if (mc.getCurrentServer() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getScoreboardHP().isEnabled()) {
            var1 = var4.get();
         }
      }

      return var1;
   }
}
