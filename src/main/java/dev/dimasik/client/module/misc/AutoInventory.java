package dev.dimasik.client.module.misc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.autobuy.AutoBuy;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.ShopItemParser;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.Screen_3;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.util.StringUtil;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

public final class AutoInventory extends Module {
   private static final Pattern pattern = Pattern.compile(AutoInventory.S_PRICE_S);
   private static final Pattern pattern2 = Pattern.compile(AutoInventory.D_S_S);
   private static final long TEXT_110 = 100L;
   private static final long TEXT_210 = 100L;
   private static final long TEXT_32 = 100L;
   private static final int TEXT_42 = 49;
   private final AutoInventory.AutoInventorySlot[][] autoInventorySlots = new AutoInventory.AutoInventorySlot[2][36];
   private final MultiChoiceSetting server;
   private final BooleanSetting otkrytPanel;
   private final EventListener<PlayerTickEvent> eventListener;
   private AutoInventory.AutoInventoryPhase autoInventoryPhase;
   private AutoInventory.AutoInventorySlot autoInventorySlot;
   private long time2;
   private int count2;
   private int count3;
   private final List<AutoInventory.AutoInventoryPickup> autoInventoryPickupList;
   private final List<AutoInventory.AutoInventoryEntry> autoInventoryEntryList;
   private boolean enabled4;
   private AutoInventory.AutoInventoryEntry autoInventoryEntry;
   private int count4;
   private final List<AutoInventory.ShopListing> shopListingList;
   private AutoInventory.ShopListing shopListing;
   private final Map<String, Integer> map;
   private final Map<String, Integer> map2;
   private int count5;
   private int count6;
   private int count7;
   private long time3;
   private static final String AUTOINVENTORY = "AutoInventory";
   private static final String AVTOMATICHESKI_SOBIRAET_INVENTORY = "Автоматически собирает инвентарь";
   private static final String SERVER = "Сервер";
   private static final String FUNTIME_1_21 = "Funtime 1.21";
   private static final String OTKRYT_PANEL = "Открыть панель";
   private static final long TEXT_5 = 1000L;
   private static final long TEXT_6 = 3500L;
   private static final long TEXT_7 = 100L;
   private static final long TEXT_8 = 300L;
   private static final long TEXT_9 = 100L;
   private static final long TEXT_10 = 300L;
   private static final long TEXT_11 = 100L;
   private static final long TEXT_12 = 1500L;
   private static final long TEXT_13 = 5000L;
   private static final String TEXT_14 = "������������� �������";
   private static final long TEXT_15 = 100L;
   private static final String TEXT_16 = "������� ��������";
   private static final long TEXT_17 = 100L;
   private static final long TEXT_18 = 300L;
   private static final long TEXT_19 = 3000L;
   private static final long TEXT_20 = 700L;
   private static final float TEXT_21 = 0.5F;
   private static final long time4 = Long.MAX_VALUE;
   private static final long time5 = Long.MAX_VALUE;
   private static final String SLEDUYUSCHAYA_STRANITSA = "следующая страница";
   private static final String SLEDUYUSCHAYA_STRANITSA2 = "следующая страница";
   private static final String PREDYDUSCHAYA_STRANITSA = "предыдущая страница";
   private static final long time6 = Long.MAX_VALUE;
   private static final String PODTVERZHDENIE_POKUPKI = "подтверждение покупки";
   private static final String PODOZRITELNAYA_PRICE = "подозрительная цена";
   private static final String KUPIT = "купить";
   private static final String PODTVERDIT = "подтвердить";
   private static final String TEXT_22 = "[������]";
   private static final String TEXT_23 = "�������";
   private static final String TEXT_24 = "[★]";
   private static final String TEXT_25 = "[⚡]";
   private static final String XXX = "xxx";
   private static final String P_L_P = "[^\\p{L}\\p{N}$¤]+";
   private static final String TEXT_26 = " ";
   private static final long time7 = Long.MAX_VALUE;
   private static final String TEXT_27 = " ";
   private static final String TEXT_28 = ",";
   private static final String TEXT_29 = " ";
   private static final String S = "\\s+";
   private static final String TEXT_30 = " ";
   private static final String HOLYWORLD = "HolyWorld";
   private static final float TEXT_31 = 0.5F;
   private static final String NAME = "Name";
   private static final String ENABLED4 = "Enabled";
   private static final String SCAN = "Scan";
   private static final String COUNT = "Count";
   private static final String LOADOUT = "Loadout";
   private static final String LOADOUT2 = "Loadout";
   private static final String LOADOUT3 = "Loadout";
   private static final String LOADOUT4 = "Loadout";
   private static final String NAME2 = "Name";
   private static final String NAME3 = "Name";
   private static final String ENABLED2 = "Enabled";
   private static final String ENABLED3 = "Enabled";
   private static final String SCAN2 = "Scan";
   private static final String SCAN3 = "Scan";
   private static final String COUNT2 = "Count";
   private static final String COUNT3 = "Count";
   private static final String FUNTIME_1_212 = "Funtime 1.21";
   private static final String S_PRICE_S = "(?:\\$|¤)\\s*(?:Цена:?\\s*)?([0-9][\\d, ]*)";
   private static final String D_S_S = "(\\d+)\\s*/\\s*(\\d+)";

