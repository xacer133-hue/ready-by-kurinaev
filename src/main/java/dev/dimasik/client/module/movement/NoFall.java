package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerSimulator;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PacketSendEvent;
import dev.dimasik.client.system.RotationRequest;
import dev.dimasik.client.system.GenericEvent;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;

public class NoFall extends Module {
   private final MultiChoiceSetting obkhod;
   public int count;
   public boolean enabled3;
   private boolean enabled22;
   private int count2;
   private final Stopwatch stopwatch;
   private final Stopwatch stopwatch2;
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<RotationRequest> eventListener3;
   private final EventListener<GenericEvent> eventListener4;
   private final EventListener<PacketSendEvent> eventListener5;
   private static final String NOFALL = "NoFall";
   private static final String UBIRAET_DAMAGE_OT = "Убирает урон от падения";
   private static final String OBKHOD = "Обход";
   private static final String GRIM_72 = "Grim 72";
   private static final String GRIM_73 = "Grim 73";
   private static final String GRIM_722 = "Grim 72";
   private static final String GRIM_732 = "Grim 73";
   private static final String GRIM_733 = "Grim 73";
   private static final String GRIM_723 = "Grim 72";
   private static final double TEXT_12 = 3.0;
   private static final double TEXT_22 = 200.0;
   private static final double TEXT_32 = 300.0;
   private static final String GRIM_734 = "Grim 73";
   private static final double TEXT_42 = 3.0;
   private static final float TEXT_5 = 0.5F;
   private static final double TEXT_6 = 300.0;
   private static final String GRIM_724 = "Grim 72";

   public void reset() {
      this.count = 0;
      this.enabled3 = false;
      this.enabled22 = false;
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (this.obkhod.matchesOption(GRIM_733) && var1.getPacket() instanceof ServerboundMovePlayerPacket var2 && this.enabled3 && var2.isOnGround() && this.count == 0) {
         PacketQueue.sendPacket2(new StatusOnly(true, false));
         this.stopwatch.reset();
         this.enabled22 = true;
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.obkhod.matchesOption(GRIM_723)) {
         this.enabled3 = mc.player.fallDistance > TEXT_12;
         if (this.count2 > 0) {
            this.count2--;
         }

         if (this.enabled3 && !mc.player.onGround() && PlayerSimulator.simulate(1).enabled5 && this.stopwatch2.hasElapsed(TEXT_22)) {
            boolean var2 = false;
            PacketQueue.sendPacket2(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
            PacketQueue.sendPacket2(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
            this.stopwatch2.reset();
            this.enabled22 = true;
            this.stopwatch.reset();
         }

         if (this.stopwatch.hasElapsed(TEXT_32)) {
            this.enabled22 = false;
            this.count2 = 0;
         }
      }

      if (this.obkhod.matchesOption(GRIM_734)) {
         this.enabled3 = mc.player.fallDistance > TEXT_42;
         if (this.count == 2) {
            TimerSpeed.setValue(TEXT_5);
         }

         if (this.count <= 1) {
            TimerSpeed.setValue(1.0F);
         }

         if (this.count > 0) {
            this.count--;
         }

         if (this.stopwatch.hasElapsed(TEXT_6)) {
            this.enabled22 = false;
            this.count = 0;
         }
      }
   }

   private void handleRotation(RotationRequest var1) {
      if (this.obkhod.matchesOption(GRIM_724)) {
         if (this.enabled22) {
            var1.setEnabled5(false);
         }

         if (this.count2 == 2) {
            var1.setEnabled5(false);
         }

         if (this.count2 == 1) {
            var1.setEnabled5(true);
         }
      } else {
         if (this.enabled22) {
            var1.setEnabled5(false);
         }

         if (this.count == 2) {
            var1.setEnabled5(false);
         }

         if (this.count == 1) {
            var1.setEnabled5(true);
         }
      }
   }

   private void onEvent(GenericEvent var1) {
   }

   public NoFall() {
      super(NOFALL, UBIRAET_DAMAGE_OT, Category.MOVEMENT);
      this.obkhod = new MultiChoiceSetting(OBKHOD, new ModuleOption(GRIM_72), new ModuleOption(GRIM_73));
      this.stopwatch = new Stopwatch();
      this.stopwatch2 = new Stopwatch();
      this.eventListener = this::onPacketReceive;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::handleRotation;
      this.eventListener4 = this::onEvent;
      this.eventListener5 = this::onPacketSend;
      this.addSettings(this.obkhod);
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundLoginPacket
         || var1.getPacket() instanceof ClientboundDisconnectPacket
         || var1.getPacket() instanceof ClientboundRespawnPacket) {
         this.reset();
      }

      if (var1.getPacket() instanceof ClientboundPlayerPositionPacket && this.enabled22) {
         if (this.obkhod.matchesOption(GRIM_722)) {
            this.count2 = 2;
         } else if (this.obkhod.matchesOption(GRIM_732)) {
            this.count = 2;
         }

         this.enabled22 = false;
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.enabled22 = false;
      this.enabled3 = false;
      this.count2 = 0;
      this.count = 0;
   }
}
