package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;

public final class SortPresetManager {
   public static final int TEXT_1 = 32;
   private static final int TEXT_2 = 64;
   private static final String OSNOVNOY = "Основной";
   private static final Set<String> textSet = Set.of(
      SortPresetManager.NORMAL3,
      SortPresetManager.BALL,
      SortPresetManager.PUMPKIN,
      SortPresetManager.POTION,
      SortPresetManager.FUNTIME
   );
   private final Map<String, List<SortPresetManager.SortPresetEntry>> map = new LinkedHashMap<>();
   private final Map<String, SortPresetManager.SortPreset> map2 = new LinkedHashMap<>();
   private final Map<String, Deque<List<SortPresetManager.SortPresetEntry>>> map3 = new LinkedHashMap<>();
   private final Map<String, Deque<List<SortPresetManager.SortPresetEntry>>> map4 = new LinkedHashMap<>();
   private String text2;
   private static final String OSNOVNOY2 = "Основной";
   private static final String OSTAV_KHOTYA_ODIN = "Оставь хотя бы один пресет";
   private static final String VVEDI_NAME_PRESETA = "Введи название пресета";
   private static final String NAME_NE_BOLSHE = "Название: не больше 32 символов";
   private static final String PRESET_TAKIM_NAZVANIEM = "Пресет с таким названием уже есть";
   private static final String P_CNTRL = "[\\p{Cntrl}§]";
   private static final String S = "\\s+";
   private static final String TEXT_3 = " ";
   private static final String VERSION = "version";
   private static final String ACTIVEPRESET = "activePreset";
   private static final String PRESETS = "presets";
   private static final String PRESETMODES = "presetModes";
   private static final String PRESETS2 = "presets";
   private static final String SLOTS = "slots";
   private static final String SLOTS2 = "slots";
   private static final String MISSING_INVENTORY_SLOTS = "Missing inventory slots";
   private static final String SLOTS3 = "slots";
   private static final String PRESETS3 = "presets";
   private static final String VERSION2 = "version";
   private static final String VERSION3 = "version";
   private static final String UNSUPPORTED_INVENTORY_PRESETS = "Unsupported inventory presets format";
   private static final String PRESETS4 = "presets";
   private static final String PRESETMODES2 = "presetModes";
   private static final String PRESETMODES3 = "presetModes";
   private static final String PRESETMODES4 = "presetModes";
   private static final String NO_VALID_INVENTORY = "No valid inventory presets";
   private static final String ACTIVEPRESET2 = "activePreset";
   private static final String ACTIVEPRESET3 = "activePreset";
   private static final String ACTIVEPRESET4 = "activePreset";
   private static final String ITEM = "item";
   private static final String Z0_9_Z0 = "(?:[a-z0-9_.-]+:)?[a-z0-9/._-]+";
   private static final String NAME = "name";
   private static final String NAME2 = "name";
   private static final String COUNT = "count";
   private static final String COUNT2 = "count";
   private static final String KIND = "kind";
   private static final String KIND2 = "kind";
   private static final String NORMAL = "NORMAL";
   private static final String NORMAL2 = "NORMAL";
   private static final String ITEM2 = "item";
   private static final String NAME3 = "name";
   private static final String COUNT3 = "count";
   private static final String KIND3 = "kind";
   private static final String NORMAL3 = "NORMAL";
   private static final String BALL = "BALL";
   private static final String PUMPKIN = "PUMPKIN";
   private static final String POTION = "POTION";
   private static final String FUNTIME = "FUNTIME";

   public SortPresetManager() {
      this.text2 = OSNOVNOY2;
      this.map.put(this.text2, List.of());
   }

   private boolean restorePreset(
      Map<String, Deque<List<SortPresetManager.SortPresetEntry>>> var1, Map<String, Deque<List<SortPresetManager.SortPresetEntry>>> var2
   ) {
      Deque var3 = (Deque)var1.get(this.text2);
      if (var3 != null && !var3.isEmpty()) {
         this.pushHistory(var2, this.getCurrentPresets());
         this.map.put(this.text2, (List<SortPresetManager.SortPresetEntry>)var3.removeLast());
         return true;
      } else {
         return false;
      }
   }

   public void savePreset(SortPresetManager.SortPreset var1) {
      this.map2.put(this.text2, Objects.requireNonNull(var1));
   }

