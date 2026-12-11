package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.math.NumberUtils;

public class VClipCommand extends CommandBase {
   private static final String VCLIP = "vclip";
   private static final String UP = "up";
   private static final String DOWN = "down";
   private static final float TEXT_12 = 1000.0F;
   private static final String UP2 = "up";
   private static final String DOWN2 = "down";
   private static final String VALUE = "value";
   private static final String VALUE2 = "value";
   private static final String DOWN3 = "down";
   private static final String UP3 = "up";

   private float getTargetY(BlockPos var1, boolean var2) {
      int var3 = var2 ? 1 : -1;
      int var4 = var2 ? MinecraftAccess.mc.level.getMaxY() - var1.getY() : MinecraftAccess.mc.level.getMinY() - var1.getY();
      int var5 = var2 ? 1 : -1;
      boolean var6 = false;

      for (int var7 = var3; var2 ? var7 < var4 : var7 > var4; var7 += var5) {
         BlockPos var8 = var1.offset(0, var7, 0);
         BlockPos var9 = var8.above();
         BlockState var10 = MinecraftAccess.mc.level.getBlockState(var8);
         BlockState var11 = MinecraftAccess.mc.level.getBlockState(var9);
         if (!var2 && var10.is(Blocks.BEDROCK)) {
            return 0.0F;
         }

         boolean var12 = var10.isAir();
         boolean var13 = var11.isAir();
         if (!var12) {
            var6 = true;
         } else if (!var13) {
            var6 = true;
         } else if (var6) {
            return var7;
         }
      }

      return 0.0F;
   }

   private void clip(float var1, boolean var2) {
      int var3 = this.computeSteps(var1);

      for (int var4 = 0; var4 < 10; var4++) {
         MinecraftAccess.mc
            .player
            .connection
            .send(
               new Pos(
                  MinecraftAccess.mc.player.getX(),
                  MinecraftAccess.mc.player.getY(),
                  MinecraftAccess.mc.player.getZ(),
                  MinecraftAccess.mc.player.onGround(),
                  MinecraftAccess.mc.player.horizontalCollision
               )
            );
      }

      double var7 = MinecraftAccess.mc.player.getY() + var1;

      for (int var6 = 0; var6 < 10; var6++) {
         MinecraftAccess.mc.player.setDeltaMovement(Vec3.ZERO);
         MinecraftAccess.mc
            .player
            .connection
            .send(
               new Pos(
                  MinecraftAccess.mc.player.getX(),
                  var7,
                  MinecraftAccess.mc.player.getZ(),
                  MinecraftAccess.mc.player.onGround(),
                  MinecraftAccess.mc.player.horizontalCollision
               )
            );
         MinecraftAccess.mc.player.setPos(MinecraftAccess.mc.player.getX(), var7, MinecraftAccess.mc.player.getZ());
      }
   }

   public VClipCommand() {
      super(VCLIP);
   }

   private int computeSteps(float var1) {
      return Math.max((int)(Math.abs(var1) / TEXT_12), 3);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(this.literal(UP2).executes(var1x -> {
         this.executeClip(UP3, 0.0F);
         return 1;
      }))).then(this.literal(DOWN2).executes(var1x -> {
         this.executeClip(DOWN3, 0.0F);
         return 1;
      }))).then(this.requiredArgument(VALUE, IntegerArgumentType.integer()).executes(var1x -> {
         int var2 = (Integer)var1x.getArgument(VALUE2, Integer.class);
         this.executeClip("", var2);
         return 1;
      }));
   }

   private float parseOffset(String var1) {
      return NumberUtils.isParsable(var1) ? Float.parseFloat(var1) : 0.0F;
   }

   private void executeClip(String var1, float var2) {
      if (MinecraftAccess.mc.player != null && MinecraftAccess.mc.level != null) {
         BlockPos var3 = MinecraftAccess.mc.player.blockPosition();

         float var4 = switch (var1) {
            case UP -> this.getTargetY(var3, true);
            case DOWN -> this.getTargetY(var3, false);
            default -> var2;
         };
         if (var4 != 0.0F) {
            this.clip(var4, false);
         }
      }
   }
}
