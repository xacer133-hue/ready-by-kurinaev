package dev.dimasik.client.system;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class ResourceJsonLoader {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(ResourceJsonLoader.DIMASIK, ResourceJsonLoader.FONTS_ICONS_JSON);
   private static final Gson gson = new Gson();
   private static final String N = "\n";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";
   private static final String DIMASIK = "dimasik";
   private static final String FONTS_ICONS_JSON = "fonts/icons.json";

   private static InputStream openStream(Identifier var0) throws IOException {
      String var1 = "/assets/" + var0.getNamespace() + "/" + var0.getPath();
      InputStream var2 = ResourceJsonLoader.class.getResourceAsStream(var1);
      if (var2 == null) {
         throw new IOException(var1);
      } else {
         return var2;
      }
   }

   private static InputStream openResource(Identifier var0) throws IOException {
      if (var0.equals(identifier)) {
         return openStream(var0);
      }

      ResourceManager var1 = Minecraft.getInstance().getResourceManager();
      return var1.getResource(var0).isPresent() ? var1.open(var0) : openStream(var0);
   }

   public static String getResourcePath(Identifier var0) {
      return readLines(var0, N);
   }

   @Generated
   private ResourceJsonLoader() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static <T> T loadJson(Identifier var0, Class<T> var1) {
      return (T)gson.fromJson(getResourcePath(var0), var1);
   }

   public static String readLines(Identifier var0, String var1) {
      try (
         InputStream var2 = openResource(var0);
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2, StandardCharsets.UTF_8));
      ) {
         return var3.lines().collect(Collectors.joining(var1));
      } catch (IOException var10) {
         throw new RuntimeException(var10);
      }
   }

   public static JsonObject loadJson(Identifier var0) {
      return JsonParser.parseString(getResourcePath(var0)).getAsJsonObject();
   }
}
