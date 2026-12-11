package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.ArrowPickerScreen;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ArrowSwap extends Module {
   public static final int TEXT_12 = 2;
   public static final int TEXT_22 = 6;
   private static final int TEXT_32 = 9;
   private static final int TEXT_42 = 36;
   private final IntegerSetting klavishaSvapa;
   private final List<ItemStack> itemStackList;
   private final List<String> textList;
   private final InventoryAction inventoryAction;
   private ArrowPickerScreen arrowPickerScreen;
   private int count;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String ARROWSWAP = "ArrowSwap";
   private static final String KOLESO_DLYA_SVAPA = "Колесо для свапа стрел в инвентаре";
   private static final String KLAVISHA_SVAPA = "Клавиша свапа";
   private static final String LEGITNYY = "Легитный";
   private static final String REYDZHOVYY = "Рейджовый";
   private static final String M = "M";
   private static final String STRELA_INVE = "Стрела в инве";

   private void resetSwap() {
      if (this.count != -1) {
         this.swapArrows();
         this.notifySelected();
         this.count = -1;
      }
   }

   private void renderPicker(Render2DEvent var1) {
      if (this.arrowPickerScreen != null && var1.getGraphics() != null) {
         if (this.arrowPickerScreen.renderClosing(var1.getGraphics())) {
            this.arrowPickerScreen = null;
         }
      }
   }

   public int getSize() {
      return this.itemStackList.size();
   }

   public ItemStack getArrow(int var1) {
      return var1 >= 0 && var1 < this.itemStackList.size() ? this.itemStackList.get(var1) : ItemStack.EMPTY;
   }

   private int findArrowSlot(ItemStack var1, String var2) {
      if (var1 != null && !var1.isEmpty() && mc.player != null) {
         int var3 = this.findArrowSlot();
         NonNullList var4 = mc.player.getInventory().getNonEquipmentItems();

         for (int var5 = 0; var5 < var4.size(); var5++) {
            int var6 = this.toHotbarSlot(var5);
            if (var6 != var3) {
               ItemStack var7 = (ItemStack)var4.get(var5);
               if (this.matchesArrow(var7, var1, var2)) {
                  return var6;
               }
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public int reserveSlot() {
      if (this.itemStackList.size() >= 6) {
         return Math.max(0, this.itemStackList.size() - 1);
      }

      this.itemStackList.add(ItemStack.EMPTY);
      this.textList.add("");
      return this.itemStackList.size() - 1;
   }

   private void notifySelected() {
      ItemStack var1 = mc.player.getInventory().getItem(this.findArrowSlot());
      if (!var1.isEmpty()) {
         NotificationManager.add(M, var1.getHoverName(), STRELA_INVE, -1, var1);
      }
   }

   private int getSlot() {
      return this.findArrowSlot();
   }

   public boolean isValidSlot(int var1) {
      return var1 >= 0
         && var1 < this.itemStackList.size()
         && !this.itemStackList.get(var1).isEmpty()
         && (this.isArrowAvailable(this.itemStackList.get(var1), this.textList.get(var1)) || this.findArrowSlot(this.itemStackList.get(var1), this.textList.get(var1)) != -1);
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.gui.screen() == null) {
         if (this.count != -1) {
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY)) {
               this.finishSwap();
            } else if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(REYDZHOVYY)) {
               this.resetSwap();
            }
         }
      }
   }

   private int findArrowSlot() {
      if (mc.player == null) {
         return 9;
      }

      for (int var1 = 9; var1 < 36; var1++) {
         if (isArrow(mc.player.getInventory().getItem(var1))) {
            return var1;
         }
      }

      return 9;
   }

   public void removeSlot(int var1) {
      if (this.itemStackList.size() > 2) {
         int var2 = var1 >= 0 && var1 < this.itemStackList.size() ? var1 : this.itemStackList.size() - 1;
         this.itemStackList.remove(var2);
         this.textList.remove(var2);
      }
   }

   private void initSlots() {
      if (this.itemStackList.isEmpty()) {
         for (int var1 = 0; var1 < 3; var1++) {
            this.itemStackList.add(ItemStack.EMPTY);
            this.textList.add("");
         }
      }
   }

   private void moveStack(int var1, int var2) {
      MultiPlayerGameMode var3 = mc.gameMode;
      LocalPlayer var4 = mc.player;
      int var5 = var4.inventoryMenu.containerId;
      var3.handleContainerInput(var5, var1, 0, ContainerInput.PICKUP, var4);
      var3.handleContainerInput(var5, var2, 0, ContainerInput.PICKUP, var4);
      var3.handleContainerInput(var5, var1, 0, ContainerInput.PICKUP, var4);
   }

   public void setArrow(int var1, ItemStack var2) {
      if (var1 >= 0 && var1 < this.itemStackList.size() && var2 != null && !var2.isEmpty() && isArrow(var2)) {
         ItemStack var3 = var2.copy();
         var3.setCount(1);
         this.itemStackList.set(var1, var3);
         this.textList.set(var1, var2.getHoverName().getString());
      }
   }

   private boolean matchesArrow(ItemStack var1, ItemStack var2, String var3) {
      return ItemStack.isSameItemSameComponents(var1, var2) || !var3.isBlank() && var1.getHoverName().getString().equalsIgnoreCase(var3);
   }

   private int toHotbarSlot(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   public ArrowSwap() {
      super(ARROWSWAP, KOLESO_DLYA_SVAPA, Category.COMBAT);
      this.klavishaSvapa = new IntegerSetting(KLAVISHA_SVAPA, -1);
      this.itemStackList = new ArrayList<>();
      this.textList = new ArrayList<>();
      this.inventoryAction = new InventoryAction();
      this.count = -1;
      this.eventListener = this::onTick;
      this.eventListener2 = this::handleKey;
      this.eventListener3 = this::renderPicker;
      this.addSettings(this.klavishaSvapa);
      this.initSlots();
   }

   private void finishSwap() {
      if (this.count != -1 && this.inventoryAction.runWithDelay(this::swapArrows, true) == InventoryAction.ActionResult.SUCCESS) {
         this.notifySelected();
         this.count = -1;
      }
   }

   public void handleKey(KeyInputEvent var1) {
      if (var1.getCount() == this.klavishaSvapa.getValue() && this.klavishaSvapa.getValue() >= 0) {
         if (var1.getCount2() == 1 && mc.gui.screen() == null) {
            this.initSlots();
            mc.gui.setScreen(new ArrowPickerScreen(this, this.klavishaSvapa.getValue()));
         } else if (var1.getCount2() == 0 && mc.gui.screen() instanceof ArrowPickerScreen var2) {
            var2.finish(true);
         }
      }
   }

   private boolean isArrowAvailable(ItemStack var1, String var2) {
      if (mc.player != null && var1 != null && !var1.isEmpty()) {
         ItemStack var3 = mc.player.getInventory().getItem(this.findArrowSlot());
         return var3.isEmpty() ? false : this.matchesArrow(var3, var1, var2);
      } else {
         return false;
      }
   }

   public void setArrowPickerScreen(ArrowPickerScreen var1) {
      this.arrowPickerScreen = var1;
   }

   public static boolean isArrow(ItemStack var0) {
      return var0 != null && (var0.is(Items.ARROW) || var0.is(Items.SPECTRAL_ARROW) || var0.is(Items.TIPPED_ARROW));
   }

   public ArrowPickerScreen getArrowPickerScreen() {
      return this.arrowPickerScreen;
   }

   private void swapArrows() {
      int var1 = this.count;
      int var2 = this.getSlot();
      if (var1 >= 0 && var2 >= 0 && var1 != var2) {
         this.moveStack(var1, var2);
      }
   }

   @Override
   public void onDisable() {
      if (mc.gui.screen() instanceof ArrowPickerScreen var1) {
         var1.finish(false);
      }

      this.arrowPickerScreen = null;
      this.count = -1;
   }

   public void selectArrow(int var1) {
      if (var1 >= 0 && var1 < this.itemStackList.size() && !this.itemStackList.get(var1).isEmpty()) {
         if (!this.isArrowAvailable(this.itemStackList.get(var1), this.textList.get(var1))) {
            int var2 = this.findArrowSlot(this.itemStackList.get(var1), this.textList.get(var1));
            if (var2 != -1) {
               this.count = var2;
            }
         }
      }
   }
}
