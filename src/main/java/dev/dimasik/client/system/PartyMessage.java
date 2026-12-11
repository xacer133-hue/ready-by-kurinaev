package dev.dimasik.client.system;

import com.google.gson.Gson;
import java.util.UUID;

public record PartyMessage(UUID id, String party, String member, UUID session, String role, String text) {
   private static final Gson GSON = new Gson();

   public String encode() {
      return GSON.toJson(this);
   }

   public UUID getId() {
      return this.id;
   }

   public static PartyMessage decode(String var0) {
      if (var0 != null && var0.length() <= 4096) {
         try {
            PartyMessage var1 = (PartyMessage)GSON.fromJson(var0, PartyMessage.class);
            return var1 != null && var1.valid() ? var1 : null;
         } catch (RuntimeException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean valid() {
      return this.id != null
         && this.session != null
         && this.party != null
         && !this.party.isBlank()
         && this.party.length() <= 128
         && this.member != null
         && !this.member.isBlank()
         && this.member.length() <= 128
         && RoleBadges.hasBadge(this.role)
         && this.text != null
         && !this.text.isBlank()
         && this.text.length() <= 512
         && this.text.codePoints().noneMatch(var0 -> Character.isISOControl(var0) || var0 == 167)
         && this.member.codePoints().noneMatch(var0 -> Character.isISOControl(var0) || var0 == 167);
   }

   public PartyMessage(UUID var1, String var2, String var3, UUID var4, String var5) {
      this(var1, var2, var3, var4, null, var5);
   }
}
