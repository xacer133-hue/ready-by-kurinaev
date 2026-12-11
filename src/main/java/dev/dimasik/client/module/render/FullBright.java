package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;

public class FullBright extends Module {
   private final MultiChoiceSetting mode;
   private final SliderSetting yarkost;
   private float value;
   private long time;
   private volatile Vec3 position;
   private volatile int count;
   private Vec3 position2;
   private int count2;
   private long time2;
   private static final String FULLBRIGHT = "FullBright";
   private static final String SMOOTH_OSVETLYAET_TEMNYE = "Плавно осветляет тёмные места и сохраняет атмосферу мира";
   private static final String MODE = "Режим";
   private static final String NORMAL = "Обычный";
   private static final String ADAPTIVNYY = "Адаптивный";
   private static final String YARKOST = "Яркость";
   private static final float TEXT_110 = 0.05F;
   private static final String ADAPTIVNYY2 = "Адаптивный";
   private static final float TEXT_22 = 0.96F;
   private static final String ADAPTIVNYY3 = "Адаптивный";
   private static final float TEXT_32 = 15.0F;
   private static final double TEXT_42 = 0.01;
   private static final long TEXT_5 = 50000000L;
   private static final double TEXT_6 = 0.5;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 0.5;
   private static final float TEXT_10 = 15.0F;
   private static final float TEXT_11 = 15.0F;
   private static final float TEXT_12 = 15.0F;
   private static final float TEXT_13 = 0.08F;
   private static final float TEXT_14 = 0.76F;
   private static final float TEXT_15 = 0.68F;
   private static final float TEXT_16 = 0.016666668F;
   private static final float value2 = 1.0E9F;
   private static final float TEXT_17 = 0.1F;
   private static final float TEXT_18 = 3.4F;
   private static final float TEXT_19 = 1.55F;
   private static final float TEXT_20 = 0.001F;
   private static final float TEXT_21 = 3.0F;
   private static final String NORMAL2 = "Обычный";

   private float getBrightness() {
      BlockPos var1 = BlockPos.containing(mc.player.getEyePosition());
      float var2 = mc.level.getBrightness(LightLayer.BLOCK, var1) / TEXT_10;
      float var3 = mc.level.getBrightness(LightLayer.SKY, var1) / TEXT_11;
      float var4 = 1.0F - Math.clamp(mc.level.getSkyDarken() / TEXT_12, 0.0F, 1.0F);
      float var5 = var3 * var4;
      float var6 = Math.max(var2, var5);
      float var7 = 1.0F - easeInOut(TEXT_13, TEXT_14, var6);
      boolean var8 = !mc.level.canSeeSky(var1);
      float var9 = var7 * (var8 ? 1.0F : TEXT_15);
      return Math.clamp(var9, 0.0F, 1.0F);
   }

   public float adjustGamma(float var1) {
      if (!this.isEnabled() || mc.player == null || mc.level == null) {
         this.reset();
         return var1;
      }

      if (this.mode.matchesOption(ADAPTIVNYY2)) {
         return var1;
      }

      float var2 = this.yarkost.getValue();
      this.updateBrightness(var2);
      float var3 = this.value * TEXT_22;
      return Math.max(var1, var3);
   }

   @Override
   public void onDisable() {
      this.flush();
      this.reset();
   }

   public FullBright() {
      super(FULLBRIGHT, SMOOTH_OSVETLYAET_TEMNYE, Category.RENDER);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(NORMAL), new ModuleOption(ADAPTIVNYY));
      this.yarkost = new SliderSetting(YARKOST, 1.0F, 0.0F, 1.0F).setValue4(TEXT_110).visibleWhen(() -> this.mode.matchesOption(NORMAL2));
      this.addSettings(this.mode, this.yarkost);
   }

   private void updateBrightness(float var1) {
      long var2 = System.nanoTime();
      float var4 = this.time == 0L ? TEXT_16 : Math.clamp((float)(var2 - this.time) / value2, 0.0F, TEXT_17);
      this.time = var2;
      float var5 = var1 > this.value ? TEXT_18 : TEXT_19;
      float var6 = 1.0F - (float)Math.exp(-var5 * var4);
      this.value = this.value + (var1 - this.value) * var6;
      if (Math.abs(var1 - this.value) < TEXT_20) {
         this.value = var1;
      }
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   private void reset() {
      this.value = 0.0F;
      this.time = 0L;
   }

   public void updateLighting(float var1) {
      if (!this.isEnabled() || mc.player == null || mc.level == null) {
         this.flush();
      } else if (!this.mode.matchesOption(ADAPTIVNYY3)) {
         this.flush();
      } else {
         this.updateBrightness(this.getBrightness());
         Vec3 var2 = mc.player.getEyePosition(var1);
         int var3 = Math.clamp(Math.round(this.value * TEXT_32), 0, 15);
         this.position = var2;
         this.count = var3;
         long var4 = System.nanoTime();
         boolean var6 = this.position2 == null || var2.distanceToSqr(this.position2) >= TEXT_42;
         boolean var7 = var3 != this.count2;
         if (this.position2 == null || (var6 || var7) && var4 - this.time2 >= TEXT_5) {
            this.markBlocksDirty(this.position2, var2, Math.max(this.count2, var3));
            this.position2 = var2;
            this.count2 = var3;
            this.time2 = var4;
         }
      }
   }

   public int getLightAt(int var1, BlockPos var2) {
      return this.getLightLevel(var1, new Vec3(var2.getX() + TEXT_6, var2.getY() + TEXT_7, var2.getZ() + TEXT_8));
   }

   private void markBlocksDirty(Vec3 var1, Vec3 var2, int var3) {
      if (var2 != null && var3 > 0 && mc.levelRenderer != null) {
         int var4 = var3 + 2;
         Vec3 var5 = var1 == null ? var2 : var1;
         mc.levelExtractor
            .setBlocksDirty(
               (int)Math.floor(Math.min(var5.x, var2.x)) - var4,
               (int)Math.floor(Math.min(var5.y, var2.y)) - var4,
               (int)Math.floor(Math.min(var5.z, var2.z)) - var4,
               (int)Math.floor(Math.max(var5.x, var2.x)) + var4,
               (int)Math.floor(Math.max(var5.y, var2.y)) + var4,
               (int)Math.floor(Math.max(var5.z, var2.z)) + var4
            );
      }
   }

   private void flush() {
      Vec3 var1 = this.position2;
      int var2 = this.count2;
      this.position = null;
      this.count = 0;
      this.position2 = null;
      this.count2 = 0;
      this.time2 = 0L;
      if (var1 != null && var2 > 0) {
         this.markBlocksDirty(var1, var1, var2);
      }
   }

   private static float easeInOut(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (TEXT_21 - 2.0F * var3);
   }

   public int getLightLevel(int var1, Vec3 var2) {
      Vec3 var3 = this.position;
      int var4 = this.count;
      if (var3 != null && var4 > 0) {
         double var5 = var2.distanceTo(var3);
         int var7 = Math.clamp((int)Math.floor(var4 - var5 + TEXT_9), 0, 15);
         int var8 = LightCoordsUtil.block(var1);
         if (var7 <= var8) {
            return var1;
         }

         int var9 = LightCoordsUtil.sky(var1);
         return LightCoordsUtil.pack(var7, var9);
      } else {
         return var1;
      }
   }
}
