package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class BlockEspConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String BLOCKESP = "blockesp";
   private static final String TARGET = "target";
   private static final String COLOR = "color";
   private static final String BLOCKESP2 = "blockesp";
   private static final String BLOCKESP3 = "blockesp";
   private static final String COLOR2 = "color";
   private static final String TARGET2 = "target";
   private static final String TARGET3 = "target";
   private static final String BLOCK = "block";
   private static final String BLOCK2 = "block";
   private static final String COLOR3 = "color";
   private static final int TEXT_1 = 16777215;

   private TargetColorRegistry getTargetColorRegistry() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getTargetColorRegistry();
   }

   public BlockEspConfig() {
      super(DIMASIK_CLIENT, BLOCKESP);
   }

   @Override
   protected void save2() {
      JsonArray var1 = new JsonArray();

      for (TargetColorRegistry.TargetColor var3 : this.getTargetColorRegistry().getColors()) {
         JsonObject var4 = new JsonObject();
         var4.addProperty(TARGET, var3.target());
         var4.addProperty(COLOR, var3.color());
         var1.add(var4);
      }

      JsonObject var5 = new JsonObject();
      var5.add(BLOCKESP2, var1);
      this.writeJson(var5);
   }

   @Override
   protected void loadAccounts() {
      String var1 = this.read();
      if (!var1.isEmpty()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         JsonArray var3 = var2.getAsJsonArray(BLOCKESP3);
         if (var3 != null) {
            ArrayList var4 = new ArrayList();

            for (JsonElement var6 : var3) {
               if (var6.isJsonObject()) {
                  JsonObject var7 = var6.getAsJsonObject();
                  if (var7.has(COLOR2)) {
                     String var8 = var7.has(TARGET2) ? TARGET3 : (var7.has(BLOCK) ? BLOCK2 : null);
                     if (var8 != null) {
                        String var9 = TargetColorRegistry.normalizeIdentifier(var7.get(var8).getAsString());
                        if (var9 != null) {
                           Identifier var10 = Identifier.tryParse(var9);
                           if (var10 != null && (BuiltInRegistries.BLOCK.containsKey(var10) || BuiltInRegistries.ENTITY_TYPE.containsKey(var10))) {
                              var4.add(new TargetColorRegistry.TargetColor(var9, var7.get(COLOR3).getAsInt() & TEXT_1));
                           }
                        }
                     }
                  }
               }
            }

            this.getTargetColorRegistry().setColors(var4);
         }
      }
   }
}
