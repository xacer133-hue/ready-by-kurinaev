package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public class NoEntityTrace extends Module {
   private static final String NOENTITYTRACE = "NoEntityTrace";
   private static final String OTMENYAET_DAMAGE_SUSCHNOSTYAM = "Отменяет урон по сущностям";

   public NoEntityTrace() {
      super(NOENTITYTRACE, OTMENYAET_DAMAGE_SUSCHNOSTYAM, Category.COMBAT);
   }
}
