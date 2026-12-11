package dev.dimasik.client.module.autobuy;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.CustomItemCatalog;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ShopItemParser;
import dev.dimasik.client.system.EventListener;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.HashedStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

public class AutoBuy extends Module {
   private static final long TEXT_110 = 900L;//>> src by @setsprinting @pointdlc
   private static final long TEXT_210 = 100L;
   private static final long TEXT_310 = 100L;
   private static final long TEXT_410 = 100L;//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc
   private static final long TEXT_5 = 350L;
   private static final long TEXT_6 = 150L;
   private static final long TEXT_7 = 8000L;
   private static final int TEXT_8 = 2;
   private static final long TEXT_9 = 12000L;
   private static final long TEXT_10 = 120000L;//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc
   private static final long TEXT_11 = 80000L;
   private static final long TEXT_12 = 30000L;
   private static final long TEXT_13 = 350L;//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc
   private static final long TEXT_14 = 3500L;//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc//>> src by @setsprinting @pointdlc
   private static final long TEXT_15 = 250L;
   private static final int TEXT_16 = 49;
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private final EventListener<PacketReceiveEvent> eventListener2 = this::onPacket;
   private boolean enabled7;
   private final List<AutoBuy.AutoBuyEntry> autoBuyEntryList = new ArrayList<>();
   private final CheckboxSetting autoBuy;
   private final CheckboxSetting parsePrices;
   private final CheckboxSetting autoReparse;
   private final SliderSetting discountParsinga;
   private boolean enabled22;
   private boolean enabled3;
   private int count;
   private long time;
   private long time2;
   private long time3;
   private long time4;
   private volatile long time5;
   private volatile long time6;
   private volatile int count2;
   private volatile int count3;
   private volatile int count4;
   private int count5;
   private double amount;
   private int count6;
   private int count7;
   private long time7;
   private volatile boolean enabled4;
   private long time8;
   private int count8;
   private long time9;
   private String text3;
   private final Map<String, Long> map;
   private boolean enabled5;
   private long time10;
   private double amount2;
   private double amount3;
   private boolean enabled6;
   private int count9;
   private int count10;
   private long time11;
   private long time12;
   private static final String FUNTIME = "FunTime";
   private static final String AUTOBUY = "AutoBuy";
   private static final String AUTO_BUY = "Авто-бай";
   private static final String PARSE_PRICES = "Парсить цены";
   private static final String AUTO_REPARSE = "Авто-ReParse";
   private static final String DISCOUNT_PARSINGA = "Скидка парсинга";
   private static final float TEXT_17 = 30.0F;
   private static final float TEXT_18 = 100.0F;
   private static final long TEXT_19 = 120000L;
   private static final String OFF = "выкл";
   private static final long TEXT_20 = 1000000L;
   private static final double TEXT_21 = 1000000.0;
   private static final long TEXT_22 = 1000L;
   private static final double TEXT_23 = 1000.0;
   private static final String D = "%,d";
   private static final long TEXT_24 = 120000L;
   private static final String BLOCK_NOTE_BLOCK = "block.note_block.basedrum";
   private static final String SOUND = "sound";
   private static final String INVENTORY = "inventory";
   private static final long TEXT_25 = 1000L;
   private static final String VY_USPESHNO_KUPILI = "вы успешно купили";
   private static final String VY_KUPILI = "вы купили";
   private static final String NEDOSTATOCHNO = "недостаточно";
   private static final String NE_KHVATAET = "не хватает";
   private static final long TEXT_26 = 30000L;
   private static final float value = 1.0E9F;
   private static final float TEXT_27 = 100.0F;
   private static final long TEXT_28 = 8000L;
   private static final long TEXT_29 = 8000L;
   private static final long TEXT_30 = 100L;
   private static final long TEXT_31 = 100L;
   private static final long TEXT_32 = 100L;
   private static final long TEXT_33 = 900L;
   private static final long TEXT_34 = 900L;
   private static final String AH = "ah";
   private static final long TEXT_35 = 120000L;
   private static final long TEXT_36 = 80000L;
   private static final long TEXT_37 = 120000L;
   private static final long TEXT_38 = 120000L;
   private static final long TEXT_39 = 12000L;
   private static final long TEXT_40 = 350L;
   private static final double TEXT_41 = 150.0;
   private static final double TEXT_42 = 0.9;
   private static final double TEXT_43 = 0.1;
   private static final String PODTVERZHDENIE_POKUPKI = "подтверждение покупки";
   private static final String PODOZRITELNAYA_PRICE = "подозрительная цена";
   private static final String P_L_P = "[^\\p{L}\\p{N}$¤]+";
   private static final String TEXT_44 = " ";
   private static final String TEXT_45 = "[★]";
   private static final String TEXT_46 = "[⚡]";
   private static final String XXX = "xxx";
   private static final double TEXT_47 = 0.05;
   private static final String TEXT_48 = "%.0f";
   private static final String TEXT_49 = "%.1f";
   private static final String TEXT_50 = "\\.0$";
   private static final long TEXT_51 = 75L;
   private static final double TEXT_52 = 0.0025;
   private static final double TEXT_53 = 4.0;
   private static final long TEXT_54 = 350L;
   private static final long TEXT_55 = 3500L;
   private static final long TEXT_56 = 250L;
   private static final long TEXT_57 = -1L;
   private static final long TEXT_58 = -1L;

