package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.PotionSwapScreen;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.NonNullList;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class PotionSwap extends Module {
   private static final int TEXT_12 = 8;
   private final IntegerSetting koleso;
   private final List<ItemStack> itemStackList;
   private PotionSwap.PotionSwapPhase potionSwapPhase;
   private int count;
   private int count2;
   private int count3;
   private boolean enabled3;
   private boolean enabled22;
   private PotionSwapScreen potionSwapScreen;
   private final InventoryAction inventoryAction;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String POTIONSWAP = "PotionSwap";
   private static final String KOLESO_DLYA_BYSTROGO = "Колесо для быстрого выбора и броска зелий";
   private static final String KOLESO = "Колесо";

   public void startSwap(int var1) {
      if (this.canAct() && this.potionSwapPhase == PotionSwap.PotionSwapPhase.IDLE && var1 >= 0 && var1 < this.itemStackList.size()) {
         int var2 = this.findPotionSlot(this.itemStackList.get(var1));
         if (var2 != -1) {
            this.count = var2;
            this.count2 = mc.player.getInventory().getSelectedSlot();
            this.enabled3 = InventorySlots.isHotbarSlot(var2);
            this.potionSwapPhase = PotionSwap.PotionSwapPhase.EQUIP;
         }
      }
   }

   public PotionSwap() {
      super(POTIONSWAP, KOLESO_DLYA_BYSTROGO, Category.MISC);
      this.koleso = new IntegerSetting(KOLESO, -1);
      this.itemStackList = new ArrayList<>();
      this.potionSwapPhase = PotionSwap.PotionSwapPhase.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.inventoryAction = new InventoryAction();
      this.eventListener = this::onKeyInput;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::renderScreen;
      this.addSettings(this.koleso);
   }

   public int allocateSlot() {
      if (this.itemStackList.size() >= 8) {
         return Math.max(0, this.itemStackList.size() - 1);
      }

      this.itemStackList.add(ItemStack.EMPTY);
      return this.itemStackList.size() - 1;
   }

   private boolean containsStack(List<ItemStack> var1, ItemStack var2) {
      for (ItemStack var4 : var1) {
         if (ItemStack.isSameItemSameComponents(var4, var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      if (mc.gui.screen() instanceof PotionSwapScreen var1) {
         var1.finish(false);
      }

      this.potionSwapScreen = null;
      if (this.potionSwapPhase != PotionSwap.PotionSwapPhase.IDLE && this.enabled22 && this.canAct()) {
         if (this.enabled3) {
            InventorySlots.setSelectedSlot(this.count2);
         } else if (this.count >= 0) {
            InventorySlots.clickSlot(8, this.count);
         }
      }

      this.reset();
   }

   private void swapPotion() {
      if (this.enabled3) {
         InventorySlots.setSelectedSlot(this.count2);
         this.reset();
      } else {
         if (this.inventoryAction.runWithDelay(() -> InventorySlots.clickSlot(8, this.count), true) == InventoryAction.ActionResult.SUCCESS) {
            InventorySlots.setSelectedSlot(this.count2);
            this.reset();
         }
      }
   }

   public List<ItemStack> getItemStackList() {
      return this.itemStackList;
   }

   public boolean hasPotion(ItemStack var1) {
      return this.findPotionSlot(var1) != -1;
   }

   private void fillSlots() {
      if (this.itemStackList.isEmpty()) {
         List var1 = this.collectPotions();

         for (int var2 = 0; var2 < 3; var2++) {
            this.itemStackList.add(var2 < var1.size() ? (ItemStack)var1.get(var2) : ItemStack.EMPTY);
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.potionSwapPhase != PotionSwap.PotionSwapPhase.IDLE && this.canAct()) {
         if (this.count3 > 0) {
            this.count3--;
         } else {
            switch (this.potionSwapPhase) {
               case EQUIP:
                  this.throwPotion();
                  break;
               case THROW:
                  this.throwPotion2();
                  break;
               case RESTORE:
                  this.swapPotion();
            }
         }
      }
   }

   private void throwPotion2() {
      mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
      this.count3 = 1;
      this.potionSwapPhase = PotionSwap.PotionSwapPhase.RESTORE;
   }

   private boolean isThrowablePotion(ItemStack var1) {
      return var1 != null && (var1.is(Items.SPLASH_POTION) || var1.is(Items.LINGERING_POTION));
   }

   private void reset() {
      this.potionSwapPhase = PotionSwap.PotionSwapPhase.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.count3 = 0;
      this.enabled3 = false;
      this.enabled22 = false;
   }

   public PotionSwapScreen getPotionSwapScreen() {
      return this.potionSwapScreen;
   }

   private boolean canAct() {
      return mc.player != null && mc.level != null && mc.gameMode != null;
   }

   private int findPotionSlot(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && this.canAct()) {
         NonNullList var2 = mc.player.getInventory().getNonEquipmentItems();

         for (int var3 = 0; var3 < var2.size(); var3++) {
            if (ItemStack.isSameItemSameComponents((ItemStack)var2.get(var3), var1)) {
               return var3 < 9 ? var3 + 36 : var3;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public void setSlotItem(int var1, ItemStack var2) {
      if (var1 >= 0 && var1 < this.itemStackList.size() && this.isThrowablePotion(var2)) {
         ItemStack var3 = var2.copy();
         var3.setCount(1);
         this.itemStackList.set(var1, var3);
      }
   }

   public void setPotionSwapScreen(PotionSwapScreen var1) {
      this.potionSwapScreen = var1;
   }

   private void renderScreen(Render2DEvent var1) {
      if (this.potionSwapScreen != null && var1.getGraphics() != null) {
         if (this.potionSwapScreen.renderClosing(var1.getGraphics())) {
            this.potionSwapScreen = null;
         }
      }
   }

   public void removePotion(int var1) {
      if (var1 >= 0 && var1 < this.itemStackList.size() && this.itemStackList.size() > 2) {
         this.itemStackList.remove(var1);
      }
   }

   public List<ItemStack> collectPotions() {
      ArrayList var1 = new ArrayList();
      if (!this.canAct()) {
         return var1;
      }

      for (ItemStack var3 : mc.player.getInventory().getNonEquipmentItems()) {
         if (this.isThrowablePotion(var3) && !this.containsStack(var1, var3)) {
            ItemStack var4 = var3.copy();
            var4.setCount(1);
            var1.add(var4);
         }
      }

      return var1;
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (var1.getCount() == this.koleso.getValue() && this.koleso.getValue() >= 0) {
         if (var1.getCount2() == 1 && mc.gui.screen() == null && this.canAct() && this.potionSwapPhase == PotionSwap.PotionSwapPhase.IDLE) {
            this.fillSlots();
            mc.gui.setScreen(new PotionSwapScreen(this, this.koleso.getValue()));
         } else if (var1.getCount2() == 0 && mc.gui.screen() instanceof PotionSwapScreen var2) {
            var2.finish(true);
         }
      }
   }

   private void throwPotion() {
      if (this.enabled3) {
         InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(this.count));
         this.enabled22 = true;
         this.count3 = 1;
         this.potionSwapPhase = PotionSwap.PotionSwapPhase.THROW;
      } else {
         if (this.inventoryAction.runWithDelay(() -> InventorySlots.clickSlot(8, this.count), true) == InventoryAction.ActionResult.SUCCESS) {
            InventorySlots.setSelectedSlot(8);
            this.enabled22 = true;
            this.count3 = 1;
            this.potionSwapPhase = PotionSwap.PotionSwapPhase.THROW;
         }
      }
   }

   private enum PotionSwapPhase {
      IDLE,
      EQUIP,
      THROW,
      RESTORE;
   }
}
