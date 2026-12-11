package dev.dimasik.client.system;

import net.minecraft.resources.Identifier;

public enum WingVariant {
   ANGEL("Ангел", "angel"),
   PARROT("Попугай", "parrot"),
   BAT("Летучая мышь", "bat"),
   DRAGON("Дракон", "dragon"),
   EVIL("Демон", "evil"),
   FIRE("Огонь", "fire"),
   METALLIC("Металл", "metallic"),
   BLUE_BUTTERFLY("Синяя бабочка", "blue_butterfly"),
   MONARCH("Бабочка монарх", "monarch_butterfly"),
   FAIRY("Фея", "fairy"),
   SLIME("Слизень", "slime"),
   KANEKI_KAGUNE("Кагуне Канеки", "kaneki_kagune");

   private final String text;
   private final Identifier identifier;

   WingVariant(String var3, String var4) {
      this.text = var3;
      this.identifier = Identifier.fromNamespaceAndPath("dimasik", "textures/wings/" + var4 + "_wings.png");
   }

   public String getText() {
      return this.text;
   }

   public Identifier getIdentifier() {
      return this.identifier;
   }

   public WingType getWingType() {
      String var1 = this.name();
      if (this == MONARCH) {
         var1 = "MONARCH_BUTTERFLY";
      }

      return WingType.valueOf(var1);
   }
}
