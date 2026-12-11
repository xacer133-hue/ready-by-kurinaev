package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;

public final class AccountConfig extends ConfigFile {
   private final List<AccountConfig.AccountEntry> accountEntryList = new ArrayList<>();
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String ACCOUNTS = "accounts";
   private static final String NAME = "name";
   private static final String DATE = "date";
   private static final String FAVORITE = "favorite";
   private static final String ACCOUNTS2 = "accounts";
   private static final String ACCOUNTS3 = "accounts";
   private static final String ACCOUNTS4 = "accounts";
   private static final String ACCOUNTS5 = "accounts";
   private static final String NAME2 = "name";
   private static final String DATE2 = "date";
   private static final String NAME3 = "name";
   private static final String DATE3 = "date";
   private static final String FAVORITE2 = "favorite";
   private static final String FAVORITE3 = "favorite";

   public List<AccountConfig.AccountEntry> getAccounts() {
      return List.copyOf(this.accountEntryList);
   }

   public void setAccounts(List<AccountConfig.AccountEntry> var1) {
      this.accountEntryList.clear();
      this.accountEntryList.addAll(var1);
      this.save();
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (AccountConfig.AccountEntry var4 : this.accountEntryList) {
         JsonObject var5 = new JsonObject();
         var5.addProperty(NAME, var4.name());
         var5.addProperty(DATE, var4.date());
         var5.addProperty(FAVORITE, var4.favorite());
         var2.add(var5);
      }

      var1.add(ACCOUNTS2, var2);
      this.writeJson(var1);
   }

   public AccountConfig() {
      super(DIMASIK_CLIENT, ACCOUNTS);
   }

   @Override
   protected void loadAccounts() {
      this.accountEntryList.clear();
      String var1 = this.read();
      if (var1 != null && !var1.isBlank()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         if (var2.has(ACCOUNTS3) && var2.get(ACCOUNTS4).isJsonArray()) {
            for (JsonElement var4 : var2.getAsJsonArray(ACCOUNTS5)) {
               if (var4.isJsonObject()) {
                  JsonObject var5 = var4.getAsJsonObject();
                  if (var5.has(NAME2) && var5.has(DATE2)) {
                     String var6 = var5.get(NAME3).getAsString();
                     String var7 = var5.get(DATE3).getAsString();
                     boolean var8 = var5.has(FAVORITE2) && var5.get(FAVORITE3).getAsBoolean();
                     if (!var6.isBlank()) {
                        this.accountEntryList.add(new AccountConfig.AccountEntry(var6, var7, var8));
                     }
                  }
               }
            }
         }
      }
   }

   public record AccountEntry(String name, String date, boolean favorite) {
   }
}
