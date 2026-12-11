package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.NamedTaskScheduler;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.TaskScheduler;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.Screen_5;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtPrinterTagVisitor;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringUtil;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoSwap extends Module {
   private static final String MINECRAFT_PLAYER_HEAD = "minecraft:player_head@count=1#746f5fd026d01d8bf903146741d073afd590a109d4e459a9019a1d5f76571356";
   private final MultiChoiceSetting mode;
   private final MultiChoiceSetting firstItem;
   private final MultiChoiceSetting secondItem;
   private final MultiChoiceSetting thirdItem;
   private final ModeSetting cerberusItemSignature;
   private final ModeSetting cerberusItemData;
   private final CheckboxSetting ignoreObychnyeTotemy;
   private final IntegerSetting klavishaSvapa;
   private final IntegerSetting svapSferyTserbera;
   private AutoSwap.HandSlot handSlot;
   private boolean enabled3;
   private Screen_5 screen_5;
   private final NamedTaskScheduler namedTaskScheduler;
   private final InventoryAction inventoryAction;
   private int count;
   private final ItemStack[] itemStacks;
   private final String[] texts;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String AUTOSWAP = "AutoSwap";
   private static final String AVTOMATICHESKI_PEREMESCHAET_ITEMS = "Автоматически перемещает предметы между главной и второй руками";
   private static final String MODE = "Режим";
   private static final String NORMAL = "Обычный";
   private static final String TROYNOY = "Тройной";
   private static final String FIRST_ITEM = "Первый предмет";
   private static final String SFERA_SHAR = "Сфера, Шар";
   private static final String TALISMAN = "Талисман";
   private static final String SCHIT = "Щит";
   private static final String ZOLOTOE_YABLOKO = "Золотое яблоко";
   private static final String SECOND_ITEM = "Второй предмет";
   private static final String SFERA_SHAR2 = "Сфера, Шар";
   private static final String TALISMAN2 = "Талисман";
   private static final String SCHIT2 = "Щит";
   private static final String ZOLOTOE_YABLOKO2 = "Золотое яблоко";
   private static final String THIRD_ITEM = "Третий предмет";
   private static final String SFERA_SHAR3 = "Сфера, Шар";
   private static final String TALISMAN3 = "Талисман";
   private static final String SCHIT3 = "Щит";
   private static final String ZOLOTOE_YABLOKO3 = "Золотое яблоко";
   private static final String CERBERUS_ITEM_SIGNATURE = "Cerberus Item Signature";
   private static final String MINECRAFT_PLAYER_HEAD2 = "minecraft:player_head@count=1#746f5fd026d01d8bf903146741d073afd590a109d4e459a9019a1d5f76571356";
   private static final String CERBERUS_ITEM_DATA = "Cerberus Item Data Signature";
   private static final String IGNORE_OBYCHNYE_TOTEMY = "Игнорировать обычные тотемы";
   private static final String KLAVISHA_SVAPA = "Клавиша свапа";
   private static final String SVAP_SFERY_TSERBERA = "Свап Сферы Цербера";
   private static final String TROYNOY2 = "Тройной";
   private static final String LEGITNYY = "Легитный";
   private static final String REYDZHOVYY = "Рейджовый";
   private static final String SWAP = "swap";
   private static final String M = "M";
   private static final String LEVOY_RUKE = "В левой руке";
   private static final String SFERA_SHAR4 = "Сфера, Шар";
   private static final String TALISMAN4 = "Талисман";
   private static final String SCHIT4 = "Щит";
   private static final String LYUBAYA_FOOD = "Любая еда";
   private static final String ZOLOTOE_YABLOKO4 = "Золотое яблоко";
   private static final String SFERA_SHAR5 = "Сфера, Шар";
   private static final String TALISMAN5 = "Талисман";
   private static final String SCHIT5 = "Щит";
   private static final String LYUBAYA_FOOD2 = "Любая еда";
   private static final String ZOLOTOE_YABLOKO5 = "Золотое яблоко";
   private static final String SFERA_SHAR6 = "Сфера, Шар";
   private static final String TALISMAN6 = "Талисман";
   private static final String SCHIT6 = "Щит";
   private static final String LYUBAYA_FOOD3 = "Любая еда";
   private static final String ZOLOTOE_YABLOKO6 = "Золотое яблоко";
   private static final String S = "\\s+";
   private static final String TEXT_12 = " ";
   private static final String SFERA_TSERBERA = "сфера цербера";
   private static final String CERBERUS_SPHERE = "cerberus sphere";
   private static final String SHA_256 = "SHA-256";
   private static final String TALISMAN7 = "Талисман";
   private static final String TALISMAN8 = "Талисман";
   private static final String TROYNOY3 = "Тройной";
   private static final String TALISMAN9 = "Талисман";
   private static final String TROYNOY4 = "Тройной";

   private boolean isTotem2(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && var1.is(Items.TOTEM_OF_UNDYING) && !this.isTotem(var1);
   }

   private int findSlot(ItemStack var1, String var2) {
      if (var1 != null && !var1.isEmpty() && mc.player != null && !this.shouldSwapItem(var1)) {
         NonNullList var3 = mc.player.getInventory().getNonEquipmentItems();

         for (int var4 = 0; var4 < var3.size(); var4++) {
            ItemStack var5 = (ItemStack)var3.get(var4);
            if (!this.shouldSwapItem(var5)
               && (ItemStack.isSameItemSameComponents(var5, var1) || !var2.isBlank() && var5.getHoverName().getString().equalsIgnoreCase(var2))) {
               return this.toInventorySlot(var4);
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private boolean isSwapKeySet() {
      return this.svapSferyTserbera.getValue() >= 0;
   }

   private int findSlot() {
      if (mc.player == null) {
         return -1;
      }

      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = mc.player.getInventory().getItem(var1);
         if (this.isHeadItem(var2)) {
            this.updateItemData(var2);
            return this.toInventorySlot(var1);
         }
      }

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = mc.player.getInventory().getItem(var3);
         if (this.trySwap(var4)) {
            return this.toInventorySlot(var3);
         }
      }

      return -1;
   }

   private Item getFirstItem() {
      return switch (this.firstItem.getModuleOption().getText()) {
         case SFERA_SHAR4 -> Items.PLAYER_HEAD;
         case TALISMAN4 -> Items.TOTEM_OF_UNDYING;
         case SCHIT4 -> Items.SHIELD;
         case LYUBAYA_FOOD -> null;
         case ZOLOTOE_YABLOKO4 -> Items.GOLDEN_APPLE;
         default -> Items.AIR;
      };
   }

   private String serializeItem(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && mc.level != null) {
         ItemStack var2 = var1.copy();
         var2.setCount(1);
         Tag var3 = (Tag)ItemStack.CODEC.encodeStart(mc.level.registryAccess().createSerializationContext(NbtOps.INSTANCE), var2).result().orElse(null);
         if (var3 == null) {
            return "";
         }

         String var4 = new SnbtPrinterTagVisitor().visit(var3);
         String var5 = BuiltInRegistries.ITEM.getKey(var2.getItem()).toString();

         try {
            byte[] var6 = MessageDigest.getInstance(SHA_256).digest(var4.getBytes(StandardCharsets.UTF_8));
            return var5 + HexFormat.of().formatHex(var6);
         } catch (NoSuchAlgorithmException var7) {
            return "";
         }
      } else {
         return "";
      }
   }

   private boolean isSwapTarget(ItemStack var1, String var2) {
      if (mc.player != null && var1 != null && !var1.isEmpty() && !this.shouldSwapItem(var1)) {
         ItemStack var3 = mc.player.getOffhandItem();
         return !var3.isEmpty() && !this.shouldSwapItem(var3)
            ? ItemStack.isSameItemSameComponents(var3, var1) || !var2.isBlank() && var3.getHoverName().getString().equalsIgnoreCase(var2)
            : false;
      } else {
         return false;
      }
   }

   private boolean isHeadItem(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         String var2 = StringUtil.stripColor(var1.getHoverName().getString())
            .toLowerCase(Locale.ROOT)
            .replace('ё', 'е')
            .replace(' ', ' ')
            .trim()
            .replaceAll(S, TEXT_12);
         return var2.contains(SFERA_TSERBERA) || var2.contains(CERBERUS_SPHERE);
      } else {
         return false;
      }
   }

   public boolean setSlotItem(int var1, ItemStack var2) {
      if (var1 >= 0 && var1 < this.itemStacks.length && var2 != null && !var2.isEmpty() && !this.shouldSwapItem(var2)) {
         ItemStack var3 = var2.copy();
         var3.setCount(1);
         this.itemStacks[var1] = var3;
         this.texts[var1] = var2.getHoverName().getString();
         return true;
      } else {
         return false;
      }
   }

   private void scheduleSwap() {
      int var1 = this.count;
      this.namedTaskScheduler.addTask(SWAP, () -> this.namedTaskScheduler.queueTask(40, var1), this.namedTaskScheduler::sendCloseContainer);
      this.count = -1;
   }

   public boolean isValidSlot(int var1) {
      return var1 >= 0
         && var1 < this.itemStacks.length
         && !this.itemStacks[var1].isEmpty()
         && !this.shouldSwapItem(this.itemStacks[var1])
         && (this.isSwapTarget(this.itemStacks[var1], this.texts[var1]) || this.findSlot(this.itemStacks[var1], this.texts[var1]) != -1);
   }

   private Item getItem() {
      return switch (this.secondItem.getModuleOption().getText()) {
         case SFERA_SHAR5 -> Items.PLAYER_HEAD;
         case TALISMAN5 -> Items.TOTEM_OF_UNDYING;
         case SCHIT5 -> Items.SHIELD;
         case LYUBAYA_FOOD2 -> null;
         case ZOLOTOE_YABLOKO5 -> Items.GOLDEN_APPLE;
         default -> Items.AIR;
      };
   }

   public void swapItem(int var1) {
      if (var1 >= 0 && var1 < this.itemStacks.length && !this.itemStacks[var1].isEmpty() && !this.shouldSwapItem(this.itemStacks[var1])) {
         if (!this.isSwapTarget(this.itemStacks[var1], this.texts[var1])) {
            ItemStack var2 = this.itemStacks[var1].copy();
            String var3 = this.texts[var1];
            if (this.findSlot(var2, var3) != -1) {
               boolean[] var4 = new boolean[]{false};
               int var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue();
               TaskScheduler.schedule(() -> {
                  if (!this.isSwapTarget(var2, var3)) {
                     int var4x = this.findSlot(var2, var3);
                     if (var4x != -1) {
                        InventorySlots.clickSlot(40, var4x);
                        var4[0] = true;
                     }
                  }
               }, () -> {
                  if (var4[0] && mc.player != null) {
                     this.notifyOffhand();
                  }
               }, var5);
            }
         }
      }
   }

   private int findFoodSlot() {
      int var1 = -1;
      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = mc.player.getInventory().getItem(var3);
         if (!this.shouldSwapItem(var4)) {
            FoodProperties var5 = (FoodProperties)var4.get(DataComponents.FOOD);
            if (var5 != null && var5.nutrition() > var2) {
               var2 = var5.nutrition();
               var1 = this.toInventorySlot(var3);
            }
         }
      }

      return var1;
   }

   public void onKeyInput(KeyInputEvent var1) {
      if (var1.getCount() == this.svapSferyTserbera.getValue() && this.svapSferyTserbera.getValue() >= 0) {
         if (var1.getCount2() == 1 && mc.gui.screen() == null) {
            int var4 = this.findSlot();
            if (var4 != -1) {
               this.count = var4;
            }
         }
      } else if (var1.getCount() == this.klavishaSvapa.getValue() && this.klavishaSvapa.getValue() >= 0) {
         if (!this.mode.matchesOption(TROYNOY2)) {
            if (mc.gui.screen() == null && var1.getCount2() == 1) {
               this.enabled3 = true;
            }
         } else {
            if (var1.getCount2() == 1 && mc.gui.screen() == null) {
               mc.gui.setScreen(new Screen_5(this, this.klavishaSvapa.getValue()));
            } else if (var1.getCount2() == 0 && mc.gui.screen() instanceof Screen_5 var2) {
               var2.finish(true);
            }
         }
      }
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && this.cerberusItemData.getValue().isBlank()) {
         for (ItemStack var3 : mc.player.getInventory().getNonEquipmentItems()) {
            if (this.isHeadItem(var3)) {
               this.updateItemData(var3);
               if (!this.cerberusItemData.getValue().isBlank()) {
                  break;
               }
            }
         }

         if (this.isHeadItem(mc.player.getOffhandItem())) {
            this.updateItemData(mc.player.getOffhandItem());
         }
      }

      if (mc.gui.screen() == null) {
         if (this.enabled3) {
            this.tickSwap();
         }

         if (this.count != -1) {
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY)) {
               this.scheduleSwap();
            } else if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(REYDZHOVYY)) {
               this.cancelSwap();
            }
         }
      }
   }

   private int toInventorySlot(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   private Item getThirdItem() {
      return this.getItemForOption(this.thirdItem);
   }

   private void cancelSwap() {
      this.namedTaskScheduler.queueTask(40, this.count);
      this.namedTaskScheduler.sendCloseContainer();
      this.count = -1;
   }

   private String getItemSignature(ItemStack var1) {
      ItemStack var2 = var1.copy();
      var2.setCount(1);
      var2.remove(DataComponents.CUSTOM_NAME);
      var2.remove(DataComponents.ITEM_NAME);
      var2.remove(DataComponents.REPAIR_COST);
      ItemStack var3 = new ItemStack(Items.PLAYER_HEAD);
      var3.remove(DataComponents.ITEM_NAME);
      return ItemStack.isSameItemSameComponents(var2, var3) ? "" : this.serializeItem(var2);
   }

   private int findSwapSlot() {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = mc.player.getInventory().getItem(var1);
         if (!this.shouldSwapItem(var2) && this.isTotem2(var2)) {
            return this.toInventorySlot(var1);
         }
      }

      return -1;
   }

   private void renderScreen(Render2DEvent var1) {
      if (this.screen_5 != null && var1.getGraphics() != null) {
         if (this.screen_5.renderClosing(var1.getGraphics())) {
            this.screen_5 = null;
         }
      }
   }

   public Screen_5 getScreen_5() {
      return this.screen_5;
   }

   public ItemStack getStack(int var1) {
      if (var1 >= 0 && var1 < this.itemStacks.length) {
         ItemStack var2 = this.itemStacks[var1];
         return this.shouldSwapItem(var2) ? ItemStack.EMPTY : var2;
      } else {
         return ItemStack.EMPTY;
      }
   }

   private boolean isTotem(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.TOTEM_OF_UNDYING)) {
         String var2 = StringUtil.stripColor(var1.getHoverName().getString()).trim();
         String var3 = StringUtil.stripColor(Component.translatable(Items.TOTEM_OF_UNDYING.getDescriptionId()).getString()).trim();
         return var2.equalsIgnoreCase(var3);
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      if (mc.gui.screen() instanceof Screen_5 var1) {
         var1.finish(false);
      }

      this.screen_5 = null;
      this.enabled3 = false;
      this.count = -1;
   }

   private int findItemSlot(Item var1) {
      if (var1 == Items.TOTEM_OF_UNDYING && this.ignoreObychnyeTotemy.getValue()) {
         return this.findSwapSlot();
      } else {
         return var1 == null ? this.findFoodSlot() : this.findSlotForItem(var1);
      }
   }

   private void notifyOffhand() {
      ItemStack var1 = mc.player.getOffhandItem();
      NotificationManager.add(M, var1.getHoverName(), LEVOY_RUKE, -1, var1);
   }

   private Item getItemForOption(MultiChoiceSetting var1) {
      return switch (var1.getModuleOption().getText()) {
         case SFERA_SHAR6 -> Items.PLAYER_HEAD;
         case TALISMAN6 -> Items.TOTEM_OF_UNDYING;
         case SCHIT6 -> Items.SHIELD;
         case LYUBAYA_FOOD3 -> null;
         case ZOLOTOE_YABLOKO6 -> Items.GOLDEN_APPLE;
         default -> Items.AIR;
      };
   }

   private void updateItemData(ItemStack var1) {
      String var2 = this.getItemSignature(var1);
      if (!var2.isEmpty()) {
         this.cerberusItemData.setValue(var2);
      }
   }

   private int findSlotForItem(Item var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = mc.player.getInventory().getItem(var2);
         if (!this.shouldSwapItem(var3) && var3.getItem() == var1) {
            return this.toInventorySlot(var2);
         }
      }

      return -1;
   }

   public AutoSwap() {
      super(AUTOSWAP, AVTOMATICHESKI_PEREMESCHAET_ITEMS, Category.COMBAT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(NORMAL), new ModuleOption(TROYNOY));
      this.firstItem = new MultiChoiceSetting(
         FIRST_ITEM,
         new ModuleOption(SFERA_SHAR),
         new ModuleOption(TALISMAN),
         new ModuleOption(SCHIT),
         new ModuleOption(ZOLOTOE_YABLOKO)
      );
      this.secondItem = new MultiChoiceSetting(
         SECOND_ITEM,
         new ModuleOption(SFERA_SHAR2),
         new ModuleOption(TALISMAN2),
         new ModuleOption(SCHIT2),
         new ModuleOption(ZOLOTOE_YABLOKO2)
      );
      this.thirdItem = new MultiChoiceSetting(
            THIRD_ITEM,
            new ModuleOption(SFERA_SHAR3),
            new ModuleOption(TALISMAN3),
            new ModuleOption(SCHIT3),
            new ModuleOption(ZOLOTOE_YABLOKO3)
         )
         .visibleWhen(() -> this.mode.matchesOption(TROYNOY4));
      this.cerberusItemSignature = new ModeSetting(CERBERUS_ITEM_SIGNATURE, MINECRAFT_PLAYER_HEAD2).visibleWhen(() -> false);
      this.cerberusItemData = new ModeSetting(CERBERUS_ITEM_DATA, "").visibleWhen(() -> false);
      this.ignoreObychnyeTotemy = new CheckboxSetting(IGNORE_OBYCHNYE_TOTEMY, true)
         .visibleWhen(() -> this.firstItem.matchesOption(TALISMAN7) || this.secondItem.matchesOption(TALISMAN8) || this.mode.matchesOption(TROYNOY3) && this.thirdItem.matchesOption(TALISMAN9));
      this.klavishaSvapa = new IntegerSetting(KLAVISHA_SVAPA, -1);
      this.svapSferyTserbera = new IntegerSetting(SVAP_SFERY_TSERBERA, 71);
      this.handSlot = AutoSwap.HandSlot.FIRST;
      this.enabled3 = false;
      this.namedTaskScheduler = new NamedTaskScheduler();
      this.inventoryAction = new InventoryAction();
      this.count = -1;
      this.itemStacks = new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY};
      this.texts = new String[]{"", "", ""};
      this.eventListener = this::onTick;
      this.eventListener2 = this::onKeyInput;
      this.eventListener3 = this::renderScreen;
      this.addSettings(this.mode, this.firstItem, this.secondItem, this.thirdItem, this.ignoreObychnyeTotemy, this.klavishaSvapa, this.svapSferyTserbera, this.cerberusItemSignature, this.cerberusItemData);
   }

   public void setScreen_5(Screen_5 var1) {
      this.screen_5 = var1;
   }

   private void tickSwap() {
      if (this.enabled3) {
         if (this.handSlot == AutoSwap.HandSlot.FIRST) {
            int var1 = this.findItemSlot(this.getFirstItem());
            if (var1 != -1) {
               this.count = var1;
            }

            this.handSlot = AutoSwap.HandSlot.SECOND;
         } else if (this.handSlot == AutoSwap.HandSlot.SECOND) {
            int var2 = this.findItemSlot(this.getItem());
            if (var2 != -1) {
               this.count = var2;
            }

            this.handSlot = AutoSwap.HandSlot.FIRST;
         }

         this.enabled3 = false;
      }
   }

   private boolean trySwap(ItemStack var1) {
      if (var1 == null || var1.isEmpty() || !var1.is(Items.PLAYER_HEAD)) {
         return false;
      } else if (this.isHeadItem(var1)) {
         this.updateItemData(var1);
         return true;
      } else {
         String var2 = this.cerberusItemData.getValue();
         if (var2 != null && !var2.isBlank() && var2.equals(this.getItemSignature(var1))) {
            return true;
         } else {
            String var3 = this.cerberusItemSignature.getValue();
            if (var3 != null && !var3.isBlank() && var3.equals(this.serializeItem(var1))) {
               this.updateItemData(var1);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private boolean shouldSwapItem(ItemStack var1) {
      return this.isSwapKeySet() && this.trySwap(var1);
   }

   public enum HandSlot {
      FIRST,
      SECOND;
   }
}
