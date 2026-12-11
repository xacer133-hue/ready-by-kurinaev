package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public class NoInteract extends Module {
   public static final NoInteract noInteract = new NoInteract();
   private static final String NOINTERACT = "NoInteract";
   private static final String ZAPRESCHAET_VZAIMODEYSTVIE_BLOKAMI = "Запрещает взаимодействие с блоками";

   public NoInteract() {
      super(NOINTERACT, ZAPRESCHAET_VZAIMODEYSTVIE_BLOKAMI, Category.MISC);
   }
}
