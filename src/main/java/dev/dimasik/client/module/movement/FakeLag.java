package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PacketSendEvent;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.protocol.Packet;

public class FakeLag extends Module {
   private final MultiChoiceSetting mode;
   private final SliderSetting delay2;
   private final CopyOnWriteArrayList<FakeLag.LaggedPacket> laggedPacketList;
   private final Stopwatch stopwatch;
   private final EventListener<PacketSendEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private static final String FAKELAG = "FakeLag";
   private static final String DOBAVLYAET_LAGI_DLYA = "Добавляет лаги для игрока";
   private static final String MODE = "Режим";
   private static final String DELAY = "Задержка";
   private static final String LAGI = "Лаги";
   private static final String DELAY2 = "Задержка";
   private static final float TEXT_12 = 100.0F;
   private static final float TEXT_22 = 1000.0F;
   private static final float TEXT_32 = 50.0F;
   private static final String DELAY3 = "Задержка";
   private static final String LAGI2 = "Лаги";

   public void onPacketSend(PacketSendEvent var1) {
      this.queuePacket(var1.getPacket());
      if (this.mode.matchesOption(DELAY3)) {
         this.releasePackets();
      } else if (this.mode.matchesOption(LAGI2)) {
         this.releasePackets2();
      }

      var1.setEnabled(true);
   }

   private void queuePacket(Packet<?> var1) {
      this.laggedPacketList.add(new FakeLag.LaggedPacket(var1, System.currentTimeMillis() + this.delay2.getValue().longValue()));
   }

   private void releasePackets() {
      if (!this.laggedPacketList.isEmpty()) {
         for (FakeLag.LaggedPacket var2 : this.laggedPacketList) {
            if (var2.delay <= System.currentTimeMillis()) {
               PacketQueue.sendPacket2(var2.packet);
               this.laggedPacketList.remove(var2);
            }
         }
      }
   }

   public void handlePacket(PacketReceiveEvent var1) {
   }

   public FakeLag() {
      super(FAKELAG, DOBAVLYAET_LAGI_DLYA, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(DELAY), new ModuleOption(LAGI));
      this.delay2 = new SliderSetting(DELAY2, TEXT_12, 0.0F, TEXT_22).setValue4(TEXT_32);
      this.laggedPacketList = new CopyOnWriteArrayList<>();
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onPacketSend;
      this.eventListener2 = this::handlePacket;
      this.addSettings(this.mode, this.delay2);
   }

   @Override
   public void onDisable() {
      if (!this.laggedPacketList.isEmpty()) {
         for (FakeLag.LaggedPacket var2 : this.laggedPacketList) {
            PacketQueue.sendPacket2(var2.packet);
            this.laggedPacketList.remove(var2);
         }
      }
   }

   private void releasePackets2() {
      if (!this.laggedPacketList.isEmpty() && this.stopwatch.hasElapsed(this.delay2.getValue().longValue())) {
         for (FakeLag.LaggedPacket var2 : this.laggedPacketList) {
            PacketQueue.sendPacket2(var2.packet);
            this.laggedPacketList.remove(var2);
         }

         this.stopwatch.reset();
      }
   }

   public record LaggedPacket(Packet<?> packet, long delay) {
   }
}
