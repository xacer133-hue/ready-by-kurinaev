package dev.dimasik.client.module.combat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class Backtrack extends Module {
   private final SliderSetting distance;
   private final SliderSetting delay;
   private final CheckboxSetting otobrazhatBoksy;
   private final List<Backtrack.DelayedPacket> delayedPacketList;
   private Entity entity;
   private Vec3 position;
   private Vec3 position2;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private final EventListener<WorldRenderEvent> eventListener4;
   private static final String BACKTRACK = "Backtrack";
   private static final String ZADERZHIVAET_PAKETY_TARGET = "Задерживает пакеты цели для удара по прошлой позиции";
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_17 = 3.0F;
   private static final float TEXT_22 = 3.0F;
   private static final float TEXT_32 = 6.0F;
   private static final float TEXT_42 = 0.1F;
   private static final String DELAY = "Задержка";
   private static final float TEXT_5 = 500.0F;
   private static final float TEXT_6 = 100.0F;
   private static final float TEXT_7 = 5000.0F;
   private static final float TEXT_8 = 50.0F;
   private static final String OTOBRAZHAT_BOKSY = "Отображать боксы";
   private static final float TEXT_9 = 15.0F;
   private static final int TEXT_10 = -65536;
   private static final float TEXT_11 = 10.0F;
   private static final float TEXT_12 = 0.11764706F;
   private static final float TEXT_13 = 0.7058824F;
   private static final double TEXT_14 = 4096.0;
   private static final double TEXT_15 = 4096.0;
   private static final double TEXT_16 = 4096.0;

   @Override
   public void onEnable() {
      this.reset();
   }

   private boolean shouldStorePacket(Packet<?> var1) {
      return var1 instanceof ClientboundSoundPacket
         || var1 instanceof ClientboundEntityEventPacket
         || var1 instanceof ClientboundSetTimePacket
         || var1 instanceof ClientboundLevelParticlesPacket
         || var1 instanceof ClientboundAnimatePacket
         || var1 instanceof ClientboundSystemChatPacket
         || var1 instanceof ClientboundAddEntityPacket
         || var1 instanceof ClientboundRemoveEntitiesPacket
         || var1 instanceof ClientboundPlayerPositionPacket
         || var1 instanceof ClientboundRespawnPacket
         || var1 instanceof ClientboundLoginPacket
         || var1 instanceof ClientboundDisconnectPacket;
   }

   private void renderBox(PoseStack var1, VertexConsumer var2, Vec3 var3, AABB var4, int var5) {
      float var6 = (float)(var4.minX - var3.x);
      float var7 = (float)(var4.minY - var3.y);
      float var8 = (float)(var4.minZ - var3.z);
      float var9 = (float)(var4.maxX - var3.x);
      float var10 = (float)(var4.maxY - var3.y);
      float var11 = (float)(var4.maxZ - var3.z);
      Pose var12 = var1.last();
      this.addQuad(var12, var2, var6, var7, var8, var9, var7, var8, var9, var7, var11, var6, var7, var11, var5);
      this.addQuad(var12, var2, var6, var10, var8, var6, var10, var11, var9, var10, var11, var9, var10, var8, var5);
      this.addQuad(var12, var2, var6, var7, var8, var6, var10, var8, var9, var10, var8, var9, var7, var8, var5);
      this.addQuad(var12, var2, var9, var7, var8, var9, var10, var8, var9, var10, var11, var9, var7, var11, var5);
      this.addQuad(var12, var2, var6, var7, var11, var9, var7, var11, var9, var10, var11, var6, var10, var11, var5);
      this.addQuad(var12, var2, var6, var7, var8, var6, var7, var11, var6, var10, var11, var6, var10, var8, var5);
   }

   private boolean isIdle() {
      return this.entity == null && this.position == null;
   }

   private void onInteract(InteractEvent var1) {
      if (!mc.isLocalServer() && mc.player != null && mc.level != null) {
         if (var1.getInteractPhase() == InteractEvent.InteractPhase.PRE && var1.getPlayer() == mc.player) {
            Entity var2 = var1.getEntity();
            if (var2 != null && var2 != this.entity && !var2.isInvulnerable()) {
               this.entity = var2;
               this.position2 = this.position = var2.position();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private void onPacket(Packet<?> var1) {
      if (var1 instanceof ClientboundEntityPositionSyncPacket var2 && var2.id() == this.entity.getId()) {
         this.position = var2.values().position();
      } else if (var1 instanceof ClientboundTeleportEntityPacket var4 && var4.id() == this.entity.getId()) {
         this.position = var4.change().position();
      } else {
         if (var1 instanceof ClientboundMoveEntityPacket var5 && this.position != null) {
            Entity var3 = var5.getEntity(mc.level);
            if (var3 == this.entity) {
               this.position = this.position.add(var5.getXa() / TEXT_14, var5.getYa() / TEXT_15, var5.getZa() / TEXT_16);
            }
         }
      }
   }

   private void releasePackets(boolean var1) {
      synchronized (this.delayedPacketList) {
         Iterator var3 = this.delayedPacketList.iterator();

         while (var3.hasNext()) {
            Backtrack.DelayedPacket var4 = (Backtrack.DelayedPacket)var3.next();
            if (mc.player == null || mc.getConnection() == null) {
               return;
            }

            if (this.position == null) {
               this.handlePacket(var4.packet);
               var3.remove();
            } else {
               double var5 = mc.player.position().distanceTo(this.position) / this.distance.getValue().floatValue();
               if (var1 || !(var4.timestamp + this.delay.getValue().floatValue() * var5 > System.currentTimeMillis())) {
                  this.handlePacket(var4.packet);
                  var3.remove();
                  continue;
               }
               break;
            }
         }
      }
   }

   private void handlePacket(Packet<?> var1) {
      try {
         ((Packet) var1).handle(mc.getConnection());
      } catch (Exception var3) {
      }
   }

   private void reset() {
      this.releasePackets(true);
      this.entity = null;
      this.position = null;
      this.position2 = null;
   }

   private void addQuad(
      Pose var1,
      VertexConsumer var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15
   ) {
      var2.addVertex(var1, var3, var4, var5).setColor(var15);
      var2.addVertex(var1, var6, var7, var8).setColor(var15);
      var2.addVertex(var1, var9, var10, var11).setColor(var15);
      var2.addVertex(var1, var12, var13, var14).setColor(var15);
   }

   public Backtrack() {
      super(BACKTRACK, ZADERZHIVAET_PAKETY_TARGET, Category.COMBAT);
      this.distance = new SliderSetting(DISTANCE, TEXT_17, TEXT_22, TEXT_32).setValue4(TEXT_42);
      this.delay = new SliderSetting(DELAY, TEXT_5, TEXT_6, TEXT_7).setValue4(TEXT_8);
      this.otobrazhatBoksy = new CheckboxSetting(OTOBRAZHAT_BOKSY, true);
      this.delayedPacketList = new LinkedList<>();
      this.eventListener = this::onInteract;
      this.eventListener2 = this::onPacketReceive;
      this.eventListener3 = this::onTick;
      this.eventListener4 = this::renderBox;
      this.addSettings(this.distance, this.delay, this.otobrazhatBoksy);
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (!mc.isLocalServer() && mc.player != null && mc.level != null) {
         Packet var2 = var1.getPacket();
         if (this.isValid()) {
            if (!this.shouldStorePacket(var2)) {
               if (var2 instanceof ClientboundSetEntityMotionPacket var3 && var3.id() == mc.player.getId()) {
                  this.reset();
               } else if (this.entity != null) {
                  this.onPacket(var2);
                  var1.setEnabled(true);
                  synchronized (this.delayedPacketList) {
                     this.delayedPacketList.add(new Backtrack.DelayedPacket(var2, System.currentTimeMillis()));
                  }
               }
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if ((!this.delayedPacketList.isEmpty() || !this.isIdle()) && !mc.isLocalServer()) {
            if (this.isValid()) {
               this.releasePackets(false);
            } else {
               this.reset();
            }
         }
      }
   }

   private boolean isValid() {
      return !this.isIdle() && mc.player != null && this.entity != null && this.position != null
         ? this.entity.isAlive() && !this.entity.isInvulnerable() && mc.player.position().distanceTo(this.position) <= this.distance.getValue().floatValue()
         : false;
   }

   private void renderBox(WorldRenderEvent var1) {
      if (this.otobrazhatBoksy.getValue() && this.position != null && this.entity != null && !mc.isLocalServer()) {
         if (this.entity instanceof LivingEntity var2) {
            double var10 = this.entity.getBbWidth() / 2.0F;
            if (this.position2 == null || this.position.distanceTo(this.position2) >= 1.0) {
               this.position2 = this.position;
            }

            this.position2 = RotationMath.lerpVector(this.position2, this.position, TEXT_9);
            int var5 = ColorHelper.mixColors(TEXT_10, ThemeManager.getThemeColor2(ThemeColor.MAIN), 1.0F - var2.hurtTime / TEXT_11);
            AABB var6 = new AABB(
               this.position2.x - var10,
               this.position2.y,
               this.position2.z - var10,
               this.position2.x + var10,
               this.position2.y + this.entity.getBbHeight(),
               this.position2.z + var10
            );
            Vec3 var7 = var1.getPosition();
            VertexConsumer var8 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType2);
            this.renderBox(var1.getPoseStack(), var8, var7, var6, ColorHelper.withAlpha(var5, TEXT_12));
            VertexConsumer var9 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
            BoxRenderer.renderBox(
               var1.getPoseStack(), var9, var7, var6.minX, var6.minY, var6.minZ, var6.maxX, var6.maxY, var6.maxZ, ColorHelper.withAlpha(var5, TEXT_13)
            );
         }
      }
   }

   private record DelayedPacket(Packet<?> packet, long timestamp) {
   }
}
