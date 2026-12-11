package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;

public final class ServerPingBuilder extends RichPresenceBuilder {
   private final ServerProfile serverProfile;
   private static final String BUTTONS = "buttons";

   private String sanitizeAddress(String var1) {
      return LinkEntry.isBlank(var1) ? null : var1;
   }

   @Override
   public JsonObject build() {
      JsonObject var1 = super.build();
      JsonArray var2 = new JsonArray();
      int var3 = 0;

      for (LinkEntry var5 : this.serverProfile.getLinkEntryList()) {
         if (var5.isNotLink()) {
            var2.add(var5.toJson());
            if (++var3 == 2) {
               break;
            }
         }
      }

      if (var2.size() > 0) {
         var1.add(BUTTONS, var2);
      }

      return var1;
   }

   public ServerPingBuilder(ServerProfile var1, Minecraft var2, long var3) {
      this.serverProfile = var1;
      this.ping(var1.getText(), this::setText5);
      this.ping(var1.getProfileName(var2), this::setText6);
      if (!LinkEntry.isBlank(var1.getText3())) {
         this.setDetails(var1.getText3(), this.sanitizeAddress(var1.getText4()));
      }

      if (!LinkEntry.isBlank(var1.getText5())) {
         this.setState(var1.getText5(), this.sanitizeAddress(var1.getText6()));
      }

      if (var1.getEnabled()) {
         this.setTimestamp(var3);
      }
   }

   private void ping(String var1, ServerPingBuilder.ServerPingConsumer var2) {
      if (!LinkEntry.isBlank(var1)) {
         var2.accept(var1);
      }
   }

   private interface ServerPingConsumer {
      void accept(String var1);
   }
}
