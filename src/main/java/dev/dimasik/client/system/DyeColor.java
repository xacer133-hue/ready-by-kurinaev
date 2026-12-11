package dev.dimasik.client.system;

public enum DyeColor {
   LEATHER("Кожаный", 10511680),
   WHITE("Белый", 16383998),
   ORANGE("Оранжевый", 16351261),
   MAGENTA("Пурпурный", 13061821),
   LIGHT_BLUE("Голубой", 3847130),
   YELLOW("Жёлтый", 16701501),
   LIME("Лаймовый", 8439583),
   PINK("Розовый", 15961002),
   GRAY("Серый", 4673362),
   LIGHT_GRAY("Светло-серый", 10329495),
   CYAN("Бирюзовый", 1481884),
   PURPLE("Фиолетовый", 8991416),
   BLUE("Синий", 3949738),
   BROWN("Коричневый", 8606770),
   GREEN("Зелёный", 6192150),
   RED("Красный", 11546150),
   BLACK("Чёрный", 1908001);

   private final String text;
   private final int count;

   DyeColor(String var3, int var4) {
      this.text = var3;
      this.count = var4;
   }

   public String getText() {
      return this.text;
   }

   public float getRed() {
      return (this.count >> 16 & 0xFF) / 255.0F;
   }

   public float getBlue2() {
      return (this.count >> 8 & 0xFF) / 255.0F;
   }

   public float getBlue() {
      return (this.count & 0xFF) / 255.0F;
   }
}
