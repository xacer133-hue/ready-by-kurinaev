package dev.dimasik.client.system;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;

public final class AimModelConfig {
   private static final String STANDALONE_ONNX_AIM = "standalone-onnx-aim.properties";
   private static final String STANDALONE_ONNX_AIM2 = "standalone-onnx-aim/aim_gru.onnx";
   public final Path path;
   public final boolean enabled;
   public final boolean enabled2;
   public final double amount;
   public final double amount2;
   public final int count;
   private static final String ENABLEDONSTART = "enabledOnStart";
   private static final String PADINITIALHISTORY = "padInitialHistory";
   private static final String TARGETHEIGHTRATIO = "targetHeightRatio";
   private static final double TEXT_1 = 0.82;
   private static final String TEMPERATURE = "temperature";
   private static final double TEXT_2 = 0.8;
   private static final double TEXT_3 = 0.05;
   private static final double TEXT_4 = 2.0;
   private static final String MINIMUMEFFECTIVERATEHZ = "minimumEffectiveRateHz";
   private static final String MODELPATH = "modelPath";
   private static final String STANDALONE_ONNX_AIM3 = "standalone-onnx-aim/aim_gru.onnx";
   private static final String STANDALONE_ONNX_AIM4 = "standalone-onnx-aim/aim_gru.onnx";
   private static final String STANDALONE_ONNX_AIM5 = "standalone-onnx-aim.properties";
   private static final String STANDALONE_ONNX_AIM6 = "Standalone ONNX Aim 60 Hz";
   private static final String COULD_NOT_READ = "Could not read or create {}";
   private static final String COULD_NOT_CREATE = "Could not create model directory for {}";
   private static final String MODELPATH2 = "modelPath";
   private static final String STANDALONE_ONNX_AIM7 = "standalone-onnx-aim/aim_gru.onnx";
   private static final String ENABLEDONSTART2 = "enabledOnStart";
   private static final String FALSE = "false";
   private static final String PADINITIALHISTORY2 = "padInitialHistory";
   private static final String TRUE = "true";
   private static final String TARGETHEIGHTRATIO2 = "targetHeightRatio";
   private static final String TEXT_5 = "0.82";
   private static final String TEMPERATURE2 = "temperature";
   private static final String TEXT_6 = "0.8";
   private static final String MINIMUMEFFECTIVERATEHZ2 = "minimumEffectiveRateHz";
   private static final String TEXT_7 = "55";
   private static final String TRUE2 = "true";
   private static final String FALSE2 = "false";
   private static final String text = "Invalid {}={}; using {}";
   private static final String text2 = "Invalid {}={}; using {}";
   private static final String text3 = "Invalid {}={}; using {}";

   private AimModelConfig(Properties var1, Logger var2, Path var3) {
      this.enabled = readBoolean(var1, var2, ENABLEDONSTART, false);
      this.enabled2 = readBoolean(var1, var2, PADINITIALHISTORY, true);
      this.amount = readDouble(var1, var2, TARGETHEIGHTRATIO, TEXT_1, 0.0, 1.0);
      this.amount2 = readDouble(var1, var2, TEMPERATURE, TEXT_2, TEXT_3, TEXT_4);
      this.count = readInt(var1, var2, MINIMUMEFFECTIVERATEHZ, 55, 30, 60);
      String var4 = var1.getProperty(MODELPATH, STANDALONE_ONNX_AIM3).trim();
      Path var5 = Path.of(var4.isEmpty() ? STANDALONE_ONNX_AIM4 : var4);
      this.path = (var5.isAbsolute() ? var5 : var3.resolve(var5)).normalize();
   }

   private static double readDouble(Properties var0, Logger var1, String var2, double var3, double var5, double var7) {
      try {
         double var9 = Double.parseDouble(var0.getProperty(var2, Double.toString(var3)).trim());
         if (Double.isFinite(var9) && var9 >= var5 && var9 <= var7) {
            return var9;
         }
      } catch (NumberFormatException var11) {
      }

      var1.warn(text2, new Object[]{var2, var0.getProperty(var2), var3});
      return var3;
   }

   private static boolean readBoolean(Properties var0, Logger var1, String var2, boolean var3) {
      String var4 = var0.getProperty(var2);
      if (var4 == null) {
         return var3;
      }

      return switch (var4.trim().toLowerCase(Locale.ROOT)) {
         case TRUE2 -> true;
         case FALSE2 -> false;
         default -> {
            var1.warn(text, new Object[]{var2, var4, var3});
            yield var3;
         }
      };
   }

   public static AimModelConfig load(Logger var0) {
      Path var1 = FabricLoader.getInstance().getConfigDir();
      Path var2 = var1.resolve(STANDALONE_ONNX_AIM5);
      Properties var3 = getDefaults();
      Properties var4 = new Properties(var3);

      try {
         Files.createDirectories(var1);
         if (Files.isRegularFile(var2)) {
            try (BufferedReader var5 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
               var4.load(var5);
            }
         } else {
            try (BufferedWriter var14 = Files.newBufferedWriter(var2, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE)) {
               var3.store(var14, STANDALONE_ONNX_AIM6);
            }
         }
      } catch (IOException var13) {
         var0.error(COULD_NOT_READ, var2, var13);
      }

      AimModelConfig var15 = new AimModelConfig(var4, var0, var1);

      try {
         Path var6 = var15.path.getParent();
         if (var6 != null) {
            Files.createDirectories(var6);
         }
      } catch (IOException var8) {
         var0.warn(COULD_NOT_CREATE, var15.path, var8);
      }

      return var15;
   }

   private static Properties getDefaults() {
      Properties var0 = new Properties();
      var0.setProperty(MODELPATH2, STANDALONE_ONNX_AIM7);
      var0.setProperty(ENABLEDONSTART2, FALSE);
      var0.setProperty(PADINITIALHISTORY2, TRUE);
      var0.setProperty(TARGETHEIGHTRATIO2, TEXT_5);
      var0.setProperty(TEMPERATURE2, TEXT_6);
      var0.setProperty(MINIMUMEFFECTIVERATEHZ2, TEXT_7);
      return var0;
   }

   private static int readInt(Properties var0, Logger var1, String var2, int var3, int var4, int var5) {
      try {
         int var6 = Integer.parseInt(var0.getProperty(var2, Integer.toString(var3)).trim());
         if (var6 >= var4 && var6 <= var5) {
            return var6;
         }
      } catch (NumberFormatException var7) {
      }

      var1.warn(text3, new Object[]{var2, var0.getProperty(var2), var3});
      return var3;
   }
}
