package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;

public final class SellCommand extends CommandBase implements MinecraftAccess {
   private final List<SellCommand.SellListing> sellListingList = new ArrayList<>();
   private final EventListener<PacketReceiveEvent> eventListener = this::handlePacket;
   private final EventListener<PlayerTickEvent> eventListener2 = this::onTick;
   private String text3;
   private SellCommand.SellOffer sellOffer;
   private static final String AH = "ah";
   private static final String SELL = "sell";
   private static final String PROTSENT = "процент";
   private static final String AUTO_PRODAZHA_NEDOSTUPNA = "Авто-продажа недоступна для обычных предметов — только для донатных";
   private static final double TEXT_13 = 100.0;
   private static final String I_0_9A = "(?i)§[0-9A-FK-ORX]";
   private static final String TEXT_2 = " ";
   private static final String D_X_D = "\\[\\d+x\\d+]";
   private static final String TEXT_3 = " ";
   private static final String TEXT_4 = "\\[[^\\]]*]";
   private static final String TEXT_5 = " ";
   private static final String I_BXXX_B = "(?i)\\bxxx\\b";
   private static final String TEXT_6 = " ";
   private static final String P_L_P = "[^\\p{L}\\p{N}\\-\\s]";
   private static final String TEXT_7 = " ";
   private static final String S = "\\s+";
   private static final String TEXT_8 = " ";
   private static final String TOVAR_NE_AKTUALEN = "Товар не актуален";
   private static final String TSENA = "$ Ценa: ";
   private static final String TSENA2 = "$ Ценa: ";
   private static final String TSENA3 = "$ Ценa: ";
   private static final String TEXT_9 = ",";
   private static final String TEXT_10 = "$";
   private static final String S2 = "\\s+";
   private static final long TEXT_11 = 15000L;
   private static final double TEXT_12 = 0.75;
   private static final String NAZHMITE_CHTOBY_ZABRAT = "Нажмите, чтобы забрать";
   private static final String PROTSENT2 = "процент";

   private void onTick(PlayerTickEvent var1) {
      if (this.text3 != null && mc.player != null) {
         if (mc.gui.screen() != null) {
            mc.player.closeContainer();
         } else {
            mc.player.connection.sendCommand(this.text3);
            this.text3 = null;
         }
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> {
         ItemStack var2 = mc.player.getMainHandItem();
         if (!var2.isEmpty()) {
            mc.player.connection.sendCommand(this.normalizeName(var2) + "");
         }

         return 1;
      })).then(((LiteralArgumentBuilder)this.literal(SELL).executes(var1x -> {
         this.sellHand(0.0F);
         return 1;
      })).then(this.requiredArgument(PROTSENT, FloatArgumentType.floatArg()).executes(var1x -> {
         this.sellHand(FloatArgumentType.getFloat(var1x, PROTSENT2));
         return 1;
      })));
   }

   private void announceOffer(SellCommand.SellOffer var1, int var2) {
      long var3 = Math.max(1L, Math.round(var2 * (1.0 - var1.percent() / TEXT_13) * Math.max(1, var1.count())));
      String var5 = var1.entry().name();
      ChatUtil.sendChatMessage(var5 + var3 + var5 + (int)var1.percent());
      this.text3 = var3 + "";
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (this.sellOffer != null && this.text3 == null && var1.getPacket() != null) {
         if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var2 && var2.containerId() != 0) {
            List<ItemStack> var7 = var2.items();
            List<Integer> var4 = var7.subList(0, Math.max(0, var7.size() - 36))
               .stream()
               .filter(
                  var1x -> this.sellOffer.entry().matches(var1x)
                     && var1x.getTooltipLines(TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL)
                        .stream()
                        .noneMatch(var0 -> var0.getString().contains(NAZHMITE_CHTOBY_ZABRAT))
               )
               .mapToInt(SellCommand::parsePrice)
               .filter(var0 -> var0 > 0)
               .sorted()
               .boxed()
               .toList();
            if (!var4.isEmpty()) {
               int var5 = (Integer)var4.get(Math.min(2, var4.size() - 1));
               int var6 = var4.stream().filter(var1x -> var1x.intValue() >= var5 * TEXT_12).findFirst().orElse(var5);
               this.sellListingList.removeIf(var1x -> var1x.entry() == this.sellOffer.entry());
               this.sellListingList.add(new SellCommand.SellListing(this.sellOffer.entry(), var6, System.currentTimeMillis()));
               this.announceOffer(this.sellOffer, var6);
            }

            this.sellOffer = null;
         }
      }
   }

   public SellCommand() {
      super(AH);
   }

   private String normalizeName(ItemStack var1) {
      String var2 = var1.getHoverName().getString();
      return var2.replaceAll(I_0_9A, TEXT_2)
         .replaceAll(D_X_D, TEXT_3)
         .replaceAll(TEXT_4, TEXT_5)
         .replaceAll(I_BXXX_B, TEXT_6)
         .replaceAll(P_L_P, TEXT_7)
         .trim()
         .replaceAll(S, TEXT_8);
   }

   private static int parsePrice(ItemStack var0) {
      if (var0.isEmpty()) {
         return -1;
      }

      List<String> var1 = var0.getTooltipLines(TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL).stream().skip(1L).map(var0x -> var0x.getString()).toList();
      if (!var0.getItemName().getString().contains(TOVAR_NE_AKTUALEN) && var0.getItem() != Items.DYE.gray()) {
         for (String var3 : var1) {
            if (var3.contains(TSENA)) {
               String var4 = var3.substring(var3.indexOf(TSENA2) + TSENA3.length()).trim().replace(TEXT_9, "").replace(TEXT_10, "").replaceAll(S2, "");
               if (!var4.isEmpty()) {
                  try {
                     return Integer.parseInt(var4) / (var0.getCount() > 0 ? var0.getCount() : 1);
                  } catch (NumberFormatException var6) {
                     return -1;
                  }
               }
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void sellHand(float var1) {
      ItemStack var2 = mc.player.getMainHandItem();
      CustomItemCatalog.CatalogItemDefinition var3 = CustomItemCatalog.findDefinition(var2);
      if (var3 == null) {
         ChatUtil.sendChatMessage(AUTO_PRODAZHA_NEDOSTUPNA);
      } else {
         SellCommand.SellOffer var4 = new SellCommand.SellOffer(var3, var2.getCount(), var1);
         SellCommand.SellListing var5 = this.sellListingList
            .stream()
            .filter(var1x -> var1x.entry() == var3 && System.currentTimeMillis() - var1x.timestamp() < TEXT_11)
            .findFirst()
            .orElse(null);
         if (var5 != null) {
            this.announceOffer(var4, var5.price());
         } else {
            mc.player.connection.sendCommand(this.normalizeName(var2) + "");
            this.sellOffer = var4;
         }
      }
   }

   private record SellListing(CustomItemCatalog.CatalogItemDefinition entry, int price, long timestamp) {
   }

   private record SellOffer(CustomItemCatalog.CatalogItemDefinition entry, int count, float percent) {
   }
}
