package dev.dimasik.client.system;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class PlayerApi {
   @FieldName("isCrawling")
   public boolean isCrawling(AbstractClientPlayer var1) {
      return var1.isVisuallyCrawling();
   }

   @FieldName("isItemCoolingDown")
   public boolean isOnCooldown(ItemStack var1, AbstractClientPlayer var2) {
      return var2.getCooldowns().isOnCooldown(var1);
   }

   @FieldName("isUsingRiptide")
   public boolean isAutoSpinAttack(AbstractClientPlayer var1) {
      return var1.isAutoSpinAttack();
   }

   @FieldName
   public double getX(AbstractClientPlayer var1) {
      return var1.getX();
   }

   @FieldName("getPitch")
   public double getPitch(AbstractClientPlayer var1) {
      return var1.getXRot();
   }

   @FieldName
   public double getMotionX(AbstractClientPlayer var1) {
      return var1.getDeltaMovement().x();
   }

   @FieldName("getSpeed")
   public double getSpeed(AbstractClientPlayer var1) {
      return var1.getDeltaMovement().length();
   }

   @FieldName
   public double getMotionZ(AbstractClientPlayer var1) {
      return var1.getDeltaMovement().z();
   }

   @FieldName("getMainItem")
   public ItemStack getMainHand(AbstractClientPlayer var1) {
      return var1.getMainHandItem();
   }

   @FieldName("getOffhandItem")
   public ItemStack getOffhandItem(AbstractClientPlayer var1) {
      return var1.getOffhandItem();
   }

   @FieldName("getYaw")
   public double getYaw(AbstractClientPlayer var1) {
      return var1.getYRot();
   }

   @FieldName("isOnGround")
   public boolean isOnGround(AbstractClientPlayer var1) {
      return var1.onGround();
   }

   @FieldName
   public boolean isScoping(AbstractClientPlayer var1) {
      return var1.isScoping();
   }

   @FieldName
   public boolean isPassenger(AbstractClientPlayer var1, int var2) {
      return var1.isPassenger();
   }

   @FieldName
   public double getHealth(AbstractClientPlayer var1) {
      return var1.getHealth();
   }

   @FieldName
   public boolean isUnderWater(AbstractClientPlayer var1) {
      return var1.isUnderWater();
   }

   @FieldName("getSwingCount")
   public double getSwingCount(AbstractClientPlayer var1) {
      return var1 instanceof SwingAccessor var2 ? var2.hMI5_0$getSwingCount() : 0.0;
   }

   @FieldName
   public double getY(AbstractClientPlayer var1) {
      return var1.getY();
   }

   @FieldName("isUsingItem")
   public boolean isUsingItem(AbstractClientPlayer var1) {
      return var1.isUsingItem();
   }

   @FieldName("isSneaking")
   public boolean isSneaking(AbstractClientPlayer var1) {
      return var1.isShiftKeyDown();
   }

   @FieldName("getActiveHand")
   public InteractionHand getUsedHand(AbstractClientPlayer var1) {
      return var1.getUsedItemHand();
   }

   @FieldName("isSwimming")
   public boolean isSwimming(AbstractClientPlayer var1) {
      return var1.isSwimming();
   }

   @FieldName
   public String getBlockBelow(AbstractClientPlayer var1, int var2) {
      return var1.level().getBlockState(var1.blockPosition().below().below(var2)).getBlock().builtInRegistryHolder().getRegisteredName();
   }

   @FieldName
   public double getZ(AbstractClientPlayer var1) {
      return var1.getZ();
   }

   @FieldName("getAge")
   public int getTickCount(AbstractClientPlayer var1) {
      return var1.tickCount;
   }

   @FieldName("isClimbing")
   public boolean isOnClimbable(AbstractClientPlayer var1) {
      return var1.onClimbable();
   }

   @FieldName
   public String getBlockAboveName(AbstractClientPlayer var1, int var2) {
      return var1.level().getBlockState(var1.blockPosition().above().above().above(var2)).getBlock().builtInRegistryHolder().getRegisteredName();
   }

   @FieldName("getYSpeed")
   public double getVerticalSpeed(AbstractClientPlayer var1) {
      return var1.getDeltaMovement().y();
   }

   @FieldName("isTouchingWater")
   public boolean isInWater(AbstractClientPlayer var1) {
      return var1.isInWater();
   }

   @FieldName
   public String getBlockBelow(AbstractClientPlayer var1) {
      return var1.level().getBlockState(var1.blockPosition().below()).getBlock().builtInRegistryHolder().getRegisteredName();
   }
}
