package dev.dimasik.client.system;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.StringJoiner;

public final class FaceModelLoader {
   private final int count;
   private final int count2;
   private final int count3;
   private final int count4;
   private final int count5;
   private final int count6;
   private final int count7;
   private final double amount;
   private final double amount2;
   private final String[] texts;
   private final int[] counts;
   private final int[] counts2;
   private final double[] amounts;
   private final double[] amounts2;
   private final double[] amounts3;
   private final double[] amounts4;
   private final double[] amounts5;
   private final Map<String, float[]> map = new HashMap<>();
   private final Random random;
   private final float[][] values;
   private final double amount3;
   private final double amount4;
   private final ArrayDeque<FaceModelLoader.FaceMotionSample> deque = new ArrayDeque<>();
   private String text;
   private long time;
   private double[] amounts6;
   private double[] amounts7;
   private int count8;
   private int count9;
   private static final long time2 = Long.MIN_VALUE;
   private static final String INVALID_SAMPLING_SETTINGS = "Invalid sampling settings";
   private static final String UNSUPPORTED_MODEL_FORMAT = "Unsupported model format";
   private static final String INVALID_ARCHITECTURE = "Invalid architecture";
   private static final String INVALID_SCALE_BOUNDS = "Invalid scale bounds";
   private static final String INVALID_FEATURE_TRANSFORM = "Invalid feature transform";
   private static final String INVALID_NORMALIZATION = "Invalid normalization";
   private static final String INVALID_ACTION_UNITS = "Invalid action units";
   private static final String INVALID_TENSOR_RANK = "Invalid tensor rank";
   private static final long TEXT_1 = 20000000L;
   private static final String TENSOR_TOO_LARGE = "Tensor too large";
   private static final String NONFINITE_WEIGHT = "Nonfinite weight";
   private static final String DUPLICATE_TENSOR = "Duplicate tensor";
   private static final String TRAILING_MODEL_DATA = "Trailing model data";
   private static final String ENCODER_WEIGHT = "encoder.weight";
   private static final String ENCODER_BIAS = "encoder.bias";
   private static final String HEAD_WEIGHT = "head.weight";
   private static final String HEAD_BIAS = "head.bias";
   private static final String INVALID_DIMENSION = "Invalid dimension";
   private static final String NONFINITE_METADATA = "Nonfinite metadata";
   private static final double TEXT_2 = -60.0;
   private static final double TEXT_3 = 60.0;
   private static final String WRONG_FEATURE_COUNT = "Wrong feature count";
   private static final String NONFINITE_INPUT = "Nonfinite input";
   private static final String ENCODER = "encoder";
   private static final String HEAD = "head";
   private static final String NONFINITE_NETWORK_OUTPUT = "Nonfinite network output";
   private static final double TEXT_4 = 0.95;
   private static final double TEXT_5 = 0.95;
   private static final String EPISODEKEY = "episodeKey";
   private static final long time3 = Long.MIN_VALUE;
   private static final long time4 = Long.MIN_VALUE;
   private static final long TEXT_6 = 50000000L;
   private static final long time5 = Long.MIN_VALUE;
   private static final long TEXT_7 = 8000000L;
   private static final long time6 = Long.MIN_VALUE;
   private static final double TEXT_8 = 1000000.0;
   private static final float TEXT_9 = 8.0F;
   private static final double TEXT_10 = 33.34;
   private static final double TEXT_11 = 1000.0;
   private static final double TEXT_12 = 2.0;
   private static final double TEXT_13 = 0.15;
   private static final String OUTPUT_MUST_BELONG = "Output must belong to the current action";
   private static final String NONFINITE_OUTPUT_DELTA = "Nonfinite output delta";
   private static final long time7 = Long.MIN_VALUE;
   private static final String USAGE_HUMANAIMPOLICY_POLICY = "Usage: HumanAimPolicy policy.bin raw_features.csv";
   private static final long TEXT_14 = 42L;
   private static final String TEXT_15 = ",";
   private static final String TEXT_16 = ",";

