package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

public final class CosmeticsSettings {
   private static boolean enabled;
   private static WingVariant wingVariant = WingVariant.ANGEL;
   private static boolean enabled2;
   private static boolean enabled3 = true;
   private static boolean enabled4 = true;
   private static boolean enabled5 = true;
   private static WeaponSkin weaponSkin = WeaponSkin.ABOMINABLE_BLADE;
   private static WeaponSkin weaponSkin2 = WeaponSkin.ABOMINABLE_BLADE;
   private static boolean enabled6;
   private static String text = CosmeticRegistry.getDefaultName();
   private static boolean enabled7;
   private static EmoteFace emoteFace = EmoteFace.SMILING_SUNGLASSES;
   private static boolean enabled8;
   private static DyeColor dyeColor = DyeColor.LEATHER;
   private static boolean enabled9;
   private static final Map<CosmeticCategory, String> map = new EnumMap<>(CosmeticCategory.class);
   private static final EnumSet<CosmeticCategory> enumSet = EnumSet.noneOf(CosmeticCategory.class);
   private static final EnumSet<CosmeticCategory> enumSet2 = EnumSet.noneOf(CosmeticCategory.class);
   private static final Map<CosmeticCategory, CategoryAnimation> map2 = new EnumMap<>(CosmeticCategory.class);
   private static final CategoryAnimation animation = new CategoryAnimation(0.0F, CosmeticsSettings.TEXT_4, EasingCurves.doubleTransform6);
   private static final CategoryAnimation animation2 = new CategoryAnimation(0.0F, CosmeticsSettings.TEXT_5, EasingCurves.doubleTransform6);
   private static final CategoryAnimation animation3 = new CategoryAnimation(0.0F, CosmeticsSettings.TEXT_6, EasingCurves.doubleTransform6);
   private static final CategoryAnimation animation4 = new CategoryAnimation(0.0F, CosmeticsSettings.TEXT_7, EasingCurves.doubleTransform6);
   private static final CategoryAnimation animation5 = new CategoryAnimation(0.0F, CosmeticsSettings.TEXT_8, EasingCurves.doubleTransform6);
   private static final String TEXT_1 = "@";
   private static final String TEXT_2 = "@";
   private static final float TEXT_3 = 8.0F;
   private static final float TEXT_4 = 8.0F;
   private static final float TEXT_5 = 8.0F;
   private static final float TEXT_6 = 8.0F;
   private static final float TEXT_7 = 8.0F;
   private static final float TEXT_8 = 8.0F;

   public static boolean getEnabled8() {
      return enabled8;
   }

   public static boolean getEnabled() {
      return enabled;
   }

   public static void toggle() {
      enabled = !enabled;
   }

   public static void resetCategory(CosmeticCategory var0) {
      map.remove(var0);
      enumSet.remove(var0);
   }

   public static String getCosmetic(CosmeticCategory var0) {
      return map.get(var0);
   }

   public static boolean isCategoryEnabled2(CosmeticCategory var0) {
      return enumSet.contains(var0);
   }

   public static boolean getEnabled5() {
      return enabled5;
   }

   public static float getCategoryAnimation2(CosmeticCategory var0) {
      return switch (var0) {
         case HATS -> getToggleAnimation();
         case MASKS -> getMasksAnimation();
         case WINGS -> getAnimationValue();
         case BACKPACKS -> getAnimation();
         case PETS -> getEmoteAnimation();
         case EARS, TAILS, PAWS, STOCKINGS, HEADS -> getCategoryAnimation(var0);
      };
   }

   public static void selectPet(PetCosmetic var0) {
      if (var0 != null) {
         selectCosmetic(var0.category(), var0.name());
      }
   }

