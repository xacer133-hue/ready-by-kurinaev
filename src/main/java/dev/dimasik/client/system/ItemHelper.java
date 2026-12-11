package dev.dimasik.client.system;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.RegistryOps;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.component.KineticWeapon.Condition;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;

public class ItemHelper {
   private static <T> void copyComponent(ItemStack var0, ItemStack var1, DataComponentType<T> var2) {
      if (var0.has(var2)) {
         var1.set(var2, var0.get(var2));
      }
   }

   @FieldName("getSpearData")
   public AttackProperties getAttackProperties(ItemStack var1) {
      LocalPlayer var2 = Minecraft.getInstance().player;
      KineticWeapon var3 = (KineticWeapon)var1.get(DataComponents.KINETIC_WEAPON);
      int var4 = var1.getUseDuration(var2) - (var2.getUseItemRemainingTicks() + 1);
      int var5 = var3.delayTicks();
      boolean var6 = var4 < var3.dismountConditions().<Integer>map(Condition::maxDurationTicks).orElse(0) + var5;
      boolean var7 = var4 < var3.knockbackConditions().<Integer>map(Condition::maxDurationTicks).orElse(0) + var5;
      boolean var8 = var4 < var3.damageConditions().<Integer>map(Condition::maxDurationTicks).orElse(0) + var5;
      boolean var9 = var2.getTicksSinceLastKineticHitFeedback(0.0F) == 1.0F;
      return new AttackProperties(var8, var7, var6, var9);
   }

   @FieldName
   public ItemStack createStack(Item var1) {
      return var1.getDefaultInstance();
   }

   @FieldName("isThrowable")
   public boolean isProjectile(ItemStack var1) {
      return var1.getItem() instanceof SplashPotionItem || var1.getItem() instanceof ProjectileItem;
   }

   @FieldName("isBlock")
   public boolean isBlockItem(ItemStack var1) {
      return Block.byItem(var1.getItem()) != Blocks.AIR;
   }

   @FieldName("isLantern")
   public boolean isLantern(ItemStack var1) {
      return Block.byItem(var1.getItem()) instanceof LanternBlock;
   }

   @FieldName
   public void setTransform(ItemStack var1, boolean var2) {
      ((ItemTransformAccess)(Object)var1).hMI5_0$setTransform(var2);
   }

   @FieldName
   public boolean isBlockItem2(ItemStack var1) {
      if (Block.byItem(var1.getItem()) == Blocks.AIR) {
         return false;
      }

      int var2 = ((ItemTransformAccess)(Object)var1).hMI5_0$getRenderAsBlock();
      return var2 == 1 || var2 == -1;
   }

   @FieldName
   public boolean isEnchanted(ItemStack var1) {
      return var1.isEnchanted();
   }

   @FieldName
   public static JsonAccessor toJson(ItemStack var0) {
      RegistryOps var1 = RegistryOps.create(JsonOps.INSTANCE, Minecraft.getInstance().level.registryAccess());
      DataComponentMap var2 = var0.getComponents();
      JsonElement var3 = (JsonElement)DataComponentMap.CODEC.encodeStart(var1, var2).getOrThrow();
      return new JsonAccessor(var3.getAsJsonObject());
   }

   @FieldName("isEmpty")
   public boolean isEmpty(ItemStack var1) {
      return var1.isEmpty();
   }

   @FieldName
   public void setHeldItem(Item var1) {
      GlobalStateCache.itemStack2 = var1.getDefaultInstance();
   }

   @FieldName
   public void setItem(Item var1) {
      GlobalStateCache.itemStack = var1.getDefaultInstance();
   }

   @FieldName("isChargedCrossbow")
   public boolean isCrossbowCharged(ItemStack var1) {
      return CrossbowItem.isCharged(var1);
   }

   @FieldName
   public void copyComponents(ItemStack var1) {
      ItemStack var2 = var1.getItem().getDefaultInstance();
      copyComponent(var1, var2, DataComponents.ENCHANTMENTS);
      copyComponent(var1, var2, DataComponents.ITEM_MODEL);
      copyComponent(var1, var2, DataComponents.CUSTOM_MODEL_DATA);
      copyComponent(var1, var2, DataComponents.CUSTOM_DATA);
   }

   @FieldName
   public String getItemName(ItemStack var1) {
      return var1.getCustomName() != null ? var1.getCustomName().getString() : var1.getHoverName().getString();
   }

   @FieldName("isCustomTranslate")
   public boolean isItemEnabled(ItemStack var1) {
      return GlobalStateCache.map2.getOrDefault(this.getItemId(var1), false);
   }

   @FieldName("shouldTranslateItem")
   public boolean isTransformable(ItemStack var1) {
      int var2 = ((ItemTransformAccess)(Object)var1).hMI5_0$getTransform();
      return var2 == 0
         ? false
         : !var1.is(ConventionalItemTags.RODS)
               && !var1.is(ConventionalItemTags.TOOLS)
               && !var1.is(ItemTags.SWORDS)
               && !var1.is(ConventionalItemTags.MACE_TOOLS)
               && var1.getUseAnimation() != ItemUseAnimation.BLOCK
               && !(this.getAttackDamage(var1) > 0.0F)
            || var1.getUseAnimation() == ItemUseAnimation.EAT
            || var1.getUseAnimation() == ItemUseAnimation.DRINK
            || var1.getUseAnimation() == ItemUseAnimation.SPYGLASS;
   }

   @FieldName("getUseAction")
   public String getUseAnimationName(ItemStack var1) {
      return var1.getUseAnimation().getSerializedName();
   }

   @FieldName("isIn")
   public boolean isInTag(ItemStack var1, TagKey<Item> var2) {
      return var1.is(var2);
   }

   @FieldName
   public void setSwingSpeed(ItemStack var1, double var2) {
      ((ItemTransformAccess)(Object)var1).hMI5_0$setSwingSpeed((int)var2);
   }

   @FieldName
   public float getAttackDamage(ItemStack var1) {
      ItemAttributeModifiers var2 = (ItemAttributeModifiers)var1.getComponents().get(DataComponents.ATTRIBUTE_MODIFIERS);
      if (var2 == null) {
         return 0.0F;
      }

      float var3 = 0.0F;

      for (Entry var5 : var2.modifiers()) {
         if (var5.attribute().value() == Attributes.ATTACK_DAMAGE.value()) {
            var3 += (float)var5.modifier().amount();
         }
      }

      return var3;
   }

   @FieldName("isOf")
   public boolean isItem(ItemStack var1, Item var2) {
      return var1.is(var2);
   }

   @FieldName
   public void setRenderAsBlock(ItemStack var1, boolean var2) {
      if (Block.byItem(var1.getItem()) != Blocks.AIR) {
         ((ItemTransformAccess)(Object)var1).hMI5_0$setRenderAsBlock(var2);
      }
   }

   @FieldName("getName")
   public String getItemId(ItemStack var1) {
      return var1.getItem().toString();
   }
}
