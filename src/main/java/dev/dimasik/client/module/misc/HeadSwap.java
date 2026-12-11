package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import lombok.Generated;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class HeadSwap extends Module {
   private static final int TEXT_12 = 5;
   private final IntegerSetting bind;
   private ItemStack itemStack;
   private String text3;
   private final InventoryAction inventoryAction;
   private boolean enabled3;
   private int count;
   private ItemStack itemStack2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private static final String HEADSWAP = "HeadSwap";
   private static final String SVAPAET_DOBAVLENNYY_ITEM = "Свапает добавленный предмет на голову и обратно";
   private static final String BIND = "Бинд";
   private static final String LEGITNYY = "Легитный";

   public HeadSwap() {
      super(HEADSWAP, SVAPAET_DOBAVLENNYY_ITEM, Category.MISC);
      this.bind = new IntegerSetting(BIND, -1);
      this.itemStack = ItemStack.EMPTY;
      this.text3 = "";
      this.inventoryAction = new InventoryAction();
      this.count = -1;
      this.itemStack2 = ItemStack.EMPTY;
      this.eventListener = this::tick;
      this.eventListener2 = this::onKeyInput;
      this.addSettings(this.bind);
   }

   private int findHeadSlot() {
      for (int var1 = 0; var1 < mc.player.getInventory().getNonEquipmentItems().size(); var1++) {
         if (this.matches((ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var1))) {
            return toMenuSlot(var1);
         }
      }

      return -1;
   }

   private int takeSlot() {
      if (!this.itemStack2.isEmpty()) {
         int var1 = this.findItemSlot(this.itemStack2);
         if (var1 >= 0) {
            this.itemStack2 = ItemStack.EMPTY;
            return var1;
         }
      }

      int var2 = this.findEmptySlot();
      this.itemStack2 = ItemStack.EMPTY;
      return var2;
   }

   private boolean isHeadEquipped() {
      return this.matches(mc.player.getItemBySlot(EquipmentSlot.HEAD));
   }

   public void reset() {
      this.itemStack = ItemStack.EMPTY;
      this.text3 = "";
      this.itemStack2 = ItemStack.EMPTY;
   }

   private int findEmptySlot() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (mc.player.getInventory().getItem(var1).isEmpty()) {
            return var1 + 36;
         }
      }

      for (int var2 = 9; var2 < 36; var2++) {
         if (mc.player.getInventory().getItem(var2).isEmpty()) {
            return var2;
         }
      }

      return -1;
   }

   public void setItem(Identifier var1, String var2) {
      if (var1 != null && BuiltInRegistries.ITEM.containsKey(var1) && var2 != null && !var2.isBlank()) {
         Item var3 = (Item)BuiltInRegistries.ITEM.getValue(var1);
         this.itemStack = new ItemStack(var3);
         this.text3 = var2;
      } else {
         this.reset();
      }
   }

   public boolean isReady() {
      return this.itemStack != null && !this.itemStack.isEmpty() && !this.text3.isBlank();
   }

   @Generated
   public String getText3() {
      return this.text3;
   }

   private int findItemSlot(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (int var2 = 0; var2 < mc.player.getInventory().getNonEquipmentItems().size(); var2++) {
            ItemStack var3 = (ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var2);
            if (ItemStack.isSameItemSameComponents(var3, var1)) {
               return toMenuSlot(var2);
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public boolean setHead(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         ItemStack var2 = var1.copy();
         var2.setCount(1);
         this.itemStack = var2;
         this.text3 = var1.getHoverName().getString();
         this.itemStack2 = ItemStack.EMPTY;
         return true;
      } else {
         return false;
      }
   }

   private static int toMenuSlot(int var0) {
      return var0 < 9 ? var0 + 36 : var0;
   }

   @Generated
   public ItemStack getItemStack() {
      return this.itemStack;
   }

   private void swapHead2() {
      if (InventorySlots.isHotbarSlot(this.count)) {
         if (this.inventoryAction.runWithDelay(() -> InventorySlots.clickSlot(InventorySlots.normalizeSlot(this.count), 5), true)
            == InventoryAction.ActionResult.SUCCESS) {
            this.count = -1;
         }
      } else if (this.inventoryAction.runWithDelay(this::swapHead3, true) == InventoryAction.ActionResult.SUCCESS) {
         this.count = -1;
      }
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null) {
         if (this.bind.getValue() >= 0) {
            if (var1.getCount2() == 1 && var1.getCount() == this.bind.getValue()) {
               this.enabled3 = true;
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.enabled3 = false;
      this.count = -1;
      this.itemStack2 = ItemStack.EMPTY;
   }

   private boolean matches(ItemStack var1) {
      return this.isReady() && var1 != null && !var1.isEmpty()
         ? ItemStack.isSameItemSameComponents(var1, this.itemStack) || var1.getHoverName().getString().equalsIgnoreCase(this.text3)
         : false;
   }

   private void restoreHead() {
      if (this.enabled3) {
         this.enabled3 = false;
         if (this.isReady()) {
            if (this.isHeadEquipped()) {
               this.count = this.takeSlot();
            } else {
               this.itemStack2 = mc.player.getItemBySlot(EquipmentSlot.HEAD).copy();
               this.count = this.findHeadSlot();
            }
         }
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (mc.gui.screen() == null) {
            this.restoreHead();
            if (this.count >= 0) {
               if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY)) {
                  this.swapHead2();
               } else {
                  this.swapHead();
               }
            }
         }
      }
   }

   private void swapHead() {
      if (InventorySlots.isHotbarSlot(this.count)) {
         InventorySlots.clickSlot(InventorySlots.normalizeSlot(this.count), 5);
      } else {
         this.swapHead3();
      }

      this.count = -1;
   }

   public Identifier getTexture() {
      return !this.isReady() ? null : BuiltInRegistries.ITEM.getKey(this.itemStack.getItem());
   }

   private void swapHead3() {
      InventorySlots.clickSlot(8, this.count);
      InventorySlots.clickSlot(8, 5);
      InventorySlots.clickSlot(8, this.count);
   }
}
