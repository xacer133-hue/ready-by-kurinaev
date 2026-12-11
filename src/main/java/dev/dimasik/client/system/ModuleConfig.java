package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.render.SwingAnimations;
import java.util.Map.Entry;

public class ModuleConfig extends ConfigFile {
   private final boolean enabled;
   private static final String DIMASIK_CONFIGS = "dimasik/configs";
   private static final String MODULE = "module";
   private static final String STATE = "State";
   private static final String AUTOBUY = "AutoBuy";
   private static final String ENABLED = "Enabled";
   private static final String WING = "Wing";
   private static final String WINGSONSELF = "WingsOnSelf";
   private static final String WINGSONFRIENDS = "WingsOnFriends";
   private static final String WINGSONOTHERS = "WingsOnOthers";
   private static final String SKINCHANGER = "SkinChanger";
   private static final String ITEMREPLACER = "ItemReplacer";
   private static final String SWORDITEMREPLACER = "SwordItemReplacer";
   private static final String MACEITEMREPLACER = "MaceItemReplacer";
   private static final String HATSENABLED = "HatsEnabled";
   private static final String HAT = "Hat";
   private static final String MASKSENABLED = "MasksEnabled";
   private static final String MASK = "Mask";
   private static final String BACKPACKSENABLED = "BackpacksEnabled";
   private static final String BACKPACK = "Backpack";
   private static final String PETSENABLED = "PetsEnabled";
   private static final String MODELS = "Models";
   private static final String FURRY = "Furry";
   private static final String COSMETICS = "Cosmetics";
   private static final String THEME = "Theme";
   private static final String HUDPOSITIONS = "HudPositions";
   private static final String AUTOBUY2 = "AutoBuy";
   private static final String AUTOBUY3 = "AutoBuy";
   private static final String STATE2 = "State";
   private static final String COSMETICS2 = "Cosmetics";
   private static final String COSMETICS3 = "Cosmetics";
   private static final String ENABLED2 = "Enabled";
   private static final String ENABLED3 = "Enabled";
   private static final String WING2 = "Wing";
   private static final String WING3 = "Wing";
   private static final String WINGSONSELF2 = "WingsOnSelf";
   private static final String WINGSONSELF3 = "WingsOnSelf";
   private static final String WINGSONFRIENDS2 = "WingsOnFriends";
   private static final String WINGSONFRIENDS3 = "WingsOnFriends";
   private static final String WINGSONOTHERS2 = "WingsOnOthers";
   private static final String WINGSONOTHERS3 = "WingsOnOthers";
   private static final String SKINCHANGER2 = "SkinChanger";
   private static final String SKINCHANGER3 = "SkinChanger";
   private static final String ITEMREPLACER2 = "ItemReplacer";
   private static final String ITEMREPLACER3 = "ItemReplacer";
   private static final String SWORDITEMREPLACER2 = "SwordItemReplacer";
   private static final String SWORDITEMREPLACER3 = "SwordItemReplacer";
   private static final String MACEITEMREPLACER2 = "MaceItemReplacer";
   private static final String MACEITEMREPLACER3 = "MaceItemReplacer";
   private static final String ITEMREPLACER4 = "ItemReplacer";
   private static final String ITEMREPLACER5 = "ItemReplacer";
   private static final String HATSENABLED2 = "HatsEnabled";
   private static final String HATSENABLED3 = "HatsEnabled";
   private static final String HAT2 = "Hat";
   private static final String HAT3 = "Hat";
   private static final String MASKSENABLED2 = "MasksEnabled";
   private static final String MASKSENABLED3 = "MasksEnabled";
   private static final String MASK2 = "Mask";
   private static final String MASK3 = "Mask";
   private static final String BACKPACKSENABLED2 = "BackpacksEnabled";
   private static final String BACKPACKSENABLED3 = "BackpacksEnabled";
   private static final String BACKPACK2 = "Backpack";
   private static final String BACKPACK3 = "Backpack";
   private static final String PETSENABLED2 = "PetsEnabled";
   private static final String PETSENABLED3 = "PetsEnabled";
   private static final String MODELS2 = "Models";
   private static final String MODELS3 = "Models";
   private static final String MODELS4 = "Models";
   private static final String FURRY2 = "Furry";
   private static final String FURRY3 = "Furry";
   private static final String FURRY4 = "Furry";
   private static final String THEME2 = "Theme";
   private static final String THEME3 = "Theme";
   private static final String THEME4 = "Theme";
   private static final String HUDPOSITIONS2 = "HudPositions";
   private static final String HUDPOSITIONS3 = "HudPositions";
   private static final String HUDPOSITIONS4 = "HudPositions";

