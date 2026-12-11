package dev.dimasik.client.module.misc;

import com.google.gson.JsonObject;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.CustomItemCatalog;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.SortPresetManager;
import dev.dimasik.client.system.ShopItemParser;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.Screen_10;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.equipment.Equippable;

public final class InventorySort extends Module {
   public static final int TEXT_13 = 41;
   public static final int TEXT_22 = 39;
   public static final int TEXT_32 = 38;
   public static final int TEXT_42 = 37;
   public static final int TEXT_5 = 36;
   public static final int TEXT_6 = 40;
   public static final String SHAR = "Шар";
   public static final String TYKVA = "Тыква";
   public static final String GOLOVA_DZHEKA = "Голова Джека";
   public static final String SILKA = "Силка";
   public static final String SKORKA = "Скорка";
   public static final String OGNESTOYKA = "Огнестойка";
   private static final int[] counts = getSortOrder();
   private final InventorySort.SortEntry[] sortEntrys = new InventorySort.SortEntry[41];
   private SortPresetManager manager = new SortPresetManager();
   private volatile JsonObject json = this.manager.toJson();
   private BooleanSupplier booleanSupplier = () -> false;
   private boolean enabled4;
   private boolean enabled22 = true;
   private final SliderSetting delay;
   private final BooleanSetting otkrytPanel;
   private final Stopwatch stopwatch;
   private final EventListener<PlayerTickEvent> eventListener;
   private boolean enabled3;
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private static final String INVENTORYSORT = "InventorySort";
   private static final String SORTIRUET_INVENTORY_VYBRANNOMU = "Сортирует инвентарь по выбранному шаблону";
   private static final String DELAY = "Задержка";
   private static final float TEXT_7 = 50.0F;
   private static final float TEXT_8 = 250.0F;
   private static final float TEXT_9 = 10.0F;
   private static final String OTKRYT_PANEL = "Открыть панель";
   private static final String H2 = "H";
   private static final String INVENTORY_OTSORTIROVAN = "Инвентарь отсортирован";
   private static final String I2 = "I";
   private static final String SNACHALA_RASSTAV_ITEMS = "Сначала расставь предметы в шаблоне";
   private static final String TYKVA2 = "Тыква";
   private static final String GOLOVA_DZHEKA2 = "Голова Джека";
   private static final String SHAR2 = "Шар";
   private static final String GOLOVY = "Головы";
   private static final String KHORUS = "Хорус";
   private static final String SILKA2 = "Силка";
   private static final String ZELE_SILY = "Зелье силы";
   private static final String SKORKA2 = "Скорка";
   private static final String ZELE_SKOROSTI = "Зелье скорости";
   private static final String OGNESTOYKA2 = "Огнестойка";
   private static final String OGNESTOYKOST = "Огнестойкость";
   private static final String CHARKA = "Чарка";
   private static final String ZOLOTOE_YABLOKO = "Золотое яблоко";
   private static final String OBSIDIAN = "Обсидиан";
   private static final String CRYSTAL_EDGES = "Кристалл Края";
   private static final String ENDER_ZHEMCHUG = "Эндер-жемчуг";
   private static final String FEYERVERK = "Фейерверк";
   private static final String TOTEM = "Тотем";
   private static final String SCHIT = "Щит";
   private static final String ELITRY = "Элитры";
   private static final String SHLEM = "Шлем";
   private static final String NAGRUDNIK = "Нагрудник";
   private static final String PONOZHI = "Поножи";
   private static final String BOTINKI = "Ботинки";
   private static final String MECH = "Меч";
   private static final String KIRKA = "Кирка";
   private static final String TOPOR = "Топор";
   private static final String LOPATA = "Лопата";
   private static final String FUNTIME = "Funtime";
   private static final String ENDER_ZHEMCHUG2 = "Эндер-жемчуг";
   private static final String FEYERVERK2 = "Фейерверк";
   private static final String KHORUS2 = "Хорус";
   private static final String OBSIDIAN2 = "Обсидиан";
   private static final String CRYSTAL_EDGES2 = "Кристалл Края";
   private static final String TOTEM2 = "Тотем";
   private static final String SCHIT2 = "Щит";
   private static final String TEXT_10 = "[★]";
   private static final String TEXT_11 = "[⚡]";
   private static final String XXX = "xxx";
   private static final int count5 = Integer.MIN_VALUE;
   private static final String SHAR3 = "Шар";
   private static final String TYKVA3 = "Тыква";
   private static final String GOLOVA_DZHEKA3 = "Голова Джека";
   private static final String GOLOVA_DZHEKA4 = "голова джека";
   private static final String DZHEKA = "джека";
   private static final String S = "\\s+";
   private static final String TEXT_12 = " ";
   private static final String SILKA3 = "Силка";
   private static final String SKORKA3 = "Скорка";
   private static final String OGNESTOYKA3 = "Огнестойка";
   private static final String SILKA4 = "Силка";
   private static final String SKORKA4 = "Скорка";
   private static final String OGNESTOYKA4 = "Огнестойка";
   private static final String SILKA5 = "Силка";
   private static final String SKORKA5 = "Скорка";
   private static final String OGNESTOYKA5 = "Огнестойка";

