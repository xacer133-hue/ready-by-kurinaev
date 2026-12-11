package dev.dimasik.client.system;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

public final class PriceParser {
   private static final Pattern pattern = Pattern.compile(PriceParser.PRICE_0_9, 66);
   private static final String TEXT_1 = "[^0-9]";
   private static final long TEXT_2 = 2147483647L;
   private static final int count = Integer.MAX_VALUE;
   private static final String PRICE_0_9 = "(?:\\$|цена)[^0-9]*([0-9][0-9 ,.]*)(?:$|[^0-9])";

   private PriceParser() {
   }

   public static int parsePrice(ItemStack var0) {
      ItemLore var1 = (ItemLore)var0.get(DataComponents.LORE);
      if (var1 == null) {
         return 0;
      }

      for (Component var3 : var1.lines()) {
         Matcher var4 = pattern.matcher(var3.getString());
         if (var4.find()) {
            try {
               long var5 = Long.parseLong(var4.group(1).replaceAll(TEXT_1, ""));
               return var5 > TEXT_2 ? count : (int)var5;
            } catch (NumberFormatException var7) {
               return 0;
            }
         }
      }

      return 0;
   }
}
