package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.Rotation;

public class FreeLook extends Module {
   private static final String FREELOOK = "FreeLook";
   private static final String POZVOLYAET_OSMOTRETSYA_OT = "Позволяет осмотреться от третьего лица без отображения другим игрокам";

   @Override
   public void onDisable() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().setRotation(null);
   }

   public FreeLook() {
      super(FREELOOK, POZVOLYAET_OSMOTRETSYA_OT, Category.MISC);
   }

   @Override
   public void onEnable() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().setRotation(new Rotation(null));
   }
}
