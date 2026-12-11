package dev.dimasik.client.system;

public enum CatPetSkin {
   SHTREBUX("Штребух", "shtrebux"),
   HONEY("МЁД ПО ТЕЛУ", "med"),
   OAR("Весло", "weslo");

   private final String text;
   private final String text2;

   CatPetSkin(String var3, String var4) {
      this.text = var3;
      this.text2 = var4;
   }

   public static ModuleOption[] getOptions() {
      CatPetSkin[] var0 = values();
      ModuleOption[] var1 = new ModuleOption[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = new ModuleOption(var0[var2].text);
      }

      return var1;
   }

   public static CatPetSkin fromName(String var0) {
      for (CatPetSkin var4 : values()) {
         if (var4.text.equals(var0)) {
            return var4;
         }
      }

      return SHTREBUX;
   }

   public String getText() {
      return this.text;
   }

   public void setAlpha(float var1) {
      FontManager.getManager().playSound(this.text2, var1);
   }
}
