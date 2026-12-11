package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.JsonOps;
import java.nio.charset.StandardCharsets;
import net.minecraft.server.packs.OverlayMetadataSection;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;

public final class ItemModelFixer {
   private static final int TEXT_1 = 88;
   private static final int TEXT_2 = 3;
   private static final String DIMASIK_RWFIXER_REVISION = "dimasik_rwfixer_revision";
   private static final JsonObject json = JsonParser.parseString(ItemModelFixer.N_TRANSLATION_0).getAsJsonObject();
   private static final String ASSETS_ITEMS_JSON = "(?:.*/)?assets/[^/]+/items/.+\\.json";
   private static final String TYPE = "type";
   private static final String SPECIAL = "special";
   private static final String MODEL = "model";
   private static final String TYPE2 = "type";
   private static final String HEAD = "head";
   private static final String KIND = "kind";
   private static final String PLAYER = "player";
   private static final String TYPE3 = "type";
   private static final String MINECRAFT_PLAYER_HEAD = "minecraft:player_head";
   private static final String TYPE4 = "type";
   private static final String PLAYER_HEAD = "player_head";
   private static final String KIND2 = "kind";
   private static final String TRANSFORMATION = "transformation";
   private static final String TRANSFORMATION2 = "transformation";
   private static final String TYPE5 = "type";
   private static final String RANGE_DISPATCH = "range_dispatch";
   private static final String PROPERTY = "property";
   private static final String CUSTOM_MODEL_DATA = "custom_model_data";
   private static final String INDEX = "index";
   private static final String INDEX2 = "index";
   private static final String PACK = "pack";
   private static final String DIMASIK_RWFIXER_REVISION2 = "dimasik_rwfixer_revision";
   private static final String DIMASIK_RWFIXER_REVISION3 = "dimasik_rwfixer_revision";
   private static final String MIN_FORMAT = "min_format";
   private static final String MAX_FORMAT = "max_format";
   private static final String N_PACK_DESCRIPTION = "{\n  \"pack\": {\"description\": \"ReallyWorld 26.2 (ready by kurinaev fixed)\"},\n  \"overlays\": {\"entries\": [{\"directory\": \"1_21_2\"}]},\n  \"sodium\": {\n    \"ignored_shaders\": [\n      \"rendertype_entity_translucent.fsh\",\n      \"rendertype_entity_translucent.vsh\"\n    ]\n  }\n}\n";
   private static final String PACK2 = "pack";
   private static final String DESCRIPTION = "description";
   private static final String DESCRIPTION2 = "description";
   private static final String REALLYWORLD_26_2 = "ReallyWorld 26.2 (RwFixed)";
   private static final String PACK_FORMAT = "pack_format";
   private static final String SUPPORTED_FORMATS = "supported_formats";
   private static final String MIN_FORMAT2 = "min_format";
   private static final String MAX_FORMAT2 = "max_format";
   private static final String OVERLAYS = "overlays";
   private static final String ENTRIES = "entries";
   private static final String FORMATS = "formats";
   private static final String MIN_FORMAT3 = "min_format";
   private static final String MIN_FORMAT4 = "min_format";
   private static final String MIN_INCLUSIVE = "min_inclusive";
   private static final String MAX_FORMAT3 = "max_format";
   private static final String MAX_FORMAT4 = "max_format";
   private static final String MAX_INCLUSIVE = "max_inclusive";
   private static final String MIN_FORMAT5 = "min_format";
   private static final String MIN_INCLUSIVE2 = "min_inclusive";
   private static final String MIN_FORMAT6 = "min_format";
   private static final String MAX_INCLUSIVE2 = "max_inclusive";
   private static final String MAX_FORMAT5 = "max_format";
   private static final String FORMATS2 = "formats";
   private static final String FORMATS3 = "formats";
   private static final String SODIUM = "sodium";
   private static final String IGNORED_SHADERS = "ignored_shaders";
   private static final String RENDERTYPE_ENTITY_TRANSLUCENT = "rendertype_entity_translucent.fsh";
   private static final String RENDERTYPE_ENTITY_TRANSLUCENT2 = "rendertype_entity_translucent.vsh";
   private static final String IGNORED_SHADERS2 = "ignored_shaders";
   private static final String DIMASIK_RWFIXER_REVISION4 = "dimasik_rwfixer_revision";
   private static final String PACK3 = "pack";
   private static final String OVERLAYS2 = "overlays";
   private static final String OVERLAYS3 = "overlays";
   private static final String MIN_INCLUSIVE3 = "min_inclusive";
   private static final String N_TRANSLATION_0 = "{\n  \"translation\": [0.5, 0.0, 0.5],\n  \"left_rotation\": [1.0, 0.0, 0.0, -0.0],\n  \"scale\": [1.0, 1.0, 1.0],\n  \"right_rotation\": [0.0, 0.0, 0.0, 1.0]\n}\n";

