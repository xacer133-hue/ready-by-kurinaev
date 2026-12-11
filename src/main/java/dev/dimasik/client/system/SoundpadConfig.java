package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class SoundpadConfig extends ConfigFile {
   private final SoundPadManager manager;
   private static final String DIMASIK_CONFIGS = "dimasik/configs";
   private static final String SOUNDPAD = "soundpad";
   private static final String HEARLOCAL = "HearLocal";
   private static final String LOCALVOLUME = "LocalVolume";
   private static final String BINDINGS = "Bindings";
   private static final String HEARLOCAL2 = "HearLocal";
   private static final String HEARLOCAL3 = "HearLocal";
   private static final String LOCALVOLUME2 = "LocalVolume";
   private static final String LOCALVOLUME3 = "LocalVolume";
   private static final float TEXT_1 = 0.8F;
   private static final String BINDINGS2 = "Bindings";
   private static final String BINDINGS3 = "Bindings";
   private static final String BINDINGS4 = "Bindings";

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(HEARLOCAL, this.manager.getEnabled());
      var1.addProperty(LOCALVOLUME, this.manager.getValue());
      JsonObject var2 = new JsonObject();

      for (Entry var4 : this.manager.getSoundMap().entrySet()) {
         var2.addProperty((String)var4.getKey(), (Number)var4.getValue());
      }

      var1.add(BINDINGS, var2);
      this.writeJson(var1);
   }

   @Override
   protected void loadAccounts() {
      String var1 = this.read();
      if (!var1.isBlank()) {
         JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
         boolean var3 = !var2.has(HEARLOCAL2) || var2.get(HEARLOCAL3).getAsBoolean();
         float var4 = var2.has(LOCALVOLUME2) ? var2.get(LOCALVOLUME3).getAsFloat() : TEXT_1;
         LinkedHashMap var5 = new LinkedHashMap();
         if (var2.has(BINDINGS2) && var2.get(BINDINGS3).isJsonObject()) {
            for (Entry var7 : var2.getAsJsonObject(BINDINGS4).entrySet()) {
               var5.put((String)var7.getKey(), ((JsonElement)var7.getValue()).getAsInt());
            }
         }

         this.manager.applyState(var5, var3, var4);
         this.manager.playNext(false);
      }
   }

   public SoundpadConfig(SoundPadManager var1) {
      super(DIMASIK_CONFIGS, SOUNDPAD);
      this.manager = var1;
   }
}