   public static PetCosmetic resolvePet(Player var0, CosmeticCategory var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && !var0.getUUID().equals(var2.player.getUUID())) {
         UserSession var3 = IrcPartyManager.getManager().findSession(var0.getUUID(), var0.getGameProfile().name());
         if (var3 != null && var3.valid()) {
            String var4 = var3.models().get(var1.getName());
            return var4 != null && !var4.startsWith(TEXT_1) ? CosmeticsCatalog.findPet(var1, var4) : null;
         } else {
            return null;
         }
      } else {
         return isCategoryEnabled2(var1) && isCategoryEnabled(var1) ? getPetCosmetic(var1) : null;
      }
   }

   public static boolean getEnabled3() {
      return enabled3;
   }

   public static boolean getEnabled9() {
      return enabled9;
   }

   public static boolean isCategoryEnabled(CosmeticCategory var0) {
      return switch (var0) {
         case HATS -> enabled6;
         case MASKS -> enabled7;
         case WINGS -> enabled;
         case BACKPACKS -> enabled8;
         case PETS -> enabled9;
         case EARS, TAILS, PAWS, STOCKINGS, HEADS -> enumSet2.contains(var0);
      };
   }

   public static WeaponSkin getWeaponSkin() {
      return weaponSkin;
   }

   public static void setWeaponSkin3(WeaponSkin var0) {
      if (var0 != null) {
         weaponSkin2 = var0;
      }
   }

   public static WeaponSkin getWeaponSkin2() {
      return weaponSkin2;
   }

   public static WingVariant getWingVariant() {
      return wingVariant;
   }

   public static void setShowSelf(boolean var0) {
      enabled3 = var0;
   }

   public static void setWeaponSkin2(WeaponSkin var0) {
      weaponSkin = var0;
   }

   public static void setEnabled7(boolean var0) {
      enabled5 = var0;
   }

   public static WeaponSkin getWeaponSkin3() {
      return weaponSkin;
   }

   public static boolean isCosmeticsVisible(Player var0, Minecraft var1) {
      if (var1.player != null && var0.getUUID().equals(var1.player.getUUID())) {
         return enabled3;
      }

      if (isPartyMember(var0)) {
         return true;
      }

      boolean var2 = DimasikClient.getDimasikClient() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var0.getGameProfile().name());
      return var2 ? enabled4 : enabled5;
   }

   public static float getAnimationValue() {
      animation.setTargetValue(enabled ? 1.0F : 0.0F);
      return animation.getValue();
   }

   public static float getAnimation() {
      animation4.setTargetValue(enabled8 ? 1.0F : 0.0F);
      return animation4.getValue();
   }

   public static void setEnabled(boolean var0) {
      enabled4 = var0;
   }

   public static float getToggleAnimation() {
      animation2.setTargetValue(enabled6 ? 1.0F : 0.0F);
      return animation2.getValue();
   }

   public static void setWeaponSkin(WeaponSkin var0) {
      if (var0 != null) {
         weaponSkin = var0;
      }
   }

   public static void setEnabled6(boolean var0) {
      enabled7 = var0;
   }

   public static boolean getEnabled2() {
      return enabled2;
   }

   public static boolean getEnabled4() {
      return enabled4;
   }

   public static UserSession buildSession() {
      HashMap var0 = new HashMap();

      for (CosmeticCategory var4 : CosmeticCategory.values()) {
         if (isCategoryEnabled(var4) && isCategoryEnabled2(var4)) {
            String var5 = getCosmetic(var4);
            if (var5 != null && !var5.isBlank()) {
               var0.put(var4.getName(), var5);
            }
         }
      }

      if (enabled && !isCategoryEnabled2(CosmeticCategory.WINGS)) {
         var0.put(CosmeticCategory.WINGS.getName(), wingVariant.name() + "");
      }

      if (enabled6 && !isCategoryEnabled2(CosmeticCategory.HATS)) {
         var0.put(CosmeticCategory.HATS.getName(), text + "");
      }

      if (enabled7 && !isCategoryEnabled2(CosmeticCategory.MASKS)) {
         var0.put(CosmeticCategory.MASKS.getName(), emoteFace.name() + "");
      }

      if (enabled8 && !isCategoryEnabled2(CosmeticCategory.BACKPACKS)) {
         var0.put(CosmeticCategory.BACKPACKS.getName(), dyeColor.name() + "");
      }

      return new UserSession(1, Map.copyOf(var0));
   }

   private CosmeticsSettings() {
   }

   public static boolean getEnabled6() {
      return enabled6;
   }

   public static boolean isPartyMember(Player var0) {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player != null
         && !var0.getUUID().equals(var1.player.getUUID())
         && IrcPartyManager.getManager().findSession(var0.getUUID(), var0.getGameProfile().name()) != null;
   }

   public static String getCosmeticForPlayer(Player var0, CosmeticCategory var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && !var0.getUUID().equals(var2.player.getUUID())) {
         UserSession var3 = IrcPartyManager.getManager().findSession(var0.getUUID(), var0.getGameProfile().name());
         if (var3 != null && var3.valid()) {
            String var4 = var3.models().get(var1.getName());
            return var4 != null && var4.startsWith(TEXT_2) ? var4.substring(1) : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void setDyeColor(DyeColor var0) {
      if (var0 != null) {
         dyeColor = var0;
         enumSet.remove(CosmeticCategory.BACKPACKS);
      }
   }

   public static void setExtraEnabled(boolean var0) {
      enabled8 = var0;
   }

   public static void setWingVariant(WingVariant var0) {
      wingVariant = var0;
      enumSet.remove(CosmeticCategory.WINGS);
   }

   public static void setEmoteFace(EmoteFace var0) {
      if (var0 != null) {
         emoteFace = var0;
         enumSet.remove(CosmeticCategory.MASKS);
      }
   }

   public static String getWeaponSkinName() {
      return enabled2 ? weaponSkin.getText() : "";
   }

   public static void setCosmeticsEnabled2(boolean var0) {
      enabled2 = var0;
   }

   public static boolean getEnabled7() {
      return enabled7;
   }

   public static float getMasksAnimation() {
      animation3.setTargetValue(enabled7 ? 1.0F : 0.0F);
      return animation3.getValue();
   }

   public static EmoteFace getEmoteFace() {
      return emoteFace;
   }

   private static float getCategoryAnimation(CosmeticCategory var0) {
      CategoryAnimation var1 = map2.computeIfAbsent(var0, var0x -> new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform6));
      var1.setTargetValue(enumSet2.contains(var0) ? 1.0F : 0.0F);
      return var1.getValue();
   }

   public static String getText() {
      return text;
   }

   public static void setCategoryEnabled(CosmeticCategory var0, boolean var1) {
      switch (var0) {
         case HATS:
            setCosmeticsEnabled(var1);
            break;
         case MASKS:
            setEnabled6(var1);
            break;
         case WINGS:
            setEnabled5(var1);
            break;
         case BACKPACKS:
            setExtraEnabled(var1);
            break;
         case PETS:
            setRenderEnabled(var1);
            break;
         case EARS:
         case TAILS:
         case PAWS:
         case STOCKINGS:
         case HEADS:
            if (var1) {
               enumSet2.add(var0);
            } else {
               enumSet2.remove(var0);
            }
      }
   }

   public static void setEnabled5(boolean var0) {
      enabled = var0;
   }

   public static boolean shouldRender(Player var0, Minecraft var1) {
      return !enabled ? false : isCosmeticsVisible(var0, var1);
   }

   public static PetCosmetic getPetCosmetic(CosmeticCategory var0) {
      String var1 = map.computeIfAbsent(var0, CosmeticsCatalog::getFirstCosmeticName);
      PetCosmetic var2 = CosmeticsCatalog.findPet(var0, var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = CosmeticsCatalog.getFirstCosmeticName(var0);
      map.put(var0, var3);
      return CosmeticsCatalog.findPet(var0, var3);
   }

   public static DyeColor getDyeColor() {
      return dyeColor;
   }

   public static float getEmoteAnimation() {
      animation5.setTargetValue(enabled9 ? 1.0F : 0.0F);
      return animation5.getValue();
   }

   public static void setRenderEnabled(boolean var0) {
      enabled9 = var0;
   }

   public static void setCosmeticsEnabled(boolean var0) {
      enabled6 = var0;
   }

   public static void setHat(String var0) {
      if (CosmeticRegistry.get(var0) != null) {
         text = var0;
         enumSet.remove(CosmeticCategory.HATS);
      }
   }

   public static void selectCosmetic(CosmeticCategory var0, String var1) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         map.put(var0, var1);
         enumSet.add(var0);
      }
   }
}
