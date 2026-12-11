package dev.dimasik.client.system;

import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import java.nio.file.Files;

public final class SwingAnimationConfig extends ConfigFile {
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String SWING_ANIMATIONS = "swing_animations";

   @Override
   protected void save2() {
      this.writeJson(DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getSwingAnimations().toJson());
   }

   public SwingAnimationConfig() {
      super(DIMASIK_CLIENT, SWING_ANIMATIONS);
   }

   @Override
   protected void loadAccounts() {
      if (!Files.isRegularFile(this.getPath())) {
         this.save();
      } else {
         String var1 = this.read();
         if (!var1.isBlank()) {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getSwingAnimations().fromJson(JsonParser.parseString(var1).getAsJsonObject());
         }
      }
   }
}
