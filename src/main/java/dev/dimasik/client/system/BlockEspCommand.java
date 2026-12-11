package dev.dimasik.client.system;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.dimasik.client.DimasikClient;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class BlockEspCommand extends CommandBase {
   private static final BlockEspCommand.BlockEspArgumentType blockEspArgumentType = new BlockEspCommand.BlockEspArgumentType();
   private static final Map<String, Integer> map = Map.ofEntries(
      Map.entry(BlockEspCommand.WHITE, BlockEspCommand.TEXT_9),
      Map.entry(BlockEspCommand.RED, BlockEspCommand.TEXT_10),
      Map.entry(BlockEspCommand.BLUE, 255),
      Map.entry(BlockEspCommand.GREEN, BlockEspCommand.TEXT_11),
      Map.entry(BlockEspCommand.YELLOW, BlockEspCommand.TEXT_12),
      Map.entry(BlockEspCommand.CYAN, BlockEspCommand.TEXT_13),
      Map.entry(BlockEspCommand.MAGENTA, BlockEspCommand.TEXT_14),
      Map.entry(BlockEspCommand.BLACK, 0),
      Map.entry(BlockEspCommand.GRAY, BlockEspCommand.TEXT_15),
      Map.entry(BlockEspCommand.ORANGE, BlockEspCommand.TEXT_16),
      Map.entry(BlockEspCommand.PURPLE, BlockEspCommand.TEXT_17),
      Map.entry(BlockEspCommand.PINK, BlockEspCommand.TEXT_18),
      Map.entry(BlockEspCommand.BELYY, BlockEspCommand.TEXT_19),
      Map.entry(BlockEspCommand.KRASNYY, BlockEspCommand.TEXT_20),
      Map.entry(BlockEspCommand.SINIY, 255),
      Map.entry(BlockEspCommand.ZELENYY, BlockEspCommand.TEXT_21),
      Map.entry(BlockEspCommand.ZELENYY2, BlockEspCommand.TEXT_22),
      Map.entry(BlockEspCommand.ZHELTYY, BlockEspCommand.TEXT_23),
      Map.entry(BlockEspCommand.ZHELTYY2, BlockEspCommand.TEXT_24),
      Map.entry(BlockEspCommand.GOLUBOY, BlockEspCommand.TEXT_25),
      Map.entry(BlockEspCommand.FIOLETOVYY, BlockEspCommand.TEXT_26),
      Map.entry(BlockEspCommand.ROZOVYY, BlockEspCommand.TEXT_27),
      Map.entry(BlockEspCommand.CHERNYY, 0),
      Map.entry(BlockEspCommand.CHERNYY2, 0),
      Map.entry(BlockEspCommand.SERYY, BlockEspCommand.TEXT_28)
   );
   private static final List<String> textList = List.of(
      BlockEspCommand.MINECRAFT_SHULKER_BOX,
      BlockEspCommand.MINECRAFT_WHITE_SHULKER,
      BlockEspCommand.MINECRAFT_ORANGE_SHULKER,
      BlockEspCommand.MINECRAFT_MAGENTA_SHULKER,
      BlockEspCommand.MINECRAFT_LIGHT_BLUE,
      BlockEspCommand.MINECRAFT_YELLOW_SHULKER,
      BlockEspCommand.MINECRAFT_LIME_SHULKER,
      BlockEspCommand.MINECRAFT_PINK_SHULKER,
      BlockEspCommand.MINECRAFT_GRAY_SHULKER,
      BlockEspCommand.MINECRAFT_LIGHT_GRAY,
      BlockEspCommand.MINECRAFT_CYAN_SHULKER,
      BlockEspCommand.MINECRAFT_PURPLE_SHULKER,
      BlockEspCommand.MINECRAFT_BLUE_SHULKER,
      BlockEspCommand.MINECRAFT_BROWN_SHULKER,
      BlockEspCommand.MINECRAFT_GREEN_SHULKER,
      BlockEspCommand.MINECRAFT_RED_SHULKER,
      BlockEspCommand.MINECRAFT_BLACK_SHULKER
   );
   private static final String BLOCKESP = "blockesp";
   private static final String ADD = "add";
   private static final String SHULKERS = "shulkers";
   private static final String COLOR = "color";
   private static final String TARGET = "target";
   private static final String COLOR2 = "color";
   private static final String REMOVE = "remove";
   private static final String TARGET2 = "target";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String LIST_BLOCKESP_PUST = "Список BlockESP пуст.";
   private static final String LIST_BLOCKESP = "Список BlockESP:";
   private static final String TEXT_110 = ":";
   private static final String TEXT_2 = ":";
   private static final String MINECRAFT = "minecraft";
   private static final String FFFFFF = "#ffffff";
   private static final String FFFFFF2 = "#FFFFFF";
   private static final String TEXT_3 = "#";
   private static final String TEXT_4 = "0x";
   private static final String TEXT_5 = "[0-9a-f]{6}|[0-9a-f]{8}";
   private static final int TEXT_6 = 16777215;
   private static final String TEXT_7 = "#%06X";
   private static final int TEXT_8 = 16777215;
   private static final String TARGET3 = "target";
   private static final String TARGET4 = "target";
   private static final String COLOR3 = "color";
   private static final String COLOR4 = "color";
   private static final String WHITE = "white";
   private static final int TEXT_9 = 16777215;
   private static final String RED = "red";
   private static final int TEXT_10 = 16711680;
   private static final String BLUE = "blue";
   private static final String GREEN = "green";
   private static final int TEXT_11 = 65280;
   private static final String YELLOW = "yellow";
   private static final int TEXT_12 = 16776960;
   private static final String CYAN = "cyan";
   private static final int TEXT_13 = 65535;
   private static final String MAGENTA = "magenta";
   private static final int TEXT_14 = 16711935;
   private static final String BLACK = "black";
   private static final String GRAY = "gray";
   private static final int TEXT_15 = 8421504;
   private static final String ORANGE = "orange";
   private static final int TEXT_16 = 16744448;
   private static final String PURPLE = "purple";
   private static final int TEXT_17 = 8388863;
   private static final String PINK = "pink";
   private static final int TEXT_18 = 16738740;
   private static final String BELYY = "белый";
   private static final int TEXT_19 = 16777215;
   private static final String KRASNYY = "красный";
   private static final int TEXT_20 = 16711680;
   private static final String SINIY = "синий";
   private static final String ZELENYY = "зелёный";
   private static final int TEXT_21 = 65280;
   private static final String ZELENYY2 = "зеленый";
   private static final int TEXT_22 = 65280;
   private static final String ZHELTYY = "жёлтый";
   private static final int TEXT_23 = 16776960;
   private static final String ZHELTYY2 = "желтый";
   private static final int TEXT_24 = 16776960;
   private static final String GOLUBOY = "голубой";
   private static final int TEXT_25 = 65535;
   private static final String FIOLETOVYY = "фиолетовый";
   private static final int TEXT_26 = 8388863;
   private static final String ROZOVYY = "розовый";
   private static final int TEXT_27 = 16738740;
   private static final String CHERNYY = "чёрный";
   private static final String CHERNYY2 = "черный";
   private static final String SERYY = "серый";
   private static final int TEXT_28 = 8421504;
   private static final String MINECRAFT_SHULKER_BOX = "minecraft:shulker_box";
   private static final String MINECRAFT_WHITE_SHULKER = "minecraft:white_shulker_box";
   private static final String MINECRAFT_ORANGE_SHULKER = "minecraft:orange_shulker_box";
   private static final String MINECRAFT_MAGENTA_SHULKER = "minecraft:magenta_shulker_box";
   private static final String MINECRAFT_LIGHT_BLUE = "minecraft:light_blue_shulker_box";
   private static final String MINECRAFT_YELLOW_SHULKER = "minecraft:yellow_shulker_box";
   private static final String MINECRAFT_LIME_SHULKER = "minecraft:lime_shulker_box";
   private static final String MINECRAFT_PINK_SHULKER = "minecraft:pink_shulker_box";
   private static final String MINECRAFT_GRAY_SHULKER = "minecraft:gray_shulker_box";
   private static final String MINECRAFT_LIGHT_GRAY = "minecraft:light_gray_shulker_box";
   private static final String MINECRAFT_CYAN_SHULKER = "minecraft:cyan_shulker_box";
   private static final String MINECRAFT_PURPLE_SHULKER = "minecraft:purple_shulker_box";
   private static final String MINECRAFT_BLUE_SHULKER = "minecraft:blue_shulker_box";
   private static final String MINECRAFT_BROWN_SHULKER = "minecraft:brown_shulker_box";
   private static final String MINECRAFT_GREEN_SHULKER = "minecraft:green_shulker_box";
   private static final String MINECRAFT_RED_SHULKER = "minecraft:red_shulker_box";
   private static final String MINECRAFT_BLACK_SHULKER = "minecraft:black_shulker_box";

   private Integer resolve(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);
         Integer var3 = map.get(var2);
         if (var3 != null) {
            return var3;
         }

         if (var2.startsWith(TEXT_3)) {
            var2 = var2.substring(1);
         }

         if (var2.startsWith(TEXT_4)) {
            var2 = var2.substring(2);
         }

         if (!var2.matches(TEXT_5)) {
            return null;
         }

         try {
            long var4 = Long.parseLong(var2, 16);
            return (int)var4 & TEXT_6;
         } catch (NumberFormatException var6) {
            return null;
         }
      } else {
         return null;
      }
   }

   private void suggestIdentifier(SuggestionsBuilder var1, String var2, boolean var3, Identifier var4) {
      String var5 = var4.toString();
      if (var5.startsWith(var2)) {
         var1.suggest(var5);
      }

      if (!var3 && var4.getNamespace().equals(MINECRAFT)) {
         String var6 = var4.getPath();
         if (var6.startsWith(var2)) {
            var1.suggest(var6);
         }
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                  ((LiteralArgumentBuilder)this.literal(ADD)
                        .then(
                           this.literal(SHULKERS)
                              .then(
                                 this.requiredArgument(COLOR, blockEspArgumentType)
                                    .suggests((var1x, var2) -> this.suggestBlocks(var2))
                                    .executes(var1x -> this.addBlock((String)var1x.getArgument(COLOR4, String.class)))
                              )
                        ))
                     .then(
                        this.requiredArgument(TARGET, blockEspArgumentType)
                           .suggests((var1x, var2) -> this.suggestTargets(var2))
                           .then(
                              this.requiredArgument(COLOR2, blockEspArgumentType)
                                 .suggests((var1x, var2) -> this.suggestBlocks(var2))
                                 .executes(
                                    var1x -> this.addBlock((String)var1x.getArgument(TARGET4, String.class), (String)var1x.getArgument(COLOR3, String.class))
                                 )
                           )
                     )
               ))
               .then(
                  this.literal(REMOVE)
                     .then(
                        this.requiredArgument(TARGET2, blockEspArgumentType)
                           .suggests((var1x, var2) -> this.suggestBlocks2(var2))
                           .executes(var1x -> this.removeTarget((String)var1x.getArgument(TARGET3, String.class)))
                     )
               ))
            .then(this.literal(LIST).executes(var1x -> this.listTargets())))
         .then(this.literal(CLEAR).executes(var1x -> this.clearBlocks()));
   }

   private CompletableFuture<Suggestions> suggestTargets(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(TEXT_110);
      Stream.<Identifier>concat(BuiltInRegistries.BLOCK.keySet().stream(), BuiltInRegistries.ENTITY_TYPE.keySet().stream())
         .distinct()
         .sorted(Comparator.comparing(Identifier::toString))
         .forEach(var4 -> this.suggestIdentifier(var1, var2, var3, var4));
      return var1.buildFuture();
   }

   private String formatHex(int var1) {
      return String.format(TEXT_7, var1 & TEXT_8);
   }

   private TargetColorRegistry getTargetColorRegistry() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getTargetColorRegistry();
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getBlockEspConfig().save();
   }

   private int clearBlocks() {
      int var1 = this.getTargetColorRegistry().clearColors();
      this.saveConfig();
      ChatUtil.sendChatMessage(var1 + "");
      return 1;
   }

   private int removeTarget(String var1) {
      String var2 = TargetColorRegistry.normalizeIdentifier(var1);
      if (var2 != null && this.getTargetColorRegistry().removeTarget(var2)) {
         this.saveConfig();
         ChatUtil.sendChatMessage(var2 + "");
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private int addBlock(String var1, String var2) {
      String var3 = TargetColorRegistry.normalizeIdentifier(var1);
      Identifier var4 = var3 == null ? null : Identifier.tryParse(var3);
      if (var4 != null && (BuiltInRegistries.BLOCK.containsKey(var4) || BuiltInRegistries.ENTITY_TYPE.containsKey(var4))) {
         Integer var5 = this.resolve(var2);
         if (var5 == null) {
            ChatUtil.sendChatMessage(var2 + "");
            return 1;
         } else {
            this.getTargetColorRegistry().addTargetColor(var3, var5);
            this.saveConfig();
            ChatUtil.sendChatMessage(var3 + this.formatHex(var5));
            return 1;
         }
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private CompletableFuture<Suggestions> suggestBlocks(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      map.keySet().stream().sorted().filter(var1x -> var1x.startsWith(var2)).forEach(var1::suggest);
      if (var2.isEmpty() || FFFFFF.startsWith(var2)) {
         var1.suggest(FFFFFF2);
      }

      return var1.buildFuture();
   }

   private int listTargets() {
      List var1 = this.getTargetColorRegistry().getColors().stream().sorted(Comparator.comparing(TargetColorRegistry.TargetColor::target)).toList();
      if (var1.isEmpty()) {
         ChatUtil.sendChatMessage(LIST_BLOCKESP_PUST);
         return 1;
      }

      ChatUtil.sendChatMessage(LIST_BLOCKESP);

      for (Object var3_obj : var1) {
         TargetColorRegistry.TargetColor var3 = (TargetColorRegistry.TargetColor)var3_obj;
         ChatUtil.sendChatMessage(var3.target() + this.formatHex(var3.color()));
      }

      ChatUtil.sendChatMessage(var1.size() + "");
      return 1;
   }

   private CompletableFuture<Suggestions> suggestBlocks2(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(TEXT_2);
      this.getTargetColorRegistry()
         .getColors()
         .stream()
         .map(TargetColorRegistry.TargetColor::target)
         .<Identifier>map(Identifier::tryParse)
         .filter(var0 -> var0 != null)
         .sorted(Comparator.comparing(Identifier::toString))
         .forEach(var4 -> this.suggestIdentifier(var1, var2, var3, var4));
      return var1.buildFuture();
   }

   public BlockEspCommand() {
      super(BLOCKESP);
   }

   private int addBlock(String var1) {
      Integer var2 = this.resolve(var1);
      if (var2 == null) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }

      for (String var4 : textList) {
         this.getTargetColorRegistry().addTargetColor(var4, var2);
      }

      this.saveConfig();
      ChatUtil.sendChatMessage(this.formatHex(var2) + "");
      return 1;
   }

   private static final class BlockEspArgumentType implements ArgumentType<String> {
      public static final SimpleCommandExceptionType simpleCommandExceptionType = new SimpleCommandExceptionType(
         Component.literal(BlockEspCommand.BlockEspArgumentType.OZHIDALOS_VALUE)
      );
      public static final String OZHIDALOS_VALUE = "Ожидалось значение";

      public BlockEspArgumentType() {
      }

      public String parse(StringReader var1) throws CommandSyntaxException {
         int var2 = var1.getCursor();

         while (var1.canRead() && !Character.isWhitespace(var1.peek())) {
            var1.skip();
         }

         if (var1.getCursor() == var2) {
            throw simpleCommandExceptionType.createWithContext(var1);
         } else {
            return var1.getString().substring(var2, var1.getCursor());
         }
      }
   }
}
