package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PacketSendEvent;
import net.minecraft.network.protocol.common.ServerboundPongPacket;

public class PacketDebug extends Module {
   private final EventListener<PacketSendEvent> eventListener = this::logPacket;
   private static final String PACKETDEBUG = "PacketDebug";
   private static final String VYVODIT_POLUCHAEMYE_PAKETY = "Выводит получаемые пакеты в консоль";

   public void logPacket(PacketSendEvent var1) {
      if (!(var1.getPacket() instanceof ServerboundPongPacket)) {
         System.out.println(var1.getPacket());
      }
   }

   public PacketDebug() {
      super(PACKETDEBUG, VYVODIT_POLUCHAEMYE_PAKETY, Category.MISC);
   }
}
