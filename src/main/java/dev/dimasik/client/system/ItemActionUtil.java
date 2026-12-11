package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.mixin.MultiPlayerGameModeMixin;
import lombok.Generated;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.state.BlockState;

public final class ItemActionUtil implements MinecraftAccess {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void useItem(Item var0) {
      if (mc.player != null && mc.gameMode != null) {
         int var1 = findItemSlot(var0);
         if (var1 != -1) {
            int var2 = mc.player.getInventory().selected;
            boolean var3 = var1 < 9;
            if (var3 && var1 == var2) {
               if (mc.player.isUsingItem() && !mc.player.isBlocking()) {
                  mc.getConnection()
                     .send(
                        new ServerboundUseItemPacket(
                           InteractionHand.OFF_HAND,
                           mc.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                           mc.player.getYRot(),
                           mc.player.getXRot()
                        )
                     );
               } else {
                  mc.getConnection()
                     .send(
                        new ServerboundUseItemPacket(
                           InteractionHand.MAIN_HAND,
                           mc.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                           mc.player.getYRot(),
                           mc.player.getXRot()
                        )
                     );
               }
            } else if (var3) {
               useItem(var1, var2);
            } else {
               int var4 = var2 % 8 + 1;
               mc.gameMode.handleContainerInput(0, var1, var4, ContainerInput.SWAP, mc.player);
               useItem(var4, var2);
               mc.gameMode.handleContainerInput(0, var1, var4, ContainerInput.SWAP, mc.player);
            }
         }
      }
   }

   public static void swapSlots(int var0, int var1) {
      if (var0 != var1) {
         var0 = var0 < 9 ? var0 + 36 : var0;
         mc.gameMode.handleContainerInput(0, var0, 0, ContainerInput.SWAP, mc.player);
         mc.gameMode.handleContainerInput(0, var1, 0, ContainerInput.SWAP, mc.player);
         mc.gameMode.handleContainerInput(0, var0, 0, ContainerInput.SWAP, mc.player);
      }
   }

