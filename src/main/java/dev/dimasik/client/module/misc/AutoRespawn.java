package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;

public class AutoRespawn extends Module {
   private final EventListener<PlayerTickEvent> eventListener = this::respawn;
   private static final String AUTORESPAWN = "AutoRespawn";
   private static final String AVTOMATICHESKI_VOZRAZHDAETSYA = "Автоматически возраждается";

   public void respawn(PlayerTickEvent var1) {
      if (Minecraft.getInstance().gui.screen() instanceof DeathScreen) {
         Minecraft.getInstance().player.respawn();
         Minecraft.getInstance().gui.setScreen(null);
      }
   }

   public AutoRespawn() {
      super(AUTORESPAWN, AVTOMATICHESKI_VOZRAZHDAETSYA, Category.MISC);
   }
}
