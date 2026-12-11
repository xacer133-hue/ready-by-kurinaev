package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class InventoryUtil {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private InventoryUtil() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static List<ItemStack> getArmor(LivingEntity var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0.getItemBySlot(EquipmentSlot.HEAD));
      var1.add(var0.getItemBySlot(EquipmentSlot.CHEST));
      var1.add(var0.getItemBySlot(EquipmentSlot.LEGS));
      var1.add(var0.getItemBySlot(EquipmentSlot.FEET));
      return var1;
   }
}
