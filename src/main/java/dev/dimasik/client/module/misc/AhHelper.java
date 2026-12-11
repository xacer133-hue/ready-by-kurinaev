package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.PriceParser;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

public final class AhHelper extends Module {
   private static final long TEXT_13 = 60100L;
   private static AhHelper ahHelper;
   private final IntegerSetting searchPredmetaRuke;
   private final CheckboxSetting chetyreSamykhDeshevykh;
   private final CheckboxSetting chetyreVygodnykhZa;
   private final CheckboxSetting priceZa1;
   private final CheckboxSetting perevystavleniePredmetov;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private Set<Integer> integerSet;
   private Set<Integer> integerSet2;
   private long time;
   private long time2;
   private static final String AHHELPER = "AhHelper";
   private static final String POMOSCHNIK_AUKTSIONA = "Помощник аукциона";
   private static final String SEARCH_PREDMETA_RUKE = "Поиск предмета в руке";
   private static final String CHETYRE_SAMYKH_DESHEVYKH = "Четыре самых дешёвых";
   private static final String CHETYRE_VYGODNYKH_ZA = "Четыре выгодных за штуку";
   private static final String PRICE_ZA_1 = "Цена за 1 предмет";
   private static final String PEREVYSTAVLENIE_PREDMETOV = "Перевыставление предметов";
   private static final long TEXT_22 = -1L;
   private static final long TEXT_32 = 300L;
   private static final long TEXT_42 = 4L;
   private static final long TEXT_5 = 4L;
   private static final String KHRANILISCHE = "хранилище";
   private static final String STORAGE = "storage";
   private static final long TEXT_6 = -1L;
   private static final long TEXT_7 = 60100L;
   private static final String PRICHIN = "причин";
   private static final String REASON = "reason";
   private static final String PRODANO = "продано";
   private static final String SOLD = "sold";
   private static final double amount = Double.MAX_VALUE;
   private static final double amount2 = Double.MAX_VALUE;
   private static final String PRICE_ZA_12 = "Цена за 1 шт:";
   private static final String PRICE = "Цена";
   private static final String S_D = ".*\\$\\s*[\\d,.]+.*";
   private static final String AUKTSION = "аукцион";
   private static final String AUKTSIONY = "аукционы";
   private static final String AUCTION = "auction";
   private static final String SEARCH = "поиск";
   private static final String SEARCH2 = "search";
   private static final String P = "п:";
   private static final String TEXT_8 = "0a2z";
   private static final String S = "^\\[★\\]\\s*";
   private static final String TEXT_9 = "[★]";
   private static final String S2 = "^\\[.*?]\\s*";
   private static final String S3 = "\\s+";
   private static final String TEXT_10 = " ";
   private static final String I_0_9A = "(?i)§[0-9A-FK-OR]";
   private static final String I_0_9A2 = "(?i)&[0-9A-FK-OR]";
   private static final String TEXT_11 = "\\[[^]]*]";
   private static final String S4 = "\\s+";
   private static final String TEXT_12 = " ";

   private void scanAuction() {
      if (mc.gui.screen() instanceof AbstractContainerScreen var1 && isAuctionScreen(var1)) {
         List<Slot> var6 = this.getContainerSlots(var1);
         if (this.chetyreSamykhDeshevykh.getValue()) {
            this.integerSet = var6.stream()
               .filter(this::isValidAuctionSlot)
               .map(var1x -> new AhHelper.AuctionListing(var1x.index, PriceParser.parsePrice(var1x.getItem()), this.getPricePerItem(var1x)))
               .sorted(Comparator.comparingInt(AhHelper.AuctionListing::price))
               .limit(TEXT_42)
               .map(AhHelper.AuctionListing::getId)
               .collect(Collectors.toUnmodifiableSet());
         } else {
            this.integerSet = Set.of();
         }

         if (this.chetyreVygodnykhZa.getValue()) {
            this.integerSet2 = var6.stream()
               .filter(this::isValidAuctionSlot)
               .filter(var0 -> var0.getItem().getCount() > 1)
               .map(var1x -> new AhHelper.AuctionListing(var1x.index, PriceParser.parsePrice(var1x.getItem()), this.getPricePerItem(var1x)))
               .sorted(Comparator.comparingDouble(AhHelper.AuctionListing::unitPrice))
               .limit(TEXT_5)
               .map(AhHelper.AuctionListing::getId)
               .collect(Collectors.toUnmodifiableSet());
         } else {
            this.integerSet2 = Set.of();
         }

         if (this.priceZa1.getValue()) {
            for (Slot var4 : var6) {
               ItemStack var5 = var4.getItem();
               if (var5 != null && !var5.isEmpty() && var5.getCount() > 1) {
                  this.addPriceLore(var5);
               }
            }
         }
      } else {
         this.integerSet = Set.of();
         this.integerSet2 = Set.of();
      }
   }

