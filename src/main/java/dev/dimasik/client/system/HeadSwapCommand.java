package dev.dimasik.client.system;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.HeadSwap;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.world.item.ItemStack;

public final class HeadSwapCommand extends CommandBase implements MinecraftAccess {
   private static final String HS = "hs";
   private static final String HEADSWAP = "headswap";
   private static final String ADD = "add";
   private static final String REMOVE = "remove";
   private static final String CLEAR = "clear";
   private static final String LIST = "list";
   private static final String VOZMI_ITEM_RUKU = "Возьми предмет в руку";
   private static final String HEADSWAP_LIST_PUST = "HeadSwap: список пуст";
   private static final String HEADSWAP_ITEM_NE = "HeadSwap: предмет не добавлен. .hs add";

   private int executeStatus() {
      HeadSwap var1 = this.getHeadSwap();
      if (!var1.isReady()) {
         ChatUtil.sendChatMessage(HEADSWAP_ITEM_NE);
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1.getText3() + "");
         return 1;
      }
   }

   private HeadSwap getHeadSwap() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHeadSwap();
   }

   private int applyHeadSkin() {
      if (mc.player == null) {
         return 1;
      }

      ItemStack var1 = mc.player.getMainHandItem();
      if (var1.isEmpty()) {
         ChatUtil.sendChatMessage(VOZMI_ITEM_RUKU);
         return 1;
      }

      HeadSwap var2 = this.getHeadSwap();
      String var3 = var2.isReady() ? var2.getText3() : null;
      var2.setHead(var1);
      this.saveConfig();
      if (var3 != null && !var3.equalsIgnoreCase(var1.getHoverName().getString())) {
         ChatUtil.sendChatMessage(var3 + var1.getHoverName().getString());
      } else {
         ChatUtil.sendChatMessage(var1.getHoverName().getString() + "");
      }

      return 1;
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getHeadSwapConfig().save();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(var1x -> this.executeStatus()))
                  .then(this.literal(ADD).executes(var1x -> this.applyHeadSkin())))
               .then(this.literal(REMOVE).executes(var1x -> this.clearHead())))
            .then(this.literal(CLEAR).executes(var1x -> this.clearHead())))
         .then(this.literal(LIST).executes(var1x -> this.executeStatus()));
   }

   public HeadSwapCommand() {
      super(HS, HEADSWAP);
   }

   private int clearHead() {
      HeadSwap var1 = this.getHeadSwap();
      if (!var1.isReady()) {
         ChatUtil.sendChatMessage(HEADSWAP_LIST_PUST);
         return 1;
      } else {
         String var2 = var1.getText3();
         var1.reset();
         this.saveConfig();
         ChatUtil.sendChatMessage(var2 + "");
         return 1;
      }
   }
}