   public void toggleAutoReparse() {
      this.enabled3 = !this.enabled3;
      this.autoReparse.setValue(this.enabled3);
      long var1 = System.currentTimeMillis();
      this.time8 = this.enabled3 ? var1 + TEXT_19 : 0L;
      this.time9 = var1;
   }

   private boolean shouldBuy(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && !this.isBlockedItem(var1);
   }

   private boolean matchesEntry(AutoBuy.AutoBuyEntry var1, ItemStack var2) {
      return this.matchesEntry(var1, this.buildSearchKey(var2)) && var1.catalogEntry().matches(var2);
   }

   private void openAuctionHouse(long var1) {
      mc.player.connection.sendCommand(AH);
      this.time = var1;
      this.time7 = 0L;
   }

   private boolean isOnCooldown(String var1) {
      Long var2 = this.map.get(var1);
      if (var2 == null) {
         return false;
      } else if (System.currentTimeMillis() >= var2) {
         this.map.remove(var1);
         return false;
      } else {
         return true;
      }
   }

   private void clickRandomSlot(long var1) {
      int var3;
      do {
         var3 = 901 + ThreadLocalRandom.current().nextInt(3);
      } while (var3 == this.count8);

      this.buy(var3, var1);
      this.time8 = var1 + TEXT_37;
      this.time9 = var1;
   }

   public String formatPrice(long var1) {
      if (var1 <= 0L) {
         return OFF;
      } else if (var1 >= TEXT_20) {
         double var5 = var1 / TEXT_21;
         return this.formatNumber(var5) + "";
      } else if (var1 >= TEXT_22) {
         double var3 = var1 / TEXT_23;
         return this.formatNumber(var3) + "";
      } else {
         return String.format(Locale.ROOT, D, var1).replace(',', ' ');
      }
   }

   private void setStrafe(boolean var1, boolean var2) {
      if (mc.options != null && mc.player != null) {
         mc.options.keyUp.setDown(false);
         mc.options.keyDown.setDown(false);
         mc.options.keyLeft.setDown(var1);
         mc.options.keyRight.setDown(var2);
         this.setMovement(false, false, var1, var2);
      }
   }

   private String normalizeText(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(P_L_P, TEXT_44).trim();
   }

   private boolean matchesEntry(AutoBuy.AutoBuyEntry var1, String var2) {
      if (var2.contains(var1.normalizedName())) {
         return true;
      }

      for (String var6 : var1.aliases()) {
         if (!var6.isEmpty() && var2.contains(var6)) {
            return true;
         }
      }

      return false;
   }

   private void buy(int var1, long var2) {
      this.count8 = var1;
      this.resetTimers();
      this.count4 = -1;
      this.count5 = -1;
      this.time3 = 0L;
      this.resetCounters();
      this.enabled4 = false;
      if (mc.gui.screen() != null) {
         mc.player.clientSideCloseContainer();
      }

      mc.player.connection.sendCommand(var1 + "");
      this.time = var2;
      this.time7 = var2 + TEXT_39;
   }