   private int getFreeSlotCount() {
      return this.autoInventorySlot == null ? 0 : Math.max(0, this.countItems(this.autoInventorySlot) - this.count6);
   }

   public void clearSlot(int var1) {
      if (var1 >= 0 && var1 < 36) {
         this.getSlots()[var1] = null;
      }
   }

   private boolean isBlacklisted(ItemStack var1) {
      Item var2 = var1.getItem();
      return var2 == Items.BARRIER
         || var2 == Items.CHEST
         || var2 == Items.ENDER_CHEST
         || var2 == Items.HOPPER
         || var2 == Items.COMPASS
         || var2 == Items.ARROW
         || var2 == Items.SPECTRAL_ARROW
         || var2 == Items.PAPER
         || var2 == Items.STAINED_GLASS_PANE.green()
         || var2 == Items.STAINED_GLASS_PANE.black()
         || var2 == Items.STAINED_GLASS_PANE.lime()
         || var2 == Items.STAINED_GLASS_PANE.red()
         || var2 == Items.STAINED_GLASS_PANE.gray()
         || var2 == Items.STAINED_GLASS_PANE.white()
         || var2 == Items.STAINED_GLASS_PANE.orange()
         || var2 == Items.STAINED_GLASS_PANE.yellow()
         || var2 == Items.DYE.gray();
   }

   private int findSlot(AbstractContainerMenu var1, String var2) {
      int var3 = Math.max(0, var1.slots.size() - 36);

      for (int var4 = 0; var4 < var3; var4++) {
         Slot var5 = var1.getSlot(var4);
         if (var5.hasItem() && this.normalizeItemName(var5.getItem().getHoverName().getString()).equals(var2)) {
            return var4;
         }
      }

      return -1;
   }

   public void adjustCount(int var1, int var2) {
      if (var1 >= 0 && var1 < 36) {
         AutoInventory.AutoInventorySlot var3 = this.getSlots()[var1];
         if (var3 != null) {
            int var4 = Math.clamp(var3.count() + var2, 1, var3.stack().getMaxStackSize());
            this.getSlots()[var1] = new AutoInventory.AutoInventorySlot(var3.stack(), var3.name(), var4, var3.durability());
         }
      }
   }

   private boolean isConfirmScreen(AbstractContainerMenu var1) {
      String var2 = this.normalizeItemName(mc.gui.screen().getTitle().getString());
      return var2.contains(PODTVERZHDENIE_POKUPKI) || var2.contains(PODOZRITELNAYA_PRICE);
   }

   public List<AutoInventory.AutoInventoryPickup> getPickups() {
      return List.copyOf(this.autoInventoryPickupList);
   }

   public boolean getEnabled4() {
      return this.enabled4;
   }

   private void clickSlot(AbstractContainerMenu var1, int var2, int var3) {
      mc.gameMode.handleContainerInput(var1.containerId, var2, var3, ContainerInput.PICKUP, mc.player);
   }

   private void resetCounters() {
      this.count5 = 0;
      this.count6 = 0;
      this.count7 = -1;
      this.time3 = 0L;
   }

   private String sanitize(String var1) {
      return var1 == null ? "" : var1.replace(TEXT_24, "").replace(TEXT_25, "").replace(XXX, "").trim();
   }

