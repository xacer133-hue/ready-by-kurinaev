package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class HumanAimRotation extends Rotation {
   private static final long TEXT_1 = 16666667L;
   private static final long TEXT_2 = 750000L;
   private static final long TEXT_3 = 8000000L;
   private static final long TEXT_4 = 50000000L;
   private static final long TEXT_5 = 2000000000L;
   private static final double TEXT_6 = 0.016666666666666666;
   private static final float TEXT_7 = 0.82F;
   private static final long time = Long.MIN_VALUE;
   private final AimSampleCollector aimSampleCollector = new AimSampleCollector();
   private final LongSupplier longSupplier;
   private FaceModelLoader faceModelLoader;
   private boolean enabled4;
   private LivingEntity entity;
   private Object object;
   private long time2;
   private String text;
   private long time3;
   private long time4;
   private long time5;
   private long time6;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private boolean enabled22;
   private static final String TEXT_8 = "0";
   private static final long time7 = Long.MIN_VALUE;
   private static final long time8 = Long.MIN_VALUE;
   private static final long time9 = Long.MIN_VALUE;
   private static final long time10 = Long.MIN_VALUE;
   private static final long time11 = Long.MIN_VALUE;
   private static final long TEXT_9 = 50000000L;
   private static final String NONFINITE_SELF_ROTATION = "Nonfinite self rotation";
   private static final double TEXT_10 = 0.82F;
   private static final String HUMAN_AIM_UPDATE = "Human aim update failed";
   private static final long time12 = Long.MIN_VALUE;
   private static final double amount = 1.0E9;
   private static final double TEXT_11 = 1000.0;
   private static final double TEXT_12 = 0.008;
   private static final double TEXT_13 = 0.03334;
   private static final float TEXT_14 = 8.0F;
   private static final float TEXT_15 = 33.34F;
   private static final float value7 = 1.0E-4F;
   private static final float value8 = 1.0E-4F;
   private static final double TEXT_16 = 0.016666666666666666;
   private static final double TEXT_17 = 0.016666666666666666;
   private static final float TEXT_18 = -90.0F;
   private static final float TEXT_19 = 90.0F;
   private static final String GCDUTILS_RETURNED_NONFINITE = "GCDUtils returned a nonfinite rotation";
   private static final long time13 = Long.MIN_VALUE;
   private static final long TEXT_20 = 8000000L;
   private static final long TEXT_21 = -750000L;
   private static final long time14 = Long.MIN_VALUE;
   private static final long TEXT_22 = 16666667L;
   private static final long TEXT_23 = 16666667L;
   private static final long TEXT_24 = 750000L;
   private static final long TEXT_25 = 16666667L;
   private static final long time15 = Long.MIN_VALUE;
   private static final long time16 = Long.MIN_VALUE;
   private static final String STANDALONE_ONNX_AIM = "standalone-onnx-aim/policy.bin";
   private static final long time17 = Long.MIN_VALUE;
   private static final long TEXT_26 = 2000000000L;

   private void logError(String var1, RuntimeException var2, long var3) {
      if (this.time6 == time17 || var3 - this.time6 >= TEXT_26) {
         this.time6 = var3;
         System.out.println(var1 + var2.getMessage());
      }
   }

   public void reset7() {
      this.entity = null;
      this.object = null;
      this.update();
   }

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      if (!this.enabled3 && this.enabled4) {
         return this.computeAim(var1);
      }

      this.reset7();
      DimasikClient.getDimasikClient().getSystemRegistry().getManager().update();
      return new Vector2f(var1.x, var1.y);
   }

   public void reset15() {
      this.reset5();
   }

   public HumanAimRotation(Vec3 var1) {
      this(var1, System::nanoTime);
   }

   private boolean isValidTarget(LivingEntity var1) {
      return var1 != null && var1 != mc.player && var1.isAlive() && !var1.isRemoved() && !var1.isSpectator();
   }

   public boolean getEnabled4() {
      return this.enabled4;
   }

   private void updateTiming(long var1) {
      if (this.time3 == time14) {
         this.time4 = var1 + TEXT_22;
      } else {
         this.time4 = this.time4 + TEXT_23;
         if (var1 - this.time4 > TEXT_24) {
            this.time4 = var1 + TEXT_25;
         }
      }

      this.time3 = var1;
   }

   private void resetState() {
      if (this.faceModelLoader != null) {
         this.faceModelLoader.reset();
      }

      this.text = Long.toString(++this.time2);
      this.time5 = time15;
      this.value3 = this.value4 = 0.0F;
      this.enabled22 = false;
   }

   private void update() {
      this.aimSampleCollector.reset13();
      this.resetState();
      this.time3 = this.time4 = time16;
   }

   private boolean canUpdate(long var1) {
      if (this.time3 == time13) {
         return true;
      }

      long var3 = var1 - this.time3;
      return var3 >= TEXT_20 && var1 - this.time4 >= TEXT_21;
   }

   @Override
   public boolean shouldApply() {
      return false;
   }

   private void reset5() {
      this.reset7();
      this.faceModelLoader = null;
      this.enabled4 = false;
   }

   public boolean initModel() {
      this.reset5();
      Path var1 = FabricLoader.getInstance().getConfigDir().resolve(STANDALONE_ONNX_AIM);

      try {
         FaceModelLoader var2 = new FaceModelLoader(var1, ThreadLocalRandom.current().nextLong());
         AimFeatureExtractor.validateModel(var2, AimFeatureSchema.count);
         this.faceModelLoader = var2;
         this.enabled4 = true;
         System.out.println(var1 + "");
         return true;
      } catch (IOException | RuntimeException var3) {
         this.faceModelLoader = null;
         this.enabled4 = false;
         System.out.println(var1 + var3.getMessage());
         return false;
      }
   }

   public HumanAimRotation(Vec3 var1, LongSupplier var2) {
      super(var1, Rotation.RotationSpeed.MEDIUM);
      this.text = TEXT_8;
      this.time3 = time7;
      this.time4 = time8;
      this.time5 = time9;
      this.time6 = time10;
      this.longSupplier = var2;
      this.initModel();
   }

   private Vector2f computeAim(Vector2f var1) {
      if (this.faceModelLoader != null && mc.player != null && mc.level != null) {
         Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
         LivingEntity var3 = var2.getEntity();
         if (!this.isValidTarget(var3)) {
            this.reset7();
            return new Vector2f(var1.x, var1.y);
         }

         long var4 = this.longSupplier.getAsLong();
         if (var3 != this.entity || mc.level != this.object) {
            this.reset7();
            this.entity = var3;
            this.object = mc.level;
         }

         if (this.time3 != time11 && var4 - this.time3 > TEXT_9) {
            this.update();
         }

         if (!this.canUpdate(var4)) {
            return new Vector2f(var1.x, var1.y);
         }

         try {
            if (Float.isFinite(var1.x) && Float.isFinite(var1.y)) {
               this.aimSampleCollector.setHeightRatio(TEXT_10);
               AimSampleCollector.AimSampleInput var6 = this.aimSampleCollector
                  .createSample(mc.player, var3, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true), var4);
               if (var6.resetHistory()) {
                  this.resetState();
               }

               if (var6.features() == null) {
                  return new Vector2f(var1.x, var1.y);
               }

               this.updateTiming(var4);
               return this.sample(var1, var6.features(), var4);
            } else {
               throw new IllegalArgumentException(NONFINITE_SELF_ROTATION);
            }
         } catch (RuntimeException var7) {
            this.update();
            this.logError(HUMAN_AIM_UPDATE, var7, var4);
            return new Vector2f(var1.x, var1.y);
         }
      } else {
         this.reset7();
         return new Vector2f(var1.x, var1.y);
      }
   }

   private Vector2f sample(Vector2f var1, float[] var2, long var3) {
      if (var2.length != 30) {
         throw new IllegalArgumentException(var2.length + "");
      }

      float[] var5 = (float[])var2.clone();
      if (this.time5 != time12) {
         double var6 = (var3 - this.time5) / amount;
         var5[0] = (float)(var6 * TEXT_11);
         if (!(var6 >= TEXT_12) || !(var6 <= TEXT_13)) {
            throw new IllegalStateException(var5[0] + "");
         }

         var5[12] = (float)(Mth.wrapDegrees(var1.x - this.value) / var6);
         var5[13] = (float)((var1.y - this.value2) / var6);
      }

      if (var5[0] >= TEXT_14 && var5[0] <= TEXT_15) {
         FaceModelLoader.FaceMotionFrame var12 = this.faceModelLoader.getFrame(AimFeatureExtractor.extractFeatures(var5), this.text, var3);
         this.time5 = var3;
         this.value = var1.x;
         this.value2 = var1.y;
         if (var12 == null) {
            return new Vector2f(var1.x, var1.y);
         }

         if (this.enabled22 && (Math.abs(Mth.wrapDegrees(var1.x - this.value5)) > value7 || Math.abs(var1.y - this.value6) > value8)) {
            this.value3 = 0.0F;
            this.value4 = 0.0F;
         }

         float var7 = 0.0F;
         float var8 = 0.0F;
         if (var12.yawVelocity() != 0.0) {
            float var9 = (float)(var12.yawVelocity() * TEXT_16) + this.value3;
            var7 = MouseSensitivityModel.toSensitivity(var9);
            this.value3 = var9 - var7;
         }

         if (var12.pitchVelocity() != 0.0) {
            float var13 = (float)(var12.pitchVelocity() * TEXT_17) + this.value4;
            var8 = MouseSensitivityModel.toSensitivity(var13);
            this.value4 = var13 - var8;
         }

         float var14 = var1.x + var7;
         float var10 = var1.y + var8;
         float var11 = Mth.clamp(var10, TEXT_18, TEXT_19);
         if (var11 != var10) {
            this.value4 = 0.0F;
         }

         if (Float.isFinite(var14) && Float.isFinite(var11)) {
            this.value5 = var14;
            this.value6 = var11;
            this.enabled22 = true;
            return new Vector2f(var14, var11);
         } else {
            throw new IllegalStateException(GCDUTILS_RETURNED_NONFINITE);
         }
      } else {
         throw new IllegalStateException(var5[0] + "");
      }
   }
}