   public void toggle2() {
      this.setEnabled2(!this.enabled22);
   }

   private int getContainerSize(AbstractContainerMenu var1) {
      return Math.max(0, Math.min(54, var1.slots.size() - 36));
   }

   public List<AutoBuy.AutoBuyEntry> getEntries() {
      return Collections.unmodifiableList(this.autoBuyEntryList);
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   private void reset() {
      long var1 = System.currentTimeMillis();
      this.time = 0L;
      this.time2 = 0L;
      this.time3 = 0L;
      this.time4 = 0L;
      this.time9 = var1;
      this.text3 = null;
      this.resetTimers();
      this.count4 = -1;
      this.count5 = -1;
      this.resetCounters();
      this.enabled4 = false;
      this.time7 = 0L;
      this.map.clear();
   }

   private boolean shouldBuy() {
      if (!this.enabled3) {
         return false;
      }

      long var1 = System.currentTimeMillis();
      if (this.time8 == 0L) {
         this.time8 = var1 + TEXT_35;
         this.time9 = var1;
         return false;
      }

      boolean var3 = this.hasEnabledEntry() && var1 - this.time9 >= TEXT_36;
      boolean var4 = var1 >= this.time8;
      if (!var3 && !var4) {
         return false;
      }

      this.clickRandomSlot(var1);
      return true;
   }

   private void syncSettings() {
      if (this.autoBuy.getValue() != this.enabled22) {
         this.enabled22 = this.autoBuy.getValue();
         this.reset();
      }

      if (this.parsePrices.getValue() != this.enabled6) {
         if (this.parsePrices.getValue()) {
            this.count9 = 0;
            this.count10 = 0;
            this.time11 = 0L;
            this.time12 = 0L;
            this.enabled6 = true;
         } else {
            this.enabled6 = false;
            this.disable3();
         }
      }

      if (this.autoReparse.getValue() != this.enabled3) {
         this.enabled3 = this.autoReparse.getValue();
         long var1 = System.currentTimeMillis();
         this.time8 = this.enabled3 ? var1 + TEXT_24 : 0L;
         this.time9 = var1;
      }

      this.count = Mth.clamp(Math.round(this.discountParsinga.getValue()), 0, 100);
   }

   private void releaseKeys() {
      if (mc.options != null) {
         mc.options.keyUp.setDown(false);
         mc.options.keyDown.setDown(false);
         mc.options.keyLeft.setDown(false);
         mc.options.keyRight.setDown(false);
      }

      this.setMovement(false, false, false, false);
   }

   private void resetTimer(String var1, long var2) {
      if (this.time5 != 0L) {
         this.time5 = 0L;
         this.count2 = -1;
         this.count3 = -1;
      }
   }

   public void onTick(PlayerTickEvent var1) {
      this.syncSettings();
      if (mc.player != null && mc.level != null && mc.player.connection != null) {
         if (this.enabled6) {
            this.tickBuy();
         } else {
            this.update();
            if (this.enabled22) {
               if (this.shouldBuy()) {
                  return;
               }

               this.tickBuying();
            }
         }
      } else {
         if (this.enabled5) {
            this.disable3();
         }
      }
   }

   private boolean isBlockedItem(ItemStack var1) {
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

   public int countEnabled() {
      int var1 = 0;

      for (AutoBuy.AutoBuyEntry var3 : this.autoBuyEntryList) {
         if (var3.enabled()) {
            var1++;
         }
      }

      return var1;
   }

   private static String cleanText(String var0) {
      return var0.replace(TEXT_45, "").replace(TEXT_46, "").replace(XXX, "").trim();
   }

   public void setDiscount(int var1) {
      this.count = Mth.clamp(var1, 0, 100);
      this.discountParsinga.setValue((float)this.count);
   }

   private long countItems(AutoBuy.AutoBuyEntry var1) {
      if (mc.player != null && mc.player.containerMenu != null) {
         AbstractContainerMenu var2 = mc.player.containerMenu;
         long var3 = TEXT_58;
         int var5 = Math.min(45, this.getContainerSize(var2));

         for (int var6 = 0; var6 < var5; var6++) {
            ItemStack var7 = var2.getSlot(var6).getItem();
            if (this.shouldBuy(var7) && this.matchesEntry(var1, var7)) {
               long var8 = ShopItemParser.parsePrice(var7);
               if (var8 > 0L && (var3 < 0L || var8 < var3)) {
                  var3 = var8;
               }
            }
         }

         return var3;
      } else {
         return TEXT_57;
      }
   }

   private boolean isShopScreen() {
      return mc.gui.screen() != null && mc.gui.screen().getTitle() != null
         ? ShopItemParser.isAuctionLine(mc.gui.screen().getTitle().getString())
         : false;
   }

   private void disable3() {
      this.enabled5 = false;
      this.releaseKeys();
   }

   private void selectSlot(long var1) {
      int var3;
      do {
         var3 = ThreadLocalRandom.current().nextBoolean() ? ThreadLocalRandom.current().nextInt(205, 231) : ThreadLocalRandom.current().nextInt(305, 325);
      } while (var3 == this.count8);

      this.buy(var3, var1);
      this.time9 = var1;
      if (this.enabled3) {
         this.time8 = var1 + TEXT_38;
      }
   }

   private synchronized void updatePriceAverage(String var1, long var2) {
      boolean var4 = var2 >= TEXT_40;
      boolean var5 = this.count6 >= 2 && var2 >= this.amount + TEXT_41;
      if (!var4 && !var5) {
         this.count7 = 0;
         this.amount = this.count6 == 0 ? var2 : this.amount * TEXT_42 + var2 * TEXT_43;
         this.count6++;
      } else {
         this.count7++;
      }

      this.enabled4 = this.count7 >= 2;
   }

   public boolean getEnabled3() {
      return this.enabled3;
   }

   private void schedule(long var1) {
      this.count9++;
      this.count10 = 0;
      this.time11 = var1;
      this.time12 = var1 + TEXT_56;
   }

   private Boolean clampMovement(boolean var1) {
      if (mc.player == null) {
         return var1;
      } else {
         double var2 = mc.player.getX() - this.amount2;
         double var4 = mc.player.getZ() - this.amount3;
         double var6 = var2 * var2 + var4 * var4;
         if (var6 <= 1.0) {
            return var1;
         } else {
            double var8 = Math.toRadians(mc.player.getYRot());
            double var10 = Math.cos(var8) * -var2 + Math.sin(var8) * -var4;
            if (Math.abs(var10) > TEXT_52) {
               return var10 > 0.0;
            } else {
               return var6 >= TEXT_53 ? null : var1;
            }
         }
      }
   }

   private boolean isConfirmScreen(ContainerScreen var1) {
      String var2 = this.normalizeText(var1.getTitle().getString());
      return var2.contains(PODTVERZHDENIE_POKUPKI) || var2.contains(PODOZRITELNAYA_PRICE);
   }

   private AutoBuy.AutoBuyEntry findEntry(ItemStack var1) {
      String var2 = this.buildSearchKey(var1);

      for (AutoBuy.AutoBuyEntry var4 : this.autoBuyEntryList) {
         if (var4.enabled() && this.matchesEntry(var4, var2) && var4.catalogEntry().matches(var1)) {
            return var4;
         }
      }

      return null;
   }

   private String buildSearchKey(ItemStack var1) {
      StringBuilder var2 = new StringBuilder(this.normalizeText(var1.getHoverName().getString()));
      ItemLore var3 = (ItemLore)var1.getComponents().get(DataComponents.LORE);
      if (var3 != null) {
         for (Component var5 : var3.lines()) {
            var2.append(' ').append(this.normalizeText(var5.getString()));
         }
      }

      return var2.toString();
   }

   private void setMovement(boolean var1, boolean var2, boolean var3, boolean var4) {
      if (mc.player != null && mc.player.input != null) {
         Input var5 = mc.player.input.keyPresses;
         if (var5 != null) {
            mc.player.input.keyPresses = new Input(var1, var2, var3, var4, var5.jump(), var5.shift(), var5.sprint());
         }
      }
   }

   public void onPacket(PacketReceiveEvent var1) {
      long var2 = System.currentTimeMillis();
      if (var1.getPacket() instanceof ClientboundSoundPacket var11) {
         if (this.enabled22
            && mc.player != null
            && mc.gui.screen() instanceof ContainerScreen
            && ((SoundEvent)var11.getSound().value()).location().getPath().equals(BLOCK_NOTE_BLOCK)
            && this.isShopScreen()) {
            long var16 = this.time6;
            if (var16 != 0L) {
               this.time6 = 0L;
               this.updatePriceAverage(SOUND, var2 - var16);
            }

            this.count4 = mc.player.containerMenu.containerId;
         }
      } else if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var10) {
         if (this.enabled22 && this.time5 != 0L && var10.containerId() == this.count2) {
            this.resetTimer(INVENTORY, var2);
         }
      } else if (var1.getPacket() instanceof ClientboundContainerSetSlotPacket var9) {
         if (this.enabled22 && this.time5 != 0L && var9.getContainerId() == this.count2 && var9.getSlot() >= 0 && var9.getSlot() < 45) {
            this.resetTimer(var9.getSlot() + "", var2);
         }
      } else if (var1.getPacket() instanceof ClientboundSystemChatPacket var4) {
         String var15 = StringUtil.stripColor(var4.content().getString());
         String var6 = var15.toLowerCase(Locale.ROOT).replace('ё', 'е');
         long var7 = ShopItemParser.parsePriceFromText(var15);
         if (var7 > 0L) {
            this.time12 = var2 + var7 * TEXT_25;
         }

         if (var6.contains(VY_USPESHNO_KUPILI) || var6.contains(VY_KUPILI)) {
            this.time9 = var2;
         }

         if (this.text3 != null && (var6.contains(NEDOSTATOCHNO) || var6.contains(NE_KHVATAET))) {
            this.map.put(this.text3, var2 + TEXT_26);
            this.text3 = null;
         }
      }
   }

   @Override
   public void onDisable() {
      this.enabled22 = false;
      this.enabled6 = false;
      this.resetTimers();
      this.count4 = -1;
      this.count5 = -1;
      this.resetCounters();
      this.time7 = 0L;
      this.enabled4 = false;
      this.disable3();
   }

   private void addEntry(CustomItemCatalog.CatalogItemDefinition var1) {
      String var2 = var1.name();
      SliderSetting var3 = new SliderSetting(var2, 0.0F, 0.0F, value).setValue4(TEXT_27);
      this.autoBuyEntryList.add(new AutoBuy.AutoBuyEntry(var2, var3, this.normalizeText(var2), new String[0], var1));
   }

   private boolean hasEnabledEntry() {
      for (AutoBuy.AutoBuyEntry var2 : this.autoBuyEntryList) {
         if (var2.enabled()) {
            return true;
         }
      }

      return false;
   }

   public int getCount() {
      return this.count;
   }

   private void tickBuy() {
      if (mc.player != null && mc.player.connection != null) {
         long var1 = System.currentTimeMillis();
         if (var1 >= this.time12) {
            if (this.count9 >= this.autoBuyEntryList.size()) {
               this.enabled6 = false;
               this.parsePrices.setValue(false);
            } else {
               AutoBuy.AutoBuyEntry var3 = this.autoBuyEntryList.get(this.count9);
               if (this.count10 == 0) {
                  mc.player.connection.sendCommand(cleanText(var3.name()) + "");
                  this.count10 = 1;
                  this.time11 = var1;
               } else {
                  boolean var4 = mc.gui.screen() instanceof ContainerScreen && this.isShopScreen();
                  if (this.count10 == 1) {
                     if (var4 && var1 - this.time11 >= TEXT_54) {
                        this.count10 = 2;
                     } else {
                        if (var1 - this.time11 >= TEXT_55) {
                           this.schedule(var1);
                        }
                     }
                  } else {
                     if (this.count10 == 2) {
                        if (var4) {
                           long var5 = this.countItems(var3);
                           if (var5 > 0L) {
                              byte var7 = 1;
                              long var8 = Math.max(1L, (var5 + var7 - 1L) / var7);
                              var3.setting().setValue((float)ShopItemParser.applyDiscount(var8, this.count));
                           }

                           mc.player.clientSideCloseContainer();
                        }

                        this.schedule(var1);
                     }
                  }
               }
            }
         }
      } else {
         this.enabled6 = false;
      }
   }

   private int countPurchasable(AbstractContainerMenu var1) {
      String var2 = mc.player.getName().getString();
      int var3 = Math.min(45, this.getContainerSize(var1));

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getItem();
         if (this.shouldBuy(var5)) {
            long var6 = ShopItemParser.parsePrice(var5);
            if (var6 > 0L) {
               String var8 = ShopItemParser.parseItemName(var5);
               if (var8 == null || !var8.equalsIgnoreCase(var2)) {
                  int var9 = Math.max(1, var5.getCount());
                  long var10 = Math.max(1L, (var6 + var9 - 1L) / var9);
                  AutoBuy.AutoBuyEntry var12 = this.findEntry(var5);
                  if (var12 != null && var10 <= var12.price() && !this.isOnCooldown(var12.name())) {
                     this.text3 = var12.name();
                     return var4;
                  }
               }
            }
         }
      }

      return -1;
   }

