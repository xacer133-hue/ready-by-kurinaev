package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;

public class NoPush extends Module {
   public ItemListSetting ottalkivaniya;
   private static final String NOPUSH = "NoPush";
   private static final String UBIRAET_OTTALKIVANIE_OT = "Убирает отталкивание от блоков и игроков";
   private static final String OTTALKIVANIYA = "Отталкивания";
   private static final String PLAYERS = "Игроки";
   private static final String BLOCKS = "Блоки";
   private static final String WATER = "Вода";
   private static final String UDOCHKA = "Удочка";

   public NoPush() {
      super(NOPUSH, UBIRAET_OTTALKIVANIE_OT, Category.MOVEMENT);
      this.ottalkivaniya = new ItemListSetting(
         OTTALKIVANIYA,
         new ModuleOption(PLAYERS, true),
         new ModuleOption(BLOCKS, false),
         new ModuleOption(WATER, false),
         new ModuleOption(UDOCHKA, false)
      );
      this.addSettings(this.ottalkivaniya);
   }
}
