package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.NotificationType;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.Vec3;

public final class UseTracker extends Module {
   private static final String PIT = "Пить";
   private static final String VYKIDYVAT = "Выкидывать";
   private static final String USE = "Использовать";
   private static final String NOTIFICATIONS = "Уведомления";
   private static final String CHAT = "Чат";
   private static final long TEXT_12 = 2000000000L;
   private final ItemListSetting types;
   private final ItemListSetting vyvod;
   private final IntSet intSet;
   private final Map<Integer, UseTracker.ItemUseRecord> map;
   private final Map<Integer, UseTracker.UseTrackerEntry> map2;
   private ClientLevel level;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private static final String USETRACKER = "UseTracker";
   private static final String NOTIFICATIONS_OB_ISPOLZOVANII = "Уведомления об использовании предметов игроками";
   private static final String TYPES = "Types";
   private static final String USE2 = "Использовать";
   private static final String PIT2 = "Пить";
   private static final String VYKIDYVAT2 = "Выкидывать";
   private static final String VYVOD = "Вывод";
   private static final String NOTIFICATIONS2 = "Уведомления";
   private static final String CHAT2 = "Чат";
   private static final String VYKIDYVAT3 = "Выкидывать";
   private static final String VYKIDYVAT4 = "Выкидывать";
   private static final String VYKIDYVAT5 = "Выкидывать";
   private static final double TEXT_22 = 0.5;
   private static final double TEXT_32 = 0.5;
   private static final double TEXT_42 = 0.5;
   private static final String VY_ISPOLZOVALI = "Вы использовали ";
   private static final String ISPOLZOVAL = " использовал ";
   private static final double TEXT_5 = 0.7;
   private static final double TEXT_6 = 0.3;
   private static final double TEXT_7 = 0.35;
   private static final double TEXT_8 = 0.35;
   private static final long TEXT_9 = 2000000000L;
   private static final String PIT3 = "Пить";
   private static final String USE3 = "Использовать";
   private static final String VY_VYPILI = "Вы выпили ";
   private static final String VY_SELI = "Вы съели ";
   private static final String VYPIL = " выпил ";
   private static final String SEL = " съел ";
   private static final String NOTIFICATIONS3 = "Уведомления";
   private static final String CHAT3 = "Чат";
   private static final int TEXT_10 = 16777215;
   private static final long TEXT_11 = 2000000000L;

   private void handlePacket(Packet<?> var1) {
      if (this.isEnabled() && this.types.isOptionEnabled(VYKIDYVAT5) && mc.level != null) {
         if (var1 instanceof ClientboundBundlePacket var2) {
            for (Packet var5 : var2.subPackets()) {
               this.handlePacket(var5);
            }
         } else if (var1 instanceof ClientboundLevelEventPacket var3) {
            this.handleLevelEvent(var3);
         }
      }
   }

   @Override
   public void onDisable() {
      this.reset();
      super.onDisable();
   }

   public UseTracker() {
      super(USETRACKER, NOTIFICATIONS_OB_ISPOLZOVANII, Category.MISC);
      this.types = new ItemListSetting(
         TYPES, new ModuleOption(USE2, true), new ModuleOption(PIT2, true), new ModuleOption(VYKIDYVAT2, true)
      );
      this.vyvod = new ItemListSetting(VYVOD, new ModuleOption(NOTIFICATIONS2, true), new ModuleOption(CHAT2, false));
      this.intSet = new IntOpenHashSet();
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.eventListener = var1 -> this.update();
      this.eventListener2 = this::onPacketReceive;
      this.addSettings(this.types, this.vyvod);
   }

   private void handleLevelEvent(ClientboundLevelEventPacket var1) {
      int var2 = var1.getType();
      if (var2 == 2002 || var2 == 2007) {
         BlockPos var3 = var1.getPos();
         Player var4 = this.findLookingPlayer(var3.getX() + TEXT_22, var3.getY() + TEXT_32, var3.getZ() + TEXT_42);
         if (var4 != null) {
            ItemStack var5 = this.getUsedItem(var4);
            if (!var5.isEmpty()) {
               String var6 = getPotionName(var5);
               if (var6 == null) {
                  var6 = var5.getHoverName().getString();
               }

               MutableComponent var7 = Component.empty();
               if (var4 == mc.player) {
                  var7.append(Component.literal(VY_ISPOLZOVALI));
               } else {
                  var7.append(grayText(var4.getName().getString())).append(Component.literal(ISPOLZOVAL));
               }

               var7.append(grayText(var6));
               this.notifyUse(var7, var5, var4 == mc.player);
            }
         }
      }
   }

   private ItemStack getUsedItem(Player var1) {
      ItemStack var2 = var1.getMainHandItem();
      if (isThrowablePotion(var2)) {
         return var2;
      }

      UseTracker.ItemUseRecord var3 = this.map.get(var1.getId());
      return var3 != null && System.nanoTime() - var3.timeNs <= TEXT_9 ? var3.stack : ItemStack.EMPTY;
   }

   private void notifyUse(Component var1, ItemStack var2, boolean var3) {
      if (this.vyvod.isOptionEnabled(NOTIFICATIONS3)) {
         NotificationManager.pushNotification(var1, var2, ColorHelper.getRainbowColor(0), var3 ? NotificationType.SELF_USE : NotificationType.PLAYER_USE);
      }

      if (this.vyvod.isOptionEnabled(CHAT3)) {
         ChatUtil.sendChatMessage(var1);
      }
   }

