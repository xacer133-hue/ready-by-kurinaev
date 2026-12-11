package dev.dimasik.client.system;

import net.minecraft.network.protocol.game.ClientboundCommandSuggestionsPacket;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;

public class PingMeasurer extends ClientListener {
   public static final Stopwatch stopwatch = new Stopwatch();
   public static final Stopwatch stopwatch2 = new Stopwatch();
   public static long time;
   public static int count;
   public static boolean enabled;
   private final EventListener<AimEvent> eventListener = this::measurePing;
   private final EventListener<PacketReceiveEvent> eventListener2 = this::onPacket;
   private static final double TEXT_1 = 5000.0;
   private static final double TEXT_2 = 180.0;
   private static final String W = "w ";

   private void measurePing(AimEvent var1) {
      if (stopwatch2.hasElapsed(TEXT_1) || enabled && stopwatch2.hasElapsed(TEXT_2)) {
         PacketQueue.sendPacket(new ServerboundCommandSuggestionPacket(1337, W));
         time = System.currentTimeMillis();
         stopwatch.reset();
         stopwatch2.reset();
         enabled = false;
      }
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundCommandSuggestionsPacket var2 && var2.id() == 1337) {
         count = Math.clamp(System.currentTimeMillis() - time, 0, 1000);
         enabled = true;
      }
   }
}