   private static boolean fixModel(JsonElement var0) {
      boolean var1 = false;
      if (var0.isJsonArray()) {
         for (JsonElement var3 : var0.getAsJsonArray()) {
            var1 |= fixModel(var3);
         }
      } else if (var0.isJsonObject()) {
         JsonObject var5 = var0.getAsJsonObject();
         if (matchesValue(var5, TYPE, SPECIAL) && var5.get(MODEL) instanceof JsonObject var6) {
            if (matchesValue(var6, TYPE2, HEAD) && matchesValue(var6, KIND, PLAYER)) {
               var6.addProperty(TYPE3, MINECRAFT_PLAYER_HEAD);
               var1 = true;
            }

            if (matchesValue(var6, TYPE4, PLAYER_HEAD)) {
               var1 |= var6.remove(KIND2) != null;
               if (!var5.has(TRANSFORMATION)) {
                  var5.add(TRANSFORMATION2, json.deepCopy());
                  var1 = true;
               }
            }
         }

         if (matchesValue(var5, TYPE5, RANGE_DISPATCH) && matchesValue(var5, PROPERTY, CUSTOM_MODEL_DATA) && !var5.has(INDEX)) {
            var5.addProperty(INDEX2, 0);
            var1 = true;
         }

         for (JsonElement var8 : var5.asMap().values()) {
            var1 |= fixModel(var8);
         }
      }

      return var1;
   }

   public static boolean needsFix(byte[] var0) {
      try {
         JsonObject var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
         JsonObject var2 = var1.getAsJsonObject(PACK);
         boolean var3 = var1.has(DIMASIK_RWFIXER_REVISION2) && var1.get(DIMASIK_RWFIXER_REVISION3).getAsInt() == 3 && var2.get(MIN_FORMAT).getAsInt() == 88 && var2.get(MAX_FORMAT).getAsInt() == 88;
         if (var3) {
            fixModel(var1);
         }

         return var3;
      } catch (RuntimeException var4) {
         return false;
      }
   }

   private static void fixModel(JsonObject var0) {
      PackMetadataSection.CLIENT_TYPE.codec().parse(JsonOps.INSTANCE, var0.get(PACK3)).getOrThrow(IllegalArgumentException::new);
      if (var0.has(OVERLAYS2)) {
         OverlayMetadataSection.CLIENT_TYPE.codec().parse(JsonOps.INSTANCE, var0.get(OVERLAYS3)).getOrThrow(IllegalArgumentException::new);
      }
   }

   private static JsonElement copyChild(JsonElement var0, String var1) {
      if (var0 instanceof JsonObject var2 && var2.has(var1)) {
         return var2.get(var1).deepCopy();
      } else if (var0 != null && var0.isJsonPrimitive()) {
         return var0.deepCopy();
      } else {
         return (JsonElement)(var0 instanceof JsonArray var3 && !var3.isEmpty()
            ? var3.get(MIN_INCLUSIVE3.equals(var1) ? 0 : var3.size() - 1).deepCopy()
            : new JsonPrimitive(88));
      }
   }

