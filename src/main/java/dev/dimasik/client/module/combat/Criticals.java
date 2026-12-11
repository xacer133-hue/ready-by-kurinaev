package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.WebStateAccessor;
import dev.dimasik.client.system.InteractEvent;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

public class Criticals extends Module {
   private static final float TEXT_12 = 0.001F;
   private static final double amount = 1.0E-9;
   private final ItemListSetting rabotatIf;
   private final CheckboxSetting uskorenieUdarov;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private boolean enabled3;
   private static final String CRITICALS = "Criticals";
   private static final String POZVOLYAET_NANOSIT_KRITICHESKIE = "Позволяет наносить критические удары";
   private static final String RABOTAT_IF = "Работать если";
   private static final String PAUTINE = "В паутине";
   private static final String PLAVNYM_PADENIEM = "С плавным падением";
   private static final String USKORENIE_UDAROV = "Ускорение ударов";
   private static final String PLAVNYM_PADENIEM2 = "С плавным падением";
   private static final String PAUTINE2 = "В паутине";
   private static final double amount2 = 1.0E-9;
   private static final String PLAVNYM_PADENIEM3 = "С плавным падением";
   private static final double amount3 = 1.0E-9;
   private static final double TEXT_22 = 0.001F;
   private static final String PLAVNYM_PADENIEM4 = "С плавным падением";
   private static final float TEXT_32 = 2.5F;
   private static final double TEXT_42 = -0.085F;
   private static final double TEXT_5 = -0.15F;
   private static final float TEXT_6 = 0.6F;
   private static final String PLAVNYM_PADENIEM5 = "С плавным падением";

   private void onTick(PlayerTickEvent var1) {
      if (mc.player == null || mc.level == null) {
         this.disableTimer();
      } else if (mc.player.isFallFlying() || mc.player.isInWater() || mc.player.isInLava()) {
         this.disableTimer();
      } else if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity() == null) {
         this.disableTimer();
      } else {
         this.performJump();
      }
   }

   public Criticals() {
      super(CRITICALS, POZVOLYAET_NANOSIT_KRITICHESKIE, Category.COMBAT);
      this.rabotatIf = new ItemListSetting(RABOTAT_IF, new ModuleOption(PAUTINE, true), new ModuleOption(PLAVNYM_PADENIEM, true));
      this.uskorenieUdarov = new CheckboxSetting(USKORENIE_UDAROV, false).visibleWhen(() -> this.rabotatIf.isOptionEnabled(PLAVNYM_PADENIEM5));
      this.eventListener = this::onInteract;
      this.eventListener2 = this::onTick;
      this.addSettings(this.rabotatIf, this.uskorenieUdarov);
   }

   private void disableTimer() {
      if (this.enabled3) {
         TimerSpeed.setValue(1.0F);
         this.enabled3 = false;
      }
   }

   @Override
   public void onDisable() {
      this.disableTimer();
   }

   public boolean isSlowFallingEnabled() {
      return this.isEnabled() && this.rabotatIf.isOptionEnabled(PLAVNYM_PADENIEM2) && mc.player != null && mc.player.hasEffect(MobEffects.SLOW_FALLING);
   }

   private void performJump() {
      if (!this.uskorenieUdarov.getValue() || !this.rabotatIf.isOptionEnabled(PLAVNYM_PADENIEM4)) {
         this.disableTimer();
      } else if (mc.player.hasEffect(MobEffects.SLOW_FALLING) && !mc.player.onGround()) {
         Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
         if (var1 != null && var1.getEntity() != null) {
            if (mc.player.distanceTo(var1.getEntity()) > TEXT_32) {
               this.disableTimer();
            } else {
               double var2 = mc.player.getDeltaMovement().y;
               if (var2 <= TEXT_42 && var2 >= TEXT_5) {
                  TimerSpeed.setValue(TEXT_6);
                  this.enabled3 = true;
               } else {
                  this.disableTimer();
               }
            }
         } else {
            this.disableTimer();
         }
      } else {
         this.disableTimer();
      }
   }

   private void fakeFall() {
      if (mc.player.fallDistance <= 0.0) {
         mc.player.fallDistance = TEXT_22;
      }
   }

   private boolean isInWeb() {
      if (mc.player != null && mc.level != null) {
         if (((WebStateAccessor)mc.player).dimas$isInWeb()) {
            return true;
         }

         AABB var1 = mc.player.getBoundingBox();
         int var2 = Mth.floor(var1.minX);
         int var3 = Mth.floor(var1.minY);
         int var4 = Mth.floor(var1.minZ);
         int var5 = Mth.floor(var1.maxX);
         int var6 = Mth.floor(var1.maxY);
         int var7 = Mth.floor(var1.maxZ);
         MutableBlockPos var8 = new MutableBlockPos();

         for (int var9 = var2; var9 <= var5; var9++) {
            for (int var10 = var3; var10 <= var6; var10++) {
               for (int var11 = var4; var11 <= var7; var11++) {
                  if (mc.level.getBlockState(var8.set(var9, var10, var11)).is(Blocks.COBWEB)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.enabled3 = false;
   }

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.PRE) {
         if (mc.player != null && mc.level != null) {
            if (var1.getEntity() instanceof LivingEntity) {
               if (!mc.player.isFallFlying() && !mc.player.isInWater() && !mc.player.isInLava()) {
                  double var2 = mc.player.getX();
                  double var4 = mc.player.getY();
                  double var6 = mc.player.getZ();
                  if (this.rabotatIf.isOptionEnabled(PAUTINE2) && this.isInWeb()) {
                     mc.player.connection.send(new Pos(var2, var4 - amount2, var6, false, mc.player.horizontalCollision));
                     this.fakeFall();
                  } else {
                     if (this.rabotatIf.isOptionEnabled(PLAVNYM_PADENIEM3) && !mc.player.onGround() && mc.player.hasEffect(MobEffects.SLOW_FALLING)) {
                        mc.player
                           .connection
                           .send(
                              new PosRot(
                                 var2, var4 - amount3, var6, mc.player.getYRot(), mc.player.getXRot(), false, mc.player.horizontalCollision
                              )
                           );
                        this.fakeFall();
                     }
                  }
               }
            }
         }
      }
   }
}
