package dev.dimasik.client.system;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;

public class HudConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String DRAGGABLE = "draggable";
   private static final String HUD_WITHOUT_CONFIG = "hud_without_config";
   private static final String X = "x";
   private static final String Y = "y";
   private static final String LOCKED = "locked";
   private static final String X2 = "x";
   private static final String X3 = "x";
   private static final String Y2 = "y";
   private static final String Y3 = "y";
   private static final String LOCKED2 = "locked";
   private static final String LOCKED3 = "locked";
   private static final String TEXT_1 = ":";

   @Override
   protected void loadAccounts() {
      if (!this.read().isEmpty()) {
         JsonParser var1 = new JsonParser();
         JsonObject var2 = var1.parse(this.read()).getAsJsonObject();
         loadConfig(var2);
      }
   }

   public HudConfig() {
      super(DIMASIK_CLIENT, DRAGGABLE);
   }

   public static void loadConfig(JsonObject var0) {
      for (HudElementBase var2 : DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor()) {
         if (var0.has(var2.getText())) {
            if (var0.get(var2.getText()).isJsonObject()) {
               JsonObject var3 = var0.getAsJsonObject(var2.getText());
               if (var3.has(X2)) {
                  var2.setValue(var3.get(X3).getAsFloat());
               }

               if (var3.has(Y2)) {
                  var2.setValue2(var3.get(Y3).getAsFloat());
               }

               if (var2 instanceof ScoreboardHud var4 && var3.has(LOCKED2)) {
                  var4.setEnabled3(var3.get(LOCKED3).getAsBoolean());
               }
            } else {
               String[] var5 = var0.get(var2.getText()).getAsString().split(TEXT_1);
               if (var5.length == 2) {
                  var2.setValue(Float.parseFloat(var5[0]));
                  var2.setValue2(Float.parseFloat(var5[1]));
               }
            }
         }
      }
   }

   public static JsonObject toJson() {
      JsonObject var0 = new JsonObject();

      for (HudElementBase var2 : DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor()) {
         if (!var2.getText().equals(HUD_WITHOUT_CONFIG) && !(var2 instanceof ScoreboardHud var3 && !var3.getEnabled())) {
            JsonObject var5 = new JsonObject();
            var5.addProperty(X, var2.getValue());
            var5.addProperty(Y, var2 instanceof NotificationsHud var4 ? var4.getWidth() : var2.getLayoutY());
            if (var2 instanceof ScoreboardHud var6) {
               var5.addProperty(LOCKED, var6.getEnabled3());
            }

            var0.add(var2.getText(), var5);
         }
      }

      return var0;
   }

   @Override
   protected void save2() {
      this.writeJson(toJson());
   }
}
