package dev.dimasik.client.module;

import dev.dimasik.client.system.CategoryAnimation;
import lombok.Generated;

public enum Category {
   COMBAT("Combat", "b"),
   MOVEMENT("Movement", "c"),
   RENDER("Render", "d"),
   MISC("Misc", "f"),
   AUTOBUY("AutoBuy", "F"),
   COSMETICS("Cosmetics", "o"),
   THEMES("Themes", "e");

   private final String text;
   private final String text2;
   private final CategoryAnimation animation = new CategoryAnimation(0.0F, 10.0F);

   @Generated
   public String getName() {
      return this.text;
   }

   @Generated
   public String getIcon() {
      return this.text2;
   }

   @Generated
   public CategoryAnimation getAnimation() {
      return this.animation;
   }

   @Generated
   Category(String var3, String var4) {
      this.text = var3;
      this.text2 = var4;
   }
}