   private void addSortEntryById(int var1, Identifier var2, String var3, int var4, InventorySort.SortCategory var5) {
      if (var1 >= 0 && var1 < 41 && var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         Item var6 = (Item)BuiltInRegistries.ITEM.getValue(var2);
         ItemStack var7 = this.buildSortStack(var5, var3, new ItemStack(var6));
         String var8 = this.getDisplayName(var5, var3, var7);
         if (!var7.isEmpty()) {
            this.sortEntrys[var1] = new InventorySort.SortEntry(var7.copyWithCount(1), var8, Math.max(1, var4), var5);
         }
      }
   }

   @Override
   public void onEnable() {
      this.toggleScreen();
   }

   public void swapEntries(int var1, int var2) {
      if (this.swapSlots(var1, var2)) {
         InventorySort.SortEntry var3 = this.sortEntrys[var2];
         this.sortEntrys[var2] = this.sortEntrys[var1];
         this.sortEntrys[var1] = var3;
         this.collectEntries2();
      }
   }

   public void addSortEntry(int var1, ItemStack var2, String var3, InventorySort.SortCategory var4) {
      if (this.canSortSlot(var1, var2) && var4 != null) {
         this.refreshEntries2();
         String var5 = this.getDisplayName(var4, var3, var2);
         this.sortEntrys[var1] = new InventorySort.SortEntry(this.buildSortStack(var4, var5, var2), var5, Math.max(1, var2.getCount()), var4);
         this.collectEntries2();
      }
   }

   public void loadPreset(String var1) {
      this.manager.renamePreset(var1);
      this.load();
   }

   private void reset() {
      this.count = -1;
      this.count2 = -1;
      this.count4 = 0;
      this.count3 = 8;
   }

   public void startSort2() {
      if (mc.player != null) {
         this.refreshEntries2();
         if (!this.hasItems()) {
            NotificationManager.addNotification(I2, SNACHALA_RASSTAV_ITEMS, -1);
         } else {
            this.storeCarried();
            this.reset();
            this.enabled3 = true;
            this.stopwatch.reset();
         }
      }
   }

   private static CustomItemCatalog.CatalogItemDefinition findCatalogItem(String var0) {
      return CustomItemCatalog.catalogItemDefinitionList.stream().filter(var1 -> var1.name().equals(var0)).findFirst().orElse(null);
   }

   private void sort() {
      this.reset();
      this.enabled3 = false;
      this.enabled4 = true;
      this.refreshEntries2();
      this.load();
   }

