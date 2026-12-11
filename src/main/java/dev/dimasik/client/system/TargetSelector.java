package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lombok.Generated;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public final class TargetSelector implements MinecraftAccess {
   private static final String UMNAYA = "Умная";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";
   private static final String DISTANCE = "Дистанция";
   private static final String ARMOR = "Броня";

   private static boolean isValidTarget(LivingEntity var0, float var1) {
      if (var0 instanceof Player var2 && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot().playerList.contains(var2)) {
         return false;
      } else {
         return !var0.isAlive() ? false : var0.distanceTo(mc.player) <= var1;
      }
   }

   @Generated
   private TargetSelector() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static List<LivingEntity> findTargets3(float var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return new ArrayList<>(findTargets(var0, var1, var2, var3, var4));
   }

   private static List<LivingEntity> findTargets(float var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      ArrayList var5 = new ArrayList();

      for (Entity var7 : mc.level.entitiesForRendering()) {
         if (var7 != mc.player && !(var7 instanceof LivingEntity var8 && !isValidTarget(var8, var0))) {
            if (ProtectedPlayerName.hasText()) {
               if (var7 instanceof Player var10 && ProtectedPlayerName.isProtected(var10)) {
                  var5.add(var10);
               }
            } else if (var7 instanceof Player var11) {
               if (DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var11.getGameProfile().name())) {
                  if (var3) {
                     var5.add(var11);
                  }
               } else if (var11.getArmorValue() == 0) {
                  if (var2) {
                     var5.add(var11);
                  }
               } else if (var1) {
                  var5.add(var11);
               }
            } else if (var7 instanceof Mob var9 && var4) {
               var5.add(var9);
            }
         }
      }

      return var5;
   }

   public static LivingEntity selectTarget(LivingEntity var0, float var1, boolean var2, boolean var3, boolean var4, boolean var5, MultiChoiceSetting var6) {
      return var6.matchesOption(UMNAYA)
         ? findTargets(var1, var2, var3, var4, var5)
            .stream()
            .min(
               Comparator.<LivingEntity, Boolean>comparing(var1x -> var1x != var0)
                  .thenComparingDouble(LivingEntity::getArmorValue)
                  .thenComparingDouble(HealthHelper::getEntityHealth)
                  .thenComparingDouble(var0x -> var0x.distanceTo(mc.player))
                  .thenComparingInt(Entity::getId)
            )
            .orElse(null)
         : findTargets(var1, var2, var3, var4, var5)
            .stream()
            .min(
               Comparator.<LivingEntity, Boolean>comparing(var1x -> var1x != var0)
                  .thenComparingDouble(
                     var1x -> var6.matchesOption(DISTANCE)
                        ? var1x.distanceTo(mc.player)
                        : (var6.matchesOption(ARMOR) ? var1x.getArmorValue() : HealthHelper.getEntityHealth(var1x))
                  )
                  .thenComparingInt(Entity::getId)
            )
            .orElse(null);
   }
}
