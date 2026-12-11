package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class ArmedEntityStateHolder implements EventMarker {
   public static final ArmedEntityStateHolder armedEntityStateHolder = new ArmedEntityStateHolder();
   private ArmedEntityStateHolder.HeldItemType heldItemType;
   private int count;
   private ItemStack itemStack = ItemStack.EMPTY;
   private LivingEntity entity;
   private HumanoidArm humanoidArm;

   private ArmedEntityStateHolder() {
   }

   public ArmedEntityStateHolder withSlot(int var1) {
      this.heldItemType = ArmedEntityStateHolder.HeldItemType.SELECTED_SLOT;
      this.count = var1;
      this.itemStack = ItemStack.EMPTY;
      this.entity = null;
      this.humanoidArm = null;
      return this;
   }

   public ArmedEntityStateHolder init(LivingEntity var1, HumanoidArm var2, ItemStack var3) {
      this.heldItemType = ArmedEntityStateHolder.HeldItemType.STACK_IN_ARM;
      this.count = -1;
      this.itemStack = var3;
      this.entity = var1;
      this.humanoidArm = var2;
      return this;
   }

   @Generated
   public ItemStack getItemStack() {
      return this.itemStack;
   }

   @Generated
   public void setHumanoidArm(HumanoidArm var1) {
      this.humanoidArm = var1;
   }

   @Generated
   public void setEntity(LivingEntity var1) {
      this.entity = var1;
   }

   @Generated
   public void setHeldItemType(ArmedEntityStateHolder.HeldItemType var1) {
      this.heldItemType = var1;
   }

   @Generated
   public void setCount(int var1) {
      this.count = var1;
   }

   @Generated
   public void setItemStack(ItemStack var1) {
      this.itemStack = var1;
   }

   @Generated
   public ArmedEntityStateHolder.HeldItemType getHeldItemType() {
      return this.heldItemType;
   }

   @Generated
   public LivingEntity getEntity() {
      return this.entity;
   }

   public ArmedEntityStateHolder init(LivingEntity var1, ItemStack var2) {
      this.heldItemType = ArmedEntityStateHolder.HeldItemType.MAIN_HAND_STACK;
      this.count = -1;
      this.itemStack = var2;
      this.entity = var1;
      this.humanoidArm = null;
      return this;
   }

   @Generated
   public HumanoidArm getHumanoidArm() {
      return this.humanoidArm;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   public enum HeldItemType {
      SELECTED_SLOT,
      MAIN_HAND_STACK,
      STACK_IN_ARM;
   }
}