   public boolean hasItems() {
      this.refreshEntries2();

      for (InventorySort.SortEntry var4 : this.sortEntrys) {
         if (var4 != null && !var4.stack().isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private static String stripSymbols(String var0) {
      return var0.replace(TEXT_10, "").replace(TEXT_11, "").replace(XXX, "").trim();
   }

   public void sortIfNeeded() {
      if (this.manager.hasChanges()) {
         this.sort();
      }
   }

   private int findEmptySlot(int var1, int var2) {
      for (int var3 = 8; var3 >= 0; var3--) {
         if (var3 != var1 && var3 != var2) {
            InventorySort.SortEntry var4 = this.sortEntrys[var3];
            if (var4 == null && this.getStackBySlot(var3).isEmpty()) {
               return var3;
            }
         }
      }

      for (int var5 = 8; var5 >= 0; var5--) {
         if (var5 != var1 && var5 != var2) {
            return var5;
         }
      }

      return 8;
   }

   private boolean matchesEntry(InventorySort.SortEntry var1, ItemStack var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         return switch (var1.kind()) {
            case NORMAL -> var2.getItem() == var1.stack().getItem();
            case BALL -> var2.is(Items.PLAYER_HEAD) && !this.isJackHead(var2);
            case PUMPKIN -> this.isJackHead(var2);
            case POTION -> this.hasPotionEffect(var2, this.getEffect(var1.name()));
            case FUNTIME -> {
               CustomItemCatalog.CatalogItemDefinition var3 = findCatalogItem(var1.name());
               yield var3 != null && var3.matches(var2);
            }
         };
      } else {
         return false;
      }
   }

   public void placeItem(int var1, ItemStack var2, String var3) {
      this.addSortEntry(var1, var2, var3, this.getCategory3(var2));
   }

   public boolean swapSlots(int var1, int var2) {
      this.refreshEntries2();
      if (var1 < 0 || var1 >= 41 || var1 == var2 || this.sortEntrys[var1] == null) {
         return false;
      } else {
         return !this.canSortSlot(var2, this.sortEntrys[var1].stack()) ? false : this.sortEntrys[var2] == null || this.canSortSlot(var1, this.sortEntrys[var2].stack());
      }
   }

   public void adjustCount(int var1, int var2) {
      if (var1 >= 0 && var1 < 41) {
         this.refreshEntries2();
         InventorySort.SortEntry var3 = this.sortEntrys[var1];
         if (var3 != null) {
            int var4 = Math.clamp(var3.count() + var2, 1, var3.stack().getMaxStackSize());
            if (var4 != var3.count()) {
               this.sortEntrys[var1] = new InventorySort.SortEntry(var3.stack(), var3.name(), var4, var3.kind());
               this.collectEntries2();
            }
         }
      }
   }

   private boolean canEquip(int var1, ItemStack var2) {
      EquipmentSlot var3 = this.getEquipmentSlot(var1);
      if (var3 == null) {
         return true;
      }

      if (var3 == EquipmentSlot.HEAD && var2.is(Items.PLAYER_HEAD)) {
         return true;
      }

      Equippable var4 = (Equippable)var2.get(DataComponents.EQUIPPABLE);
      return var4 != null && var4.slot() == var3;
   }

   private Holder<MobEffect> getEffect(String var1) {
      if (SILKA5.equals(var1)) {
         return MobEffects.STRENGTH;
      } else if (SKORKA5.equals(var1)) {
         return MobEffects.SPEED;
      } else {
         return OGNESTOYKA5.equals(var1) ? MobEffects.FIRE_RESISTANCE : null;
      }
   }

   private void storeCarried() {
      if (mc.player != null && mc.gameMode != null) {
         ItemStack var1 = mc.player.inventoryMenu.getCarried();
         if (!var1.isEmpty()) {
            int var2 = -1;

            for (int var3 = 9; var3 < 36; var3++) {
               if (this.getStackBySlot(var3).isEmpty()) {
                  var2 = var3;
                  break;
               }
            }

            if (var2 < 0) {
               for (int var4 = 0; var4 < 9; var4++) {
                  if (this.getStackBySlot(var4).isEmpty()) {
                     var2 = var4;
                     break;
                  }
               }
            }

            if (var2 >= 0) {
               mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, toMenuSlot(var2), 0, ContainerInput.PICKUP, mc.player);
            }
         }
      }
   }

   public void setBooleanSupplier(BooleanSupplier var1) {
      this.booleanSupplier = var1;
   }

   public void startSort() {
      this.manager.removePreset();
      this.reset();
      this.enabled3 = false;
      this.enabled4 = true;
      this.refreshEntries2();
      this.load();
   }

   private void swapSlots2(int var1, int var2) {
      int var3 = toMenuSlot(var1);
      int var4 = toMenuSlot(var2);
      if (var3 >= 0 && var4 >= 0 && var3 != var4) {
         int var5 = mc.player.inventoryMenu.containerId;
         if (var1 >= 0 && var1 < 9) {
            this.swapSlot(var5, var4, var1);
         } else if (var2 >= 0 && var2 < 9) {
            this.swapSlot(var5, var3, var2);
         } else if (var1 == 40) {
            this.swapSlot(var5, var4, 40);
         } else if (var2 == 40) {
            this.swapSlot(var5, var3, 40);
         } else {
            this.count = var1;
            this.count2 = var2;
            this.count3 = this.findEmptySlot(var1, var2);
            this.count4 = 0;
            this.sortContainer();
         }
      }
   }

   public List<InventorySort.InventorySortEntry> buildEntries() {
      if (this.getPreset() == SortPresetManager.SortPreset.FUNTIME) {
         return this.collectEntries();
      }

      ArrayList var1 = new ArrayList();
      this.addSortEntry(var1, TYKVA2, GOLOVA_DZHEKA2, this.getPlaceholder(), InventorySort.SortCategory.PUMPKIN);
      this.addSortEntry(var1, SHAR2, GOLOVY, this.getHeadItem(), InventorySort.SortCategory.BALL);
      this.addSortEntry(var1, KHORUS, "", new ItemStack(Items.CHORUS_FRUIT), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, SILKA2, ZELE_SILY, this.createSplashPotion(Potions.STRENGTH), InventorySort.SortCategory.POTION);
      this.addSortEntry(var1, SKORKA2, ZELE_SKOROSTI, this.createSplashPotion(Potions.SWIFTNESS), InventorySort.SortCategory.POTION);
      this.addSortEntry(var1, OGNESTOYKA2, OGNESTOYKOST, this.createSplashPotion(Potions.FIRE_RESISTANCE), InventorySort.SortCategory.POTION);
      this.addSortEntry(var1, CHARKA, "", new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, ZOLOTOE_YABLOKO, "", new ItemStack(Items.GOLDEN_APPLE), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, OBSIDIAN, "", new ItemStack(Items.OBSIDIAN), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, CRYSTAL_EDGES, "", new ItemStack(Items.END_CRYSTAL), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, ENDER_ZHEMCHUG, "", new ItemStack(Items.ENDER_PEARL), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, FEYERVERK, "", new ItemStack(Items.FIREWORK_ROCKET), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, TOTEM, "", new ItemStack(Items.TOTEM_OF_UNDYING), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, SCHIT, "", new ItemStack(Items.SHIELD), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, ELITRY, "", new ItemStack(Items.ELYTRA), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, SHLEM, "", new ItemStack(Items.NETHERITE_HELMET), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, NAGRUDNIK, "", new ItemStack(Items.NETHERITE_CHESTPLATE), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, PONOZHI, "", new ItemStack(Items.NETHERITE_LEGGINGS), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, BOTINKI, "", new ItemStack(Items.NETHERITE_BOOTS), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, MECH, "", new ItemStack(Items.NETHERITE_SWORD), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, KIRKA, "", new ItemStack(Items.NETHERITE_PICKAXE), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, TOPOR, "", new ItemStack(Items.NETHERITE_AXE), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, LOPATA, "", new ItemStack(Items.NETHERITE_SHOVEL), InventorySort.SortCategory.NORMAL);
      return var1;
   }

   private void sortContainer() {
      int var1 = mc.player.inventoryMenu.containerId;
      int var2 = toMenuSlot(this.count);
      int var3 = toMenuSlot(this.count2);
      if (this.count4 == 0) {
         this.swapSlot(var1, var3, this.count3);
      } else if (this.count4 == 1) {
         this.swapSlot(var1, var2, this.count3);
      } else {
         this.swapSlot(var1, var3, this.count3);
      }

      this.count4++;
      if (this.count4 > 2) {
         this.reset();
      }
   }

   private boolean isJackHead(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         String var2 = this.normalizeName(var1.getHoverName().getString());
         return var2.contains(GOLOVA_DZHEKA4) || var2.contains(DZHEKA);
      } else {
         return false;
      }
   }

