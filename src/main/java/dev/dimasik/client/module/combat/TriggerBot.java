package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.RotationRequest;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class TriggerBot extends Module {
   private final CheckboxSetting bitOnlyKritami;
   private final CheckboxSetting avtomaticheskiBreakSchit;
   private final CheckboxSetting onlyPriZazhatom;
   private final CheckboxSetting syncTps;
   private final CheckboxSetting neBitPri;
   private final CheckboxSetting onlyOruzhiem;
   private final CheckboxSetting sbrasyvatSprint;
   private final Stopwatch stopwatch;
   private int count;
   private boolean enabled3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PlayerTickEvent.PlayerTickUpdateEvent> eventListener2;
   private final EventListener<RotationRequest> eventListener3;
   private static final String TRIGGERBOT = "TriggerBot";
   private static final String AVTOMATICHESKI_ATAKUET_SUSCHESTV = "Автоматически атакует существ в радиусе";
   private static final String BIT_ONLY_KRITAMI = "Бить только критами";
   private static final String AVTOMATICHESKI_BREAK_SCHIT = "Автоматически ломать щит";
   private static final String ONLY_PRI_ZAZHATOM = "Только при зажатом пробеле";
   private static final String SYNC_TPS = "Синхронизация с ТПС";
   private static final String NE_BIT_PRI = "Не бить при использовании";
   private static final String ONLY_ORUZHIEM = "Только с оружием";
   private static final String SBRASYVAT_SPRINT = "Сбрасывать спринт";
   private static final float TEXT_14 = 0.5F;
   private static final long TEXT_22 = 450L;
   private static final float TEXT_32 = 0.9F;
   private static final double TEXT_42 = 0.1F;
   private static final double TEXT_5 = 0.08;
   private static final double TEXT_6 = 2.5;
   private static final double TEXT_7 = 1.5;
   private static final double TEXT_8 = 0.05;
   private static final double TEXT_9 = 0.2;
   private static final double TEXT_10 = 0.3;
   private static final double TEXT_11 = 0.3;
   private static final double TEXT_12 = 0.3;
   private static final double TEXT_13 = 0.3;

   public TriggerBot() {
      super(TRIGGERBOT, AVTOMATICHESKI_ATAKUET_SUSCHESTV, Category.COMBAT);
      this.bitOnlyKritami = new CheckboxSetting(BIT_ONLY_KRITAMI, true);
      this.avtomaticheskiBreakSchit = new CheckboxSetting(AVTOMATICHESKI_BREAK_SCHIT, true);
      this.onlyPriZazhatom = new CheckboxSetting(ONLY_PRI_ZAZHATOM, false).visibleWhen(this.bitOnlyKritami::getValue);
      this.syncTps = new CheckboxSetting(SYNC_TPS, false);
      this.neBitPri = new CheckboxSetting(NE_BIT_PRI, false);
      this.onlyOruzhiem = new CheckboxSetting(ONLY_ORUZHIEM, false);
      this.sbrasyvatSprint = new CheckboxSetting(SBRASYVAT_SPRINT, true);
      this.stopwatch = new Stopwatch();
      this.enabled3 = true;
      this.eventListener = this::handleTick;
      this.eventListener2 = this::onPlayerTick;
      this.eventListener3 = this::resetSprint;
      this.addSettings(this.onlyOruzhiem, this.sbrasyvatSprint, this.bitOnlyKritami, this.onlyPriZazhatom, this.syncTps, this.neBitPri, this.avtomaticheskiBreakSchit);
   }

   private void updateState() {
      if (mc.player != null && mc.level != null) {
         if (mc.player.fallDistance > TEXT_42 && this.isOnGround()) {
            this.enabled3 = false;
         } else {
            this.enabled3 = true;
         }
      } else {
         this.enabled3 = true;
      }
   }

   private boolean isFalling() {
      return mc.player.fallDistance > 0.0 && !mc.player.onGround();
   }

   private boolean isSpaceBlocked() {
      boolean var1 = mc.player.getPose() == Pose.CROUCHING && mc.options.keyJump.isDown();
      double var2 = mc.player.getBbHeight() + (var1 ? TEXT_8 : TEXT_9);
      return !this.isBoxClear(var2);
   }

   private void handleTick(PlayerTickEvent var1) {
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled()) {
         this.enabled3 = true;
      } else {
         this.updateState();
      }

      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCriticals().isEnabled()) {
         this.onTick();
      }
   }

   private boolean canAttack() {
      if (mc.player.isInWater() || mc.player.onClimbable() || mc.player.getAbilities().flying) {
         return false;
      }

      if (!mc.player.onGround()) {
         return false;
      }

      boolean var1 = this.isBoxClear(mc.player.onGround() ? TEXT_6 : TEXT_7);
      boolean var2 = !this.isSpaceBlocked();
      return var1 && var2;
   }

   public boolean shouldAttack() {
      if (mc.player == null) {
         return false;
      }

      if (mc.player.isUsingItem() && this.neBitPri.getValue()) {
         return false;
      }

      ItemStack var1 = mc.player.getMainHandItem();
      boolean var2 = var1.is(ItemTags.SWORDS) || var1.is(ItemTags.AXES);
      if (!var2 && this.onlyOruzhiem.getValue()) {
         return false;
      }

      float var3 = this.syncTps.getValue() ? 0.0F : TEXT_14;
      boolean var4 = this.stopwatch.hasElapsed(TEXT_22) && mc.player.getAttackStrengthScale(var3) > TEXT_32;
      boolean var5 = mc.options.keyJump.isDown() || !mc.player.onGround();
      if (this.canAttack()) {
         return var4;
      }

      boolean var6 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCriticals().isEnabled();
      boolean var7 = this.canAttack2();
      boolean var8 = this.isFalling();
      return var6
         ? var4 && (!this.bitOnlyKritami.getValue() || !var7 || this.onlyPriZazhatom.getValue() && !var5 || var8)
         : var4 && (!this.bitOnlyKritami.getValue() || !var7 || this.onlyPriZazhatom.getValue() && !var5 || var8 && this.enabled3);
   }

   private void onPlayerTick(PlayerTickEvent.PlayerTickUpdateEvent var1) {
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCriticals().isEnabled()) {
         this.onTick();
      }
   }

   private boolean canAttack2() {
      return !mc.player.isInWater()
         && !mc.player.isInLava()
         && !mc.player.onClimbable()
         && !mc.player.getAbilities().flying
         && !mc.player.isPassenger()
         && !mc.player.hasEffect(MobEffects.BLINDNESS)
         && !mc.player.hasEffect(MobEffects.SLOW_FALLING)
         && !mc.player.hasEffect(MobEffects.LEVITATION)
         && !mc.player.isFallFlying();
   }

   private void resetSprint(RotationRequest var1) {
      if (this.count > 0 && this.sbrasyvatSprint.getValue()) {
         var1.setValue(0.0F);
         var1.setValue2(0.0F);
         var1.setEnabled8(false);
         var1.setEnabled2(false);
         var1.setEnabled3(false);
         var1.setEnabled4(false);
         this.count--;
      }
   }

   @Override
   public void onDisable() {
      this.enabled3 = false;
      this.count = 0;
      super.onDisable();
   }

   private boolean shouldAttack(Entity var1) {
      if (!this.avtomaticheskiBreakSchit.getValue()) {
         return false;
      }

      if (var1 instanceof LivingEntity var2) {
         int var3 = ItemActionUtil.findAxe();
         if (var2.getUseItem().getItem() == Items.SHIELD && var3 != -1) {
            if (var3 < 9) {
               mc.getConnection().send(new ServerboundSetCarriedItemPacket(var3));
               mc.gameMode.attack(mc.player, var2);
               mc.player.swing(InteractionHand.MAIN_HAND);
               mc.getConnection().send(new ServerboundSetCarriedItemPacket(mc.player.getInventory().selected));
            } else {
               mc.gameMode
                  .handleContainerInput(
                     mc.player.inventoryMenu.containerId, var3, mc.player.getInventory().selected, ContainerInput.SWAP, mc.player
                  );
               mc.gameMode.attack(mc.player, var2);
               mc.player.swing(InteractionHand.MAIN_HAND);
               mc.gameMode
                  .handleContainerInput(
                     mc.player.inventoryMenu.containerId, var3, mc.player.getInventory().selected, ContainerInput.SWAP, mc.player
                  );
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void onTick() {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         if (mc.hitResult instanceof EntityHitResult var1 && var1.getType() == Type.ENTITY) {
            if (this.shouldAttack()) {
               boolean var4 = DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getEnabled2()
                  && !mc.player.isInWater()
                  && !mc.player.isInLava()
                  && !mc.player.isSwimming();
               if (var4 && this.sbrasyvatSprint.getValue()) {
                  this.count = 1;
                  if (DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getEnabled2()) {
                     mc.player.setSprinting(false);
                     mc.getConnection().send(new ServerboundPlayerCommandPacket(mc.player, Action.STOP_SPRINTING));
                  }
               }

               Entity var3 = var1.getEntity();
               mc.gameMode.attack(mc.player, var3);
               mc.player.swing(InteractionHand.MAIN_HAND);
               this.enabled3 = false;
               this.stopwatch.reset();
               this.shouldAttack(var3);
            }
         }
      }
   }

   private boolean isOnGround() {
      AABB var1 = mc.player.getBoundingBox().move(0.0, Math.min(mc.player.getDeltaMovement().y, 0.0) - TEXT_5, 0.0);
      return mc.level.getBlockCollisions(mc.player, var1).iterator().hasNext();
   }

   private boolean isBoxClear(double var1) {
      double var3 = mc.player.getX();
      double var5 = mc.player.getY();
      double var7 = mc.player.getZ();
      AABB var9 = new AABB(var3 - TEXT_10, var5 + mc.player.getBbHeight(), var7 - TEXT_11, var3 + TEXT_12, var5 + var1, var7 + TEXT_13);
      return mc.level.getBlockCollisions(mc.player, var9).iterator().hasNext();
   }
}
