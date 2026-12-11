package dev.dimasik.client.system;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class BlockPosResolver {
   private static final int TEXT_1 = 8;
   private static final int TEXT_2 = 4;
   private static final double TEXT_3 = 0.29;
   private static final double TEXT_4 = 1.0;
   private static final double TEXT_5 = 1.8;
   private final Minecraft mc;
   private static final double amount = Double.MAX_VALUE;
   private static final double TEXT_6 = 0.5;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 0.5;
   private static final double TEXT_10 = 0.29;
   private static final double TEXT_11 = 0.29;
   private static final double TEXT_12 = 0.29;
   private static final double TEXT_13 = 1.8;
   private static final double TEXT_14 = 0.29;
   private static final double TEXT_15 = 0.5;
   private static final double TEXT_16 = 0.5;

   private boolean isValidPos(BlockPos var1) {
      if (this.mc.level != null && this.mc.level.hasChunk(var1.getX() >> 4, var1.getZ() >> 4)) {
         BlockState var2 = this.mc.level.getBlockState(var1);
         if (var2.getCollisionShape(this.mc.level, var1).isEmpty()) {
            return false;
         }

         double var3 = var1.getX() + TEXT_8;
         double var5 = var1.getZ() + TEXT_9;
         AABB var7 = new AABB(var3 - TEXT_10, var1.getY() + 1.0, var5 - TEXT_11, var3 + TEXT_12, var1.getY() + TEXT_13, var5 + TEXT_14);
         return this.mc.level.noCollision(this.mc.player, var7);
      } else {
         return false;
      }
   }

   public BlockPosResolver(Minecraft var1) {
      this.mc = var1;
   }

   private Optional<AbstractClientPlayer> findPlayer(String var1) {
      return this.mc.level == null
         ? Optional.empty()
         : this.mc.level.players().stream().filter(var1x -> var1x.getName().getString().equalsIgnoreCase(var1)).findFirst();
   }

   public CompletableFuture<Suggestions> suggest(SuggestionsBuilder var1) {
      if (this.mc.getConnection() == null) {
         return var1.buildFuture();
      }

      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      this.mc
         .getConnection()
         .getOnlinePlayers()
         .stream()
         .map(PlayerInfo::getProfile)
         .<String>map(GameProfile::name)
         .filter(var1x -> var1x != null && var1x.toLowerCase(Locale.ROOT).startsWith(var2))
         .distinct()
         .sorted(String.CASE_INSENSITIVE_ORDER)
         .forEach(var1::suggest);
      return var1.buildFuture();
   }

   public Optional<Vec3> resolveCenter(String var1) {
      return this.mc.player == null
         ? Optional.empty()
         : this.findPlayer(var1).map(this::findNearestPos).map(var0 -> new Vec3(var0.getX() + TEXT_15, var0.getY(), var0.getZ() + TEXT_16));
   }

   private BlockPos findNearestPos(AbstractClientPlayer var1) {
      BlockPos var2 = var1.blockPosition();
      BlockPos var3 = null;
      double var4 = amount;

      for (int var6 = -4; var6 <= 4; var6++) {
         for (int var7 = -8; var7 <= 8; var7++) {
            for (int var8 = -8; var8 <= 8; var8++) {
               BlockPos var9 = var2.offset(var7, var6, var8);
               if (this.isValidPos(var9)) {
                  double var10 = var9.getX() + TEXT_6;
                  double var12 = var9.getZ() + TEXT_7;
                  double var14 = var10 - var1.getX();
                  double var16 = var9.getY() - var1.getY();
                  double var18 = var12 - var1.getZ();
                  double var20 = var14 * var14 + var16 * var16 + var18 * var18;
                  if (var20 < var4) {
                     var3 = var9;
                     var4 = var20;
                  }
               }
            }
         }
      }

      return var3;
   }

   public boolean isValidPosition(Vec3 var1) {
      return this.mc.player != null && var1 != null && Double.isFinite(var1.x) && Double.isFinite(var1.y) && Double.isFinite(var1.z);
   }

   public void setPosition(Vec3 var1) {
      this.mc.player.setPos(var1.x, var1.y, var1.z);
   }

   public Optional<Vec3> resolvePosition(String var1) {
      return this.findPlayer(var1).map(Entity::position);
   }
}
