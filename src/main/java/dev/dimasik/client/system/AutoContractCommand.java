package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public final class AutoContractCommand extends CommandBase {
   public static String text3;
   private static final String AUTOCONTRACT = "autocontract";
   private static final String ACT = "act";
   private static final String NICKNAME = "nickname";
   private static final String NICKNAME2 = "nickname";
   private static final String TARGET_USTANOVLENA = "Цель установлена: ";
   private static final String TEKUSCHAYA_TARGET = "Текущая цель: ";
   private static final String NE_ZADANO = "не задано";

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(
         var0 -> {
            String var1x = text3;
            ChatUtil.sendChatMessage(
               Component.literal(TEKUSCHAYA_TARGET)
                  .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
                  .append(Component.literal(var1x == null ? NE_ZADANO : var1x).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
            );
            return 1;
         }
      );
      var1.then(
         this.requiredArgument(NICKNAME, StringArgumentType.greedyString())
            .executes(
               var0 -> {
                  String var1x = StringArgumentType.getString(var0, NICKNAME2);
                  text3 = var1x;
                  ChatUtil.sendChatMessage(
                     Component.literal(TARGET_USTANOVLENA)
                        .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
                        .append(Component.literal(var1x).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
                  );
                  return 1;
               }
            )
      );
   }

   public AutoContractCommand() {
      super(AUTOCONTRACT, ACT);
   }
}
