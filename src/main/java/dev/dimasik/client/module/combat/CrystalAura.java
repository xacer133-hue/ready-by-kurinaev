package dev.dimasik.client.module.combat;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.SilentHotbar;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.AimRotationValidator;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.BlockFaceTarget;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.CrystalBreakEvent;
import dev.dimasik.client.system.CrystalPlacement;
import dev.dimasik.client.system.FriendList;
import dev.dimasik.client.system.PlayerBounds;
import dev.dimasik.client.system.CrystalTarget;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.BlockPlacementHelper;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.NumberType;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AnchorPlacementFinder;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.PlacementTarget;
import dev.dimasik.client.system.PlayerBoxTracker;
import dev.dimasik.mixin.MultiPlayerGameModeMixin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class CrystalAura extends Module {
   private static final int TEXT_110 = 6;
   private static final int TEXT_210 = 10;
   private static final int TEXT_310 = 40;
   private static final int TEXT_410 = 80;
   private static final long TEXT_5 = 300L;
   private static final long TEXT_6 = 140L;
   private static final long TEXT_7 = 160L;
   private static final int count = ColorHelper.packRgb(45, 125, 255);
   private static final int count2 = ColorHelper.packRgb(180, 70, 255);
   private static final int count3 = ColorHelper.packRgb(255, 55, 55);
   private final SliderSetting radiusTarget;
   private final SliderSetting rangeUstanovki;
   private final SliderSetting rangeVzryva;
   private final SliderSetting minDamageVragu;
   private final SliderSetting maxDamageSebe;
   private final SliderSetting delay;
   private final SliderSetting predictTikov;
   private final CheckboxSetting placeObsidian;
   private final CheckboxSetting obkhodMatrix;
   private final CheckboxSetting legitnyy;
   private final CheckboxSetting antiSuitsid;
   private final CheckboxSetting autoPodkop;
   private final CheckboxSetting renderPozitsii;
   private final CheckboxSetting logi;
   private final CheckboxSetting seyvitSelf;
   private final Stopwatch stopwatch;
   private final AimRotationValidator aimRotationValidator;
   private final SilentHotbar silentHotbar;
   private ClientLevel level;
   private int count4;
   private BlockPos blockPos;
   private float value;
   private int count5;
   private final Map<BlockPos, Integer> map;
   private final Map<BlockPos, Integer> map2;
   private final Map<BlockPos, Integer> map3;
   private final Map<BlockPos, Integer> map4;
   private BlockPos blockPos2;
   private int count6;
   private BlockPos blockPos3;
   private CrystalAura.CrystalPlacementCandidate crystalPlacementCandidate;
   private int count7;
   private final List<CrystalPlacement> crystalPlacementList;
   private BlockPos blockPos4;
   private float value2;
   private long time;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<AimTargetEvent> eventListener2;
   private final EventListener<AimTargetEvent.AimTargetUpdateEvent> eventListener3;
   private final EventListener<WorldRenderEvent> eventListener4;
   private final EventListener<CrystalBreakEvent> eventListener5;
   private static final String CRYSTALAURA = "CrystalAura";
   private static final String AVTOMATICHESKI_STAVIT_OBSIDIAN = "Автоматически ставит обсидиан/кристал в выгодных условиях";
   private static final String RADIUS_TARGET = "Радиус цели";
   private static final float TEXT_8 = 8.0F;
   private static final float TEXT_9 = 4.0F;
   private static final float TEXT_10 = 12.0F;
   private static final float TEXT_11 = 0.5F;
   private static final String RANGE_USTANOVKI = "Дальность установки";
   private static final float TEXT_12 = 4.5F;
   private static final float TEXT_13 = 3.0F;
   private static final float TEXT_14 = 6.0F;
   private static final float TEXT_15 = 0.1F;
   private static final String RANGE_VZRYVA = "Дальность взрыва";
   private static final float TEXT_16 = 3.0F;
   private static final float TEXT_17 = 6.0F;
   private static final float TEXT_18 = 0.1F;
   private static final String MIN_DAMAGE_VRAGU = "Мин. урон врагу";
   private static final float TEXT_19 = 6.0F;
   private static final float TEXT_20 = 20.0F;
   private static final float TEXT_21 = 0.5F;
   private static final String MAX_DAMAGE_SEBE = "Макс. урон себе";
   private static final float TEXT_22 = 8.0F;
   private static final float TEXT_23 = 20.0F;
   private static final float TEXT_24 = 0.5F;
   private static final String DELAY = "Задержка";
   private static final float TEXT_25 = 500.0F;
   private static final float TEXT_26 = 10.0F;
   private static final String PREDICT_TIKOV = "Предикт тиков";
   private static final float TEXT_27 = 4.0F;
   private static final String PLACE_OBSIDIAN = "Ставить обсидиан";
   private static final String OBKHOD_MATRIX = "Обход Matrix";
   private static final String LEGITNYY = "Легитный";
   private static final String ANTI_SUITSID = "Анти-суицид";
   private static final String AUTO_PODKOP = "Авто подкоп";
   private static final String RENDER_POZITSII = "Рендер позиции";
   private static final String LOGI = "Логи";
   private static final String SEYVIT_SELF = "Сейвить себя";
   private static final String ACTION_TIMEOUT = "action timeout";
   private static final float TEXT_28 = 8.0F;
   private static final float value3 = Float.MAX_VALUE;
   private static final float TEXT_29 = 300.0F;
   private static final float TEXT_30 = 0.4F;
   private static final float TEXT_31 = 0.6F;
   private static final float TEXT_32 = 0.39215687F;
   private static final long TEXT_33 = 140L;
   private static final long TEXT_34 = 140L;
   private static final float TEXT_35 = 160.0F;
   private static final float TEXT_36 = 0.55F;
   private static final float TEXT_37 = 0.45F;
   private static final float TEXT_38 = 0.45F;
   private static final float TEXT_39 = 0.4F;
   private static final float TEXT_40 = 0.5F;
   private static final double TEXT_41 = 0.5;
   private static final double TEXT_42 = 0.5;
   private static final double TEXT_43 = 0.5;
   private static final double TEXT_44 = 0.5;
   private static final float TEXT_45 = 0.05F;
   private static final double TEXT_46 = 0.1;
   private static final double TEXT_47 = 0.1;
   private static final double TEXT_48 = 0.1;
   private static final double amount = Double.MAX_VALUE;
   private static final double TEXT_49 = 1.5;
   private static final String CRYSTAL_GONE_OUT = "crystal is gone or out of range";
   private static final String ITEM_MISSING = "item missing";
   private static final float TEXT_50 = 8.0F;
   private static final String UNSAFE_CRYSTAL_OUT = "unsafe crystal or out of range";
   private static final String MINING_NO_LONGER = "mining no longer allowed";
   private static final String PLACEMENT_INVALIDATED = "placement invalidated";
   private static final float value4 = 1.0E-5F;
   private static final double TEXT_51 = 2.0;

   private List<Player> getTargets(float var1) {
      ArrayList<Player> var2 = new ArrayList<>();
      if (mc.level != null && mc.player != null) {
         FriendList var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList();

         for (Player var5 : mc.level.players()) {
            if (var5 != mc.player
               && var5.isAlive()
               && !var5.isSpectator()
               && !(AnchorPlacementFinder.distanceToBox(mc.player.getEyePosition(), var5.getBoundingBox()) > var1 * var1)
               && var3.isFriend(var5.getGameProfile().name())) {
               var2.add(var5);
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public boolean canWork() {
      return this.isEnabled() && this.blockPos != null;
   }

   private void renderPlacements(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (!this.renderPozitsii.getValue()) {
            this.crystalPlacementList.clear();
            this.blockPos4 = null;
         } else if (!this.crystalPlacementList.isEmpty() || this.blockPos4 != null) {
            VertexConsumer var2 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
            VertexConsumer var3 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType2);
            Vec3 var4 = var1.getPosition();
            long var5 = System.currentTimeMillis();
            Iterator var7 = this.crystalPlacementList.iterator();

            while (var7.hasNext()) {
               CrystalPlacement var8 = (CrystalPlacement)var7.next();
               float var9 = (float)(var5 - var8.createdAt()) / TEXT_29;
               if (var9 >= 1.0F) {
                  var7.remove();
               } else {
                  float var10 = TEXT_30 + TEXT_31 * var9;
                  float var11 = (1.0F - var9) * TEXT_32;
                  int var12 = var8.crystal() ? count2 : count;
                  int var13 = ColorHelper.withAlpha(var12, var11);
                  int var14 = ColorHelper.withAlpha(var12, var11);
                  AABB var15 = this.getExplosionBox(var8.pos(), var10);
                  BoxRenderer.renderBox(var1.getPoseStack(), var3, var4, var15.minX, var15.minY, var15.minZ, var15.maxX, var15.maxY, var15.maxZ, var14, true);
               }
            }

            this.renderMarker(var1, var2, var4, var5);
         }
      }
   }

   @Override
   public void onDisable() {
      this.reset();
      super.onDisable();
   }

   private int findHotbarSlot(Item var1) {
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

   private int findItemSlot(CrystalAura.CrystalPlacementCandidate var1) {
      return switch (var1.kind()) {
         case OBSIDIAN -> this.findHotbarSlot(Items.OBSIDIAN);
         case CRYSTAL -> this.findHotbarSlot(Items.END_CRYSTAL);
         case ATTACK -> this.legitnyy.getValue() ? this.findHotbarSlot(Items.END_CRYSTAL) : mc.player.getInventory().getSelectedSlot();
         case DIG -> {
            int var2 = InventorySlots.findBestTool(mc.level.getBlockState(var1.pos()));
            yield var2 >= 0 ? var2 : mc.player.getInventory().getSelectedSlot();
         }
      };
   }

   private boolean tryPlaceCrystal(BlockPos var1) {
      if (!this.map3.containsKey(var1) && AnchorPlacementFinder.canPlaceAnchor(var1)) {
         BlockFaceTarget var2 = BlockPlacementHelper.findPlacement(var1, mc.player.getEyePosition(), this.rangeUstanovki.getValue().floatValue());
         return this.validatePlacement(CrystalAura.CrystalAuraAction.CRYSTAL, var1, var2, null);
      } else {
         return false;
      }
   }

   private void renderMarker(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3, long var4) {
      if (this.blockPos4 != null) {
         long var6 = var4 - this.time;
         float var8;
         if (var6 <= TEXT_33) {
            var8 = 1.0F;
         } else {
            float var9 = (float)(var6 - TEXT_34) / TEXT_35;
            if (var9 >= 1.0F) {
               this.blockPos4 = null;
               return;
            }

            var8 = 1.0F - var9;
         }

         float var15 = TEXT_36 + TEXT_37 * this.value2;
         float var10 = (TEXT_38 + TEXT_39 * this.value2) * var8 * TEXT_40;
         int var11 = ColorHelper.withAlpha(count3, var10);
         int var12 = ColorHelper.withAlpha(count3, var10);
         AABB var13 = this.getExplosionBox(this.blockPos4, var15);
         VertexConsumer var14 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType2);
         BoxRenderer.renderBox(var1.getPoseStack(), var14, var3, var13.minX, var13.minY, var13.minZ, var13.maxX, var13.maxY, var13.maxZ, var12, true);
      }
   }

   private void syncHotbar() {
      this.silentHotbar.reset();
   }

   private boolean isBypassEnabled() {
      return this.obkhodMatrix.getValue();
   }

   private void onAimUpdate(AimTargetEvent.AimTargetUpdateEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAimbot().canAim()) {
         if (this.crystalPlacementCandidate != null && mc.player != null && mc.level != null && mc.gameMode != null && !mc.player.isUsingItem()) {
            AutoWebTrap var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoWebTrap();
            if (var2 != null && var2.canPlace()) {
               this.reset30();
            } else if (this.count7 == mc.player.tickCount && !var1.getEnabled() && this.aimRotationValidator.isOwner(this)) {
               this.count7 = -1;
               CrystalAura.CrystalPlacementCandidate var3 = this.crystalPlacementCandidate;
               int var4 = this.findItemSlot(var3);
               if (var4 < 0) {
                  this.logPlacement(ITEM_MISSING);
               } else if (this.silentHotbar.selectSlot(var4, this.isBypassEnabled())) {
                  if (var3.kind() == CrystalAura.CrystalAuraAction.ATTACK) {
                     Player var17 = var2 == null ? null : var2.getTargetPlayer();
                     List var18 = var17 != null ? List.of(var17) : this.collectTargets(this.radiusTarget.getValue());
                     EndCrystal var19 = var3.crystal();
                     if (AnchorPlacementFinder.clampToCrystal(var19, mc.player.getEyePosition(), this.rangeVzryva.getValue().floatValue()) != null
                        && AnchorPlacementFinder.isSafeCrystal(
                           var19, var18, this.maxDamageSebe.getValue(), this.minDamageVragu.getValue(), this.getHealthThreshold(), this.getTargets(this.radiusTarget.getValue() + TEXT_50)
                        )) {
                        this.crystalPlacementCandidate = null;

                        try {
                           mc.gameMode.attack(mc.player, var19);
                           mc.player.swing(InteractionHand.MAIN_HAND);
                           this.stopwatch.reset();
                        } finally {
                           if (!this.legitnyy.getValue()) {
                              this.silentHotbar.reset();
                           }
                        }
                     } else {
                        this.logPlacement(UNSAFE_CRYSTAL_OUT);
                     }
                  } else {
                     BlockHitResult var5 = BlockPlacementHelper.raycastPlacement(var3.hit(), this.rangeUstanovki.getValue().floatValue(), var1);
                     if (var5 != null) {
                        if (var3.kind() == CrystalAura.CrystalAuraAction.DIG) {
                           if (this.autoPodkop.getValue() && AnchorPlacementFinder.isValidAnchor(mc.level.getBlockState(var3.pos()))) {
                              this.crystalPlacementCandidate = null;
                              this.breakBlock(var3.pos(), var5);
                           } else {
                              this.logPlacement(MINING_NO_LONGER);
                           }
                        } else {
                           boolean var6 = var3.kind() == CrystalAura.CrystalAuraAction.CRYSTAL
                              ? !this.map3.containsKey(var3.pos()) && AnchorPlacementFinder.canPlaceAnchor(var3.pos())
                              : BlockPlacementHelper.canPlaceAt(var3.pos(), var5, mc.player.getMainHandItem()) && !AnchorPlacementFinder.isBlocked(var3.pos());
                           if (!var6) {
                              this.logPlacement(PLACEMENT_INVALIDATED);
                           } else {
                              this.crystalPlacementCandidate = null;

                              try {
                                 InteractionResult var7 = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var5);
                                 if (this.logi.getValue()) {
                                    this.log(
                                       var3.kind()
                                          + var3.pos().toShortString()
                                          + var5.getBlockPos().toShortString()
                                          + var5.getDirection()
                                          + var5.getLocation().subtract(Vec3.atLowerCornerOf(var5.getBlockPos()))
                                          + var1.getValue()
                                          + var1.getValue2()
                                          + var7
                                    );
                                 }

                                 boolean var8 = var7 instanceof Success var9
                                    && var9.wasItemInteraction()
                                    && (var3.kind() == CrystalAura.CrystalAuraAction.CRYSTAL || mc.level.getBlockState(var3.pos()).is(Blocks.OBSIDIAN));
                                 if (var8) {
                                    mc.player.swing(InteractionHand.MAIN_HAND);
                                    this.stopwatch.reset();
                                    if (var3.kind() == CrystalAura.CrystalAuraAction.CRYSTAL) {
                                       this.map3.putIfAbsent(var3.pos(), mc.player.tickCount);
                                    } else {
                                       this.map4.putIfAbsent(var3.pos(), mc.player.tickCount);
                                    }
                                 } else {
                                    this.map2.put(var3.pos(), mc.player.tickCount + 12);
                                    if (this.logi.getValue()) {
                                       this.log(var3.pos().toShortString() + "");
                                    }
                                 }
                              } finally {
                                 if (var3.kind() != CrystalAura.CrystalAuraAction.CRYSTAL || !this.legitnyy.getValue()) {
                                    this.silentHotbar.reset();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void onCrystalBreak(CrystalBreakEvent var1) {
      if (!this.isBypassEnabled() && this.blockPos != null && var1.getCount() > 0) {
         var1.setEnabled(true);
      }
   }

   private List<Player> collectTargets(float var1) {
      ArrayList<Player> var2 = new ArrayList<>();
      if (mc.level != null && mc.player != null) {
         AntiBot var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot();
         FriendList var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList();

         for (Player var6 : mc.level.players()) {
            if (var6 != mc.player
               && var6.isAlive()
               && !var6.isSpectator()
               && !(AnchorPlacementFinder.distanceToBox(mc.player.getEyePosition(), var6.getBoundingBox()) > var1 * var1)
               && !var4.isFriend(var6.getGameProfile().name())
               && !var3.playerList.contains(var6)) {
               var2.add(var6);
            }
         }

         var2.sort(Comparator.comparingDouble(var0 -> AnchorPlacementFinder.distanceToBox(mc.player.getEyePosition(), var0.getBoundingBox())));
         return var2;
      } else {
         return var2;
      }
   }

   private boolean attackCrystal(EndCrystal var1) {
      if (var1 != null && var1.isAlive()) {
         this.abortPlacement();
         return this.validatePlacement(CrystalAura.CrystalAuraAction.ATTACK, var1.blockPosition(), null, var1);
      } else {
         return false;
      }
   }

   private void validateRotation() {
      this.aimRotationValidator.removeEntry(this);
   }

   private void addPlacementMarker(BlockPos var1, boolean var2) {
      if (this.renderPozitsii.getValue()) {
         this.crystalPlacementList.add(new CrystalPlacement(var1, var2, System.currentTimeMillis()));
      }
   }

   private void handleAimTarget(AimTargetEvent var1) {
      this.count7 = -1;
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAimbot().canAim()) {
         if (this.crystalPlacementCandidate != null && mc.player != null && mc.level != null && !mc.player.isUsingItem()) {
            AutoWebTrap var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoWebTrap();
            if (var2 != null && var2.canPlace()) {
               this.reset30();
            } else if (!var1.getEnabled() && this.aimRotationValidator.isOwner(this)) {
               Vec3 var3 = var1.getPosition().add(0.0, mc.player.getEyeHeight(), 0.0);
               CrystalAura.CrystalPlacementCandidate var4 = this.crystalPlacementCandidate;
               Vec3 var5;
               if (var4.kind() == CrystalAura.CrystalAuraAction.ATTACK) {
                  var5 = AnchorPlacementFinder.clampToCrystal(var4.crystal(), var3, this.rangeVzryva.getValue().floatValue());
               } else {
                  BlockFaceTarget var6 = switch (var4.kind()) {
                     case OBSIDIAN -> BlockPlacementHelper.findPlacement(var4.pos(), var3, this.rangeUstanovki.getValue().floatValue(), false);
                     case CRYSTAL -> BlockPlacementHelper.findPlacement(var4.pos(), var3, this.rangeUstanovki.getValue().floatValue());
                     default -> BlockPlacementHelper.findClosestFace(var4.pos(), var3, this.rangeUstanovki.getValue().floatValue());
                  };
                  var5 = var6 == null ? null : var6.hitVec();
                  this.crystalPlacementCandidate = new CrystalAura.CrystalPlacementCandidate(var4.kind(), var4.pos(), var6, var4.crystal(), var4.tick());
               }

               if (var5 == null) {
                  this.crystalPlacementCandidate = null;
                  this.abortPlacement();
                  this.silentHotbar.reset();
                  this.validateRotation();
               } else {
                  this.count7 = mc.player.tickCount;
               }
            }
         }
      }
   }

   private void cleanup() {
      int var1 = mc.player.tickCount;
      this.map.values().removeIf(var1x -> var1 >= var1x);
      this.map2.values().removeIf(var1x -> var1 >= var1x);
   }

   private void abortPlacement() {
      if (this.blockPos != null) {
         if (mc.gameMode != null && mc.gameMode.isDestroying()) {
            mc.gameMode.stopDestroyBlock();
         }

         if (this.crystalPlacementCandidate != null && this.crystalPlacementCandidate.kind() == CrystalAura.CrystalAuraAction.DIG) {
            this.crystalPlacementCandidate = null;
         }

         this.blockPos = null;
         this.silentHotbar.reset();
      }
   }

   private void reset30() {
      this.count7 = -1;
      this.crystalPlacementCandidate = null;
      this.abortPlacement();
      this.silentHotbar.reset();
      this.validateRotation();
   }

   private void cleanupPlacements() {
      int var1 = mc.player.tickCount;
      Iterator var2 = this.map4.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         BlockPos var4 = (BlockPos)var3.getKey();
         int var5 = var1 - (Integer)var3.getValue();
         if (!BlockPlacementHelper.hasPendingBlockState(var4) && mc.level.getBlockState(var4).is(Blocks.OBSIDIAN)) {
            this.blockPos2 = var4;
            this.count6 = var1;
            this.addPlacementMarker(var4, false);
            var2.remove();
         } else if (var5 > BlockPlacementHelper.getLatency() || var5 >= 2 && !BlockPlacementHelper.hasPendingBlockState(var4)) {
            this.map2.put(var4, var1 + 4);
            if (this.logi.getValue()) {
               this.log(var4.toShortString() + "");
            }

            var2.remove();
         }
      }

      Iterator var6 = this.map3.entrySet().iterator();

      while (var6.hasNext()) {
         Entry var7 = (Entry)var6.next();
         BlockPos var8 = (BlockPos)var7.getKey();
         if (this.findCrystal(var8.above()) != null) {
            this.addPlacementMarker(var8.above(), true);
            var6.remove();
         } else if (var1 - (Integer)var7.getValue() > BlockPlacementHelper.getLatency()) {
            this.map2.put(var8, var1 + 4);
            if (this.logi.getValue()) {
               this.log(var8.above().toShortString() + "");
            }

            var6.remove();
         }
      }
   }

   private boolean canPlaceOnBlock(Vec3 var1) {
      if (this.blockPos == null) {
         return false;
      }

      BlockPos var2 = this.blockPos;
      BlockState var3 = mc.level.getBlockState(var2);
      if (!var3.isAir() && !var3.canBeReplaced()) {
         if (this.autoPodkop.getValue()
            && AnchorPlacementFinder.isValidAnchor(var3)
            && !(AnchorPlacementFinder.distanceTo(var1, var2) > Math.pow(BlockPlacementHelper.clampReachDistance(this.rangeUstanovki.getValue().floatValue()), TEXT_51))
            && mc.player.tickCount - this.count5 <= Math.max(10, this.obkhodMatrix.getValue() ? 16 : 10)) {
            this.addAnchor(var2);
            return this.blockPos != null;
         } else {
            this.map.put(var2, mc.player.tickCount + 40);
            this.abortPlacement();
            return false;
         }
      } else {
         this.abortPlacement();
         return false;
      }
   }

   private EndCrystal findCrystal(BlockPos var1) {
      AABB var2 = new AABB(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 2, var1.getZ() + 1);
      List var3 = mc.level.getEntitiesOfClass(EndCrystal.class, var2, var1x -> var1x.isAlive() && var1x.blockPosition().equals(var1));
      return var3.isEmpty() ? null : (EndCrystal)var3.getFirst();
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.level != mc.level || mc.player != null && mc.player.tickCount < this.count4) {
         this.reset();
         this.level = mc.level;
      }

      if (mc.player != null && mc.level != null && mc.gameMode != null && !mc.player.isSpectator()) {
         this.count4 = mc.player.tickCount;
         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAimbot().canAim()) {
            AutoWebTrap var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoWebTrap();
            Player var3 = var2 != null && var2.isEnabled() ? var2.getTargetPlayer() : null;
            if (var2 != null && var2.canPlace()) {
               this.reset30();
            } else {
               this.cleanup();
               AnchorPlacementFinder.enabled = this.logi.getValue();
               List var4 = var3 != null ? List.of(var3) : this.collectTargets(this.radiusTarget.getValue());
               if (!var4.isEmpty() && !mc.player.isUsingItem()) {
                  this.cleanupPlacements();
                  if (this.crystalPlacementCandidate != null) {
                     if (mc.player.tickCount - this.crystalPlacementCandidate.tick() <= BlockPlacementHelper.getLatency()) {
                        this.updatePlacement();
                        return;
                     }

                     this.logPlacement(ACTION_TIMEOUT);
                  }

                  Vec3 var5 = mc.player.getEyePosition();
                  if (this.delay.getValue() > 0.0F && !this.stopwatch.hasElapsed2(this.delay.getValue().longValue())) {
                     this.canPlaceOnBlock(var5);
                  } else {
                     float var6 = this.getHealthThreshold();
                     List var7 = this.getTargets(this.radiusTarget.getValue() + TEXT_28);
                     CrystalTarget var8 = AnchorPlacementFinder.findCrystalTarget(
                        var4, var5, this.rangeVzryva.getValue(), this.maxDamageSebe.getValue(), this.minDamageVragu.getValue(), var6, var7
                     );
                     if (var8 == null || !this.attackCrystal(var8.crystal())) {
                        if (!this.findSelfTarget(var4)) {
                           boolean var9 = this.findHotbarSlot(Items.END_CRYSTAL) >= 0;
                           boolean var10 = this.placeObsidian.getValue() && this.findHotbarSlot(Items.OBSIDIAN) >= 0;
                           List var11 = this.predictTargets(var4);
                           float var12 = (float)BlockPlacementHelper.clampReachDistance(this.rangeUstanovki.getValue().floatValue());
                           float var13 = this.rangeVzryva.getValue();
                           BlockPos var14 = this.blockPos3 != null
                              ? this.blockPos3
                              : (this.blockPos2 != null && mc.player.tickCount - this.count6 <= 80 ? this.blockPos2 : null);
                           ArrayList var15 = new ArrayList<>(this.map.keySet());
                           var15.addAll(this.map2.keySet());
                           var15.addAll(this.map3.keySet());
                           PlacementTarget var16 = var9
                              ? AnchorPlacementFinder.findBestPlacement(
                                 var11, var5, var12, var13, this.maxDamageSebe.getValue(), this.minDamageVragu.getValue(), var10, false, var6, var7, null, 0.0F, var14, var15
                              )
                              : null;
                           if (var16 != null) {
                              this.abortPlacement();
                              this.blockPos3 = var16.pos();
                              if (var16.needsObsidian()) {
                                 this.placeObsidian(var16.pos(), Items.OBSIDIAN);
                              } else {
                                 this.tryPlaceCrystal(var16.pos());
                              }
                           } else if (!this.map3.isEmpty()) {
                              this.abortPlacement();
                              this.silentHotbar.reset();
                              this.validateRotation();
                           } else {
                              if (!this.autoPodkop.getValue() || !var9) {
                                 this.abortPlacement();
                              }

                              if (!this.canPlaceOnBlock(var5)) {
                                 var16 = var9 && this.autoPodkop.getValue()
                                    ? AnchorPlacementFinder.findBestPlacement(
                                       var11,
                                       var5,
                                       var12,
                                       var13,
                                       this.maxDamageSebe.getValue(),
                                       this.minDamageVragu.getValue(),
                                       var10,
                                       true,
                                       var6,
                                       var7,
                                       null,
                                       0.0F,
                                       var14,
                                       var15
                                    )
                                    : null;
                                 if (this.logi.getValue()) {
                                    this.log(AnchorPlacementFinder.text);
                                 }

                                 if (var16 == null) {
                                    this.silentHotbar.reset();
                                    this.validateRotation();
                                 } else {
                                    this.blockPos3 = var16.pos();
                                    if (var16.digPos() != null) {
                                       this.addAnchor(var16.digPos());
                                    } else if (var16.needsObsidian()) {
                                       this.placeObsidian(var16.pos(), Items.OBSIDIAN);
                                    } else {
                                       this.tryPlaceCrystal(var16.pos());
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.reset30();
                  this.blockPos3 = null;
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private void logPlacement(String var1) {
      if (this.crystalPlacementCandidate != null) {
         if (this.logi.getValue()) {
            this.log(var1 + this.crystalPlacementCandidate.pos().toShortString());
         }

         if (this.crystalPlacementCandidate.kind() == CrystalAura.CrystalAuraAction.DIG) {
            this.map.put(this.crystalPlacementCandidate.pos(), mc.player.tickCount + 40);
            this.abortPlacement();
         } else if (this.crystalPlacementCandidate.kind() != CrystalAura.CrystalAuraAction.ATTACK) {
            this.map2.put(this.crystalPlacementCandidate.pos(), mc.player.tickCount + 12);
         }

         this.crystalPlacementCandidate = null;
         this.silentHotbar.reset();
         this.validateRotation();
      }
   }

   private void updatePlacement() {
      if (this.crystalPlacementCandidate != null) {
         Vec3 var1 = this.crystalPlacementCandidate.kind() == CrystalAura.CrystalAuraAction.ATTACK
            ? AnchorPlacementFinder.clampToCrystal(this.crystalPlacementCandidate.crystal(), mc.player.getEyePosition(), this.rangeVzryva.getValue().floatValue())
            : this.crystalPlacementCandidate.hit().hitVec();
         if (var1 == null) {
            this.logPlacement(CRYSTAL_GONE_OUT);
         } else if (!this.aimRotationValidator.isValid(this, var1) && !this.aimRotationValidator.isOwner(this)) {
            this.silentHotbar.reset();
         } else {
            if (this.isBypassEnabled()) {
               int var2 = this.findItemSlot(this.crystalPlacementCandidate);
               if (var2 >= 0) {
                  this.silentHotbar.selectSlot(var2, true);
               }
            }
         }
      }
   }

   private void breakBlock(BlockPos var1, BlockHitResult var2) {
      boolean var3 = mc.gameMode.continueDestroyBlock(var1, var2.getDirection());
      if (var3) {
         mc.player.swing(InteractionHand.MAIN_HAND);
      }

      float var4 = Mth.clamp(((MultiPlayerGameModeMixin)mc.gameMode).getCurrentBreakingProgress(), 0.0F, 1.0F);
      if (var4 > this.value + value4) {
         this.value = var4;
         this.count5 = mc.player.tickCount;
      }

      if (this.renderPozitsii.getValue()) {
         this.blockPos4 = var1;
         this.value2 = var4;
         this.time = System.currentTimeMillis();
      }

      if (this.logi.getValue()) {
         this.log(var1.toShortString() + var4);
      }
   }

   private boolean placeObsidian(BlockPos var1, Item var2) {
      BlockFaceTarget var3 = BlockPlacementHelper.findPlacement(var1, mc.player.getEyePosition(), this.rangeUstanovki.getValue().floatValue(), false);
      return this.validatePlacement(CrystalAura.CrystalAuraAction.OBSIDIAN, var1, var3, null);
   }

   public CrystalAura() {
      super(CRYSTALAURA, AVTOMATICHESKI_STAVIT_OBSIDIAN, Category.COMBAT);
      this.radiusTarget = new SliderSetting(RADIUS_TARGET, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11);
      this.rangeUstanovki = new SliderSetting(RANGE_USTANOVKI, TEXT_12, TEXT_13, TEXT_14).setValue4(TEXT_15);
      this.rangeVzryva = new SliderSetting(RANGE_VZRYVA, TEXT_16, 1.0F, TEXT_17).setValue4(TEXT_18);
      this.minDamageVragu = new SliderSetting(MIN_DAMAGE_VRAGU, TEXT_19, 1.0F, TEXT_20).setValue4(TEXT_21);
      this.maxDamageSebe = new SliderSetting(MAX_DAMAGE_SEBE, TEXT_22, 0.0F, TEXT_23).setValue4(TEXT_24);
      this.delay = new SliderSetting(DELAY, 0.0F, 0.0F, TEXT_25).setValue4(TEXT_26).setNumberType(NumberType.INTEGER);
      this.predictTikov = new SliderSetting(PREDICT_TIKOV, 2.0F, 0.0F, TEXT_27).setValue4(1.0F).setNumberType(NumberType.INTEGER);
      this.placeObsidian = new CheckboxSetting(PLACE_OBSIDIAN, true);
      this.obkhodMatrix = new CheckboxSetting(OBKHOD_MATRIX, false);
      this.legitnyy = new CheckboxSetting(LEGITNYY, false);
      this.antiSuitsid = new CheckboxSetting(ANTI_SUITSID, true);
      this.autoPodkop = new CheckboxSetting(AUTO_PODKOP, true);
      this.renderPozitsii = new CheckboxSetting(RENDER_POZITSII, true);
      this.logi = new CheckboxSetting(LOGI, false);
      this.seyvitSelf = new CheckboxSetting(SEYVIT_SELF, false);
      this.stopwatch = new Stopwatch();
      this.aimRotationValidator = AimRotationValidator.getAimRotationValidator();
      this.silentHotbar = new SilentHotbar();
      this.count4 = -1;
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.map3 = new HashMap<>();
      this.map4 = new HashMap<>();
      this.count7 = -1;
      this.crystalPlacementList = new ArrayList<>();
      this.eventListener = this::onTick;
      this.eventListener2 = new EventListener<AimTargetEvent>() {
         public void onAimTarget(AimTargetEvent var1) {
            CrystalAura.this.handleAimTarget(var1);
         }

         @Override
         public int getDefaultPitch() {
            return -90;
         }
      };
      this.eventListener3 = this::onAimUpdate;
      this.eventListener4 = this::renderPlacements;
      this.eventListener5 = this::onCrystalBreak;
      this.addSettings(
         this.radiusTarget,
         this.rangeUstanovki,
         this.rangeVzryva,
         this.minDamageVragu,
         this.maxDamageSebe,
         this.delay,
         this.predictTikov,
         this.placeObsidian,
         this.legitnyy,
         this.obkhodMatrix,
         this.antiSuitsid,
         this.autoPodkop,
         this.renderPozitsii,
         this.logi,
         this.seyvitSelf
      );
   }

   private boolean validatePlacement(CrystalAura.CrystalAuraAction var1, BlockPos var2, BlockFaceTarget var3, EndCrystal var4) {
      if (var1 != CrystalAura.CrystalAuraAction.ATTACK && var3 == null) {
         this.map2.put(var2.immutable(), mc.player.tickCount + 6);
         if (this.logi.getValue()) {
            this.log(var2.toShortString() + "");
         }

         return false;
      } else {
         this.crystalPlacementCandidate = new CrystalAura.CrystalPlacementCandidate(var1, var2.immutable(), var3, var4, mc.player.tickCount);
         this.updatePlacement();
         return true;
      }
   }

   private void addAnchor(BlockPos var1) {
      if (!this.map.containsKey(var1) && AnchorPlacementFinder.isValidAnchor(mc.level.getBlockState(var1))) {
         BlockFaceTarget var2 = BlockPlacementHelper.findClosestFace(var1, mc.player.getEyePosition(), this.rangeUstanovki.getValue().floatValue());
         if (var2 == null) {
            this.map.put(var1.immutable(), mc.player.tickCount + 10);
            this.abortPlacement();
         } else {
            if (!var1.equals(this.blockPos)) {
               this.abortPlacement();
               this.blockPos = var1.immutable();
               this.count5 = mc.player.tickCount;
               this.value = 0.0F;
            }

            this.validatePlacement(CrystalAura.CrystalAuraAction.DIG, var1, var2, null);
         }
      } else {
         this.abortPlacement();
      }
   }

   private void log(String var1) {
      System.out.println(var1 + "");
   }

   private float getHealthThreshold() {
      return this.antiSuitsid.getValue() ? Math.max(0.0F, mc.player.getHealth() + mc.player.getAbsorptionAmount() - 1.0F) : value3;
   }

   private boolean isAreaFree(AABB var1) {
      int var2 = Mth.floor(var1.minX);
      int var3 = Mth.floor(var1.minY);
      int var4 = Mth.floor(var1.minZ);
      int var5 = Mth.floor(var1.maxX);
      int var6 = Mth.floor(var1.maxY);
      int var7 = Mth.floor(var1.maxZ);

      for (BlockPos var9 : BlockPos.betweenClosed(var2, var3, var4, var5, var6, var7)) {
         if (mc.level.getBlockState(var9).is(Blocks.COBWEB)) {
            return true;
         }
      }

      return false;
   }

   private AABB getExplosionBox(BlockPos var1, float var2) {
      double var3 = var1.getX() + TEXT_41;
      double var5 = var1.getY() + TEXT_42;
      double var7 = var1.getZ() + TEXT_43;
      double var9 = TEXT_44 * Mth.clamp(var2, TEXT_45, 1.0F);
      return new AABB(var3 - var9, var5 - var9, var7 - var9, var3 + var9, var5 + var9, var7 + var9);
   }

   private boolean findSelfTarget(List<Player> var1) {
      if (!this.seyvitSelf.getValue()) {
         return false;
      }

      if (this.findHotbarSlot(Items.OBSIDIAN) == -1) {
         return false;
      }

      Player var2 = null;
      double var3 = amount;

      for (Player var6 : var1) {
         double var7 = mc.player.distanceToSqr(var6);
         if (var7 < var3) {
            var3 = var7;
            var2 = var6;
         }
      }

      if (var2 == null) {
         return false;
      }

      double var11 = var2.getX() - mc.player.getX();
      double var12 = var2.getZ() - mc.player.getZ();
      if (Math.sqrt(var11 * var11 + var12 * var12) > this.rangeUstanovki.getValue().floatValue() + TEXT_49) {
         return false;
      }

      if (Math.abs(var2.getY() - mc.player.getY()) > 1.0) {
         return false;
      }

      Direction var9 = Math.abs(var11) > Math.abs(var12) ? (var11 > 0.0 ? Direction.EAST : Direction.WEST) : (var12 > 0.0 ? Direction.SOUTH : Direction.NORTH);
      BlockPos var10 = mc.player.blockPosition().relative(var9);
      if (!mc.level.getBlockState(var10).canBeReplaced()) {
         return false;
      }

      if (AnchorPlacementFinder.isBlocked(var10)) {
         return false;
      }

      this.syncHotbar();
      return this.placeObsidian(var10, Items.OBSIDIAN);
   }

   private List<PlayerBounds> predictTargets(List<Player> var1) {
      int var2 = this.predictTikov.getValue().intValue();
      ArrayList<Player> var3 = new ArrayList<>(var1);
      var3.sort(Comparator.comparingDouble(var0 -> AnchorPlacementFinder.distanceToBox(mc.player.getEyePosition(), var0.getBoundingBox())));
      ArrayList var4 = new ArrayList();
      int var5 = Math.min(var3.size(), 6);

      for (int var6 = 0; var6 < var5; var6++) {
         Player var7 = (Player)var3.get(var6);
         AABB var8 = var7.getBoundingBox();
         if (var2 > 0 && !this.isAreaFree(var8)) {
            AABB var9 = PlayerBoxTracker.getBox(var7, var2);
            if (var9 != null && var9.getXsize() >= TEXT_46 && var9.getYsize() >= TEXT_47 && var9.getZsize() >= TEXT_48) {
               var8 = var9;
            }
         }

         var4.add(new PlayerBounds(var7, var8));
      }

      return var4;
   }

   private void reset() {
      this.count7 = -1;
      this.crystalPlacementCandidate = null;
      this.abortPlacement();
      this.silentHotbar.reset();
      this.validateRotation();
      this.map4.clear();
      this.map3.clear();
      this.blockPos2 = null;
      this.blockPos3 = null;
      this.map.clear();
      this.map2.clear();
      this.crystalPlacementList.clear();
      this.blockPos4 = null;
   }

   private enum CrystalAuraAction {
      OBSIDIAN,
      CRYSTAL,
      ATTACK,
      DIG;
   }

   private record CrystalPlacementCandidate(CrystalAura.CrystalAuraAction kind, BlockPos pos, BlockFaceTarget hit, EndCrystal crystal, int tick) {
   }
}
