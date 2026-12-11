package dev.dimasik.client.system;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public final class LevelSearchUtil implements MinecraftAccess {
   public static final int TEXT_1 = -2070;
   public static final int TEXT_2 = -1921;
   public static final int TEXT_3 = -2076;
   public static final int TEXT_4 = -1929;
   public static final int TEXT_5 = -60;
   public static final int TEXT_6 = -35;
   private static final String MINECRAFT_OVERWORLD = "minecraft:overworld";
   private static final double TEXT_7 = -2070.0;
   private static final double TEXT_8 = -1921.0;
   private static final double TEXT_9 = -2076.0;
   private static final double TEXT_10 = -1929.0;
   private static final double TEXT_11 = -2070.0;
   private static final double TEXT_12 = -2076.0;
   private static final double TEXT_13 = -1921.0;
   private static final double TEXT_14 = -1929.0;
   private static final double TEXT_15 = 10.0;
   private static final double TEXT_16 = 10.0;
   private static final double TEXT_17 = 10.0;
   private static final double TEXT_18 = 10.0;

   public static boolean isInRegion(BlockPos var0) {
      return var0.getY() >= -60 && var0.getY() <= -35 && var0.getX() >= -2070 && var0.getX() <= -1921 && var0.getZ() >= -2076 && var0.getZ() <= -1929;
   }

   public static boolean isSearchableLevel() {
      return mc.player != null && mc.level != null && isOverworld(mc.level) && isInBounds(mc.player.getX(), mc.player.getZ());
   }

   public static boolean isInBounds(double var0, double var2) {
      return var0 >= TEXT_7 && var0 <= TEXT_8 && var2 >= TEXT_9 && var2 <= TEXT_10;
   }

   public static int clampX(int var0, AABB var1) {
      return var1 == null ? var0 : (int)Math.max(var1.minX + TEXT_15, Math.min(var1.maxX - TEXT_16, var0));
   }

   public static int clampZ(int var0, AABB var1) {
      return var1 == null ? var0 : (int)Math.max(var1.minZ + TEXT_17, Math.min(var1.maxZ - TEXT_18, var0));
   }

   private LevelSearchUtil() {
   }

   public static AABB getScanBox(int var0) {
      return new AABB(TEXT_11, var0, TEXT_12, TEXT_13, var0, TEXT_14);
   }

   public static boolean isOverworld(Level var0) {
      return var0 != null && var0.dimension().identifier().toString().equals(MINECRAFT_OVERWORLD);
   }
}
