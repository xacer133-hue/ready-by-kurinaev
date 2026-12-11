package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.RpcConstants;
import dev.dimasik.client.system.DiscordPresenceUpdater;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;

public class DiscordPresenceModule extends Module {
   private final DiscordPresenceUpdater discordPresenceUpdater = new DiscordPresenceUpdater(RpcConstants.serverProfile, mc);
   private final EventListener<PlayerTickEvent> eventListener = this::onPlayerTick;
   private static final String DISCORDPRESENCEMODULE = "DiscordPresenceModule";
   private static final String OTOBRAZHAET_KLIENT_AKTIVNOSTI = "Отображает клиент в активности дискорда";

   private void onPlayerTick(PlayerTickEvent var1) {
      this.discordPresenceUpdater.update8();
   }

   @Override
   public void onDisable() {
      this.discordPresenceUpdater.stop();
      super.onDisable();
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.discordPresenceUpdater.start();
   }

   public DiscordPresenceModule() {
      super(DISCORDPRESENCEMODULE, OTOBRAZHAET_KLIENT_AKTIVNOSTI, Category.MISC);
   }
}
