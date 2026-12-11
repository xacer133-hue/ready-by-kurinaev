package dev.dimasik.client.module.render;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.CubeFieldUpdateEvent;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.GenericEvent;
import dev.dimasik.client.system.CubeFieldRenderer;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class CubeField extends Module {
   private final MultiChoiceSetting modeTsveta;
   private final ColorSetting color;
   private final SliderSetting kubikov;
   private final SliderSetting size;
   private static final int TEXT_16 = 16;
   private static final long TEXT_17 = 2000L;
   private static final double TEXT_18 = 0.6;
   private static final double TEXT_19 = 2.6;
   private static final double TEXT_20 = 6.0;
   private static final long TEXT_21 = 400L;
   private static final int[] counts = new int[]{0, 90, 180, 270};
   private final Random random;
   private final List<CubeField.CubeFieldParticle> cubeFieldParticleList;
   private final List<CubeField.CubeFieldParticle> cubeFieldParticleList2;
   private ClientLevel level;
   private final EventListener<GenericEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<WorldRenderEvent> eventListener3;
   private final EventListener<CubeFieldUpdateEvent> eventListener4;
   private static final String CUBEFIELD = "CubeField";
   private static final String KUBIKI_AROUND_IGROKA = "Кубики вокруг игрока — прыгают и крутятся";
   private static final String MODE_TSVETA = "Режим цвета";
   private static final String THEME = "Тема";
   private static final String SVOY = "Свой";
   private static final String COLOR = "Цвет";
   private static final int TEXT_22 = -16711681;
   private static final String KUBIKOV = "Кубиков";
   private static final float TEXT_23 = 3.0F;
   private static final float TEXT_24 = 10.0F;
   private static final String SIZE = "Размер";
   private static final float TEXT_25 = 0.18F;
   private static final float TEXT_26 = 0.05F;
   private static final float TEXT_27 = 0.4F;
   private static final float TEXT_28 = 0.01F;
   private static final double TEXT_29 = 0.6;
   private static final double TEXT_30 = 2.6;
   private static final String THEME2 = "Тема";
   private static final int TEXT_31 = 16777215;
   private static final float TEXT_32 = 0.01F;
   private static final float TEXT_33 = 90.0F;
   private static final float TEXT_34 = 0.2F;
   private static final float TEXT_35 = 255.0F;
   private static final float TEXT_36 = 255.0F;
   private static final float TEXT_37 = 5.5F;
   private static final float TEXT_38 = 35.0F;
   private static final float TEXT_39 = 1.8F;
   private static final float TEXT_40 = 40.0F;
   private static final double TEXT_41 = 0.0625;
   private static final double TEXT_42 = 2.0;
   private static final double TEXT_43 = 0.6;
   private static final double TEXT_44 = 2.6;
   private static final double TEXT_45 = 16.0;
   private static final double TEXT_46 = 16.0;
   private static final double TEXT_47 = 16.0;
   private static final double TEXT_48 = 16.0;
   private static final String SVOY2 = "Свой";

   private List<BlockPos> collectPositions(Vec3 var1, double var2, double var4, int var6) {
      ArrayList var7 = new ArrayList();
      if (mc.level == null) {
         return var7;
      }

      double var8 = var1.x;
      double var10 = var1.y + 1.0;
      double var12 = var1.z;

      for (double var14 = var8 - var4; var14 < var8 + var4; var14++) {
         for (double var16 = var12 - var4; var16 < var12 + var4; var16++) {
            for (double var18 = var10 - var6; var18 < var10; var18++) {
               BlockPos var20 = BlockPos.containing(var14, var18, var16);
               if (this.isValidPosition(var20) && !var7.contains(var20)) {
                  var7.add(var20);
               }
            }
         }
      }

      return var7;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (this.level != mc.level) {
         this.reset();
      } else if (mc.player != null && mc.level != null && !this.cubeFieldParticleList.isEmpty()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Camera var3 = mc.gameRenderer.mainCamera();
         Vec3 var4 = var3.position();
         PoseStack var5 = var1.getPoseStack();
         float var6 = this.size.getValue();
         int var7 = (this.modeTsveta.matchesOption(THEME2) ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue()) & TEXT_31;
         this.cubeFieldParticleList2.clear();

         for (CubeField.CubeFieldParticle var9 : this.cubeFieldParticleList) {
            float var10 = var9.getFadeFactor();
            if (!var9.isFinished() && !(var10 < TEXT_32)) {
               double var11 = var9.position.x - var4.x;
               double var13 = var9.position.y + var9.getWaveValue(var2) - var4.y;
               double var15 = var9.position.z - var4.z;
               var5.pushPose();
               var5.translate(var11, var13, var15);
               if (var9.count3 > 0) {
                  float var17 = 1.0F - Mth.lerp(var2, var9.count2, var9.count) / var9.count3;
                  var5.mulPose(Axis.YP.rotationDegrees(var9.count4));
                  var5.mulPose(Axis.XP.rotationDegrees(TEXT_33 * var17));
               }

               var5.scale(var10, var10, var10);
               var9.matrix.set(var5.last().pose());
               var5.popPose();
               var5.pushPose();
               var5.translate(var11, var13, var15);
               var5.mulPose(var3.rotation());
               var5.scale(var10, var10, var10);
               var9.matrix2.set(var5.last().pose());
               var5.popPose();
               var9.value = var10;
               this.cubeFieldParticleList2.add(var9);
            }
         }

         if (!this.cubeFieldParticleList2.isEmpty()) {
            BufferBuilder var18 = CubeFieldRenderer.getBuffer(false, false);

            for (CubeField.CubeFieldParticle var26 : this.cubeFieldParticleList2) {
               CubeFieldRenderer.drawCubeFaces(var18, var26.matrix, var6 / 2.0F, var7 | (int)(var26.value * TEXT_34 * TEXT_35) << 24);
            }

            CubeFieldRenderer.drawMesh(var18, false, null, false);
            var18 = CubeFieldRenderer.getBuffer(true, false);

            for (CubeField.CubeFieldParticle var27 : this.cubeFieldParticleList2) {
               CubeFieldRenderer.drawCube(var18, var27.matrix, var6 / 2.0F, var7 | (int)(var27.value * TEXT_36) << 24);
            }

            CubeFieldRenderer.drawMesh(var18, true, null, false);
            var18 = CubeFieldRenderer.getBuffer(false, true);

            for (CubeField.CubeFieldParticle var28 : this.cubeFieldParticleList2) {
               CubeFieldRenderer.addQuad(var18, var28.matrix2, var6 * TEXT_37, var7 | (int)(TEXT_38 * var28.value) << 24);
            }

            CubeFieldRenderer.drawMesh(var18, false, CubeFieldRenderer.identifier, false);
            var18 = CubeFieldRenderer.getBuffer(false, true);

            for (CubeField.CubeFieldParticle var29 : this.cubeFieldParticleList2) {
               CubeFieldRenderer.addQuad(var18, var29.matrix2, var6 * TEXT_39, var7 | (int)(TEXT_40 * var29.value) << 24);
            }

            CubeFieldRenderer.drawMesh(var18, false, CubeFieldRenderer.identifier2, false);
         }
      }
   }

   public CubeField() {
      super(CUBEFIELD, KUBIKI_AROUND_IGROKA, Category.RENDER);
      this.modeTsveta = new MultiChoiceSetting(MODE_TSVETA, new ModuleOption(THEME), new ModuleOption(SVOY));
      this.color = new ColorSetting(COLOR, false, TEXT_22).visibleWhen(() -> this.modeTsveta.matchesOption(SVOY2));
      this.kubikov = new SliderSetting(KUBIKOV, TEXT_23, 1.0F, TEXT_24).setValue4(1.0F);
      this.size = new SliderSetting(SIZE, TEXT_25, TEXT_26, TEXT_27).setValue4(TEXT_28);
      this.random = new Random();
      this.cubeFieldParticleList = new ArrayList<>();
      this.cubeFieldParticleList2 = new ArrayList<>();
      this.eventListener = var1 -> {
         if (this.level != mc.level) {
            this.reset();
            this.level = mc.level;
         }
      };
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::onWorldRender;
      this.eventListener4 = var1 -> this.cubeFieldParticleList.forEach(CubeField.CubeFieldParticle::resetField);
      this.addSettings(this.modeTsveta, this.color, this.kubikov, this.size);
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private Vec3 randomOffset(BlockPos var1, Vec3 var2) {
      double var3 = TEXT_41;
      double var5 = var3 / TEXT_42;

      for (int var7 = 64; var7 > 0; var7--) {
         Vec3 var8 = new Vec3(var1.getX() + this.random.nextDouble(), var1.getY() + this.random.nextDouble(), var1.getZ() + this.random.nextDouble());
         double var9 = var8.distanceTo(var2);
         if (var9 >= TEXT_43 && var9 <= TEXT_44) {
            double var11 = Math.floor(var8.x * TEXT_45) / TEXT_46 + var5;
            double var13 = Math.floor(var8.y) + var5 - var3;
            double var15 = Math.floor(var8.z * TEXT_47) / TEXT_48 + var5;
            return new Vec3(var11, var13, var15);
         }
      }

      return null;
   }

   private boolean isValidPosition(BlockPos var1) {
      if (mc.level == null) {
         return false;
      } else if (!mc.level.isEmptyBlock(var1)) {
         return false;
      } else {
         return mc.level.isEmptyBlock(var1.below()) ? false : mc.level.getEntities(null, new AABB(var1)).isEmpty();
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.level != mc.level) {
         this.reset();
         this.level = mc.level;
      }

      if (mc.player != null && mc.level != null) {
         Vec3 var2 = mc.player.position();
         List var3 = this.collectPositions(var2, TEXT_29, TEXT_30, 3);

         for (int var4 = 0; var4 < this.kubikov.getValue().intValue() && !var3.isEmpty(); var4++) {
            Vec3 var5 = this.randomOffset((BlockPos)var3.get(this.random.nextInt(var3.size())), var2);
            if (var5 != null) {
               this.cubeFieldParticleList.add(new CubeField.CubeFieldParticle(var5));
            }
         }

         this.cubeFieldParticleList.forEach(CubeField.CubeFieldParticle::update);
         this.cubeFieldParticleList.removeIf(CubeField.CubeFieldParticle::isFinished);
      }
   }

   public void reset() {
      this.cubeFieldParticleList.clear();
      this.cubeFieldParticleList2.clear();
      this.level = null;
   }

   private class CubeFieldParticle {
      public final Vec3 position;
      public final long time = System.currentTimeMillis();
      public float value;
      public int count = 0;
      public int count2 = 0;
      public int count3 = 0;
      public int count4 = 0;
      public double amount = 0.0;
      public boolean enabled = false;
      public long time2 = 0L;
      public final Matrix4f matrix = new Matrix4f();
      public final Matrix4f matrix2 = new Matrix4f();
      public static final double TEXT_1 = 6.0;
      public static final float TEXT_2 = 14.0F;
      public static final float TEXT_3 = 0.5F;
      public static final float TEXT_4 = 0.5F;
      public static final double TEXT_5 = 16.0;
      public static final float TEXT_6 = 2000.0F;
      public static final float TEXT_7 = 400.0F;
      public static final float TEXT_8 = 0.1F;
      public static final float TEXT_9 = 0.1F;
      public static final float TEXT_10 = 0.8F;
      public static final float TEXT_11 = 0.8F;
      public static final float TEXT_12 = 0.2F;
      public static final float TEXT_13 = 0.5F;
      public static final double TEXT_14 = 2.0;
      public static final float TEXT_15 = 0.01F;

      public CubeFieldParticle(Vec3 var2) {
         this.position = var2;
      }

      public void resetField() {
         if (this.count <= 0) {
            this.count3 = this.count = (int)(TEXT_2 * (TEXT_3 + TEXT_4 * CubeField.this.random.nextFloat()));
            this.amount = (2 + CubeField.this.random.nextInt(11)) / TEXT_5;
            this.count4 = CubeField.counts[CubeField.this.random.nextInt(CubeField.counts.length)];
         }
      }

      public float getFadeFactor() {
         float var1 = this.getProgress();
         float var2 = var1 < TEXT_8 ? var1 / TEXT_9 : (var1 > TEXT_10 ? 1.0F - (var1 - TEXT_11) / TEXT_12 : 1.0F);
         return Mth.clamp(var2, 0.0F, 1.0F) * this.getFadeAlpha();
      }

      public boolean isFinished() {
         return this.getProgress() >= 1.0F || this.enabled && this.getFadeAlpha() <= TEXT_15;
      }

      public double getWaveValue(float var1) {
         if (this.count3 <= 0) {
            return 0.0;
         }

         float var2 = Mth.lerp(var1, this.count2, this.count) / this.count3;
         if (var2 > TEXT_13) {
            var2 = 1.0F - var2;
         }

         return var2 * TEXT_14 * this.amount;
      }

      public float getFadeAlpha() {
         return !this.enabled ? 1.0F : Mth.clamp(1.0F - (float)(System.currentTimeMillis() - this.time2) / TEXT_7, 0.0F, 1.0F);
      }

      public void update() {
         this.count2 = this.count;
         if (this.count > 0) {
            this.count--;
         }

         if (MinecraftAccess.mc.player != null
            && MinecraftAccess.mc.player.position().distanceTo(this.position) > TEXT_1
            && !this.enabled) {
            this.enabled = true;
            this.time2 = System.currentTimeMillis();
         }
      }

      public float getProgress() {
         return Mth.clamp((float)(System.currentTimeMillis() - this.time) / TEXT_6, 0.0F, 1.0F);
      }
   }
}
