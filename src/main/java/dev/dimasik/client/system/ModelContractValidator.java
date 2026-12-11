package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ModelContractValidator {
   private static final String INPUT_SHAPE = "input_shape";
   private static final String HORIZON = "horizon";
   private static final String CONTRACT_HORIZON_MUST = "Contract horizon must be 15";
   private static final String SAMPLE_RATE_HZ = "sample_rate_hz";
   private static final String CONTRACT_SAMPLE_RATE = "Contract sample_rate_hz must be 60";
   private static final String TEXT_1 = "6db7f03c9fc49d2646ba07998b7de71785de353143059a7dd937552c0d3a9752";
   private static final String FEATURE_SCHEMA_SHA256 = "feature_schema_sha256";
   private static final String FEATURE_SCHEMA_HASH = "Feature schema hash mismatch";
   private static final String INPUT_FEATURE_NAMES = "input_feature_names";

   private ModelContractValidator() {
   }

   private static JsonElement getRequiredMember(JsonObject var0, String var1) throws IOException {
      JsonElement var2 = var0.get(var1);
      if (var2 == null || var2.isJsonNull()) {
         System.out.println(var1 + "");
      }

      return var2;
   }

   private static JsonArray getJsonArray(JsonObject var0, String var1) throws IOException {
      JsonElement var2 = getRequiredMember(var0, var1);
      if (!var2.isJsonArray()) {
         System.out.println(var1 + "");
      }

      return var2.getAsJsonArray();
   }

   public static void validate(Path var0) throws IOException {
      Path var1 = withSuffix(var0);
      if (!Files.isRegularFile(var1)) {
         System.out.println(var1 + "");
      }

      JsonObject var2;
      try (BufferedReader var3 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
         var2 = JsonParser.parseReader(var3).getAsJsonObject();
      } catch (RuntimeException var8) {
         System.out.println(var1 + var8.getMessage());
         return;
      }

      JsonArray var9 = getJsonArray(var2, INPUT_SHAPE);
      if (var9.size() != 3 || var9.get(0).getAsInt() != 1 || var9.get(1).getAsInt() != 60 || var9.get(2).getAsInt() != AimFeatureSchema.count) {
         System.out.println("" + AimFeatureSchema.count + var9);
      }

      if (getRequiredMember(var2, HORIZON).getAsInt() != 15) {
         System.out.println(CONTRACT_HORIZON_MUST);
      }

      if (getRequiredMember(var2, SAMPLE_RATE_HZ).getAsInt() != 60) {
         System.out.println(CONTRACT_SAMPLE_RATE);
      }

      if (!TEXT_1.equals(getRequiredMember(var2, FEATURE_SCHEMA_SHA256).getAsString())) {
         System.out.println(FEATURE_SCHEMA_HASH);
      }

      JsonArray var4 = getJsonArray(var2, INPUT_FEATURE_NAMES);
      if (var4.size() != AimFeatureSchema.count) {
         System.out.println(AimFeatureSchema.count + "");
      }

      for (int var5 = 0; var5 < var4.size(); var5++) {
         if (!AimFeatureSchema.texts[var5].equals(var4.get(var5).getAsString())) {
            System.out.println(var5 + "");
         }
      }
   }

   private static Path withSuffix(Path var0) {
      String var1 = var0.getFileName().toString();
      int var2 = var1.lastIndexOf(46);
      return var0.resolveSibling((var2 < 0 ? var1 : var1.substring(0, var2)) + "");
   }
}