   private static ItemStack createItemStack(CustomItemCatalog.CatalogItemDefinition var0) {
      ItemStack var1 = ShopItemParser.getItem(stripSymbols(var0.name()));
      return var1 == null ? var0.stack() : var1.copyWithCount(1);
   }

   private boolean hasPotionEffect(ItemStack var1, Holder<MobEffect> var2) {
      if (var2 != null && var1 != null && !var1.isEmpty()) {
         if (!var1.is(Items.POTION) && !var1.is(Items.SPLASH_POTION) && !var1.is(Items.LINGERING_POTION)) {
            return false;
         }

         PotionContents var3 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         if (var3 == null) {
            return false;
         }

         for (MobEffectInstance var5 : var3.getAllEffects()) {
            if (var5.getEffect().equals(var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private ItemStack createSplashPotion(Holder<Potion> var1) {
      return PotionContents.createItemStack(Items.SPLASH_POTION, var1);
   }

   private List<InventorySort.InventorySortEntry> collectEntries() {
      ArrayList var1 = new ArrayList();

      for (CustomItemCatalog.CatalogItemDefinition var3 : CustomItemCatalog.catalogItemDefinitionList) {
         this.addSortEntry(var1, var3.name(), FUNTIME, createItemStack(var3), InventorySort.SortCategory.FUNTIME);
      }

      this.addSortEntry(var1, ENDER_ZHEMCHUG2, "", new ItemStack(Items.ENDER_PEARL), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, FEYERVERK2, "", new ItemStack(Items.FIREWORK_ROCKET), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, KHORUS2, "", new ItemStack(Items.CHORUS_FRUIT), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, OBSIDIAN2, "", new ItemStack(Items.OBSIDIAN), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, CRYSTAL_EDGES2, "", new ItemStack(Items.END_CRYSTAL), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, TOTEM2, "", new ItemStack(Items.TOTEM_OF_UNDYING), InventorySort.SortCategory.NORMAL);
      this.addSortEntry(var1, SCHIT2, "", new ItemStack(Items.SHIELD), InventorySort.SortCategory.NORMAL);
      return var1;
   }

   private InventorySort.SortEntry createSortEntry(ItemStack var1) {
      if (this.getPreset() == SortPresetManager.SortPreset.FUNTIME) {
         CustomItemCatalog.CatalogItemDefinition var4 = CustomItemCatalog.findDefinition(var1);
         return var4 != null
            ? new InventorySort.SortEntry(createItemStack(var4), var4.name(), var1.getCount(), InventorySort.SortCategory.FUNTIME)
            : new InventorySort.SortEntry(
               var1.copyWithCount(1), var1.getHoverName().getString(), var1.getCount(), InventorySort.SortCategory.NORMAL
            );
      } else {
         InventorySort.SortCategory var2 = this.getCategory3(var1);
         String var3 = this.getDisplayName(var2, var1.getHoverName().getString(), var1);
         return new InventorySort.SortEntry(this.buildSortStack(var2, var3, var1), var3, var1.getCount(), var2);
      }
   }

   public boolean canSortSlot(int var1, ItemStack var2) {
      return var1 >= 0 && var1 < 41 && var2 != null && !var2.isEmpty() && this.canEquip(var1, var2);
   }

   private ItemStack getStackBySlot(int var1) {
      if (mc.player == null) {
         return ItemStack.EMPTY;
      }

      if (var1 >= 0 && var1 < 36) {
         return mc.player.getInventory().getItem(var1);
      }

      return switch (var1) {
         case 36 -> mc.player.getItemBySlot(EquipmentSlot.FEET);
         case 37 -> mc.player.getItemBySlot(EquipmentSlot.LEGS);
         case 38 -> mc.player.getItemBySlot(EquipmentSlot.CHEST);
         case 39 -> mc.player.getItemBySlot(EquipmentSlot.HEAD);
         case 40 -> mc.player.getOffhandItem();
         default -> ItemStack.EMPTY;
      };
   }

   public boolean isEnabled4() {
      return this.manager.hasPreset2();
   }

   private ItemStack getHeadItem() {
      ItemStack var1 = this.findHeadItem(false);
      return var1.isEmpty() ? new ItemStack(Items.PLAYER_HEAD) : var1;
   }

   private EquipmentSlot getEquipmentSlot(int var1) {
      return switch (var1) {
         case 36 -> EquipmentSlot.FEET;
         case 37 -> EquipmentSlot.LEGS;
         case 38 -> EquipmentSlot.CHEST;
         case 39 -> EquipmentSlot.HEAD;
         default -> null;
      };
   }

   private void addSortEntry(List<InventorySort.InventorySortEntry> var1, String var2, String var3, ItemStack var4, InventorySort.SortCategory var5) {
      if (var4 != null && !var4.isEmpty()) {
         var1.add(new InventorySort.InventorySortEntry(var2, var3, var4.copyWithCount(1), var5));
      }
   }

   public void applyPreset(String var1) {
      if (this.manager.selectPreset(var1)) {
         this.reset();
         this.enabled3 = false;
         this.enabled4 = true;
         this.refreshEntries2();
         this.load();
      }
   }

   public boolean hasPreset() {
      return this.manager.hasPreset();
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      if (this.enabled3) {
         if (mc.player == null || mc.level == null || mc.gameMode == null) {
            this.enabled3 = false;
         } else if (!(mc.gui.screen() instanceof Screen_10)) {
            if (!(mc.player.containerMenu instanceof InventoryMenu)) {
               this.enabled3 = false;
            } else if (this.stopwatch.hasElapsed(this.delay.getValue().longValue())) {
               if (!mc.player.inventoryMenu.getCarried().isEmpty()) {
                  this.storeCarried();
                  this.stopwatch.reset();
               } else {
                  if (!this.sortStep()) {
                     this.storeCarried();
                     this.reset();
                     this.enabled3 = false;
                     NotificationManager.addNotification(H2, INVENTORY_OTSORTIROVAN, -1);
                  }
               }
            }
         }
      }
   }

   public boolean getEnabled22() {
      return this.enabled22;
   }

   private InventorySort.SortCategory getCategory3(ItemStack var1) {
      if (this.isJackHead(var1)) {
         return InventorySort.SortCategory.PUMPKIN;
      } else if (var1.is(Items.PLAYER_HEAD)) {
         return InventorySort.SortCategory.BALL;
      } else {
         return this.getPotionType(var1) != null ? InventorySort.SortCategory.POTION : InventorySort.SortCategory.NORMAL;
      }
   }

   private ItemStack buildSortStack(InventorySort.SortCategory var1, String var2, ItemStack var3) {
      return switch (var1) {
         case NORMAL -> var3.copyWithCount(1);
         case BALL -> this.getHeadItem();
         case PUMPKIN -> this.getPlaceholder();
         case POTION -> this.getPotionStack(var2);
         case FUNTIME -> {
            CustomItemCatalog.CatalogItemDefinition var4 = findCatalogItem(var2);
            yield var4 == null ? var3.copyWithCount(1) : createItemStack(var4);
         }
      };
   }

   public void applyPreset(SortPresetManager.SortPreset var1) {
      if (var1 != this.manager.getCurrentPreset()) {
         this.manager.savePreset(var1);
         this.load();
      }
   }

   public void setManager(SortPresetManager var1) {
      this.manager = var1;
      this.enabled4 = true;
      this.json = this.manager.toJson();
      this.enabled22 = true;
   }

   public void refreshEntries() {
      if (mc.player != null) {
         this.refreshEntries2();

         for (int var1 = 0; var1 < 41; var1++) {
            ItemStack var2 = this.getStackBySlot(var1);
            this.sortEntrys[var1] = var2.isEmpty() ? null : this.createSortEntry(var2);
         }

         this.collectEntries2();
      }
   }

   private void toggleScreen() {
      if (mc.player != null) {
         if (!this.isEnabled()) {
            this.enable();
         } else {
            this.reset();
            this.enabled3 = false;
            mc.gui.setScreen(new Screen_10(this));
         }
      }
   }

   public SortPresetManager.SortPreset getPreset() {
      return this.manager.getCurrentPreset();
   }

   @Override
   public void onDisable() {
      this.reset();
      this.enabled3 = false;
      this.storeCarried();
   }

   private ItemStack findHeadItem(boolean var1) {
      if (mc.player == null) {
         return ItemStack.EMPTY;
      }

      ItemStack var2 = mc.player.getItemBySlot(EquipmentSlot.HEAD);
      if (this.isPlayerHead(var2, var1)) {
         return var2.copyWithCount(1);
      }

      ItemStack var3 = mc.player.getOffhandItem();
      if (this.isPlayerHead(var3, var1)) {
         return var3.copyWithCount(1);
      }

      for (int var4 = 0; var4 < 36; var4++) {
         ItemStack var5 = mc.player.getInventory().getItem(var4);
         if (this.isPlayerHead(var5, var1)) {
            return var5.copyWithCount(1);
         }
      }

      return ItemStack.EMPTY;
   }

   public void clearEntry(int var1) {
      this.refreshEntries2();
      if (var1 >= 0 && var1 < 41 && this.sortEntrys[var1] != null) {
         this.sortEntrys[var1] = null;
         this.collectEntries2();
      }
   }

   public void clearEntries() {
      this.refreshEntries2();

      for (int var1 = 0; var1 < this.sortEntrys.length; var1++) {
         this.sortEntrys[var1] = null;
      }

      this.collectEntries2();
   }

   private ItemStack getPotionStack(String var1) {
      if (SILKA3.equals(var1)) {
         return this.createSplashPotion(Potions.STRENGTH);
      } else if (SKORKA3.equals(var1)) {
         return this.createSplashPotion(Potions.SWIFTNESS);
      } else {
         return OGNESTOYKA3.equals(var1) ? this.createSplashPotion(Potions.FIRE_RESISTANCE) : this.createSplashPotion(Potions.STRENGTH);
      }
   }

   private int findSlotFor(int var1, InventorySort.SortEntry var2) {
      int var3 = -1;
      int var4 = count5;

      for (int var5 = 0; var5 < 41; var5++) {
         if (var5 != var1) {
            ItemStack var6 = this.getStackBySlot(var5);
            if (this.matchesEntry(var2, var6) && this.canEquip(var1, var6)) {
               InventorySort.SortEntry var7 = this.sortEntrys[var5];
               if (var7 == null || !this.matchesEntry(var7, var6) || var7.count() > 1 && var6.getCount() != var7.count()) {
                  int var8 = var7 == null ? 200 : 80;
                  if (var5 >= 0 && var5 < 9) {
                     var8 += 25;
                  }

                  var8 -= Math.abs(var6.getCount() - var2.count());
                  if (var8 > var4) {
                     var4 = var8;
                     var3 = var5;
                  }
               }
            }
         }
      }

      return var3;
   }

   private ItemStack getPlaceholder() {
      ItemStack var1 = this.findHeadItem(true);
      if (!var1.isEmpty()) {
         return var1;
      }

      ItemStack var2 = new ItemStack(Items.PLAYER_HEAD);
      var2.set(DataComponents.CUSTOM_NAME, Component.literal(GOLOVA_DZHEKA3));
      return var2;
   }

   private void load() {
      this.json = this.manager.toJson();
      this.enabled22 = this.booleanSupplier.getAsBoolean();
   }

   public void refresh() {
      this.load();
   }

   public void applyPreset2(String var1) {
      this.manager.createPreset(var1);
      this.load();
   }

   private boolean sortStep() {
      if (this.count >= 0) {
         this.sortContainer();
         this.stopwatch.reset();
         return true;
      }

      for (int var4 : counts) {
         InventorySort.SortEntry var5 = this.sortEntrys[var4];
         if (var5 != null && !var5.stack().isEmpty()) {
            ItemStack var6 = this.getStackBySlot(var4);
            if (!this.matchesEntry(var5, var6) || var5.count() > 1 && var6.getCount() != var5.count()) {
               int var7 = this.findSlotFor(var4, var5);
               if (var7 >= 0) {
                  this.swapSlots2(var4, var7);
                  this.stopwatch.reset();
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void collectEntries2() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.sortEntrys.length; var2++) {
         InventorySort.SortEntry var3 = this.sortEntrys[var2];
         if (var3 != null && !var3.stack().isEmpty()) {
            var1.add(
               new SortPresetManager.SortPresetEntry(
                  var2, BuiltInRegistries.ITEM.getKey(var3.stack().getItem()).toString(), var3.name(), var3.count(), var3.kind().name()
               )
            );
         }
      }

      this.manager.savePresets(var1);
      this.load();
   }

   public void applySort() {
      if (this.manager.syncPresets()) {
         this.sort();
      }
   }

   private void swapSlot(int var1, int var2, int var3) {
      mc.gameMode.handleContainerInput(var1, var2, var3, ContainerInput.SWAP, mc.player);
   }

   private void refreshEntries2() {
      if (this.enabled4 && mc.player != null) {
         Arrays.fill(this.sortEntrys, null);

         for (SortPresetManager.SortPresetEntry var2 : this.manager.getCurrentPresets()) {
            this.addSortEntryById(var2.index(), Identifier.tryParse(var2.item()), var2.name(), var2.count(), InventorySort.SortCategory.valueOf(var2.kind()));
         }

         this.enabled4 = false;
      }
   }

   public List<String> getPresetNames() {
      return this.manager.getPresets();
   }

   private static int toMenuSlot(int var0) {
      if (var0 >= 0 && var0 < 9) {
         return 36 + var0;
      }

      if (var0 >= 9 && var0 < 36) {
         return var0;
      }

      return switch (var0) {
         case 36 -> 8;
         case 37 -> 7;
         case 38 -> 6;
         case 39 -> 5;
         case 40 -> 45;
         default -> -1;
      };
   }

   public InventorySort() {
      super(INVENTORYSORT, SORTIRUET_INVENTORY_VYBRANNOMU, Category.MISC);
      this.delay = new SliderSetting(DELAY, TEXT_7, 0.0F, TEXT_8).setValue4(TEXT_9);
      this.otkrytPanel = new BooleanSetting(OTKRYT_PANEL).setRunnable(this::toggleScreen).disable();
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onPlayerTick;
      this.count = -1;
      this.count2 = -1;
      this.count3 = 8;
      this.addSettings(this.delay, this.otkrytPanel);
   }

   private String getDisplayName(InventorySort.SortCategory var1, String var2, ItemStack var3) {
      return switch (var1) {
         case NORMAL, FUNTIME -> var2 != null && !var2.isBlank() ? var2 : var3.getHoverName().getString();
         case BALL -> SHAR3;
         case PUMPKIN -> TYKVA3;
         case POTION -> {
            String var4 = this.getPotionType(var3);
            yield var4 != null ? var4 : var2;
         }
      };
   }

   private String normalizeName(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replaceAll(S, TEXT_12).trim();
   }

   private boolean isPlayerHead(ItemStack var1, boolean var2) {
      return var1.is(Items.PLAYER_HEAD) && this.isJackHead(var1) == var2;
   }

   public JsonObject toJson2() {
      return this.json.deepCopy();
   }

   public String getStatusText() {
      return this.manager.getText2();
   }

   private static int[] getSortOrder() {
      int[] var0 = new int[41];
      int var1 = 0;
      var0[var1++] = 39;
      var0[var1++] = 38;
      var0[var1++] = 37;
      var0[var1++] = 36;
      var0[var1++] = 40;
      int var2 = 0;

      while (var2 < 9) {
         var0[var1++] = var2++;
      }

      var2 = 9;

      while (var2 < 36) {
         var0[var1++] = var2++;
      }

      return var0;
   }

   public InventorySort.SortEntry[] getSortedEntries() {
      this.refreshEntries2();
      return this.sortEntrys;
   }

   private String getPotionType(ItemStack var1) {
      if (this.hasPotionEffect(var1, MobEffects.STRENGTH)) {
         return SILKA4;
      } else if (this.hasPotionEffect(var1, MobEffects.SPEED)) {
         return SKORKA4;
      } else {
         return this.hasPotionEffect(var1, MobEffects.FIRE_RESISTANCE) ? OGNESTOYKA4 : null;
      }
   }

   public enum SortCategory {
      NORMAL,
      BALL,
      PUMPKIN,
      POTION,
      FUNTIME;
   }

   public record InventorySortEntry(String name, String subtitle, ItemStack stack, InventorySort.SortCategory kind) {
      public String label() {
         return this.kind == InventorySort.SortCategory.FUNTIME ? InventorySort.stripSymbols(this.name) : this.name;
      }
   }

   public record SortEntry(ItemStack stack, String name, int count, InventorySort.SortCategory kind) {
      public String label() {
         return this.kind == InventorySort.SortCategory.FUNTIME ? InventorySort.stripSymbols(this.name) : this.name;
      }
   }
}
