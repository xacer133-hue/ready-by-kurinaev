package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public abstract class CommandBase {
   private final String text;
   private final String[] texts;
   private String text2;
   private List<CommandBase.CommandUsage> commandUsageList = List.of();
   private static final String HELP = "help";
   private static final String TEXT_1 = ", ";
   private static final String DESCRIPTION_OTSUTSTVUET = "Описание отсутствует";
   private static final String OBYAZATELNO_NEOBYAZATELNO = "<...> — обязательно, [...] — необязательно";

   public void addHelp(LiteralArgumentBuilder<ClientSuggestionProvider> var1, Supplier<String> var2) {
      if (var1.getCommand() == null) {
         var1.executes(var2x -> this.executeCommand((String)var2.get()));
      }

      var1.then(this.literal(HELP).executes(var2x -> this.executeCommand((String)var2.get())));
   }

   public void setUsages(CommandBase.CommandUsage... var1) {
      this.commandUsageList = List.copyOf(Arrays.asList(var1));
   }

   protected <T> RequiredArgumentBuilder<ClientSuggestionProvider, T> requiredArgument(String var1, ArgumentType<T> var2) {
      return RequiredArgumentBuilder.argument(var1, var2);
   }

   @Generated
   public String[] getTexts() {
      return this.texts;
   }

   public LiteralArgumentBuilder<ClientSuggestionProvider> literal(String var1) {
      return LiteralArgumentBuilder.literal(var1);
   }

   public abstract void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1);

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public void setText2(String var1) {
      this.text2 = var1;
   }

   @Generated
   public List<CommandBase.CommandUsage> getCommandUsageList() {
      return this.commandUsageList;
   }

   public CommandBase(String var1, String... var2) {
      this.text = var1;
      this.texts = var2;
   }

   public int executeCommand(String var1) {
      String var2 = var1 + this.text;
      String var3 = this.texts.length == 0 ? "" : String.join(TEXT_1, Arrays.stream(this.texts).map(var1x -> var1 + var1x).toList()) + "";
      ChatUtil.sendChatMessage(var2 + var3);
      ChatUtil.sendChatMessage(this.text2 != null && !this.text2.isBlank() ? this.text2 : DESCRIPTION_OTSUTSTVUET);
      ChatUtil.sendChatMessage(OBYAZATELNO_NEOBYAZATELNO);
      if (this.commandUsageList.isEmpty()) {
         ChatUtil.sendChatMessage(var2);
         return 1;
      }

      for (CommandBase.CommandUsage var5 : this.commandUsageList) {
         String var6 = var5.syntax().isBlank() ? var2 : var2 + var5.syntax();
         ChatUtil.sendChatMessage(var6 + var5.description());
      }

      return 1;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   public record CommandUsage(String syntax, String description) {
   }
}