   public void renamePreset(String var1) {
      String var2 = this.addPreset(var1, this.text2);
      this.map2.put(var2, this.map2.getOrDefault(this.text2, SortPresetManager.SortPreset.REALLY_WORLD));
      if (!this.text2.equals(var2)) {
         this.map2.remove(this.text2);
         if (this.map3.containsKey(this.text2)) {
            this.map3.put(var2, this.map3.remove(this.text2));
         }

         if (this.map4.containsKey(this.text2)) {
            this.map4.put(var2, this.map4.remove(this.text2));
         }
      }

      LinkedHashMap var3 = new LinkedHashMap();
      this.map.forEach((var3x, var4) -> var3.put(var3x.equals(this.text2) ? var2 : var3x, var4));
      this.map.clear();
      this.map.putAll(var3);
      this.text2 = var2;
   }

   public SortPresetManager.SortPreset getCurrentPreset() {
      return this.map2.getOrDefault(this.text2, SortPresetManager.SortPreset.REALLY_WORLD);
   }

   public String getText2() {
      return this.text2;
   }

   public void savePresets(List<SortPresetManager.SortPresetEntry> var1) {
      List var2 = List.copyOf(var1);
      if (!var2.equals(this.getCurrentPresets())) {
         this.pushHistory(this.map3, this.getCurrentPresets());
         this.map4.remove(this.text2);
         this.map.put(this.text2, var2);
      }
   }

   public boolean hasPreset() {
      return this.map3.containsKey(this.text2) && !this.map3.get(this.text2).isEmpty();
   }

   public List<String> getPresets() {
      return List.copyOf(this.map.keySet());
   }

   public boolean selectPreset(String var1) {
      if (this.map.containsKey(var1) && !this.text2.equals(var1)) {
         this.text2 = var1;
         return true;
      } else {
         return false;
      }
   }

   public boolean syncPresets() {
      return this.restorePreset(this.map3, this.map4);
   }

   private static String sanitizeName(String var0) {
      return var0 == null ? "" : var0.replaceAll(P_CNTRL, "").strip().replaceAll(S, TEXT_3);
   }

   private void pushHistory(Map<String, Deque<List<SortPresetManager.SortPresetEntry>>> var1, List<SortPresetManager.SortPresetEntry> var2) {
      Deque var3 = var1.computeIfAbsent(this.text2, var0 -> new ArrayDeque());
      if (var3.size() >= 64) {
         var3.removeFirst();
      }

      var3.addLast(var2);
   }

   public void removePreset() {
      if (this.map.size() <= 1) {
         throw new IllegalArgumentException(OSTAV_KHOTYA_ODIN);
      }

      this.map.remove(this.text2);
      this.map2.remove(this.text2);
      this.map3.remove(this.text2);
      this.map4.remove(this.text2);
      this.text2 = this.map.keySet().iterator().next();
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(VERSION, 3);
      var1.addProperty(ACTIVEPRESET, this.text2);
      JsonObject var2 = new JsonObject();
      this.map.forEach((var1x, var2x) -> {
         JsonObject var3x = new JsonObject();

         for (SortPresetManager.SortPresetEntry var5 : var2x) {
            JsonObject var6 = new JsonObject();
            var6.addProperty(ITEM2, var5.item());
            var6.addProperty(NAME3, var5.name());
            var6.addProperty(COUNT3, var5.count());
            var6.addProperty(KIND3, var5.kind());
            var3x.add(String.valueOf(var5.index()), var6);
         }

         var2.add(var1x, var3x);
      });
      var1.add(PRESETS, var2);
      JsonObject var3 = new JsonObject();
      this.map
         .keySet()
         .forEach(var2x -> var3.addProperty(var2x, this.map2.getOrDefault(var2x, SortPresetManager.SortPreset.REALLY_WORLD).name()));
      var1.add(PRESETMODES, var3);
      return var1;
   }

   private String addPreset(String var1, String var2) {
      String var3 = sanitizeName(var1);
      if (var3.isEmpty()) {
         throw new IllegalArgumentException(VVEDI_NAME_PRESETA);
      }

      if (var3.codePointCount(0, var3.length()) > 32) {
         throw new IllegalArgumentException(NAME_NE_BOLSHE);
      }

      for (String var5 : this.map.keySet()) {
         if (!var5.equals(var2) && var5.equalsIgnoreCase(var3)) {
            throw new IllegalArgumentException(PRESET_TAKIM_NAZVANIEM);
         }
      }

      return var3;
   }

