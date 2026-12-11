package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ChestStealer;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ChestStealerCommand extends CommandBase {
   private static final String STEALER = "stealer";
   private static final String ADD = "add";
   private static final String ITEM = "item";
   private static final String REMOVE = "remove";
   private static final String ITEM2 = "item";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String KASTOMNYY_LIST_CHESTSTEALER = "Кастомный список ChestStealer пуст.";
   private static final String TEXT_12 = ", ";
   private static final String TEXT_2 = ":";
   private static final String TEXT_3 = ":";
   private static final String MINECRAFT = "minecraft";
   private static final String MINECRAFT2 = "minecraft";
   private static final String ITEM3 = "item";
   private static final String ITEM4 = "item";

   private ChestStealer getChestStealer() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getChestStealer();
   }

   private int addItem(String var1) {
      Identifier var2 = this.parseIdentifier(var1);
      if (var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         ChestStealer var3 = this.getChestStealer();
         if (!var3.addIdentifier(var2)) {
            ChatUtil.sendChatMessage(var2 + "");
            return 1;
         } else {
            this.saveConfig();
            ChatUtil.sendChatMessage(var2 + "");
            return 1;
         }
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private CompletableFuture<Suggestions> suggest(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(TEXT_3);
      this.getChestStealer().getIdentifiers().stream().sorted(Comparator.comparing(Identifier::toString)).forEach(var3x -> {
         String var4 = var3x.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!var3 && var3x.getNamespace().equals(MINECRAFT)) {
            String var5 = var3x.getPath();
            if (var5.startsWith(var2)) {
               var1.suggest(var5);
            }
         }
      });
      return var1.buildFuture();
   }

   private Identifier parseIdentifier(String var1) {
      return var1 != null && !var1.isBlank() ? Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT)) : null;
   }

   private CompletableFuture<Suggestions> suggestItems(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(TEXT_2);
      BuiltInRegistries.ITEM.keySet().stream().sorted(Comparator.comparing(Identifier::toString)).forEach(var3x -> {
         String var4 = var3x.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!var3 && var3x.getNamespace().equals(MINECRAFT2)) {
            String var5 = var3x.getPath();
            if (var5.startsWith(var2)) {
               var1.suggest(var5);
            }
         }
      });
      return var1.buildFuture();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(var1x -> this.listCustom()))
                  .then(
                     this.literal(ADD)
                        .then(
                           this.requiredArgument(ITEM, StringArgumentType.word())
                              .suggests((var1x, var2) -> this.suggestItems(var2))
                              .executes(var1x -> this.addItem(StringArgumentType.getString(var1x, ITEM4)))
                        )
                  ))
               .then(
                  this.literal(REMOVE)
                     .then(
                        this.requiredArgument(ITEM2, StringArgumentType.word())
                           .suggests((var1x, var2) -> this.suggest(var2))
                           .executes(var1x -> this.addChest(StringArgumentType.getString(var1x, ITEM3)))
                     )
               ))
            .then(this.literal(LIST).executes(var1x -> this.listCustom())))
         .then(this.literal(CLEAR).executes(var1x -> this.clearList()));
   }

   private int addChest(String var1) {
      Identifier var2 = this.parseIdentifier(var1);
      if (var2 != null && this.getChestStealer().removeIdentifier(var2)) {
         this.saveConfig();
         ChatUtil.sendChatMessage(var2 + "");
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      }
   }

   private int listCustom() {
      List var1 = this.getChestStealer().getIdentifiers().stream().sorted(Comparator.comparing(Identifier::toString)).toList();
      if (var1.isEmpty()) {
         ChatUtil.sendChatMessage(KASTOMNYY_LIST_CHESTSTEALER);
         return 1;
      } else {
         ChatUtil.sendChatMessage(String.join(TEXT_12, var1.stream().map(x -> ((Identifier)x).toString()).toList()) + "");
         return 1;
      }
   }

   private int clearList() {
      int var1 = this.getChestStealer().getIdentifiers().size();
      this.getChestStealer().clear();
      this.saveConfig();
      ChatUtil.sendChatMessage(var1 + "");
      return 1;
   }

   private void saveConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getChestStealerConfig().save();
   }

   public ChestStealerCommand() {
      super(STEALER);
   }
}