   private int[] parseSlotRange() {
      if (mc.gui.screen() != null && mc.gui.screen().getTitle() != null) {
         Matcher var1 = pattern2.matcher(this.normalizeItemName(mc.gui.screen().getTitle().getString()));
         if (!var1.find()) {
            return null;
         }

         try {
            return new int[]{Integer.parseInt(var1.group(1)), Integer.parseInt(var1.group(2))};
         } catch (NumberFormatException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   private int findSlot2(AbstractContainerMenu var1, AutoInventory.AutoInventorySlot var2) {
      String var3 = mc.player.getName().getString();
      int var4 = Math.min(45, this.getContainerSize(var1));
      int var5 = -1;
      long var6 = time5;

      for (int var8 = 0; var8 < var4; var8++) {
         ItemStack var9 = var1.getSlot(var8).getItem();
         if (this.isValidItem(var9) && this.matchesSlot(var2, var9) && var9.getCount() <= var2.count()) {
            String var10 = ShopItemParser.parseItemName(var9);
            if (var10 == null || !var10.equalsIgnoreCase(var3)) {
               long var11 = ShopItemParser.parsePrice(var9);
               if (var11 > 0L && var11 < var6) {
                  var6 = var11;
                  var5 = var8;
               }
            }
         }
      }

      return var5;
   }

   private void updateSnapshot(ItemStack var1, int var2, long var3) {
      this.count5 = var1 != null && !var1.isEmpty() ? Math.max(1, var1.getCount()) : 1;
      this.count6 = this.autoInventorySlot == null ? 0 : this.countItems(this.autoInventorySlot);
      this.count7 = var2;
      this.time3 = var3;
   }

   @Override
   public void onDisable() {
      this.enabled4 = false;
      this.reset();
   }

   private boolean canSort(AbstractContainerMenu var1) {
      return var1.slots.size() >= 45 && !this.normalizeItemName(mc.gui.screen().getTitle().getString()).contains(TEXT_23);
   }

   public void dropLowDurability(int var1) {
      if (mc.player != null && var1 >= 0 && var1 < 36) {
         ItemStack var2 = mc.player.getMainHandItem();
         if (!var2.isEmpty()) {
            float var3 = var2.isDamageableItem() ? (float)(var2.getMaxDamage() - var2.getDamageValue()) / var2.getMaxDamage() : 0.0F;
            this.getSlots()[var1] = new AutoInventory.AutoInventorySlot(var2.copyWithCount(1), var2.getHoverName().getString(), Math.max(1, var2.getCount()), var3);
         }
      }
   }

   private AutoInventory.AutoInventorySlot findNextSlot() {
      List<AutoInventory.AutoInventoryEntry> var1 = this.syncEntries();
      this.count4 = 0;

      for (AutoInventory.AutoInventoryEntry var3 : var1) {
         if (var3.getEnabled()) {
            AutoInventory.AutoInventorySlot var4 = new AutoInventory.AutoInventorySlot(
               var3.getTargetStack(), var3.getEntryName(), var3.getCount(), var3.getTargetStack().isDamageableItem() ? TEXT_21 : 0.0F
            );
            int var5 = this.countItems(var4);
            int var6 = this.map.getOrDefault(var3.getEntryName(), var5) + this.map2.getOrDefault(var3.getEntryName(), 0);
            int var7 = Math.max(var5, var6);
            if (var7 < var4.count()) {
               this.autoInventoryEntry = var3;
               return new AutoInventory.AutoInventorySlot(var4.stack(), var4.name(), var4.count() - var7, var4.durability());
            }

            this.count4++;
         }
      }

      this.autoInventoryEntry = null;
      return null;
   }

   @Override
   public void onEnable() {
      this.toggleScreen();
   }

   public AutoInventory.AutoInventorySlot[] getSlots() {
      return this.autoInventorySlots[this.server.matchesOption(HOLYWORLD) ? 1 : 0];
   }

   public void scanInventory() {
      AutoInventory.AutoInventorySlot[] var1 = this.getSlots();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = mc.player.getInventory().getItem(var2);
         float var4 = var3.isDamageableItem() ? (float)(var3.getMaxDamage() - var3.getDamageValue()) / var3.getMaxDamage() : 0.0F;
         var1[var2] = var3.isEmpty() ? null : new AutoInventory.AutoInventorySlot(var3.copyWithCount(1), var3.getHoverName().getString(), var3.getCount(), var4);
      }
   }

   private boolean dropMatching(AbstractContainerMenu var1, String var2) {
      int var3 = this.getContainerSize(var1);

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getItem();
         if (!var5.isEmpty() && this.normalizeItemName(var5.getHoverName().getString()).contains(var2)) {
            this.clickSlot(var1, var4, ContainerInput.QUICK_MOVE);
            return true;
         }
      }

      return false;
   }

   private void processSlot(int var1, long var2) {
      AutoInventory.AutoInventoryEntry var4 = this.autoInventoryEntry;
      this.addPickup(var1);
      AutoInventory.AutoInventorySlot var5 = this.findNextSlot();
      if (var5 == null) {
         this.enabled4 = false;
         if (mc.gui.screen() != null) {
            mc.player.closeContainer();
         }

         this.reset();
      } else {
         this.autoInventorySlot = var5;
         if (var4 == this.autoInventoryEntry && this.isShopScreen()) {
            this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_AUCTION;
            this.time2 = var2;
         } else {
            if (mc.gui.screen() != null) {
               mc.player.closeContainer();
            }

            mc.player.connection.sendCommand(this.sanitize(this.autoInventorySlot.name()) + "");
            this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_AUCTION;
            this.time2 = var2;
            this.count2 = -1;
         }
      }
   }

   private boolean canInteract(AbstractContainerMenu var1, AutoInventory.AutoInventorySlot var2, long var3) {
      int[] var5 = this.parseSlotRange();
      if (var5 == null) {
         return false;
      }

      int var6 = var5[0];
      int var7 = Math.min(4, var5[1]);
      if (this.shopListing == null) {
         boolean var8 = this.shopListingList.stream().anyMatch(var1x -> var1x.page() == var6);
         if (!var8) {
            int var9 = Math.min(45, this.getContainerSize(var1));

            for (int var10 = 0; var10 < var9; var10++) {
               ItemStack var11 = var1.getSlot(var10).getItem();
               if (this.isValidItem(var11) && this.matchesSlot(var2, var11) && var11.getCount() <= var2.count()) {
                  long var12 = ShopItemParser.parsePrice(var11);
                  if (var12 > 0L) {
                     this.shopListingList.add(new AutoInventory.ShopListing(var6, var12));
                  }
               }
            }
         }

         if (var6 < var7) {
            if (this.dropMatching(var1, SLEDUYUSCHAYA_STRANITSA)) {
               this.time2 = var3;
            }

            return true;
         }

         this.shopListing = this.shopListingList.stream().min((var0, var1x) -> Long.compare(var0.price(), var1x.price())).orElse(null);
         if (this.shopListing == null) {
            this.shopListingList.clear();
            return false;
         }
      }

      if (var6 != this.shopListing.page()) {
         if (this.dropMatching(var1, var6 < this.shopListing.page() ? SLEDUYUSCHAYA_STRANITSA2 : PREDYDUSCHAYA_STRANITSA)) {
            this.time2 = var3;
         }

         return true;
      } else {
         int var16 = Math.min(45, this.getContainerSize(var1));
         int var17 = -1;
         long var18 = time6;

         for (int var19 = 0; var19 < var16; var19++) {
            ItemStack var13 = var1.getSlot(var19).getItem();
            if (this.isValidItem(var13) && this.matchesSlot(var2, var13) && var13.getCount() <= var2.count()) {
               long var14 = ShopItemParser.parsePrice(var13);
               if (var14 == this.shopListing.price()) {
                  this.updateSnapshot(var13, var19, var3);
                  this.clickSlot(var1, var19, ContainerInput.QUICK_MOVE);
                  this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_PURCHASE;
                  this.time2 = var3;
                  return true;
               }

               if (var14 > 0L && var14 < var18) {
                  var18 = var14;
                  var17 = var19;
               }
            }
         }

         if (var17 >= 0) {
            this.updateSnapshot(var1.getSlot(var17).getItem(), var17, var3);
            this.clickSlot(var1, var17, ContainerInput.QUICK_MOVE);
            this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_PURCHASE;
            this.time2 = var3;
            return true;
         } else {
            this.shopListing = null;
            this.shopListingList.clear();
            return false;
         }
      }
   }

   public String getServerName() {
      return this.server.getModuleOption().getText();
   }

   private void clickSlot(AbstractContainerMenu var1, int var2, ContainerInput var3) {
      HashedStack var4 = HashedStack.create(var1.getCarried(), mc.player.connection.decoratedHashOpsGenenerator());
      mc.player
         .connection
         .send(new ServerboundContainerClickPacket(var1.containerId, var1.getStateId(), (short)var2, (byte)0, var3, Int2ObjectMaps.emptyMap(), var4));
   }

   public int getRemainingCount() {
      return this.countEnabled();
   }

   private void resetState(long var1) {
      this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.IDLE;
      this.autoInventorySlot = null;
      this.time2 = var1;
      this.count2 = -1;
      this.resetCounters();
      this.shopListingList.clear();
      this.shopListing = null;
   }

   public void clearSlots() {
      AutoInventory.AutoInventorySlot[] var1 = this.getSlots();

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = null;
      }
   }

