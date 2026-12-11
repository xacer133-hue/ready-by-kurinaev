package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.MotionEvent;
import dev.dimasik.client.system.SpeedEvent;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.RotationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.phys.Vec3;

public class Speed extends Module {
   public final Map<Entity, Vec3> map = new HashMap<>();
   private final MultiChoiceSetting mod;
   private final SliderSetting speed;
   private final SliderSetting speed2;
   private final SliderSetting holyworldSpeed;
   private final CheckboxSetting autoJump;
   private final MultiChoiceSetting hvhMode;
   private final SliderSetting hvhSpeed;
   private final CheckboxSetting hvhBustDamagom;
   private final SliderSetting hvhValueBusta;
   private final SliderSetting hvhDlitelnostBusta;
   private final SliderSetting vanilaSpeed;
   private int count;
   private int count2;
   private long time;
   private double amount;
   private double amount2;
   private boolean enabled3;
   private int count3;
   private final EventListener<RotationRequest> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<PacketReceiveEvent> eventListener3;
   private final EventListener<AimTargetEvent.AimTargetUpdateEvent> eventListener4;
   private final EventListener<SpeedEvent> eventListener5;
   private final EventListener<MotionEvent> eventListener6;
   private static final String SPEED = "Speed";
   private static final String USKORYAET_SPEED_PEREDVIZHENIYA = "Ускоряет скорость передвижения";
   private static final String MOD = "Мод";
   private static final String GRIM_72 = "Grim 72";
   private static final String GRIM_KOLIZZIYA = "Grim колиззия";
   private static final String METAHVH = "MetaHvH";
   private static final String HVH = "HVH";
   private static final String VANILA = "Vanila";
   private static final String SPEED2 = "Скорость";
   private static final float TEXT_110 = 0.4F;
   private static final float TEXT_210 = 0.1F;
   private static final String SPEED_2 = "Скорость 2";
   private static final float TEXT_310 = 3.4F;
   private static final float TEXT_410 = 5.0F;
   private static final float TEXT_5 = 0.1F;
   private static final String HOLYWORLD_SPEED = "HolyWorld скорость";
   private static final float TEXT_6 = 1.6F;
   private static final float TEXT_7 = 0.8F;
   private static final float TEXT_8 = 3.0F;
   private static final float TEXT_9 = 0.05F;
   private static final String AUTO_JUMP = "Авто прыжок";
   private static final String HVH_MODE = "HVH режим";
   private static final String DEFAULT = "Default";
   private static final String CUSTOM = "Custom";
   private static final String HVH_SPEED = "HVH скорость";
   private static final float TEXT_10 = 0.2F;
   private static final float TEXT_11 = 0.2F;
   private static final float TEXT_12 = 1.05F;
   private static final float TEXT_13 = 0.01F;
   private static final String HVH_BUST_DAMAGOM = "HVH буст с дамагом";
   private static final String HVH_VALUE_BUSTA = "HVH значение буста";
   private static final float TEXT_14 = 0.7F;
   private static final float TEXT_15 = 0.1F;
   private static final float TEXT_16 = 5.0F;
   private static final float TEXT_17 = 0.1F;
   private static final String HVH_DLITELNOST_BUSTA = "HVH длительность буста";
   private static final float TEXT_18 = 700.0F;
   private static final float TEXT_19 = 100.0F;
   private static final float TEXT_20 = 2000.0F;
   private static final float TEXT_21 = 100.0F;
   private static final String VANILA_SPEED = "Vanila скорость";
   private static final float TEXT_22 = 0.5F;
   private static final float TEXT_23 = 0.3F;
   private static final float TEXT_24 = 0.1F;
   private static final String HVH2 = "HVH";
   private static final String METAHVH2 = "MetaHvH";
   private static final String GRIM_KOLIZZIYA2 = "Grim колиззия";
   private static final double TEXT_25 = 0.35;
   private static final double TEXT_26 = 0.067;
   private static final double TEXT_27 = 5.0;
   private static final double TEXT_28 = 0.067;
   private static final String CUSTOM2 = "Custom";
   private static final float TEXT_29 = 0.49665F;
   private static final float TEXT_30 = 0.41598004F;
   private static final float TEXT_31 = 0.43F;
   private static final float TEXT_32 = 0.36F;
   private static final float TEXT_33 = 0.2924F;
   private static final float TEXT_34 = 0.24480002F;
   private static final float TEXT_35 = 0.835F;
   private static final float TEXT_36 = 1.435F;
   private static final float TEXT_37 = 10.0F;
   private static final float TEXT_38 = 1.3F;
   private static final String SHAR_GERAKLA_2 = "Шар Геракла 2";
   private static final String SHAR_CHAMPION = "Шар CHAMPION";
   private static final String SHAR_GOD = "Шар GOD";
   private static final String TALISMAN_VENOMA = "Талисман Венома";
   private static final String KUBIK_RUBIK = "КУБИК-РУБИК";
   private static final double TEXT_39 = 3.0;
   private static final double TEXT_40 = 3.5;
   private static final String ATTRIBUTEMODIFIERS = "AttributeModifiers";
   private static final String ATTRIBUTENAME = "AttributeName";
   private static final String AMOUNT = "Amount";
   private static final double TEXT_41 = 3.0;
   private static final double TEXT_42 = 3.5;
   private static final String MINECRAFT_GENERIC_ARMOR = "minecraft:generic.armor";
   private static final String MINECRAFT_ARMOR = "minecraft:armor";
   private static final String GENERIC_ARMOR = "generic.armor";
   private static final String ARMOR = ":armor";
   private static final String ARMOR2 = ".armor";
   private static final float TEXT_43 = 0.452154F;
   private static final float TEXT_44 = 0.520174F;
   private static final float TEXT_45 = 0.591416F;
   private static final float TEXT_46 = 0.358F;
   private static final float TEXT_47 = 0.358F;
   private static final double TEXT_48 = 20.0;
   private static final float TEXT_49 = -45.0F;
   private static final float TEXT_50 = 45.0F;
   private static final float TEXT_51 = 45.0F;
   private static final float TEXT_52 = -45.0F;
   private static final float TEXT_53 = -1.0F;
   private static final float TEXT_54 = 90.0F;
   private static final float TEXT_55 = 90.0F;
   private static final String VANILA2 = "Vanila";
   private static final double amount3 = 1.0E-4;
   private static final double TEXT_56 = 0.97;
   private static final double TEXT_57 = 0.7;
   private static final double TEXT_58 = 0.02;
   private static final double TEXT_59 = 0.08;
   private static final String GRIM_722 = "Grim 72";
   private static final String HOLYWORLD = "HolyWorld";
   private static final String GRIM_723 = "Grim 72";
   private static final double TEXT_60 = 0.03;
   private static final double TEXT_61 = 0.03;
   private static final double TEXT_62 = 0.085;
   private static final double TEXT_63 = 0.03;
   private static final double TEXT_64 = -0.08;
   private static final String GRIM_724 = "Grim 72";
   private static final String HOLYWORLD2 = "HolyWorld";
   private static final String GRIM_725 = "Grim 72";
   private static final String HVH3 = "HVH";
   private static final String GRIM_726 = "Grim 72";
   private static final String HOLYWORLD3 = "HolyWorld";
   private static final String GRIM_727 = "Grim 72";
   private static final String HOLYWORLD4 = "HolyWorld";
   private static final String VANILA3 = "Vanila";
   private static final String HVH4 = "HVH";
   private static final String HVH5 = "HVH";
   private static final String HVH6 = "HVH";
   private static final String HVH7 = "HVH";
   private static final String CUSTOM3 = "Custom";
   private static final String HVH8 = "HVH";
   private static final String METAHVH3 = "MetaHvH";
   private static final String HOLYWORLD5 = "HolyWorld";
   private static final String GRIM_728 = "Grim 72";
   private static final String GRIM_729 = "Grim 72";

