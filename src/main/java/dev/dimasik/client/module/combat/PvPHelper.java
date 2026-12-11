package dev.dimasik.client.module.combat;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.RotationManager;
import dev.dimasik.client.system.AimRaycaster;
import dev.dimasik.client.system.MovementSnapshot;
import dev.dimasik.client.system.LinearRotationSmoother;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.TargetManager;
import dev.dimasik.client.system.PingMeasurer;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.AttackEntityEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.TrajectorySimulator;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.RotationRequest;
import dev.dimasik.client.system.PacketEvent;
import dev.dimasik.client.system.MotionPredictor;
import dev.dimasik.client.system.PlayerBoxTracker;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.mixin.FireworkRocketEntityMixin_2;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class PvPHelper extends Module {
   private static final double TEXT_92 = 3.0;
   private static final int TEXT_93 = 80;
   private static final float TEXT_94 = 96.0F;
   private final InventoryAction inventoryAction = new InventoryAction();
   private final Set<Item> itemSet = Set.of(
      Items.WOODEN_SWORD,
      Items.STONE_SWORD,
      Items.IRON_SWORD,
      Items.GOLDEN_SWORD,
      Items.DIAMOND_SWORD,
      Items.NETHERITE_SWORD,
      Items.WOODEN_AXE,
      Items.STONE_AXE,
      Items.IRON_AXE,
      Items.GOLDEN_AXE,
      Items.DIAMOND_AXE,
      Items.NETHERITE_AXE
   );
   private final Set<Item> itemSet2 = Set.of(Items.WOODEN_AXE, Items.STONE_AXE, Items.IRON_AXE, Items.GOLDEN_AXE, Items.DIAMOND_AXE, Items.NETHERITE_AXE);
   private final Set<Item> itemSet3 = Set.of(
      Items.WOODEN_SPEAR, Items.STONE_SPEAR, Items.COPPER_SPEAR, Items.IRON_SPEAR, Items.GOLDEN_SPEAR, Items.DIAMOND_SPEAR, Items.NETHERITE_SPEAR
   );
   private final CheckboxSetting automace;
   private final SliderSetting delay;
   private final CheckboxSetting onlyAura;
   private final CheckboxSetting force;
   private final CheckboxSetting useChest;
   private final SliderSetting predsvapNagrudnika;
   private final IntegerSetting spearboost;
   private final CheckboxSetting spearelytra;
   private final CheckboxSetting instacart;
   private final IntegerSetting windpearl;
   private final IntegerSetting antimace;
   private final SliderSetting antimaceRange;
   private final CheckboxSetting comboassist;
   private final CheckboxSetting raytracing;
   private final CheckboxSetting selfprotect;
   private final CheckboxSetting farstop;
   private final PvPHelper.ElytraSwapTracker elytraSwapTracker;
   private final PvPHelper.PvpHelperTimer pvpHelperTimer;
   private final PvPHelper.PvpHelperWindTracker pvpHelperWindTracker;
   private final PvPHelper.PvpHelperContext pvpHelperContext;
   private final PvPHelper.ChestplateState chestplateState;
   private final PvPHelper.ArrowRecoveryTracker arrowRecoveryTracker;
   private final PvPHelper.PvPTimingConstants pvPTimingConstants;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<AttackEntityEvent> eventListener2;
   private final EventListener<KeyInputEvent> eventListener3;
   private final EventListener<PlayerTickEvent> eventListener4;
   private final EventListener<PlayerTickEvent.PlayerTickUpdateEvent> eventListener5;
   private final EventListener<RotationRequest> eventListener6;
   private final EventListener<AimTargetEvent.AimTargetUpdateEvent> eventListener7;
   private final EventListener<PacketEvent> eventListener8;
   private final EventListener<PacketReceiveEvent> eventListener9;
   private static final String PVPHELPER = "PvPHelper";
   private static final String AUTOMACE_ANTIMACE_SPEARBOOST = "AutoMace, AntiMace, SpearBoost, InstaCart, WindPearl и ComboAssist";
   private static final String AUTOMACE = "AutoMace";
   private static final String DELAY = "Задержка";
   private static final float TEXT_95 = 20.0F;
   private static final float TEXT_96 = 0.5F;
   private static final String ONLY_AURA = "Только с Aura";
   private static final String FORCE = "Force";
   private static final String USE_CHEST = "Use Chest";
   private static final String PREDSVAP_NAGRUDNIKA = "Предсвап нагрудника";
   private static final float TEXT_97 = 7.0F;
   private static final float TEXT_98 = 5.0F;
   private static final float TEXT_99 = 10.0F;
   private static final String SPEARBOOST = "SpearBoost";
   private static final String SPEARELYTRA = "SpearElytra";
   private static final String INSTACART = "InstaCart";
   private static final String WINDPEARL = "WindPearl";
   private static final String ANTIMACE = "AntiMace";
   private static final String ANTIMACE_RANGE = "AntiMace дальность";
   private static final float TEXT_100 = 48.0F;
   private static final float TEXT_101 = 4.0F;
   private static final float TEXT_102 = 64.0F;
   private static final String COMBOASSIST = "ComboAssist";
   private static final String RAYTRACING = "RayTracing";
   private static final String SELFPROTECT = "SelfProtect";
   private static final String FARSTOP = "FarStop";
   private static final String LEGITNYY = "Легитный";
   private static final String LEGIT = "Legit";

   private void selectSlot(int var1) {
      if (this.isGameReady() && var1 >= 0 && var1 <= 8) {
         mc.player.getInventory().selected = var1;
         mc.gameMode.ensureHasSentCarriedItem();
      }
   }

   private LivingEntity getTarget() {
      if (!this.onlyAura.getValue()) {
         LivingEntity var1 = this.getHitEntity();
         if (var1 != null) {
            return var1;
         }
      }

      Aura var4 = this.getAura();
      if (var4 == null) {
         return null;
      } else {
         return var4.getEntity() instanceof LivingEntity var2 ? var2 : null;
      }
   }

   private int getItemSlot() {
      return this.findHotbarSlot(this.itemSet3);
   }

   private boolean matchesKey(KeyInputEvent var1, IntegerSetting var2) {
      return var2.getValue() != -1 && var1.getCount() == var2.getValue();
   }

   private boolean tryUseItem(int var1) {
      if (var1 < 0 || !this.isGameReady()) {
         return false;
      }

      if (this.isLegitSwap()) {
         return this.moveItem(var1) == InventoryAction.ActionResult.SUCCESS;
      }

      this.swapToSlot(var1);
      return true;
   }

   @Override
   public void onDisable() {
      this.elytraSwapTracker.resetWeapon(true);
      this.pvpHelperTimer.handleElytra(true);
      this.pvpHelperWindTracker.finishWindWait(true);
      this.pvpHelperContext.reset20();
      this.chestplateState.resetChestSwap();
      this.arrowRecoveryTracker.clear();
      this.pvPTimingConstants.reset();
      this.setAuraEnabled(false);
      super.onDisable();
   }

   private void updateTrackers() {
      this.pvpHelperContext.tick3();
      this.pvPTimingConstants.updateCombo();
      this.pvpHelperTimer.tickElytraSwap();
      this.pvpHelperWindTracker.useWindCharge();
      this.chestplateState.tickElytra();
      this.elytraSwapTracker.tickWeapon();
      this.arrowRecoveryTracker.updateInstacart();
   }

   private int findMaceSlot() {
      return this.findItemSlot(Items.MACE);
   }

   private int getSelectedSlot() {
      return mc.player.getInventory().selected;
   }

   private void handleInteract(InteractEvent var1) {
      if (!this.elytraSwapTracker.getEnabled3() && !this.pvpHelperTimer.getEnabled4()) {
         if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST) {
            this.elytraSwapTracker.handleArmedAttack();
         } else {
            if (var1.getInteractPhase() == InteractEvent.InteractPhase.PRE && this.automace.getValue() && var1.getEntity() instanceof LivingEntity var2) {
               this.elytraSwapTracker.tryAttack(var2);
            }
         }
      }
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null && var1.getCount2() == 1) {
         if (this.matchesKey(var1, this.spearboost)) {
            this.pvpHelperTimer.performAttack();
         } else if (this.matchesKey(var1, this.windpearl)) {
            this.pvpHelperWindTracker.startPearlSwap();
         } else {
            if (this.matchesKey(var1, this.antimace)) {
               this.pvpHelperContext.tick7();
            }
         }
      }
   }

   public PvPHelper() {
      super(PVPHELPER, AUTOMACE_ANTIMACE_SPEARBOOST, Category.COMBAT);
      this.automace = new CheckboxSetting(AUTOMACE, true);
      this.delay = new SliderSetting(DELAY, 0.0F, 0.0F, TEXT_95).setValue4(TEXT_96).visibleWhen(this.automace::getValue);
      this.onlyAura = new CheckboxSetting(ONLY_AURA, true).visibleWhen(this.automace::getValue);
      this.force = new CheckboxSetting(FORCE, false).visibleWhen(this.automace::getValue);
      this.useChest = new CheckboxSetting(USE_CHEST, false).visibleWhen(this.automace::getValue);
      this.predsvapNagrudnika = new SliderSetting(PREDSVAP_NAGRUDNIKA, TEXT_97, TEXT_98, TEXT_99).setValue4(1.0F).visibleWhen(() -> this.automace.getValue() && this.useChest.getValue());
      this.spearboost = new IntegerSetting(SPEARBOOST);
      this.spearelytra = new CheckboxSetting(SPEARELYTRA, false).visibleWhen(() -> this.spearboost.getValue() != -1);
      this.instacart = new CheckboxSetting(INSTACART, false);
      this.windpearl = new IntegerSetting(WINDPEARL);
      this.antimace = new IntegerSetting(ANTIMACE);
      this.antimaceRange = new SliderSetting(ANTIMACE_RANGE, TEXT_100, TEXT_101, TEXT_102).setValue4(1.0F).visibleWhen(() -> this.antimace.getValue() != -1);
      this.comboassist = new CheckboxSetting(COMBOASSIST, false);
      this.raytracing = new CheckboxSetting(RAYTRACING, true).visibleWhen(this.comboassist::getValue);
      this.selfprotect = new CheckboxSetting(SELFPROTECT, false).visibleWhen(this.comboassist::getValue);
      this.farstop = new CheckboxSetting(FARSTOP, false).visibleWhen(this.comboassist::getValue);
      this.elytraSwapTracker = new PvPHelper.ElytraSwapTracker();
      this.pvpHelperTimer = new PvPHelper.PvpHelperTimer();
      this.pvpHelperWindTracker = new PvPHelper.PvpHelperWindTracker();
      this.pvpHelperContext = new PvPHelper.PvpHelperContext();
      this.chestplateState = new PvPHelper.ChestplateState();
      this.arrowRecoveryTracker = new PvPHelper.ArrowRecoveryTracker();
      this.pvPTimingConstants = new PvPHelper.PvPTimingConstants();
      this.eventListener = this::handleInteract;
      this.eventListener2 = this::onAttack;
      this.eventListener3 = this::onKeyInput;
      this.eventListener4 = var1 -> this.updateTrackers();
      this.eventListener5 = var1 -> this.pvPTimingConstants.disableCombo();
      this.eventListener6 = var1 -> this.pvPTimingConstants.handleComboAssist(var1);
      this.eventListener7 = var1 -> this.pvpHelperContext.onAimTargetUpdate(var1);
      this.eventListener8 = var1 -> this.pvpHelperContext.handlePacket(var1);
      this.eventListener9 = var1 -> {
         if (!var1.getEnabled() && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.pvpHelperContext.enabled7 = true;
         }
      };
      this.addSettings(
         this.automace,
         this.delay,
         this.onlyAura,
         this.force,
         this.useChest,
         this.predsvapNagrudnika,
         this.spearboost,
         this.spearelytra,
         this.instacart,
         this.windpearl,
         this.antimace,
         this.antimaceRange,
         this.comboassist,
         this.raytracing,
         this.selfprotect,
         this.farstop
      );
   }

   private void useItem() {
      if (this.isGameReady()) {
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         mc.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   private boolean isAnySubActive() {
      return this.pvpHelperTimer.isSwapping() || this.pvpHelperWindTracker.isWindWaiting() || this.pvpHelperContext.isActive() || this.chestplateState.shouldInstacart();
   }

   private boolean hasTarget() {
      if (!this.onlyAura.getValue()) {
         return true;
      }

      Aura var1 = this.getAura();
      return var1 != null && var1.getEntity() != null;
   }

   private LivingEntity getHitEntity() {
      return mc.hitResult instanceof EntityHitResult var1 && var1.getEntity() instanceof LivingEntity var2 ? var2 : null;
   }

   private int findItemSlot(Item var1) {
      if (mc.player == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (mc.player.getInventory().getItem(var2).is(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private void startElytra() {
      if (this.isGameReady() && !mc.player.onGround() && mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         mc.player.startFallFlying();
         ClientPacketListener var1 = mc.getConnection();
         if (var1 != null) {
            var1.send(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
         }
      }
   }

   private boolean isLegitSwap() {
      MultiChoiceSetting var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov();
      return var1.matchesOption(LEGITNYY) || var1.matchesOption(LEGIT);
   }

   private Aura getAura() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
   }

   private boolean isAnyActionActive() {
      return this.elytraSwapTracker.isWeaponSwapping() || this.pvpHelperTimer.isSwapping() || this.pvpHelperWindTracker.isWindWaiting() || this.pvpHelperContext.isActive() || this.chestplateState.isChestSwapping();
   }

   private int findHotbarSlot(Set<Item> var1) {
      if (mc.player == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.contains(mc.player.getInventory().getItem(var2).getItem())) {
            return var2;
         }
      }

      return -1;
   }

   private void setAuraEnabled(boolean var1) {
      Aura var2 = this.getAura();
      if (var2 != null) {
         var2.applyEnabled(var1);
      }
   }

   private void onAttack(AttackEntityEvent var1) {
      this.chestplateState.onAttack2(var1);
   }

   private InventoryAction.ActionResult moveItem(int var1) {
      return InventorySlots.isHotbarSlot(var1)
         ? this.inventoryAction.runWithDelay(() -> InventorySlots.clickSlot(InventorySlots.normalizeSlot(var1), 6), true)
         : this.inventoryAction.runWithDelay(() -> this.swapToOffhand(var1), true);
   }

   private boolean isValidTarget2(LivingEntity var1) {
      return var1 != null && var1.isAlive() && !var1.isRemoved();
   }

   private boolean isGameReady() {
      return mc.player != null && mc.level != null && mc.gameMode != null;
   }

   private void swapToSlot(int var1) {
      if (InventorySlots.isHotbarSlot(var1)) {
         InventorySlots.clickSlot(InventorySlots.normalizeSlot(var1), 6);
      } else {
         this.swapToOffhand(var1);
      }
   }

   private int countItems() {
      return this.findHotbarSlot(this.itemSet2);
   }

   private void swapToOffhand(int var1) {
      InventorySlots.clickSlot(8, var1);
      InventorySlots.clickSlot(8, 6);
      InventorySlots.clickSlot(8, var1);
   }

   private final class PvPTimingConstants {
      public static final double TEXT_1 = 6.0;
      public static final long TEXT_2 = 200L;
      public static final long TEXT_3 = 500L;
      public static final long TEXT_4 = 400L;
      public static final double TEXT_5 = 1.0;
      public static final float TEXT_6 = 10.0F;
      public static final double TEXT_7 = 0.05;
      public static final double TEXT_8 = 0.12;
      public static final double TEXT_9 = 2.5;
      public static final double TEXT_10 = 0.4;
      public static final double TEXT_11 = 0.08;
      public UUID uUID;
      public UUID uUID2;
      public long time;
      public long time2;
      public long time3;
      public int count;
      public float value;
      public boolean enabled;
      public boolean enabled2;
      public long time4;
      public Vec3 position;
      public Vec3 position2;
      public static final long TEXT_12 = 50L;
      public static final long TEXT_13 = 500L;
      public static final long TEXT_14 = 200L;
      public static final float value2 = (float) (Math.PI / 180.0);
      public static final long TEXT_15 = 400L;
      public static final float TEXT_16 = 10.0F;
      public static final double TEXT_17 = 0.05;
      public static final double TEXT_18 = 0.4;
      public static final double TEXT_19 = 2.5;
      public static final double TEXT_20 = 2.5;
      public static final double TEXT_21 = 2.5;
      public static final double TEXT_22 = 2.5;
      public static final double TEXT_23 = 2.5;
      public static final double TEXT_24 = 0.05;
      public static final double TEXT_25 = 0.12;
      public static final double TEXT_26 = 0.12;
      public static final double TEXT_27 = 0.08;
      public static final double TEXT_28 = 0.5;
      public static final double TEXT_29 = 6.0;
      public static final double amount = 1.0E-4;
      public static final double amount2 = 1.0E-6;
      public static final float TEXT_30 = -1.0F;
      public static final int count2 = Integer.MIN_VALUE;

      public double distanceToBox(Vec3 var1, AABB var2) {
         double var3 = Mth.clamp(var1.x, var2.minX, var2.maxX);
         double var5 = Mth.clamp(var1.y, var2.minY, var2.maxY);
         double var7 = Mth.clamp(var1.z, var2.minZ, var2.maxZ);
         return var1.distanceTo(new Vec3(var3, var5, var7));
      }

      public Player getTargetPlayer() {
         if (MinecraftAccess.mc.hitResult instanceof EntityHitResult var1) {
            return var1.getEntity() instanceof Player var4 ? var4 : null;
         } else {
            return null;
         }
      }

      public PvPTimingConstants() {
      }

      public void resetRequest(RotationRequest var1) {
         var1.setValue(0.0F);
         var1.setValue2(0.0F);
         var1.setEnabled8(false);
         var1.setEnabled2(false);
         var1.setEnabled3(false);
         var1.setEnabled4(false);
         var1.setEnabled5(false);
         var1.setEnabled6(false);
         var1.setEnabled7(false);
      }

      public void resetAttack() {
         this.uUID2 = null;
         this.count = count2;
         this.value = 0.0F;
      }

      public boolean updateWindWait(LocalPlayer var1, long var2) {
         if (this.time4 <= var2 || var1 == null || this.position == null || this.position2 == null) {
            this.reset25();
            return false;
         }

         if (!var1.horizontalCollision && !var1.isInWater() && !var1.onClimbable() && !var1.isSwimming() && !var1.isPassenger()) {
            Vec3 var4 = var1.position().subtract(this.position);
            double var5 = var4.x * this.position2.x + var4.z * this.position2.z;
            if (var5 >= 1.0) {
               this.reset25();
               return false;
            } else {
               return true;
            }
         } else {
            this.reset25();
            return false;
         }
      }

      public boolean isWithinReach(Player var1, Player var2, double var3) {
         return this.distanceToBox(var1.getEyePosition(), var2.getBoundingBox()) <= var3 + amount;
      }

      public boolean isValidTargetPlayer(LocalPlayer var1, Player var2) {
         if (var2 != null && var2 != var1 && var2.isAlive() && !var2.isRemoved()) {
            AntiBot var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot();
            return var3.isEnabled() && var3.playerList.contains(var2)
               ? false
               : !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNoFriendDamage().isEnabled() || !DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var2.getGameProfile().name());
         } else {
            return false;
         }
      }

      public void reset25() {
         this.time4 = 0L;
         this.position = null;
         this.position2 = null;
      }

      public void updateTarget(LocalPlayer var1, Player var2) {
         if (this.uUID2 == null || !this.uUID2.equals(var2.getUUID())) {
            this.uUID2 = var2.getUUID();
            this.count = var1.tickCount + 1;
            this.value = var1.getYRot();
         }

         this.startSprint(var1);
      }

      public void startAttack(LocalPlayer var1, Player var2, long var3, boolean var5) {
         this.resetAttack();
         if (var5) {
            this.startSprint(var1);
         } else {
            this.restoreSprint();
         }

         MinecraftAccess.mc.startAttack();
         this.uUID = var2.getUUID();
         this.time = var3 + TEXT_13;
         if (PvPHelper.this.selfprotect.getValue()) {
            this.updateRotation(var1, var3);
            this.time3 = 0L;
            this.time2 = 0L;
         } else {
            this.time3 = var3 + TEXT_14;
            this.time2 = this.time3;
         }

         this.enabled = var5;
      }

      public void updateRotation(LocalPlayer var1, long var2) {
         float var4 = var1.getYRot() * value2;
         this.position2 = new Vec3(Mth.sin(var4), 0.0, -Mth.cos(var4)).normalize();
         this.position = var1.position();
         this.time4 = var2 + TEXT_15;
      }

      public double projectDistance(Vec3 var1, Vec3 var2, Vec3 var3) {
         Vec3 var4 = new Vec3(var3.x, 0.0, var3.z);
         double var5 = var4.lengthSqr();
         if (var5 < amount2) {
            return 0.0;
         }

         Vec3 var7 = var4.normalize();
         Vec3 var8 = var2.subtract(var1);
         return Math.max(0.0, var8.dot(var7));
      }

      public void restoreSprint() {
         if (this.enabled2) {
            if (MinecraftAccess.mc.options != null) {
               MinecraftAccess.mc.options.keySprint.setDown(this.isKeyDown(MinecraftAccess.mc.options.keySprint));
            }

            this.enabled2 = false;
         }
      }

      public void disableCombo() {
         if (PvPHelper.this.comboassist.getValue()) {
            if (this.enabled) {
               this.restoreSprint();
               this.enabled = false;
            }
         }
      }

      public Vec3 flatten(Vec3 var1) {
         return new Vec3(var1.x, 0.0, var1.z);
      }

      public Player findTarget2(LocalPlayer var1) {
         Player var2 = this.getTargetPlayer();
         return this.isValidTargetPlayer(var1, var2) && this.isWithinReach(var1, var2, TEXT_29) ? var2 : null;
      }

      public void startSprint(LocalPlayer var1) {
         if (this.shouldAttack(var1)) {
            MinecraftAccess.mc.options.keySprint.setDown(true);
            this.enabled2 = true;
         }
      }

      public void updateAll() {
         this.resetAttack();
         this.restoreSprint();
      }

      public boolean isKeyDown(KeyMapping var1) {
         return InputConstants.isKeyDown(MinecraftAccess.mc.getWindow(), var1.key.getValue());
      }

      public void configureRequest(RotationRequest var1) {
         var1.setValue(TEXT_30);
         var1.setValue2(0.0F);
         var1.setEnabled8(false);
         var1.setEnabled2(true);
         var1.setEnabled3(false);
         var1.setEnabled4(false);
         var1.setEnabled5(false);
         var1.setEnabled6(false);
         var1.setEnabled7(false);
      }

      public Player findTargetInSight(double var1) {
         if (MinecraftAccess.mc.level != null && !(var1 <= 0.0)) {
            Vec3 var3 = MinecraftAccess.mc.player.getEyePosition(1.0F);
            Vec3 var4 = MinecraftAccess.mc.player.getViewVector(1.0F);
            Vec3 var5 = var3.add(var4.scale(var1));
            BlockHitResult var6 = MinecraftAccess.mc
               .level
               .clip(new ClipContext(var3, var5, Block.COLLIDER, Fluid.NONE, MinecraftAccess.mc.player));
            AABB var7 = MinecraftAccess.mc.player.getBoundingBox().expandTowards(var4.scale(var1)).inflate(1.0, 1.0, 1.0);
            EntityHitResult var8 = ProjectileUtil.getEntityHitResult(
               MinecraftAccess.mc.player,
               var3,
               var5,
               var7,
               var1x -> var1x instanceof Player var2 && this.isValidTargetPlayer(MinecraftAccess.mc.player, var2),
               var1 * var1
            );
            if (var8 == null) {
               return null;
            }

            if (var6.getType() != Type.MISS) {
               double var9 = var3.distanceToSqr(var8.getLocation());
               double var11 = var3.distanceToSqr(var6.getLocation());
               if (var11 < var9) {
                  return null;
               }
            }

            return var8.getEntity() instanceof Player var13 ? var13 : null;
         } else {
            return null;
         }
      }

      public void reset() {
         this.restoreSprint();
         this.uUID = null;
         this.resetAttack();
         this.time = 0L;
         this.time2 = 0L;
         this.enabled = false;
         this.time3 = 0L;
         this.reset25();
      }

      public boolean hasActiveTimer(long var1) {
         if (this.time <= var1) {
            this.time = 0L;
            this.uUID = null;
            if (this.time3 <= var1) {
               this.time3 = 0L;
            }
         }

         return this.time > var1 || this.time3 > var1;
      }

      public void handleComboAssist(RotationRequest var1) {
         if (PvPHelper.this.comboassist.getValue() && MinecraftAccess.mc.player != null) {
            long var2 = System.currentTimeMillis();
            if (this.updateWindWait(MinecraftAccess.mc.player, var2)) {
               this.configureRequest(var1);
            } else if (this.canAttack(MinecraftAccess.mc.player, var2)) {
               this.resetRequest2(var1);
            } else {
               if (this.isTimerActive(var2) || this.shouldFarstop(MinecraftAccess.mc.player, var2)) {
                  this.resetRequest(var1);
               }
            }
         }
      }

      public double getInteractionRange(Player var1) {
         return var1.entityInteractionRange();
      }

      public boolean isInAttackRange(LocalPlayer var1, Player var2) {
         double var3 = this.getInteractionRange(var1);
         double var5 = this.getInteractionRange(var2);
         Vec3 var7 = this.flatten(var1.getDeltaMovement());
         Vec3 var8 = this.flatten(var2.getDeltaMovement());
         Vec3 var9 = var1.position().subtract(var2.position());
         double var10 = this.projectDistance(var7, var8, var9);
         double var12 = TEXT_17 + Math.min(TEXT_18, var10 * TEXT_19);
         double var14 = this.distanceToBox(var1.getEyePosition(), var2.getBoundingBox());
         double var16 = this.distanceToBox(var2.getEyePosition(), var1.getBoundingBox());
         Vec3 var18 = var1.getEyePosition().add(var7.scale(TEXT_20));
         AABB var19 = var1.getBoundingBox().move(var7.scale(TEXT_21));
         Vec3 var20 = var2.getEyePosition().add(var8.scale(TEXT_22));
         AABB var21 = var2.getBoundingBox().move(var8.scale(TEXT_23));
         double var22 = this.distanceToBox(var18, var21);
         double var24 = this.distanceToBox(var20, var19);
         if (var14 > var3) {
            return false;
         } else if (var24 <= var5 + var12) {
            return true;
         } else if (var16 <= var5 + TEXT_24) {
            return true;
         } else {
            return var22 >= var3 - TEXT_25 ? true : var14 >= var3 - Math.max(TEXT_26, TEXT_27 + var12 * TEXT_28);
         }
      }

      public void resetRequest2(RotationRequest var1) {
         var1.setValue(1.0F);
         var1.setValue2(0.0F);
         var1.setEnabled8(true);
         var1.setEnabled2(false);
         var1.setEnabled3(false);
         var1.setEnabled4(false);
         var1.setEnabled5(false);
         var1.setEnabled6(false);
         var1.setEnabled7(MinecraftAccess.mc.options.keySprint.isDown());
      }

      public boolean canAttack(LocalPlayer var1, long var2) {
         if (this.time <= var2 && this.time3 <= var2 && this.uUID2 != null) {
            return Math.abs(Mth.wrapDegrees(var1.getYRot() - this.value)) > TEXT_16 ? false : this.shouldAttack(var1);
         } else {
            return false;
         }
      }

      public boolean canHit(LocalPlayer var1, Player var2) {
         return this.uUID2 != null && this.uUID2.equals(var2.getUUID()) ? var1.tickCount >= this.count : false;
      }

      public boolean shouldFarstop(LocalPlayer var1, long var2) {
         if (PvPHelper.this.farstop.getValue() && this.time <= var2 && this.time3 <= var2) {
            Player var4 = this.findTarget2(var1);
            return this.isValidTargetPlayer(var1, var4) && this.isInAttackRange(var1, var4);
         } else {
            return false;
         }
      }

      public boolean isTimerActive(long var1) {
         if (this.time2 <= var1) {
            this.time2 = 0L;
            return false;
         } else {
            return true;
         }
      }

      public boolean shouldAttack(LocalPlayer var1) {
         if (this.isTimerActive(System.currentTimeMillis())) {
            return false;
         } else if (this.updateWindWait(var1, System.currentTimeMillis())) {
            return false;
         } else {
            Player var2 = this.findTarget2(var1);
            if (PvPHelper.this.farstop.getValue() && this.isValidTargetPlayer(var1, var2) && this.isInAttackRange(var1, var2)) {
               return false;
            } else if (!this.isKeyDown(MinecraftAccess.mc.options.keyUp) || this.isKeyDown(MinecraftAccess.mc.options.keyDown)) {
               return false;
            } else if (var1.isShiftKeyDown() || var1.isUsingItem()) {
               return false;
            } else if (var1.isInWater() || var1.onClimbable() || var1.isSwimming()) {
               return false;
            } else {
               return !var1.isFallFlying() && !var1.isPassenger() && !var1.horizontalCollision
                  ? var1.isCreative() || var1.getFoodData().getFoodLevel() > 6
                  : false;
            }
         }
      }

      public boolean isAttackCharged(LocalPlayer var1) {
         return var1.getAttackStrengthScale(1.0F) >= 1.0F;
      }

      public Player findTarget(LocalPlayer var1) {
         Player var2 = this.getTargetPlayer();
         if (!this.isValidTargetPlayer(var1, var2)) {
            return null;
         }

         double var3 = this.getInteractionRange(var1);
         if (!this.isWithinReach(var1, var2, var3)) {
            return null;
         }

         if (!PvPHelper.this.raytracing.getValue()) {
            return var2;
         }

         Player var5 = this.findTargetInSight(var3);
         return var5 != null && var5.getUUID().equals(var2.getUUID()) ? var2 : null;
      }

      public void updateCombo() {
         if (!PvPHelper.this.comboassist.getValue()) {
            this.reset();
         } else if (!PvPHelper.this.isGameReady()) {
            this.reset();
         } else if (MinecraftAccess.mc.gui.screen() != null
            || MinecraftAccess.mc.player.isSpectator()
            || !MinecraftAccess.mc.player.isAlive()) {
            this.reset();
         } else if (!this.isCombatModuleActive() && !PvPHelper.this.isAnyActionActive()) {
            long var1 = System.currentTimeMillis();
            boolean var3 = this.updateWindWait(MinecraftAccess.mc.player, var1);
            if (this.hasActiveTimer(var1)) {
               if (!var3 && this.time3 > var1) {
                  this.time2 = Math.max(this.time3, var1 + TEXT_12);
               }
            } else if (!this.isTimerActive(var1)) {
               if (!MinecraftAccess.mc.player.isUsingItem()
                  && !this.isKeyDown(MinecraftAccess.mc.options.keyDown)
                  && !MinecraftAccess.mc.player.isShiftKeyDown()) {
                  Player var4 = this.findTarget(MinecraftAccess.mc.player);
                  if (!this.isValidTargetPlayer(MinecraftAccess.mc.player, var4)) {
                     this.updateAll();
                  } else if (!this.isAttackCharged(MinecraftAccess.mc.player)) {
                     this.updateAll();
                  } else {
                     if (!this.shouldAttack(MinecraftAccess.mc.player)) {
                        this.updateAll();
                        this.startAttack(MinecraftAccess.mc.player, var4, var1, false);
                     } else if (this.canHit(MinecraftAccess.mc.player, var4)) {
                        this.startAttack(MinecraftAccess.mc.player, var4, var1, true);
                     } else {
                        this.updateTarget(MinecraftAccess.mc.player, var4);
                     }
                  }
               } else {
                  this.updateAll();
               }
            }
         } else {
            this.updateAll();
         }
      }

      public boolean isCombatModuleActive() {
         ModuleManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
         return var1.getAura().isEnabled() || var1.getTriggerBot().isEnabled();
      }
   }

   private enum WindWaitPhase {
      IDLE,
      WAITING_WIND;
   }

   private final class ElytraSwapTracker {
      public PvPHelper.WeaponPhase weaponPhase = PvPHelper.WeaponPhase.IDLE;
      public LivingEntity entity;
      public int count3 = -1;
      public int count4;
      public long time5;
      public boolean enabled3;
      public static final float TEXT_31 = 1000.0F;

      public void resetWeapon(boolean var1) {
         if (var1 && this.isWeaponSwapping() && PvPHelper.this.isGameReady() && this.count3 != -1) {
            PvPHelper.this.selectSlot(this.count3);
         }

         this.weaponPhase = PvPHelper.WeaponPhase.IDLE;
         this.entity = null;
         this.count3 = -1;
         this.count4 = 0;
         this.enabled3 = false;
      }

      public void startWeaponPhase(LivingEntity var1) {
         if (PvPHelper.this.isGameReady()
            && PvPHelper.this.automace.getValue()
            && this.weaponPhase == PvPHelper.WeaponPhase.IDLE
            && PvPHelper.this.isValidTarget2(var1)
            && PvPHelper.this.findMaceSlot() != -1) {
            this.count3 = PvPHelper.this.getSelectedSlot();
            this.entity = var1;
            this.count4 = Math.max(20, PvPHelper.this.predsvapNagrudnika.getValue().intValue() + 12);
            this.weaponPhase = this.shouldBreakShield(var1) && PvPHelper.this.countItems() != -1
               ? PvPHelper.WeaponPhase.PREPARED_AXE
               : PvPHelper.WeaponPhase.PREPARED_MACE;
         }
      }

      public void tickWeapon() {
         if (this.isWeaponSwapping()) {
            if (!PvPHelper.this.isGameReady()) {
               this.resetWeapon(false);
            } else if (!this.isWeaponPrepared()) {
               this.completePhase();
            } else {
               if (--this.count4 <= 0 || !PvPHelper.this.isValidTarget2(this.entity) || MinecraftAccess.mc.player.onGround()) {
                  this.completePhase();
               }
            }
         }
      }

      public void completePhase() {
         if (this.count3 != -1 && PvPHelper.this.isGameReady() && PvPHelper.this.getSelectedSlot() != this.count3) {
            PvPHelper.this.selectSlot(this.count3);
         }

         this.resetWeapon(false);
      }

      public ElytraSwapTracker() {
      }

      public boolean attack(LivingEntity var1, int var2, int var3) {
         try {
            if (PvPHelper.this.getSelectedSlot() != var2) {
               PvPHelper.this.selectSlot(var2);
            }

            this.enabled3 = true;

            try {
               MinecraftAccess.mc.gameMode.attack(MinecraftAccess.mc.player, var1);
               MinecraftAccess.mc.player.swing(InteractionHand.MAIN_HAND);
            } finally {
               this.enabled3 = false;
            }

            if (PvPHelper.this.isGameReady() && PvPHelper.this.isValidTarget2(var1)) {
               if (PvPHelper.this.getSelectedSlot() != var3) {
                  PvPHelper.this.selectSlot(var3);
               }

               this.weaponPhase = PvPHelper.WeaponPhase.ATTACK_ARMED;
               return true;
            } else {
               this.completePhase();
               return false;
            }
         } catch (RuntimeException var8) {
            this.enabled3 = false;
            this.completePhase();
            throw var8;
         }
      }

      public void handleArmedAttack() {
         if (this.weaponPhase == PvPHelper.WeaponPhase.ATTACK_ARMED) {
            this.completePhase();
         }
      }

      public void updateIfNeeded() {
         if (this.isWeaponPrepared()) {
            this.completePhase();
         }
      }

      public boolean isHoldingShield(LivingEntity var1) {
         return PvPHelper.this.isValidTarget2(var1) && (var1.getMainHandItem().is(Items.SHIELD) || var1.getOffhandItem().is(Items.SHIELD));
      }

      public boolean isWeaponPrepared() {
         return this.weaponPhase == PvPHelper.WeaponPhase.PREPARED_AXE || this.weaponPhase == PvPHelper.WeaponPhase.PREPARED_MACE;
      }

      public void tryAttack(LivingEntity var1) {
         if (PvPHelper.this.isGameReady() && !PvPHelper.this.isAnySubActive() && PvPHelper.this.isValidTarget2(var1)) {
            if (PvPHelper.this.onlyAura.getValue()) {
               Aura var2 = PvPHelper.this.getAura();
               if (var2 == null || var2.getEntity() != var1) {
                  return;
               }
            }

            if (this.isWeaponPrepared() && this.entity != var1) {
               this.completePhase();
            } else {
               long var8 = System.currentTimeMillis();
               long var4 = (long)(PvPHelper.this.delay.getValue() * TEXT_31);
               if (this.isWeaponPrepared() || var8 - this.time5 >= var4) {
                  int var6 = PvPHelper.this.findMaceSlot();
                  if (var6 != -1) {
                     if (this.shouldBreakShield(var1)) {
                        int var7 = PvPHelper.this.countItems();
                        if (var7 != -1) {
                           if (this.count3 == -1) {
                              this.count3 = PvPHelper.this.getSelectedSlot();
                           }

                           if (this.attack(var1, var7, var6)) {
                              this.entity = null;
                              this.count4 = 0;
                              this.time5 = var8;
                           }
                        }
                     } else {
                        if (this.count3 == -1) {
                           this.count3 = PvPHelper.this.getSelectedSlot();
                        }

                        if (PvPHelper.this.getSelectedSlot() != var6) {
                           PvPHelper.this.selectSlot(var6);
                        }

                        this.entity = null;
                        this.count4 = 0;
                        this.weaponPhase = PvPHelper.WeaponPhase.ATTACK_ARMED;
                        this.time5 = var8;
                     }
                  }
               }
            }
         }
      }

      public boolean shouldBreakShield(LivingEntity var1) {
         return this.isHoldingShield(var1) && (PvPHelper.this.force.getValue() || var1.isBlocking() && var1.getUseItem().is(Items.SHIELD));
      }

      public boolean isWeaponSwapping() {
         return this.weaponPhase != PvPHelper.WeaponPhase.IDLE;
      }

      public boolean getEnabled3() {
         return this.enabled3;
      }
   }

   private enum ChestSwapPhase {
      IDLE,
      EQUIP_CHESTPLATE,
      WAIT_CHESTPLATE,
      WAIT_GLIDING_STOP;
   }

   private enum WeaponPhase {
      IDLE,
      PREPARED_AXE,
      PREPARED_MACE,
      ATTACK_ARMED;
   }

   private final class PvpHelperTimer {
      public PvPHelper.ElytraSwapPhase elytraSwapPhase = PvPHelper.ElytraSwapPhase.IDLE;
      public int count5 = -1;
      public int count6 = -1;
      public int count7 = -1;
      public int count8;
      public int count9;
      public int count10;
      public boolean enabled4;
      public boolean enabled5;

      public void handleElytra(boolean var1) {
         if (var1 && PvPHelper.this.isGameReady()) {
            if (this.enabled5) {
               if (MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                  PvPHelper.this.startElytra();
               } else {
                  int var2 = InventorySlots.findItemSlot(Items.ELYTRA);
                  if (var2 != -1 && PvPHelper.this.tryUseItem(var2) && MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     PvPHelper.this.startElytra();
                  }
               }
            }

            if (this.count5 != -1 && PvPHelper.this.getSelectedSlot() != this.count5) {
               PvPHelper.this.selectSlot(this.count5);
            }
         }

         this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.IDLE;
         this.count5 = -1;
         this.count6 = -1;
         this.count7 = -1;
         this.count8 = 0;
         this.count9 = 0;
         this.count10 = 0;
         this.enabled4 = false;
         this.enabled5 = false;
      }

      public void startResumeFlight() {
         this.count7 = -1;
         this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.RESUME_FLIGHT;
         this.count8 = 1;
         this.count9 = 8;
         this.count10 = 0;
      }

      public void equipElytra() {
         if (MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.startResumeFlight();
         } else {
            int var1 = InventorySlots.findItemSlot(Items.ELYTRA);
            if (var1 != -1) {
               if (PvPHelper.this.tryUseItem(var1)) {
                  if (MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     this.startResumeFlight();
                  } else {
                     this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.CONFIRM_ELYTRA;
                  }
               }
            }
         }
      }

      public boolean isSwapping() {
         return this.elytraSwapPhase != PvPHelper.ElytraSwapPhase.IDLE;
      }

      public void handleElytra() {
         if (!MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.startChestSwap2();
         } else {
            if (this.count7 < 0) {
               this.count7 = ItemActionUtil.findItemSlot();
            }

            if (this.count7 == -1) {
               this.enabled5 = false;
               this.updateChestSwap();
            } else {
               if (PvPHelper.this.tryUseItem(this.count7)) {
                  this.count7 = -1;
                  this.startChestSwap2();
               }
            }
         }
      }

      public void performAttack() {
         if (PvPHelper.this.isGameReady() && !PvPHelper.this.isAnyActionActive()) {
            int var1 = PvPHelper.this.getItemSlot();
            if (var1 != -1) {
               this.count5 = PvPHelper.this.getSelectedSlot();
               this.count6 = var1;
               if (this.isSpearElytra()) {
                  int var2 = ItemActionUtil.findItemSlot();
                  if (var2 != -1) {
                     this.count7 = var2;
                     this.enabled5 = true;
                     this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.EQUIP_CHESTPLATE;
                     return;
                  }
               }

               this.updateChestSwap();
            }
         }
      }

      public PvpHelperTimer() {
      }

      public void updateChestSwap() {
         if (!PvPHelper.this.isGameReady()) {
            this.handleElytra(false);
         } else {
            if (this.count6 < 0
               || this.count6 > 8
               || !PvPHelper.this.itemSet3.contains(MinecraftAccess.mc.player.getInventory().getItem(this.count6).getItem())) {
               this.count6 = PvPHelper.this.getItemSlot();
            }

            if (this.count6 == -1) {
               this.nextElytraPhase();
            } else {
               if (PvPHelper.this.getSelectedSlot() != this.count6) {
                  PvPHelper.this.selectSlot(this.count6);
               }

               this.elytraSwapPhase = this.enabled5 ? PvPHelper.ElytraSwapPhase.EQUIP_ELYTRA : PvPHelper.ElytraSwapPhase.WAIT_SLOT_RESTORE;
               this.count8 = 1;
               this.enabled4 = true;

               try {
                  MinecraftAccess.mc.startAttack();
               } finally {
                  this.enabled4 = false;
               }

               if (this.enabled5) {
                  this.equipElytra();
               }
            }
         }
      }

      public void nextElytraPhase() {
         if (this.enabled5) {
            this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.EQUIP_ELYTRA;
         } else {
            this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.WAIT_SLOT_RESTORE;
            this.count8 = 0;
         }
      }

      public void swapElytra() {
         if (this.count8 <= 0 || --this.count8 <= 0) {
            if (MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
               this.count7 = ItemActionUtil.findItemSlot();
               this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.EQUIP_CHESTPLATE;
            } else {
               this.updateChestSwap();
            }
         }
      }

      public void equipElytra2() {
         if (MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.startResumeFlight();
         } else {
            this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.EQUIP_ELYTRA;
         }
      }

      public void restoreSlot() {
         if (this.count5 != -1 && PvPHelper.this.isGameReady() && PvPHelper.this.getSelectedSlot() != this.count5) {
            PvPHelper.this.selectSlot(this.count5);
         }

         this.handleElytra(false);
      }

      public void startChestSwap2() {
         this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.WAIT_CHESTPLATE;
         this.count8 = 1;
      }

      public boolean isSpearElytra() {
         return PvPHelper.this.spearelytra.getValue()
            && MinecraftAccess.mc.player.isFallFlying()
            && MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      public void tickElytraSwap() {
         if (this.isSwapping()) {
            if (!PvPHelper.this.isGameReady()) {
               this.handleElytra(false);
            } else {
               switch (this.elytraSwapPhase) {
                  case IDLE:
                  default:
                     break;
                  case EQUIP_CHESTPLATE:
                     this.handleElytra();
                     break;
                  case WAIT_CHESTPLATE:
                     this.swapElytra();
                     break;
                  case EQUIP_ELYTRA:
                     this.equipElytra();
                     break;
                  case CONFIRM_ELYTRA:
                     this.equipElytra2();
                     break;
                  case RESUME_FLIGHT:
                     this.startEquipElytra();
                     break;
                  case WAIT_SLOT_RESTORE:
                     this.tickCooldown();
               }
            }
         }
      }

      public void startRestore() {
         this.enabled5 = false;
         this.count9 = 0;
         this.count10 = 0;
         this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.WAIT_SLOT_RESTORE;
         this.count8 = 1;
      }

      public boolean getEnabled4() {
         return this.enabled4;
      }

      public void tickCooldown() {
         if (this.count8 <= 0 || --this.count8 <= 0) {
            this.restoreSlot();
         }
      }

      public void startEquipElytra() {
         if (!MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.count10 = 0;
            this.elytraSwapPhase = PvPHelper.ElytraSwapPhase.EQUIP_ELYTRA;
         } else if (MinecraftAccess.mc.player.onGround()) {
            this.startRestore();
         } else if (this.count8 > 0) {
            this.count8--;
         } else {
            if (MinecraftAccess.mc.player.isFallFlying()) {
               this.count10++;
            } else {
               this.count10 = 0;
               PvPHelper.this.startElytra();
            }

            if (this.count9 > 0) {
               this.count9--;
            }

            if (this.count10 >= 2 || this.count9 <= 0) {
               this.startRestore();
            }
         }
      }
   }

   private final class ArrowRecoveryTracker {
      public final Set<Integer> integerSet = new HashSet<>();
      public static final double TEXT_32 = 128.0;
      public static final double TEXT_33 = 0.99;
      public static final double TEXT_34 = -0.05;
      public static final double TEXT_35 = 0.5;
      public static final double TEXT_36 = 0.25;

      public BlockPos traceArrow(Arrow var1) {
         Vec3 var2 = var1.position();
         Vec3 var3 = var1.getDeltaMovement();

         for (int var4 = 0; var4 < 160; var4++) {
            Vec3 var5 = var2.add(var3);
            BlockHitResult var6 = MinecraftAccess.mc.level.clip(new ClipContext(var2, var5, Block.COLLIDER, Fluid.NONE, var1));
            if (var6.getType() == Type.BLOCK) {
               return this.findPlacementPos(var6);
            }

            var2 = var5;
            var3 = var3.scale(TEXT_33).add(0.0, TEXT_34, 0.0);
         }

         return null;
      }

      public void useOnBlock(BlockPos var1) {
         Vec3 var2 = Vec3.atCenterOf(var1).add(0.0, TEXT_36, 0.0);
         BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
         MinecraftAccess.mc.gameMode.useItemOn(MinecraftAccess.mc.player, InteractionHand.MAIN_HAND, var3);
      }

      public void updateInstacart() {
         if (!PvPHelper.this.instacart.getValue() || !PvPHelper.this.isGameReady()) {
            this.clear();
         } else if (!PvPHelper.this.isAnyActionActive()) {
            this.integerSet.removeIf(var0 -> MinecraftAccess.mc.level.getEntity(var0) == null);

            for (Arrow var2 : MinecraftAccess.mc
               .level
               .getEntitiesOfClass(
                  Arrow.class,
                  MinecraftAccess.mc.player.getBoundingBox().inflate(TEXT_32),
                  var0 -> var0.getOwner() == MinecraftAccess.mc.player
               )) {
               if (!this.integerSet.contains(var2.getId())) {
                  if (var2.tickCount > 10) {
                     this.integerSet.add(var2.getId());
                  } else {
                     BlockPos var3 = this.traceArrow(var2);
                     if (var3 != null && this.isInInteractionRange(var3)) {
                        int var4 = PvPHelper.this.findItemSlot(Items.RAIL);
                        int var5 = PvPHelper.this.findItemSlot(Items.TNT_MINECART);
                        if (var4 != -1 && var5 != -1) {
                           this.integerSet.add(var2.getId());
                           this.placeWithRestore(var3, var4, var5);
                           break;
                        }
                     }
                  }
               }
            }
         }
      }

      public void placeWithRestore(BlockPos var1, int var2, int var3) {
         int var4 = PvPHelper.this.getSelectedSlot();

         try {
            PvPHelper.this.selectSlot(var2);
            this.placeBlock(var1);
            PvPHelper.this.selectSlot(var3);
            this.useOnBlock(var1);
         } finally {
            if (PvPHelper.this.isGameReady() && PvPHelper.this.getSelectedSlot() != var4) {
               PvPHelper.this.selectSlot(var4);
            }
         }
      }

      public boolean canPlaceAt(BlockPos var1) {
         BlockState var2 = MinecraftAccess.mc.level.getBlockState(var1);
         BlockState var3 = MinecraftAccess.mc.level.getBlockState(var1.below());
         return var2.canBeReplaced() && var3.isFaceSturdy(MinecraftAccess.mc.level, var1.below(), Direction.UP);
      }

      public ArrowRecoveryTracker() {
      }

      public void clear() {
         this.integerSet.clear();
      }

      public BlockPos findPlacementPos(BlockHitResult var1) {
         BlockPos var2 = var1.getBlockPos();
         BlockPos var3 = var1.getDirection() == Direction.UP ? var2.above() : var2;

         for (int var4 = 2; var4 >= -4; var4--) {
            BlockPos var5 = var3.offset(0, var4, 0);
            if (this.canPlaceAt(var5)) {
               return var5;
            }
         }

         return null;
      }

      public boolean isInInteractionRange(BlockPos var1) {
         return MinecraftAccess.mc.player.isWithinBlockInteractionRange(var1.below(), 0.0)
            && MinecraftAccess.mc.player.isWithinBlockInteractionRange(var1, 0.0);
      }

      public void placeBlock(BlockPos var1) {
         BlockPos var2 = var1.below();
         Vec3 var3 = Vec3.atCenterOf(var2).add(0.0, TEXT_35, 0.0);
         BlockHitResult var4 = new BlockHitResult(var3, Direction.UP, var2, false);
         MinecraftAccess.mc.gameMode.useItemOn(MinecraftAccess.mc.player, InteractionHand.MAIN_HAND, var4);
      }
   }

   private final class PvpHelperContext {
      public final MotionPredictor motionPredictor = new MotionPredictor();
      public final MovementSnapshot movementSnapshot = new MovementSnapshot();
      public final TrajectorySimulator trajectorySimulator = new TrajectorySimulator();
      public final LinearRotationSmoother linearRotationSmoother = new LinearRotationSmoother();
      public Player player;
      public LocalPlayer player2;
      public ClientLevel level;
      public boolean enabled6;
      public int count11;
      public int count12 = -1;
      public volatile boolean enabled7;
      public static final double TEXT_37 = 256.0;
      public static final double TEXT_38 = 50.0;
      public static final double TEXT_39 = 6.0;
      public static final double TEXT_40 = 4.0;
      public static final double TEXT_41 = 0.91F;
      public static final double TEXT_42 = 0.98F;
      public static final double TEXT_43 = 0.3;

      public InteractionHand getInteractionHand() {
         if (MinecraftAccess.mc.player.getOffhandItem().is(Items.WIND_CHARGE)
            && !MinecraftAccess.mc.player.getCooldowns().isOnCooldown(MinecraftAccess.mc.player.getOffhandItem())) {
            return InteractionHand.OFF_HAND;
         }

         int var1 = PvPHelper.this.findItemSlot(Items.WIND_CHARGE);
         return var1 != -1
               && !MinecraftAccess.mc.player.getCooldowns().isOnCooldown(MinecraftAccess.mc.player.getInventory().getItem(var1))
            ? InteractionHand.MAIN_HAND
            : null;
      }

      public void updateAntimace() {
         this.resetOnWorldChange();
         Player var1 = null;
         double var2 = PvPHelper.this.antimaceRange.getValue() * PvPHelper.this.antimaceRange.getValue();

         for (Player var5 : MinecraftAccess.mc.level.players()) {
            if (this.isAttackableTarget(var5)) {
               double var6 = MinecraftAccess.mc.player.distanceToSqr(var5);
               if (var6 < var2 || var6 == var2 && (var1 == null || var5.getId() < var1.getId())) {
                  var1 = var5;
                  var2 = var6;
               }
            }
         }

         if (var1 != this.player) {
            this.motionPredictor.reset();
         }

         this.player = var1;
         if (this.player != null) {
            this.getMotionState();
         }
      }

      public MotionPredictor.MotionState getMotionState() {
         Vec3 var1 = this.player.getPositionCodec().getBase();
         if (var1.distanceToSqr(this.player.position()) > TEXT_37) {
            var1 = this.player.position();
         }

         return this.motionPredictor
            .update(
               this.player.getId(),
               MinecraftAccess.mc.player.tickCount,
               var1,
               this.player.getKnownMovement(),
               this.player.getInterpolation().yRot(),
               this.player.getInterpolation().xRot()
            );
      }

      public boolean isActive() {
         return this.enabled6 || this.count12 >= 0;
      }

      public void tick7() {
         if (PvPHelper.this.isGameReady()
            && MinecraftAccess.mc.getConnection() != null
            && !PvPHelper.this.isAnyActionActive()
            && !MinecraftAccess.mc.player.isSpectator()
            && !MinecraftAccess.mc.player.isUsingItem()) {
            this.updateAntimace();
            if (this.player != null && this.getInteractionHand() != null) {
               TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
               RotationManager var2 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
               if (var2.getActiveRotation() == null) {
                  var2.getOffset4().set(MinecraftAccess.mc.player.getYRot(), MinecraftAccess.mc.player.getXRot());
                  var2.getOffset5().set(MinecraftAccess.mc.player.getYRot(), MinecraftAccess.mc.player.getXRot());
               }

               this.linearRotationSmoother.setTarget(MinecraftAccess.mc.player.getYRot(), MinecraftAccess.mc.player.getXRot());
               if (var1.requestRotation(this.linearRotationSmoother, 6, 20)) {
                  this.enabled6 = true;
                  this.count11 = MinecraftAccess.mc.player.tickCount;
               }
            }
         }
      }

      public void handlePacket(PacketEvent var1) {
         if (PvPHelper.this.isGameReady() && PvPHelper.this.antimace.getValue() != -1) {
            this.resetOnWorldChange();
            if (var1.packet() instanceof ServerboundMovePlayerPacket var2) {
               Vec3 var4 = this.movementSnapshot.createFrame().position();
               this.movementSnapshot.update(new Vec3(var2.getX(var4.x), var2.getY(var4.y), var2.getZ(var4.z)), var2.isOnGround());
            } else if (var1.packet() instanceof ServerboundClientTickEndPacket) {
               this.movementSnapshot.reset();
            }
         }
      }

      public boolean isAttackableTarget(Player var1) {
         return var1 != MinecraftAccess.mc.player
            && var1.isAlive()
            && !var1.isRemoved()
            && !var1.isSpectator()
            && var1.level() == MinecraftAccess.mc.level
            && PvPHelper.this.pvPTimingConstants.isValidTargetPlayer(MinecraftAccess.mc.player, var1);
      }

      public void onAimTargetUpdate(AimTargetEvent.AimTargetUpdateEvent var1) {
         if (this.enabled6) {
            if (PvPHelper.this.isGameReady()
               && this.level == MinecraftAccess.mc.level
               && this.player2 == MinecraftAccess.mc.player
               && MinecraftAccess.mc.getConnection() != null
               && !this.enabled7
               && !MinecraftAccess.mc.player.isPassenger()
               && MinecraftAccess.mc.gui.screen() == null
               && !MinecraftAccess.mc.player.isSpectator()
               && !MinecraftAccess.mc.player.isUsingItem()) {
               if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation() != this.linearRotationSmoother) {
                  this.reset20();
               } else {
                  this.updateAntimace();
                  InteractionHand var2 = this.getInteractionHand();
                  if (this.player != null && var2 != null) {
                     MotionPredictor.MotionState var3 = this.getMotionState();
                     double var4 = var3.age() + Math.clamp(PingMeasurer.count / TEXT_38, 0.0, TEXT_39);
                     MobEffectInstance var6 = this.player.getEffect(MobEffects.LEVITATION);
                     boolean var7 = this.player.isFallFlying()
                        && MinecraftAccess.mc
                           .level
                           .getEntitiesOfClass(FireworkRocketEntity.class, this.player.getBoundingBox().inflate(TEXT_40), Entity::isAlive)
                           .stream()
                           .anyMatch(var1x -> ((FireworkRocketEntityMixin_2)var1x).dimasik$getAttachedEntity() == this.player);
                     AimRaycaster.AimMovementState var8 = new AimRaycaster.AimMovementState(
                        this.player.onGround(),
                        this.player.isFallFlying(),
                        this.player.getAbilities().flying,
                        this.player.isInWater() || this.player.isInLava(),
                        this.player.onClimbable(),
                        this.player.hasEffect(MobEffects.SLOW_FALLING),
                        var6 == null ? -1 : var6.getAmplifier(),
                        var7,
                        this.player.isNoGravity() ? 0.0 : this.player.getGravity(),
                        TEXT_41,
                        TEXT_42,
                        this.player.maxUpStep(),
                        this.player.getInterpolation().yRot(),
                        this.player.getInterpolation().xRot()
                     );
                     AABB var9 = this.player.getBoundingBox().move(var3.position().subtract(this.player.position()));
                     List var10 = AimRaycaster.collectPositions(
                        var9,
                        var3,
                        var8,
                        40 + (int)Math.ceil(var4) + 1,
                        (var1x, var2x) -> Entity.collideBoundingBox(this.player, var2x, var1x, MinecraftAccess.mc.level, List.of()),
                        PlayerBoxTracker::isBoxBlocked
                     );
                     MovementSnapshot.MovementFrame var11 = this.movementSnapshot.createFrame();
                     Vec3 var12 = var11.inherited();
                     Vec3 var13 = var11.position().add(0.0, MinecraftAccess.mc.player.getEyeHeight(), 0.0);
                     TrajectorySimulator.TrajectoryRequest var14 = this.trajectorySimulator.solve(var13, var12, var10, var4, this::getRayDistance);
                     if (var14 == null) {
                        this.reset20();
                     } else {
                        int var15 = PvPHelper.this.getSelectedSlot();
                        float var16 = MinecraftAccess.mc.player.getYRot();
                        float var17 = MinecraftAccess.mc.player.getXRot();
                        this.linearRotationSmoother.setTarget(var14.yaw(), var14.pitch());

                        try {
                           if (var2 == InteractionHand.MAIN_HAND) {
                              PvPHelper.this.selectSlot(PvPHelper.this.findItemSlot(Items.WIND_CHARGE));
                           }

                           MinecraftAccess.mc.player.setYRot(var14.yaw());
                           MinecraftAccess.mc.player.setXRot(var14.pitch());
                           if (MinecraftAccess.mc.gameMode.useItem(MinecraftAccess.mc.player, var2).consumesAction()) {
                              MinecraftAccess.mc.player.swing(var2);
                           }
                        } finally {
                           MinecraftAccess.mc.player.setYRot(var16);
                           MinecraftAccess.mc.player.setXRot(var17);
                           PvPHelper.this.selectSlot(var15);
                           this.enabled6 = false;
                           this.count12 = MinecraftAccess.mc.player.tickCount + 2;
                        }
                     }
                  } else {
                     this.reset20();
                  }
               }
            } else {
               this.reset20();
            }
         }
      }

      public void reset20() {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.linearRotationSmoother);
         DimasikClient.getDimasikClient().getSystemRegistry().getManager().clearRotation(this.linearRotationSmoother);
         this.enabled6 = false;
         this.count12 = -1;
         this.player = null;
         this.player2 = null;
         this.level = null;
         this.motionPredictor.reset();
      }

      public void resetOnWorldChange() {
         if (this.enabled7) {
            this.reset20();
            this.enabled7 = false;
         }

         if (this.level != MinecraftAccess.mc.level || this.player2 != MinecraftAccess.mc.player) {
            this.reset20();
            this.level = MinecraftAccess.mc.level;
            this.player2 = MinecraftAccess.mc.player;
            this.movementSnapshot.set(MinecraftAccess.mc.player.position(), MinecraftAccess.mc.player.onGround());
         }
      }

      public double getRayDistance(Vec3 var1, Vec3 var2) {
         BlockHitResult var3 = MinecraftAccess.mc
            .level
            .clipIncludingBorder(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, MinecraftAccess.mc.player));
         double var4 = var3.getType() == Type.MISS ? Double.POSITIVE_INFINITY : var1.distanceTo(var3.getLocation());

         for (Entity var7 : MinecraftAccess.mc
            .level
            .getEntities(
               MinecraftAccess.mc.player,
               new AABB(var1, var2).inflate(1.0),
               var1x -> var1x != this.player
                  && var1x.isPickable()
                  && !var1x.isSpectator()
                  && !(var1x instanceof AbstractWindCharge)
                  && !var1x.is(EntityTypes.END_CRYSTAL)
            )) {
            AABB var8 = var7.getBoundingBox().inflate(TEXT_43);
            if (var8.contains(var1)) {
               return 0.0;
            }

            Optional var9 = var8.clip(var1, var2);
            if (var9.isPresent()) {
               var4 = Math.min(var4, var1.distanceTo((Vec3)var9.get()));
            }
         }

         return var4;
      }

      public void tick3() {
         if (PvPHelper.this.isGameReady() && PvPHelper.this.antimace.getValue() != -1) {
            if (!this.enabled6 || MinecraftAccess.mc.gui.screen() == null && MinecraftAccess.mc.player.tickCount - this.count11 <= 4) {
               if (this.count12 >= 0 && MinecraftAccess.mc.player.tickCount >= this.count12) {
                  DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation(this.linearRotationSmoother);
                  this.count12 = -1;
               }

               this.updateAntimace();
            } else {
               this.reset20();
            }
         } else {
            this.reset20();
         }
      }

      public PvpHelperContext() {
      }
   }

   private final class ChestplateState {
      public PvPHelper.ChestSwapPhase chestSwapPhase = PvPHelper.ChestSwapPhase.IDLE;
      public LivingEntity entity2;
      public int count13 = -1;
      public int count14;
      public int count15;
      public int count16;
      public int count17;
      public boolean enabled8;
      public boolean enabled9;
      public boolean enabled10;
      public int count18 = -1;
      public Vec3 position3 = Vec3.ZERO;
      public Vec3 position4 = Vec3.ZERO;
      public Vec3 position5 = Vec3.ZERO;
      public Vec3 position6 = Vec3.ZERO;
      public float value3;
      public float value4;
      public float value5;
      public float value6;
      public float value7;
      public float value8;
      public float value9;
      public float value10;
      public boolean enabled11;
      public static final float TEXT_44 = 96.0F;
      public static final double TEXT_45 = 1.25;
      public static final double TEXT_46 = 0.75;
      public static final double TEXT_47 = 0.55;
      public static final double TEXT_48 = 0.45;
      public static final double TEXT_49 = 0.65;
      public static final double TEXT_50 = 0.35;
      public static final float TEXT_51 = 0.55F;
      public static final float TEXT_52 = 0.45F;
      public static final float TEXT_53 = 0.55F;
      public static final float TEXT_54 = 0.45F;
      public static final float TEXT_55 = 0.65F;
      public static final float TEXT_56 = 0.35F;
      public static final float TEXT_57 = 0.65F;
      public static final float TEXT_58 = 0.35F;
      public static final double TEXT_59 = 3.0;
      public static final double TEXT_60 = 0.82;
      public static final float TEXT_61 = 0.8F;
      public static final float TEXT_62 = 0.8F;
      public static final double TEXT_63 = -0.08;
      public static final double TEXT_64 = 0.91;
      public static final double TEXT_65 = 0.98;
      public static final double TEXT_66 = 0.91;
      public static final double TEXT_67 = 0.91;
      public static final double TEXT_68 = 0.91;
      public static final double TEXT_69 = -0.08;
      public static final double TEXT_70 = 0.91;
      public static final double TEXT_71 = 0.98;
      public static final double TEXT_72 = 0.91;
      public static final double amount3 = Math.PI;
      public static final double TEXT_73 = 180.0;
      public static final double TEXT_74 = 0.4;
      public static final double TEXT_75 = -0.08;
      public static final double TEXT_76 = 0.06;
      public static final double TEXT_77 = -0.1;
      public static final double TEXT_78 = 0.04;
      public static final double TEXT_79 = 3.2;
      public static final double TEXT_80 = 0.1;
      public static final double TEXT_81 = 0.1;
      public static final double TEXT_82 = 0.99;
      public static final double TEXT_83 = 0.98;
      public static final double TEXT_84 = 0.99;
      public static final float TEXT_85 = 360.0F;
      public static final float TEXT_86 = 180.0F;
      public static final float TEXT_87 = 360.0F;
      public static final float TEXT_88 = -180.0F;
      public static final float TEXT_89 = 360.0F;
      public static final float TEXT_90 = -90.0F;
      public static final float TEXT_91 = 90.0F;

      public boolean shouldInstacart() {
         return this.isChestSwapping() && !this.enabled10;
      }

      public float wrapAngle(float var1) {
         float var2 = var1 % TEXT_85;
         if (var2 >= TEXT_86) {
            var2 -= TEXT_87;
         }

         if (var2 < TEXT_88) {
            var2 += TEXT_89;
         }

         return var2;
      }

      public boolean isValidTarget(LivingEntity var1) {
         if (!PvPHelper.this.onlyAura.getValue()) {
            return true;
         }

         Aura var2 = PvPHelper.this.getAura();
         return var2 != null && var2.getEntity() == var1;
      }

      public void tick() {
         if (this.enabled9) {
            this.attackTarget();
         } else {
            this.resetChestSwap2();
         }
      }

      public void resetChestSwap() {
         PvPHelper.this.elytraSwapTracker.updateIfNeeded();
         this.chestSwapPhase = PvPHelper.ChestSwapPhase.IDLE;
         this.entity2 = null;
         this.count13 = -1;
         this.count14 = 0;
         this.count15 = 0;
         this.count16 = 0;
         this.count17 = 0;
         this.enabled8 = false;
         this.enabled9 = false;
         this.enabled10 = false;
         this.resetState();
      }

      public void tickElytra() {
         if (this.count17 > 0) {
            this.count17--;
         }

         if (!this.isChestSwapping()) {
            this.tickAttack();
         } else if (PvPHelper.this.isGameReady() && PvPHelper.this.isValidTarget2(this.entity2)) {
            if (--this.count16 <= 0 && !this.enabled8) {
               if (this.canUseMace()) {
                  this.tick();
               } else {
                  this.resetChestSwap();
               }
            } else {
               switch (this.chestSwapPhase) {
                  case IDLE:
                  default:
                     break;
                  case EQUIP_CHESTPLATE:
                     this.update();
                     break;
                  case WAIT_CHESTPLATE:
                     this.tickChestSwap();
                     break;
                  case WAIT_GLIDING_STOP:
                     this.startChestSwap();
               }
            }
         } else {
            this.resetChestSwap();
         }
      }

      public void prepareWeapon(LivingEntity var1, boolean var2) {
         int var3 = ItemActionUtil.findItemSlot();
         if (var3 != -1) {
            if (!var2) {
               PvPHelper.this.elytraSwapTracker.startWeaponPhase(var1);
            }

            this.entity2 = var1;
            this.count13 = var3;
            this.count14 = 0;
            this.count15 = 0;
            this.count16 = 100;
            this.enabled8 = false;
            this.enabled9 = var2;
            this.chestSwapPhase = PvPHelper.ChestSwapPhase.EQUIP_CHESTPLATE;
         }
      }

      public Vec3 applyFriction(Vec3 var1) {
         return var1.add(0.0, TEXT_63, 0.0).multiply(TEXT_64, TEXT_65, TEXT_66);
      }

      public void tickChestSwap() {
         if (this.count14 > 0) {
            this.count14--;
         } else if (!MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.stopElytra();
         } else {
            this.count13 = ItemActionUtil.findItemSlot();
            this.count16 = 20;
            this.chestSwapPhase = PvPHelper.ChestSwapPhase.EQUIP_CHESTPLATE;
         }
      }

      public float clampAngle(float var1) {
         return Math.max(TEXT_90, Math.min(TEXT_91, var1));
      }

      public boolean isChestSwapping() {
         return this.chestSwapPhase != PvPHelper.ChestSwapPhase.IDLE;
      }

      public void resetChestSwap2() {
         this.chestSwapPhase = PvPHelper.ChestSwapPhase.IDLE;
         this.entity2 = null;
         this.count13 = -1;
         this.count14 = 0;
         this.count15 = 0;
         this.count16 = 0;
         this.count17 = 2;
         this.enabled8 = false;
         this.enabled9 = false;
         this.resetState();
      }

      public boolean canUseMace() {
         return PvPHelper.this.isGameReady()
            && !MinecraftAccess.mc.player.isFallFlying()
            && !MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      public void resetState() {
         this.count18 = -1;
         this.position3 = Vec3.ZERO;
         this.position4 = Vec3.ZERO;
         this.position5 = Vec3.ZERO;
         this.position6 = Vec3.ZERO;
         this.value3 = 0.0F;
         this.value4 = 0.0F;
         this.value5 = 0.0F;
         this.value6 = 0.0F;
         this.value7 = 0.0F;
         this.value8 = 0.0F;
         this.value9 = 0.0F;
         this.value10 = 0.0F;
         this.enabled11 = false;
      }

      public void onAttack2(AttackEntityEvent var1) {
         if (!this.enabled10 && var1.getEntity() instanceof LivingEntity var2) {
            if (this.isChestSwapping()) {
               if (this.entity2 == var2) {
                  if (this.canUseMace()) {
                     this.resetChestSwap2();
                  } else {
                     var1.setEnabled(true);
                  }
               }
            } else if (this.shouldCancel(var1, var2)) {
               var1.setEnabled(true);
               this.prepareWeapon(var2, true);
            }
         }
      }

      public Vec3 predictPosition(LivingEntity var1, Vec3 var2, float var3, float var4) {
         Vec3 var5 = var1.calculateViewVector(var4, var3);
         double var6 = Math.hypot(var5.x, var5.z);
         double var8 = Math.hypot(var2.x, var2.z);
         double var10 = var5.length();
         double var12 = var4 * amount3 / TEXT_73;
         double var14 = Math.cos(var12);
         var14 = var14 * var14 * Math.min(1.0, var10 / TEXT_74);
         Vec3 var16 = var2.add(0.0, TEXT_75 + var14 * TEXT_76, 0.0);
         if (var16.y < 0.0 && var6 > 0.0) {
            double var17 = var16.y * TEXT_77 * var14;
            var16 = var16.add(var5.x / var6 * var17, var17, var5.z / var6 * var17);
         }

         if (var12 < 0.0 && var6 > 0.0) {
            double var20 = var8 * -Math.sin(var12) * TEXT_78;
            var16 = var16.add(-var5.x / var6 * var20, var20 * TEXT_79, -var5.z / var6 * var20);
         }

         if (var6 > 0.0) {
            var16 = var16.add((var5.x / var6 * var8 - var16.x) * TEXT_80, 0.0, (var5.z / var6 * var8 - var16.z) * TEXT_81);
         }

         return var16.multiply(TEXT_82, TEXT_83, TEXT_84);
      }

      public void tickAttack() {
         if (PvPHelper.this.isGameReady() && this.count17 <= 0) {
            Aura var1 = PvPHelper.this.getAura();
            LivingEntity var2 = var1 == null ? null : var1.findTarget(TEXT_44);
            if (PvPHelper.this.isValidTarget2(var2) && this.canAttack(var2)) {
               this.trackTargetMotion(var2);
               if (this.enabled11) {
                  int var3 = this.predictHit(var2, 80);
                  int var4 = PvPHelper.this.predsvapNagrudnika.getValue().intValue();
                  if (var3 >= 1 && var3 <= var4) {
                     this.prepareWeapon(var2, false);
                  }
               }
            } else {
               if (!MinecraftAccess.mc.player.isFallFlying()
                  || !MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                  this.resetState();
               }
            }
         } else {
            this.resetState();
         }
      }

      public void attackTarget() {
         LivingEntity var1 = this.entity2;
         if (PvPHelper.this.isGameReady() && PvPHelper.this.isValidTarget2(var1) && this.canUseMace()) {
            this.enabled10 = true;

            try {
               MinecraftAccess.mc.gameMode.attack(MinecraftAccess.mc.player, var1);
            } finally {
               this.enabled10 = false;
               this.resetChestSwap2();
            }
         } else {
            this.resetChestSwap();
         }
      }

      public boolean canAttack(LivingEntity var1) {
         return PvPHelper.this.automace.getValue()
            && PvPHelper.this.useChest.getValue()
            && MinecraftAccess.mc.gui.screen() == null
            && this.count17 == 0
            && !PvPHelper.this.elytraSwapTracker.isWeaponSwapping()
            && !PvPHelper.this.pvpHelperTimer.isSwapping()
            && !PvPHelper.this.pvpHelperWindTracker.isWindWaiting()
            && PvPHelper.this.isValidTarget2(var1)
            && PvPHelper.this.findMaceSlot() != -1
            && ItemActionUtil.findItemSlot() != -1
            && !MinecraftAccess.mc.player.onGround()
            && MinecraftAccess.mc.player.isFallFlying()
            && MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      public void trackTargetMotion(LivingEntity var1) {
         Vec3 var2 = MinecraftAccess.mc.player.getDeltaMovement();
         Vec3 var3 = var1.getDeltaMovement();
         if (this.count18 != var1.getId()) {
            this.count18 = var1.getId();
            this.position3 = var2;
            this.position4 = var3;
            this.value3 = MinecraftAccess.mc.player.getYRot();
            this.value4 = MinecraftAccess.mc.player.getXRot();
            this.value5 = var1.getYRot();
            this.value6 = var1.getXRot();
            this.position5 = Vec3.ZERO;
            this.position6 = Vec3.ZERO;
            this.value7 = 0.0F;
            this.value8 = 0.0F;
            this.value9 = 0.0F;
            this.value10 = 0.0F;
            this.enabled11 = false;
         } else {
            float var4 = MinecraftAccess.mc.player.getYRot();
            float var5 = MinecraftAccess.mc.player.getXRot();
            float var6 = var1.getYRot();
            float var7 = var1.getXRot();
            Vec3 var8 = this.predictMotion(MinecraftAccess.mc.player, this.position3, this.value3, this.value4);
            Vec3 var9 = this.predictMotion(var1, this.position4, this.value5, this.value6);
            Vec3 var10 = this.clampVector(var2.subtract(var8), TEXT_45);
            Vec3 var11 = this.clampVector(var3.subtract(var9), TEXT_46);
            this.position5 = this.position5.scale(TEXT_47).add(var10.scale(TEXT_48));
            this.position6 = this.position6.scale(TEXT_49).add(var11.scale(TEXT_50));
            this.value7 = this.value7 * TEXT_51 + this.wrapAngle(var4 - this.value3) * TEXT_52;
            this.value8 = this.value8 * TEXT_53 + (var5 - this.value4) * TEXT_54;
            this.value9 = this.value9 * TEXT_55 + this.wrapAngle(var6 - this.value5) * TEXT_56;
            this.value10 = this.value10 * TEXT_57 + (var7 - this.value6) * TEXT_58;
            this.position3 = var2;
            this.position4 = var3;
            this.value3 = var4;
            this.value4 = var5;
            this.value5 = var6;
            this.value6 = var7;
            this.enabled11 = true;
         }
      }

      public void stopElytra() {
         MinecraftAccess.mc.player.stopFallFlying();
         this.count14 = 0;
         this.count16 = 12;
         this.chestSwapPhase = PvPHelper.ChestSwapPhase.WAIT_GLIDING_STOP;
      }

      public ChestplateState() {
      }

      public void update() {
         if (!this.enabled8 && !MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.stopElytra();
         } else {
            if (this.count13 < 0) {
               this.count13 = ItemActionUtil.findItemSlot();
            }

            if (this.count13 != -1 && this.count15 < 4) {
               this.enabled8 = true;
               if (PvPHelper.this.tryUseItem(this.count13)) {
                  this.enabled8 = false;
                  this.count15++;
                  if (!MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     this.stopElytra();
                  } else {
                     this.count16 = 8;
                     this.count14 = 0;
                     this.chestSwapPhase = PvPHelper.ChestSwapPhase.WAIT_CHESTPLATE;
                  }
               }
            } else {
               this.resetChestSwap();
            }
         }
      }

      public Vec3 clampVector(Vec3 var1, double var2) {
         double var4 = var1.lengthSqr();
         double var6 = var2 * var2;
         return !(var4 <= var6) && var4 != 0.0 ? var1.scale(var2 / Math.sqrt(var4)) : var1;
      }

      public int predictHit(LivingEntity var1, int var2) {
         Vec3 var3 = MinecraftAccess.mc.player.position();
         Vec3 var4 = var1.position();
         Vec3 var5 = MinecraftAccess.mc.player.getDeltaMovement();
         Vec3 var6 = var1.getDeltaMovement();
         Vec3 var7 = this.position5;
         Vec3 var8 = this.position6;
         float var9 = var1.getYRot();
         float var10 = var1.getXRot();
         float var11 = this.value9;
         float var12 = this.value10;
         double var13 = var3.distanceTo(var4);

         for (int var15 = 1; var15 <= var2; var15++) {
            var9 = this.wrapAngle(var9 + var11);
            var10 = this.clampAngle(var10 + var12);
            if (var15 == 1) {
               float var16 = this.wrapAngle(MinecraftAccess.mc.player.getYRot() + this.value7);
               float var17 = this.clampAngle(MinecraftAccess.mc.player.getXRot() + this.value8);
               var5 = this.predictPosition(MinecraftAccess.mc.player, var5, var16, var17).add(var7);
            } else {
               var5 = this.applyFriction(var5);
            }

            var6 = this.predictMotion(var1, var6, var9, var10).add(var8);
            var3 = var3.add(var5);
            var4 = var4.add(var6);
            double var18 = var3.distanceTo(var4);
            if (var18 <= TEXT_59 && var18 < var13) {
               return var15;
            }

            var13 = var18;
            var7 = Vec3.ZERO;
            var8 = var8.scale(TEXT_60);
            var11 *= TEXT_61;
            var12 *= TEXT_62;
         }

         return -1;
      }

      public Vec3 predictMotion(LivingEntity var1, Vec3 var2, float var3, float var4) {
         if (var1.isFallFlying()) {
            return this.predictPosition(var1, var2, var3, var4);
         } else {
            return var1.onGround() ? new Vec3(var2.x * TEXT_67, 0.0, var2.z * TEXT_68) : var2.add(0.0, TEXT_69, 0.0).multiply(TEXT_70, TEXT_71, TEXT_72);
         }
      }

      public boolean shouldCancel(AttackEntityEvent var1, LivingEntity var2) {
         return PvPHelper.this.isGameReady() && !var1.getEnabled() && var1.getPlayer() == MinecraftAccess.mc.player && this.canAttack(var2) && this.isValidTarget(var2);
      }

      public void startChestSwap() {
         if (MinecraftAccess.mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.count13 = ItemActionUtil.findItemSlot();
            this.count16 = 20;
            this.chestSwapPhase = PvPHelper.ChestSwapPhase.EQUIP_CHESTPLATE;
         } else if (MinecraftAccess.mc.player.isFallFlying()) {
            MinecraftAccess.mc.player.stopFallFlying();
         } else {
            this.tick();
         }
      }
   }

   private final class PvpHelperWindTracker {
      public PvPHelper.WindWaitPhase windWaitPhase = PvPHelper.WindWaitPhase.IDLE;
      public int count19 = -1;
      public int count20;
      public float value11;
      public float value12;

      public PvpHelperWindTracker() {
      }

      public void finishWindWait(boolean var1) {
         if (var1 && this.isWindWaiting() && PvPHelper.this.isGameReady() && this.count19 != -1 && PvPHelper.this.getSelectedSlot() != this.count19) {
            PvPHelper.this.selectSlot(this.count19);
         }

         PvPHelper.this.setAuraEnabled(false);
         this.windWaitPhase = PvPHelper.WindWaitPhase.IDLE;
         this.count19 = -1;
         this.count20 = 0;
         this.value11 = 0.0F;
         this.value12 = 0.0F;
      }

      public void useWindCharge() {
         if (this.isWindWaiting()) {
            PvPHelper.this.setAuraEnabled(true);
            if (!PvPHelper.this.isGameReady()) {
               this.finishWindWait(false);
            } else if (this.count20 > 0) {
               this.count20--;
            } else {
               int var1 = PvPHelper.this.findItemSlot(Items.WIND_CHARGE);
               if (var1 == -1) {
                  this.finishElytraSwap();
               } else {
                  float var2 = MinecraftAccess.mc.player.getYRot();
                  float var3 = MinecraftAccess.mc.player.getXRot();

                  try {
                     MinecraftAccess.mc.player.setYRot(this.value11);
                     MinecraftAccess.mc.player.setXRot(this.value12);
                     PvPHelper.this.selectSlot(var1);
                     PvPHelper.this.useItem();
                  } finally {
                     MinecraftAccess.mc.player.setYRot(var2);
                     MinecraftAccess.mc.player.setXRot(var3);
                     this.finishElytraSwap();
                  }
               }
            }
         }
      }

      public void finishElytraSwap() {
         if (this.count19 != -1 && PvPHelper.this.isGameReady() && PvPHelper.this.getSelectedSlot() != this.count19) {
            PvPHelper.this.selectSlot(this.count19);
         }

         this.finishWindWait(false);
      }

      public void startPearlSwap() {
         if (PvPHelper.this.isGameReady() && !PvPHelper.this.isAnyActionActive()) {
            int var1 = PvPHelper.this.findItemSlot(Items.ENDER_PEARL);
            int var2 = PvPHelper.this.findItemSlot(Items.WIND_CHARGE);
            if (var1 != -1 && var2 != -1) {
               this.count19 = PvPHelper.this.getSelectedSlot();
               this.value11 = MinecraftAccess.mc.player.getYRot();
               this.value12 = MinecraftAccess.mc.player.getXRot();
               this.windWaitPhase = PvPHelper.WindWaitPhase.WAITING_WIND;
               this.count20 = 3;
               PvPHelper.this.setAuraEnabled(true);
               PvPHelper.this.selectSlot(var1);
               MinecraftAccess.mc.options.keyJump.setDown(true);

               try {
                  PvPHelper.this.useItem();
               } finally {
                  MinecraftAccess.mc.options.keyJump.setDown(false);
               }
            }
         }
      }

      public boolean isWindWaiting() {
         return this.windWaitPhase != PvPHelper.WindWaitPhase.IDLE;
      }
   }

   private enum ElytraSwapPhase {
      IDLE,
      EQUIP_CHESTPLATE,
      WAIT_CHESTPLATE,
      EQUIP_ELYTRA,
      CONFIRM_ELYTRA,
      RESUME_FLIGHT,
      WAIT_SLOT_RESTORE;
   }
}