   private boolean isShopScreen() {
      return mc.gui.screen() != null
         && mc.gui.screen().getTitle() != null
         && ShopItemParser.isAuctionLine(mc.gui.screen().getTitle().getString());
   }

   public AutoInventory() {
      super(AUTOINVENTORY, AVTOMATICHESKI_SOBIRAET_INVENTORY, Category.MISC);
      this.server = new MultiChoiceSetting(SERVER, new ModuleOption(FUNTIME_1_21));
      this.otkrytPanel = new BooleanSetting(OTKRYT_PANEL).setRunnable(this::toggleScreen).disable();
      this.eventListener = this::onTick;
      this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.IDLE;
      this.count2 = -1;
      this.autoInventoryPickupList = new ArrayList<>();
      this.autoInventoryEntryList = new ArrayList<>();
      this.shopListingList = new ArrayList<>();
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.count7 = -1;
      this.addSettings(this.server, this.otkrytPanel);
   }

   private long parsePrice(ItemStack var1) {
      Matcher var2 = pattern.matcher(this.getItemDisplayName(var1));
      long var3 = time7;

      while (var2.find()) {
         try {
            var3 = Math.min(var3, Long.parseLong(var2.group(1).replace(TEXT_27, "").replace(TEXT_28, "")));
         } catch (NumberFormatException var6) {
         }
      }

      return var3;
   }