   @Override
   public void onDisable() {
      this.reset32();
   }

   private boolean isDisabled() {
      return mc.player == null
         || !this.mod.matchesOption(GRIM_727) && !this.mod.matchesOption(HOLYWORLD4)
         || mc.level == null
         || mc.getConnection() == null
         || !RotationUtil.hasMovementInput()
         || mc.player.isPassenger()
         || mc.player.getAbilities().flying;
   }

   private boolean canBoost() {
      return mc.player != null
         && mc.level != null
         && mc.getConnection() != null
         && RotationUtil.hasMovementInput()
         && !mc.player.isPassenger()
         && !mc.player.getAbilities().flying
         && this.hasElytra();
   }

   private void reset() {
      this.count3 = 0;
      this.restoreSlot();
   }

   public Speed() {
      super(SPEED, USKORYAET_SPEED_PEREDVIZHENIYA, Category.MOVEMENT);
      this.mod = new MultiChoiceSetting(
         MOD,
         new ModuleOption(GRIM_72),
         new ModuleOption(GRIM_KOLIZZIYA),
         new ModuleOption(METAHVH),
         new ModuleOption(HVH),
         new ModuleOption(VANILA)
      );
      this.speed = new SliderSetting(SPEED2, TEXT_110, 0.0F, 2.0F).setValue4(TEXT_210).visibleWhen(() -> this.mod.matchesOption(GRIM_729));
      this.speed2 = new SliderSetting(SPEED_2, TEXT_310, 1.0F, TEXT_410).setValue4(TEXT_5).visibleWhen(() -> this.mod.matchesOption(GRIM_728));
      this.holyworldSpeed = new SliderSetting(HOLYWORLD_SPEED, TEXT_6, TEXT_7, TEXT_8).setValue4(TEXT_9).visibleWhen(() -> this.mod.matchesOption(HOLYWORLD5));
      this.autoJump = new CheckboxSetting(AUTO_JUMP, true).visibleWhen(() -> this.mod.matchesOption(METAHVH3));
      this.hvhMode = new MultiChoiceSetting(HVH_MODE, new ModuleOption(DEFAULT), new ModuleOption(CUSTOM))
         .visibleWhen(() -> this.mod.matchesOption(HVH8));
      this.hvhSpeed = new SliderSetting(HVH_SPEED, TEXT_10, TEXT_11, TEXT_12)
         .setValue4(TEXT_13)
         .visibleWhen(() -> this.mod.matchesOption(HVH7) && this.hvhMode.matchesOption(CUSTOM3));
      this.hvhBustDamagom = new CheckboxSetting(HVH_BUST_DAMAGOM, false).visibleWhen(() -> this.mod.matchesOption(HVH6));
      this.hvhValueBusta = new SliderSetting(HVH_VALUE_BUSTA, TEXT_14, TEXT_15, TEXT_16).setValue4(TEXT_17).visibleWhen(() -> this.mod.matchesOption(HVH5) && this.hvhBustDamagom.getValue());
      this.hvhDlitelnostBusta = new SliderSetting(HVH_DLITELNOST_BUSTA, TEXT_18, TEXT_19, TEXT_20).setValue4(TEXT_21).visibleWhen(() -> this.mod.matchesOption(HVH4) && this.hvhBustDamagom.getValue());
      this.vanilaSpeed = new SliderSetting(VANILA_SPEED, TEXT_22, TEXT_23, 2.0F).setValue4(TEXT_24).visibleWhen(() -> this.mod.matchesOption(VANILA3));
      this.count2 = -1;
      this.eventListener = this::onRotationRequest;
      this.eventListener2 = this::tick;
      this.eventListener3 = this::onPacketReceive;
      this.eventListener4 = this::onAimTarget;
      this.eventListener5 = this::applyMode;
      this.eventListener6 = this::applyMotion;
      this.addSettings(
         this.mod,
         this.speed,
         this.speed2,
         this.holyworldSpeed,
         this.autoJump,
         this.hvhMode,
         this.hvhSpeed,
         this.hvhBustDamagom,
         this.hvhValueBusta,
         this.hvhDlitelnostBusta,
         this.vanilaSpeed
      );
   }

