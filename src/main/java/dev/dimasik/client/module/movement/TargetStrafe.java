package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.MotionEvent;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.StrafeSpeedCalculator;
import dev.dimasik.client.system.PacketSendEvent;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoulSandBlock;
import net.minecraft.world.phys.Vec3;

public class TargetStrafe extends Module {
   private final SliderSetting distance;
   private final SliderSetting speed;
   private final CheckboxSetting bustDamagom;
   private final SliderSetting valueBusta;
   private final SliderSetting timeBusta;
   private final CheckboxSetting sokhranyatTarget;
   private float value;
   private LivingEntity entity;
   private final TargetStrafe.TargetStrafeState targetStrafeState;
   private String text3;
   private final StrafeSpeedCalculator strafeSpeedCalculator;
   private final List<Packet<?>> packetList;
   private final EventListener<MotionEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<PacketReceiveEvent> eventListener3;
   private final EventListener<PacketSendEvent> eventListener4;
   private static final String TARGETSTRAFE = "TargetStrafe";
   private static final String STREYF_AROUND_TARGET = "Стрейф вокруг цели ауры";
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_18 = 0.1F;
   private static final float TEXT_22 = 6.0F;
   private static final float TEXT_32 = 0.05F;
   private static final String SPEED = "Скорость";
   private static final float TEXT_42 = -0.1F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 0.01F;
   private static final String BUST_DAMAGOM = "Буст с дамагом";
   private static final String VALUE_BUSTA = "Значение буста";
   private static final float TEXT_7 = 1.5F;
   private static final float TEXT_8 = 0.1F;
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 0.05F;
   private static final String TIME_BUSTA = "Время буста";
   private static final float TEXT_11 = 10.0F;
   private static final float TEXT_12 = 20.0F;
   private static final String SOKHRANYAT_TARGET = "Сохранять цель";
   private static final float TEXT_13 = -1.0F;
   private static final float TEXT_14 = -1.0F;
   private static final long TEXT_15 = 100L;
   private static final float TEXT_16 = 10.0F;
   private static final double TEXT_17 = 90.0;

   private boolean isBlocked(BlockPos var1) {
      return mc.level.getBlockState(var1).is(Blocks.COBWEB) || mc.level.getBlockState(var1.below()).getBlock() instanceof SoulSandBlock;
   }

   private void onMotion(MotionEvent var1) {
      if (mc.player != null && mc.level != null && mc.player.tickCount >= 10) {
         boolean var2 = mc.options.keyLeft.isDown();
         boolean var3 = mc.options.keyRight.isDown();
         LivingEntity var4 = this.getAuraTarget();
         if (var4 != null) {
            this.text3 = var4.getName().getString();
         }

         if (this.canStrafe(var4)) {
            this.entity = this.findPlayer(this.entity);
         } else {
            this.entity = var4;
         }

         if (this.entity != null && this.entity.isAlive() && this.entity.getHealth() > 0.0F) {
            if (mc.player.horizontalCollision) {
               this.value = this.value * TEXT_13;
            }

            if (var2) {
               this.value = 1.0F;
            }

            if (var3) {
               this.value = TEXT_14;
            }

            double var5 = Math.atan2(mc.player.getZ() - this.entity.getZ(), mc.player.getX() - this.entity.getX());
            double var7 = Math.hypot(mc.player.getDeltaMovement().x, mc.player.getDeltaMovement().z);
            var5 += var7 / Math.max(mc.player.distanceTo(this.entity), this.distance.getOffsetX()) * this.value;
            double var9 = this.entity.getX() + this.distance.getValue().floatValue() * Math.cos(var5);
            double var11 = this.entity.getZ() + this.distance.getValue().floatValue() * Math.sin(var5);
            double var13 = this.getAngleToTarget(mc.player, var9, var11);
            this.targetStrafeState.toggleTimer(this.timeBusta.getValue().longValue() * TEXT_15);
            float var15 = this.valueBusta.getValue() / TEXT_16;
            double var16 = this.strafeSpeedCalculator.predictSpeed(var1, this.bustDamagom.getValue(), this.targetStrafeState.getEnabled(), true, var15) + this.speed.getValue().floatValue();
            Vec3 var18 = var1.getPosition();
            var1.setPosition3(new Vec3(var16 * -Math.sin(Math.toRadians(var13)), var18.y, var16 * Math.cos(Math.toRadians(var13))));
            this.strafeSpeedCalculator.setSpeed(Math.hypot(var1.getPosition().x, var1.getPosition().z));
         }
      }
   }

   public TargetStrafe() {
      super(TARGETSTRAFE, STREYF_AROUND_TARGET, Category.MOVEMENT);
      this.distance = new SliderSetting(DISTANCE, 1.0F, TEXT_18, TEXT_22).setValue4(TEXT_32);
      this.speed = new SliderSetting(SPEED, 0.0F, TEXT_42, TEXT_5).setValue4(TEXT_6);
      this.bustDamagom = new CheckboxSetting(BUST_DAMAGOM, true);
      this.valueBusta = new SliderSetting(VALUE_BUSTA, TEXT_7, TEXT_8, TEXT_9).setValue4(TEXT_10).visibleWhen(this.bustDamagom::getValue);
      this.timeBusta = new SliderSetting(TIME_BUSTA, TEXT_11, 1.0F, TEXT_12).setValue4(1.0F).visibleWhen(this.bustDamagom::getValue);
      this.sokhranyatTarget = new CheckboxSetting(SOKHRANYAT_TARGET, true);
      this.value = 1.0F;
      this.targetStrafeState = new TargetStrafe.TargetStrafeState();
      this.text3 = "";
      this.strafeSpeedCalculator = new StrafeSpeedCalculator();
      this.packetList = new ArrayList<>();
      this.eventListener = this::onMotion;
      this.eventListener2 = this::onPlayerTick;
      this.eventListener3 = this::onPacketReceive;
      this.eventListener4 = this::onPacketSend;
      this.addSettings(this.distance, this.speed, this.sokhranyatTarget, this.bustDamagom, this.valueBusta, this.timeBusta);
   }

