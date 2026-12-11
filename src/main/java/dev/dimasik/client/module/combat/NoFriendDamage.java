package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public class NoFriendDamage extends Module {
   private static final String NOFRIENDDAMAGE = "NoFriendDamage";
   private static final String OTMENYAET_DAMAGE_DRUZYAM = "Отменяет урон по друзьям";

   public NoFriendDamage() {
      super(NOFRIENDDAMAGE, OTMENYAET_DAMAGE_DRUZYAM, Category.COMBAT);
   }
}
