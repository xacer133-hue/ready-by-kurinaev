package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.item.Items;

public class NoDelay extends Module {
   private final ItemListSetting elementy;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String NODELAY = "NoDelay";
   private static final String UBIRAET_ZADERZHKI = "Убирает задержки";
   private static final String ELEMENTY = "Элементы";
   private static final String JUMP = "Прыжок";
   private static final String RMB = "ПКМ";
   private static final String BUTYLKI_OPYTOM = "Бутыльки с опытом";
   private static final String JUMP2 = "Прыжок";
   private static final String RMB2 = "ПКМ";
   private static final String BUTYLKI_OPYTOM2 = "Бутыльки с опытом";

   public void onTick(PlayerTickEvent var1) {
      if (this.elementy.isOptionEnabled(JUMP2)) {
         mc.player.noJumpDelay = 0;
      }

      if (this.elementy.isOptionEnabled(RMB2)) {
         mc.rightClickDelay = 0;
      }

      if (this.elementy.isOptionEnabled(BUTYLKI_OPYTOM2)) {
         boolean var2 = mc.player.getMainHandItem().getItem() == Items.EXPERIENCE_BOTTLE
            || mc.player.getOffhandItem().getItem() == Items.EXPERIENCE_BOTTLE;
         if (var2) {
            mc.rightClickDelay = 0;
         }
      }
   }

   public NoDelay() {
      super(NODELAY, UBIRAET_ZADERZHKI, Category.MOVEMENT);
      this.elementy = new ItemListSetting(
         ELEMENTY, new ModuleOption(JUMP, true), new ModuleOption(RMB, false), new ModuleOption(BUTYLKI_OPYTOM, true)
      );
      this.eventListener = this::onTick;
      this.addSettings(this.elementy);
   }
}
