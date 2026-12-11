package dev.dimasik.client.system;

import ai.onnxruntime.OrtException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.UUID;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import org.slf4j.Logger;

public final class OnnxModelRunner implements MinecraftAccess, AutoCloseable {
   private static final long TEXT_1 = 50000000L;
   private static final float TEXT_2 = 1.5F;
   private final AimModelConfig aimModelConfig;
   private final Logger logger;
   private final AimSampleCollector aimSampleCollector;
   private final Deque<float[]> deque = new ArrayDeque<>(60);
   private OnnxTrajectoryModel onnxTrajectoryModel;
   private OnnxTrajectoryModel.TrajectoryMixture trajectoryMixture;
   private UUID uUID;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private boolean enabled;
   private long time;
   private long time2;
   private String text;
   private static final String text2 = "Loaded {} model from {}; input=[1,{},{}], horizon={}";
   private static final String COULD_NOT_LOAD = "Could not load ONNX model from {}";
   private static final long TEXT_3 = 50000000L;
   private static final String NONE = "none";
   private static final float TEXT_4 = -90.0F;
   private static final float TEXT_5 = 90.0F;
   private static final float TEXT_6 = 1.5F;
   private static final long TEXT_7 = 5000000000L;
   private static final String text3 = "ONNX inference failed; rotation is held";
   private static final String COULD_NOT_CLOSE = "Could not close ONNX runtime";

   public void reset() {
      this.uUID = null;
      this.time = 0L;
      this.aimSampleCollector.reset13();
      this.clear();
   }

   private void closeModel() {
      OnnxTrajectoryModel var1 = this.onnxTrajectoryModel;
      this.onnxTrajectoryModel = null;
      this.reset();
      if (var1 != null) {
         try {
            var1.close();
         } catch (OrtException var3) {
            this.logger.warn(COULD_NOT_CLOSE, var3);
         }
      }
   }

   private void update(LocalPlayer var1) {
   }

   private void pushFeatures(float[] var1) {
      if (var1.length != AimFeatureSchema.count) {
         throw new IllegalArgumentException(AimFeatureSchema.count + "");
      }

      if (this.deque.isEmpty() && this.aimModelConfig.enabled2) {
         for (int var2 = 0; var2 < 60; var2++) {
            this.deque.addLast((float[])var1.clone());
         }
      } else {
         if (this.deque.size() == 60) {
            this.deque.removeFirst();
         }

         this.deque.addLast((float[])var1.clone());
      }
   }

   public int getQueueSize() {
      return this.deque.size();
   }

   private void clear() {
      this.deque.clear();
      this.reset35();
   }

   public int getMixtureComponent() {
      return this.trajectoryMixture == null ? -1 : this.trajectoryMixture.mixtureComponent();
   }

   @Override
   public void close() {
      this.closeModel();
   }

   private void logError(Exception var1) {
      long var2 = System.nanoTime();
      if (var2 - this.time2 >= TEXT_7) {
         this.time2 = var2;
         this.logger.error(text3, var1);
      }
   }

   public boolean hasModel() {
      return this.onnxTrajectoryModel != null;
   }

   public void updateTarget(AbstractClientPlayer var1, float var2, long var3) {
      LocalPlayer var5 = mc.player;
      if (this.onnxTrajectoryModel != null && var5 != null && mc.level != null && isValidTarget(var5, var1)) {
         UUID var6 = var1.getUUID();
         if (!var6.equals(this.uUID)) {
            this.reset();
            this.uUID = var6;
         }

         if (this.time != 0L && var3 - this.time > TEXT_3) {
            this.aimSampleCollector.reset13();
            this.clear();
         }

         this.time = var3;
         boolean var7 = mc.crosshairPickEntity == var1;
         this.update(var5);
         AimSampleCollector.AimSampleInput var8 = this.aimSampleCollector.createSample(var5, var1, var2, var3);
         if (var8.resetHistory()) {
            this.clear();
         }

         if (var8.features() != null) {
            this.pushFeatures(var8.features());
            if (this.deque.size() >= 60) {
               try {
                  this.update9(var5);
               } catch (OrtException | RuntimeException var10) {
                  this.reset35();
                  this.logError(var10);
               }
            }
         }
      } else {
         this.reset();
      }
   }

   public String getText() {
      return this.text;
   }

   private void update9(LocalPlayer var1) throws OrtException {
      if (this.trajectoryMixture == null) {
         this.trajectoryMixture = this.onnxTrajectoryModel.predict(this.deque.toArray(float[][]::new), this.aimModelConfig.amount2);
         this.value = 0.0F;
         this.value2 = var1.getYRot();
         this.value3 = var1.getXRot();
      }

      float[][] var2 = this.trajectoryMixture.trajectory();
      int var3 = var2.length - 1;
      int var4 = Math.min((int)this.value, var3);
      int var5 = Math.min(var4 + 1, var3);
      float var6 = this.value - var4;
      float var7 = Mth.lerp(var6, var2[var4][0], var2[var5][0]);
      float var8 = Mth.lerp(var6, var2[var4][1], var2[var5][1]);
      float var9 = this.value2 + var7;
      float var10 = this.value3 + var8;
      var1.setYRot(MouseSensitivityModel.toSensitivity(var1.getYRot() + Mth.wrapDegrees(var9 - var1.getYRot())));
      var1.setXRot(MouseSensitivityModel.toSensitivity(Mth.clamp(var10, TEXT_4, TEXT_5)));
      if (this.value >= var3) {
         this.trajectoryMixture = null;
         this.value = 0.0F;
      } else {
         this.value = Math.min(this.value + TEXT_6, var3);
      }
   }

   private static boolean isValidTarget(LocalPlayer var0, AbstractClientPlayer var1) {
      return var1 != null && var1 != var0 && var1.isAlive() && !var1.isRemoved() && !var1.isSpectator();
   }

   public boolean loadModel() {
      this.closeModel();

      try {
         this.onnxTrajectoryModel = new OnnxTrajectoryModel(this.aimModelConfig.path);
         this.text = null;
         this.logger.info(text2, new Object[]{this.onnxTrajectoryModel.getTrajectoryModelKind(), this.aimModelConfig.path, 60, AimFeatureSchema.count, 15});
         return true;
      } catch (IOException | OrtException | RuntimeException var2) {
         this.onnxTrajectoryModel = null;
         this.text = var2.getMessage();
         this.logger.error(COULD_NOT_LOAD, this.aimModelConfig.path, var2);
         return false;
      }
   }

   public OnnxModelRunner(AimModelConfig var1, Logger var2) {
      this.aimModelConfig = var1;
      this.logger = var2;
      this.aimSampleCollector = new AimSampleCollector();
   }

   public String getModelKind() {
      return this.onnxTrajectoryModel == null ? NONE : this.onnxTrajectoryModel.getTrajectoryModelKind().name();
   }

   private void reset35() {
      this.trajectoryMixture = null;
      this.value = 0.0F;
      this.enabled = false;
   }
}