   private void loadWeights(float[] var1) {
      int var2 = 1 + 11 * this.count6;
      double[] var3 = new double[this.count5];

      for (int var4 = 0; var4 < this.count5; var4++) {
         var3[var4] = var1[var4 * var2];
      }

      this.count8 = this.softmax(var3);
      this.count9 = 0;
      double[] var29 = null;
      double[] var5 = null;

      for (int var6 = 0; var6 < this.count6; var6++) {
         int var7 = this.count8 * var2 + 1 + 11 * var6;
         double[] var8 = new double[]{var1[var7], var1[var7 + 1]};
         double[] var9 = (double[])var8.clone();
         if (var6 > 0) {
            for (int var10 = 0; var10 < 2; var10++) {
               var9[var10] += TEXT_4 * Math.tanh(var1[var7 + 5 + var10]) * (var29[var10] - var5[var10]);
            }
         }

         double[] var30 = new double[4];

         for (int var11 = 0; var11 < 4; var11++) {
            var30[var11] = var1[var7 + 7 + var11];
         }

         int var31 = this.softmax(var30);
         double var12 = TEXT_5 * Math.tanh(var1[var7 + 4]);
         double var14 = this.random.nextGaussian();
         double var16 = var12 * var14 + Math.sqrt(1.0 - var12 * var12) * this.random.nextGaussian();
         double[] var18 = new double[]{var14, var16};
         double[] var19 = new double[2];
         double[] var20 = new double[2];
         int var21 = 0;

         for (int var22 = 0; var22 < 2; var22++) {
            double var23 = Math.min(softplus(var1[var7 + 2 + var22]) + this.amount, this.amount2) * this.amount4;
            var19[var22] = (var31 & 1 << var22) == 0 ? 0.0 : var9[var22] + var23 * var18[var22];
            double var25 = asinh(this.amounts5[var22] / this.amounts4[var22]);
            double var27 = Math.max(-var25, Math.min(var25, var19[var22]));
            if (var27 != var19[var22]) {
               var21 |= 1 << var22;
            }

            var19[var22] = var27;
            var20[var22] = Math.sinh(var19[var22]) * this.amounts4[var22];
         }

         if (var21 != 0) {
            this.count9++;
         }

         if (var6 < this.count7) {
            this.deque.add(new FaceModelLoader.FaceMotionSample(var20, var21));
         }

         var29 = var19;
         var5 = var8;
      }
   }

   public FaceModelLoader(Path var1, long var2) throws IOException {
      this(var1, var2, 1.0, 1.0);
   }

   private static float[] transform(float[] var0, float[] var1, float[] var2) {
      float[] var3 = new float[var1.length];

      for (int var4 = 0; var4 < var3.length; var4++) {
         double var5 = var1[var4];
         int var7 = var4 * var2.length;

         for (int var8 = 0; var8 < var2.length; var8++) {
            var5 += (double)var0[var7 + var8] * var2[var8];
         }

         var3[var4] = (float)var5;
      }

      return var3;
   }

   private static String readString(DataInputStream var0) throws IOException {
      int var1 = readDimension(var0);
      byte[] var2 = var0.readNBytes(var1);
      if (var2.length != var1) {
         throw new EOFException();
      } else {
         return new String(var2, StandardCharsets.UTF_8);
      }
   }

   private int softmax(double[] var1) {
      double var2 = Arrays.stream(var1).max().orElseThrow();
      double var4 = 0.0;
      double[] var6 = new double[var1.length];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = Math.exp((var1[var7] - var2) / this.amount3);
         var4 += var6[var7];
      }

      double var10 = this.random.nextDouble() * var4;

      for (int var9 = 0; var9 < var6.length; var9++) {
         var10 -= var6[var9];
         if (var10 < 0.0) {
            return var9;
         }
      }

