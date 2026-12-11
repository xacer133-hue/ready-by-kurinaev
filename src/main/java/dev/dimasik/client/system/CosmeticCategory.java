package dev.dimasik.client.system;

public enum CosmeticCategory {
   HATS,
   MASKS,
   WINGS,
   BACKPACKS,
   PETS,
   EARS,
   TAILS,
   PAWS,
   STOCKINGS,
   HEADS;

   public static CosmeticCategory fromKey(String var0) {
      return switch (var0) {
         case "hats" -> HATS;
         case "masks" -> MASKS;
         case "wings" -> WINGS;
         case "backpacks" -> BACKPACKS;
         case "pets" -> PETS;
         case "ears" -> EARS;
         case "tails" -> TAILS;
         case "paws" -> PAWS;
         case "dresses", "stockings" -> STOCKINGS;
         case "heads" -> HEADS;
         default -> throw new IllegalArgumentException(var0);
      };
   }

   public String getName() {
      return this.name().toLowerCase();
   }

   public boolean isClothing() {
      return this == EARS || this == TAILS || this == PAWS || this == STOCKINGS || this == HEADS;
   }
}