   private void reset() {
      this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.IDLE;
      this.autoInventorySlot = null;
      this.time2 = System.currentTimeMillis();
      this.count2 = -1;
      this.count3 = 0;
      this.resetCounters();
      this.autoInventoryEntry = null;
      this.shopListingList.clear();
      this.shopListing = null;
   }

   private int findSlot(AbstractContainerMenu var1, AutoInventory.AutoInventorySlot var2) {
      int var3 = Math.min(45, Math.max(0, var1.slots.size() - 36));
      int var4 = -1;
      long var5 = time4;

      for (int var7 = 0; var7 < var3; var7++) {
         Slot var8 = var1.getSlot(var7);
         if (var8.hasItem() && this.matchesSlot(var2, var8.getItem())) {
            long var9 = this.parsePrice(var8.getItem());
            if (var9 < var5) {
               var5 = var9;
               var4 = var7;
            }
         }
      }

      return var4;
   }

   private int getContainerSize(AbstractContainerMenu var1) {
      return Math.max(0, Math.min(54, var1.slots.size() - 36));
   }

   private void toggleScreen() {
      if (mc.player != null) {
         if (!this.isEnabled()) {
            this.enable();
         } else {
            this.reset();
            this.enabled4 = false;
            this.autoInventoryPickupList.clear();
            if (mc.player != null) {
               mc.gui.setScreen(new Screen_3(this));
            }
         }
      }
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      if (var1 != null && var1.has(LOADOUT2) && var1.get(LOADOUT3).isJsonArray()) {
         List<AutoInventory.AutoInventoryEntry> var2 = this.syncEntries();

         for (JsonElement var4 : var1.getAsJsonArray(LOADOUT4)) {
            if (var4.isJsonObject()) {
               JsonObject var5 = var4.getAsJsonObject();
               if (var5.has(NAME2)) {
                  String var6 = var5.get(NAME3).getAsString();
                  AutoInventory.AutoInventoryEntry var7 = var2.stream().filter(var1x -> var1x.getEntryName().equals(var6)).findFirst().orElse(null);
                  if (var7 != null) {
                     if (var5.has(ENABLED2)) {
                        var7.setEnabled3(var5.get(ENABLED3).getAsBoolean());
                     }

                     if (var5.has(SCAN2)) {
                        var7.setEnabled2(var5.get(SCAN3).getAsBoolean());
                     }

                     if (var5.has(COUNT2)) {
                        var7.setCount(var5.get(COUNT3).getAsInt());
                     }
                  }
               }
            }
         }
      }
   }

   private boolean matchesServer() {
      return this.server.matchesOption(FUNTIME_1_212);
   }

   private void addPickup(int var1) {
      if (this.autoInventorySlot != null) {
         var1 = Math.max(1, var1);
         if (this.autoInventoryEntry != null) {
            this.map2.merge(this.autoInventoryEntry.getEntryName(), var1, Integer::sum);
         }

         this.autoInventoryPickupList.add(new AutoInventory.AutoInventoryPickup(this.autoInventorySlot.stack().copy(), this.autoInventorySlot.name(), var1, System.currentTimeMillis()));
         this.resetCounters();
      }
   }