   private String formatNumber(double var1) {
      return Math.abs(var1 - Math.rint(var1)) < TEXT_47
         ? String.format(Locale.ROOT, TEXT_48, var1)
         : String.format(Locale.ROOT, TEXT_49, var1).replaceAll(TEXT_50, "");
   }

   public void toggleParsing() {
      if (this.enabled6) {
         this.enabled6 = false;
         this.parsePrices.setValue(false);
         this.disable3();
      } else {
         this.parsePrices.setValue(true);
         this.enabled6 = true;
         this.count9 = 0;
         this.count10 = 0;
         this.time11 = 0L;
         this.time12 = 0L;
      }
   }

   public AutoBuy() {
      super(FUNTIME, AUTOBUY, Category.AUTOBUY);
      this.autoBuy = new CheckboxSetting(AUTO_BUY, false);
      this.parsePrices = new CheckboxSetting(PARSE_PRICES, false);
      this.autoReparse = new CheckboxSetting(AUTO_REPARSE, false);
      this.discountParsinga = new SliderSetting(DISCOUNT_PARSINGA, TEXT_17, 0.0F, TEXT_18).setValue4(1.0F);
      this.count = 25;
      this.count2 = -1;
      this.count3 = -1;
      this.count4 = -1;
      this.count5 = -1;
      this.count8 = -1;
      this.map = new HashMap<>();

      for (CustomItemCatalog.CatalogItemDefinition var2 : CustomItemCatalog.catalogItemDefinitionList) {
         this.addEntry(var2);
      }

      this.addSettings(this.autoBuy);
      this.addSettings(this.autoBuyEntryList.stream().map(AutoBuy.AutoBuyEntry::setting).toArray(SliderSetting[]::new));
   }

