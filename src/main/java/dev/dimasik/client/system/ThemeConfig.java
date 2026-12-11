package dev.dimasik.client.system;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lombok.Generated;

public class ThemeConfig extends ConfigFile {
   private String text3 = MainMenuTheme.CLASSIC.getText();
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String MAINMENU = "mainmenu";
   private static final String THEME = "theme";
   private static final String THEME2 = "theme";
   private static final String THEME3 = "theme";
   private static final String THEME4 = "theme";

   public ThemeConfig() {
      super(DIMASIK_CLIENT, MAINMENU);
   }

   public void setTheme(String var1) {
      this.text3 = MainMenuTheme.fromName(var1).getText();
      this.save();
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(THEME, this.text3);
      this.writeJson(var1);
   }

   public MainMenuTheme getMainMenuTheme() {
      return MainMenuTheme.fromName(this.text3);
   }

   @Override
   protected void loadAccounts() {
      String var1 = this.read();
      if (var1 != null && !var1.isBlank()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         if (var2.has(THEME2) && !var2.get(THEME3).isJsonNull()) {
            this.text3 = MainMenuTheme.fromName(var2.get(THEME4).getAsString()).getText();
         }
      }
   }

   @Generated
   public String getText3() {
      return this.text3;
   }
}
