package dev.dimasik.client.system;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class CatPetNavigator implements MinecraftAccess {
   private static final double TEXT_1 = 28.0;
   private static final double TEXT_2 = 0.025;
   private static final int TEXT_3 = 8;
   private double amount;
   private double amount2;
   private double amount3;
   private double amount4;
   private double amount5;
   private double amount6;
   private float value;
   private float value2;
   private boolean enabled;
   private static final double TEXT_4 = 28.0;
   private static final double TEXT_5 = 0.025;
   private static final double TEXT_6 = 1.12;
   private static final double TEXT_7 = 0.012;
   private static final double TEXT_8 = 0.34;
   private static final float TEXT_9 = 0.28F;
   private static final float TEXT_10 = 0.18F;
   private static final float TEXT_11 = 180.0F;
   private static final float TEXT_12 = 0.08F;
   private static final double TEXT_13 = 0.35;
   private static final double TEXT_14 = -0.42;
   private static final double TEXT_15 = 0.42;
   private static final double TEXT_16 = 0.45;
   private static final double TEXT_17 = 0.001;
   private static final long TEXT_18 = 13L;
   private static final double TEXT_19 = 0.045;
   private static final double TEXT_20 = 0.42;
   private static final double TEXT_21 = 0.9;
   private static final double TEXT_22 = 0.78;
   private static final double TEXT_23 = 0.55;
   private static final float TEXT_24 = 180.0F;
   private static final float TEXT_25 = 360.0F;
   private static final float TEXT_26 = 540.0F;
   private static final float TEXT_27 = 360.0F;
   private static final float TEXT_28 = 180.0F;

   private Vec3 getTargetPosition(LivingEntity var1, float var2) {
      if (var1 != null) {
         return this.getFollowPosition(var1, var2);
      }

      float var3 = (float)Math.toRadians(mc.player.getYRot());
      double var4 = -var2;
      double var6 = var2 * TEXT_16;
      double var8 = mc.player.getX() - Math.sin(var3) * var4 + Math.cos(var3) * var6;
      double var10 = mc.player.getZ() + Math.cos(var3) * var4 + Math.sin(var3) * var6;
      return new Vec3(var8, this.findGroundY(var8, mc.player.getY(), var10), var10);
   }

   private float lerpAngle(float var1, float var2, float var3) {
      float var4 = ((var2 - var1) % TEXT_25 + TEXT_26) % TEXT_27 - TEXT_28;
      return var1 + var4 * var3;
   }

   private void moveTo(Vec3 var1, LivingEntity var2) {
      this.amount = var1.x;
      this.amount2 = var1.y;
      this.amount3 = var1.z;
      this.value = var2 != null ? this.calculateYaw(var2.getX() - this.amount, var2.getZ() - this.amount3) : TEXT_24 - mc.player.getYRot();
      this.amount4 = this.amount;
      this.amount5 = this.amount2;
      this.amount6 = this.amount3;
      this.value2 = this.value;
   }

   private Vec3 getFollowPosition(LivingEntity var1, float var2) {
      double var3 = var1.getX() - mc.player.getX();
      double var5 = var1.getZ() - mc.player.getZ();
      double var7 = Math.sqrt(var3 * var3 + var5 * var5);
      if (var7 < TEXT_17) {
         float var9 = (float)Math.toRadians(mc.player.getYRot());
         var3 = -Math.sin(var9);
         var5 = Math.cos(var9);
         var7 = 1.0;
      }

      double var23 = var3 / var7;
      double var11 = var5 / var7;
      double var13 = (mc.level.getGameTime() + var1.getId() * TEXT_18) * TEXT_19;
      double var15 = Math.sin(var13) * TEXT_20;
      double var17 = Math.max(TEXT_21, var2 * TEXT_22 + var1.getBbWidth() * TEXT_23);
      double var19 = var1.getX() - var23 * var17 - var11 * var15;
      double var21 = var1.getZ() - var11 * var17 + var23 * var15;
      return new Vec3(var19, this.findGroundY(var19, var1.getY(), var21), var21);
   }

   public double lerpValue(float var1) {
      return Mth.lerp(var1, this.amount6, this.amount3);
   }

   public double lerpAmount(float var1) {
      return Mth.lerp(var1, this.amount5, this.amount2);
   }

   private float calculateYaw(double var1, double var3) {
      return (float)Math.toDegrees(Math.atan2(-var1, -var3));
   }

   public double lerp(float var1) {
      return Mth.lerp(var1, this.amount4, this.amount);
   }

   private double findGroundY(double var1, double var3, double var5) {
      int var7 = Mth.floor(var3);

      for (int var8 = 0; var8 >= -8; var8--) {
         BlockPos var9 = BlockPos.containing(var1, var7 + var8, var5);
         BlockState var10 = mc.level.getBlockState(var9);
         VoxelShape var11 = var10.getCollisionShape(mc.level, var9);
         if (!var11.isEmpty()) {
            return var9.getY() + var11.max(Axis.Y);
         }
      }

      return var3;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public float interpolate(float var1) {
      return this.lerpAngle(this.value2, this.value, var1);
   }

   public double navigate(LivingEntity var1, float var2, float var3) {
      Vec3 var4 = this.getTargetPosition(var1, var3);
      if (!this.enabled) {
         this.moveTo(var4, var1);
         this.enabled = true;
         return 0.0;
      }

      this.amount4 = this.amount;
      this.amount5 = this.amount2;
      this.amount6 = this.amount3;
      this.value2 = this.value;
      double var5 = var4.x - this.amount;
      double var7 = var4.y - this.amount2;
      double var9 = var4.z - this.amount3;
      double var11 = Math.sqrt(var5 * var5 + var9 * var9);
      if (Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9) > TEXT_4) {
         this.moveTo(var4, var1);
         return 0.0;
      }

      if (var11 > TEXT_5) {
         double var13 = var2 * (var1 != null ? TEXT_6 : 1.0);
         double var15 = Math.min(var11, Math.min(var13, Math.max(TEXT_7, var11 * TEXT_8)));
         this.amount += var5 / var11 * var15;
         this.amount3 += var9 / var11 * var15;
         this.value = this.lerpAngle(this.value, this.calculateYaw(var5, var9), TEXT_9);
      } else if (var1 != null) {
         this.value = this.lerpAngle(this.value, this.calculateYaw(var1.getX() - this.amount, var1.getZ() - this.amount3), TEXT_10);
      } else {
         this.value = this.lerpAngle(this.value, TEXT_11 - mc.player.getYRot(), TEXT_12);
      }

      this.amount2 = this.amount2 + Mth.clamp(var7 * TEXT_13, TEXT_14, TEXT_15);
      return Math.sqrt((this.amount - this.amount4) * (this.amount - this.amount4) + (this.amount3 - this.amount6) * (this.amount3 - this.amount6));
   }

   public void setEnabled() {
      this.enabled = false;
   }
}
