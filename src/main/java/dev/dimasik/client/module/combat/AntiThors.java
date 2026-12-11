package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.util.Util;
import net.minecraft.world.damagesource.DamageTypes;

public class AntiThors extends Module {
   private long time = 0L;
   private EventListener<PacketReceiveEvent> eventListener = this::handlePacket;
   private static final String ANTITHORS = "AntiThors";
   private static final String UBIRAET_OTBRASYVANIE_OT = "Убирает отбрасывание от шипов при полёте на элитрах";
   private static final long TEXT_12 = 500L;
   private static final long TEXT_22 = -1L;

   private void handlePacket(PacketReceiveEvent var1) {
      if (mc.player != null && mc.level != null) {
         Packet var2 = var1.getPacket();
         long var3 = Util.getMillis();
         if (var2 instanceof ClientboundDamageEventPacket var5 && var5.entityId() == mc.player.getId() && var5.sourceType().is(DamageTypes.THORNS)) {
            this.time = var3;
         } else {
            if (var2 instanceof ClientboundSetEntityMotionPacket var6
               && var6.id() == mc.player.getId()
               && mc.player.isFallFlying()
               && this.time >= 0L
               && var3 - this.time <= TEXT_12) {
               var1.setEnabled(true);
               this.time = TEXT_22;
            }
         }
      }
   }

   public AntiThors() {
      super(ANTITHORS, UBIRAET_OTBRASYVANIE_OT, Category.COMBAT);
   }
}
