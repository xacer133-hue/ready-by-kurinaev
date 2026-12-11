package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl.PackConfirmScreen;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action;

public class ResourcePackSpoofer extends Module {
   private final EventListener<PacketReceiveEvent> eventListener = this::onPacket;
   private final EventListener<PlayerTickEvent> eventListener2 = this::onTick;
   private static final String RESOURCEPACKSPOOFER = "ResourcePackSpoofer";
   private static final String SOOBSCHAET_SERVERU_CHTO = "Сообщает серверу, что набор ресурсов был загружен";

   private void onPacket(PacketReceiveEvent var1) {
      if (!(var1.getPacket() instanceof ClientboundResourcePackPushPacket)
         || RWFixer.getRWFixer() == null
         || mc.getCurrentServer() == null
         || !RWFixer.isValidUrl(mc.getCurrentServer().ip)) {
         if (var1.getPacket() instanceof ClientboundResourcePackPushPacket) {
            mc.getConnection().send(new ServerboundResourcePackPacket(mc.player.getUUID(), Action.ACCEPTED));
            mc.getConnection().send(new ServerboundResourcePackPacket(mc.player.getUUID(), Action.SUCCESSFULLY_LOADED));
            var1.setEnabled(true);
         }
      }
   }

   public ResourcePackSpoofer() {
      super(RESOURCEPACKSPOOFER, SOOBSCHAET_SERVERU_CHTO, Category.MISC);
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.gui.screen() instanceof PackConfirmScreen) {
         mc.gui.screen().onClose();
      }
   }
}