   @Override
   protected void loadAccounts() {
      String var1 = this.read();
      if (!var1.isEmpty()) {
         JsonParser var2 = new JsonParser();
         JsonObject var3 = var2.parse(var1).getAsJsonObject();

         for (Module var5 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
            if ((!this.enabled || !(var5 instanceof SwingAnimations)) && var3.has(var5.getName())) {
               var5.fromJson(var3.get(var5.getName()).getAsJsonObject());
            }
         }

         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui().applyLanguage();
         if (var3.has(AUTOBUY2)) {
            JsonObject var18 = var3.getAsJsonObject(AUTOBUY3);
            var18.addProperty(STATE2, false);
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoBuy().fromJson(var18);
         }

         if (var3.has(COSMETICS2)) {
            JsonObject var19 = var3.getAsJsonObject(COSMETICS3);
            if (var19.has(ENABLED2)) {
               CosmeticsSettings.setEnabled5(var19.get(ENABLED3).getAsBoolean());
            }

            if (var19.has(WING2)) {
               try {
                  CosmeticsSettings.setWingVariant(WingVariant.valueOf(var19.get(WING3).getAsString()));
               } catch (IllegalArgumentException var17) {
                  CosmeticsSettings.setWingVariant(WingVariant.ANGEL);
               }
            }

            if (var19.has(WINGSONSELF2)) {
               CosmeticsSettings.setShowSelf(var19.get(WINGSONSELF3).getAsBoolean());
            }

            if (var19.has(WINGSONFRIENDS2)) {
               CosmeticsSettings.setEnabled(var19.get(WINGSONFRIENDS3).getAsBoolean());
            }

            if (var19.has(WINGSONOTHERS2)) {
               CosmeticsSettings.setEnabled7(var19.get(WINGSONOTHERS3).getAsBoolean());
            }

            if (var19.has(SKINCHANGER2)) {
               CosmeticsSettings.setCosmeticsEnabled2(var19.get(SKINCHANGER3).getAsBoolean());
            }

            if (var19.has(ITEMREPLACER2)) {
               try {
                  CosmeticsSettings.setWeaponSkin2(WeaponSkin.valueOf(var19.get(ITEMREPLACER3).getAsString()));
               } catch (IllegalArgumentException var16) {
                  CosmeticsSettings.setWeaponSkin2(WeaponSkin.ABOMINABLE_BLADE);
               }
            }

            if (var19.has(SWORDITEMREPLACER2)) {
               try {
                  CosmeticsSettings.setWeaponSkin(WeaponSkin.valueOf(var19.get(SWORDITEMREPLACER3).getAsString()));
               } catch (IllegalArgumentException var15) {
                  CosmeticsSettings.setWeaponSkin(WeaponSkin.ABOMINABLE_BLADE);
               }
            }

            if (var19.has(MACEITEMREPLACER2)) {
               try {
                  CosmeticsSettings.setWeaponSkin3(WeaponSkin.valueOf(var19.get(MACEITEMREPLACER3).getAsString()));
               } catch (IllegalArgumentException var14) {
                  CosmeticsSettings.setWeaponSkin3(WeaponSkin.ABOMINABLE_BLADE);
               }
            } else if (var19.has(ITEMREPLACER4)) {
               try {
                  CosmeticsSettings.setWeaponSkin3(WeaponSkin.valueOf(var19.get(ITEMREPLACER5).getAsString()));
               } catch (IllegalArgumentException var13) {
                  CosmeticsSettings.setWeaponSkin3(WeaponSkin.ABOMINABLE_BLADE);
               }
            }

            if (var19.has(HATSENABLED2)) {
               CosmeticsSettings.setCosmeticsEnabled(var19.get(HATSENABLED3).getAsBoolean());
            }

            if (var19.has(HAT2)) {
               CosmeticsSettings.setHat(var19.get(HAT3).getAsString());
            }

            if (var19.has(MASKSENABLED2)) {
               CosmeticsSettings.setEnabled6(var19.get(MASKSENABLED3).getAsBoolean());
            }

            if (var19.has(MASK2)) {
               try {
                  CosmeticsSettings.setEmoteFace(EmoteFace.valueOf(var19.get(MASK3).getAsString()));
               } catch (IllegalArgumentException var12) {
                  CosmeticsSettings.setEmoteFace(EmoteFace.SMILING_SUNGLASSES);
               }
            }

            if (var19.has(BACKPACKSENABLED2)) {
               CosmeticsSettings.setExtraEnabled(var19.get(BACKPACKSENABLED3).getAsBoolean());
            }

            if (var19.has(BACKPACK2)) {
               try {
                  CosmeticsSettings.setDyeColor(DyeColor.valueOf(var19.get(BACKPACK3).getAsString()));
               } catch (IllegalArgumentException var11) {
                  CosmeticsSettings.setDyeColor(DyeColor.LEATHER);
               }
            }

            if (var19.has(PETSENABLED2)) {
               CosmeticsSettings.setRenderEnabled(var19.get(PETSENABLED3).getAsBoolean());
            }

            if (var19.has(MODELS2) && var19.get(MODELS3).isJsonObject()) {
               JsonObject var21 = var19.getAsJsonObject(MODELS4);

               for (Entry var7 : var21.entrySet()) {
                  try {
                     CosmeticsSettings.selectCosmetic(CosmeticCategory.fromKey((String)var7.getKey()), ((JsonElement)var7.getValue()).getAsString());
                  } catch (IllegalArgumentException var10) {
                  }
               }
            }

            if (var19.has(FURRY2) && var19.get(FURRY3).isJsonObject()) {
               JsonObject var22 = var19.getAsJsonObject(FURRY4);

               for (Entry var24 : var22.entrySet()) {
                  try {
                     CosmeticsSettings.setCategoryEnabled(CosmeticCategory.fromKey((String)var24.getKey()), ((JsonElement)var24.getValue()).getAsBoolean());
                  } catch (IllegalArgumentException var9) {
                  }
               }
            }
         }

         if (var3.has(THEME2) && var3.get(THEME3).isJsonObject()) {
            ColorThemeManager var20 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager5();
            var20.load(var3.getAsJsonObject(THEME4));
            var20.runIfDisabled();
         }

         if (var3.has(HUDPOSITIONS2) && var3.get(HUDPOSITIONS3).isJsonObject()) {
            HudConfig.loadConfig(var3.getAsJsonObject(HUDPOSITIONS4));
         }
      }
   }

