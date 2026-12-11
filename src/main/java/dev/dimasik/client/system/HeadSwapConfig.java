package dev.dimasik.client.system;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.HeadSwap;
import net.minecraft.resources.Identifier;

public final class HeadSwapConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String HEADSWAP = "headswap";
   private static final String ITEM = "item";
   private static final String NAME = "name";
   private static final String ITEM2 = "item";
   private static final String NAME2 = "name";
   private static final String ITEM3 = "item";
   private static final String NAME3 = "name";

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();
      HeadSwap var2 = this.getHeadSwap();
      if (var2.isReady()) {
         Identifier var3 = var2.getTexture();
         if (var3 != null) {
            var1.addProperty(ITEM, var3.toString());
         }

         var1.addProperty(NAME, var2.getText3());
      }

      this.writeJson(var1);
   }

   public HeadSwapConfig() {
      super(DIMASIK_CLIENT, HEADSWAP);
   }

   @Override
   protected void loadAccounts() {
      String var1 = this.read();
      if (!var1.isEmpty()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         if (var2.has(ITEM2) && var2.has(NAME2)) {
            Identifier var3 = Identifier.tryParse(var2.get(ITEM3).getAsString());
            String var4 = var2.get(NAME3).getAsString();
            this.getHeadSwap().setItem(var3, var4);
         } else {
            this.getHeadSwap().reset();
         }
      }
   }

   private HeadSwap getHeadSwap() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHeadSwap();
   }
}
