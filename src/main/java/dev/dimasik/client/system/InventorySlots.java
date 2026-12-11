package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.state.BlockState;

public final class InventorySlots implements MinecraftAccess {
   private static final List<InventorySlots.InventorySlotSnapshot> inventorySlotSnapshotList = new ArrayList<>();
   private static int count3 = -1;
   private static final String DRAKONID = "драконид";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void setTargetSlot(int var0) {
      count3 = var0;
   }

   public static int getNextSlot() {
      return mc.player.getInventory().selected + 1 > 8 ? mc.player.getInventory().selected - 1 : mc.player.getInventory().selected + 1;
   }

   @Generated
   private InventorySlots() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static boolean isHotbarSlot(int var0) {
      return var0 >= 36 && var0 <= 44;
   }

   public static int normalizeSlot(int var0) {
      return var0 >= 36 ? var0 - 36 : var0;
   }

   public static int findItemSlot(Item var0) {
      int var1 = -1;
      if (mc.player != null) {
         for (int var2 = 0; var2 < mc.player.getInventory().getNonEquipmentItems().size(); var2++) {
            if (((ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var2)).getItem().equals(var0)) {
               var1 = var2;
               break;
            }
         }
      }

      if (var1 != -1 && var1 < 9) {
         var1 += 36;
      }

      return var1;
   }

   public static void clickSlot(int var0, int var1) {
      if (mc.player != null
         && mc.gameMode != null
         && mc.player.isAlive()
         && mc.player.containerMenu == mc.player.inventoryMenu
         && mc.player.inventoryMenu.getCarried().isEmpty()
         && (var0 == 40 || var0 >= 0 && var0 <= 8)
         && var1 >= 0
         && var1 < mc.player.inventoryMenu.slots.size()) {
         mc.gameMode.handleContainerInput(0, var1, var0, ContainerInput.SWAP, mc.player);
         int var2 = var0 == 40 ? 45 : var0 + 36;
         inventorySlotSnapshotList.removeIf(var0x -> var0x.getTickCooldown().hasElapsed(60));
         inventorySlotSnapshotList.add(
            new InventorySlots.InventorySlotSnapshot(
               var1, var2, mc.player.inventoryMenu.getSlot(var1).getItem().copy(), mc.player.inventoryMenu.getSlot(var2).getItem().copy()
            )
         );
      }
   }

   public static int findPotionSlot(Holder<MobEffect> var0) {
      int var1 = -1;
      if (mc.player != null) {
         for (int var2 = 0; var2 < mc.player.getInventory().getNonEquipmentItems().size(); var2++) {
            if (((ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var2)).has(DataComponents.POTION_CONTENTS)) {
               PotionContents var3 = (PotionContents)((ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var2))
                  .get(DataComponents.POTION_CONTENTS);

               for (MobEffectInstance var5 : var3.getAllEffects()) {
                  if (var5.getEffect().equals(var0)) {
                     var1 = var2;
                     break;
                  }
               }
            }
         }
      }

      if (var1 != -1 && var1 < 9) {
         var1 += 36;
      }

      return var1;
   }

   public static void setSelectedSlot(int var0) {
      if (var0 != count3) {
         if (var0 >= 0 && var0 <= 9) {
            count3 = var0;
            mc.player.connection.send(new ServerboundSetCarriedItemPacket(count3));
         }
      }
   }

   public static int findSlot(Item var0, boolean var1) {
      int var2 = -1;
      if (mc.player != null) {
         for (int var3 = 0; var3 < mc.player.getInventory().getNonEquipmentItems().size(); var3++) {
            if (((ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var3)).getItem().equals(var0)
               && (
                  !((ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var3))
                        .getHoverName()
                        .getString()
                        .toLowerCase(Locale.ROOT)
                        .contains(DRAKONID)
                     || !var1
               )) {
               var2 = var3;
               break;
            }
         }
      }

      if (var2 != -1 && var2 < 9) {
         var2 += 36;
      }

      return var2;
   }

   public static void clickAndClose(int var0, int var1) {
      clickSlot(var0, var1);
      PacketQueue.sendPacket2(new ServerboundContainerClosePacket(0));
   }

   public static int findBestTool(BlockState var0) {
      int var1 = -1;
      ItemStack var2 = null;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = (ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var3);
         if ((var2 == null || var2.getDestroySpeed(var0) < var4.getDestroySpeed(var0)) && var4.getDestroySpeed(var0) > 1.0F) {
            var2 = var4;
            var1 = var3;
         }
      }

      return var1;
   }

   public static void swapOffhand() {
      PacketQueue.sendPacket2(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
   }

   @Generated
   public static List<InventorySlots.InventorySlotSnapshot> getInventorySlotSnapshotList() {
      return inventorySlotSnapshotList;
   }

   public static class InventorySlotSnapshot {
      public final int count;
      public final int count2;
      public final ItemStack itemStack;
      public final ItemStack itemStack2;
      public final TickCooldown tickCooldown = new TickCooldown();

      @Generated
      public InventorySlotSnapshot(int var1, int var2, ItemStack var3, ItemStack var4) {
         this.count = var1;
         this.count2 = var2;
         this.itemStack = var3;
         this.itemStack2 = var4;
      }

      @Generated
      public ItemStack getItemStack2() {
         return this.itemStack2;
      }

      @Generated
      public TickCooldown getTickCooldown() {
         return this.tickCooldown;
      }

      @Generated
      public int getCount2() {
         return this.count2;
      }

      @Generated
      public int getCount() {
         return this.count;
      }

      @Generated
      public ItemStack getItemStack() {
         return this.itemStack;
      }
   }
}
