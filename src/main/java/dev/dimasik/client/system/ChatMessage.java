package dev.dimasik.client.system;

import lombok.Generated;

public class ChatMessage {
   private final String text;

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public ChatMessage(String var1) {
      this.text = var1;
   }
}