   public boolean hasPreset2() {
      return this.map4.containsKey(this.text2) && !this.map4.get(this.text2).isEmpty();
   }

   public List<SortPresetManager.SortPresetEntry> getCurrentPresets() {
      return this.map.get(this.text2);
   }

   public static SortPresetManager fromJson(JsonObject var0) {
      SortPresetManager var1 = new SortPresetManager();
      if (!var0.has(PRESETS2)) {
         if (var0.has(SLOTS) && var0.get(SLOTS2).isJsonObject()) {
            var1.map.put(var1.text2, parsePresets(var0.getAsJsonObject(SLOTS3)));
            return var1;
         } else {
            throw new IllegalArgumentException(MISSING_INVENTORY_SLOTS);
         }
      } else if (var0.get(PRESETS3).isJsonObject() && (!var0.has(VERSION2) || var0.get(VERSION3).getAsInt() <= 3)) {
         var1.map.clear();

         for (Entry var3 : var0.getAsJsonObject(PRESETS4).entrySet()) {
            if (((JsonElement)var3.getValue()).isJsonObject()) {
               try {
                  String var4 = var1.addPreset((String)var3.getKey(), null);
                  var1.map.put(var4, parsePresets(((JsonElement)var3.getValue()).getAsJsonObject()));
                  if (var0.has(PRESETMODES2) && var0.get(PRESETMODES3).isJsonObject()) {
                     JsonElement var5 = var0.getAsJsonObject(PRESETMODES4).get((String)var3.getKey());
                     if (var5 != null && var5.isJsonPrimitive()) {
                        try {
                           var1.map2.put(var4, SortPresetManager.SortPreset.valueOf(var5.getAsString()));
                        } catch (IllegalArgumentException var7) {
                        }
                     }
                  }
               } catch (IllegalArgumentException var8) {
               }
            }
         }

         if (var1.map.isEmpty()) {
            throw new IllegalArgumentException(NO_VALID_INVENTORY);
         }

         String var9 = var0.has(ACTIVEPRESET2) && var0.get(ACTIVEPRESET3).isJsonPrimitive() ? var0.get(ACTIVEPRESET4).getAsString() : "";
         var1.text2 = var1.map.containsKey(var9) ? var9 : var1.map.keySet().iterator().next();
         return var1;
      } else {
         throw new IllegalArgumentException(UNSUPPORTED_INVENTORY_PRESETS);
      }
   }

   private static List<SortPresetManager.SortPresetEntry> parsePresets(JsonObject var0) {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : var0.entrySet()) {
         try {
            int var4 = Integer.parseInt((String)var3.getKey());
            if (var4 >= 0 && var4 < 41 && ((JsonElement)var3.getValue()).isJsonObject()) {
               JsonObject var5 = ((JsonElement)var3.getValue()).getAsJsonObject();
               String var6 = var5.get(ITEM).getAsString();
               if (var6.matches(Z0_9_Z0)) {
                  String var7 = var5.has(NAME) ? var5.get(NAME2).getAsString() : "";
                  int var8 = var5.has(COUNT) ? Math.max(1, var5.get(COUNT2).getAsInt()) : 1;
                  String var9 = var5.has(KIND) ? var5.get(KIND2).getAsString() : NORMAL;
                  var1.add(new SortPresetManager.SortPresetEntry(var4, var6, var7, var8, textSet.contains(var9) ? var9 : NORMAL2));
               }
            }
         } catch (RuntimeException var10) {
         }
      }

      return List.copyOf(var1);
   }

   public boolean hasChanges() {
      return this.restorePreset(this.map4, this.map3);
   }

   public void createPreset(String var1) {
      String var2 = this.addPreset(var1, null);
      this.map.put(var2, List.copyOf(this.getCurrentPresets()));
      this.map2.put(var2, this.getCurrentPreset());
      this.text2 = var2;
   }

   public record SortPresetEntry(int index, String item, String name, int count, String kind) {
   }

   public enum SortPreset {
      REALLY_WORLD("ReallyWorld"),
      FUNTIME("Funtime");

      public final String text;

      SortPreset(String var3) {
         this.text = var3;
      }

      public String getText() {
         return this.text;
      }
   }
}
