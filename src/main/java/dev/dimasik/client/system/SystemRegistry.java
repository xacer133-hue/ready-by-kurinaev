package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import lombok.Generated;

public class SystemRegistry extends ArrayList<ClientListener> {
   private final GrimModeHandler grimModeHandler = new GrimModeHandler();
   private final PacketSanitizer packetSanitizer = new PacketSanitizer();
   private final RotationManager manager = new RotationManager();
   private final ClientTickTracker clientTickTracker = new ClientTickTracker();
   private final PingMeasurer pingMeasurer = new PingMeasurer();
   private final DeathCoords deathCoords = new DeathCoords();
   private final MovementManager manager2 = new MovementManager();
   private final NotificationManager manager3 = new NotificationManager();
   private final TpsTracker tpsTracker = new TpsTracker();

   @Generated
   public MovementManager getManager2() {
      return this.manager2;
   }

   @Generated
   public GrimModeHandler getGrimModeHandler() {
      return this.grimModeHandler;
   }

   @Generated
   public ClientTickTracker getClientTickTracker() {
      return this.clientTickTracker;
   }

   @Generated
   public NotificationManager getManager3() {
      return this.manager3;
   }

   @Generated
   public RotationManager getManager() {
      return this.manager;
   }

   @Generated
   public DeathCoords getDeathCoords() {
      return this.deathCoords;
   }

   public SystemRegistry() {
      this.add(this.grimModeHandler);
      this.add(this.packetSanitizer);
      this.add(this.manager);
      this.add(this.clientTickTracker);
      this.add(this.deathCoords);
      this.add(this.manager2);
      this.add(this.manager3);
      this.add(this.pingMeasurer);
      this.add(this.tpsTracker);
      this.add(new WingsRenderer());
      this.add(TickTimeTracker.getTickTimeTracker());
      this.add(new AutoJoinerTicker());
      this.forEach(var0 -> DimasikClient.getDimasikClient().getEventBus().registerListener(var0));
   }

   @Generated
   public PingMeasurer getPingMeasurer() {
      return this.pingMeasurer;
   }

   @Generated
   public PacketSanitizer getPacketSanitizer() {
      return this.packetSanitizer;
   }

   @Generated
   public TpsTracker getTpsTracker() {
      return this.tpsTracker;
   }
}