   public static void swapItems(int var0, int var1) {
      if (var0 != -1 && var1 != -1) {
         mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, var0, var1, ContainerInput.SWAP, mc.player);
         mc.getConnection().send(new ServerboundContainerClosePacket(0));
      }
   }

   public static boolean isHolding(Item var0) {
      return mc.player == null ? false : mc.player.getMainHandItem().is(var0) || mc.player.getOffhandItem().is(var0);
   }

   public static int findItemSlotInHotbar(Item var0) {
      return findSlot(var0, 0, 35);
   }

   @Generated
   private ItemActionUtil() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static int toInventorySlot(int var0) {
      return var0 >= 0 && var0 <= 8 ? 36 + var0 : var0;
   }

   public static int findItemSlot() {
      int var0 = -1;
      int var1 = -1;

      for (int var2 = 0; var2 < mc.player.getInventory().getNonEquipmentItems().size(); var2++) {
         ItemStack var3 = (ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var2);
         if (!var3.isEmpty() && !var3.is(Items.ELYTRA)) {
            Equippable var4 = (Equippable)var3.get(DataComponents.EQUIPPABLE);
            if (var4 != null && var4.slot() == EquipmentSlot.CHEST) {
               int var5 = getArmorTier(var3);
               if (var5 > var1) {
                  var1 = var5;
                  var0 = var2;
               }
            }
         }
      }

      return var0 >= 0 && var0 < 9 ? var0 + 36 : var0;
   }

   public static void switchItem2(ItemActionUtil.ItemSwitchMode var0, int var1, int var2) {
      if (var1 != -1 && var2 != -1 && var1 != DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getCount()) {
         switch (var0) {
            case Normal:
               mc.player.getInventory().selected = var1;
               ((MultiPlayerGameModeMixin)mc.gameMode).syncSelectedSlot$drug();
               break;
            case Silent:
               mc.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
               break;
            case Alternative:
               handleClick(ItemActionUtil.ItemActionType.Swap, var1, var2);
         }
      }
   }

   public static void swing(ItemActionUtil.SwingAction var0) {
      switch (var0) {
         case MainHand:
            mc.player.swing(InteractionHand.MAIN_HAND);
            break;
         case OffHand:
            mc.player.swing(InteractionHand.OFF_HAND);
            break;
         case Packet:
            mc.getConnection().send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      }
   }

   private static void useItem(int var0, int var1) {
      if (mc.player != null) {
         if (mc.player.isUsingItem() && !mc.player.isBlocking()) {
            swapSlots(var0, 45);
            mc.getConnection()
               .send(
                  new ServerboundUseItemPacket(
                     InteractionHand.OFF_HAND,
                     mc.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                     mc.player.getYRot(),
                     mc.player.getXRot()
                  )
               );
            swapSlots(var0, 45);
         } else {
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(var0));
            mc.getConnection()
               .send(
                  new ServerboundUseItemPacket(
                     InteractionHand.MAIN_HAND,
                     mc.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                     mc.player.getYRot(),
                     mc.player.getXRot()
                  )
               );
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
         }
      }
   }

   public static int findItemSlot(Item var0) {
      if (mc != null && mc.player != null) {
         for (int var1 = 0; var1 < 36; var1++) {
            ItemStack var2 = mc.player.getInventory().getItem(var1);
            if (!var2.isEmpty() && var2.getItem() == var0) {
               return var1;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static void handleClick(ItemActionUtil.ItemActionType var0, int var1, int var2) {
      if (var1 != -1 && var2 != -1) {
         switch (var0) {
            case Pickup:
               mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, toInventorySlot(var1), 0, ContainerInput.PICKUP, mc.player);
               mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, toInventorySlot(var2), 0, ContainerInput.PICKUP, mc.player);
               mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, toInventorySlot(var1), 0, ContainerInput.PICKUP, mc.player);
               break;
            case Swap:
               mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, var1, var2, ContainerInput.SWAP, mc.player);
         }
      }
   }

   private static int getArmorTier(ItemStack var0) {
      if (var0.is(Items.NETHERITE_CHESTPLATE)) {
         return 5;
      } else if (var0.is(Items.DIAMOND_CHESTPLATE)) {
         return 4;
      } else if (var0.is(Items.IRON_CHESTPLATE)) {
         return 3;
      } else if (var0.is(Items.CHAINMAIL_CHESTPLATE)) {
         return 2;
      } else if (var0.is(Items.GOLDEN_CHESTPLATE)) {
         return 1;
      } else {
         return var0.is(Items.LEATHER_CHESTPLATE) ? 0 : -1;
      }
   }

   public static int findSlot(Item var0, int var1, int var2) {
      for (int var3 = var2; var3 >= var1; var3--) {
         if (mc.player.getInventory().getItem(var3).getItem() == var0) {
            return var3;
         }
      }

      return -1;
   }

   public static int countItem(Item var0) {
      if (mc.player == null) {
         return 0;
      }

      int var1 = 0;

      for (ItemStack var3 : mc.player.getInventory().getNonEquipmentItems()) {
         if (!var3.isEmpty() && var3.getItem().equals(var0)) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   public static int findAxe() {
      for (int var0 = 0; var0 < 45; var0++) {
         ItemStack var1 = mc.player.getInventory().getItem(var0);
         if (!var1.isEmpty() && var1.getItem() instanceof AxeItem) {
            return var0;
         }
      }

      return -1;
   }

   public static void switchItem(ItemActionUtil.ItemSwitchMode var0, int var1, int var2) {
      if (var1 != -1 && var2 != -1 && var1 != DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getCount()) {
         switch (var0) {
            case Normal:
               mc.player.getInventory().selected = var2;
               ((MultiPlayerGameModeMixin)mc.gameMode).syncSelectedSlot$drug();
               break;
            case Silent:
               mc.getConnection().send(new ServerboundSetCarriedItemPacket(var2));
               break;
            case Alternative:
               handleClick(ItemActionUtil.ItemActionType.Swap, var1, var2);
         }
      }
   }

   public static int findBestSlot(BlockState var0, boolean var1) {
      if (mc.player == null) {
         return -1;
      }

      int var2 = -1;
      float var3 = 1.0F;
      int var4 = var1 ? 9 : 36;

      for (int var5 = 0; var5 < var4; var5++) {
         ItemStack var6 = mc.player.getInventory().getItem(var5);
         if (!var6.isEmpty()) {
            float var7 = var6.getDestroySpeed(var0);
            if (var7 > var3) {
               var3 = var7;
               var2 = var5;
            }
         }
      }

      return var2;
   }

   public static void selectSlot(int var0) {
      if (var0 != -1 && var0 != DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getCount()) {
         mc.getConnection().send(new ServerboundSetCarriedItemPacket(var0));
      }
   }

   public enum ItemActionType {
      Pickup,
      Swap;
   }

   public enum ItemSwitchMode implements Labeled {
      Normal("settings.normal"),
      Silent("settings.switch.silent"),
      Alternative("settings.switch.alternative"),
      None("settings.none");

      public final String text;

      @Override
      public String getText() {
         return this.text;
      }

      @Generated
      ItemSwitchMode(String var3) {
         this.text = var3;
      }
   }

   public enum SwingAction implements Labeled {
      MainHand("settings.swing.mainhand"),
      OffHand("settings.swing.offhand"),
      Packet("settings.packet"),
      None("settings.none");

      public final String text2;

      @Override
      public String getText() {
         return this.text2;
      }

      @Generated
      SwingAction(String var3) {
         this.text2 = var3;
      }
   }
}
