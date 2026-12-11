package dev.dimasik.client.system;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public class GpsCommand extends CommandBase implements ArgumentType<String>, MinecraftAccess {
   public static boolean enabled = false;
   public static double amount = 0.0;
   public static double amount2 = 0.0;
   private static final String GPS = "gps";
   private static final String X = "x";
   private static final String Z = "z";
   private static final String OFF = "off";
   private static final String INFO = "info";
   private static final String SEYCHAS_GPS_OTKLYUCHEN = "Сейчас GPS отключен!";
   private static final String INFORMATSIYA_O_TEKUSCHEM = "Информация о текущем GPS: ";
   private static final String X2 = "x: ";
   private static final String TEXT_12 = "%.1f";
   private static final String TEXT_2 = ",";
   private static final String TEXT_3 = ".";
   private static final String Z2 = " z: ";
   private static final String TEXT_4 = "%.1f";
   private static final String TEXT_5 = ",";
   private static final String TEXT_6 = ".";
   private static final String X3 = "x";
   private static final String Z3 = "z";

   public GpsCommand() {
      super(GPS);
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      return var1.readString();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(
         this.requiredArgument(X, CoordinateArgument.coordinate(CoordinateArgument.CoordinateAxis.X))
            .then(this.requiredArgument(Z, CoordinateArgument.coordinate(CoordinateArgument.CoordinateAxis.Z)).executes(var0 -> {
               int var1x = (Integer)var0.getArgument(X3, Integer.class);
               int var2 = (Integer)var0.getArgument(Z3, Integer.class);
               enabled = true;
               amount = var1x;
               amount2 = var2;
               return 1;
            }))
      );
      var1.then(this.literal(OFF).executes(var0 -> {
         enabled = false;
         amount = 0.0;
         amount2 = 0.0;
         return 1;
      }));
      var1.then(
         this.literal(INFO)
            .executes(
               var0 -> {
                  if (!enabled) {
                     MutableComponent var1x = Component.literal(SEYCHAS_GPS_OTKLYUCHEN).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
                     ChatUtil.sendChatMessage(var1x);
                  } else {
                     MutableComponent var6 = Component.literal(INFORMATSIYA_O_TEKUSCHEM).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
                     MutableComponent var2 = Component.literal(X2).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
                     MutableComponent var3 = Component.literal(String.format(TEXT_12, amount).replace(TEXT_2, TEXT_3))
                        .setStyle(Style.EMPTY.applyFormat(ChatFormatting.WHITE));
                     MutableComponent var4 = Component.literal(Z2).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
                     MutableComponent var5 = Component.literal(String.format(TEXT_4, amount2).replace(TEXT_5, TEXT_6))
                        .setStyle(Style.EMPTY.applyFormat(ChatFormatting.WHITE));
                     ChatUtil.sendChatMessage(Component.literal("").append(var6).append(var2).append(var3).append(var4).append(var5));
                  }

                  return 1;
               }
            )
      );
   }

   private static class GpsCoordinateArgument implements ArgumentType<Double> {
      public Double parse(StringReader var1) throws CommandSyntaxException {
         try {
            return var1.readDouble();
         } catch (CommandSyntaxException var3) {
            throw new DynamicCommandExceptionType(var0 -> Component.literal(var0 + "")).create(var1.getString());
         }
      }

      public GpsCoordinateArgument() {
      }
   }
}
