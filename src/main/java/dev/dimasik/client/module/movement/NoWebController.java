package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public class NoWebController extends Module {
   private static final String NOWEBCONTROLLER = "NoWebController";
   private static final String TEXT_12 = "Позволяет взаимодействовать с объектами сквозь паутину";

   public NoWebController() {
      super(NOWEBCONTROLLER, TEXT_12, Category.MOVEMENT);
   }
}