   private LivingEntity getAuraTarget() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      return var1 != null && var1.isEnabled() ? var1.getEntity() : null;
   }

   private double getAngleToTarget(LivingEntity var1, double var2, double var4) {
      return Math.toDegrees(Math.atan2(var4 - var1.getZ(), var2 - var1.getX())) - TEXT_17;
   }

   private LivingEntity findPlayer(LivingEntity var1) {
      for (Entity var3 : mc.level.entitiesForRendering()) {
         if (var3 instanceof Player && var3.getName().getString().equalsIgnoreCase(this.text3)) {
            return (LivingEntity)var3;
         }
      }

      return var1;
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (mc.player != null && mc.level != null) {
         this.targetStrafeState.onPacket(var1);
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.strafeSpeedCalculator.setAmount(0.0);
         }
      }
   }

   private void sendSprintPacket(boolean var1) {
      ServerboundPlayerCommandPacket var2 = new ServerboundPlayerCommandPacket(mc.player, var1 ? Action.START_SPRINTING : Action.STOP_SPRINTING);
      this.packetList.add(var2);
      mc.player.connection.send(var2);
   }

   @Override
   public void onEnable() {
      this.strafeSpeedCalculator.setAmount(0.0);
      this.entity = null;
      super.onEnable();
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      if (mc.player.onGround() && !mc.options.keyJump.isDown() && this.entity != null && this.entity.isAlive()) {
         mc.player.jumpFromGround();
      }
   }

   public boolean canStrafe() {
      if (this.shouldPause()) {
         return false;
      }

      BlockPos var1 = mc.player.blockPosition();
      BlockPos var2 = var1.above();
      BlockPos var3 = var1.below();
      return this.isWaterGap(var2, var3) ? false : !this.isBlocked(var1) && this.canStrafe2();
   }

   private boolean canStrafe2() {
      return !mc.player.getAbilities().flying && !mc.player.hasEffect(MobEffects.LEVITATION);
   }

   private boolean canStrafe(LivingEntity var1) {
      Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      return this.sokhranyatTarget.getValue() && var1 != null && this.text3 != null && var2 != null && var2.isEnabled();
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (mc.player != null && mc.level != null && var1.getPacket() instanceof ServerboundPlayerCommandPacket var2) {
         if (var2.getAction() == Action.START_SPRINTING || var2.getAction() == Action.STOP_SPRINTING) {
            if (!this.packetList.remove(var1.getPacket())) {
               boolean var4 = DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getEnabled2();
               if (this.canStrafe() && var4 != this.strafeSpeedCalculator.getEnabled2()) {
                  var1.setEnabled(true);
                  this.sendSprintPacket(this.strafeSpeedCalculator.getEnabled2());
               } else {
                  if (this.strafeSpeedCalculator.getEnabled()) {
                     var1.setEnabled(true);
                     this.sendSprintPacket(!var4);
                     this.strafeSpeedCalculator.setEnabled2(false);
                  }
               }
            }
         }
      }
   }

   private boolean shouldPause() {
      return mc.player == null
         || mc.level == null
         || mc.player.isShiftKeyDown()
         || mc.player.isFallFlying()
         || mc.player.isInWater()
         || mc.player.isInLava();
   }

   private boolean isWaterGap(BlockPos var1, BlockPos var2) {
      return mc.level.getBlockState(var1).isAir() && mc.level.getBlockState(var2).is(Blocks.WATER);
   }

   private static class TargetStrafeState implements MinecraftAccess {
      public long time = System.currentTimeMillis();
      public boolean enabled;
      public boolean enabled2;
      public boolean enabled3;
      public boolean enabled4;
      public boolean enabled5;

      public TargetStrafeState() {
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public void onPacket(PacketReceiveEvent var1) {
         boolean var2 = this.enabled2 || this.enabled4 || this.enabled3 || this.enabled5;
         if (!this.hasHarmfulEffect()) {
            if (var1.getPacket() instanceof ClientboundExplodePacket) {
               this.enabled3 = true;
            }

            if (!var2) {
               if (var1.getPacket() instanceof ClientboundEntityEventPacket var3 && var3.getEventId() == 2 && var3.getEntity(mc.level) == mc.player) {
                  this.enabled = true;
               }
            } else if (mc.player.hurtTime > 0) {
               this.enabled = false;
               this.reset();
            }
         }
      }

      public boolean hasHarmfulEffect() {
         return mc.player != null
            && (
               mc.player.hasEffect(MobEffects.POISON)
                  || mc.player.hasEffect(MobEffects.WITHER)
                  || mc.player.hasEffect(MobEffects.INSTANT_DAMAGE)
            );
      }

      public void reset() {
         this.enabled2 = false;
         this.enabled3 = false;
         this.enabled4 = false;
         this.enabled5 = false;
      }

      public boolean toggleTimer(long var1) {
         if (this.enabled) {
            if (System.currentTimeMillis() - this.time > var1) {
               this.enabled = false;
               this.time = System.currentTimeMillis();
               return true;
            }
         } else {
            this.time = System.currentTimeMillis();
         }

         return false;
      }
   }
}