   private void onItemUse(Player var1, boolean var2, ItemStack var3, ItemUseAnimation var4) {
      if (var4 == ItemUseAnimation.EAT || var4 == ItemUseAnimation.DRINK) {
         boolean var5 = var4 == ItemUseAnimation.DRINK;
         if (this.types.isOptionEnabled(var5 ? PIT3 : USE3)) {
            MutableComponent var6 = Component.empty();
            if (var2) {
               var6.append(Component.literal(var5 ? VY_VYPILI : VY_SELI));
            } else {
               var6.append(grayText(var1.getName().getString())).append(Component.literal(var5 ? VYPIL : SEL));
            }

            var6.append(grayText(var3.getHoverName().getString()));
            this.notifyUse(var6, var3, var2);
         }
      }
   }

   private static MutableComponent grayText(String var0) {
      return Component.literal(var0).setStyle(Style.EMPTY.withColor(ColorHelper.getRainbowColor(0) & TEXT_10));
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (this.types.isOptionEnabled(VYKIDYVAT4)) {
         Packet var2 = var1.getPacket();
         if (!mc.isSameThread()) {
            ClientLevel var3 = mc.level;
            mc.execute(() -> {
               if (mc.level == var3) {
                  this.handlePacket(var2);
               }
            });
         } else {
            this.handlePacket(var2);
         }
      }
   }

   private Player findLookingPlayer(double var1, double var3, double var5) {
      AbstractClientPlayer var7 = null;
      double var8 = TEXT_5;

      for (AbstractClientPlayer var11 : mc.level.players()) {
         Vec3 var12 = var11.getViewVector(1.0F);
         Vec3 var13 = var11.getEyePosition().add(var12.scale(TEXT_6)).add(-var12.x * TEXT_7, 0.0, var12.z * TEXT_8);
         double var14 = var13.distanceToSqr(var1, var3, var5);
         if (!(var14 >= var8)) {
            var8 = var14;
            var7 = var11;
         }
      }

      return var7;
   }

   private void reset() {
      this.intSet.clear();
      this.map.clear();
      this.map2.clear();
      this.level = null;
   }

   private static String getPotionName(ItemStack var0) {
      PotionContents var1 = (PotionContents)var0.get(DataComponents.POTION_CONTENTS);
      return var1 == null ? null : var0.getHoverName().getString();
   }

   private static boolean isThrowablePotion(ItemStack var0) {
      return var0 != null && (var0.is(Items.SPLASH_POTION) || var0.is(Items.LINGERING_POTION));
   }

   private void update() {
      if (mc.player != null && mc.level != null) {
         if (this.level != mc.level) {
            this.reset();
            this.level = mc.level;
         }

         this.update3();
         if (this.types.isOptionEnabled(VYKIDYVAT3)) {
            this.update17();
         } else {
            this.map.clear();
         }
      } else {
         this.reset();
      }
   }

   private void update17() {
      long var1 = System.nanoTime();
      this.intSet.clear();

      for (AbstractClientPlayer var4 : mc.level.players()) {
         this.intSet.add(var4.getId());
         ItemStack var5 = var4.getMainHandItem();
         if (isThrowablePotion(var5)) {
            this.map.put(var4.getId(), new UseTracker.ItemUseRecord(var5.copy(), var1));
         }
      }

      this.map.entrySet().removeIf(var3 -> !this.intSet.contains(var3.getKey()) || var1 - var3.getValue().timeNs > TEXT_11);
   }

   private void update3() {
      this.intSet.clear();

      for (AbstractClientPlayer var2 : mc.level.players()) {
         if (var2.isAlive() && !var2.isRemoved()) {
            this.intSet.add(var2.getId());
            this.map2.computeIfAbsent(var2.getId(), var1 -> new UseTracker.UseTrackerEntry()).trackUse(var2, var2 == mc.player);
         }
      }

      this.map2.keySet().removeIf(var1 -> !this.intSet.contains(var1));
   }

   private final class UseTrackerEntry {
      public int count;
      public int count2;
      public ItemStack itemStack = ItemStack.EMPTY;

      public void trackUse(Player var1, boolean var2) {
         if (var1.isUsingItem()) {
            ItemStack var3 = var1.getUseItem();
            ItemUseAnimation var4 = var3.getUseAnimation();
            if (var4 != ItemUseAnimation.EAT && var4 != ItemUseAnimation.DRINK) {
               this.reset24();
            } else {
               int var5 = var1.getTicksUsingItem();
               if (this.itemStack.isEmpty() || var5 < this.count || !ItemStack.isSameItemSameComponents(this.itemStack, var3)) {
                  this.itemStack = var3.copyWithCount(1);
               }

               this.count = var5;
               this.count2 = this.itemStack.getUseDuration(var1);
            }
         } else {
            if (this.count > 0 && this.count2 > 0 && this.count >= this.count2 - 1 && !this.itemStack.isEmpty()) {
               UseTracker.this.onItemUse(var1, var2, this.itemStack, this.itemStack.getUseAnimation());
            }

            this.reset24();
         }
      }

      public UseTrackerEntry() {
      }

      public void reset24() {
         this.count = 0;
         this.count2 = 0;
         this.itemStack = ItemStack.EMPTY;
      }
   }

   private record ItemUseRecord(ItemStack stack, long timeNs) {
   }
}
