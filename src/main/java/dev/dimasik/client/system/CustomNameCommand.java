package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.NameProtect;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class CustomNameCommand extends CommandBase {
   private static final String CUSTOMN = "customn";
   private static final String OFF = "off";
   private static final String NAME = "name";
   private static final String PROTECTED = "Protected";
   private static final String KASTOMNYY_NIK_SBROSHEN = "Кастомный ник сброшен. Состояние NameProtect не изменено.";
   private static final String UKAZHITE_NIK_CUSTOMN = "Укажите ник: .customn <ник>";
   private static final String NAME2 = "name";

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(var1x -> {
            ChatUtil.sendChatMessage(this.getNameProtect().getProtectedName() + "");
            return 1;
         })).then(this.literal(OFF).executes(var1x -> this.reset())))
         .then(this.requiredArgument(NAME, StringArgumentType.greedyString()).executes(var1x -> this.setCustomName(StringArgumentType.getString(var1x, NAME2))));
   }

   private NameProtect getNameProtect() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNameProtect();
   }

   private int setCustomName(String var1) {
      String var2 = var1.trim();
      if (var2.isEmpty()) {
         ChatUtil.sendChatMessage(UKAZHITE_NIK_CUSTOMN);
         return 1;
      }

      NameProtect var3 = this.getNameProtect();
      var3.setCustomName(var2);
      if (!var3.isEnabled()) {
         var3.enable();
      }

      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
      ChatUtil.sendChatMessage(var3.getProtectedName() + "");
      return 1;
   }

   private int reset() {
      NameProtect var1 = this.getNameProtect();
      var1.setCustomName(PROTECTED);
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
      ChatUtil.sendChatMessage(KASTOMNYY_NIK_SBROSHEN);
      return 1;
   }

   public CustomNameCommand() {
      super(CUSTOMN);
   }
}
