package dev.dimasik.client.system;

import net.minecraft.resources.Identifier;

public enum WingType {
   ANGEL("Ангел", "angel", WingType.WingSpecies.AVIAN),
   PARROT("Попугай", "parrot", WingType.WingSpecies.AVIAN),
   BAT("Летучая мышь", "bat", WingType.WingSpecies.AVIAN),
   DRAGON("Дракон", "dragon", WingType.WingSpecies.AVIAN),
   EVIL("Демон", "evil", WingType.WingSpecies.AVIAN),
   FIRE("Огонь", "fire", WingType.WingSpecies.AVIAN),
   METALLIC("Металл", "metallic", WingType.WingSpecies.AVIAN),
   GOD("Бог", "god", WingType.WingSpecies.AVIAN),
   BLUE_BUTTERFLY("Синяя бабочка", "blue_butterfly", WingType.WingSpecies.INSECTOID),
   MONARCH_BUTTERFLY("Бабочка монарх", "monarch_butterfly", WingType.WingSpecies.INSECTOID),
   FAIRY("Фея", "fairy", WingType.WingSpecies.INSECTOID),
   SLIME("Слизень", "slime", WingType.WingSpecies.INSECTOID),
   KANEKI_KAGUNE("Кагуне Канеки", "kaneki_kagune", WingType.WingSpecies.KAGUNE);

   private static WingModel wingModel;
   private static WingModel wingModel2;
   private static WingModel wingModel3;
   private static WingModel wingModel4;
   private final String text;
   private final Identifier identifier;
   private final WingType.WingSpecies wingSpecies;

   WingType(String var3, String var4, WingType.WingSpecies var5) {
      this.text = var3;
      this.identifier = Identifier.fromNamespaceAndPath("dimasik", "textures/wings/" + var4 + "_wings.png");
      this.wingSpecies = var5;
   }

   public String getText() {
      return this.text;
   }

   public Identifier getIdentifier() {
      return this.identifier;
   }

   public WingAnimator createAnimator() {
      return switch (this.wingSpecies) {
         case AVIAN, ALLAY -> new WingMotion();
         case INSECTOID, KAGUNE -> new CosmeticBobbing();
      };
   }

   public WingModel getWingModel() {
      return switch (this.wingSpecies) {
         case AVIAN -> {
            if (wingModel == null) {
               wingModel = new WingBoneModel();
            }

            yield wingModel;
         }
         case INSECTOID -> {
            if (wingModel2 == null) {
               wingModel2 = new ItemModelPart();
            }

            yield wingModel2;
         }
         case KAGUNE -> {
            if (wingModel3 == null) {
               wingModel3 = new WingsModel();
            }

            yield wingModel3;
         }
         case ALLAY -> {
            if (wingModel4 == null) {
               wingModel4 = new AllayWingsModel();
            }

            yield wingModel4;
         }
      };
   }

   public static String[] getNames() {
      WingType[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].text;
      }

      return var1;
   }

   public static WingType fromName(String var0) {
      for (WingType var4 : values()) {
         if (var4.text.equals(var0)) {
            return var4;
         }
      }

      return ANGEL;
   }

   private enum WingSpecies {
      AVIAN,
      INSECTOID,
      KAGUNE,
      ALLAY;
   }
}
