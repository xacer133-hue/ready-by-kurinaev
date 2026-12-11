package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class Optimization extends Module {
   private static final int[] counts = new int[]{16, 12, 8};
   private static final double[] amounts = new double[]{1.0, Optimization.TEXT_12, Optimization.TEXT_22};
   private static final double[] amounts2 = new double[]{Optimization.TEXT_32, Optimization.TEXT_42, Optimization.TEXT_5};
   private static final double[] amounts3 = new double[]{Optimization.TEXT_6, Optimization.TEXT_7, Optimization.TEXT_8};
   private static Optimization optimization;
   private final MultiChoiceSetting mode;
   private final CheckboxSetting ogranichenieProrisovki;
   private final EventListener<PlayerTickEvent> eventListener;
   private int count;
   private int count2;
   private boolean enabled3;
   private static final String OPTIMIZATION = "Optimization";
   private static final String POVYSHAET_FPS_ZA = "Повышает FPS за счёт оптимизации частиц, тайлов, дистанции, облаков и теней";
   private static final String MODE = "Режим";
   private static final String NIZKIY = "Низкий";
   private static final String SREDNIY = "Средний";
   private static final String ULTRA = "Ультра";
   private static final String OGRANICHENIE_PRORISOVKI = "Ограничение прорисовки";
   private static final String ULTRA2 = "Ультра";
   private static final String SREDNIY2 = "Средний";
   private static final double TEXT_12 = 0.8;
   private static final double TEXT_22 = 0.6;
   private static final double TEXT_32 = 2304.0;
   private static final double TEXT_42 = 1024.0;
   private static final double TEXT_5 = 484.0;
   private static final double TEXT_6 = 2304.0;
   private static final double TEXT_7 = 1296.0;
   private static final double TEXT_8 = 576.0;

   public static boolean isPerformanceMode() {
      return isOptimizationActive() && optimization.getModeLevel() == 2;
   }

   public static boolean isMediumEnabled() {
      return isOptimizationActive() && optimization.getModeLevel() >= 1;
   }

   public static int scaleRenderDistance(int var0) {
      if (var0 <= 0) {
         return 0;
      }

      if (!isOptimizationActive()) {
         return var0;
      }

      return Math.max(1, switch (optimization.getModeLevel()) {
         case 0 -> var0 * 3 / 4;
         case 1 -> var0 / 2;
         default -> var0 / 4;
      });
   }

   private int getModeLevel() {
      if (this.mode.matchesOption(ULTRA2)) {
         return 2;
      } else {
         return this.mode.matchesOption(SREDNIY2) ? 1 : 0;
      }
   }

   public static int limitDrawCalls(int var0) {
      if (!isOptimizationActive()) {
         return var0;
      }

      if (!optimization.ogranichenieProrisovki.getValue()) {
         return var0;
      }

      int var1 = counts[optimization.getModeLevel()];
      return Math.min(var0, var1);
   }

   public static boolean isAvailable() {
      return false;
   }

   public static boolean isWithinLimit(double var0) {
      return !isOptimizationActive() || var0 <= amounts3[optimization.getModeLevel()];
   }

   private static boolean isOptimizationActive() {
      return optimization != null && optimization.isEnabled();
   }

   public static boolean isPositionVisible(double var0, double var2, double var4) {
      if (!isOptimizationActive()) {
         return true;
      }

      Minecraft var6 = Minecraft.getInstance();
      if (var6.gameRenderer == null) {
         return true;
      }

      Camera var7 = var6.gameRenderer.mainCamera();
      if (var7 == null) {
         return true;
      }

      Vec3 var8 = var7.position();
      double var9 = var0 - var8.x;
      double var11 = var2 - var8.y;
      double var13 = var4 - var8.z;
      return var9 * var9 + var11 * var11 + var13 * var13 <= amounts2[optimization.getModeLevel()];
   }

   public static boolean isActive() {
      return false;
   }

   public static double clampDistance(double var0) {
      return isOptimizationActive() ? Math.min(var0, amounts2[optimization.getModeLevel()]) : var0;
   }

   public static boolean isFeatureOff() {
      return false;
   }

   public Optimization() {
      super(OPTIMIZATION, POVYSHAET_FPS_ZA, Category.MISC);
      this.mode = new MultiChoiceSetting(
         MODE, 1, new ModuleOption(NIZKIY), new ModuleOption(SREDNIY), new ModuleOption(ULTRA)
      );
      this.ogranichenieProrisovki = new CheckboxSetting(OGRANICHENIE_PRORISOVKI, true);
      this.eventListener = this::onTick;
      this.count = -1;
      this.count2 = -1;
      optimization = this;
      this.addSettings(this.mode, this.ogranichenieProrisovki);
   }

   private void onTick(PlayerTickEvent var1) {
      this.updateRenderDistance();
   }

   public static boolean applySetting(boolean var0) {
      return isOptimizationActive() && optimization.getModeLevel() >= 1 ? false : var0;
   }

   private void updateRenderDistance() {
      if (mc.level != null) {
         int var1 = this.getModeLevel();
         boolean var2 = this.ogranichenieProrisovki.getValue();
         int var3 = (Integer)mc.options.renderDistance().get();
         int var4 = var2 ? Math.min(var3, counts[var1]) : var3;
         if (var4 != this.count || var1 != this.count2 || var2 != this.enabled3) {
            this.count = var4;
            this.count2 = var1;
            this.enabled3 = var2;
            mc.levelExtractor.allChanged();
         }
      }
   }

   @Override
   public void onEnable() {
      this.count = -1;
      this.count2 = -1;
      this.enabled3 = !this.ogranichenieProrisovki.getValue();
      this.updateRenderDistance();
   }

   public static boolean isDisabled() {
      return false;
   }

   public static double applyOptimization(double var0) {
      return isOptimizationActive() ? var0 * amounts[optimization.getModeLevel()] : var0;
   }

   @Override
   public void onDisable() {
      this.count = -1;
      this.count2 = -1;
      if (mc.level != null) {
         mc.levelExtractor.allChanged();
      }
   }
}
