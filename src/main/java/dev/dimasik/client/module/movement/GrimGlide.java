package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.ElytraTargetPositionEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PacketSendEvent;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

public class GrimGlide extends Module {
   private final SliderSetting timerBoost;
   private final SliderSetting sbrosTaymera;
   private int count;
   private boolean enabled3;
   private int count2;
   private boolean enabled22;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<ElytraTargetPositionEvent> eventListener3;
   private final EventListener<PacketSendEvent> eventListener4;
   private static final String GRIMGLIDE = "GrimGlide";
   private static final String USKORYAET_FLIGHT_ELITRAKH = "Ускоряет полёт на элитрах без фейерверков";
   private static final String TIMER_BOOST = "Timer Boost";
   private static final float TEXT_110 = 1.5F;
   private static final float TEXT_23 = 5.0F;
   private static final float TEXT_32 = 0.1F;
   private static final String SBROS_TAYMERA = "Сброс таймера";
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_5 = 0.9F;
   private static final float TEXT_6 = 0.01F;
   private static final float value = (float) (Math.PI / 180.0);
   private static final double TEXT_7 = 0.01;
   private static final double TEXT_8 = -1.0;
   private static final double TEXT_9 = 0.75;
   private static final double TEXT_10 = -0.1;
   private static final double TEXT_11 = 0.04F;
   private static final double TEXT_12 = 3.2;
   private static final double TEXT_13 = 0.1;
   private static final double TEXT_14 = 0.1;
   private static final double TEXT_15 = 0.09F;
   private static final double TEXT_16 = 0.99F;
   private static final double TEXT_17 = 0.98F;
   private static final double TEXT_18 = 0.99F;
   private static final double TEXT_19 = 0.03F;
   private static final double TEXT_20 = 0.3F;
   private static final double TEXT_21 = 0.3F;
   private static final double TEXT_22 = 0.3F;

   @Override
   public void onEnable() {
      this.count = 0;
      this.enabled3 = false;
      this.count2 = 0;
      this.enabled22 = false;
   }

   public GrimGlide() {
      super(GRIMGLIDE, USKORYAET_FLIGHT_ELITRAKH, Category.MOVEMENT);
      this.timerBoost = new SliderSetting(TIMER_BOOST, TEXT_110, 1.0F, TEXT_23).setValue4(TEXT_32);
      this.sbrosTaymera = new SliderSetting(SBROS_TAYMERA, TEXT_42, 0.0F, TEXT_5).setValue4(TEXT_6);
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacketReceive;
      this.eventListener3 = this::handlePosition;
      this.eventListener4 = this::handlePacket;
      this.addSettings(this.timerBoost, this.sbrosTaymera);
   }

   private void update() {
      boolean var1 = mc.player != null && mc.player.isFallFlying();
      if (!var1) {
         if (this.enabled22) {
            TimerSpeed.setValue(1.0F);
            this.enabled22 = false;
         }
      } else {
         TimerSpeed.setValue(this.count2 % 2 == 0 ? this.timerBoost.getValue() : this.sbrosTaymera.getValue());
         this.enabled22 = true;
         this.count2++;
      }
   }

   public void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.count = 2;
         this.enabled3 = true;
         if (this.count2 % 2 == 1) {
            this.count2++;
         }
      }
   }

   public void handlePacket(PacketSendEvent var1) {
      if (var1.getPacket() instanceof ServerboundMovePlayerPacket) {
         if (mc.player.isFallFlying() && this.count == 0 && !this.enabled3) {
            PacketQueue.sendPacket2(new StatusOnly(true, true));
            var1.setEnabled(true);
         }

         this.enabled3 = false;
      }
   }

   @Override
   public void onDisable() {
      if (this.enabled22) {
         TimerSpeed.setValue(1.0F);
         this.enabled22 = false;
      }
   }

   public void handlePosition(ElytraTargetPositionEvent var1) {
      Vec3 var2 = mc.player.getDeltaMovement();
      Vec3 var3 = mc.player.getLookAngle();
      float var4 = mc.player.getXRot() * value;
      double var5 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
      double var7 = var2.horizontalDistance();
      boolean var9 = mc.player.getDeltaMovement().y <= 0.0;
      double var10 = var9 && mc.player.hasEffect(MobEffects.SLOW_FALLING) ? Math.min(mc.player.getGravity(), TEXT_7) : mc.player.getGravity();
      double var12 = Mth.square(Math.cos(var4));
      var2 = var2.add(0.0, var10 * (TEXT_8 + var12 * TEXT_9), 0.0);
      if (var2.y < 0.0 && var5 > 0.0) {
         double var14 = var2.y * TEXT_10 * var12;
         var2 = var2.add(var3.x * var14 / var5, var14, var3.z * var14 / var5);
      }

      if (var4 < 0.0F && var5 > 0.0) {
         double var25 = var7 * -Mth.sin(var4) * TEXT_11;
         var2 = var2.add(-var3.x * var25 / var5, var25 * TEXT_12, -var3.z * var25 / var5);
      }

      if (var5 > 0.0) {
         var2 = var2.add((var3.x / var5 * var7 - var2.x) * TEXT_13, 0.0, (var3.z / var5 * var7 - var2.z) * TEXT_14);
      }

      double var16 = Math.toRadians(mc.player.getYRot());
      double var18 = -Math.sin(var16);
      double var20 = Math.cos(var16);
      if (this.count >= 1) {
         double var22 = TEXT_15;
         var1.setPosition2(var2.multiply(TEXT_16, TEXT_17, TEXT_18).add(var18 * var22, TEXT_19, var20 * var22));
      } else {
         var1.setPosition2(var2.multiply(TEXT_20, TEXT_21, TEXT_22));
      }
   }

   public void onTick(PlayerTickEvent var1) {
      if (this.count > 0) {
         this.count--;
      }

      this.update();
   }
}
