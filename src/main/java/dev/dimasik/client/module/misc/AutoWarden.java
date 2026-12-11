package dev.dimasik.client.module.misc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.render.WardenESP;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.LinearRotationSmoother;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.LevelSearchUtil;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.BaritoneBridge;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.RotationRequest;
import dev.dimasik.client.system.WardenTimer;
import dev.dimasik.client.system.PotionItemHelper;
import dev.dimasik.client.system.ServerNumberParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Plane;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlot.Type;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class AutoWarden extends Module {
   private final CheckboxSetting useSpeed;
   private final CheckboxSetting reportitObidchikov;
   private final MultiChoiceSetting prioritetyLuta;
   private final List<Integer> integerList;
   private final Map<BlockPos, Integer> map;
   private final Map<BlockPos, Integer> map2;
   private final WardenTimer wardenTimer;
   private final LinearRotationSmoother linearRotationSmoother;
   private final LinearRotationSmoother linearRotationSmoother2;
   private final Stopwatch stopwatch;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<RotationRequest> eventListener3;
   private int count;
   private int count2;
   private boolean enabled3;
   private AABB bounds;
   private BlockPos blockPos;
   private String text3;
   private AutoWarden.AutoWardenPhase autoWardenPhase;
   private boolean enabled22;
   private static final String AUTO_WARDEN = "Auto Warden";
   private static final String AVTOMATIZIRUET_FARM_VARDENOV = "Автоматизирует фарм варденов на анархии";
   private static final String USE_SPEED = "Использовать скорость";
   private static final String REPORTIT_OBIDCHIKOV = "Репортить обидчиков";
   private static final String PRIORITETY_LUTA = "Приоритеты лута";
   private static final String NIZKIY = "Низкий";
   private static final String SREDNIY = "Средний";
   private static final String VYSOKIY = "Высокий";
   private static final String SHIFT_PROBEL_BYSTROE = "Shift + Пробел — быстрое выключение функции";
   private static final String AVOIDANCE = "avoidance";
   private static final String MAXFALLHEIGHTNOWATER = "maxFallHeightNoWater";
   private static final String TURNSPEED = "turnSpeed";
   private static final float TEXT_110 = 75.0F;
   private static final String BLOCKFREELOOK = "blockFreeLook";
   private static final String RANDOMLOOKING = "randomLooking";
   private static final String RANDOMLOOKING113 = "randomLooking113";
   private static final String ALLOWBREAK = "allowBreak";
   private static final String ALLOWPLACE = "allowPlace";
   private static final String AVOIDANCE2 = "avoidance";
   private static final String MAXFALLHEIGHTNOWATER2 = "maxFallHeightNoWater";
   private static final double TEXT_210 = 32.0;
   private static final String WARDEN_ROAR = "warden.roar";
   private static final String WARDEN_ANGRY = "warden.angry";
   private static final String WARDEN_SONIC = "warden.sonic";
   private static final String POMYANEM_VY_POGIBLI = "Помянем. Вы погибли";
   private static final String VAS_UBIL = "Вас убил";
   private static final String NO = "нет";
   private static final double TEXT_310 = 2.0;
   private static final String VAS_UBIL2 = "Вас убил ";
   private static final String TEXT_410 = ",";
   private static final double TEXT_5 = 3.0;
   private static final double TEXT_6 = 0.05;
   private static final double TEXT_7 = 0.05;
   private static final String OSHIBKA_WARDEN_LIST = "ОШИБКА -> .warden list пустой";
   private static final String NIZKIY2 = "Низкий";
   private static final double TEXT_8 = 1.5;
   private static final String VYSOKIY2 = "Высокий";
   private static final double TEXT_9 = 0.8;
   private static final long TEXT_10 = 3L;
   private static final double TEXT_11 = 14.0;
   private static final String HOME = "home";
   private static final double TEXT_12 = 900.0;
   private static final double TEXT_13 = 16.0;
   private static final double TEXT_14 = 0.01;
   private static final double TEXT_15 = 360.0;
   private static final double TEXT_16 = 540.0;
   private static final double TEXT_17 = 360.0;
   private static final double TEXT_18 = 180.0;
   private static final double TEXT_19 = 10.0;
   private static final double TEXT_20 = 16.0;
   private static final double TEXT_21 = 2.0;
   private static final double TEXT_22 = -1.0;
   private static final double TEXT_23 = 25.0;
   private static final double TEXT_24 = 25.0;
   private static final double amount = Double.MAX_VALUE;
   private static final long TEXT_25 = 25000L;
   private static final long TEXT_26 = 1000L;
   private static final long TEXT_27 = 1000L;
   private static final double TEXT_28 = 7.0;
   private static final double TEXT_29 = 2.0;
   private static final long TEXT_30 = 6000L;
   private static final double TEXT_31 = 20.0;
   private static final double TEXT_32 = 10.0;
   private static final double TEXT_33 = 40.0;
   private static final double TEXT_34 = 2.4;
   private static final double TEXT_35 = 10.0;
   private static final double TEXT_36 = 10.0;
   private static final long TEXT_37 = 45000L;
   private static final double amount2 = Double.MAX_VALUE;
   private static final double TEXT_38 = 16.0;
   private static final double TEXT_39 = 25.0;
   private static final long TEXT_40 = 5000L;
   private static final double TEXT_41 = 144.0;
   private static final double TEXT_42 = 144.0;
   private static final long TEXT_43 = 15000L;
   private static final double TEXT_44 = 625.0;
   private static final double TEXT_45 = 0.5;
   private static final double TEXT_46 = 0.5;
   private static final double TEXT_47 = 0.5;
   private static final double amount3 = Double.MAX_VALUE;
   private static final double TEXT_48 = -0.4;
   private static final double TEXT_49 = 0.41;
   private static final double TEXT_50 = -0.4;
   private static final double TEXT_51 = 0.41;
   private static final double TEXT_52 = -0.4;
   private static final double TEXT_53 = 0.41;
   private static final double TEXT_54 = 0.4;
   private static final double TEXT_55 = 0.4;
   private static final double TEXT_56 = 0.4;
   private static final double TEXT_57 = 25.0;
   private static final double TEXT_58 = 20.0;
   private static final float TEXT_59 = 90.0F;
   private static final float TEXT_60 = 90.0F;
   private static final double TEXT_61 = -1.0;
   private static final float TEXT_62 = 0.31F;
   private static final double TEXT_63 = 0.5;
   private static final float TEXT_64 = 0.73F;
   private static final float TEXT_65 = 1.1F;
   private static final double TEXT_66 = 0.3;
   private static final float TEXT_67 = 1.7F;
   private static final float TEXT_68 = 2.6F;
   private static final double TEXT_69 = 0.2;
   private static final double TEXT_70 = 8.0;
   private static final float TEXT_71 = 4.0F;
   private static final float TEXT_72 = -90.0F;
   private static final float TEXT_73 = 90.0F;
   private static final double TEXT_74 = 5.0;
   private static final double TEXT_75 = 0.0025;
   private static final String ANARCHIES = "Anarchies";
   private static final String ANARCHIES2 = "Anarchies";
   private static final String ANARCHIES3 = "Anarchies";

   private int findSlot(Predicate<ItemStack> var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (var1.test(mc.player.getInventory().getItem(var2))) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      this.integerList.clear();
      if (var1 != null && var1.has(ANARCHIES2)) {
         for (JsonElement var3 : var1.getAsJsonArray(ANARCHIES3)) {
            this.integerList.add(var3.getAsInt());
         }
      }
   }

   private void applyRotation(RotationRequest var1) {
      if (mc.player != null) {
         if (this.shouldAct() && mc.player.getMainHandItem().isEmpty() && !this.isNearWarden(TEXT_5)) {
            int var2 = mc.player.tickCount % 10 <= ThreadLocalRandom.current().nextInt(3, 9) ? -1 : 1;
            var1.setValue(var2);
            var1.setValue2(var2);
            var1.setEnabled8(var2 > 0);
            var1.setEnabled2(var2 < 0);
            var1.setEnabled3(var2 > 0);
            var1.setEnabled4(var2 < 0);
         }
      }
   }

   private boolean closeContainerIfOpen() {
      if (mc.gui.screen() instanceof ContainerScreen && mc.player.tickCount % 2 == 0) {
         mc.player.closeContainer();
      }

      return !(mc.gui.screen() instanceof ContainerScreen);
   }

   private double getNearestDistance(int var1, int var2, boolean var3) {
      double var4 = amount;

      for (Entity var7 : mc.level.entitiesForRendering()) {
         if (var7 != mc.player && (var7 instanceof Player || var3 && var7 instanceof Warden)) {
            var4 = Math.min(var4, Math.hypot(var7.getX() - var1, var7.getZ() - var2));
         }
      }

      return var4;
   }

   private int getFirstSlot() {
      return this.integerList.isEmpty() ? -1 : this.integerList.getFirst();
   }

   private boolean hasCarriedItem() {
      return mc.gui.screen() instanceof ContainerScreen var1 && !((ChestMenu)var1.getMenu()).getCarried().isEmpty();
   }

   private boolean isLookingAtWarden(Warden var1) {
      double var2 = Math.toDegrees(Math.atan2(-(mc.player.getX() - var1.getX()), mc.player.getZ() - var1.getZ()));
      return Math.abs(((var1.getVisualRotationYInDegrees() - var2) % TEXT_15 + TEXT_16) % TEXT_17 - TEXT_18) < TEXT_19;
   }

   private boolean isOnWardenServer() {
      return this.getFirstSlot() >= 0 && this.getFirstSlot() == ServerNumberParser.parseServerNumber();
   }

   private void updatePhase(boolean var1, boolean var2, AutoWarden.AutoWardenPhase var3) {
      if (!var1) {
         if (this.closeContainerIfOpen()) {
            this.autoWardenPhase = var3;
         }
      } else if (mc.gui.screen() instanceof ContainerScreen var4) {
         if (var2) {
            this.onContainer(var4);
         } else {
            this.stealItems(var4);
         }
      } else {
         this.canPlace(this.findNearby(var2), 2);
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.gui.screen() instanceof DeathScreen && mc.player != null && mc.player.tickCount >= 5) {
         mc.player.respawn();
      }

      if (mc.player != null && mc.level != null && mc.gameMode != null && mc.player.connection != null) {
         this.wardenTimer.tick();
         if (mc.options.keyShift.isDown() && mc.options.keyJump.isDown()) {
            this.disable();
         } else {
            for (Entity var3 : mc.level.entitiesForRendering()) {
               if (var3 instanceof Warden var4) {
                  this.map2.put(var4.blockPosition().immutable(), mc.player.tickCount + 100);
               }
            }

            this.map2.values().removeIf(var0 -> mc.player.tickCount > var0);
            if (this.text3 != null) {
               if (mc.player.tickCount >= 20 && mc.player.tickCount < 30) {
                  mc.player.connection.sendCommand(this.text3 + "");
                  this.text3 = null;
               }
            } else if (mc.player.tickCount < 5) {
               this.count2 = 0;
               this.map.clear();
            } else if (ServerNumberParser.parseServerNumber() < 0) {
               if (mc.player.tickCount % 100 == 0 && this.getFirstSlot() >= 0 && mc.player.tickCount > 300) {
                  mc.player.connection.sendCommand(this.getFirstSlot() + "");
               }

               this.autoWardenPhase = AutoWarden.AutoWardenPhase.SAVE;
            } else {
               if (mc.player.tickCount % 100 == 0 && LevelSearchUtil.isSearchableLevel() && (this.bounds == null || !this.isInsideBounds())) {
                  this.bounds = LevelSearchUtil.getScanBox(mc.player.blockPosition().getY());
               }

               if (mc.player.hasEffect(MobEffects.GLOWING) && this.isPlayerNear(TEXT_210)) {
                  this.searchWarden(false);
               } else {
                  switch (this.autoWardenPhase) {
                     case SAVE:
                        this.tick();
                        break;
                     case TAKE:
                        this.update();
                        break;
                     case COLLECTING:
                        this.tick2();
                        break;
                     case ESCAPE:
                        this.updatePhase();
                  }

                  if (this.shouldAct() && mc.player.tickCount % 15 == 0) {
                     BaritoneBridge.cancelPathing();
                  }
               }
            }
         }
      }
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSoundPacket var2 && mc.player != null) {
         SoundEvent var10 = (SoundEvent)var2.getSound().value();
         String var11 = var10.location().getPath();
         if (var11.contains(WARDEN_ROAR)
            || var11.contains(WARDEN_ANGRY)
            || var11.contains(WARDEN_SONIC)
            || var10 == SoundEvents.WARDEN_ROAR
            || var10 == SoundEvents.WARDEN_ANGRY
            || var10 == SoundEvents.WARDEN_SONIC_BOOM
            || var10 == SoundEvents.WARDEN_SONIC_CHARGE) {
            this.count2 = mc.player.tickCount + 100;
         }
      } else if (var1.getPacket() instanceof ClientboundSystemChatPacket var7) {
         String var9 = var7.content().getString();
         if (var9.contains(POMYANEM_VY_POGIBLI)) {
            this.enabled3 = true;
            if (this.reportitObidchikov.getValue() && mc.player != null && var9.contains(VAS_UBIL)) {
               StringBuilder var4 = new StringBuilder();

               for (MobEffectInstance var6 : mc.player.getActiveEffects()) {
                  var4.append(((MobEffect)var6.getEffect().value()).getDisplayName().getString()).append(' ');
               }

               ChatUtil.sendChatMessage((var4.isEmpty() ? NO : var4.toString().trim()) + "");
               if (!mc.player.hasEffect(MobEffects.GLOWING) && !this.isNearWarden(TEXT_310)) {
                  this.text3 = var9.split(VAS_UBIL2)[1].split(TEXT_410)[0].trim();
               }
            }
         }
      }
   }

   public List<Integer> getIntegerList() {
      return this.integerList;
   }

   private void onContainer(ContainerScreen var1) {
      if (mc.player.tickCount % 2 == 0) {
         boolean var2 = false;
         boolean var3 = false;
         int var4 = 0;

         for (Slot var6 : ((ChestMenu)var1.getMenu()).slots) {
            if (var4 >= 4) {
               return;
            }

            ItemStack var7 = var6.getItem();
            if (var6.container == mc.player.getInventory() && !var7.isEmpty() && (!this.useSpeed.getValue() || !PotionItemHelper.hasEffect(var7))) {
               if (!var2 && PotionItemHelper.isInvisibilityPotion(var7)) {
                  var2 = true;
               } else if (!var3 && var7.is(Items.GOLDEN_CARROT)) {
                  var3 = true;
               } else {
                  this.clickSlot(var1, var6, 0, ContainerInput.QUICK_MOVE);
                  var4++;
               }
            }
         }
      }
   }

   private BlockPos getOrbitPosition(BlockPos var1) {
      double var2 = mc.player.tickCount / TEXT_33 * TEXT_34;
      return new BlockPos(
         LevelSearchUtil.clampX(var1.getX() + (int)(Math.cos(var2) * TEXT_35), this.bounds),
         var1.getY(),
         LevelSearchUtil.clampZ(var1.getZ() + (int)(Math.sin(var2) * TEXT_36), this.bounds)
      );
   }

   private void toggleCandleProtection(boolean var1) {
      for (Block var3 : BuiltInRegistries.BLOCK) {
         if (var3.defaultBlockState().is(BlockTags.CANDLES)) {
            BaritoneBridge.setBlockAvoid(var3, var1);
         }
      }
   }

   private BlockPos findOldest() {
      BlockPos var1 = null;
      long var2 = TEXT_37;

      for (BlockPos var5 : this.wardenTimer.getBlockPosList()) {
         long var6 = this.wardenTimer.getTimerFor(var5);
         if (var6 >= 0L && var6 < var2 && this.hasPathTo(var5) && !this.isNearTracked(var5) && !this.hasNearbyPlayer(var5)) {
            var2 = var6;
            var1 = var5;
         }
      }

      return var1;
   }

   private boolean canSee(BlockPos var1, BlockPos var2) {
      return this.findPlacement(Vec3.atCenterOf(var1).add(0.0, mc.player.getEyeHeight() - TEXT_47, 0.0), var2) != null;
   }

   private boolean isMoving() {
      return mc.player.getDeltaMovement().horizontalDistanceSqr() > TEXT_75;
   }

   private boolean isContainer(BlockPos var1) {
      if (mc.level.getBlockState(var1.below()).is(Blocks.HOPPER)) {
         return true;
      }

      BlockState var2 = mc.level.getBlockState(var1);
      if (var2.hasProperty(BlockStateProperties.CHEST_TYPE) && var2.getValue(BlockStateProperties.CHEST_TYPE) != ChestType.SINGLE) {
         for (Direction var4 : Plane.HORIZONTAL) {
            BlockPos var5 = var1.relative(var4);
            BlockState var6 = mc.level.getBlockState(var5);
            if (var6.is(Blocks.CHEST)
               && var6.hasProperty(BlockStateProperties.CHEST_TYPE)
               && var6.getValue(BlockStateProperties.CHEST_TYPE) != ChestType.SINGLE
               && var6.getValue(BlockStateProperties.CHEST_TYPE) != var2.getValue(BlockStateProperties.CHEST_TYPE)
               && var6.getValue(BlockStateProperties.HORIZONTAL_FACING) == var2.getValue(BlockStateProperties.HORIZONTAL_FACING)
               && mc.level.getBlockState(var5.below()).is(Blocks.HOPPER)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean hasFullArmor(Player var1) {
      for (EquipmentSlot var5 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var6 = var1.getItemBySlot(var5);
         Equippable var7 = (Equippable)var6.get(DataComponents.EQUIPPABLE);
         if (var7 != null && var7.slot().getType() == Type.HUMANOID_ARMOR) {
            return true;
         }
      }

      return false;
   }

   private boolean isWardenNearby() {
      if (mc.player.tickCount >= this.count2) {
         return false;
      }

      for (Entity var2 : mc.level.entitiesForRendering()) {
         if (var2 instanceof Warden var3) {
            double var4 = mc.player.distanceToSqr(var3);
            if (var4 < TEXT_12 && this.isLookingAtWarden(var3) && (var4 < TEXT_13 || this.isWardenApproaching(var3))) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isNearTracked(BlockPos var1) {
      for (BlockPos var3 : this.map2.keySet()) {
         if (var3.distSqr(var1) < TEXT_57) {
            return true;
         }
      }

      return false;
   }

   private void searchWarden(boolean var1) {
      this.closeContainerIfOpen();
      this.selectEmptySlot();
      BlockPos var2 = null;
      double var3 = TEXT_22;
      int var5 = mc.player.blockPosition().getY();

      for (int var6 = 0; var6 < 360; var6 += 30) {
         int var7 = LevelSearchUtil.clampX((int)(mc.player.getX() + Math.cos(Math.toRadians(var6)) * TEXT_23), this.bounds);
         int var8 = LevelSearchUtil.clampZ((int)(mc.player.getZ() + Math.sin(Math.toRadians(var6)) * TEXT_24), this.bounds);
         double var9 = this.getNearestDistance(var7, var8, var1);
         if (var9 > var3) {
            var3 = var9;
            var2 = new BlockPos(var7, var5, var8);
         }
      }

      this.pathTo(var2);
   }

   private boolean isPlayerNear(double var1) {
      double var3 = var1 * var1;

      for (Player var6 : mc.level.players()) {
         if (var6 != mc.player && mc.player.distanceToSqr(var6) < var3) {
            return true;
         }
      }

      return false;
   }

   private int countPotions() {
      int var1 = 0;

      for (ItemStack var3 : mc.player.getInventory().getNonEquipmentItems()) {
         if (PotionItemHelper.isInvisibilityPotion(var3)) {
            var1++;
         }
      }

      return var1;
   }

   private void tick2() {
      if (!this.shouldEat()) {
         if (this.integerList.size() <= 1) {
            if (mc.player.tickCount % 20 == 0) {
               ChatUtil.sendChatMessage(OSHIBKA_WARDEN_LIST);
            }
         } else {
            if (this.count >= this.integerList.size()) {
               this.count = 1;
            }

            int var1 = this.integerList.get(this.count);
            if (ServerNumberParser.parseServerNumber() != var1) {
               if (mc.player.tickCount % 10 == 0 && mc.player.tickCount > 10) {
                  mc.player.connection.sendCommand(var1 + "");
               }
            } else {
               if (mc.player.tickCount > 5) {
                  this.updatePotion();
               }
            }
         }
      }
   }

   private int applyPriority(int var1) {
      double var2 = this.prioritetyLuta.matchesOption(NIZKIY2) ? TEXT_8 : (this.prioritetyLuta.matchesOption(VYSOKIY2) ? TEXT_9 : 1.0);
      return (int)(var1 * var2);
   }

   private boolean isWardenApproaching(Warden var1) {
      return (mc.player.getX() - var1.getX()) * (var1.getX() - var1.xo) + (mc.player.getZ() - var1.getZ()) * (var1.getZ() - var1.zo) > TEXT_14;
   }

   private boolean needsItem(ItemStack var1) {
      return var1.isEmpty()
         ? false
         : PotionItemHelper.isInvisibilityPotion(var1) && this.countPotions() < 1
            || var1.is(Items.GOLDEN_CARROT) && ItemActionUtil.countItem(Items.GOLDEN_CARROT) < 3
            || this.useSpeed.getValue() && PotionItemHelper.hasEffect(var1) && this.findSlot(PotionItemHelper::hasEffect) < 0;
   }

   private void takeLoot(ContainerScreen var1) {
      if (this.isMoving()) {
         BaritoneBridge.cancelPathing();
      } else if (mc.player.tickCount % 2 == 0) {
         Slot var2 = this.findSlot(var1, false, var1x -> !var1x.isEmpty() && !PotionItemHelper.isGoodPotion(var1x, this.prioritetyLuta.getModuleOption().getText()));
         if (var2 == null) {
            this.closeContainerIfOpen();
         } else {
            this.clickSlot(var1, var2, 0, ContainerInput.QUICK_MOVE);
         }
      }
   }

   private Slot findSlot(ContainerScreen var1, boolean var2, Predicate<ItemStack> var3) {
      for (Slot var5 : ((ChestMenu)var1.getMenu()).slots) {
         if (var5.container == mc.player.getInventory() == var2 && var3.test(var5.getItem())) {
            return var5;
         }
      }

      return null;
   }

   @Override
   public void onDisable() {
      BaritoneBridge.setSetting(ALLOWBREAK, false);
      BaritoneBridge.setSetting(ALLOWPLACE, false);
      BaritoneBridge.setSetting(AVOIDANCE2, false);
      BaritoneBridge.setSetting(MAXFALLHEIGHTNOWATER2, 3);
      this.toggleCandleProtection(false);
      BaritoneBridge.cancelPathing();
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.linearRotationSmoother);
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.linearRotationSmoother2);
      this.enabled22 = false;
      super.onDisable();
   }

   private boolean isInsideBounds() {
      return this.bounds != null
         && mc.player.getX() >= this.bounds.minX
         && mc.player.getX() <= this.bounds.maxX
         && mc.player.getZ() >= this.bounds.minZ
         && mc.player.getZ() <= this.bounds.maxZ;
   }

   @Override
   public void onEnable() {
      int var1 = ServerNumberParser.parseServerNumber();
      if (var1 >= 0) {
         this.integerList.remove(Integer.valueOf(var1));
         this.integerList.add(0, var1);
      }

      this.count = 1;
      this.autoWardenPhase = AutoWarden.AutoWardenPhase.COLLECTING;
      this.map2.clear();
      WardenESP var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getWardenESP();
      if (var2 != null && !var2.isEnabled()) {
         var2.enable();
      }

      ChatUtil.sendChatMessage(SHIFT_PROBEL_BYSTROE);
      BaritoneBridge.setSetting(AVOIDANCE, true);
      BaritoneBridge.setSetting(MAXFALLHEIGHTNOWATER, 256);
      BaritoneBridge.setSetting(TURNSPEED, TEXT_110);
      BaritoneBridge.setSetting(BLOCKFREELOOK, true);
      BaritoneBridge.setSetting(RANDOMLOOKING, 1.0);
      BaritoneBridge.setSetting(RANDOMLOOKING113, 1.0);
      this.toggleCandleProtection(true);
      super.onEnable();
   }

   private boolean hasNearbyPlayer(BlockPos var1) {
      for (Player var3 : mc.level.players()) {
         if (var3 != mc.player && !(var3.distanceToSqr(Vec3.atCenterOf(var1)) >= TEXT_58) && this.hasFullArmor(var3)) {
            return true;
         }
      }

      return false;
   }

   private void update() {
      if (this.enabled3 && this.integerList.size() > 1) {
         this.count++;
         if (this.count >= this.integerList.size()) {
            this.count = 1;
         }

         this.enabled3 = false;
      }

      this.count2 = 0;
      this.map.clear();
      if (this.isOnWardenServer()) {
         this.updatePhase(this.needsSupplies() || this.hasCarriedItem(), false, AutoWarden.AutoWardenPhase.COLLECTING);
      }
   }

   private void stealItems(ContainerScreen var1) {
      if (mc.player.tickCount % 2 == 0) {
         ItemStack var2 = ((ChestMenu)var1.getMenu()).getCarried();
         Predicate<ItemStack> var3 = var1x -> var1x.isEmpty() || ItemStack.isSameItemSameComponents(var1x, var2);
         if (!var2.isEmpty()) {
            if (!this.needsItem(var2)) {
               this.clickSlot(var1, this.findSlot(var1, false, var3), 0, ContainerInput.PICKUP);
            } else {
               this.clickSlot(var1, this.findSlot(var1, true, var3), 1, ContainerInput.PICKUP);
            }
         } else {
            this.clickSlot(var1, this.findSlot(var1, false, this::needsItem), 0, ContainerInput.PICKUP);
         }
      }
   }

   private boolean shouldEat() {
      boolean var1 = this.isWardenNearby();
      if ((
            var1
               || this.countItems() > this.applyPriority(20)
               || mc.player.getFoodData().getFoodLevel() < 8
               || this.map.values().stream().filter(var0 -> var0 >= 2).count() >= TEXT_10 && mc.player.tickCount % 30 == 0
         )
         && mc.player.tickCount > 100) {
         if (var1) {
            this.enabled3 = true;
         }

         this.autoWardenPhase = AutoWarden.AutoWardenPhase.ESCAPE;
         return true;
      } else if (!ServerNumberParser.hasNumber() && this.countItems() > this.applyPriority(8)) {
         this.autoWardenPhase = AutoWarden.AutoWardenPhase.ESCAPE;
         return true;
      } else {
         int var2 = ServerNumberParser.parseServerNumber2();
         if (var2 >= 0 && var2 < 7 && !this.isPlayerNear(TEXT_11) && this.countItems() > this.applyPriority(7)) {
            this.autoWardenPhase = AutoWarden.AutoWardenPhase.ESCAPE;
            return true;
         } else {
            return false;
         }
      }
   }

   private boolean isPlayerNear(BlockPos var1, double var2) {
      double var4 = var2 * var2;

      for (Player var7 : mc.level.players()) {
         if (var7 != mc.player && var7.distanceToSqr(Vec3.atCenterOf(var1)) < var4) {
            return true;
         }
      }

      return false;
   }

   public AutoWarden() {
      super(AUTO_WARDEN, AVTOMATIZIRUET_FARM_VARDENOV, Category.MISC);
      this.useSpeed = new CheckboxSetting(USE_SPEED, false);
      this.reportitObidchikov = new CheckboxSetting(REPORTIT_OBIDCHIKOV, false);
      this.prioritetyLuta = new MultiChoiceSetting(
         PRIORITETY_LUTA, 1, new ModuleOption(NIZKIY), new ModuleOption(SREDNIY), new ModuleOption(VYSOKIY)
      );
      this.integerList = new ArrayList<>();
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.wardenTimer = new WardenTimer();
      this.linearRotationSmoother = new LinearRotationSmoother();
      this.linearRotationSmoother2 = new LinearRotationSmoother();
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacketReceive;
      this.eventListener3 = this::applyRotation;
      this.count = 1;
      this.autoWardenPhase = AutoWarden.AutoWardenPhase.SAVE;
      this.addSettings(this.useSpeed, this.reportitObidchikov, this.prioritetyLuta);
   }

   private int countItems() {
      int var1 = 0;

      for (ItemStack var3 : mc.player.getInventory().getNonEquipmentItems()) {
         if (!var3.isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   private void clickSlot(ContainerScreen var1, Slot var2, int var3, ContainerInput var4) {
      if (var2 != null) {
         mc.gameMode.handleContainerInput(((ChestMenu)var1.getMenu()).containerId, var2.index, var3, var4, mc.player);
      }
   }

   private boolean isNearWarden(double var1) {
      double var3 = var1 * var1;

      for (BlockPos var6 : this.wardenTimer.getBlockPosList()) {
         if (mc.player.distanceToSqr(Vec3.atCenterOf(var6)) <= var3) {
            return true;
         }
      }

      return false;
   }

   private void pathTo(BlockPos var1) {
      if (var1 != null) {
         if (mc.player.tickCount % 10 == 0 || !this.isMoving() && mc.player.tickCount % 5 == 0) {
            BaritoneBridge.pathTo(
               LevelSearchUtil.clampX(var1.getX(), this.bounds), var1.getY(), LevelSearchUtil.clampZ(var1.getZ(), this.bounds)
            );
         }
      }
   }

   private boolean needsSupplies() {
      return this.countPotions() < 1
         || ItemActionUtil.countItem(Items.GOLDEN_CARROT) < 3
         || this.useSpeed.getValue() && this.findSlot(PotionItemHelper::hasEffect) < 0;
   }

   private BlockPos findNearby(boolean var1) {
      BlockPos var2 = mc.player.blockPosition();
      MutableBlockPos var3 = new MutableBlockPos();

      for (int var4 = -4; var4 <= 4; var4++) {
         for (int var5 = -4; var5 <= 4; var5++) {
            for (int var6 = -4; var6 <= 4; var6++) {
               var3.set(var2.getX() + var4, var2.getY() + var5, var2.getZ() + var6);
               if (mc.level.getBlockState(var3).is(Blocks.CHEST) && this.isContainer(var3) == var1 && mc.level.getBlockState(var3.above()).isAir()) {
                  BlockHitResult var7 = mc.level
                     .clip(
                        new ClipContext(
                           mc.player.getEyePosition(),
                           Vec3.atCenterOf(var3),
                           net.minecraft.world.level.ClipContext.Block.COLLIDER,
                           Fluid.NONE,
                           mc.player
                        )
                     );
                  if (var7.getType() == net.minecraft.world.phys.HitResult.Type.BLOCK && var7.getBlockPos().equals(var3)) {
                     return var3.immutable();
                  }
               }
            }
         }
      }

      return null;
   }

   private void updatePotion() {
      MobEffectInstance var1 = mc.player.getEffect(MobEffects.INVISIBILITY);
      boolean var2 = mc.player.hasEffect(MobEffects.GLOWING) || var1 != null && var1.getDuration() >= 400;
      if (!var2 && var1 == null && this.countPotions() < 1 && mc.player.tickCount % 5 == 0 && !ServerNumberParser.hasNumber()) {
         this.autoWardenPhase = AutoWarden.AutoWardenPhase.ESCAPE;
      } else {
         if (!var2) {
            this.usePotion();
         }

         if (!LevelSearchUtil.isSearchableLevel()) {
            if (mc.player.tickCount % 50 == 0) {
               mc.player.connection.sendCommand(HOME);
            }
         } else if (var2) {
            int var3 = this.useSpeed.getValue() && mc.player.getEffect(MobEffects.SPEED) == null ? this.findSlot(PotionItemHelper::hasEffect) : -1;
            if (var3 < 0) {
               this.tick10();
            } else {
               this.rotateToTarget(var3);
            }
         }
      }
   }

   private void selectEmptySlot() {
      if (!mc.player.getMainHandItem().isEmpty()) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (mc.player.getInventory().getItem(var1).isEmpty()) {
               mc.player.getInventory().selected = var1;
               return;
            }
         }

         for (int var2 = 9; var2 < 36; var2++) {
            if (mc.player.getInventory().getItem(var2).isEmpty()) {
               if (mc.player.tickCount % 10 >= 2 && this.isMoving()) {
                  BaritoneBridge.cancelPathing();
               }

               if (mc.player.tickCount % 10 == 4) {
                  mc.gameMode
                     .handleContainerInput(
                        mc.player.inventoryMenu.containerId, var2, mc.player.getInventory().selected, ContainerInput.SWAP, mc.player
                     );
               }

               return;
            }
         }
      }
   }

   private void tick() {
      if (this.getFirstSlot() >= 0
         && ServerNumberParser.parseServerNumber() != this.getFirstSlot()
         && !ServerNumberParser.hasNumber()
         && mc.player.tickCount % 5 == 0
         && mc.player.tickCount > 5) {
         mc.player.connection.sendCommand(this.getFirstSlot() + "");
      }

      if (this.isOnWardenServer()) {
         this.selectEmptySlot();
         this.updatePhase(this.hasPotions(), true, AutoWarden.AutoWardenPhase.TAKE);
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = super.toJson();
      JsonArray var2 = new JsonArray();

      for (int var4 : this.integerList) {
         var2.add(var4);
      }

      var1.add(ANARCHIES, var2);
      return var1;
   }

   private boolean hasPotions() {
      boolean var1 = false;
      boolean var2 = false;

      for (ItemStack var4 : mc.player.getInventory().getNonEquipmentItems()) {
         if (!var4.isEmpty() && (!this.useSpeed.getValue() || !PotionItemHelper.hasEffect(var4))) {
            if (var1 || !PotionItemHelper.isInvisibilityPotion(var4)) {
               if (var2 || !var4.is(Items.GOLDEN_CARROT)) {
                  return true;
               }

               var2 = true;
            } else {
               var1 = true;
            }
         }
      }

      return false;
   }

   private BlockPos findNearbyAir(BlockPos var1) {
      if (var1 == null) {
         return null;
      }

      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            if (var2 != 0 || var3 != 0) {
               BlockPos var4 = var1.offset(var2, 0, var3);
               if (mc.level.getBlockState(var4).isAir()
                  && mc.level.getBlockState(var4.above()).isAir()
                  && !mc.level.getBlockState(var4.below()).isAir()
                  && this.canSee(var4, var1)) {
                  return var4;
               }
            }
         }
      }

      return mc.level.getBlockState(var1.above()).isAir() && mc.level.getBlockState(var1.above(2)).isAir() && this.canSee(var1.above(), var1)
         ? var1.above()
         : null;
   }

   private boolean canPlace(BlockPos var1, int var2) {
      if (var1 != null && !(mc.gui.screen() instanceof ContainerScreen)) {
         Vec3 var3 = mc.player.getEyePosition();
         Vec3 var4 = this.findPlacement(var3, var1);
         if (var4 == null) {
            return false;
         }

         Vec3 var5 = var4.subtract(var3).normalize();
         float var6 = (float)Math.toDegrees(Math.atan2(-var5.x, var5.z));
         float var7 = (float)Math.toDegrees(-Math.asin(Mth.clamp(var5.y, TEXT_61, 1.0)));
         float var8 = mc.player.tickCount + mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         float var9 = (float)(
            (Math.sin(var8 * TEXT_62) * TEXT_63 + Math.sin(var8 * TEXT_64 + TEXT_65) * TEXT_66 + Math.sin(var8 * TEXT_67 + TEXT_68) * TEXT_69) * TEXT_70
         );
         this.linearRotationSmoother.setTarget(var6 + var9, Mth.clamp(var7 + var9 / TEXT_71, TEXT_72, TEXT_73));
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.linearRotationSmoother, 3, 1);
         if (mc.player.tickCount % var2 == 0 && !(Math.hypot(Mth.wrapDegrees(var6 - mc.player.getYRot()), var7 - mc.player.getXRot()) > TEXT_74)
            )
          {
            BlockHitResult var10 = mc.level
               .clip(new ClipContext(var3, var4, net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, mc.player));
            if (var10.getType() == net.minecraft.world.phys.HitResult.Type.BLOCK && var10.getBlockPos().equals(var1)) {
               mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var10);
               mc.player.swing(InteractionHand.MAIN_HAND);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean hasPathTo(BlockPos var1) {
      return this.findNearbyAir(var1) != null;
   }

   private boolean shouldAct() {
      BlockState var1 = mc.level.getBlockState(mc.player.blockPosition());
      BlockState var2 = mc.level.getBlockState(mc.player.blockPosition().below());
      return !var1.is(BlockTags.CANDLES) && !var2.is(BlockTags.CANDLES)
         ? !this.isWardenNearby()
            && this.autoWardenPhase == AutoWarden.AutoWardenPhase.COLLECTING
            && LevelSearchUtil.isSearchableLevel()
            && mc.gui.screen() == null
            && this.isAreaBlocked()
         : true;
   }

   private void updatePhase() {
      if (this.isOnWardenServer()) {
         this.autoWardenPhase = AutoWarden.AutoWardenPhase.SAVE;
      } else if (this.isWardenNearby() && ServerNumberParser.hasNumber()) {
         this.searchWarden(true);
      } else {
         BlockPos var1 = this.findNearest();
         if (!(mc.gui.screen() instanceof ContainerScreen)
            && (var1 == null || this.wardenTimer.getTimerFor(var1) >= 0L || !(mc.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var1)) <= TEXT_20))) {
            if (!ServerNumberParser.hasNumber()) {
               this.autoWardenPhase = AutoWarden.AutoWardenPhase.SAVE;
            } else {
               if (this.countItems() < 23 && !this.isPlayerNear(TEXT_21) && ServerNumberParser.parseServerNumber2() > 16 && var1 != null) {
                  this.tick10();
               } else {
                  this.searchWarden(true);
               }
            }
         } else {
            this.tick10();
         }
      }
   }

   private void rotateToTarget(int var1) {
      this.linearRotationSmoother2.setTarget(mc.player.getYRot(), TEXT_59);
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.linearRotationSmoother2, 10, 1)) {
         this.enabled22 = true;
         if (!(Math.abs(TEXT_60 - mc.player.getXRot()) > 1.0F)) {
            int var2 = mc.player.getInventory().selected;
            if (var1 < 9) {
               ItemActionUtil.selectSlot(var1);
               mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
            } else {
               mc.gameMode.handleContainerInput(0, var1, var2, ContainerInput.SWAP, mc.player);
               ItemActionUtil.selectSlot(var2);
               mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
               mc.gameMode.handleContainerInput(0, var1, var2, ContainerInput.SWAP, mc.player);
            }

            ItemActionUtil.selectSlot(var2);
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation(this.linearRotationSmoother2);
            this.enabled22 = false;
         }
      }
   }

   private void usePotion() {
      int var1 = this.findSlot(PotionItemHelper::isInvisibilityPotion);
      if (var1 >= 0 && mc.player.tickCount > 20) {
         this.rotateToTarget(var1);
      }
   }

   private BlockPos findNearest() {
      BlockPos var1 = null;
      byte var2 = 99;
      double var3 = amount2;

      for (BlockPos var6 : this.wardenTimer.getBlockPosList()) {
         if (this.hasPathTo(var6) && !this.hasNearbyPlayer(var6)) {
            double var7 = mc.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var6));
            long var9 = this.wardenTimer.getTimerFor(var6);
            if ((!this.isNearTracked(var6) || var9 < 0L && var7 <= TEXT_38) && (var9 >= 0L || this.map.getOrDefault(var6, 0) < 3)) {
               byte var11;
               if (var9 < 0L && var7 <= TEXT_39) {
                  var11 = 0;
               } else if (var9 >= 0L && var9 <= TEXT_40 && var7 <= TEXT_41) {
                  var11 = 1;
               } else if (var9 < 0L && var7 <= TEXT_42) {
                  var11 = 2;
               } else if (var9 >= 0L && var9 <= TEXT_43 && var7 <= TEXT_44) {
                  var11 = 3;
               } else {
                  if (var9 >= 0L) {
                     continue;
                  }

                  var11 = 4;
               }

               double var12 = Vec3.atCenterOf(var6).y - mc.player.getEyeY();
               double var14 = var6.getX() + TEXT_45 - mc.player.getX();
               double var16 = var6.getZ() + TEXT_46 - mc.player.getZ();
               double var18 = var14 * var14 + var16 * var16 + (var12 > 0.0 ? 2 : 1) * var12 * var12;
               if (var11 < var2 || var11 == var2 && var18 < var3) {
                  var2 = var11;
                  var3 = var18;
                  var1 = var6;
               }
            }
         }
      }

      return var1;
   }

   private void tick10() {
      if (mc.gui.screen() instanceof ContainerScreen var9) {
         this.takeLoot(var9);
      } else {
         BlockPos var1 = this.findNearest();
         if (var1 == null) {
            var1 = this.findOldest();
         }

         boolean var10 = var1 != null && this.blockPos != null && !var1.equals(this.blockPos) && this.wardenTimer.getTimerFor(this.blockPos) > TEXT_25;
         if (!var10) {
            this.stopwatch.reset();
         }

         if (!var10 || this.stopwatch.hasElapsed(TEXT_26)) {
            this.blockPos = var1;
         }

         BlockPos var3 = this.blockPos;
         if (var3 == null && mc.player.tickCount % 40 == 0) {
            this.autoWardenPhase = AutoWarden.AutoWardenPhase.ESCAPE;
            this.enabled3 = true;
         } else if (var3 != null) {
            long var4 = this.wardenTimer.getTimerFor(var3);
            if (var4 > TEXT_27 && this.isPlayerNear(var3, TEXT_28)) {
               BlockPos var11 = this.findNearbyAir(var3);
               if (var11 != null) {
                  if (mc.player.distanceToSqr(Vec3.atCenterOf(var11)) > TEXT_29) {
                     this.pathTo(var11);
                  } else {
                     BaritoneBridge.cancelPathing();
                  }
               }
            } else if (var4 > TEXT_30) {
               this.pathTo(this.getOrbitPosition(var3));
            } else {
               double var6 = mc.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var3));
               if (var6 <= TEXT_31) {
                  int var8 = var4 >= 0L ? 1 : 3;
                  if (this.map.getOrDefault(var3, 0) < var8 && this.canPlace(var3, var4 >= 0L ? 6 : 1)) {
                     this.map.merge(var3, 1, Integer::sum);
                  }
               } else {
                  if (var6 > TEXT_32) {
                     this.selectEmptySlot();
                  }

                  this.pathTo(this.findNearbyAir(var3));
               }
            }
         }
      }
   }

   private boolean isAreaBlocked() {
      AABB var1 = mc.player.getBoundingBox().inflate(TEXT_6, 0.0, TEXT_7);

      for (BlockPos var3 : BlockPos.betweenClosed(BlockPos.containing(var1.minX, var1.minY, var1.minZ), BlockPos.containing(var1.maxX, var1.maxY, var1.maxZ))) {
         if (!mc.level.getBlockState(var3).isAir()) {
            return true;
         }
      }

      return false;
   }

   private Vec3 findPlacement(Vec3 var1, BlockPos var2) {
      Vec3 var3 = Vec3.atCenterOf(var2);
      Vec3 var4 = null;
      double var5 = amount3;

      for (double var7 = TEXT_48; var7 <= TEXT_49; var7 += TEXT_56) {
         for (double var9 = TEXT_50; var9 <= TEXT_51; var9 += TEXT_55) {
            for (double var11 = TEXT_52; var11 <= TEXT_53; var11 += TEXT_54) {
               Vec3 var13 = var3.add(var7, var9, var11);
               double var14 = var13.distanceToSqr(var3);
               if (!(var14 >= var5)) {
                  BlockHitResult var16 = mc.level
                     .clip(new ClipContext(var1, var13, net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, mc.player));
                  if (var16.getType() == net.minecraft.world.phys.HitResult.Type.BLOCK && var16.getBlockPos().equals(var2)) {
                     var5 = var14;
                     var4 = var13;
                  }
               }
            }
         }
      }

      return var4;
   }

   private enum AutoWardenPhase {
      SAVE,
      TAKE,
      COLLECTING,
      ESCAPE;
   }
}
