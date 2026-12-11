package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public final class IRC extends Module {
   private static final String IRC2 = "IRC";
   private static final String GLOBALNYY_CHAT_POLZOVATELEY = "Глобальный чат пользователей клиента";

   public IRC() {
      super(IRC2, GLOBALNYY_CHAT_POLZOVATELEY, Category.MISC);
      this.setEnabled(true);
   }
}
