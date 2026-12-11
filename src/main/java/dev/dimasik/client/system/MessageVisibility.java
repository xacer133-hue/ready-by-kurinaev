package dev.dimasik.client.system;

import lombok.Generated;

public enum MessageVisibility {
   ALL_USERS("all_users"),
   PARTY_ONLY("party_only"),
   USER_ONLY("user_only"),
   PARTY_USER_ONLY("party_user");

   private final String text;

   public static MessageVisibility fromName(String var0) {
      for (MessageVisibility var4 : values()) {
         if (var4.getText().equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   MessageVisibility(String var3) {
      this.text = var3;
   }
}
