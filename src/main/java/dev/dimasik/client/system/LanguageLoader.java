package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map.Entry;

public final class LanguageLoader {
   private static final String ASSETS_DIMASIK_LANG = "assets/dimasik/lang/gui_en.json";
   private static final String LANG_GUI_EN = "[Lang] gui_en.json not found";

   public static void loadLanguage() {
      HashMap var0 = new HashMap();

      try {
         label67: {
            try (InputStream var1 = LanguageLoader.class.getClassLoader().getResourceAsStream(ASSETS_DIMASIK_LANG)) {
               if (var1 != null) {
                  JsonObject var2 = JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonObject();

                  for (Entry var4 : var2.entrySet()) {
                     if (((JsonElement)var4.getValue()).isJsonPrimitive()) {
                        var0.put((String)var4.getKey(), ((JsonElement)var4.getValue()).getAsString());
                     }
                  }
                  break label67;
               }

               System.err.println(LANG_GUI_EN);
               Translator.setTranslations(var0);
            }

            return;
         }
      } catch (Throwable var7) {
         System.err.println(var7.getMessage() + "");
      }

      Translator.setTranslations(var0);
      System.out.println(var0.size() + "");
   }

   private LanguageLoader() {
   }
}