   private static boolean matchesValue(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && (var2.equals(var3.getAsString()) || (var2 + "").equals(var3.getAsString()));
   }

   private static JsonObject getOrCreateObject(JsonObject var0, String var1) {
      if (var0.get(var1) instanceof JsonObject var4) {
         return var4;
      } else {
         JsonObject var2 = new JsonObject();
         var0.add(var1, var2);
         return var2;
      }
   }

   public static byte[] buildPack() {
      JsonObject var0 = JsonParser.parseString(N_PACK_DESCRIPTION).getAsJsonObject();
      return buildPackMcmeta(var0);
   }

   public static byte[] fixModel(byte[] var0) {
      JsonObject var1;
      try {
         var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
      } catch (RuntimeException var3) {
         return buildPack();
      }

      return buildPackMcmeta(var1);
   }

   private static byte[] buildPackMcmeta(JsonObject var0) {
      JsonObject var1 = getOrCreateObject(var0, PACK2);
      if (!var1.has(DESCRIPTION)) {
         var1.addProperty(DESCRIPTION2, REALLYWORLD_26_2);
      }

      var1.remove(PACK_FORMAT);
      var1.remove(SUPPORTED_FORMATS);
      var1.addProperty(MIN_FORMAT2, 88);
      var1.addProperty(MAX_FORMAT2, 88);
      if (var0.get(OVERLAYS) instanceof JsonObject var2 && var2.get(ENTRIES) instanceof JsonArray var3) {
         boolean var12 = false;

         for (JsonElement var6 : var3) {
            if (var6 instanceof JsonObject var7) {
               JsonElement var8 = var7.get(FORMATS);
               if (!var7.has(MIN_FORMAT3)) {
                  var7.add(MIN_FORMAT4, copyChild(var8, MIN_INCLUSIVE));
               }

               if (!var7.has(MAX_FORMAT3)) {
                  var7.add(MAX_FORMAT4, copyChild(var8, MAX_INCLUSIVE));
               }

               var12 |= readInt(var7.get(MIN_FORMAT5)) <= PackFormat.lastPreMinorVersion(PackType.CLIENT_RESOURCES);
            }
         }

         for (JsonElement var18 : var3) {
            if (var18 instanceof JsonObject var20) {
               if (var12) {
                  JsonObject var22 = new JsonObject();
                  var22.addProperty(MIN_INCLUSIVE2, readInt(var20.get(MIN_FORMAT6)));
                  var22.addProperty(MAX_INCLUSIVE2, readInt(var20.get(MAX_FORMAT5)));
                  var20.add(FORMATS2, var22);
               } else {
                  var20.remove(FORMATS3);
               }
            }
         }
      }

      JsonObject var9 = getOrCreateObject(var0, SODIUM);
      JsonArray var10 = var9.get(IGNORED_SHADERS) instanceof JsonArray var13 ? var13 : new JsonArray();

      for (String var21 : new String[]{RENDERTYPE_ENTITY_TRANSLUCENT, RENDERTYPE_ENTITY_TRANSLUCENT2}) {
         JsonPrimitive var23 = new JsonPrimitive(var21);
         if (!var10.contains(var23)) {
            var10.add(var23);
         }
      }

      var9.add(IGNORED_SHADERS2, var10);
      var0.addProperty(DIMASIK_RWFIXER_REVISION4, 3);
      fixModel(var0);
      return var0.toString().getBytes(StandardCharsets.UTF_8);
   }

   public static String identity(String var0) {
      return var0 + "";
   }

   public static boolean isItemModel(String var0) {
      return var0.matches(ASSETS_ITEMS_JSON);
   }

   private static int readInt(JsonElement var0) {
      return var0 instanceof JsonArray var1 ? var1.get(0).getAsInt() : var0.getAsInt();
   }

   private ItemModelFixer() {
   }

   public static byte[] fixModel2(byte[] var0) {
      JsonElement var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8));
      return fixModel(var1) ? var1.toString().getBytes(StandardCharsets.UTF_8) : var0;
   }
}
