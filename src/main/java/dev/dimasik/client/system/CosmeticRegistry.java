package dev.dimasik.client.system;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;

public final class CosmeticRegistry {
   private static final String[][] texts = new String[][]{
      {CosmeticRegistry.CHEF, CosmeticRegistry.SHEF_POVAR},
      {CosmeticRegistry.CAPTAIN, CosmeticRegistry.KAPITAN},
      {CosmeticRegistry.PLUMBER, CosmeticRegistry.SANTEKHNIK},
      {CosmeticRegistry.KINGS_GUARD, CosmeticRegistry.GVARDEETS},
      {CosmeticRegistry.MAGE, CosmeticRegistry.MAG},
      {CosmeticRegistry.GIBUS, CosmeticRegistry.GIBUS2},
      {CosmeticRegistry.CLOWN_NOSE, CosmeticRegistry.NOS_KLOUNA},
      {CosmeticRegistry.AI_GLASSES, CosmeticRegistry.AI_OCHKI},
      {CosmeticRegistry.MOVIE_SHADES, CosmeticRegistry.OCHKI},
      {CosmeticRegistry.EYE_PATCH, CosmeticRegistry.POVYAZKA},
      {CosmeticRegistry.GARLAND, CosmeticRegistry.GIRLYANDA},
      {CosmeticRegistry.CREWMATE, CosmeticRegistry.AMONGUS},
      {CosmeticRegistry.ADVENTURER, CosmeticRegistry.AVANTYURIST},
      {CosmeticRegistry.CRYING_BABY, CosmeticRegistry.MALYSH},
      {CosmeticRegistry.EGG_FRIEND, CosmeticRegistry.YAYTSO_FRIEND},
      {CosmeticRegistry.EGGED, CosmeticRegistry.YAYTSO},
      {CosmeticRegistry.FLAG, CosmeticRegistry.FLAG2},
      {CosmeticRegistry.FUNGUY, CosmeticRegistry.GRIBOK},
      {CosmeticRegistry.HELLBREAKER, CosmeticRegistry.VIZOR},
      {CosmeticRegistry.MAGISTRATE, CosmeticRegistry.MAGISTRAT},
      {CosmeticRegistry.SPONGE, CosmeticRegistry.GUBKA},
      {CosmeticRegistry.THEATER, CosmeticRegistry.TEATR},
      {CosmeticRegistry.MASTER_ADVENTURER, CosmeticRegistry.MASTER_AVANTYURIST},
      {CosmeticRegistry.AI_GLASSES2, CosmeticRegistry.AI_OCHKI2}
   };
   private static final Map<String, CosmeticEntry> map = new LinkedHashMap<>();
   private static boolean enabled;
   private static final String DIMASIK = "dimasik";
   private static final String DIMASIK2 = "dimasik";
   private static final String CHEF = "chef";
   private static final String SHEF_POVAR = "Шеф-повар";
   private static final String CAPTAIN = "captain";
   private static final String KAPITAN = "Капитан";
   private static final String PLUMBER = "plumber";
   private static final String SANTEKHNIK = "Сантехник";
   private static final String KINGS_GUARD = "kings_guard";
   private static final String GVARDEETS = "Гвардеец";
   private static final String MAGE = "mage";
   private static final String MAG = "Маг";
   private static final String GIBUS = "gibus";
   private static final String GIBUS2 = "Гибус";
   private static final String CLOWN_NOSE = "clown_nose";
   private static final String NOS_KLOUNA = "Нос клоуна";
   private static final String AI_GLASSES = "ai_glasses";
   private static final String AI_OCHKI = "AI-очки";
   private static final String MOVIE_SHADES = "movie_shades";
   private static final String OCHKI = "Очки";
   private static final String EYE_PATCH = "eye_patch";
   private static final String POVYAZKA = "Повязка";
   private static final String GARLAND = "garland";
   private static final String GIRLYANDA = "Гирлянда";
   private static final String CREWMATE = "crewmate";
   private static final String AMONGUS = "Амонгус";
   private static final String ADVENTURER = "adventurer";
   private static final String AVANTYURIST = "Авантюрист";
   private static final String CRYING_BABY = "crying_baby";
   private static final String MALYSH = "Малыш";
   private static final String EGG_FRIEND = "egg_friend";
   private static final String YAYTSO_FRIEND = "Яйцо-друг";
   private static final String EGGED = "egged";
   private static final String YAYTSO = "Яйцо";
   private static final String FLAG = "flag";
   private static final String FLAG2 = "Флаг";
   private static final String FUNGUY = "funguy";
   private static final String GRIBOK = "Грибок";
   private static final String HELLBREAKER = "hellbreaker";
   private static final String VIZOR = "Визор";
   private static final String MAGISTRATE = "magistrate";
   private static final String MAGISTRAT = "Магистрат";
   private static final String SPONGE = "sponge";
   private static final String GUBKA = "Губка";
   private static final String THEATER = "theater";
   private static final String TEATR = "Театр";
   private static final String MASTER_ADVENTURER = "master_adventurer";
   private static final String MASTER_AVANTYURIST = "Мастер-авантюрист";
   private static final String AI_GLASSES2 = "ai_glasses_on";
   private static final String AI_OCHKI2 = "AI-очки (вкл)";

   private CosmeticRegistry() {
   }

   public static void clear() {
      enabled = false;
      map.clear();
   }

   public static String getDefaultName() {
      return texts[0][0];
   }

   private static void ensureLoaded() {
      if (!enabled || map.size() != texts.length) {
         enabled = true;

         for (String[] var3 : texts) {
            if (!map.containsKey(var3[0])) {
               CosmeticEntry var4 = loadEntry(var3[0], var3[1]);
               if (var4 != null) {
                  map.put(var4.key(), var4);
               }
            }
         }
      }
   }

   public static CosmeticEntry get(String var0) {
      ensureLoaded();
      return map.get(var0);
   }

   private static CosmeticEntry loadEntry(String var0, String var1) {
      Identifier var2 = Identifier.fromNamespaceAndPath(DIMASIK, "hats/" + var0 + "/model.geo.json");
      Identifier var3 = Identifier.fromNamespaceAndPath(DIMASIK2, "hats/" + var0 + "/texture.png");
      Optional var4 = Minecraft.getInstance().getResourceManager().getResource(var2);
      if (var4.isEmpty()) {
         return null;
      }

      try (InputStream var5 = ((Resource)var4.get()).open()) {
         return new CosmeticEntry(var0, var1, var3, BedrockModel.parse(var5));
      } catch (Exception var10) {
         return null;
      }
   }

   public static List<CosmeticEntry> getAll() {
      ensureLoaded();
      return new ArrayList<>(map.values());
   }
}