   private int findShopSlot(AbstractContainerMenu var1) {
      int var2 = Math.max(0, var1.slots.size() - 36);

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = var1.getSlot(var3);
         if (var4.hasItem()) {
            String var5 = this.normalizeItemName(var4.getItem().getHoverName().getString());
            if (var5.contains(KUPIT) || var5.contains(PODTVERDIT)) {
               return var3;
            }
         }
      }

      return var2 == 27 ? 0 : this.findSlot(var1, TEXT_22);
   }

   private String normalizeText(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(P_L_P, TEXT_26).trim();
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = super.toJson();
      JsonArray var2 = new JsonArray();

      for (AutoInventory.AutoInventoryEntry var4 : this.syncEntries()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty(NAME, var4.getEntryName());
         var5.addProperty(ENABLED4, var4.getEnabled());
         var5.addProperty(SCAN, var4.getEnabled2());
         var5.addProperty(COUNT, var4.getCount());
         var2.add(var5);
      }

      var1.add(LOADOUT, var2);
      return var1;
   }

   public List<AutoInventory.AutoInventoryEntry> syncEntries() {
      for (AutoBuy.AutoBuyEntry var3 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoBuy().getEntries()) {
         boolean var4 = this.autoInventoryEntryList.stream().anyMatch(var1 -> var1.getEntryName().equals(var3.name()));
         if (!var4) {
            this.autoInventoryEntryList.add(new AutoInventory.AutoInventoryEntry(var3));
         }
      }

      return this.autoInventoryEntryList;
   }

   private String normalizeItemName(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replaceAll(S, TEXT_30).trim();
   }

   private int countItems(AutoInventory.AutoInventorySlot var1) {
      if (mc.player == null) {
         return 0;
      }

      int var2 = 0;

      for (int var3 = 0; var3 < mc.player.getInventory().getContainerSize(); var3++) {
         ItemStack var4 = mc.player.getInventory().getItem(var3);
         if (this.matchesSlot(var1, var4)) {
            var2 += var4.getCount();
         }
      }

      return var2;
   }

   private boolean matchesSlot(AutoInventory.AutoInventorySlot var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty() && var2.getItem() == var1.stack().getItem()) {
         if (var1.durability() > 0.0F && var2.isDamageableItem()) {
            float var3 = (float)(var2.getMaxDamage() - var2.getDamageValue()) / var2.getMaxDamage();
            if (var3 < var1.durability()) {
               return false;
            }
         }

         AutoInventory.AutoInventoryEntry var5 = this.syncEntries().stream().filter(var1x -> var1x.getEntryName().equals(var1.name())).findFirst().orElse(null);
         if (var5 != null) {
            return var5.matchesListing(var2, this.normalizeText(this.getItemDisplayName(var2)));
         }

         String var4 = this.normalizeItemName(this.sanitize(var1.name()));
         return (var4.isEmpty() || this.getItemDisplayName(var2).contains(var4)) && ShopItemParser.matchesFilter(this.sanitize(var1.name()), var2);
      } else {
         return false;
      }
   }

   public void rebuild() {
      if (this.countEnabled() != 0) {
         this.reset();
         this.map.clear();
         this.map2.clear();

         for (AutoInventory.AutoInventoryEntry var2 : this.syncEntries()) {
            if (var2.getEnabled()) {
               AutoInventory.AutoInventorySlot var3 = new AutoInventory.AutoInventorySlot(
                  var2.getTargetStack(), var2.getEntryName(), var2.getCount(), var2.getTargetStack().isDamageableItem() ? TEXT_31 : 0.0F
               );
               this.map.put(var2.getEntryName(), this.countItems(var3));
            }
         }

         this.enabled4 = true;
         this.time2 = 0L;
      }
   }

   public int getCount4() {
      return this.count4;
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null && mc.player.connection != null) {
         long var2 = System.currentTimeMillis();
         if (!(mc.gui.screen() instanceof Screen_3)) {
            if (this.enabled4) {
               if (mc.player.getInventory().getFreeSlot() == -1 && this.findNextSlot() != null) {
                  this.enabled4 = false;
                  if (mc.gui.screen() != null) {
                     mc.player.closeContainer();
                  }

                  this.reset();
               } else if (this.autoInventoryPhase == AutoInventory.AutoInventoryPhase.IDLE) {
                  if (var2 - this.time2 >= TEXT_5) {
                     this.autoInventorySlot = this.findNextSlot();
                     if (this.autoInventorySlot == null) {
                        this.enabled4 = false;
                        this.reset();
                     } else {
                        mc.player.connection.sendCommand(this.sanitize(this.autoInventorySlot.name()) + "");
                        this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_AUCTION;
                        this.time2 = var2;
                     }
                  }
               } else {
                  if (this.autoInventoryPhase == AutoInventory.AutoInventoryPhase.WAIT_PURCHASE) {
                     int var4 = this.getFreeSlotCount();
                     if (var4 > 0) {
                        this.processSlot(var4, var2);
                        return;
                     }
                  }

                  if (!(mc.gui.screen() instanceof ContainerScreen)) {
                     if (var2 - this.time2 > TEXT_6) {
                        this.resetState(var2);
                     }
                  } else {
                     AbstractContainerMenu var10 = mc.player.containerMenu;
                     if (this.autoInventoryPhase == AutoInventory.AutoInventoryPhase.WAIT_AUCTION) {
                        if (this.count2 != var10.containerId) {
                           this.count2 = var10.containerId;
                           this.time2 = var2;
                        }

                        long var11 = this.matchesServer() ? TEXT_7 : TEXT_8;
                        if (var2 - this.time2 >= var11) {
                           if (!this.matchesServer() || this.autoInventoryEntry == null || !this.autoInventoryEntry.getEnabled2() || !this.canInteract(var10, this.autoInventorySlot, var2)) {
                              int var7 = this.matchesServer() ? this.findSlot2(var10, this.autoInventorySlot) : this.findSlot(var10, this.autoInventorySlot);
                              if (var7 >= 0) {
                                 ItemStack var8 = var10.getSlot(var7).getItem();
                                 this.updateSnapshot(var8, var7, var2);
                                 boolean var9 = !this.matchesServer() && var8.getCount() > this.autoInventorySlot.count();
                                 this.count3 = var9 ? Math.max(0, this.autoInventorySlot.count() - 1) : 0;
                                 if (this.matchesServer()) {
                                    this.clickSlot(var10, var7, ContainerInput.QUICK_MOVE);
                                 } else {
                                    this.clickSlot(var10, var7, var9 ? 1 : 0);
                                 }

                                 this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_PURCHASE;
                                 this.time2 = var2;
                              } else if (this.matchesServer() && var10.slots.size() > 49 && var2 - this.time2 >= TEXT_9) {
                                 ContainerInput var12 = ThreadLocalRandom.current().nextInt(100) < 25 ? ContainerInput.QUICK_MOVE : ContainerInput.PICKUP;
                                 this.clickSlot(var10, 49, var12);
                                 this.time2 = var2;
                              } else if (this.matchesServer()) {
                                 this.time2 = var2;
                              } else if (this.isArrowContainer(var10) && var2 - this.time2 >= TEXT_10) {
                                 this.clickSlot(var10, 50, 0);
                                 this.time2 = var2;
                                 this.count2 = -1;
                              } else if (!this.isArrowContainer(var10)) {
                                 mc.player.closeContainer();
                                 this.resetState(var2);
                              }
                           }
                        }
                     } else if (this.autoInventoryPhase == AutoInventory.AutoInventoryPhase.WAIT_PURCHASE) {
                        if (this.matchesServer()) {
                           if (this.isConfirmScreen(var10)) {
                              if (var2 - this.time3 >= TEXT_11 && var10.slots.size() > 1) {
                                 this.clickSlot(var10, 1, ContainerInput.QUICK_MOVE);
                                 this.time3 = var2;
                              }
                           } else if (this.isShopScreen()) {
                              if (var2 - this.time2 > TEXT_12) {
                                 this.resetCounters();
                                 this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_AUCTION;
                                 this.time2 = var2;
                              }
                           } else if (var2 - this.time2 > TEXT_13) {
                              if (mc.gui.screen() != null) {
                                 mc.player.closeContainer();
                              }

                              this.resetCounters();
                              this.resetState(var2);
                           }
                        } else {
                           String var5 = this.normalizeItemName(mc.gui.screen().getTitle().getString());
                           if (this.matchesServer() && var5.contains(TEXT_14)) {
                              if (var2 - this.time2 >= TEXT_15) {
                                 int var6 = this.findShopSlot(var10);
                                 if (var6 >= 0) {
                                    this.clickSlot(var10, var6, 0);
                                    this.applyCount();
                                    this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.VERIFY;
                                    this.time2 = var2;
                                 }
                              }
                           } else if (!this.matchesServer() && var5.contains(TEXT_16) && var2 - this.time2 >= TEXT_17) {
                              if (this.count3 >= 10) {
                                 this.clickSlot(var10, 4, 0);
                                 this.count3 -= 10;
                              } else if (this.count3 > 0) {
                                 this.clickSlot(var10, 3, 0);
                                 this.count3--;
                              } else if (var10.slots.size() > 2) {
                                 this.clickSlot(var10, 2, 0);
                                 this.applyCount();
                                 this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.VERIFY;
                              }

                              this.time2 = var2;
                           } else if (this.canSort(var10) && var2 - this.time2 >= TEXT_18) {
                              this.autoInventoryPhase = AutoInventory.AutoInventoryPhase.WAIT_AUCTION;
                              this.time2 = var2;
                           } else if (var2 - this.time2 > TEXT_19) {
                              mc.player.closeContainer();
                              this.resetState(var2);
                           }
                        }
                     } else {
                        if (this.autoInventoryPhase == AutoInventory.AutoInventoryPhase.VERIFY && var2 - this.time2 >= TEXT_20) {
                           if (mc.gui.screen() != null) {
                              mc.player.closeContainer();
                           }

                           this.resetState(var2);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private String getItemDisplayName(ItemStack var1) {
      ArrayList var2 = new ArrayList();
      var2.add(var1.getHoverName().getString());
      ItemLore var3 = (ItemLore)var1.getComponents().get(DataComponents.LORE);
      if (var3 != null) {
         var3.lines().forEach(var1x -> var2.add(var1x.getString()));
      }

      return this.normalizeItemName(String.join(TEXT_29, var2));
   }

   private boolean isArrowContainer(AbstractContainerMenu var1) {
      return var1.slots.size() > 50 && var1.getSlot(50).hasItem() && var1.getSlot(50).getItem().is(Items.ARROW);
   }

   private boolean isValidItem(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && !this.isBlacklisted(var1);
   }

   private void applyCount() {
      this.addPickup(Math.max(1, this.count5));
   }

   public void setSlot(int var1, ItemStack var2, String var3) {
      if (var1 >= 0 && var1 < 36 && var2 != null && !var2.isEmpty()) {
         float var4 = var2.isDamageableItem() ? 1.0F : 0.0F;
         this.getSlots()[var1] = new AutoInventory.AutoInventorySlot(var2.copyWithCount(1), var3, Math.max(1, var2.getCount()), var4);
      }
   }

   public int countEnabled() {
      int var1 = 0;

      for (AutoInventory.AutoInventoryEntry var3 : this.syncEntries()) {
         if (var3.getEnabled()) {
            var1++;
         }
      }

      return var1;
   }

   public record AutoInventorySlot(ItemStack stack, String name, int count, float durability) {
   }

   public static final class AutoInventoryEntry {
      public final AutoBuy.AutoBuyEntry autoBuyEntry;
      public boolean enabled;
      public boolean enabled2;
      public int count = 1;
      public boolean enabled3;

      public AutoInventoryEntry(AutoBuy.AutoBuyEntry var1) {
         this.autoBuyEntry = var1;
      }

      public void setEnabled3(boolean var1) {
         this.enabled = var1;
      }

      public int getCount() {
         if (this.enabled3 && MinecraftAccess.mc.level != null) {
            this.setCount(this.count);
         }

         return this.count;
      }

      public boolean getEnabled2() {
         return this.enabled2;
      }

      public boolean matchesListing(ItemStack var1, String var2) {
         if (!this.autoBuyEntry.catalogEntry().matches(var1)) {
            return false;
         }

         if (var2.contains(this.autoBuyEntry.normalizedName())) {
            return true;
         }

         for (String var6 : this.autoBuyEntry.aliases()) {
            if (!var6.isEmpty() && var2.contains(var6)) {
               return true;
            }
         }

         return false;
      }

      public ItemStack getTargetStack() {
         return this.autoBuyEntry.stack();
      }

      public String getEntryName() {
         return this.autoBuyEntry.name();
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public void setCount(int var1) {
         this.enabled3 = MinecraftAccess.mc.level == null;
         this.count = this.enabled3 ? Math.max(1, var1) : Math.clamp(var1, 1, Math.max(1, this.getTargetStack().getMaxStackSize() * 4));
      }

      public void setEnabled2(boolean var1) {
         this.enabled2 = var1;
      }
   }

   private enum AutoInventoryPhase {
      IDLE,
      WAIT_AUCTION,
      WAIT_PURCHASE,
      VERIFY;
   }

   private record ShopListing(int page, long price) {
   }

   public record AutoInventoryPickup(ItemStack stack, String name, int count, long time) {
   }
}
