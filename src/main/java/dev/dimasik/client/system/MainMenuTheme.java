package dev.dimasik.client.system;

import net.minecraft.resources.Identifier;

public enum MainMenuTheme {
   CLASSIC("classic", "Классика", false, false, 175, 210, 255, 232, 64, 64);

   private final String text;
   private final String text2;
   private final boolean enabled;
   private final boolean enabled2;
   private final int count;
   private final int count2;
   private final int count3;
   private final int count4;
   private final int count5;
   private final int count6;

   MainMenuTheme(String var3, String var4, boolean var5, boolean var6, int var7, int var8, int var9, int var10, int var11, int var12) {
      this.text = var3;
      this.text2 = var4;
      this.enabled = var5;
      this.enabled2 = var6;
      this.count = var7;
      this.count2 = var8;
      this.count3 = var9;
      this.count4 = var10;
      this.count5 = var11;
      this.count6 = var12;
   }

   public String getText() {
      return this.text;
   }

   public String getText2() {
      return this.text2;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public boolean getEnabled2() {
      return this.enabled2;
   }

   public Identifier getBackground() {
      return this == CLASSIC ? IdentifierFactory.getImageIdentifier("mainmenu/legacy/img") : IdentifierFactory.getImageIdentifier("mainmenu/themes/" + this.text);
   }

   public int getTextColor(float var1) {
      return ColorHelper.packArgb(255, 255, 255, (this.enabled ? 255.0F : 40.4F) * var1);
   }

   public int getBackgroundColor5(float var1) {
      return this.enabled2 ? ColorHelper.packArgb(18, 22, 28, 235.0F * var1) : ColorHelper.packArgb(224, 243, 252, 225.0F * var1);
   }

   public int getBackgroundColor6(float var1) {
      return this.enabled2 ? ColorHelper.packArgb(42, 48, 58, 230.0F * var1) : ColorHelper.packArgb(87, 90, 105, 220.0F * var1);
   }

   public int getBackgroundColor3(float var1) {
      return this.enabled2 ? ColorHelper.packArgb(36, 42, 52, 230.0F * var1) : ColorHelper.packArgb(96, 101, 116, 220.0F * var1);
   }

   public int getBackgroundColor(boolean var1, float var2) {
      float var3 = (this.enabled2 ? 228.0F : 155.0F) * var2;
      return var1 ? ColorHelper.packArgb(25, 27, 35, var3) : ColorHelper.packArgb(15, 16, 21, var3);
   }

   public int getBackgroundColor4(float var1, float var2) {
      float var3 = (this.enabled2 ? 165.0F : 58.0F) * var1 * var2;
      return ColorHelper.packArgb(lerpColor(255, this.count, 0.35F), lerpColor(255, this.count2, 0.35F), lerpColor(255, this.count3, 0.35F), var3);
   }

   public int getBackgroundColor(float var1, float var2) {
      return ColorHelper.packArgb(7, 9, 14, (this.enabled2 ? 18.0F : 42.0F) * var1 * var2);
   }

   public int getTextColor2(float var1) {
      return this.enabled2 ? ColorHelper.packArgb(198, 204, 214, 255.0F * var1) : ColorHelper.packArgb(87, 90, 105, 255.0F * var1);
   }

   public int getTextColor4(float var1) {
      return ColorHelper.packArgb(225, 230, 240, 255.0F * var1);
   }

   public int getBackgroundColor(float var1) {
      return this.enabled2
         ? ColorHelper.packArgb(lerpColor(150, this.count, 0.45F), lerpColor(155, this.count2, 0.45F), lerpColor(165, this.count3, 0.45F), 255.0F * var1)
         : ColorHelper.packArgb(52, 54, 62, 255.0F * var1);
   }

   public int getBackgroundColor2(float var1) {
      return ColorHelper.packArgb(this.count, this.count2, this.count3, 255.0F * var1);
   }

   public int getColor(float var1) {
      return this.enabled2
         ? ColorHelper.packArgb(this.count4, this.count5, this.count6, 235.0F * var1)
         : ColorHelper.packArgb(52, 54, 62, 255.0F * var1);
   }

   public int getAccentColor(float var1) {
      return ColorHelper.packArgb(Math.min(255, this.count4 + 20), Math.min(255, this.count5 + 12), Math.min(255, this.count6 + 12), 255.0F * var1);
   }

   public static MainMenuTheme fromName(String var0) {
      if (var0 != null && !var0.isBlank() && !var0.equalsIgnoreCase("wheat")) {
         for (MainMenuTheme var4 : values()) {
            if (var4.text.equalsIgnoreCase(var0)) {
               return var4;
            }
         }

         return CLASSIC;
      } else {
         return CLASSIC;
      }
   }

   private static int lerpColor(int var0, int var1, float var2) {
      return Math.round(var0 + (var1 - var0) * var2);
   }
}
