package dev.dimasik.client.system;

import lombok.Generated;

public class ThemeEntry {
   private final String text;
   private final MessageVisibility messageVisibility;
   private String text2;

   @Generated
   public void setText2(String var1) {
      this.text2 = var1;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   @Generated
   public ThemeEntry(String var1, MessageVisibility var2, String var3) {
      this.text = var1;
      this.messageVisibility = var2;
      this.text2 = var3;
   }

   @Generated
   public MessageVisibility getMessageVisibility() {
      return this.messageVisibility;
   }

   @Generated
   public String getText() {
      return this.text;
   }
}
