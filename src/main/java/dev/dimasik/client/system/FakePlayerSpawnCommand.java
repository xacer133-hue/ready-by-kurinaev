package dev.dimasik.client.system;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.FakePlayer;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class FakePlayerSpawnCommand extends CommandBase {
   private static final FakePlayerSpawnCommand.FakePlayerItemArgument fakePlayerItemArgument = new FakePlayerSpawnCommand.FakePlayerItemArgument();
   private static final Map<String, EquipmentSlot> map = Map.of(
      FakePlayerSpawnCommand.HEAD,
      EquipmentSlot.HEAD,
      FakePlayerSpawnCommand.CHEST,
      EquipmentSlot.CHEST,
      FakePlayerSpawnCommand.LEGS,
      EquipmentSlot.LEGS,
      FakePlayerSpawnCommand.FEET,
      EquipmentSlot.FEET,
      FakePlayerSpawnCommand.MAINHAND,
      EquipmentSlot.MAINHAND,
      FakePlayerSpawnCommand.OFFHAND,
      EquipmentSlot.OFFHAND
   );
   private static final String FAKEPLAYER = "fakeplayer";
   private static final String FAKE = "fake";
   private static final String ADD = "add";
   private static final String NAME = "name";
   private static final String REMOVE = "remove";
   private static final String NAME2 = "name";
   private static final String EQUIP = "equip";
   private static final String NAME3 = "name";
   private static final String SLOT = "slot";
   private static final String ITEM = "item";
   private static final String COUNT = "count";
   private static final String GIVE = "give";
   private static final String NAME4 = "name";
   private static final String ITEM2 = "item";
   private static final String COUNT2 = "count";
   private static final String COPY = "copy";
   private static final String NAME5 = "name";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String NE_UDALOS_DOBAVIT = "Не удалось добавить FakePlayer: имя занято или мир не загружен.";
   private static final String NE_UDALOS_VYDAT = "Не удалось выдать предмет: игрок не найден или инвентарь заполнен.";
   private static final String LIST_FAKEPLAYER_PUST = "Список FakePlayer пуст.";
   private static final String TEXT_12 = ", ";
   private static final String TEXT_2 = ":";
   private static final String TEXT_3 = ":";
   private static final String MINECRAFT = "minecraft";
   private static final String NAME6 = "name";
   private static final String NAME7 = "name";
   private static final String ITEM3 = "item";
   private static final String COUNT3 = "count";
   private static final String NAME8 = "name";
   private static final String ITEM4 = "item";
   private static final String NAME9 = "name";
   private static final String SLOT2 = "slot";
   private static final String ITEM5 = "item";
   private static final String COUNT4 = "count";
   private static final String NAME10 = "name";
   private static final String SLOT3 = "slot";
   private static final String ITEM6 = "item";
   private static final String NAME11 = "name";
   private static final String NAME12 = "name";
   private static final String HEAD = "head";
   private static final String CHEST = "chest";
   private static final String LEGS = "legs";
   private static final String FEET = "feet";
   private static final String MAINHAND = "mainhand";
   private static final String OFFHAND = "offhand";

   private int spawnFakePlayer() {
      int var1 = this.getFakePlayer().removeAll();
      ChatUtil.sendChatMessage(var1 + "");
      return 1;
   }

   public FakePlayerSpawnCommand() {
      super(FAKEPLAYER, FAKE);
   }

   private int execute(String var1) {
      if (!this.getFakePlayer().removeByName(var1)) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private int listFakePlayers() {
      List var1 = this.getFakePlayer().getNames();
      if (var1.isEmpty()) {
         ChatUtil.sendChatMessage(LIST_FAKEPLAYER_PUST);
         return 1;
      } else {
         ChatUtil.sendChatMessage(String.join(TEXT_12, var1) + "");
         return 1;
      }
   }

   private int giveItem(String var1, String var2, int var3) {
      ItemStack var4 = this.createItemStack(var2, var3);
      if (var4 == null) {
         return 1;
      } else if (!this.getFakePlayer().addItem((String)var1, var4)) {
         ChatUtil.sendChatMessage(NE_UDALOS_VYDAT);
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1 + BuiltInRegistries.ITEM.getKey(var4.getItem()) + var4.getCount());
         return 1;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(
                              var1x -> this.listFakePlayers()
                           ))
                           .then(
                              ((LiteralArgumentBuilder)this.literal(ADD).executes(var1x -> this.addFakePlayer(null)))
                                 .then(
                                    this.requiredArgument(NAME, StringArgumentType.word())
                                       .executes(var1x -> this.addFakePlayer(StringArgumentType.getString(var1x, NAME12)))
                                 )
                           ))
                        .then(
                           this.literal(REMOVE)
                              .then(
                                 this.requiredArgument(NAME2, StringArgumentType.word())
                                    .suggests((var1x, var2) -> this.suggestNames(var2))
                                    .executes(var1x -> this.spawnFakePlayer(StringArgumentType.getString(var1x, NAME11)))
                              )
                        ))
                     .then(
                        this.literal(EQUIP)
                           .then(
                              this.requiredArgument(NAME3, StringArgumentType.word())
                                 .suggests((var1x, var2) -> this.suggestNames(var2))
                                 .then(
                                    this.requiredArgument(SLOT, StringArgumentType.word())
                                       .suggests((var1x, var2) -> this.suggestNames2(var2))
                                       .then(
                                          ((RequiredArgumentBuilder)this.requiredArgument(ITEM, fakePlayerItemArgument)
                                                .suggests((var1x, var2) -> this.suggestItems(var2))
                                                .executes(
                                                   var1x -> this.equipItem(
                                                      StringArgumentType.getString(var1x, NAME10),
                                                      StringArgumentType.getString(var1x, SLOT3),
                                                      (String)var1x.getArgument(ITEM6, String.class),
                                                      1
                                                   )
                                                ))
                                             .then(
                                                this.requiredArgument(COUNT, IntegerArgumentType.integer(1, 99))
                                                   .executes(
                                                      var1x -> this.equipItem(
                                                         StringArgumentType.getString(var1x, NAME9),
                                                         StringArgumentType.getString(var1x, SLOT2),
                                                         (String)var1x.getArgument(ITEM5, String.class),
                                                         IntegerArgumentType.getInteger(var1x, COUNT4)
                                                      )
                                                   )
                                             )
                                       )
                                 )
                           )
                     ))
                  .then(
                     this.literal(GIVE)
                        .then(
                           this.requiredArgument(NAME4, StringArgumentType.word())
                              .suggests((var1x, var2) -> this.suggestNames(var2))
                              .then(
                                 ((RequiredArgumentBuilder)this.requiredArgument(ITEM2, fakePlayerItemArgument)
                                       .suggests((var1x, var2) -> this.suggestItems(var2))
                                       .executes(
                                          var1x -> this.giveItem(
                                             StringArgumentType.getString(var1x, NAME8), (String)var1x.getArgument(ITEM4, String.class), 1
                                          )
                                       ))
                                    .then(
                                       this.requiredArgument(COUNT2, IntegerArgumentType.integer(1, 99))
                                          .executes(
                                             var1x -> this.giveItem(
                                                StringArgumentType.getString(var1x, NAME7),
                                                (String)var1x.getArgument(ITEM3, String.class),
                                                IntegerArgumentType.getInteger(var1x, COUNT3)
                                             )
                                          )
                                    )
                              )
                        )
                  ))
               .then(
                  this.literal(COPY)
                     .then(
                        this.requiredArgument(NAME5, StringArgumentType.word())
                           .suggests((var1x, var2) -> this.suggestNames(var2))
                           .executes(var1x -> this.execute(StringArgumentType.getString(var1x, NAME6)))
                     )
               ))
            .then(this.literal(LIST).executes(var1x -> this.listFakePlayers())))
         .then(this.literal(CLEAR).executes(var1x -> this.spawnFakePlayer()));
   }

   private CompletableFuture<Suggestions> suggestNames(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      this.getFakePlayer()
         .getNames()
         .stream()
         .sorted(String.CASE_INSENSITIVE_ORDER)
         .filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var2))
         .forEach(var1::suggest);
      return var1.buildFuture();
   }

   private ItemStack createItemStack(String var1, int var2) {
      Identifier var3 = this.parseIdentifier(var1);
      if (var3 != null && BuiltInRegistries.ITEM.containsKey(var3)) {
         Item var4 = (Item)BuiltInRegistries.ITEM.getValue(var3);
         ItemStack var5 = new ItemStack(var4);
         var5.setCount(Math.clamp(var2, 1, var5.getMaxStackSize()));
         return var5;
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return null;
      }
   }

   private FakePlayer getFakePlayer() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFakePlayer();
   }

   private Identifier parseIdentifier(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);
         if (!var2.contains(TEXT_2)) {
            var2 = var2 + "";
         }

         return Identifier.tryParse(var2);
      } else {
         return null;
      }
   }

   private CompletableFuture<Suggestions> suggestNames2(SuggestionsBuilder var1) {
      String var0 = var1.getRemaining().toLowerCase(Locale.ROOT);
      map.keySet().stream().sorted().filter(var1x -> var1x.startsWith(var0)).forEach(var1::suggest);
      return var1.buildFuture();
   }

   private CompletableFuture<Suggestions> suggestItems(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(TEXT_3);
      BuiltInRegistries.ITEM.keySet().stream().sorted(Comparator.comparing(Identifier::toString)).forEach(var3x -> {
         String var4 = var3x.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!var3 && var3x.getNamespace().equals(MINECRAFT) && var3x.getPath().startsWith(var2)) {
            var1.suggest(var3x.getPath());
         }
      });
      return var1.buildFuture();
   }

   private int equipItem(String var1, String var2, String var3, int var4) {
      EquipmentSlot var5 = map.get(var2.toLowerCase(Locale.ROOT));
      if (var5 == null) {
         ChatUtil.sendChatMessage(var2 + "");
         return 1;
      } else {
         ItemStack var6 = this.createItemStack(var3, var4);
         if (var6 == null) {
            return 1;
         } else if (!this.getFakePlayer().equipItem(var1, var5, var6)) {
            ChatUtil.sendChatMessage(var1 + "");
            return 1;
         } else {
            ChatUtil.sendChatMessage(var1 + var2 + BuiltInRegistries.ITEM.getKey(var6.getItem()) + var6.getCount());
            return 1;
         }
      }
   }

   private int spawnFakePlayer(String var1) {
      if (!this.getFakePlayer().remove(var1)) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private int addFakePlayer(String var1) {
      RemotePlayer var2 = this.getFakePlayer().spawn(var1);
      if (var2 == null) {
         ChatUtil.sendChatMessage(NE_UDALOS_DOBAVIT);
         return 1;
      } else {
         ChatUtil.sendChatMessage(var2.getGameProfile().name() + "");
         return 1;
      }
   }

   private static final class FakePlayerItemArgument implements ArgumentType<String> {
      public static final SimpleCommandExceptionType simpleCommandExceptionType = new SimpleCommandExceptionType(
         Component.literal(FakePlayerSpawnCommand.FakePlayerItemArgument.OZHIDALSYA_ITEM)
      );
      public static final String OZHIDALSYA_ITEM = "Ожидался предмет";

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

      public FakePlayerItemArgument() {
      }
   }
}
