package dev.dimasik.client.system;

import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public final class ProtectedPlayerName {
   public static final int TEXT_1 = 16733525;
   private static volatile String text;
   private static final int TEXT_2 = 16733525;

   public static boolean matches(String var0) {
      return hasText() && var0 != null && var0.equalsIgnoreCase(text);
   }

   private ProtectedPlayerName() {
   }

   public static boolean isProtected(Player var0) {
      return var0 != null && matches(var0.getGameProfile().name());
   }

   public static String getText() {
      return text;
   }

   public static boolean hasText() {
      return text != null && !text.isBlank();
   }

   public static void setName(String var0) {
      text = var0 != null && !var0.isBlank() ? var0 : null;
   }

   public static Component protectName(Component var0) {
      if (var0 == null) {
         return null;
      }

      MutableComponent var1 = Component.empty();
      var0.visit((var1x, var2) -> {
         if (!var2.isEmpty()) {
            var1.append(Component.literal(var2).setStyle(var1x.withColor(TEXT_2)));
         }

         return Optional.empty();
      }, Style.EMPTY);
      return var1;
   }

   public static void clear() {
      text = null;
   }
}
