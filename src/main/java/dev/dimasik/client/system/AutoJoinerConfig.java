package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.module.misc.AutoJoiner;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class AutoJoinerConfig extends ConfigFile {
   private final Map<ServerType, AutoJoinerConfig.AutoJoinerSettings> map = new EnumMap<>(ServerType.class);
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String SERVERS = "servers";
   private static final String GRIEF = "grief";
   private static final String CATEGORY = "category";
   private static final String NUMBER = "number";
   private static final String GRIEF2 = "grief";
   private static final String CATEGORY2 = "category";
   private static final String NUMBER2 = "number";

   private static String getString(JsonObject var0, String var1) {
      if (var0.has(var1) && !var0.get(var1).isJsonNull()) {
         String var2 = var0.get(var1).getAsString();
         return var2 != null && !var2.isBlank() ? var2 : null;
      } else {
         return null;
      }
   }

   public void setGrief(ServerType var1, int var2) {
      if (var1 != null && var2 >= 1) {
         AutoJoinerConfig.AutoJoinerSettings var3 = this.getSettings(var1);
         if (var3.grief() != var2 || var3.holyCategory() != null) {
            this.map.put(var1, new AutoJoinerConfig.AutoJoinerSettings(var2, null, 0));
            this.save();
         }
      }
   }

   public AutoJoinerConfig.AutoJoinerSettings getSettings(ServerType var1) {
      return this.map.getOrDefault(var1, AutoJoinerConfig.AutoJoinerSettings.EMPTY);
   }

   private static int getInt(JsonObject var0, String var1) {
      if (var0.has(var1) && !var0.get(var1).isJsonNull()) {
         JsonElement var2 = var0.get(var1);

         try {
            return var2.getAsInt();
         } catch (Exception var4) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public void saveTarget(ServerType var1, AutoJoiner.AutoJoinTarget var2) {
      if (var1 != null && var2 != null && var2.number() >= 1) {
         AutoJoinerConfig.AutoJoinerSettings var3 = this.getSettings(var1);
         if (!var2.category().name().equals(var3.holyCategory()) || var3.holyNumber() != var2.number()) {
            this.map.put(var1, new AutoJoinerConfig.AutoJoinerSettings(0, var2.category().name(), var2.number()));
            this.save();
         }
      }
   }

   public AutoJoinerConfig() {
      super(DIMASIK_CLIENT, SERVERS);
   }

   @Override
   protected void loadAccounts() {
      this.map.clear();
      String var1 = this.read();
      if (var1 != null && !var1.isBlank()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();

         for (ServerType var6 : ServerType.values()) {
            String var7 = var6.name().toLowerCase(Locale.ROOT);
            if (var2.has(var7) && var2.get(var7).isJsonObject()) {
               JsonObject var8 = var2.getAsJsonObject(var7);
               int var9 = getInt(var8, GRIEF2);
               String var10 = getString(var8, CATEGORY2);
               int var11 = getInt(var8, NUMBER2);
               AutoJoinerConfig.AutoJoinerSettings var12 = new AutoJoinerConfig.AutoJoinerSettings(var9, var10, var11);
               if (var12.hasAny()) {
                  this.map.put(var6, var12);
               }
            }
         }
      }
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();

      for (Entry var3 : this.map.entrySet()) {
         AutoJoinerConfig.AutoJoinerSettings var4 = (AutoJoinerConfig.AutoJoinerSettings)var3.getValue();
         if (var4.hasAny()) {
            JsonObject var5 = new JsonObject();
            if (var4.hasGrief()) {
               var5.addProperty(GRIEF, var4.grief());
            }

            if (var4.hasHoly()) {
               var5.addProperty(CATEGORY, var4.holyCategory());
               var5.addProperty(NUMBER, var4.holyNumber());
            }

            var1.add(((ServerType)var3.getKey()).name().toLowerCase(Locale.ROOT), var5);
         }
      }

      this.writeJson(var1);
   }

   public record AutoJoinerSettings(int grief, String holyCategory, int holyNumber) {
      public static final AutoJoinerConfig.AutoJoinerSettings EMPTY = new AutoJoinerConfig.AutoJoinerSettings(0, null, 0);

      public boolean hasHoly() {
         return this.holyCategory != null && !this.holyCategory.isBlank() && this.holyNumber > 0;
      }

      public static String holyLabel(String var0) {
         return switch (var0.toUpperCase(Locale.ROOT)) {
            case "SOLO" -> "Соло";
            case "DUO" -> "Дуо";
            case "TRIO" -> "Трио";
            case "CLAN" -> "Клан";
            default -> var0;
         };
      }

      public boolean hasAny() {
         return this.hasGrief() || this.hasHoly();
      }

      public String label() {
         if (this.hasHoly()) {
            return holyLabel(this.holyCategory) + " #" + this.holyNumber;
         } else {
            return this.hasGrief() ? "Гриф #" + this.grief : "Пока не заходили";
         }
      }

      public boolean hasGrief() {
         return this.grief > 0;
      }
   }
}
