package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Strafe extends Module {
   private final MultiChoiceSetting type;
   private final MultiChoiceSetting mode;
   private final SliderSetting speed;
   private final CheckboxSetting prityagivanie;
   private final CheckboxSetting uskorenieTaymera;
   private final CheckboxSetting bustDamagom;
   private final SliderSetting strengthBusta;
   private final CheckboxSetting bustOtEntiti;
   private final SliderSetting strengthEntiti;
   private final CheckboxSetting predictTarget;
   private final SliderSetting distancePredikta;
   private final CheckboxSetting bustPryzhka;
   private final SliderSetting strengthPryzhka;
   private boolean enabled3;
   private long time;
   private boolean enabled22;
   private final EventListener<AimTargetEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final String STRAFE = "Strafe";
   private static final String BYSTROE_PEREMESCHENIE = "Быстрое перемещение";
   private static final String TYPE4 = "Тип";
   private static final String METAHVH = "MetaHvH";
   private static final String META_STRAFE = "Meta Strafe";
   private static final String MODE = "Режим";
   private static final String SMART = "Smart";
   private static final String CUSTOM = "Custom";
   private static final String SPEED = "Скорость";
   private static final float TEXT_110 = 0.8F;
   private static final float TEXT_210 = 0.3F;
   private static final float TEXT_310 = 1.5F;
   private static final float TEXT_410 = 0.01F;
   private static final String PRITYAGIVANIE = "Притягивание";
   private static final String USKORENIE_TAYMERA = "Ускорение таймера";
   private static final String BUST_DAMAGOM = "Буст с дамагом";
   private static final String STRENGTH_BUSTA = "Сила буста";
   private static final float TEXT_5 = 0.01F;
   private static final String BUST_OT_ENTITI = "Буст от энтити";
   private static final String STRENGTH_ENTITI = "Сила энтити";
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 0.1F;
   private static final float TEXT_8 = 0.01F;
   private static final String PREDICT_TARGET = "Предикт цели";
   private static final String DISTANCE_PREDIKTA = "Дистанция предикта";
   private static final float TEXT_9 = 6.0F;
   private static final float TEXT_10 = 0.1F;
   private static final String BUST_PRYZHKA = "Буст прыжка";
   private static final String STRENGTH_PRYZHKA = "Сила прыжка";
   private static final float TEXT_11 = 1.5F;
   private static final float TEXT_12 = 1.5F;
   private static final float TEXT_13 = 0.05F;
   private static final String METAHVH2 = "MetaHvH";
   private static final float TEXT_14 = 0.19F;
   private static final float TEXT_15 = 0.25F;
   private static final float TEXT_16 = 0.37F;
   private static final float TEXT_17 = 0.46F;
   private static final float TEXT_18 = 0.7F;
   private static final float TEXT_19 = 0.75F;
   private static final float TEXT_20 = 0.05F;
   private static final float TEXT_21 = 0.1F;
   private static final String META_STRAFE2 = "Meta Strafe";
   private static final String SMART2 = "Smart";
   private static final String CUSTOM2 = "Custom";
   private static final float TEXT_22 = 0.2245F;
   private static final float TEXT_23 = 0.0055F;
   private static final double TEXT_24 = 0.004999F;
   private static final float TEXT_25 = 1.03F;
   private static final double TEXT_26 = 0.1;
   private static final double TEXT_27 = 0.08;
   private static final float TEXT_28 = 0.2245F;
   private static final long TEXT_29 = 50L;
   private static final float TEXT_30 = 0.365F;
   private static final float TEXT_31 = 1.65F;
   private static final float TEXT_32 = 1.41F;
   private static final float TEXT_33 = 1.21F;
   private static final float TEXT_34 = 0.66F;
   private static final String SHAR_CHAMPION = "Шар CHAMPION";
   private static final float TEXT_35 = 1.05F;
   private static final String SHAR_KING = "Шар KING";
   private static final float TEXT_36 = 1.1F;
   private static final String SHAR_GOD = "Шар GOD";
   private static final float TEXT_37 = 1.15F;
   private static final String SHAR_YT = "Шар YT";
   private static final String SHAR_HELPER = "Шар HELPER";
   private static final String SHAR_SKOROSTI = "Шар Скорости";
   private static final float TEXT_38 = 1.2F;
   private static final String SHLEM_GLADIATOR = "Шлем GLADIATOR";
   private static final String SHLEM_MAGA = "Шлем Мага";
   private static final float TEXT_39 = 1.15F;
   private static final float TEXT_40 = -45.0F;
   private static final float TEXT_41 = 45.0F;
   private static final float TEXT_42 = 45.0F;
   private static final float TEXT_43 = -45.0F;
   private static final float TEXT_44 = -1.0F;
   private static final float TEXT_45 = 90.0F;
   private static final float TEXT_46 = -45.0F;
   private static final float TEXT_47 = 45.0F;
   private static final float TEXT_48 = 45.0F;
   private static final float TEXT_49 = -45.0F;
   private static final float TEXT_50 = -1.0F;
   private static final float TEXT_51 = 90.0F;
   private static final double TEXT_52 = 2.0;
   private static final double TEXT_53 = 0.199;
   private static final double TEXT_54 = 0.199;
   private static final float TEXT_55 = 90.0F;
   private static final double TEXT_56 = 0.3;
   private static final double TEXT_57 = 0.3;
   private static final double TEXT_58 = 0.3;
   private static final double TEXT_59 = 0.3;
   private static final double TEXT_60 = 0.3;
   private static final double TEXT_61 = 0.1;
   private static final double TEXT_62 = 0.3;
   private static final double TEXT_63 = 0.3;
   private static final double TEXT_64 = 1.1;
   private static final double TEXT_65 = 0.3;
   private static final String META_STRAFE3 = "Meta Strafe";
   private static final String META_STRAFE4 = "Meta Strafe";
   private static final String META_STRAFE5 = "Meta Strafe";
   private static final String META_STRAFE6 = "Meta Strafe";
   private static final String META_STRAFE7 = "Meta Strafe";
   private static final String META_STRAFE8 = "Meta Strafe";
   private static final String META_STRAFE9 = "Meta Strafe";
   private static final String META_STRAFE10 = "Meta Strafe";
   private static final String META_STRAFE11 = "Meta Strafe";
   private static final String META_STRAFE12 = "Meta Strafe";
   private static final String META_STRAFE13 = "Meta Strafe";
   private static final String CUSTOM3 = "Custom";
   private static final String META_STRAFE14 = "Meta Strafe";

   @Override
   public void onDisable() {
      TimerSpeed.setValue(1.0F);
      this.enabled3 = false;
      this.time = 0L;
      this.enabled22 = true;
      super.onDisable();
   }

   private double[] getMoveInput(double var1) {
      Vec2 var3 = mc.player.input.getMoveVector();
      float var4 = var3.y;
      float var5 = var3.x;
      float var6 = this.getYaw();
      if (var4 != 0.0F) {
         if (var5 > 0.0F) {
            var6 += var4 > 0.0F ? TEXT_46 : TEXT_47;
         } else if (var5 < 0.0F) {
            var6 += var4 > 0.0F ? TEXT_48 : TEXT_49;
         }

         var5 = 0.0F;
         if (var4 > 0.0F) {
            var4 = 1.0F;
         } else if (var4 < 0.0F) {
            var4 = TEXT_50;
         }
      }

      double var7 = Math.toRadians(var6 + TEXT_51);
      double var9 = Math.sin(var7);
      double var11 = Math.cos(var7);
      return new double[]{var4 * var1 * var11 + var5 * var1 * var9, var4 * var1 * var9 - var5 * var1 * var11};
   }

   private float getYaw() {
      Aura var1 = this.getAura();
      return this.predictTarget.getValue() && var1 != null && var1.isEnabled() && var1.getEntity() != null ? this.getYawTo(var1.getEntity()) : mc.player.getYRot();
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.type.matchesOption(META_STRAFE2) && mc.player != null && mc.level != null) {
         if (this.mode.matchesOption(SMART2)) {
            this.applyStrafe();
         }

         if (this.mode.matchesOption(CUSTOM2)) {
            if (!RotationUtil.hasMovementInput() || mc.player.isInWater() || mc.player.isFallFlying()) {
               this.enabled3 = mc.player.onGround();
               this.time = 0L;
               this.enabled22 = true;
               if (this.uskorenieTaymera.getValue()) {
                  TimerSpeed.setValue(1.0F);
               }

               return;
            }

            float var2 = this.speed.getValue() - TEXT_22;
            float var3 = this.speed.getValue() - TEXT_23;
            this.applySpeed(var2, var3);
         }

         LivingEntity var8 = this.getAuraTarget();
         if (!mc.player.horizontalCollision
            && !this.isBlocked()
            && mc.player.getEffect(MobEffects.SLOWNESS) == null
            && this.prityagivanie.getValue()
            && var8 == null
            && !this.isInFluidOrFlying()) {
            Vec3 var9 = mc.player.getDeltaMovement();
            mc.player.setDeltaMovement(var9.x, var9.y - TEXT_24, var9.z);
         }

         if (mc.player.getDeltaMovement().y < 0.0 && this.uskorenieTaymera.getValue() && var8 == null && !this.isInFluidOrFlying()) {
            TimerSpeed.setValue(TEXT_25);
         } else if (this.uskorenieTaymera.getValue()) {
            TimerSpeed.setValue(1.0F);
         }

         if (this.bustOtEntiti.getValue() && !this.isInFluidOrFlying()) {
            AABB var10 = mc.player.getBoundingBox().inflate(TEXT_26);
            boolean var4 = false;

            for (Entity var6 : mc.level.entitiesForRendering()) {
               if (var6 != mc.player
                  && !(var6 instanceof ArmorStand)
                  && (var6 instanceof LivingEntity || var6 instanceof Boat)
                  && var10.intersects(var6.getBoundingBox())) {
                  var4 = true;
                  break;
               }
            }

            double[] var11 = this.getMoveInput(TEXT_27 * (var4 ? 1 : 0));
            double var12 = this.strengthEntiti.getValue().floatValue();
            mc.player.push(var11[0] * var12, 0.0, var11[1] * var12);
         }
      }
   }

   public Strafe() {
      super(STRAFE, BYSTROE_PEREMESCHENIE, Category.MOVEMENT);
      this.type = new MultiChoiceSetting(TYPE4, new ModuleOption(METAHVH), new ModuleOption(META_STRAFE));
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(SMART), new ModuleOption(CUSTOM))
         .visibleWhen(() -> this.type.matchesOption(META_STRAFE14));
      this.speed = new SliderSetting(SPEED, TEXT_110, TEXT_210, TEXT_310).setValue4(TEXT_410).visibleWhen(() -> this.type.matchesOption(META_STRAFE13) && this.mode.matchesOption(CUSTOM3));
      this.prityagivanie = new CheckboxSetting(PRITYAGIVANIE, false).visibleWhen(() -> this.type.matchesOption(META_STRAFE12));
      this.uskorenieTaymera = new CheckboxSetting(USKORENIE_TAYMERA, false).visibleWhen(() -> this.type.matchesOption(META_STRAFE11));
      this.bustDamagom = new CheckboxSetting(BUST_DAMAGOM, false).visibleWhen(() -> this.type.matchesOption(META_STRAFE10));
      this.strengthBusta = new SliderSetting(STRENGTH_BUSTA, 1.0F, 1.0F, 2.0F).setValue4(TEXT_5).visibleWhen(() -> this.type.matchesOption(META_STRAFE9) && this.bustDamagom.getValue());
      this.bustOtEntiti = new CheckboxSetting(BUST_OT_ENTITI, false).visibleWhen(() -> this.type.matchesOption(META_STRAFE8));
      this.strengthEntiti = new SliderSetting(STRENGTH_ENTITI, TEXT_6, TEXT_7, 1.0F).setValue4(TEXT_8).visibleWhen(() -> this.type.matchesOption(META_STRAFE7) && this.bustOtEntiti.getValue());
      this.predictTarget = new CheckboxSetting(PREDICT_TARGET, false).visibleWhen(() -> this.type.matchesOption(META_STRAFE6));
      this.distancePredikta = new SliderSetting(DISTANCE_PREDIKTA, 1.0F, 1.0F, TEXT_9).setValue4(TEXT_10).visibleWhen(() -> this.type.matchesOption(META_STRAFE5) && this.predictTarget.getValue());
      this.bustPryzhka = new CheckboxSetting(BUST_PRYZHKA, true).visibleWhen(() -> this.type.matchesOption(META_STRAFE4));
      this.strengthPryzhka = new SliderSetting(STRENGTH_PRYZHKA, TEXT_11, 1.0F, TEXT_12).setValue4(TEXT_13).visibleWhen(() -> this.type.matchesOption(META_STRAFE3) && this.bustPryzhka.getValue());
      this.enabled22 = true;
      this.eventListener = this::handleAimTarget;
      this.eventListener2 = this::onTick;
      this.addSettings(
         this.type,
         this.mode,
         this.speed,
         this.prityagivanie,
         this.uskorenieTaymera,
         this.bustDamagom,
         this.strengthBusta,
         this.bustOtEntiti,
         this.strengthEntiti,
         this.predictTarget,
         this.distancePredikta,
         this.bustPryzhka,
         this.strengthPryzhka
      );
   }

   private void applyStrafe(float var1) {
      Vec2 var2 = mc.player.input.getMoveVector();
      float var3 = var2.y;
      float var4 = var2.x;
      float var5 = this.getYaw();
      if (var3 == 0.0F && var4 == 0.0F) {
         mc.player.setDeltaMovement(0.0, mc.player.getDeltaMovement().y, 0.0);
      } else {
         if (var3 != 0.0F) {
            if (var4 > 0.0F) {
               var5 += var3 > 0.0F ? TEXT_40 : TEXT_41;
            } else if (var4 < 0.0F) {
               var5 += var3 > 0.0F ? TEXT_42 : TEXT_43;
            }

            var4 = 0.0F;
            var3 = var3 > 0.0F ? 1.0F : TEXT_44;
         }

         double var6 = Math.toRadians(var5 + TEXT_45);
         double var8 = var3 * var1 * Math.cos(var6) + var4 * var1 * Math.sin(var6);
         double var10 = var3 * var1 * Math.sin(var6) - var4 * var1 * Math.cos(var6);
         mc.player.setDeltaMovement(var8, mc.player.getDeltaMovement().y, var10);
      }
   }

   private float getYawTo(LivingEntity var1) {
      Vec3 var2 = var1.position();
      double var3 = var2.x - mc.player.getX();
      double var5 = var2.y + var1.getEyeHeight(var1.getPose()) / TEXT_52 - (mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose()));
      double var7 = var2.z - mc.player.getZ();
      Vec3 var9 = new Vec3(var3, var5, var7);
      if (!mc.player.isFallFlying()) {
         boolean var10 = RotationUtil.hasMovementInput();
         boolean var11 = Math.abs(var2.x - var1.xo) > TEXT_53 || Math.abs(var2.z - var1.zo) > TEXT_54;
         if (var10 && var11) {
            float var12 = var1.getYRot();
            float var13 = var1.getXRot();
            double var14 = -Math.sin(Math.toRadians(var12)) * Math.cos(Math.toRadians(var13));
            double var16 = -Math.sin(Math.toRadians(var13));
            double var18 = Math.cos(Math.toRadians(var12)) * Math.cos(Math.toRadians(var13));
            var9 = var9.add(new Vec3(var14, var16, var18).scale(this.distancePredikta.getValue().floatValue()));
         }
      }

      return (float)Math.toDegrees(Math.atan2(var9.z, var9.x)) - TEXT_55;
   }

   private void applySpeed(float var1, float var2) {
      if (this.bustDamagom.getValue() && mc.player.hurtTime > 0) {
         float var3 = this.strengthBusta.getValue();
         var1 *= var3;
         var2 *= var3;
      }

      boolean var8 = mc.player.onGround();
      boolean var4 = mc.options.keyJump.isDown();
      long var5 = System.currentTimeMillis();
      if (var8 && var4 && !this.enabled3) {
         if (this.enabled22) {
            this.enabled22 = false;
         } else {
            this.time = var5 + TEXT_29;
         }
      }

      if (var8 && !var4) {
         this.enabled22 = true;
      }

      if (this.bustPryzhka.getValue() && var5 < this.time) {
         float var7 = this.strengthPryzhka.getValue();
         var2 *= var7;
         var1 *= var7;
      }

      if (var4 && !this.isInFluidOrFlying()) {
         this.applyStrafe(var2);
      }

      if (var8 && !this.isInFluidOrFlying()) {
         this.applyStrafe(var1);
      }

      this.enabled3 = var8 && var4;
   }

   private LivingEntity getAuraTarget() {
      Aura var1 = this.getAura();
      return var1 != null && var1.isEnabled() ? var1.getEntity() : null;
   }

   public void handleAimTarget(AimTargetEvent var1) {
      if (mc.player != null && this.type.matchesOption(METAHVH2)) {
         if (!mc.player.isFallFlying() && (!mc.player.isInWater() || !mc.player.isSwimming()) && RotationUtil.hasMovementInput()) {
            float var2 = TEXT_14;
            MobEffectInstance var3 = mc.player.getEffect(MobEffects.SPEED);
            if (var3 != null) {
               int var4 = var3.getAmplifier();
               switch (var4) {
                  case 0:
                     var2 = TEXT_15;
                     break;
                  case 1:
                     var2 = TEXT_16;
                     break;
                  case 2:
                     var2 = TEXT_17;
                     break;
                  case 3:
                     var2 = TEXT_18;
                     break;
                  default:
                     var2 = TEXT_19 + (var4 - 3) * TEXT_20;
               }
            }

            if (mc.options.keyJump.isDown()) {
               var2 += TEXT_21;
            }

            RotationUtil.applyMotion(var2);
         }
      }
   }

   private void applyStrafe() {
      if (RotationUtil.hasMovementInput() && !mc.player.isInWater() && !mc.player.isFallFlying()) {
         MobEffectInstance var1 = mc.player.getEffect(MobEffects.SPEED);
         MobEffectInstance var2 = mc.player.getEffect(MobEffects.SLOWNESS);
         String var3 = mc.player.getOffhandItem().getHoverName().getString();
         ItemStack var4 = mc.player.getItemBySlot(EquipmentSlot.HEAD);
         String var5 = var4.getHoverName().getString();
         float var6 = this.getSpeedMultiplier(var1, var2, var3, var5);
         this.applySpeed(var6 - TEXT_28, var6);
      } else {
         this.enabled3 = mc.player.onGround();
         this.time = 0L;
         this.enabled22 = true;
      }
   }

   private boolean isInFluidOrFlying() {
      return mc.player.isInWater() || mc.player.isInLava() || mc.player.isFallFlying();
   }

   private boolean isBlocked() {
      if (mc.level != null && mc.player != null) {
         double var1 = mc.player.getX();
         double var3 = mc.player.getY();
         double var5 = mc.player.getZ();
         double var7 = mc.player.getBbHeight();
         AABB var9 = new AABB(var1 - TEXT_56, var3, var5 - TEXT_57, var1 + TEXT_58, var3 + var7, var5 + TEXT_59);
         AABB var10 = new AABB(var1 - TEXT_60, var3 + var7 + TEXT_61, var5 - TEXT_62, var1 + TEXT_63, var3 + var7 + TEXT_64, var5 + TEXT_65);
         boolean var11 = true;

         for (VoxelShape var13 : mc.level.getBlockCollisions(mc.player, var9)) {
            if (!var13.isEmpty()) {
               var11 = false;
               break;
            }
         }

         boolean var15 = false;

         for (VoxelShape var14 : mc.level.getBlockCollisions(mc.player, var10)) {
            if (!var14.isEmpty()) {
               var15 = true;
               break;
            }
         }

         return var11 && var15;
      } else {
         return false;
      }
   }

   private float getSpeedMultiplier(MobEffectInstance var1, MobEffectInstance var2, String var3, String var4) {
      float var5 = TEXT_30;
      if (var1 != null) {
         int var6 = var1.getAmplifier();
         if (var6 == 2) {
            var5 *= TEXT_31;
         } else if (var6 == 1) {
            var5 *= TEXT_32;
         } else if (var6 == 0) {
            var5 *= TEXT_33;
         }
      }

      if (var2 != null) {
         var5 *= TEXT_34;
      }

      if (var3 != null) {
         if (var3.contains(SHAR_CHAMPION)) {
            var5 *= TEXT_35;
         }

         if (var3.contains(SHAR_KING)) {
            var5 *= TEXT_36;
         }

         if (var3.contains(SHAR_GOD)) {
            var5 *= TEXT_37;
         }

         if (var3.contains(SHAR_YT) || var3.contains(SHAR_HELPER) || var3.contains(SHAR_SKOROSTI)) {
            var5 *= TEXT_38;
         }
      }

      if (var4 != null && (var4.contains(SHLEM_GLADIATOR) || var4.contains(SHLEM_MAGA))) {
         var5 *= TEXT_39;
      }

      return var5;
   }

   private Aura getAura() {
      return DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null
         ? DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura()
         : null;
   }
}
