package dev.dimasik.client.system;

import lombok.Generated;

public class NameAlias {
   private final String text;
   private final String text2;

   @Generated
   public String getText() {
      return this.text;
   }

   public NameAlias(String var1, String var2) {
      this.text = var1;
      this.text2 = var2 != null && !var2.isBlank() ? var2 : null;
   }

   public boolean hasAlias() {
      return this.text2 != null;
   }

   public NameAlias(String var1) {
      this(var1, null);
   }

   @Generated
   public String getText2() {
      return this.text2;
   }
}
