package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.util.ArrayList;

public class ThemeSettings extends ConfigFile {
   private final ColorThemeManager manager;
   private boolean enabled;
   private static final String DIMASIK_CONFIGS = "dimasik/configs";
   private static final String THEMES = "themes";
   private static final String CURRENT = "current";
   private static final String ACTIVE = "active";
   private static final String NAME = "name";
   private static final String CREATOR = "creator";
   private static final String COLORS = "colors";
   private static final String THEMES2 = "themes";
   private static final String CURRENT2 = "current";
   private static final String CURRENT3 = "current";
   private static final String THEMES3 = "themes";
   private static final String THEMES4 = "themes";
   private static final String THEMES5 = "themes";
   private static final String NAME2 = "name";
   private static final String COLORS2 = "colors";
   private static final String COLORS3 = "colors";
   private static final String NAME3 = "name";
   private static final String CREATOR2 = "creator";
   private static final String CREATOR3 = "creator";
   private static final String UNKNOWN = "Unknown";
   private static final String COLORS4 = "colors";
   private static final String ACTIVE2 = "active";
   private static final String ACTIVE3 = "active";
   private static final String ACTIVE4 = "active";

   @Override
   protected void save2() {
      if (this.enabled) {
         JsonObject var1 = new JsonObject();
         var1.addProperty(CURRENT, this.manager.getFriendText());
         var1.add(ACTIVE, this.manager.toJson());
         JsonArray var2 = new JsonArray();

         for (FriendEntry var4 : this.manager.getEnabledFriends()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty(NAME, var4.getText());
            var5.addProperty(CREATOR, var4.getText2());
            JsonArray var6 = new JsonArray();

            for (int var10 : var4.getCounts()) {
               var6.add(var10);
            }

            var5.add(COLORS, var6);
            var2.add(var5);
         }

         var1.add(THEMES2, var2);
         this.writeJson(var1);
      }
   }

   public ThemeSettings(ColorThemeManager var1) {
      super(DIMASIK_CONFIGS, THEMES);
      this.manager = var1;
   }

   @Override
   protected void loadAccounts() {
      this.enabled = false;
      String var1 = this.read();
      if (var1 != null && !var1.isBlank()) {
         JsonElement var2 = JsonParser.parseString(var1);
         if (var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            String var4 = var3.has(CURRENT2) ? var3.get(CURRENT3).getAsString() : "";
            ArrayList var5 = new ArrayList();
            if (var3.has(THEMES3) && var3.get(THEMES4).isJsonArray()) {
               for (JsonElement var8 : var3.getAsJsonArray(THEMES5)) {
                  if (var8.isJsonObject()) {
                     JsonObject var9 = var8.getAsJsonObject();
                     if (var9.has(NAME2) && var9.has(COLORS2) && var9.get(COLORS3).isJsonArray()) {
                        String var10 = var9.get(NAME3).getAsString();
                        String var11 = var9.has(CREATOR2) ? var9.get(CREATOR3).getAsString() : UNKNOWN;
                        JsonArray var12 = var9.getAsJsonArray(COLORS4);
                        int[] var13 = new int[var12.size()];

                        for (int var14 = 0; var14 < var12.size(); var14++) {
                           var13[var14] = var12.get(var14).getAsInt();
                        }

                        var5.add(new FriendEntry(var10, var11, true, var13));
                     }
                  }
               }
            }

            JsonObject var15 = var3.has(ACTIVE2) && var3.get(ACTIVE3).isJsonObject() ? var3.getAsJsonObject(ACTIVE4) : null;
            this.manager.loadFriends(var5, var4, var15);
            this.enabled = true;
         }
      } else {
         this.enabled = !Files.exists(this.getPath());
      }
   }
}
