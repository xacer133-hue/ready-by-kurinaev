package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.ElytraTarget;
import lombok.Generated;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class AttackConditionChecker implements MinecraftAccess {
   private static int count = 0;
   private static final float TEXT_1 = 6.0F;
   private static final String PEREGNAL = "Перегнал";
   private static final float TEXT_2 = 1.5F;
   private static final float TEXT_3 = 0.92F;
   private static final float TEXT_4 = 6.0F;
   private static final String PEREGNAL2 = "Перегнал";
   private static final double TEXT_5 = 2.0;
   private static final float TEXT_6 = 1.5F;
   private static final float TEXT_7 = 0.92F;
   private static final double amount = -1.0E-5;
   private static final double TEXT_8 = 0.08;
   private static final double TEXT_9 = 0.98;
   private static final double TEXT_10 = 0.99;
   private static final double TEXT_11 = 0.98;
   private static final double TEXT_12 = 0.99;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static boolean canAttack(LivingEntity var0, boolean var1, boolean var2, boolean var3, boolean var4, float var5, boolean var6, boolean var7) {
      ElytraTarget var8 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled()) {
         var5 = TEXT_1;
      }

      boolean var9 = var4 && var0.isFallFlying() && var8.getBitKogda().matchesOption(PEREGNAL) && RotationMath.getEntitySpeed(var0) > var8.getPrediktitOtBps().getValue().floatValue()
         ? Math.sqrt(mc.player.distanceToSqr(var8.adjustTarget(var0, var0.position().add(0.0, var0.getBbHeight() / 2.0F, 0.0)))) <= var5
         : mc.player.distanceTo(var0) <= var5;
      boolean var10 = !var7 || DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount() >= count;
      boolean var11 = var9;
      boolean var12 = mc.player.getAttackStrengthScale(TEXT_2) > TEXT_3;
      boolean var13 = mc.player.isInWater() && !mc.options.keyJump.isDown();
      boolean var14 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled();
      boolean var15 = mc.player.fallDistance > 0.0
         || ((WebStateAccessor)mc.player).dimas$isInWeb()
         || !var1
         || var2 && mc.player.onGround() && !mc.options.keyJump.isDown();
      boolean var16 = mc.player.hasEffect(MobEffects.LEVITATION) || mc.player.hasEffect(MobEffects.BLINDNESS);
      boolean var17 = mc.player.isInLava() || mc.player.onClimbable() || mc.player.getAbilities().flying;
      boolean var18 = !var6
         || VisibilityChecker.canSeeEntity(
            mc.player.getViewYRot(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true)),
            mc.player.getViewXRot(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true)),
            var5,
            var0,
            false
         );
      boolean var19 = var10
         && var11
         && var12
         && var18
         && (mc.player.isEyeInFluid(FluidTags.WATER) || var15 || var17 || var16 || var13 || var14 || mc.player.isFallFlying());
      if (var19 && var3) {
         count = DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount() + 10;
      }

      return var19;
   }

   @Generated
   private AttackConditionChecker() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static int checkConditions(LivingEntity var0, boolean var1, boolean var2, boolean var3, float var4, boolean var5, int var6) {
      if (var0 != null && mc.player != null && var6 >= 0) {
         ElytraTarget var7 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
         boolean var8 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled();
         if (var8) {
            var4 = TEXT_4;
         }

         boolean var9 = mc.player.hasEffect(MobEffects.LEVITATION) || mc.player.hasEffect(MobEffects.BLINDNESS);
         boolean var10 = mc.player.isInLava() || mc.player.onClimbable() || mc.player.getAbilities().flying;
         boolean var11 = mc.player.isInWater() && !mc.options.keyJump.isDown();
         Vec3 var12 = mc.player.position();
         Vec3 var13 = var0.position();
         Vec3 var14 = mc.player.getDeltaMovement();
         Vec3 var15 = var0.getDeltaMovement();
         double var16 = var14.y;
         boolean var18 = mc.player.onGround();
         float var19 = (float)mc.player.fallDistance;

         for (int var20 = 0; var20 <= var6; var20++) {
            boolean var21 = var3
               && var7.getBitKogda().matchesOption(PEREGNAL2)
               && var0.isFallFlying()
               && RotationMath.getEntitySpeed(var0) > var7.getPrediktitOtBps().getValue().floatValue();
            Vec3 var22 = var21 ? var7.adjustTarget(var0, var13.add(0.0, var0.getBbHeight() / TEXT_5, 0.0)) : var13;
            boolean var23 = var12.distanceTo(var22) <= var4;
            boolean var24 = !var5 || DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount() + var20 >= count;
            boolean var25 = mc.player.getAttackStrengthScale(TEXT_6 + var20) > TEXT_7;
            boolean var26 = var19 > 0.0F || !var18 && var16 < amount;
            boolean var27 = var26 || !var1 || var2 && var18 && !mc.options.keyJump.isDown();
            boolean var28 = ((WebStateAccessor)mc.player).dimas$isInWeb() && var26;
            boolean var29 = mc.player.isEyeInFluid(FluidTags.WATER) || var27 || var10 || var9 || var11 || var8 || var28 || mc.player.isFallFlying();
            if (var23 && var24 && var25 && var29) {
               return var20;
            }

            if (var20 == var6) {
               break;
            }

            var12 = var12.add(var14);
            var13 = var13.add(var15);
            if (!var18) {
               var16 = (var16 - TEXT_8) * TEXT_9;
               var14 = new Vec3(var14.x, var16, var14.z);
               if (var16 < 0.0) {
                  var19 += (float)(-var16);
               }
            }

            var15 = var15.multiply(TEXT_10, TEXT_11, TEXT_12);
         }

         return -1;
      } else {
         return -1;
      }
   }
}
