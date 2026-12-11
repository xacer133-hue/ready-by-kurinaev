package dev.dimasik.client.system;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public final class TargetCommand extends CommandBase implements MinecraftAccess {
   private static final String TARGET = "target";
   private static final String OFF = "off";
   private static final String NAME = "name";
   private static final String TARGET_NE_ZADANA = "Цель не задана. ";
   private static final String TARGET_NIK = ".target <ник>";
   private static final String ZAFIKSIROVAT = " — зафиксировать, ";
   private static final String TARGET_OFF = ".target off";
   private static final String SNYAT = " — снять.";
   private static final String TEKUSCHAYA_TARGET = "Текущая цель: ";
   private static final String OFF2 = "off";
   private static final String AURA_ZAFIKSIROVANA = "Aura зафиксирована на ";
   private static final String TARGET_UZHE_SNYATA = "Цель уже снята.";
   private static final String TARGET_SNYATA = "Цель снята: ";
   private static final String NAME2 = "name";

   private int setTarget(String var1) {
      String var2 = this.resolvePlayerName(var1.trim());
      if (!var2.isEmpty() && !var2.equalsIgnoreCase(OFF2)) {
         ProtectedPlayerName.setName(var2);
         this.clearTarget();
         ChatUtil.sendChatMessage(
            Component.literal(AURA_ZAFIKSIROVANA)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(var2).setStyle(Style.EMPTY.withColor(ChatFormatting.RED)))
         );
         return 1;
      } else {
         return this.clearTarget2();
      }
   }

   private int showTarget() {
      if (!ProtectedPlayerName.hasText()) {
         ChatUtil.sendChatMessage(
            Component.literal(TARGET_NE_ZADANA)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(TARGET_NIK).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
               .append(Component.literal(ZAFIKSIROVAT).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
               .append(Component.literal(TARGET_OFF).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
               .append(Component.literal(SNYAT).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
         );
         return 1;
      } else {
         ChatUtil.sendChatMessage(
            Component.literal(TEKUSCHAYA_TARGET)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(ProtectedPlayerName.getText()).setStyle(Style.EMPTY.withColor(ChatFormatting.RED)))
         );
         return 1;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(var1x -> this.showTarget())).then(this.literal(OFF).executes(var1x -> this.clearTarget2())))
         .then(
            this.requiredArgument(NAME, PlayerArgumentType.players(PlayerArgumentType.PlayerSelectorScope.ALL))
               .executes(var1x -> this.setTarget((String)var1x.getArgument(NAME2, String.class)))
         );
   }

   private String resolvePlayerName(String var1) {
      if (var1.isEmpty()) {
         return var1;
      }

      if (mc.player != null && mc.player.connection != null) {
         for (PlayerInfo var3 : mc.player.connection.getListedOnlinePlayers()) {
            String var4 = var3.getProfile().name();
            if (var4.equalsIgnoreCase(var1)) {
               return var4;
            }
         }
      }

      if (mc.level != null) {
         for (Player var6 : mc.level.players()) {
            String var7 = var6.getGameProfile().name();
            if (var7.equalsIgnoreCase(var1)) {
               return var7;
            }
         }
      }

      return var1;
   }

   public TargetCommand() {
      super(TARGET);
   }

   private void clearTarget() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      if (!(var1.getEntity() instanceof Player var3 && ProtectedPlayerName.isProtected(var3))) {
         var1.setEntity(null);
      }
   }

   private int clearTarget2() {
      if (!ProtectedPlayerName.hasText()) {
         ChatUtil.sendChatMessage(TARGET_UZHE_SNYATA);
         return 1;
      } else {
         String var1 = ProtectedPlayerName.getText();
         ProtectedPlayerName.clear();
         ChatUtil.sendChatMessage(
            Component.literal(TARGET_SNYATA)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(var1).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
         );
         return 1;
      }
   }
}
