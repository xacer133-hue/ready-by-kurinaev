package dev.dimasik.client.module.movement;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.Stopwatch;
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
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;

public class TpBack extends Module {
   public int count;
   public boolean enabled3;
   private boolean enabled22;
   private final Stopwatch stopwatch = new Stopwatch();
   private final EventListener<PacketReceiveEvent> eventListener = this::onPacket;
   private final EventListener<PlayerTickEvent> eventListener2 = this::onTick;
   private final EventListener<RotationRequest> eventListener3 = this::applyRequest;
   private final EventListener<GenericEvent> eventListener4 = this::onTick;
   private final EventListener<PacketSendEvent> eventListener5 = this::onPacketSend;
   private static final String TPBACK = "TpBack";
   private static final String VOZVRASCHAET_BACK_AFTER = "Возвращает назад после падения";
   private static final double TEXT_12 = 3.0;
   private static final float TEXT_22 = 0.5F;
   private static final double TEXT_32 = 300.0;

   @Override
   public void onDisable() {
      this.reset();
      TimerSpeed.setValue(1.0F);
      this.updateKeyStates();
      super.onDisable();
   }

   private void applyRequest(RotationRequest var1) {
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

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundLoginPacket
         || var1.getPacket() instanceof ClientboundDisconnectPacket
         || var1.getPacket() instanceof ClientboundRespawnPacket) {
         this.reset();
         TimerSpeed.setValue(1.0F);
         this.updateKeyStates();
      }

      if (var1.getPacket() instanceof ClientboundPlayerPositionPacket && this.enabled22) {
         this.count = 2;
         this.enabled22 = false;
      }
   }

   public TpBack() {
      super(TPBACK, VOZVRASCHAET_BACK_AFTER, Category.MOVEMENT);
   }

   private void pressKeys() {
      if (mc.options != null && mc.gui.screen() == null) {
         mc.options.keyUp.setDown(true);
         mc.options.keyJump.setDown(true);
      }
   }

   @Override
   public void onEnable() {
      this.reset();
      this.pressKeys();
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null) {
         this.pressKeys();
         this.enabled3 = mc.player.fallDistance > TEXT_12;
         if (this.count == 2) {
            TimerSpeed.setValue(TEXT_22);
         } else if (this.count <= 1) {
            TimerSpeed.setValue(1.0F);
         }

         if (this.count > 0) {
            this.count--;
         }

         if (this.stopwatch.hasElapsed(TEXT_32)) {
            this.enabled22 = false;
            this.count = 0;
         }
      }
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (var1.getPacket() instanceof ServerboundMovePlayerPacket var2 && this.enabled3 && var2.isOnGround() && this.count == 0) {
         PacketQueue.sendPacket2(new StatusOnly(true, false));
         this.stopwatch.reset();
         this.enabled22 = true;
      }
   }

   public void reset() {
      this.count = 0;
      this.enabled3 = false;
      this.enabled22 = false;
   }

   private void updateKeyStates() {
      if (mc.options != null && mc.getWindow() != null) {
         mc.options.keyUp.setDown(InputConstants.isKeyDown(mc.getWindow(), mc.options.keyUp.key.getValue()));
         mc.options.keyJump.setDown(InputConstants.isKeyDown(mc.getWindow(), mc.options.keyJump.key.getValue()));
      }
   }

   private void onTick(GenericEvent var1) {
      this.pressKeys();
   }
}
