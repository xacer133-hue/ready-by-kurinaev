package dev.dimasik.client.system;

public enum CosmeticSlot {
   HEAD,
   BODY,
   ARMS,
   LEGS,
   PAWS,
   STOCKINGS,
   WORLD;

   public static CosmeticSlot fromName(String var0) {
      return switch (var0) {
         case "head" -> HEAD;
         case "body" -> BODY;
         case "arms" -> ARMS;
         case "legs" -> LEGS;
         case "paws" -> PAWS;
         case "stockings" -> STOCKINGS;
         case "world" -> WORLD;
         default -> throw new IllegalArgumentException(var0);
      };
   }

   public static CosmeticSlot fromCategory(CosmeticCategory var0) {
      return switch (var0) {
         case HATS, MASKS, EARS, HEADS -> HEAD;
         case PAWS -> PAWS;
         case STOCKINGS -> STOCKINGS;
         case WINGS, BACKPACKS, PETS, TAILS -> BODY;
      };
   }

   public boolean isWorld() {
      return this == WORLD;
   }
}
