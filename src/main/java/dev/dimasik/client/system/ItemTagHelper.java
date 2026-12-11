package dev.dimasik.client.system;

import net.fabricmc.fabric.impl.tag.convention.v2.TagRegistration;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ItemTagHelper {
   @FieldName("getVanillaTag")
   public TagKey<Item> getItemTag2(String var1) {
      return TagKey.create(Registries.ITEM, Identifier.withDefaultNamespace(var1));
   }

   @FieldName("getFabricTag")
   public TagKey<Item> getItemTag(String var1) {
      return TagRegistration.ITEM_TAG.registerC(var1);
   }
}
