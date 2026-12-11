package dev.dimasik.client.system;

import java.util.function.Consumer;

public final class EmotePacket extends IrcOutboundPacket {
   private final EmoteData.EmoteScope emoteScope;
   private final Consumer<EmoteData> consumer;
   private static final String DIMASIK_EMOTE_V1 = "dimasik_emote_v1";

   public EmotePacket(String var1, EmoteData.EmoteScope var2, Consumer<EmoteData> var3) {
      super(
         new ThemeEntry(
            DIMASIK_EMOTE_V1, var2 == EmoteData.EmoteScope.PARTY ? MessageVisibility.PARTY_ONLY : MessageVisibility.ALL_USERS, var1
         )
      );
      this.emoteScope = var2;
      this.consumer = var3;
   }

   @Override
   public void applyEmote() {
      EmoteData var1 = EmoteData.decode(this.getThemeEntry().getText2());
      if (var1 != null && var1.scope() == this.emoteScope && this.consumer != null) {
         this.consumer.accept(var1);
      }
   }

   public EmoteData.EmoteScope getEmoteScope() {
      return this.emoteScope;
   }
}
