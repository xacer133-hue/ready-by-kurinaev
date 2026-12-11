package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Map.Entry;
import lombok.Generated;

public class LanguageFileLoader {
   private final HashMap<String, String> map = new HashMap<>();
   private LanguageResource languageResource = new EnglishLanguage();

   @Generated
   public HashMap<String, String> getMap() {
      return this.map;
   }

   public LanguageFileLoader() {
      this.load();
   }

   public void setLanguage(LanguageResource var1) {
      this.languageResource = var1;
      this.load();
   }

   private void load() {
      String var1 = this.languageResource.loadLanguage();
      if (var1 == null) {
         System.out.println("Error with language!");
      } else {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         this.map.clear();

         for (Entry var4 : var2.entrySet()) {
            this.map.put((String)var4.getKey(), ((JsonElement)var4.getValue()).getAsString());
         }
      }
   }
}