   private void resetTimers() {
      this.time5 = 0L;
      this.time6 = 0L;
      this.count2 = -1;
      this.count3 = -1;
   }

   public void setEnabled2(boolean var1) {
      this.enabled22 = var1;
      this.autoBuy.setValue(var1);
      this.reset();
   }

   public boolean getEnabled22() {
      return this.enabled22;
   }

   public boolean getEnabled6() {
      return this.enabled6;
   }

   private void sendClickPacket(AbstractContainerMenu var1, int var2, ContainerInput var3) {
      HashedStack var4 = HashedStack.create(var1.getCarried(), mc.player.connection.decoratedHashOpsGenenerator());
      mc.player
         .connection
         .send(new ServerboundContainerClickPacket(var1.containerId, var1.getStateId(), (short)var2, (byte)0, var3, Int2ObjectMaps.emptyMap(), var4));
   }

   private synchronized void resetCounters() {
      this.amount = 0.0;
      this.count6 = 0;
      this.count7 = 0;
   }

   private void update() {
      boolean var1 = false;
      if (!var1) {
         if (this.enabled5) {
            this.disable3();
         }
      } else {
         if (!this.enabled5) {
            this.enabled5 = true;
            this.time10 = System.currentTimeMillis();
            this.amount2 = mc.player.getX();
            this.amount3 = mc.player.getZ();
         }

         long var2 = Math.max(0L, System.currentTimeMillis() - this.time10);
         boolean var4 = (var2 / TEXT_51 & 1L) == 0L;
         Boolean var5 = this.clampMovement(var4);
         if (var5 == null) {
            this.releaseKeys();
         } else {
            this.setStrafe(var5, !var5);
         }
      }
   }

