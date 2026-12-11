package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;

public final class CosmeticsCatalog {
   private static final Map<CosmeticCategory, List<PetCosmetic>> map = new EnumMap<>(CosmeticCategory.class);
   private static final Map<String, PetCosmetic> map2 = new LinkedHashMap<>();
   private static boolean enabled;
   private static final String DIMASIK = "dimasik";
   private static final String COSMETICS_CATALOG_JSON = "cosmetics/catalog.json";
   private static final String NAME = "name";
   private static final String DISPLAYNAME = "displayName";
   private static final String CATEGORY = "category";
   private static final String DIMASIK2 = "dimasik";
   private static final String DIMASIK3 = "dimasik";
   private static final String ANIMATION = "animation";
   private static final String ANIMATION2 = "animation";
   private static final String DIMASIK4 = "dimasik";
   private static final String ATTACH = "attach";
   private static final String ATTACH2 = "attach";
   private static final String SCALE = "scale";
   private static final String X = "x";
   private static final String Y = "y";
   private static final String Z = "z";

   public static List<PetCosmetic> getCosmetics(CosmeticCategory var0) {
      loadCatalog();
      return map.getOrDefault(var0, List.of());
   }

   private static void loadCatalog() {
      if (!enabled) {
         enabled = true;
         Identifier var0 = Identifier.fromNamespaceAndPath(DIMASIK, COSMETICS_CATALOG_JSON);
         Optional var1 = Minecraft.getInstance().getResourceManager().getResource(var0);
         if (!var1.isEmpty()) {
            try (InputStream var2 = ((Resource)var1.get()).open()) {
               for (JsonElement var5 : JsonParser.parseReader(new InputStreamReader(var2, StandardCharsets.UTF_8)).getAsJsonArray()) {
                  parseEntry(var5.getAsJsonObject());
               }
            } catch (Exception var8) {
            }
         }
      }
   }

   public static void clear() {
      enabled = false;
      map.clear();
      map2.clear();
   }

   public static String getFirstCosmeticName(CosmeticCategory var0) {
      List var1 = getCosmetics(var0);
      return var1.isEmpty() ? "" : ((PetCosmetic)var1.getFirst()).name();
   }

   private static void parseEntry(JsonObject var0) {
      String var1 = var0.get(NAME).getAsString();
      String var2 = var0.get(DISPLAYNAME).getAsString();
      CosmeticCategory var3 = CosmeticCategory.fromKey(var0.get(CATEGORY).getAsString());
      String var4 = "cosmetics/" + var3.getName() + "/" + var1 + "/";
      Identifier var5 = Identifier.fromNamespaceAndPath(DIMASIK2, var4 + "model.geo.json");
      Identifier var6 = Identifier.fromNamespaceAndPath(DIMASIK3, var4 + "texture.png");
      Optional var7 = Minecraft.getInstance().getResourceManager().getResource(var5);
      if (!var7.isEmpty()) {
         try (InputStream var8 = ((Resource)var7.get()).open()) {
            BedrockAnimation var9 = null;
            Map var10 = Map.of();
            if (var0.has(ANIMATION) && var0.get(ANIMATION2).getAsBoolean()) {
               Optional var11 = Minecraft.getInstance().getResourceManager().getResource(Identifier.fromNamespaceAndPath(DIMASIK4, var4 + "animation.json"));
               if (var11.isPresent()) {
                  try (InputStream var12 = ((Resource)var11.get()).open()) {
                     var10 = Map.copyOf(BedrockAnimation.parseAnimations(var12));
                     if (!var10.isEmpty()) {
                        var9 = (BedrockAnimation)var10.values().iterator().next();
                     }
                  }
               }
            }

            CosmeticSlot var20 = var0.has(ATTACH)
               ? CosmeticSlot.fromName(var0.get(ATTACH2).getAsString())
               : CosmeticSlot.fromCategory(var3);
            PetCosmetic var21 = new PetCosmetic(
               var1,
               var2,
               var3,
               var0.get(SCALE).getAsFloat(),
               var0.get(X).getAsFloat(),
               var0.get(Y).getAsFloat(),
               var0.get(Z).getAsFloat(),
               var6,
               BedrockModel.parseModel(var8),
               var9,
               var20,
               var10
            );
            map.computeIfAbsent(var3, var0x -> new ArrayList<>()).add(var21);
            map2.put(var3.getName() + var1, var21);
         } catch (Exception var19) {
         }
      }
   }

   public static PetCosmetic findPet(CosmeticCategory var0, String var1) {
      loadCatalog();
      return map2.get(var0.getName() + var1);
   }

   private CosmeticsCatalog() {
   }
}
