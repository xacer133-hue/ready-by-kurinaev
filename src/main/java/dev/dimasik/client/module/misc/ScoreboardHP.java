package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;

public class ScoreboardHP extends Module {
   private static final String SCOREBOARD_HP = "Scoreboard HP";
   private static final String POLUCHAET_HEALTH_SKORBORDA = "Получает здоровье из скорборда";

   public ScoreboardHP() {
      super(SCOREBOARD_HP, POLUCHAET_HEALTH_SKORBORDA, Category.MISC);
   }
}
