package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class HClipCommand extends CommandBase {
   private static final double TEXT_12 = 100.0;
   private static final double TEXT_2 = 0.01;
   private static final String HCLIP = "hclip";
   private static final String DISTANCE = "distance";
   private static final double TEXT_3 = 10000.0;
   private static final String DISTANCE2 = "distance";

   public HClipCommand() {
      super(HCLIP);
   }

   private void executeClip(double var1, double var3) {
      if (MinecraftAccess.mc.player != null) {
         if (Double.isFinite(var1) && Double.isFinite(var3)) {
            MinecraftAccess.mc.player.setPos(var1, MinecraftAccess.mc.player.getY(), var3);
         }
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.requiredArgument(DISTANCE, DoubleArgumentType.doubleArg(1.0, TEXT_3)).executes(var1x -> {
         if (MinecraftAccess.mc.player == null) {
            return 0;
         }

         double var2 = DoubleArgumentType.getDouble(var1x, DISTANCE2);
         if (!Double.isFinite(var2)) {
            return 0;
         }

         double var4 = Math.toRadians(MinecraftAccess.mc.player.getYRot());
         double var6 = MinecraftAccess.mc.player.getX() - Math.sin(var4) * var2;
         double var8 = MinecraftAccess.mc.player.getZ() + Math.cos(var4) * var2;
         this.executeClip(var6, var8);
         return 1;
      }));
   }
}