      return var6.length - 1;
   }

   public static void main(String[] var0) throws Exception {
      if (var0.length != 2) {
         throw new IllegalArgumentException(USAGE_HUMANAIMPOLICY_POLICY);
      }

      FaceModelLoader var1 = new FaceModelLoader(Path.of(var0[0]), TEXT_14);

      String var3;
      try (BufferedReader var2 = Files.newBufferedReader(Path.of(var0[1]))) {
         while ((var3 = var2.readLine()) != null) {
            if (!var3.isBlank()) {
               String[] var4 = var3.split(TEXT_15);
               float[] var5 = new float[var4.length];

               for (int var6 = 0; var6 < var4.length; var6++) {
                  var5[var6] = Float.parseFloat(var4[var6]);
               }

               float[] var14 = var1.normalizeFeatures(var5);
               StringJoiner var7 = new StringJoiner(TEXT_16);

               for (float var11 : var14) {
                  var7.add(Float.toString(var11));
               }

               System.out.println(var7);
            }
         }
      }
   }

   private float[] getFaceData(String var1, float[] var2) {
      float[] var3 = this.map.get(var1 + "");
      float[] var4 = this.map.get(var1 + "");
      return transform(var3, var4, var2);
   }

   private static double sigmoid(double var0) {
      return 1.0 / (1.0 + Math.exp(-Math.max(TEXT_2, Math.min(TEXT_3, var0))));
   }

   public void reset() {
      for (float[] var4 : this.values) {
         Arrays.fill(var4, 0.0F);
      }

      this.deque.clear();
      this.text = null;
      this.time = time7;
      this.amounts6 = null;
      this.amounts7 = null;
      this.count8 = -1;
      this.count9 = 0;
   }

   public void validateOutput(long var1, double var3, double var5) {
      if (this.amounts6 == null || var1 != this.time) {
         throw new IllegalStateException(OUTPUT_MUST_BELONG);
      }

      if (Double.isFinite(var3) && Double.isFinite(var5)) {
         this.amounts7 = new double[]{var3, var5};
      } else {
         throw new IllegalArgumentException(NONFINITE_OUTPUT_DELTA);
      }
   }

   public String[] getTexts() {
      return (String[])this.texts.clone();
   }

   private static double[] readDoubles(DataInputStream var0, int var1) throws IOException {
      double[] var2 = new double[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var0.readDouble();
         if (!Double.isFinite(var2[var3])) {
            throw new IOException(NONFINITE_METADATA);
         }
      }

      return var2;
   }

   private static int readDimension(DataInputStream var0) throws IOException {
      int var1 = var0.readInt();
      if (var1 >= 1 && var1 <= 10000) {
         return var1;
      } else {
         throw new IOException(INVALID_DIMENSION);
      }
   }

   private static double softplus(double var0) {
      return Math.max(var0, 0.0) + Math.log1p(Math.exp(-Math.abs(var0)));
   }

   public FaceModelLoader(Path var1, long var2, double var4, double var6) throws IOException {
      this.time = time2;
      this.count8 = -1;
      if (var4 > 0.0 && var6 >= 0.0 && Double.isFinite(var4) && Double.isFinite(var6)) {
         this.amount3 = var4;
         this.amount4 = var6;
         this.random = new Random(var2);

         try (DataInputStream var8 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var1)))) {
            if (!Arrays.equals(var8.readNBytes(4), new byte[]{72, 65, 77, 49}) || var8.readInt() != 1) {
               throw new IOException(UNSUPPORTED_MODEL_FORMAT);
            }

            this.count = readDimension(var8);
            this.count2 = readDimension(var8);
            this.count3 = readDimension(var8);
            this.count4 = readDimension(var8);
            this.count5 = readDimension(var8);
            this.count6 = readDimension(var8);
            this.count7 = readDimension(var8);
            if (this.count4 > 16 || this.count5 > 64 || this.count6 > 120 || this.count7 > this.count6) {
               throw new IOException(INVALID_ARCHITECTURE);
            }

            this.amount = var8.readDouble();
            this.amount2 = var8.readDouble();
            if (!(this.amount > 0.0) || !(this.amount2 >= this.amount)) {
               throw new IOException(INVALID_SCALE_BOUNDS);
            }

            this.texts = new String[readDimension(var8)];

            for (int var9 = 0; var9 < this.texts.length; var9++) {
               this.texts[var9] = readString(var8);
            }

            this.counts = new int[this.count];
            this.counts2 = new int[this.count];
            this.amounts = new double[this.count];

            for (int var20 = 0; var20 < this.count; var20++) {
               this.counts[var20] = var8.readInt();
               this.counts2[var20] = var8.readInt();
               this.amounts[var20] = var8.readDouble();
               if (this.counts[var20] < 0
                  || this.counts[var20] >= this.texts.length
                  || this.counts2[var20] < 0
                  || this.counts2[var20] > 4
                  || !(this.amounts[var20] > 0.0)) {
                  throw new IOException(INVALID_FEATURE_TRANSFORM);
               }
            }

            this.amounts2 = readDoubles(var8, this.count);
            this.amounts3 = readDoubles(var8, this.count);
            this.amounts4 = readDoubles(var8, 2);
            this.amounts5 = readDoubles(var8, 2);

            for (double var12 : this.amounts3) {
               if (!(var12 > 0.0)) {
                  throw new IOException(INVALID_NORMALIZATION);
               }
            }

            for (int var22 = 0; var22 < 2; var22++) {
               if (!(this.amounts4[var22] > 0.0) || !(this.amounts5[var22] > 0.0)) {
                  throw new IOException(INVALID_ACTION_UNITS);
               }
            }

            int var23 = readDimension(var8);

            for (int var24 = 0; var24 < var23; var24++) {
               String var25 = readString(var8);
               int var26 = readDimension(var8);
               long var13 = 1L;
               if (var26 > 4) {
                  throw new IOException(INVALID_TENSOR_RANK);
               }

               for (int var15 = 0; var15 < var26; var15++) {
                  var13 *= readDimension(var8);
                  if (var13 > TEXT_1) {
                     throw new IOException(TENSOR_TOO_LARGE);
                  }
               }

               float[] var27 = new float[(int)var13];

               for (int var16 = 0; var16 < var27.length; var16++) {
                  var27[var16] = var8.readFloat();
                  if (!Float.isFinite(var27[var16])) {
                     throw new IOException(NONFINITE_WEIGHT);
                  }
               }

               if (this.map.put(var25, var27) != null) {
                  throw new IOException(DUPLICATE_TENSOR);
               }
            }

            if (var8.read() != -1) {
               throw new IOException(TRAILING_MODEL_DATA);
            }
         }

         this.validateEntry(ENCODER_WEIGHT, this.count2 * this.count);
         this.validateEntry(ENCODER_BIAS, this.count2);

         for (int var19 = 0; var19 < this.count4; var19++) {
            this.validateEntry(var19 + "", 3 * this.count3 * (var19 == 0 ? this.count2 : this.count3));
            this.validateEntry(var19 + "", 3 * this.count3 * this.count3);
            this.validateEntry(var19 + "", 3 * this.count3);
            this.validateEntry(var19 + "", 3 * this.count3);
         }

         this.validateEntry(HEAD_WEIGHT, this.count5 * (1 + 11 * this.count6) * this.count3);
         this.validateEntry(HEAD_BIAS, this.count5 * (1 + 11 * this.count6));
         this.values = new float[this.count4][this.count3];
      } else {
         throw new IllegalArgumentException(INVALID_SAMPLING_SETTINGS);
      }
   }

   private void validateEntry(String var1, int var2) throws IOException {
      if (!this.map.containsKey(var1) || this.map.get(var1).length != var2) {
         throw new IOException(var1 + "");
      }
   }

   public float[] readFloats(Map<String, ? extends Number> var1) {
      float[] var2 = new float[this.texts.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         Number var4 = (Number)var1.get(this.texts[var3]);
         if (var4 == null) {
            throw new IllegalArgumentException(this.texts[var3] + "");
         }

         var2[var3] = var4.floatValue();
         if (!Float.isFinite(var2[var3])) {
            throw new IllegalArgumentException(this.texts[var3] + "");
         }
      }

      return var2;
   }

   public FaceModelLoader.FaceMotionFrame getFrame(Map<String, ? extends Number> var1, String var2, long var3) {
      Objects.requireNonNull(var2, EPISODEKEY);
      if (!var2.equals(this.text)) {
         this.reset();
         this.text = var2;
      }

      if (this.time != time3 && var3 <= this.time) {
         return null;
      }

      if (this.time != time4 && var3 - this.time > TEXT_6) {
         this.reset();
         this.text = var2;
      }

      if (this.time != time5 && var3 - this.time < TEXT_7) {
         return null;
      }

      float[] var5 = this.readFloats(var1);
      if (this.time != time6) {
         var5[0] = (float)((var3 - this.time) / TEXT_8);
      }

      if (!(var5[0] < TEXT_9) && !(var5[0] > TEXT_10)) {
         if (this.amounts6 != null) {
            double var6 = var5[0] / TEXT_11;

            for (int var8 = 0; var8 < 2; var8++) {
               double var9 = this.amounts7 == null ? this.amounts6[var8] * var6 : this.amounts7[var8];
               double var11 = var5[12 + var8] * var6;
               if (Math.abs(var11 - var9) > Math.max(TEXT_12 * var6, TEXT_13 * Math.abs(var9))) {
                  this.deque.clear();
               }
            }
         }

         this.amounts7 = null;
         float[] var13 = this.normalizeFeatures(var5);
         if (this.deque.isEmpty()) {
            this.loadWeights(var13);
         }

         FaceModelLoader.FaceMotionSample var7 = this.deque.removeFirst();
         this.amounts6 = var7.velocity();
         this.time = var3;
         return new FaceModelLoader.FaceMotionFrame(this.amounts6[0], this.amounts6[1], this.count8, this.count9, var3, var7.clippedAxes());
      } else {
         this.reset();
         this.text = var2;
         this.time = var3;
         return null;
      }
   }

   private static double asinh(double var0) {
      return Math.copySign(Math.log(Math.abs(var0) + Math.hypot(var0, 1.0)), var0);
   }

   public float[] normalizeFeatures(float[] var1) {
      if (var1.length != this.texts.length) {
         throw new IllegalArgumentException(WRONG_FEATURE_COUNT);
      }

      for (float var5 : var1) {
         if (!Float.isFinite(var5)) {
            throw new IllegalArgumentException(NONFINITE_INPUT);
         }
      }

      float[] var14 = new float[this.count];

      for (int var16 = 0; var16 < this.count; var16++) {
         double var20 = var1[this.counts[var16]];
         double var6 = this.amounts[var16];

         var20 = switch (this.counts2[var16]) {
            case 0 -> var20 / var6;
            case 1 -> asinh(var20 / var6);
            case 2 -> Math.sin(var20 * var6);
            case 3 -> Math.cos(var20 * var6);
            case 4 -> Math.log1p(Math.max(var20, 0.0) / var6);
            default -> throw new IllegalStateException();
         };
         var14[var16] = (float)(((float)var20 - this.amounts2[var16]) / this.amounts3[var16]);
      }

      var14 = this.getFaceData(ENCODER, var14);

      for (int var17 = 0; var17 < var14.length; var17++) {
         var14[var17] = (float)(var14[var17] * sigmoid(var14[var17]));
      }

      for (int var18 = 0; var18 < this.count4; var18++) {
         float[] var22 = transform(this.map.get(var18 + ""), this.map.get(var18 + ""), var14);
         float[] var24 = transform(this.map.get(var18 + ""), this.map.get(var18 + ""), this.values[var18]);
         float[] var26 = new float[this.count3];

         for (int var7 = 0; var7 < this.count3; var7++) {
            double var8 = sigmoid(var22[var7] + var24[var7]);
            double var10 = sigmoid(var22[this.count3 + var7] + var24[this.count3 + var7]);
            double var12 = Math.tanh(var22[2 * this.count3 + var7] + var8 * var24[2 * this.count3 + var7]);
            var26[var7] = (float)((1.0 - var10) * var12 + var10 * this.values[var18][var7]);
         }

         this.values[var18] = var26;
         var14 = var26;
      }

      float[] var19 = this.getFaceData(HEAD, var14);

      for (float var28 : var19) {
         if (!Float.isFinite(var28)) {
            this.reset();
            throw new IllegalStateException(NONFINITE_NETWORK_OUTPUT);
         }
      }

      return var19;
   }

   private record FaceMotionSample(double[] velocity, int clippedAxes) {
   }

   public record FaceMotionFrame(double yawVelocity, double pitchVelocity, int component, int clippedSteps, long timestampNs, int clippedAxes) {
   }
}
