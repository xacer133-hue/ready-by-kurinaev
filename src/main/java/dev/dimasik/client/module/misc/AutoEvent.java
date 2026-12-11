package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.WaypointManager;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;

public class AutoEvent extends Module {
   private final EventListener<PacketReceiveEvent> eventListener = this::handlePacket;
   private static final String AUTOEVENT = "AutoEvent";
   private static final String AVTOEVENT_UNDER_REALLYWORLD = "АвтоЭвент под ReallyWorld";
   private static final String AIRDROP_COORDINATES = "АирДроп » Координаты: ";
   private static final String AIRDROP_COORDINATES2 = "АирДроп » Координаты: ";
   private static final String TEXT_12 = "[";
   private static final String TEXT_22 = "]";
   private static final String text3 = "; ";
   private static final String AIRDROP = "AirDrop";
   private static final String AIRDROP2 = "AirDrop";

   public AutoEvent() {
      super(AUTOEVENT, AVTOEVENT_UNDER_REALLYWORLD, Category.MISC);
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
         String var7 = var2.content().getString();
         if (var7.contains(AIRDROP_COORDINATES)) {
            String[] var4 = var7.substring(var7.indexOf(AIRDROP_COORDINATES2) + 23).replace(TEXT_12, "").replace(TEXT_22, "").split(text3);
            int var5 = Integer.parseInt(var4[0]);
            int var6 = Integer.parseInt(var4[1]);
            WaypointManager.getManager().removeWaypoint(AIRDROP);
            WaypointManager.getManager().addWaypoint(AIRDROP2, new BlockPos(var5, 80, var6));
         }
      }
   }
}
