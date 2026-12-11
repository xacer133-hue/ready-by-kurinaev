package dev.dimasik.client.module.render;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public class ItemPhysics extends Module {
   private static final String ITEMPHYSICS = "ItemPhysics";
   private static final String REALISTICHNAYA_FIZIKA_PREDMETOV = "Реалистичная физика предметов на земле";

   public ItemPhysics() {
      super(ITEMPHYSICS, REALISTICHNAYA_FIZIKA_PREDMETOV, Category.RENDER);
   }

   public static boolean isEnabled3() {
      ItemPhysics var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getItemPhysics();
      return var0 != null && var0.isEnabled();
   }
}
