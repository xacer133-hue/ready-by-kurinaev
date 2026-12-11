package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import java.util.Map.Entry;

public class FriendConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String FRIEND = "friend";
   private static final String NAME = "name";
   private static final String FAKENAME = "fakeName";
   private static final String NAME2 = "name";
   private static final String NAME3 = "name";
   private static final String NAME4 = "name";
   private static final String FAKENAME2 = "fakeName";
   private static final String FAKENAME3 = "fakeName";
   private static final String FAKENAME4 = "fakeName";

   @Override
   protected void loadAccounts() {
      if (!this.read().isEmpty()) {
         JsonParser var1 = new JsonParser();
         JsonObject var2 = var1.parse(this.read()).getAsJsonObject();
         DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().clear();

         for (Entry var4 : var2.entrySet()) {
            String var5 = (String)var4.getKey();
            String var6 = null;
            JsonElement var7 = (JsonElement)var4.getValue();
            if (var7.isJsonObject()) {
               JsonObject var8 = var7.getAsJsonObject();
               if (var8.has(NAME2) && !var8.get(NAME3).isJsonNull()) {
                  var5 = var8.get(NAME4).getAsString();
               }

               if (var8.has(FAKENAME2) && !var8.get(FAKENAME3).isJsonNull()) {
                  var6 = var8.get(FAKENAME4).getAsString();
               }
            } else if (var7.isJsonPrimitive()) {
               String var9 = var7.getAsString();
               if (!var9.equalsIgnoreCase(var5)) {
                  var6 = var9;
               }
            }

            DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().addAlias(var5, var6);
         }
      }
   }

   public FriendConfig() {
      super(DIMASIK_CLIENT, FRIEND);
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();

      for (NameAlias var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList()) {
         JsonObject var4 = new JsonObject();
         var4.addProperty(NAME, var3.getText());
         if (var3.hasAlias()) {
            var4.addProperty(FAKENAME, var3.getText2());
         }

         var1.add(var3.getText(), var4);
      }

      this.writeJson(var1);
   }
}
