package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

public class StrafeSpeedCalculator implements MinecraftAccess {
   private double amount;
   private double amount2;
   private boolean enabled;
   private boolean enabled2;
   private int count;
   private int count2;
   private static final float TEXT_1 = 0.88F;
   private static final float TEXT_2 = 0.91F;
   private static final float TEXT_3 = 0.16277136F;
   private static final float TEXT_4 = 0.2F;
   private static final float TEXT_5 = 0.0255F;
   private static final double TEXT_6 = 0.25;
   private static final double TEXT_7 = 0.08;
   private static final double TEXT_8 = 0.055;
   private static final double TEXT_9 = 0.043;
   private static final double TEXT_10 = 0.3;
   private static final double TEXT_11 = 0.019;
   private static final double TEXT_12 = 0.25;
   private static final double TEXT_13 = 0.001;
   private static final double TEXT_14 = 0.002;
   private static final float TEXT_15 = 1.3F;
   private static final float TEXT_16 = 0.91F;

   public boolean getEnabled2() {
      return this.enabled2;
   }

   public void setSpeed(double var1) {
      this.amount = var1 * this.amount2;
   }

   public void setAmount(double var1) {
      this.amount = var1;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled2(boolean var1) {
      this.enabled2 = var1;
   }

   private float getSpeed(LocalPlayer var1) {
      boolean var2 = var1.isSprinting();
      var1.setSprinting(false);
      float var3 = var1.getSpeed() * TEXT_15;
      var1.setSprinting(var2);
      return var3;
   }

   private float getFriction(LocalPlayer var1) {
      BlockPos var2 = BlockPos.containing(var1.getX(), var1.getBoundingBox().minY - 1.0, var1.getZ());
      return var1.level().getBlockState(var2).getBlock().getFriction() * TEXT_16;
   }

   public double predictSpeed(MotionEvent var1, boolean var2, boolean var3, boolean var4, float var5) {
      boolean var6 = mc.player.onGround();
      Vec3 var7 = var1.getPosition();
      boolean var8 = var6 && var7.y <= 0.0;
      boolean var9 = var7.y > 0.0;
      float var10 = this.getSpeed(mc.player);
      float var11 = this.getFriction(mc.player);
      float var12 = mc.player.hasEffect(MobEffects.JUMP_BOOST) && mc.player.isUsingItem() ? TEXT_1 : TEXT_2;
      if (var6) {
         var12 = var11;
      }

      float var13 = TEXT_3 / (var12 * var12 * var12);
      float var14;
      if (var6) {
         var14 = var10 * var13;
         if (var9) {
            var14 += TEXT_4;
         }
      } else {
         var14 = var2 && var3 && (var4 || mc.options.keyJump.isDown()) ? var5 : TEXT_5;
      }

      boolean var15 = false;
      double var16 = this.amount + var14;
      double var18 = 0.0;
      if (mc.player.isUsingItem() && !var9) {
         double var20 = this.amount + var14 * TEXT_6;
         double var22 = var7.y;
         if (var22 != 0.0 && Math.abs(var22) < TEXT_7) {
            var20 += TEXT_8;
         }

         if (var16 > (var18 = Math.max(TEXT_9, var20))) {
            var15 = true;
            this.count2++;
         } else {
            this.count2 = Math.max(this.count2 - 1, 0);
         }
      } else {
         this.count2 = 0;
      }

      if (this.count2 > 3) {
         var16 = var18 - (mc.player.hasEffect(MobEffects.JUMP_BOOST) && mc.player.isUsingItem() ? TEXT_10 : TEXT_11);
      } else {
         var16 = Math.max(var15 ? 0.0 : TEXT_12, var16) - (this.count++ % 2 == 0 ? TEXT_13 : TEXT_14);
      }

      this.amount2 = var12;
      if (!var8 && !var6) {
         this.enabled = true;
      }

      if (!var6 && !var8) {
         this.enabled2 = !DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getEnabled2();
      }

      if (var8 && var6) {
         this.enabled2 = false;
      }

      return var16;
   }
}
