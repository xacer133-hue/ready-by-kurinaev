package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ChestStealer;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ChestStealerConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String STEALER = "stealer";

   private ChestStealer getChestStealer() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getChestStealer();
   }

   @Override
   protected void loadAccounts() {
      String var1 = this.read();
      if (!var1.isEmpty()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         LinkedHashSet var3 = new LinkedHashSet();

         for (Entry var5 : var2.entrySet()) {
            if (!((JsonElement)var5.getValue()).isJsonPrimitive()
               || !((JsonElement)var5.getValue()).getAsJsonPrimitive().isBoolean()
               || ((JsonElement)var5.getValue()).getAsBoolean()) {
               Identifier var6 = Identifier.tryParse((String)var5.getKey());
               if (var6 != null && BuiltInRegistries.ITEM.containsKey(var6)) {
                  var3.add(var6);
               }
            }
         }

         this.getChestStealer().setFilters(var3);
      }
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();

      for (Identifier var3 : this.getChestStealer().getIdentifiers()) {
         var1.addProperty(var3.toString(), true);
      }

      this.writeJson(var1);
   }

   public ChestStealerConfig() {
      super(DIMASIK_CLIENT, STEALER);
   }
}
