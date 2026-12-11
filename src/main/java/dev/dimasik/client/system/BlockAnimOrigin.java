package dev.dimasik.client.system;

import dev.dimasik.client.module.render.BetterMinecraft;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public final class BlockAnimOrigin {
   private final Minecraft mc = Minecraft.getInstance();
   private final WeakHashMap<Object, BlockAnimOrigin.BlockAnimationOrigin> weakHashMap = new WeakHashMap<>();
   private ClientLevel level;
   private static final String NAPRAVLENIYU = "По направлению";
   private static final double TEXT_1 = 1000000.0;
   private static final String OT_GORIZONTA = "От горизонта";
   private static final String SNIZU = "Снизу";
   private static final String SVERKHU = "Сверху";
   private static final String SVERKHU2 = "Сверху";
   private static final String OT_IGROKA = "От игрока";
   private static final String NAPRAVLENIYU2 = "По направлению";
   private static final double TEXT_2 = 8.0;
   private static final double TEXT_3 = 8.0;
   private static final String QUAD = "Quad";
   private static final String CUBIC = "Cubic";
   private static final String QUART = "Quart";
   private static final String QUINT = "Quint";
   private static final String EXPO = "Expo";
   private static final String SINE = "Sine";
   private static final String CIRC = "Circ";
   private static final String BACK = "Back";
   private static final String BOUNCE = "Bounce";
   private static final String ELASTIC = "Elastic";

   public void registerOrigin(Object var1, BlockPos var2) {
      this.updateLevel();
      if (this.mc.player != null && this.mc.level != null) {
         this.weakHashMap.put(var1, new BlockAnimOrigin.BlockAnimationOrigin(var2.asLong(), this.getDirection(var2)));
      }
   }

   private void updateLevel() {
      if (this.level != this.mc.level) {
         this.weakHashMap.clear();
         this.level = this.mc.level;
      }
   }

   public void clearCache() {
      this.weakHashMap.clear();
      this.level = null;
   }

   private Direction getDirection(BlockPos var1) {
      double var2 = this.mc.player.getX() - var1.getX() - TEXT_2;
      double var4 = this.mc.player.getZ() - var1.getZ() - TEXT_3;
      return Math.abs(var2) > Math.abs(var4) ? (var2 > 0.0 ? Direction.EAST : Direction.WEST) : (var4 > 0.0 ? Direction.SOUTH : Direction.NORTH);
   }

   public void registerSection(RenderSection var1) {
      this.registerOrigin(var1, var1.getRenderOrigin());
   }

   public static double getEasing(String var0, double var1) {
      double var3 = Math.clamp(var1, 0.0, 1.0);

      return switch (var0) {
         case QUAD -> EasingCurves.doubleTransform3.apply(var3);
         case CUBIC -> EasingCurves.doubleTransform6.apply(var3);
         case QUART -> EasingCurves.doubleTransform9.apply(var3);
         case QUINT -> EasingCurves.doubleTransform12.apply(var3);
         case EXPO -> EasingCurves.doubleTransform24.apply(var3);
         case SINE -> EasingCurves.doubleTransform15.apply(var3);
         case CIRC -> Math.sqrt(1.0 - (var3 - 1.0) * (var3 - 1.0));
         case BACK -> EasingCurves.doubleTransform27.apply(var3);
         case BOUNCE -> EasingCurves.doubleTransform29.apply(var3);
         case ELASTIC -> EasingCurves.doubleTransform21.apply(var3);
         default -> var3;
      };
   }

   public Vec3 getOrigin(RenderSection var1, BetterMinecraft var2) {
      return this.getBlockOrigin(var1, var1.getRenderOrigin(), var2);
   }

   public Vec3 getBlockOrigin(Object var1, BlockPos var2, BetterMinecraft var3) {
      this.updateLevel();
      if (var3.isEnabled() && var3.animationChankov.getValue() && this.mc.player != null && this.mc.level != null) {
         BlockAnimOrigin.BlockAnimationOrigin var4 = this.weakHashMap.get(var1);
         if (var4 == null || var4.time != var2.asLong()) {
            this.registerOrigin(var1, var2);
            var4 = this.weakHashMap.get(var1);
         }

         long var5 = System.nanoTime();
         if (var4.time2 == 0L) {
            var4.time2 = var5;
            if (var3.directionChankov.matchesOption(NAPRAVLENIYU)) {
               var4.direction = this.getDirection(var2);
            }
         }

         double var7 = Math.min(1.0, (var5 - var4.time2) / (var3.dlitelnostAnimationsChankov.getValue().floatValue() * TEXT_1));
         if (var7 >= 1.0) {
            return Vec3.ZERO;
         }

         double var9 = 1.0 - getEasing(var3.interpolationChankov.getModuleOption().getText(), var7);
         String var11 = var3.directionChankov.getModuleOption().getText();
         if (var11.equals(OT_GORIZONTA)) {
            var11 = var2.getY() < this.mc.level.getSeaLevel() ? SNIZU : SVERKHU;
         }
         return switch (var11) {
            case SVERKHU2 -> new Vec3(0.0, (this.mc.level.getMinY() + this.mc.level.getHeight() - var2.getY()) * var9, 0.0);
            case OT_IGROKA, NAPRAVLENIYU2 -> new Vec3(-var4.direction.getStepX() * 200 * var9, 0.0, -var4.direction.getStepZ() * 200 * var9);
            default -> new Vec3(0.0, (this.mc.level.getMinY() - var2.getY()) * var9, 0.0);
         };
      } else {
         this.clearCache();
         return Vec3.ZERO;
      }
   }

   private static final class BlockAnimationOrigin {
      public final long time;
      public long time2;
      public Direction direction;

      public BlockAnimationOrigin(long var1, Direction var3) {
         this.time = var1;
         this.direction = var3;
      }
   }
}