   private static String formatPrice(int var0) {
      String var1 = Integer.toString(var0);
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (int var4 = var1.length() - 1; var4 >= 0; var4--) {
         if (var3 > 0 && var3 % 3 == 0) {
            var2.insert(0, '.');
         }

         var2.insert(0, var1.charAt(var4));
         var3++;
      }

      return var2.toString();
   }

   private static String cleanText(String var0) {
      return var0 == null ? "" : var0.replaceAll(I_0_9A, "").replaceAll(I_0_9A2, "").replaceAll(TEXT_11, "").replaceAll(S4, TEXT_12).trim();
   }

   private void update() {
      this.scanAuction();
      this.handleContainer();
   }

   public static boolean isCheapest(int var0) {
      return ahHelper != null && ahHelper.isEnabled() && ahHelper.chetyreSamykhDeshevykh.getValue() && ahHelper.integerSet.contains(var0);
   }

   private boolean isValidAuctionSlot(Slot var1) {
      if (var1 == null || !var1.hasItem()) {
         return false;
      } else {
         return this.isTargetItem(var1.getItem()) ? false : PriceParser.parsePrice(var1.getItem()) > 0;
      }
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null || mc.gui.screen() instanceof AbstractContainerScreen) {
         if (var1.getCount2() == 1) {
            if (var1.getCount() == this.searchPredmetaRuke.getValue()) {
               if (System.currentTimeMillis() - this.time >= TEXT_32) {
                  if (mc.player != null) {
                     ItemStack var2 = mc.player.getMainHandItem();
                     if (var2 != null && !var2.isEmpty()) {
                        String var3 = cleanName(var2);
                        if (!var3.isBlank()) {
                           mc.player.connection.sendCommand(var3 + "");
                           this.time = System.currentTimeMillis();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void handleContainer() {
      if (this.perevystavleniePredmetov.getValue()) {
         if (mc.gui.screen() instanceof AbstractContainerScreen var1) {
            if (mc.player != null && mc.gameMode != null) {
               String var7 = normalize(var1.getTitle().getString());
               if (var7.contains(KHRANILISCHE) || var7.contains(STORAGE)) {
                  long var3 = System.currentTimeMillis();
                  if (this.time2 == TEXT_6 || var3 - this.time2 >= TEXT_7) {
                     NonNullList var5 = var1.getMenu().slots;
                     if (var5.size() > 52) {
                        Slot var6 = (Slot)var5.get(52);
                        if (var6 != null && var6.hasItem()) {
                           mc.gameMode.handleContainerInput(var1.getMenu().containerId, 52, 0, ContainerInput.QUICK_MOVE, mc.player);
                           this.time2 = var3;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void addPriceLore(ItemStack var1) {
      int var2 = PriceParser.parsePrice(var1);
      if (var2 > 0) {
         int var3 = var1.getCount();
         if (var3 > 1) {
            int var4 = var2 / var3;
            String var5 = formatPrice(var4) + "";
            ItemLore var6 = (ItemLore)var1.get(DataComponents.LORE);
            ArrayList var7 = new ArrayList();
            if (var6 != null) {
               for (Component var9 : var6.lines()) {
                  if (var9.getString().contains(PRICE_ZA_12)) {
                     return;
                  }

                  var7.add(var9);
               }
            }

            boolean var13 = false;
            ArrayList var14 = new ArrayList();

            for (Component var11 : (Iterable<Component>) (Iterable) var7) {
               var14.add(var11);
               if (!var13) {
                  String var12 = var11.getString();
                  if (var12.contains(PRICE) || var12.matches(S_D)) {
                     var14.add(Component.literal(var5));
                     var13 = true;
                  }
               }
            }

            if (!var13) {
               var14.add(Component.literal(var5));
            }

            var1.set(DataComponents.LORE, new ItemLore(var14));
         }
      }
   }

   private boolean isTargetItem(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         ItemLore var2 = (ItemLore)var1.get(DataComponents.LORE);
         if (var2 == null) {
            return false;
         }

         for (Component var4 : var2.lines()) {
            String var5 = normalize(var4.getString());
            boolean var6 = var5.contains(PRICHIN) || var5.contains(REASON);
            boolean var7 = var5.contains(PRODANO) || var5.contains(SOLD);
            if (var6 && var7) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static String normalize(String var0) {
      return var0 == null ? "" : var0.toLowerCase(Locale.ROOT).replace(' ', ' ').trim();
   }

   public static boolean isWatchedSlot(int var0) {
      return ahHelper != null && ahHelper.isEnabled() && ahHelper.chetyreVygodnykhZa.getValue() && ahHelper.integerSet2.contains(var0);
   }

   public AhHelper() {
      super(AHHELPER, POMOSCHNIK_AUKTSIONA, Category.MISC);
      this.searchPredmetaRuke = new IntegerSetting(SEARCH_PREDMETA_RUKE);
      this.chetyreSamykhDeshevykh = new CheckboxSetting(CHETYRE_SAMYKH_DESHEVYKH, true);
      this.chetyreVygodnykhZa = new CheckboxSetting(CHETYRE_VYGODNYKH_ZA, true);
      this.priceZa1 = new CheckboxSetting(PRICE_ZA_1, true);
      this.perevystavleniePredmetov = new CheckboxSetting(PEREVYSTAVLENIE_PREDMETOV, false);
      this.eventListener = this::onKeyInput;
      this.eventListener2 = var1 -> this.update();
      this.integerSet = Set.of();
      this.integerSet2 = Set.of();
      this.time2 = TEXT_22;
      ahHelper = this;
      this.addSettings(this.searchPredmetaRuke, this.chetyreSamykhDeshevykh, this.chetyreVygodnykhZa, this.priceZa1, this.perevystavleniePredmetov);
   }

   private static boolean isAuctionScreen(AbstractContainerScreen<?> var0) {
      String var1 = normalize(var0.getTitle().getString());
      return var1.contains(AUKTSION)
         || var1.contains(AUKTSIONY)
         || var1.contains(AUCTION)
         || var1.contains(SEARCH)
         || var1.contains(SEARCH2)
         || var1.contains(P)
         || var1.contains(TEXT_8);
   }

   private List<Slot> getContainerSlots(AbstractContainerScreen<?> var1) {
      NonNullList var2 = var1.getMenu().slots;
      return var2 != null && !var2.isEmpty() ? var2.subList(0, Math.min(54, var2.size())) : List.of();
   }

   private double getPricePerItem(Slot var1) {
      if (var1 != null && var1.hasItem()) {
         int var2 = PriceParser.parsePrice(var1.getItem());
         if (var2 <= 0) {
            return amount2;
         }

         int var3 = Math.max(1, var1.getItem().getCount());
         return (double)var2 / var3;
      } else {
         return amount;
      }
   }

   private static String cleanName(ItemStack var0) {
      String var1 = cleanText(var0.getHoverName().getString());
      if (var1.isBlank()) {
         var1 = cleanText(var0.getItemName().getString());
      }

      return var1.replaceAll(S, "").replace(TEXT_9, "").replaceAll(S2, "").replaceAll(S3, TEXT_10).trim();
   }

   private record AuctionListing(int id, int price, double unitPrice) {
      public int getId() {
         return this.id;
      }
   }
}