   private void tickBuying() {
      if (mc.gameMode != null && mc.player.containerMenu != null) {
         if (this.hasEnabledEntry()) {
            long var1 = System.currentTimeMillis();
            if (this.time5 != 0L && var1 - this.time5 >= TEXT_28 || this.time6 != 0L && var1 - this.time6 >= TEXT_29) {
               this.enabled4 = true;
            }

            if (this.enabled4) {
               this.selectSlot(var1);
            } else if (var1 >= this.time7) {
               if (mc.gui.screen() instanceof ContainerScreen var3) {
                  AbstractContainerMenu var7 = var3.getMenu();
                  if (this.isConfirmScreen(var3)) {
                     this.resetTimers();
                     this.count4 = -1;
                     this.count5 = -1;
                     this.time3 = 0L;
                     this.resetCounters();
                     if (var1 - this.time4 >= TEXT_30) {
                        if (var7.slots.size() > 1) {
                           this.sendClickPacket(var7, 1, ContainerInput.QUICK_MOVE);
                        }

                        this.time4 = var1;
                     }
                  } else if (this.isShopScreen()) {
                     if (this.count5 != var7.containerId) {
                        long var5 = this.time6;
                        if (var5 != 0L) {
                           this.time6 = 0L;
                           this.updatePriceAverage("" + this.count5 + var7.containerId, var1 - var5);
                           if (this.enabled4) {
                              this.selectSlot(var1);
                              return;
                           }
                        }

                        this.resetTimers();
                        this.count5 = var7.containerId;
                        this.count4 = var7.containerId;
                     }

                     if (this.time5 != 0L && this.count2 == var7.containerId && this.count3 != var7.getStateId()) {
                        this.resetTimer("" + this.count3 + var7.getStateId(), var1);
                     }

                     int var8 = this.countPurchasable(var7);
                     if (var8 != -1) {
                        this.resetTimers();
                        this.time3 = 0L;
                        this.resetCounters();
                        if (var1 - this.time2 >= TEXT_31) {
                           this.sendClickPacket(var7, var8, ContainerInput.QUICK_MOVE);
                           this.time2 = var1;
                        }
                     } else {
                        if (var7.slots.size() > 49 && this.count4 == var7.containerId && var1 - this.time3 >= TEXT_32) {
                           ContainerInput var6 = ThreadLocalRandom.current().nextInt(100) < 25 ? ContainerInput.QUICK_MOVE : ContainerInput.PICKUP;
                           this.sendClickPacket(var7, 49, var6);
                           this.time3 = var1;
                           this.count4 = -1;
                           this.time5 = var1;
                           this.time6 = var1;
                           this.count2 = var7.containerId;
                           this.count3 = var7.getStateId();
                        }
                     }
                  } else {
                     this.resetTimers();
                     this.count4 = -1;
                     this.count5 = -1;
                     this.time3 = 0L;
                     this.resetCounters();
                     if (var1 - this.time >= TEXT_33) {
                        mc.player.clientSideCloseContainer();
                        this.openAuctionHouse(var1);
                     }
                  }
               } else {
                  if (mc.gui.screen() == null && var1 - this.time >= TEXT_34) {
                     this.openAuctionHouse(var1);
                  }
               }
            }
         }
      }
   }

   public record AutoBuyEntry(
      String name, SliderSetting setting, String normalizedName, String[] aliases, CustomItemCatalog.CatalogItemDefinition catalogEntry
   ) {
      public ItemStack stack() {
         ItemStack var1 = ShopItemParser.getItem(AutoBuy.cleanText(this.name));
         return var1 != null ? var1.copy() : this.catalogEntry.stack();
      }

      public long price() {
         return this.setting.getValue().longValue();
      }

      public boolean enabled() {
         return this.price() > 0L;
      }
   }
}
