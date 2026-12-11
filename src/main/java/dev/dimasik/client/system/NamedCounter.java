package dev.dimasik.client.system;

import lombok.Generated;

public class NamedCounter {
   private final String text;
   private final int count;

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public NamedCounter(String var1, int var2) {
      this.text = var1;
      this.count = var2;
   }

   @Generated
   public int getCount() {
      return this.count;
   }
}
