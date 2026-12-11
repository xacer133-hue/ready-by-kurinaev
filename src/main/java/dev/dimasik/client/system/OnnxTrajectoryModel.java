package dev.dimasik.client.system;

import ai.onnxruntime.NodeInfo;
import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxValue;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;
import ai.onnxruntime.TensorInfo;
import ai.onnxruntime.OrtSession.Result;
import ai.onnxruntime.OrtSession.SessionOptions;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class OnnxTrajectoryModel implements AutoCloseable {
   private static final String SEQUENCE = "sequence";
   private static final String TRAJECTORY = "trajectory";
   private static final String MIXTURE_LOGITS = "mixture_logits";
   private static final String MEANS = "means";
   private static final String LOG_SCALES = "log_scales";
   private static final OrtEnvironment ortEnvironment = OrtEnvironment.getEnvironment();
   private final OrtSession ortSession;
   private final OnnxTrajectoryModel.TrajectoryModelKind trajectoryModelKind;
   private final FloatBuffer floatBuffer;
   private final Random random = new Random();
   private static final long TEXT_1 = 60L;
   private static final String SEQUENCE2 = "sequence";
   private static final String TRAJECTORY2 = "trajectory";
   private static final String MIXTURE_LOGITS2 = "mixture_logits";
   private static final String MEANS2 = "means";
   private static final String SEQUENCE3 = "sequence";
   private static final String MISSING_ONNX_INPUT = "Missing ONNX input: sequence";
   private static final String SEQUENCE4 = "sequence";
   private static final long TEXT_2 = 60L;
   private static final String TRAJECTORY3 = "trajectory";
   private static final String MIXTURE_LOGITS3 = "mixture_logits";
   private static final String MEANS3 = "means";
   private static final String LOG_SCALES2 = "log_scales";
   private static final String EXPECTED_60_FRAMES = "Expected 60 frames";
   private static final double TEXT_3 = 0.05;
   private static final double amount = -Double.MAX_VALUE;

   private static float[][] validateInput(float[][] var0) {
      if (var0.length != 15) {
         throw new IllegalStateException(var0.length + "");
      }

      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1].length < 2 || !Float.isFinite(var0[var1][0]) || !Float.isFinite(var0[var1][1])) {
            throw new IllegalStateException(var1 + "");
         }
      }

      return var0;
   }

   private OnnxTrajectoryModel.TrajectoryModelKind detectKind() throws OrtException {
      Set var1 = this.ortSession.getOutputNames();
      if (var1.contains(TRAJECTORY3)) {
         return OnnxTrajectoryModel.TrajectoryModelKind.BASELINE;
      } else if (var1.containsAll(Set.of(MIXTURE_LOGITS3, MEANS3, LOG_SCALES2))) {
         return OnnxTrajectoryModel.TrajectoryModelKind.MDN;
      } else {
         throw new IllegalStateException(var1 + "");
      }
   }

   private static float[][] copyTwoColumns(float[][] var0) {
      float[][] var1 = new float[var0.length][2];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2][0] = var0[var2][0];
         var1[var2][1] = var0[var2][1];
      }

      return var1;
   }

   private void setFrames(float[][] var1) {
      if (var1.length != 60) {
         throw new IllegalArgumentException(EXPECTED_60_FRAMES);
      }

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2].length != AimFeatureSchema.count) {
            throw new IllegalArgumentException("" + AimFeatureSchema.count + var2);
         }
      }
   }

   private int predict(float[] var1, double var2) {
      double var4 = Math.max(TEXT_3, var2);
      double var6 = amount;
      double var8 = 0.0;

      for (float var13 : var1) {
         var6 = Math.max(var6, var13 / var4);
      }

      double[] var14 = new double[var1.length];

      for (int var15 = 0; var15 < var1.length; var15++) {
         var8 += var14[var15] = Math.exp(var1[var15] / var4 - var6);
      }

      double var16 = this.random.nextDouble() * var8;

      for (int var17 = 0; var17 < var14.length; var17++) {
         if ((var16 -= var14[var17]) <= 0.0) {
            return var17;
         }
      }

      return var14.length - 1;
   }

   @Override
   public synchronized void close() throws OrtException {
      this.ortSession.close();
   }

   private static Object getOutput(Result var0, String var1) throws OrtException {
      return ((OnnxValue)var0.get(var1).orElseThrow(() -> new IllegalStateException(var1 + ""))).getValue();
   }

   public OnnxTrajectoryModel.TrajectoryModelKind getTrajectoryModelKind() {
      return this.trajectoryModelKind;
   }

   public synchronized OnnxTrajectoryModel.TrajectoryMixture predict(float[][] var1, double var2) throws OrtException {
      this.setFrames(var1);
      this.floatBuffer.clear();

      for (float[] var7 : var1) {
         this.floatBuffer.put(var7);
      }

      this.floatBuffer.flip();
      OnnxTensor var14 = OnnxTensor.createTensor(ortEnvironment, this.floatBuffer, new long[]{1L, TEXT_1, AimFeatureSchema.count});

      OnnxTrajectoryModel.TrajectoryMixture var18;
      label82: {
         OnnxTrajectoryModel.TrajectoryMixture var9;
         try {
            Result var15 = this.ortSession.run(Map.of(SEQUENCE2, var14));

            label84: {
               try {
                  if (this.trajectoryModelKind != OnnxTrajectoryModel.TrajectoryModelKind.BASELINE) {
                     float[][] var17 = (float[][])getOutput(var15, MIXTURE_LOGITS2);
                     float[][][][] var19 = (float[][][][])getOutput(var15, MEANS2);
                     int var8 = this.predict(var17[0], var2);
                     var9 = new OnnxTrajectoryModel.TrajectoryMixture(var8, validateInput(copyTwoColumns(var19[0][var8])));
                     break label84;
                  }

                  float[][][] var16 = (float[][][])getOutput(var15, TRAJECTORY2);
                  var18 = new OnnxTrajectoryModel.TrajectoryMixture(-1, validateInput(copyTwoColumns(var16[0])));
               } catch (Throwable var12) {
                  if (var15 != null) {
                     try {
                        var15.close();
                     } catch (Throwable var11) {
                        var12.addSuppressed(var11);
                     }
                  }

                  throw var12;
               }

               if (var15 != null) {
                  var15.close();
               }
               break label82;
            }

            if (var15 != null) {
               var15.close();
            }
         } catch (Throwable var13) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var10) {
                  var13.addSuppressed(var10);
               }
            }

            throw var13;
         }

         if (var14 != null) {
            var14.close();
         }

         return var9;
      }

      if (var14 != null) {
         var14.close();
      }

      return var18;
   }

   private void validateInputs() throws OrtException {
      if (!this.ortSession.getInputNames().contains(SEQUENCE3)) {
         throw new IllegalStateException(MISSING_ONNX_INPUT);
      } else {
         long[] var1 = ((TensorInfo)((NodeInfo)this.ortSession.getInputInfo().get(SEQUENCE4)).getInfo()).getShape();
         if (var1.length != 3 || var1[0] != 1L || var1[1] != TEXT_2 || var1[2] != AimFeatureSchema.count) {
            throw new IllegalStateException(AimFeatureSchema.count + Arrays.toString(var1));
         }
      }
   }

   public OnnxTrajectoryModel(Path var1) throws IOException, OrtException {
      if (!Files.isRegularFile(var1)) {
         throw new IOException(var1 + "");
      }

      ModelContractValidator.validate(var1);
      SessionOptions var2 = new SessionOptions();

      try {
         var2.setIntraOpNumThreads(1);
         var2.setInterOpNumThreads(1);
         this.ortSession = ortEnvironment.createSession(Files.readAllBytes(var1), var2);
      } catch (Throwable var7) {
         try {
            var2.close();
         } catch (Throwable var5) {
            var7.addSuppressed(var5);
         }

         throw var7;
      }

      var2.close();

      try {
         this.validateInputs();
         this.trajectoryModelKind = this.detectKind();
      } catch (RuntimeException | OrtException var6) {
         this.ortSession.close();
         throw var6;
      }

      this.floatBuffer = ByteBuffer.allocateDirect(240 * AimFeatureSchema.count).order(ByteOrder.nativeOrder()).asFloatBuffer();
   }

   enum TrajectoryModelKind {
      BASELINE,
      MDN;
   }

   public record TrajectoryMixture(int mixtureComponent, float[][] trajectory) {
   }
}