   public ModuleConfig(String var1, String var2) {
      super(var1, var2);
      this.enabled = true;
   }

   public void loadModule(Module var1) {
      if (!this.enabled || !(var1 instanceof SwingAnimations)) {
         String var2 = this.read();
         if (!var2.isEmpty()) {
            JsonParser var3 = new JsonParser();
            JsonObject var4 = var3.parse(var2).getAsJsonObject();
            if (var4.has(var1.getName())) {
               var1.fromJson(var4.get(var1.getName()).getAsJsonObject());
            }
         }
      }
   }

   @Override
   protected void save2() {
      JsonObject var1 = new JsonObject();

      for (Module var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
         if (!this.enabled || !(var3 instanceof SwingAnimations)) {
            var1.add(var3.getName(), var3.toJson());
         }
      }

      JsonObject var11 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoBuy().toJson();
      var11.addProperty(STATE, false);
      var1.add(AUTOBUY, var11);
      JsonObject var12 = new JsonObject();
      var12.addProperty(ENABLED, CosmeticsSettings.getEnabled());
      var12.addProperty(WING, CosmeticsSettings.getWingVariant().name());
      var12.addProperty(WINGSONSELF, CosmeticsSettings.getEnabled3());
      var12.addProperty(WINGSONFRIENDS, CosmeticsSettings.getEnabled4());
      var12.addProperty(WINGSONOTHERS, CosmeticsSettings.getEnabled5());
      var12.addProperty(SKINCHANGER, CosmeticsSettings.getEnabled2());
      var12.addProperty(ITEMREPLACER, CosmeticsSettings.getWeaponSkin().name());
      var12.addProperty(SWORDITEMREPLACER, CosmeticsSettings.getWeaponSkin3().name());
      var12.addProperty(MACEITEMREPLACER, CosmeticsSettings.getWeaponSkin2().name());
      var12.addProperty(HATSENABLED, CosmeticsSettings.getEnabled6());
      var12.addProperty(HAT, CosmeticsSettings.getText());
      var12.addProperty(MASKSENABLED, CosmeticsSettings.getEnabled7());
      var12.addProperty(MASK, CosmeticsSettings.getEmoteFace().name());
      var12.addProperty(BACKPACKSENABLED, CosmeticsSettings.getEnabled8());
      var12.addProperty(BACKPACK, CosmeticsSettings.getDyeColor().name());
      var12.addProperty(PETSENABLED, CosmeticsSettings.getEnabled9());
      JsonObject var4 = new JsonObject();
      JsonObject var5 = new JsonObject();

      for (CosmeticCategory var9 : CosmeticCategory.values()) {
         if (CosmeticsSettings.isCategoryEnabled2(var9)) {
            String var10 = CosmeticsSettings.getCosmetic(var9);
            if (var10 != null && !var10.isEmpty()) {
               var4.addProperty(var9.getName(), var10);
            }
         }

         if (var9.isClothing()) {
            var5.addProperty(var9.getName(), CosmeticsSettings.isCategoryEnabled(var9));
         }
      }

      var12.add(MODELS, var4);
      var12.add(FURRY, var5);
      var1.add(COSMETICS, var12);
      var1.add(THEME, DimasikClient.getDimasikClient().getClientManagerRegistry().getManager5().toJson());
      var1.add(HUDPOSITIONS, HudConfig.toJson());
      this.writeJson(var1);
   }

   public ModuleConfig() {
      super(DIMASIK_CONFIGS, MODULE);
      this.enabled = false;
   }
}
