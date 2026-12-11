package dev.dimasik.client.module.combat;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.AimRotationValidator;
import dev.dimasik.client.system.BlockFaceTarget;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.FriendList;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.NumberType;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AnchorPlacementFinder;
import dev.dimasik.client.system.AnchorPlacementHelper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class AutoAnchor extends Module {
   private static final int count = ColorHelper.packRgb(255, 90, 40);
   private static final int TEXT_110 = 20;
   private final SliderSetting radiusTarget;
   private final SliderSetting rangeUstanovki;
   private final SliderSetting rangeVzryva;
   private final SliderSetting minDamageVragu;
   private final SliderSetting maxDamageSebe;
   private final SliderSetting delay;
   private final CheckboxSetting placeObsidian;
   private final CheckboxSetting antiSuitsid;
   private final CheckboxSetting renderPozitsii;
   private final CheckboxSetting logi;
   private final Stopwatch stopwatch;
   private final AimRotationValidator aimRotationValidator;
   private BlockPos blockPos;
   private int count2;
   private int count3;
   private int count4;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String AUTOANCHOR = "AutoAnchor";
   private static final String VZRYVAET_YAKOR_VOZROZHDENIYA = "Взрывает якорь возрождения рядом с целью";
   private static final String RADIUS_TARGET = "Радиус цели";
   private static final float TEXT_210 = 8.0F;
   private static final float TEXT_32 = 4.0F;
   private static final float TEXT_42 = 12.0F;
   private static final float TEXT_5 = 0.5F;
   private static final String RANGE_USTANOVKI = "Дальность установки";
   private static final float TEXT_6 = 4.5F;
   private static final float TEXT_7 = 3.0F;
   private static final float TEXT_8 = 6.0F;
   private static final float TEXT_9 = 0.1F;
   private static final String RANGE_VZRYVA = "Дальность взрыва";
   private static final float TEXT_10 = 6.0F;
   private static final float TEXT_11 = 10.0F;
   private static final float TEXT_12 = 0.1F;
   private static final String MIN_DAMAGE_VRAGU = "Мин. урон врагу";
   private static final float TEXT_13 = 6.0F;
   private static final float TEXT_14 = 20.0F;
   private static final float TEXT_15 = 0.5F;
   private static final String MAX_DAMAGE_SEBE = "Макс. урон себе";
   private static final float TEXT_16 = 8.0F;
   private static final float TEXT_17 = 20.0F;
   private static final float TEXT_18 = 0.5F;
   private static final String DELAY = "Задержка";
   private static final float TEXT_19 = 500.0F;
   private static final float TEXT_20 = 10.0F;
   private static final String PLACE_OBSIDIAN = "Ставить обсидиан";
   private static final String ANTI_SUITSID = "Анти-суицид";
   private static final String RENDER_POZITSII = "Рендер позиции";
   private static final String LOGI = "Логи";
   private static final float value = Float.MAX_VALUE;
   private static final float TEXT_21 = 8.0F;
   private static final double TEXT_22 = 0.5;
   private static final double TEXT_23 = 0.5;
   private static final double TEXT_24 = 0.5;
   private static final double amount = Double.MAX_VALUE;
   private static final double TEXT_25 = 0.001;
   private static final double TEXT_26 = 0.001;
   private static final double TEXT_27 = 0.001;
   private static final double TEXT_28 = 0.001;
   private static final double TEXT_29 = 0.001;
   private static final double TEXT_30 = 0.001;
   private static final double amount2 = 1.0E-7;
   private static final double amount3 = 1.0E-4;

   private void log(String var1) {
      if (this.logi.getValue()) {
         System.out.println(var1 + "");
      }
   }

   private BlockHitResult findHit(BlockPos var1, double var2) {
      if (mc.level == null) {
         return null;
      }

      BlockHitResult var4 = null;
      double var5 = amount;
      Vec3 var7 = mc.player.getEyePosition();

      for (Direction var11 : Direction.values()) {
         BlockPos var12 = var1.relative(var11);
         BlockState var13 = mc.level.getBlockState(var12);
         if (var13.isAir() || var13.canBeReplaced()) {
            BlockHitResult var14 = this.raytrace(var1, var11, var2);
            if (var14 != null) {
               double var15 = Math.min(Math.max(var14.getLocation().x, var1.getX() + TEXT_25), var1.getX() + 1.0 - TEXT_26);
               double var17 = Math.min(Math.max(var14.getLocation().y, var1.getY() + TEXT_27), var1.getY() + 1.0 - TEXT_28);
               double var19 = Math.min(Math.max(var14.getLocation().z, var1.getZ() + TEXT_29), var1.getZ() + 1.0 - TEXT_30);
               BlockHitResult var21 = new BlockHitResult(new Vec3(var15, var17, var19), var14.getDirection(), var14.getBlockPos(), false);
               double var22 = var7.distanceToSqr(var21.getLocation());
               if (var22 < var5) {
                  var5 = var22;
                  var4 = var21;
               }
            }
         }
      }

      return var4;
   }

   private List<Player> findTargets2(float var1) {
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

   private void renderPosition(WorldRenderEvent var1) {
      if (this.renderPozitsii.getValue() && this.blockPos != null && mc.level != null) {
         VertexConsumer var2 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
         AABB var3 = new AABB(
            this.blockPos.getX(), this.blockPos.getY(), this.blockPos.getZ(), this.blockPos.getX() + 1.0, this.blockPos.getY() + 1.0, this.blockPos.getZ() + 1.0
         );
         BoxRenderer.renderBox(var1.getPoseStack(), var2, var1.getPosition(), var3.minX, var3.minY, var3.minZ, var3.maxX, var3.maxY, var3.maxZ, count, true);
      }
   }

   public AutoAnchor() {
      super(AUTOANCHOR, VZRYVAET_YAKOR_VOZROZHDENIYA, Category.COMBAT);
      this.radiusTarget = new SliderSetting(RADIUS_TARGET, TEXT_210, TEXT_32, TEXT_42).setValue4(TEXT_5);
      this.rangeUstanovki = new SliderSetting(RANGE_USTANOVKI, TEXT_6, TEXT_7, TEXT_8).setValue4(TEXT_9);
      this.rangeVzryva = new SliderSetting(RANGE_VZRYVA, TEXT_10, 1.0F, TEXT_11).setValue4(TEXT_12);
      this.minDamageVragu = new SliderSetting(MIN_DAMAGE_VRAGU, TEXT_13, 1.0F, TEXT_14).setValue4(TEXT_15);
      this.maxDamageSebe = new SliderSetting(MAX_DAMAGE_SEBE, TEXT_16, 0.0F, TEXT_17).setValue4(TEXT_18);
      this.delay = new SliderSetting(DELAY, 0.0F, 0.0F, TEXT_19).setValue4(TEXT_20).setNumberType(NumberType.INTEGER);
      this.placeObsidian = new CheckboxSetting(PLACE_OBSIDIAN, true);
      this.antiSuitsid = new CheckboxSetting(ANTI_SUITSID, true);
      this.renderPozitsii = new CheckboxSetting(RENDER_POZITSII, true);
      this.logi = new CheckboxSetting(LOGI, false);
      this.stopwatch = new Stopwatch();
      this.aimRotationValidator = AimRotationValidator.getAimRotationValidator();
      this.count2 = -100;
      this.count4 = -1;
      this.eventListener = this::tick;
      this.eventListener2 = this::renderPosition;
      this.addSettings(this.radiusTarget, this.rangeUstanovki, this.rangeVzryva, this.minDamageVragu, this.maxDamageSebe, this.delay, this.placeObsidian, this.antiSuitsid, this.renderPozitsii, this.logi);
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null && !mc.player.isSpectator()) {
         if (mc.level.dimension().identifier().equals(Level.NETHER.identifier())) {
            this.reset();
            this.resetTarget();
         } else {
            List var2 = this.findTargets(this.radiusTarget.getValue());
            if (var2.isEmpty()) {
               this.reset();
               this.resetTarget();
            } else if (this.stopwatch.hasElapsed2(this.delay.getValue().longValue())) {
               float var3 = this.antiSuitsid.getValue() ? Math.max(0.0F, mc.player.getHealth() + mc.player.getAbsorptionAmount() - 1.0F) : value;
               if (this.blockPos != null) {
                  BlockState var6 = mc.level.getBlockState(this.blockPos);
                  if (!(var6.getBlock() instanceof RespawnAnchorBlock)) {
                     if (mc.player.tickCount - this.count2 > 20) {
                        this.reset();
                     }
                  } else if (this.count3 == 1) {
                     if (this.findHotbarSlot(Items.GLOWSTONE) != -1 && !this.canPlaceGlowstone(this.blockPos)) {
                        this.stopwatch.reset();
                     } else {
                        this.count3 = 2;
                        this.stopwatch.reset();
                     }
                  } else if (this.count3 == 2) {
                     if (this.ensureAnchorItem(this.blockPos)) {
                        this.reset();
                     }

                     this.stopwatch.reset();
                  } else {
                     if (this.ensureAnchorItem(this.blockPos)) {
                        this.reset();
                     }

                     this.stopwatch.reset();
                  }
               } else if (this.findHotbarSlot(Items.RESPAWN_ANCHOR) == -1) {
                  this.resetTarget();
               } else {
                  List var4 = this.findTargets2(this.radiusTarget.getValue() + TEXT_21);
                  AnchorPlacementHelper.AnchorPlacementResult var5 = AnchorPlacementHelper.findPlacement(
                     var2,
                     mc.player.getEyePosition(),
                     this.rangeUstanovki.getValue(),
                     this.rangeVzryva.getValue(),
                     this.maxDamageSebe.getValue(),
                     this.minDamageVragu.getValue(),
                     this.placeObsidian.getValue(),
                     var3,
                     var4
                  );
                  if (var5 == null) {
                     this.resetTarget();
                  } else if (var5.needsObsidian()) {
                     if (this.findHotbarSlot(Items.OBSIDIAN) == -1) {
                        this.resetTarget();
                     } else {
                        if (this.placeAnchor(var5.base(), Items.OBSIDIAN)) {
                           this.stopwatch.reset();
                        }
                     }
                  } else {
                     if (this.isAnchor(var5.anchorPos())) {
                        this.blockPos = var5.anchorPos().immutable();
                        this.count2 = mc.player.tickCount;
                        this.count3 = 1;
                        this.stopwatch.reset();
                     }
                  }
               }
            }
         }
      } else {
         this.reset();
         this.resetTarget();
      }
   }

   private boolean canPlaceGlowstone(BlockPos var1) {
      return this.canPlaceAnchor(var1, Items.GLOWSTONE);
   }

   private boolean isAnchor(BlockPos var1) {
      return this.placeAnchor(var1, Items.RESPAWN_ANCHOR);
   }

   private BlockHitResult raytrace(BlockPos var1, Direction var2, double var3) {
      if (mc.player != null && var1 != null && var2 != null && !(var3 <= 0.0)) {
         Vec3 var5 = mc.player.getEyePosition();
         Vec3 var6 = Vec3.directionFromRotation(mc.player.getXRot(), mc.player.getYRot());
         double var7;
         double var9;
         double var11;
         switch (var2.getAxis()) {
            case X:
               var7 = var1.getX() + (var2 == Direction.EAST ? 1.0 : 0.0);
               var9 = var5.x;
               var11 = var6.x;
               break;
            case Y:
               var7 = var1.getY() + (var2 == Direction.UP ? 1.0 : 0.0);
               var9 = var5.y;
               var11 = var6.y;
               break;
            case Z:
               var7 = var1.getZ() + (var2 == Direction.SOUTH ? 1.0 : 0.0);
               var9 = var5.z;
               var11 = var6.z;
               break;
            default:
               return null;
         }

         if (Math.abs(var11) < amount2) {
            return null;
         }

         double var13 = (var7 - var9) / var11;
         if (!(var13 < 0.0) && !(var13 > var3)) {
            Vec3 var15 = var5.add(var6.scale(var13));
            double var16 = amount3;

            boolean var18 = switch (var2.getAxis()) {
               case X -> var15.y >= var1.getY() - var16
                  && var15.y <= var1.getY() + 1.0 + var16
                  && var15.z >= var1.getZ() - var16
                  && var15.z <= var1.getZ() + 1.0 + var16;
               case Y -> var15.x >= var1.getX() - var16
                  && var15.x <= var1.getX() + 1.0 + var16
                  && var15.z >= var1.getZ() - var16
                  && var15.z <= var1.getZ() + 1.0 + var16;
               case Z -> var15.x >= var1.getX() - var16
                  && var15.x <= var1.getX() + 1.0 + var16
                  && var15.y >= var1.getY() - var16
                  && var15.y <= var1.getY() + 1.0 + var16;
               default -> throw new MatchException(null, null);
            };
            return !var18 ? null : new BlockHitResult(var15, var2, var1, false);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void resetTarget() {
      if (this.count4 != -1 && mc.player != null) {
         this.selectSlot(this.count4);
      }

      this.count4 = -1;
   }

   private boolean canPlaceAnchor(BlockPos var1, Item var2) {
      int var3 = this.findHotbarSlot(var2);
      if (var3 == -1) {
         return false;
      }

      Vec3 var4 = new Vec3(var1.getX() + TEXT_22, var1.getY() + TEXT_23, var1.getZ() + TEXT_24);
      if (!this.validate(var4)) {
         return false;
      }

      double var5 = mc.player.getEyePosition().distanceTo(var4) + 1.0;
      BlockHitResult var7 = this.findHit(var1, var5);
      if (var7 == null) {
         return false;
      }

      this.selectSlot(var3);
      InteractionResult var8 = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var7);
      boolean var9 = var8 != null && var8.consumesAction();
      if (var9) {
         mc.player.swing(InteractionHand.MAIN_HAND);
      }

      return var9;
   }

   private boolean ensureAnchorItem(BlockPos var1) {
      int var2 = mc.player.getInventory().getSelectedSlot();
      Item var3 = mc.player.getInventory().getItem(var2).getItem();
      int var4;
      if (var3 != Items.GLOWSTONE && var3 != Items.RESPAWN_ANCHOR) {
         var4 = var2;
      } else {
         var4 = -1;

         for (int var5 = 0; var5 < 9; var5++) {
            Item var6 = mc.player.getInventory().getItem(var5).getItem();
            if (var6 != Items.GLOWSTONE && var6 != Items.RESPAWN_ANCHOR) {
               var4 = var5;
               break;
            }
         }

         if (var4 == -1) {
            for (int var7 = 0; var7 < 9; var7++) {
               if (!mc.player.getInventory().getItem(var7).is(Items.GLOWSTONE)) {
                  var4 = var7;
                  break;
               }
            }
         }
      }

      return var4 == -1 ? false : this.canPlaceAnchor(var1, mc.player.getInventory().getItem(var4).getItem());
   }

   @Override
   public void onDisable() {
      this.reset19();
      this.resetTarget();
      this.reset();
      super.onDisable();
   }

   private boolean placeAnchor(BlockPos var1, Item var2) {
      BlockFaceTarget var3 = AnchorPlacementFinder.findPlacement(var1, mc.player.getEyePosition(), this.rangeUstanovki.getValue());
      if (var3 == null) {
         return false;
      }

      int var4 = this.findHotbarSlot(var2);
      if (var4 == -1) {
         return false;
      }

      if (!this.validate(var3.hitVec())) {
         return false;
      }

      double var5 = mc.player.getEyePosition().distanceTo(var3.hitVec()) + 1.0;
      BlockHitResult var7 = this.raytrace(var3.neighbor(), var3.side(), var5);
      if (var7 == null) {
         return false;
      }

      this.selectSlot(var4);
      InteractionResult var8 = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var7);
      boolean var9 = var8 != null && var8.consumesAction();
      if (var9) {
         mc.player.swing(InteractionHand.MAIN_HAND);
      }

      return var9;
   }

   private void selectSlot(int var1) {
      if (mc.player != null && var1 >= 0 && var1 <= 8) {
         if (mc.player.getInventory().getSelectedSlot() != var1) {
            if (this.count4 == -1) {
               this.count4 = mc.player.getInventory().getSelectedSlot();
            }

            mc.player.getInventory().setSelectedSlot(var1);
            mc.player.connection.send(new ServerboundSetCarriedItemPacket(var1));
         }
      }
   }

   private void reset() {
      this.blockPos = null;
      this.count3 = 0;
      this.resetTarget();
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

   private boolean validate(Vec3 var1) {
      return this.aimRotationValidator.isValid(this, var1);
   }

   private List<Player> findTargets(float var1) {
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

   private void reset19() {
      this.aimRotationValidator.removeEntry(this);
   }
}
