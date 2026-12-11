package dev.dimasik.client.system;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

public class LuaAnimationLoader implements SimpleSynchronousResourceReloadListener {
   private static final String HOLDMYITEMS = "holdmyitems";
   private static final String LUA_ANIMATION_LOADER = "lua_animation_loader";
   private static final String text = "global\\.(\\w+)\\s*=\\s*([^;]+)\\s*;";
   private static final String W = "\\$\\{(\\w+)\\}";
   private static final String RESPACKOPTS = "respackopts";
   private static final String R_N = "\\r?\\n";
   private static final String TEXT_1 = "0";
   private static final String N_PERSIST_VARIABLES = "\n-- PERSIST VARIABLES\n";
   private static final String REGISTRY_PUT = "registry:put('";
   private static final String TEXT_2 = "',";
   private static final String N = ")\n";
   private static final String HOLDMYITEMS_HAND_POSE = "holdmyitems/hand_pose.lua";
   private static final String HOLDMYITEMS_ITEM_POSE = "holdmyitems/item_pose.lua";
   private static final String HOLDMYITEMS_HAND_RELATIVE = "holdmyitems/hand_relative_pose.lua";
   private static final String HOLDMYITEMS_ITEM_MODEL = "holdmyitems/item_model.lua";
   private static final String HOLDMYITEMS_HAND_ADDON = "holdmyitems/hand_addon.lua";
   private static final String HOLDMYITEMS_HAND_RELATIVE2 = "holdmyitems/hand_relative_addon.lua";
   private static final String HOLDMYITEMS_ITEM_ADDON = "holdmyitems/item_addon.lua";
   private static final String HOLDMYITEMS_ITEM_MODEL2 = "holdmyitems/item_model_addon.lua";
   private static final String MINECRAFT = "minecraft";
   private static final String MINECRAFT2 = "minecraft";
   private static final String MINECRAFT3 = "minecraft";

   private String preprocessScript(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         Pattern var2 = Pattern.compile(text);
         Pattern var3 = Pattern.compile(W);
         HashSet var4 = new HashSet();
         StringBuilder var5 = new StringBuilder();
         boolean var6 = FabricLoader.getInstance().isModLoaded(RESPACKOPTS);

         for (String var10 : var1.split(R_N)) {
            String var11 = var10;
            if (!var6) {
               Matcher var12 = var3.matcher(var11);
               StringBuffer var13 = new StringBuffer();

               while (var12.find()) {
                  var12.appendReplacement(var13, TEXT_1);
               }

               var12.appendTail(var13);
               var11 = var13.toString();
            }

            Matcher var19 = var2.matcher(var11);
            StringBuffer var20 = new StringBuffer();

            boolean var14;
            for (var14 = false; var19.find(); var14 = true) {
               String var15 = var19.group(1);
               String var16 = var19.group(2).trim();
               var4.add(var15);
               var19.appendReplacement(var20, var15 + var15 + var16);
            }

            var19.appendTail(var20);
            var5.append(var14 ? var20.toString() : var11).append('\n');
         }

         if (!var4.isEmpty()) {
            var5.append(N_PERSIST_VARIABLES);

            for (String var18 : (Iterable<String>) (Iterable) var4) {
               var5.append(REGISTRY_PUT).append(var18).append(TEXT_2).append(var18).append(N);
            }
         }

         return var5.toString();
      } else {
         return var1;
      }
   }

   private void loadSingle(ResourceManager var1, String var2, Consumer<String> var3) {
      Identifier var4 = Identifier.fromNamespaceAndPath(MINECRAFT, var2);

      try {
         Resource var5 = (Resource)var1.getResource(var4).orElse(null);
         if (var5 == null) {
            var3.accept("");
            return;
         }

         try (InputStream var6 = var5.open()) {
            var3.accept(this.preprocessScript(new String(var6.readAllBytes(), StandardCharsets.UTF_8)));
         }
      } catch (Exception var11) {
         var3.accept("");
         var11.printStackTrace();
      }
   }

   public void onResourceManagerReload(ResourceManager var1) {
      GlobalStateCache.map.clear();
      GlobalStateCache.map2.clear();
      GlobalStateCache.map7.clear();
      GlobalStateCache.map5.clear();
      GlobalStateCache.map3.clear();
      this.loadSingle(var1, HOLDMYITEMS_HAND_POSE, var0 -> {
         try {
            LuaApiRegistry.luaPoseModel = new LuaPoseModel(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      this.loadSingle(var1, HOLDMYITEMS_ITEM_POSE, var0 -> {
         try {
            LuaApiRegistry.luaPoseModel3 = new LuaPoseModel(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      this.loadSingle(var1, HOLDMYITEMS_HAND_RELATIVE, var0 -> {
         try {
            LuaApiRegistry.luaPoseModel2 = new LuaPoseModel(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      this.loadSingle(var1, HOLDMYITEMS_ITEM_MODEL, var0 -> {
         try {
            LuaApiRegistry.luaAnimationModel = new LuaAnimationModel(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      LuaApiRegistry.luaPoseModelList = this.loadMultiple(var1, HOLDMYITEMS_HAND_ADDON);
      LuaApiRegistry.luaPoseModelList2 = this.loadMultiple(var1, HOLDMYITEMS_HAND_RELATIVE2);
      LuaApiRegistry.luaPoseModelList3 = this.loadMultiple(var1, HOLDMYITEMS_ITEM_ADDON);
      LuaApiRegistry.luaAnimationModelList = this.loadMultipleModel(var1, HOLDMYITEMS_ITEM_MODEL2);
   }

   public Identifier getFabricId() {
      return Identifier.fromNamespaceAndPath(HOLDMYITEMS, LUA_ANIMATION_LOADER);
   }

   private ArrayList<LuaPoseModel> loadMultiple(ResourceManager var1, String var2) {
      Identifier var3 = Identifier.fromNamespaceAndPath(MINECRAFT2, var2);
      ArrayList var4 = new ArrayList();

      try {
         for (Resource var7 : var1.getResourceStack(var3)) {
            try (InputStream var8 = var7.open()) {
               String var9 = this.preprocessScript(new String(var8.readAllBytes(), StandardCharsets.UTF_8));
               var4.add(new LuaPoseModel(var9));
            }
         }
      } catch (Exception var13) {
         var13.printStackTrace();
      }

      return var4;
   }

   private ArrayList<LuaAnimationModel> loadMultipleModel(ResourceManager var1, String var2) {
      Identifier var3 = Identifier.fromNamespaceAndPath(MINECRAFT3, var2);
      ArrayList var4 = new ArrayList();

      try {
         for (Resource var7 : var1.getResourceStack(var3)) {
            try (InputStream var8 = var7.open()) {
               String var9 = this.preprocessScript(new String(var8.readAllBytes(), StandardCharsets.UTF_8));
               var4.add(new LuaAnimationModel(var9));
            }
         }
      } catch (Exception var13) {
         var13.printStackTrace();
      }

      return var4;
   }
}
