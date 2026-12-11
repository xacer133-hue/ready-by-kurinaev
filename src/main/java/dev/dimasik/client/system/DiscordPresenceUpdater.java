package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;

public final class DiscordPresenceUpdater {
   private final ServerProfile serverProfile;
   private final Minecraft mc;
   private final Stopwatch stopwatch = new Stopwatch();
   private final Stopwatch stopwatch2 = new Stopwatch();
   private boolean enabled;
   private boolean enabled2;
   private long time;
   private static final long TEXT_1 = 1000L;

   private void updatePresence() {
      if (this.enabled && this.serverProfile.isActive() && DiscordIpcClient.isConnected()) {
         DiscordIpcClient.updatePresence(new ServerPingBuilder(this.serverProfile, this.mc, this.time));
         this.enabled2 = true;
         this.stopwatch.reset();
      }
   }

   public DiscordPresenceUpdater(ServerProfile var1, Minecraft var2) {
      this.serverProfile = var1;
      this.mc = var2;
   }

   public void update8() {
      if (this.enabled && this.serverProfile.isActive()) {
         if (!DiscordIpcClient.isConnected()) {
            this.enabled2 = false;
            if (this.stopwatch2.hasElapsed(this.serverProfile.getTime3(), true)) {
               this.update();
            }
         } else {
            if (!this.enabled2 || this.stopwatch.hasElapsed(this.serverProfile.getTime2(), true)) {
               this.updatePresence();
            }
         }
      }
   }

   private void update() {
      if (this.enabled && this.serverProfile.isActive() && !DiscordIpcClient.isConnected()) {
         DiscordIpcClient.setCallback((var1, var2) -> this.enabled2 = false);
         this.enabled2 = DiscordIpcClient.connect(this.serverProfile.getTime(), this::updatePresence);
         if (this.enabled2) {
            this.updatePresence();
         }
      }
   }

   public void start() {
      this.enabled = true;
      this.enabled2 = false;
      this.time = System.currentTimeMillis() / TEXT_1;
      this.stopwatch.reset();
      this.stopwatch2.reset();
      this.update();
   }

   public void stop() {
      this.enabled = false;
      this.enabled2 = false;
      DiscordIpcClient.setCallback(null);
      if (DiscordIpcClient.isConnected()) {
         DiscordIpcClient.close();
      }
   }
}
