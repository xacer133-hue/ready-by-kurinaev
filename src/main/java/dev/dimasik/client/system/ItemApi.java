package dev.dimasik.client.system;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ItemApi {
   @FieldName("get")
   public Item getItem(String var1) {
      Identifier var2 = Identifier.parse(var1);
      return (Item)BuiltInRegistries.ITEM.getValue(var2);
   }

   @FieldName
   public String getCustomName(ItemStack var1) {
      return var1.getCustomName().toString();
   }
}