   private double getSpeed(Entity var1) {
      Vec3 var2 = var1.position();
      Vec3 var3 = this.map.put(var1, var2);
      if (var3 == null) {
         return 0.0;
      }

      double var4 = var2.x - var3.x;
      double var6 = var2.z - var3.z;
      return Math.sqrt(var4 * var4 + var6 * var6) * TEXT_48;
   }

   private boolean hasElytra() {
      return mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) || this.findElytraSlot() != -1;
   }

   public static void setTimerSpeed(float var0) {
      TimerSpeed.setValue(var0);
   }

   private void boostElytra() {
      if (this.canBoost() && !mc.player.isFallFlying() && !mc.player.onGround() && !(mc.player.getDeltaMovement().y >= 0.0) && this.count3 <= 0) {
         int var1 = this.findElytraSlot();
         if (mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            mc.getConnection().send(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
            this.count3 = 4;
         } else if (var1 != -1) {
            if (this.count2 == -1) {
               this.count2 = mc.player.getInventory().getSelectedSlot();
            }

            if (mc.player.getInventory().getSelectedSlot() != var1) {
               mc.player.getInventory().setSelectedSlot(var1);
            } else {
               mc.getConnection()
                  .send(
                     new ServerboundPlayerActionPacket(
                        net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN
                     )
                  );
               mc.getConnection().send(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
               mc.getConnection()
                  .send(
                     new ServerboundPlayerActionPacket(
                        net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN
                     )
                  );
               this.restoreSlot();
               this.count3 = 4;
            }
         }
      }
   }

   private int findElytraSlot() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (mc.player.getInventory().getItem(var1).is(Items.ELYTRA)) {
            return var1;
         }
      }

      return -1;
   }

   private boolean isArmorName(String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
      return var2.equals(MINECRAFT_GENERIC_ARMOR) || var2.equals(MINECRAFT_ARMOR) || var2.equals(GENERIC_ARMOR) || var2.endsWith(ARMOR) || var2.endsWith(ARMOR2);
   }

   private void update() {
      if (!this.canBoost()) {
         this.reset();
      } else {
         if (this.count3 > 0) {
            this.count3--;
         }

         if (mc.player.isFallFlying()) {
            Vec3 var1 = mc.player.getViewVector(1.0F);
            double var2 = this.holyworldSpeed.getValue().floatValue();
            mc.player.setDeltaMovement(var1.x * var2, Math.min(var1.y * var2, TEXT_64), var1.z * var2);
         }
      }
   }

   public void onPacketReceive(PacketReceiveEvent var1) {
      if (this.mod.matchesOption(HVH3)
         && this.hvhBustDamagom.getValue()
         && var1.getPacket() instanceof ClientboundSetEntityMotionPacket var2
         && mc.player != null
         && var2.id() == mc.player.getId()) {
         this.time = System.currentTimeMillis();
      }

      if (!this.isDisabled()) {
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            if (this.mod.matchesOption(GRIM_726)) {
               if (this.count % 2 == 1) {
                  this.count++;
               }

               setTimerSpeed(1.0F);
            } else if (this.mod.matchesOption(HOLYWORLD3)) {
               this.count3 = 5;
               this.restoreSlot();
            }
         }
      }
   }

   public void tick(PlayerTickEvent var1) {
      if (this.mod.matchesOption(HVH2)) {
         this.applySpeed();
      } else if (this.mod.matchesOption(METAHVH2)) {
         this.applySpeed2();
      } else if (this.mod.matchesOption(GRIM_KOLIZZIYA2)) {
         if (mc.player != null && mc.level != null && RotationUtil.hasMovementInput()) {
            double var2 = TEXT_25;
            List var4 = mc.level
               .getEntities(
                  mc.player, mc.player.getBoundingBox().inflate(var2), var0 -> var0.isAlive() && (var0 instanceof Player || var0 instanceof Boat)
               );
            if (!var4.isEmpty()) {
               double var5 = TEXT_26;

               for (Entity var8 : (Iterable<Entity>) (Iterable) var4) {
                  if (var8 instanceof Player) {
                     double var9 = this.getSpeed(var8);
                     if (var9 >= TEXT_27) {
                        var5 = TEXT_28;
                        break;
                     }
                  }
               }

               double[] var11 = this.computeMotion(var5);
               mc.player.push(var11[0], 0.0, var11[1]);
            }
         }
      }
   }

   private void restoreSlot() {
      if (this.count2 != -1 && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(this.count2);
      }

      this.count2 = -1;
   }

   private double[] getStrafe(double var1, double var3) {
      Aura var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      return var5 != null && var5.isRotationActive() ? var5.computeAngles(var1, var3) : new double[]{var1, var3};
   }

   @Override
   public void onEnable() {
      this.reset32();
   }

   private void applyMotion(MotionEvent var1) {
      if (this.mod.matchesOption(VANILA2) && mc.player != null && mc.level != null) {
         if (!mc.player.getAbilities().flying && !mc.player.isFallFlying() && !mc.player.isPassenger()) {
            Vec3 var2 = var1.getPosition();
            if (!RotationUtil.hasMovementInput()) {
               this.enabled3 = false;
               if (mc.player.onGround()) {
                  var1.setPosition3(new Vec3(0.0, var2.y, 0.0));
               }
            } else {
               double var3 = RotationUtil.getMoveAngle(true);
               double var5 = this.vanilaSpeed.getValue().floatValue();
               double var7 = -Math.sin(var3);
               double var9 = Math.cos(var3);
               double var11 = var7 * var5;
               double var13 = var9 * var5;
               boolean var15 = mc.player.isInWater() || mc.player.isInLava();
               if (!mc.player.onGround() || var15) {
                  double var16 = this.enabled3 ? this.amount : var2.x;
                  double var18 = this.enabled3 ? this.amount2 : var2.z;
                  double var20 = Math.hypot(var16, var18);
                  double var22 = var20 < amount3 ? 1.0 : (var16 * var7 + var18 * var9) / var20;
                  double var24 = var15 ? TEXT_56 : TEXT_57;
                  double var26 = var15 ? TEXT_58 : TEXT_59;
                  if (var22 < var24) {
                     double var28 = var11 - var16;
                     double var30 = var13 - var18;
                     double var32 = Math.hypot(var28, var30);
                     if (var32 > var26) {
                        var11 = var16 + var28 / var32 * var26;
                        var13 = var18 + var30 / var32 * var26;
                     }
                  }
               }

               this.enabled3 = true;
               double[] var36 = this.getStrafe(var11, var13);
               var11 = var36[0];
               var13 = var36[1];
               this.amount = var11;
               this.amount2 = var13;
               mc.player.setDeltaMovement(var11, mc.player.getDeltaMovement().y, var13);
               var1.setPosition3(new Vec3(var11, var2.y, var13));
            }
         } else {
            this.enabled3 = false;
         }
      }
   }

   private void reset32() {
      this.restoreSlot();
      this.count = 0;
      this.count3 = 0;
      this.enabled3 = false;
      setTimerSpeed(1.0F);
   }

   private void applySpeed2() {
      if (mc.player != null && mc.level != null && !mc.player.getAbilities().flying) {
         MobEffectInstance var2 = mc.player.getEffect(MobEffects.SPEED);
         float var1;
         if (var2 != null) {
            if (var2.getAmplifier() == 0) {
               var1 = TEXT_43;
            } else if (var2.getAmplifier() == 1) {
               var1 = TEXT_44;
            } else if (var2.getAmplifier() >= 2) {
               var1 = TEXT_45;
            } else {
               var1 = TEXT_46;
            }
         } else {
            var1 = TEXT_47;
         }

         if (!mc.player.isFallFlying() && !mc.player.isInWater() && !mc.player.isEyeInFluid(FluidTags.WATER) && !mc.player.onGround()) {
            RotationUtil.stopMovement(var1);
         }

         if (this.autoJump.getValue() && RotationUtil.hasMovementInput() && mc.player.onGround() && !mc.options.keyJump.isDown()) {
            mc.player.jumpFromGround();
         }
      }
   }

   public void onRotationRequest(RotationRequest var1) {
   }

   private boolean hasSpeedHead() {
      ItemStack var1 = mc.player.getItemBySlot(EquipmentSlot.HEAD);
      if (!var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         ItemAttributeModifiers var2 = (ItemAttributeModifiers)var1.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (var2 != null) {
            for (Entry var4 : var2.modifiers()) {
               if (this.isArmorName(var4.attribute().unwrapKey().map(var0 -> var0.identifier().toString()).orElse(""))) {
                  double var5 = var4.modifier().amount();
                  if (var5 == TEXT_39 || var5 == TEXT_40) {
                     return true;
                  }
               }
            }
         }

         CustomData var11 = (CustomData)var1.get(DataComponents.CUSTOM_DATA);
         if (var11 == null) {
            return false;
         }

         Optional var12 = var11.copyTag().getList(ATTRIBUTEMODIFIERS);
         if (var12.isEmpty()) {
            return false;
         }

         for (Tag var6 : (ListTag)var12.get()) {
            if (var6 instanceof CompoundTag var7) {
               String var8 = var7.getString(ATTRIBUTENAME).orElse("");
               double var9 = var7.getDouble(AMOUNT).orElse(0.0);
               if (this.isArmorName(var8) && (var9 == TEXT_41 || var9 == TEXT_42)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void onAimTarget(AimTargetEvent.AimTargetUpdateEvent var1) {
      if (this.isDisabled() && this.mod.matchesOption(GRIM_724)) {
         this.reset32();
      } else if (this.mod.matchesOption(HOLYWORLD2)) {
         this.boostElytra();
      } else {
         if (this.mod.matchesOption(GRIM_725) && this.count % 2 == 0) {
            setTimerSpeed(this.speed.getValue());
            mc.getConnection().send(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
            mc.getConnection().send(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
         }
      }
   }

   private void applySpeed() {
      if (mc.player != null && mc.level != null && !mc.player.getAbilities().flying && !mc.player.isFallFlying()) {
         MobEffectInstance var2 = mc.player.getEffect(MobEffects.SPEED);
         MobEffectInstance var3 = mc.player.getEffect(MobEffects.SLOWNESS);
         String var4 = mc.player.getOffhandItem().getHoverName().getString();
         boolean var5 = this.hasSpeedItem(var4);
         float var1;
         if (this.hvhMode.matchesOption(CUSTOM2)) {
            var1 = this.hvhSpeed.getValue();
         } else if (var2 != null && var2.getAmplifier() == 2) {
            var1 = var5 ? TEXT_29 : TEXT_30;
         } else if (var2 != null && var2.getAmplifier() == 1) {
            var1 = var5 ? TEXT_31 : TEXT_32;
         } else {
            var1 = var5 ? TEXT_33 : TEXT_34;
         }

         if (var3 != null) {
            var1 *= TEXT_35;
         }

         if (!mc.player.onGround()) {
            var1 *= TEXT_36;
         }

         if (this.hvhBustDamagom.getValue() && System.currentTimeMillis() - this.time <= this.hvhDlitelnostBusta.getValue().longValue()) {
            var1 += this.hvhValueBusta.getValue() / TEXT_37;
         }

         if (this.hasSpeedHead()) {
            var1 /= TEXT_38;
         }

         RotationUtil.applyMotion(var1);
      }
   }

   private double[] computeMotion(double var1) {
      float var3 = mc.player.zza;
      float var4 = mc.player.xxa;
      float var5 = mc.player.getYRot();
      if (var3 != 0.0F) {
         if (var4 > 0.0F) {
            var5 += var3 > 0.0F ? TEXT_49 : TEXT_50;
         } else if (var4 < 0.0F) {
            var5 += var3 > 0.0F ? TEXT_51 : TEXT_52;
         }

         var4 = 0.0F;
         if (var3 > 0.0F) {
            var3 = 1.0F;
         } else if (var3 < 0.0F) {
            var3 = TEXT_53;
         }
      }

      double var6 = Math.sin(Math.toRadians(var5 + TEXT_54));
      double var8 = Math.cos(Math.toRadians(var5 + TEXT_55));
      double var10 = var3 * var1 * var8 + var4 * var1 * var6;
      double var12 = var3 * var1 * var6 - var4 * var1 * var8;
      return new double[]{var10, var12};
   }

   public void applyMode(SpeedEvent var1) {
      if (this.isDisabled() && this.mod.matchesOption(GRIM_722)) {
         this.reset32();
      } else if (this.mod.matchesOption(HOLYWORLD)) {
         this.update();
      } else {
         if (this.mod.matchesOption(GRIM_723)) {
            setTimerSpeed(this.speed2.getValue());
            if (this.count > 3) {
               double var2 = TEXT_60;
               if (this.count % 2 == 0) {
                  mc.player.setDeltaMovement(mc.player.getDeltaMovement().add(0.0, TEXT_61, 0.0));
                  var2 = mc.player.onGround() ? TEXT_62 : TEXT_63;
               }

               double var4 = Math.toRadians(RotationUtil.getMoveAngle(false));
               double var6 = RotationUtil.getDirection()[0];
               double var8 = RotationUtil.getDirection()[1];
               mc.player.setDeltaMovement(mc.player.getDeltaMovement().add(var6 * var2, 0.0, var8 * var2));
            }

            this.count++;
         }
      }
   }

   private boolean hasSpeedItem(String var1) {
      return var1.contains(SHAR_GERAKLA_2) || var1.contains(SHAR_CHAMPION) || var1.contains(SHAR_GOD) || var1.contains(TALISMAN_VENOMA) || var1.contains(KUBIK_RUBIK);
   }
}
