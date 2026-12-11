package dev.dimasik;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.EmbeddedPackState;
import net.fabricmc.api.ClientModInitializer;

public class Dimasik implements ClientModInitializer {
   public void onInitializeClient() {
      EmbeddedPackState.initPack();
      new DimasikClient();
   }
}
