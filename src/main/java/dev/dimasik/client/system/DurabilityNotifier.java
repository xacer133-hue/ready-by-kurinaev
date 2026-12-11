package dev.dimasik.client.system;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;

public final class DurabilityNotifier {
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final Map<EquipmentSlot, DurabilityNotifier.DurabilityWatchEntry> map = new EnumMap<>(EquipmentSlot.class);
   private final Map<Holder<MobEffect>, DurabilityNotifier.DurabilityItem> map2 = new HashMap<>();
   private final Set<Holder<MobEffect>> holderSet = new HashSet<>();
   private Player player;
   private Level level;
   private static final double TEXT_1 = 100.0;
   private static final double TEXT_2 = 10.0;
   private static final double TEXT_3 = 5.0;
   private static final double TEXT_4 = 5.0;
   private static final String SKORO_SLOMAETSYA = "Скоро сломается: ";
   private static final String OSTALOS = " — осталось ";
   private static final double TEXT_5 = 200.0;
   private static final double TEXT_6 = 100.0;
   private static final String SKORO_ZAKONCHITSYA_EFFECT = "Скоро закончится эффект: ";
   private static final String OSTALOS2 = " — осталось ";

   private void collectEffects(Player var1) {
      this.holderSet.clear();

      for (MobEffectInstance var3 : var1.getActiveEffects()) {
         if (!var3.isInfiniteDuration()
            && var3.getDuration() > 0
            && !var3.isAmbient()
            && var3.showIcon()
            && !((MobEffect)var3.getEffect().value()).isInstantaneous()) {
            Holder var4 = var3.getEffect();
            this.holderSet.add(var4);
            DurabilityNotifier.DurabilityItem var5 = this.map2.get(var4);
            if (var5 == null || var5.count2 != var3.getAmplifier()) {
               var5 = new DurabilityNotifier.DurabilityItem(var3.getAmplifier());
               this.map2.put(var4, var5);
            }

            if (var5.durabilityAlert2.checkThreshold(var3.getDuration(), TEXT_5, TEXT_6)) {
               int var6 = (var3.getDuration() + 19) / 20;
               int var7 = var3.getDuration() <= 100 ? ColorHelper.packRgb(255, 180, 65) : ColorHelper.packRgb(115, 185, 255);
               MutableComponent var8 = Component.literal(SKORO_ZAKONCHITSYA_EFFECT)
                  .append(PotionContents.getPotionDescription(var4, var3.getAmplifier()))
                  .append(OSTALOS2)
                  .append(Component.literal(var6 + "").withColor(var7));
               ItemStack var9 = new ItemStack(Items.POTION);
               var9.set(
                  DataComponents.POTION_CONTENTS, PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(var4, var3.getDuration(), var3.getAmplifier()))
               );
               NotificationManager.pushNotification(var8, var9, var7, NotificationType.EFFECTS);
            }
         }
      }

      this.map2.keySet().removeIf(var1x -> !this.holderSet.contains(var1x));
   }

   public void update(Player var1, boolean var2, boolean var3) {
      if (!var1.isAlive()) {
         this.reset();
      } else {
         if (this.player != var1 || this.level != var1.level()) {
            this.reset();
            this.player = var1;
            this.level = var1.level();
         }

         if (var2) {
            this.checkDurability(var1);
         } else {
            this.map.clear();
         }

         if (var3) {
            this.collectEffects(var1);
         } else {
            this.map2.clear();
            this.holderSet.clear();
         }
      }
   }

   private void checkDurability(Player var1) {
      for (EquipmentSlot var5 : equipmentSlots) {
         ItemStack var6 = var1.getItemBySlot(var5);
         if (!var6.isEmpty() && var6.isDamageableItem() && var6.getMaxDamage() > 0) {
            DurabilityNotifier.DurabilityWatchEntry var7 = this.map.get(var5);
            if (var7 == null || !var7.matchesItem(var6)) {
               var7 = new DurabilityNotifier.DurabilityWatchEntry(var6);
               this.map.put(var5, var7);
            }

            int var8 = Math.max(0, var6.getMaxDamage() - var6.getDamageValue());
            double var9 = var8 * TEXT_1 / var6.getMaxDamage();
            if (var7.durabilityAlert.checkThreshold(var9, TEXT_2, TEXT_3)) {
               int var11 = var9 <= TEXT_4 ? ColorHelper.packRgb(255, 70, 70) : ColorHelper.packRgb(255, 180, 65);
               MutableComponent var12 = Component.literal(SKORO_SLOMAETSYA)
                  .append(var6.getHoverName().copy())
                  .append(OSTALOS)
                  .append(Component.literal((int)Math.ceil(var9) + "").withColor(var11));
               NotificationManager.pushNotification(var12, var6, var11, NotificationType.ARMOR);
            }
         } else {
            this.map.remove(var5);
         }
      }
   }

   public void reset() {
      this.map.clear();
      this.map2.clear();
      this.holderSet.clear();
      this.player = null;
      this.level = null;
   }

   private static final class DurabilityWatchEntry {
      public final ItemStack itemStack;
      public final DurabilityNotifier.DurabilityAlert durabilityAlert = new DurabilityNotifier.DurabilityAlert();

      public DurabilityWatchEntry(ItemStack var1) {
         this.itemStack = var1.copyWithCount(1);
      }

      public boolean matchesItem(ItemStack var1) {
         if (this.itemStack.getItem() != var1.getItem()) {
            return false;
         }

         this.itemStack.setDamageValue(var1.getDamageValue());
         return ItemStack.isSameItemSameComponents(this.itemStack, var1);
      }
   }

   private static final class DurabilityAlert {
      public int count;

      public DurabilityAlert() {
      }

      public boolean checkThreshold(double var1, double var3, double var5) {
         int var7 = var1 <= var5 ? 2 : (var1 <= var3 ? 1 : 0);
         boolean var8 = var7 > this.count;
         this.count = var7;
         return var8;
      }
   }

   private static final class DurabilityItem {
      public final int count2;
      public final DurabilityNotifier.DurabilityAlert durabilityAlert2 = new DurabilityNotifier.DurabilityAlert();

      public DurabilityItem(int var1) {
         this.count2 = var1;
      }
   }
}
