package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ClientManagerRegistry;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.SilentHotbar;
import dev.dimasik.client.system.BlockPlacementScanner;
import dev.dimasik.client.system.BlockFaceTarget;
import dev.dimasik.client.system.AimRaycaster;
import dev.dimasik.client.system.BlockPlacementHelper;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PlacementTickTracker;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PlacementHelper;
import dev.dimasik.client.system.AnchorPlacementFinder;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.Rotation;
import dev.dimasik.client.system.MotionPredictor;
import dev.dimasik.client.system.MouseSensitivityModel;
import dev.dimasik.mixin.FireworkRocketEntityMixin_2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class AutoWebTrap extends Module {
   private static final double TEXT_5 = 4.5;
   private static final int TEXT_6 = 20;
   private static final double TEXT_7 = 0.25;
   private final CheckboxSetting obkhodMatrix;
   private final AutoWebTrap.WebTrapRotation webTrapRotation;
   private final SilentHotbar silentHotbar;
   private final PlacementTickTracker placementTickTracker;
   private final PlacementHelper placementHelper;
   private final Map<BlockPos, Integer> map;
   private final Map<BlockPos, Integer> map2;
   private final List<BlockPos> blockPosList;
   private ClientLevel level;
   private Player player;
   private BlockFaceTarget blockFaceTarget;
   private BlockPos blockPos;
   private int count;
   private int count2;
   private int count3;
   private double amount;
   private Vec3 position;
   private final Map<BlockPos, Integer> map3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<AimTargetEvent> eventListener2;
   private final EventListener<AimTargetEvent.AimTargetUpdateEvent> eventListener3;
   private static final String AUTOWEBTRAP = "AutoWebTrap";
   private static final String LOVIT_TARGET_PAUTINU = "Ловит цель в паутину и передаёт её CrystalAura";
   private static final String OBKHOD_MATRIX = "Обход Matrix";
   private static final double TEXT_8 = 2.0;
   private static final double TEXT_9 = 4.5;
   private static final double TEXT_10 = 4.0;
   private static final double TEXT_11 = 0.91F;
   private static final double TEXT_12 = 0.98F;
   private static final double TEXT_13 = 3.0;
   private static final double TEXT_14 = 0.25;
   private static final double TEXT_15 = 3.0;
   private static final double amount2 = Double.MAX_VALUE;
   private static final double TEXT_16 = 3.0;
   private static final double TEXT_17 = 0.25;
   private static final double TEXT_18 = 0.75;
   private static final double TEXT_19 = 2.0;
   private static final double TEXT_20 = 0.5;
   private static final double TEXT_21 = 0.02;
   private static final double amount3 = 1.0E-10;
   private static final double TEXT_22 = 4.5;
   private static final double TEXT_23 = 4.5;
   private static final double TEXT_24 = 0.5;
   private static final double TEXT_25 = 0.15;
   private static final double TEXT_26 = 0.05;
   private static final double TEXT_27 = 4.5;
   private static final double TEXT_28 = 4.5;
   private static final double TEXT_29 = 256.0;
   private static final double amount4 = Double.MAX_VALUE;
   private static final double TEXT_30 = 64.0;
   private static final double TEXT_31 = 2.0;
   private static final double TEXT_32 = 4.5;

   @Override
   public void onEnable() {
      this.reset();
   }

   private PlacementHelper.PlacementPrediction predictPlacement() {
      Vec3 var1 = getPredictedPosition(this.player);
      MotionPredictor.MotionState var2 = this.placementHelper.updateSample(this.player.getId(), mc.player.tickCount, var1, this.player.getKnownMovement());
      this.position = var1;
      MobEffectInstance var3 = this.player.getEffect(MobEffects.LEVITATION);
      boolean var4 = this.player.isFallFlying()
         && mc.level
            .getEntitiesOfClass(FireworkRocketEntity.class, this.player.getBoundingBox().inflate(TEXT_10), Entity::isAlive)
            .stream()
            .anyMatch(var1x -> ((FireworkRocketEntityMixin_2)var1x).dimasik$getAttachedEntity() == this.player);
      AimRaycaster.AimMovementState var5 = new AimRaycaster.AimMovementState(
         this.player.onGround(),
         this.player.isFallFlying(),
         this.player.getAbilities().flying,
         this.player.isInWater() || this.player.isInLava(),
         this.player.onClimbable(),
         this.player.hasEffect(MobEffects.SLOW_FALLING),
         var3 == null ? -1 : var3.getAmplifier(),
         var4,
         this.player.isNoGravity() ? 0.0 : this.player.getGravity(),
         TEXT_11,
         TEXT_12,
         this.player.maxUpStep(),
         this.player.getInterpolation().yRot(),
         this.player.getInterpolation().xRot()
      );
      return PlacementHelper.predictPlacement(
         getTrapBox(this.player),
         var2,
         var5,
         this.amount,
         this.obkhodMatrix.getValue(),
         (var1x, var2x) -> Entity.collideBoundingBox(this.player, var2x, var1x, mc.level, List.of()),
         var1x -> BlockPlacementScanner.scanArea2(var1x, this::isCobweb)
      );
   }

   private void reset18() {
      this.count2 = -1;
      this.silentHotbar.reset();
      this.blockFaceTarget = null;
      this.blockPos = null;
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.webTrapRotation);
      DimasikClient.getDimasikClient().getSystemRegistry().getManager().clearRotation(this.webTrapRotation);
   }

   private int findCobwebSlot() {
      if (mc.player == null) {
         return -1;
      }

      for (int var1 = 0; var1 < 9; var1++) {
         if (mc.player.getInventory().getItem(var1).is(Items.COBWEB)) {
            return var1;
         }
      }

      return -1;
   }

   private List<BlockPos> findPlacements(PlacementHelper.PlacementPrediction var1, int var2) {
      double var3 = var1.readyAt(1);
      double var5 = var1.readyAt(var2) + TEXT_15;
      ArrayList var7 = new ArrayList();

      for (BlockPos var9 : BlockPlacementScanner.scan(var1.boxes(), var3, var5)) {
         if (this.canPlaceWeb(var9)) {
            BlockPlacementScanner.RayInterval var10 = BlockPlacementScanner.findRayInterval(var1.boxes(), var9, var3, var5);
            if (var10 != null) {
               var7.add(new AutoWebTrap.WebTrapTarget(var9, var10.enter()));
            }
         }
      }

      var7.sort(Comparator.comparingDouble(AutoWebTrap.WebTrapTarget::arrival));
      HashMap var21 = new HashMap();
      List var22 = List.of();
      double var23 = amount2;
      int var12 = 0;

      for (AutoWebTrap.WebTrapTarget var14 : (Iterable<AutoWebTrap.WebTrapTarget>) (Iterable) var7) {
         if (var12++ >= 24) {
            break;
         }

         List var15 = BlockPlacementScanner.scanPlacements(var14.position(), var2, this::canPlaceWeb, var1x -> {
            if (!var21.containsKey(var1x)) {
               var21.put(var1x, BlockPlacementHelper.findPlacement(var1x, mc.player.getEyePosition(), TEXT_32, true));
            }

            return var21.get(var1x) != null;
         });
         if (!var15.isEmpty()) {
            double var16 = var1.readyAt(var15.size());
            BlockPlacementScanner.RayInterval var18 = BlockPlacementScanner.findRayInterval(var1.boxes(), var14.position(), var16, var16 + TEXT_16);
            if (var18 != null && !(var18.exit() - var18.enter() < TEXT_17)) {
               double var19 = var18.enter()
                  - var3
                  + (var15.size() - 1) * TEXT_18
                  - Math.min(TEXT_19, var18.exit() - var18.enter()) * TEXT_20
                  + mc.player.getEyePosition().distanceToSqr(Vec3.atCenterOf((Vec3i)var15.getFirst())) * TEXT_21;
               if (var19 < var23) {
                  var23 = var19;
                  var22 = var15;
               }
            }
         }
      }

      return var22;
   }

   private boolean hasTrapSpot(Player var1) {
      return BlockPlacementScanner.scanArea(getTrapBox(var1), this::isCobweb);
   }

   private boolean scorePlacement(PlacementHelper.PlacementPrediction var1) {
      int var2 = this.blockPosList.size();
      double var3 = 0.0;
      Integer var5 = this.map3.get(this.blockPosList.getFirst());
      if (var5 != null) {
         var2--;
         var3 = Math.max(0.0, this.amount - (mc.player.tickCount - var5)) + 1.0;
      }

      double var6 = var1.readyAt(var2) + var3;
      BlockPlacementScanner.RayInterval var8 = BlockPlacementScanner.findRayInterval(var1.boxes(), this.blockPosList.getLast(), var6, var6 + TEXT_13);
      return var8 != null && var8.exit() - var8.enter() >= TEXT_14;
   }

   private static Vec3 getPredictedPosition(Player var0) {
      Vec3 var1 = var0.getPositionCodec().getBase();
      return Double.isFinite(var1.lengthSqr()) && var1.distanceToSqr(var0.position()) <= TEXT_29 ? var1 : var0.position();
   }

   private boolean canPlaceWeb(Player var1) {
      return BlockPlacementScanner.scanArea2(getTrapBox(var1), this::isCobweb);
   }

   private static AABB getTrapBox(Player var0) {
      return PlacementHelper.moveBox(var0.getBoundingBox(), var0.position(), getPredictedPosition(var0));
   }

   private void update() {
      if (this.level != mc.level || mc.player != null && mc.player.tickCount < this.count3) {
         this.reset();
         this.level = mc.level;
      }

      if (mc.player != null && mc.level != null && mc.gameMode != null && !mc.player.isSpectator()) {
         this.count3 = mc.player.tickCount;
         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAimbot().canAim()) {
            int var1 = this.findCobwebSlot();
            if (!this.isValidTarget(this.player)) {
               this.reset();
               this.level = mc.level;
               if (var1 >= 0) {
                  this.player = this.findTarget();
               }
            }

            if (this.player != null) {
               this.map.values().removeIf(var0 -> var0 <= mc.player.tickCount);
               this.updatePlacements();
               boolean var2 = this.hasTrapSpot(this.player);
               this.placementTickTracker.track(this.player.getUUID(), mc.player.tickCount, var2, this.canPlaceWeb(this.player));
               if (var2 || this.placementTickTracker.isTracked2(this.player.getUUID()) || var1 < 0) {
                  this.blockPosList.clear();
                  this.reset18();
               } else if (this.map3.size() >= 6) {
                  this.reset18();
               } else if (mc.player.isUsingItem()) {
                  this.blockPosList.clear();
                  this.reset18();
               } else {
                  PlacementHelper.PlacementPrediction var3 = this.predictPlacement();

                  while (!this.blockPosList.isEmpty() && this.isCobweb(this.blockPosList.getFirst())) {
                     this.blockPosList.removeFirst();
                  }

                  if (this.blockPosList.size() == 1 && this.map3.containsKey(this.blockPosList.getFirst())) {
                     this.blockPosList.clear();
                  }

                  if (!this.blockPosList.isEmpty() && !this.scorePlacement(var3)) {
                     this.blockPosList.clear();
                  }

                  if (!this.blockPosList.isEmpty() && BlockPlacementHelper.hasPendingBlockState(this.blockPosList.getFirst())) {
                     List var4 = this.findPlacements(var3, 1);
                     if (var4.isEmpty()) {
                        this.reset18();
                        return;
                     }

                     this.blockPosList.clear();
                     this.blockPosList.addAll(var4);
                  }

                  if (this.blockPosList.isEmpty()) {
                     this.blockPosList.addAll(this.findPlacements(var3, 3));
                  }

                  if (this.blockPosList.isEmpty()) {
                     this.reset18();
                  } else {
                     BlockPos var5 = this.blockPosList.getFirst();
                     if (!var5.equals(this.blockPos)) {
                        this.blockPos = var5;
                        this.count = mc.player.tickCount;
                     } else if (mc.player.tickCount - this.count > 20) {
                        this.recordPlacement(var5);
                        this.reset18();
                        return;
                     }

                     if (!this.canPlaceWeb(var5)) {
                        this.blockPosList.clear();
                        this.reset18();
                     } else {
                        this.blockFaceTarget = BlockPlacementHelper.findPlacement(var5, mc.player.getEyePosition(), TEXT_9, true);
                        if (this.blockFaceTarget == null) {
                           this.blockPosList.clear();
                           this.reset18();
                        } else {
                           this.webTrapRotation.setPosition(this.blockFaceTarget.hitVec());
                           if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.webTrapRotation, 2, 35)) {
                              this.reset18();
                           } else {
                              this.silentHotbar.selectSlot(var1, this.obkhodMatrix.getValue());
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private void updatePlacements() {
      Iterator var1 = this.map3.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         BlockPos var3 = (BlockPos)var2.getKey();
         if (this.isCobweb(var3)) {
            double var6 = Math.clamp(mc.player.tickCount - (Integer)var2.getValue(), 1, 8);
            this.amount = this.amount + (var6 - this.amount) * (var6 > this.amount ? TEXT_24 : TEXT_25);
            this.map2.remove(var3);
            var1.remove();
         } else {
            int var4 = mc.player.tickCount - (Integer)var2.getValue();
            if (var4 > 20 || var4 >= 2 && !BlockPlacementHelper.hasPendingBlockState(var3)) {
               this.recordPlacement(var3);
               var1.remove();
            }
         }
      }
   }

   private boolean canPlaceWeb(BlockPos var1) {
      return mc.level != null
         && mc.player != null
         && !this.map.containsKey(var1)
         && !this.map3.containsKey(var1)
         && mc.level.getBlockState(var1).canBeReplaced()
         && !mc.player.getBoundingBox().inflate(TEXT_26).intersects(new AABB(var1))
         && AnchorPlacementFinder.distanceTo(mc.player.getEyePosition(), var1)
            <= BlockPlacementHelper.clampReachDistance(TEXT_27) * BlockPlacementHelper.clampReachDistance(TEXT_28);
   }

   private void reset() {
      this.reset18();
      this.player = null;
      this.map3.clear();
      this.placementHelper.resetSamples();
      this.position = null;
      this.amount = TEXT_31;
      this.placementTickTracker.reset();
      this.blockPosList.clear();
      this.map.clear();
      this.map2.clear();
   }

   public boolean canPlace() {
      return this.isEnabled()
         && this.isValidTarget(this.player)
         && this.getTargetPlayer() == null
         && (this.blockFaceTarget != null || !this.map3.isEmpty() || this.placementTickTracker.isTracked(this.player.getUUID()));
   }

   public Player getTargetPlayer() {
      return this.isEnabled() && this.isValidTarget(this.player) && this.placementTickTracker.isTracked2(this.player.getUUID()) && this.canPlaceWeb(this.player) ? this.player : null;
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private void onAimTarget3(AimTargetEvent var1) {
      this.count2 = -1;
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAimbot().canAim()) {
         if (this.blockFaceTarget != null && !this.blockPosList.isEmpty() && this.isValidTarget(this.player) && !mc.player.isUsingItem()) {
            if (!var1.getEnabled() && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation() == this.webTrapRotation) {
               if (this.findCobwebSlot() < 0) {
                  this.reset();
               } else if ((this.position == null || getPredictedPosition(this.player).distanceToSqr(this.position) > amount3) && !this.scorePlacement(this.predictPlacement())) {
                  this.blockPosList.clear();
                  this.reset18();
               } else {
                  Vec3 var2 = var1.getPosition().add(0.0, mc.player.getEyeHeight(), 0.0);
                  BlockFaceTarget var3 = BlockPlacementHelper.findPlacement(this.blockPosList.getFirst(), var2, TEXT_22, true);
                  if (var3 == null) {
                     this.blockPosList.clear();
                     this.reset18();
                  } else {
                     this.blockFaceTarget = var3;
                     this.webTrapRotation.setPosition(var3.hitVec());
                     this.count2 = mc.player.tickCount;
                  }
               }
            }
         }
      }
   }

   private boolean isValidTarget(Player var1) {
      if (mc.player != null
         && mc.level != null
         && var1 != null
         && var1 != mc.player
         && var1.level() == mc.level
         && var1.isAlive()
         && !var1.isRemoved()
         && !var1.isSpectator()
         && !var1.isCreative()
         && var1.tickCount >= 3
         && !(AnchorPlacementFinder.distanceToBox(mc.player.getEyePosition(), var1.getBoundingBox()) > TEXT_30)) {
         ClientManagerRegistry var2 = DimasikClient.getDimasikClient().getClientManagerRegistry();
         return !var2.getFriendList().isFriend(var1.getGameProfile().name()) && !var2.getManager().getAntiBot().playerList.contains(var1);
      } else {
         return false;
      }
   }

   private void recordPlacement(BlockPos var1) {
      int var2 = this.map2.merge(var1.immutable(), 1, Integer::sum);
      this.map.put(var1.immutable(), mc.player.tickCount + (var2 >= 3 ? 40 : 6));
      this.blockPosList.clear();
   }

   private boolean isCobweb(BlockPos var1) {
      return mc.level != null && mc.level.getBlockState(var1).is(Blocks.COBWEB) && !BlockPlacementHelper.hasPendingBlockState(var1);
   }

   public AutoWebTrap() {
      super(AUTOWEBTRAP, LOVIT_TARGET_PAUTINU, Category.COMBAT);
      this.obkhodMatrix = new CheckboxSetting(OBKHOD_MATRIX, false);
      this.webTrapRotation = new AutoWebTrap.WebTrapRotation();
      this.silentHotbar = new SilentHotbar();
      this.placementTickTracker = new PlacementTickTracker();
      this.placementHelper = new PlacementHelper();
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.blockPosList = new ArrayList<>();
      this.count2 = -1;
      this.count3 = -1;
      this.amount = TEXT_8;
      this.map3 = new HashMap<>();
      this.eventListener = new EventListener<PlayerTickEvent>() {
         public void onAimTarget(PlayerTickEvent var1) {
            AutoWebTrap.this.update();
         }

         @Override
         public int getDefaultPitch() {
            return 50;
         }
      };
      this.eventListener2 = new EventListener<AimTargetEvent>() {
         public void onAimTarget(AimTargetEvent var1) {
            AutoWebTrap.this.onAimTarget3(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -100;
         }
      };
      this.eventListener3 = this::handleAimUpdate;
      this.addSettings(this.obkhodMatrix);
   }

   private Player findTarget() {
      Player var1 = null;
      double var2 = amount4;

      for (Player var5 : mc.level.players()) {
         if (this.isValidTarget(var5)) {
            double var6 = mc.player.distanceToSqr(var5);
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private void handleAimUpdate(AimTargetEvent.AimTargetUpdateEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAimbot().canAim()) {
         if (this.blockFaceTarget != null && !this.blockPosList.isEmpty() && this.isValidTarget(this.player) && mc.gameMode != null && !mc.player.isUsingItem()) {
            if (this.count2 == mc.player.tickCount && !var1.getEnabled() && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation() == this.webTrapRotation) {
               this.count2 = -1;
               BlockPos var2 = this.blockPosList.getFirst();
               if (this.canPlaceWeb(var2)) {
                  int var3 = this.findCobwebSlot();
                  if (var3 < 0) {
                     this.reset();
                  } else if (this.silentHotbar.selectSlot(var3, this.obkhodMatrix.getValue())) {
                     BlockHitResult var4 = BlockPlacementHelper.raycastPlacement(this.blockFaceTarget, TEXT_23, var1);
                     if (var4 != null) {
                        if (!BlockPlacementHelper.canPlaceAt(var2, var4, mc.player.getMainHandItem())) {
                           this.blockPosList.clear();
                           this.reset18();
                        } else {
                           try {
                              if (mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var4) instanceof Success var6
                                 && var6.wasItemInteraction()
                                 && mc.level.getBlockState(var2).is(Blocks.COBWEB)) {
                                 this.map3.putIfAbsent(var2.immutable(), mc.player.tickCount);
                                 mc.player.swing(InteractionHand.MAIN_HAND);
                              } else {
                                 this.recordPlacement(var2);
                              }
                           } finally {
                              this.reset18();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static final class WebTrapRotation extends Rotation {
      public static final float value = 1.0E-6F;
      public static final float TEXT_1 = -180.0F;
      public static final float TEXT_2 = 180.0F;
      public static final float TEXT_3 = -90.0F;
      public static final float TEXT_4 = 90.0F;

      public WebTrapRotation() {
         super(null);
         this.setEnabled2(true);
      }

      @Override
      public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
         float var3 = Mth.wrapDegrees(var2.x - var1.x);
         float var4 = var2.y - var1.y;
         float var5 = MouseSensitivityModel.getSensitivity3();
         if (var5 > value) {
            var3 = Math.round(var3 / var5) * var5;
            var4 = Math.round(var4 / var5) * var5;
         }

         return new Vector2f(var1.x + Mth.clamp(var3, TEXT_1, TEXT_2), Mth.clamp(var1.y + var4, TEXT_3, TEXT_4));
      }
   }

   private record WebTrapTarget(BlockPos position, double arrival) {
   }
}
