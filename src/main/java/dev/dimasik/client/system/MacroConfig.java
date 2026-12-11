package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import java.util.Map.Entry;

public class MacroConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String MACRO = "macro";

   public MacroConfig() {
      super(DIMASIK_CLIENT, MACRO);
   }

   @Override
   protected void loadAccounts() {
      if (!this.read().isEmpty()) {
         JsonParser var1 = new JsonParser();
         JsonObject var2 = var1.parse(this.read()).getAsJsonObject();
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList().clear();

         for (Entry var4 : var2.entrySet()) {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList().add(new NamedCounter((String)var4.getKey(), ((JsonElement)var4.getValue()).getAsInt()));
         }
      }
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();

      for (NamedCounter var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManagerList()) {
         var1.addProperty(var3.getText(), var3.getCount());
      }

      this.writeJson(var1);
   }
}
