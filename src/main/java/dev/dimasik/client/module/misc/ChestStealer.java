package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class ChestStealer extends Module {
   private final MultiChoiceSetting mode;
   private final SliderSetting delay;
   private final Set<Identifier> identifierSet;
   private final Stopwatch stopwatch;
   private final EventListener<PlayerTickEvent> eventListener;
   private int count;
   private static final String CHESTSTEALER = "ChestStealer";
   private static final String AVTOMATICHESKI_ZABIRAET_ITEMS = "Автоматически забирает предметы из контейнера";
   private static final String MODE = "Режим";
   private static final String ALL = "Все";
   private static final String KASTOM = "Кастом";
   private static final String DELAY = "Задержка";
   private static final float TEXT_12 = 100.0F;
   private static final float TEXT_22 = 1000.0F;
   private static final float TEXT_32 = 10.0F;
   private static final String ALL2 = "Все";

   public boolean removeIdentifier(Identifier var1) {
      return var1 != null && this.identifierSet.remove(var1);
   }

   public void setFilters(Collection<Identifier> var1) {
      this.identifierSet.clear();
      if (var1 != null) {
         this.identifierSet.addAll(var1);
      }
   }

   public ChestStealer() {
      super(CHESTSTEALER, AVTOMATICHESKI_ZABIRAET_ITEMS, Category.MISC);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(ALL), new ModuleOption(KASTOM));
      this.delay = new SliderSetting(DELAY, TEXT_12, 0.0F, TEXT_22).setValue4(TEXT_32);
      this.identifierSet = new LinkedHashSet<>();
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onTick;
      this.count = -1;
      this.addSettings(this.mode, this.delay);
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player == null || mc.gameMode == null) {
         this.resetSteal();
      } else if (!(mc.gui.screen() instanceof ContainerScreen)) {
         this.resetSteal();
      } else if (mc.player.containerMenu instanceof ChestMenu var2) {
         if (var2.containerId != this.count) {
            this.count = var2.containerId;
            this.stopwatch.reset();
         } else if (this.stopwatch.hasElapsed(this.delay.getValue().longValue())) {
            int var7 = var2.getRowCount() * 9;

            for (int var4 = 0; var4 < var7; var4++) {
               Slot var5 = var2.getSlot(var4);
               if (var5.hasItem() && var5.mayPickup(mc.player)) {
                  ItemStack var6 = var5.getItem();
                  if (this.shouldSteal(var6) && this.canFitItem(var6)) {
                     mc.gameMode.handleContainerInput(var2.containerId, var4, 0, ContainerInput.QUICK_MOVE, mc.player);
                     this.stopwatch.reset();
                     return;
                  }
               }
            }
         }
      } else {
         this.resetSteal();
      }
   }

   @Override
   public void onDisable() {
      this.resetSteal();
      super.onDisable();
   }

   public boolean addIdentifier(Identifier var1) {
      return var1 != null && this.identifierSet.add(var1);
   }

   public List<Identifier> getIdentifiers() {
      return List.copyOf(this.identifierSet);
   }

   private boolean canFitItem(ItemStack var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = mc.player.getInventory().getItem(var2);
         if (var3.isEmpty()) {
            return true;
         }

         if (ItemStack.isSameItemSameComponents(var1, var3) && var3.getCount() < var3.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   public boolean isBlacklisted(Identifier var1) {
      return this.identifierSet.contains(var1);
   }

   public void clear() {
      this.identifierSet.clear();
   }

   private void resetSteal() {
      this.count = -1;
      this.stopwatch.reset();
   }

   private boolean shouldSteal(ItemStack var1) {
      if (this.mode.matchesOption(ALL2)) {
         return true;
      }

      Identifier var2 = BuiltInRegistries.ITEM.getKey(var1.getItem());
      return this.identifierSet.contains(var2);
   }

   @Override
   public void onEnable() {
      this.stopwatch.reset();
      this.count = -1;
      super.onEnable();
   }
}
